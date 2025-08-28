#!/usr/bin/env python3
"""
自动化脚本：为Java类添加空构造函数

该脚本的功能：
1. 扫描指定目录下所有Java文件
2. 解析Java文件中的类声明
3. 检查每个类是否存在空构造函数
4. 为缺少空构造函数的类自动添加
"""

import os
import re
import sys
from pathlib import Path


class JavaConstructorAdder:
    def __init__(self, base_directory):
        self.base_directory = Path(base_directory)
        self.processed_files = []
        self.modified_files = []
        
    def find_java_files(self):
        """递归查找所有Java文件"""
        java_files = []
        for root, dirs, files in os.walk(self.base_directory):
            for file in files:
                if file.endswith('.java'):
                    java_files.append(Path(root) / file)
        return java_files
    
    def parse_java_file(self, file_path):
        """解析Java文件内容"""
        try:
            with open(file_path, 'r', encoding='utf-8') as f:
                content = f.read()
            return content
        except Exception as e:
            print(f"读取文件失败 {file_path}: {e}")
            return None
    
    def is_placeholder_file(self, content):
        """检查是否为占位符文件"""
        return "<Your Java code here>" in content or content.strip() == ""
    
    def find_classes(self, content):
        """查找Java文件中的所有类声明"""
        # 正则表达式匹配类声明，支持各种修饰符
        class_pattern = r'(?:^|\n)\s*(?:public\s+|private\s+|protected\s+|static\s+|final\s+|abstract\s+)*\s*class\s+(\w+)(?:\s+extends\s+\w+)?(?:\s+implements\s+[\w\s,]+)?\s*\{'
        
        classes = []
        matches = re.finditer(class_pattern, content, re.MULTILINE)
        
        for match in matches:
            class_name = match.group(1)
            start_pos = match.start()
            
            # 查找类的完整范围（从开始到对应的结束大括号）
            brace_count = 0
            class_start = match.end() - 1  # 开始大括号的位置
            class_end = len(content)
            
            for i in range(class_start, len(content)):
                if content[i] == '{':
                    brace_count += 1
                elif content[i] == '}':
                    brace_count -= 1
                    if brace_count == 0:
                        class_end = i + 1
                        break
            
            class_content = content[start_pos:class_end]
            classes.append({
                'name': class_name,
                'start': start_pos,
                'end': class_end,
                'content': class_content,
                'full_content': content[start_pos:class_end]
            })
        
        return classes
    
    def has_default_constructor(self, class_info):
        """检查类是否已有空构造函数"""
        class_name = class_info['name']
        class_content = class_info['content']
        
        # 查找所有构造函数
        constructor_pattern = rf'(?:public\s+|private\s+|protected\s+)?\s*{class_name}\s*\([^)]*\)\s*\{{'
        constructors = re.findall(constructor_pattern, class_content)
        
        # 检查是否有空参数的构造函数
        empty_constructor_pattern = rf'(?:public\s+|private\s+|protected\s+)?\s*{class_name}\s*\(\s*\)\s*\{{'
        empty_constructors = re.findall(empty_constructor_pattern, class_content)
        
        return len(empty_constructors) > 0, len(constructors) > 0
    
    def find_insertion_point(self, class_content, class_name):
        """找到插入空构造函数的合适位置"""
        lines = class_content.split('\n')
        
        # 寻找类声明行
        class_declaration_line = -1
        for i, line in enumerate(lines):
            if f'class {class_name}' in line and '{' in line:
                class_declaration_line = i
                break
        
        if class_declaration_line == -1:
            return -1, ""
        
        # 寻找第一个方法或构造函数的位置
        for i in range(class_declaration_line + 1, len(lines)):
            line = lines[i].strip()
            
            # 跳过空行、注释和字段声明
            if (not line or 
                line.startswith('//') or 
                line.startswith('/*') or 
                line.startswith('*') or
                line.startswith('private ') and '(' not in line or
                line.startswith('protected ') and '(' not in line or
                line.startswith('public ') and '(' not in line and '=' in line):
                continue
            
            # 找到方法或构造函数
            if ('(' in line and '{' in line) or ('(' in line and lines[i+1].strip().startswith('{')):
                # 获取缩进
                indent = len(lines[i]) - len(lines[i].lstrip())
                return i, ' ' * indent
        
        # 如果没找到方法，在类的末尾插入（倒数第二行，最后一行是}）
        for i in range(len(lines) - 1, -1, -1):
            if lines[i].strip() and not lines[i].strip() == '}':
                # 使用与上一行相同的缩进
                prev_line = lines[i]
                indent = len(prev_line) - len(prev_line.lstrip()) if prev_line.strip() else 4
                return i + 1, ' ' * indent
        
        return len(lines) - 1, "    "  # 默认4个空格缩进
    
    def add_default_constructor(self, content, class_info):
        """为类添加空构造函数"""
        class_name = class_info['name']
        class_content = class_info['content']
        
        # 找到插入位置
        insertion_line, indent = self.find_insertion_point(class_content, class_name)
        
        if insertion_line == -1:
            return content, False
        
        # 从有参构造函数中提取无需参数的初始化语句
        constructor_inits = self._collect_initializations_from_param_constructors(class_content, class_name)
        
        # 生成无参构造函数字符串
        if constructor_inits:
            inner_indent = indent + ("    ")
            body = "\n".join(f"{inner_indent}{line}" for line in constructor_inits)
            default_constructor = f"\n{indent}public {class_name}() {{\n{body}\n{indent}}}\n"
        else:
            default_constructor = f"\n{indent}public {class_name}() {{\n{indent}}}\n"
        
        # 将类内容分割成行
        class_lines = class_content.split('\n')
        
        # 在指定位置插入构造函数
        class_lines.insert(insertion_line, default_constructor.strip())
        
        # 重新组合类内容
        new_class_content = '\n'.join(class_lines)
        
        # 替换原文件中的类内容
        new_content = content[:class_info['start']] + new_class_content + content[class_info['end']:]
        
        return new_content, True

    def _collect_initializations_from_param_constructors(self, class_content, class_name):
        """从有参构造函数中收集不依赖参数的 this.field = value; 初始化语句"""
        constructors = self._parse_constructors(class_content, class_name)
        collected = []
        seen = set()
        for ctor in constructors:
            # 只处理有参构造函数
            if not ctor['param_names']:
                continue
            inits = self._extract_non_param_initializations(ctor['body'], ctor['param_names'])
            for init in inits:
                # 去重（基于标准化后的语句）
                key = init.strip()
                if key not in seen:
                    seen.add(key)
                    collected.append(init)
        return collected

    def _parse_constructors(self, class_content, class_name):
        """解析类内容，返回构造函数列表：[{ 'params': str, 'param_names': [str], 'body': str }]"""
        constructors = []
        # 粗略匹配构造函数头部，后续用手动括号计数找 body
        header_pattern = re.compile(rf"(?:^|\n)\s*(?:public\s+|private\s+|protected\s+)?\s*{class_name}\s*\(([^)]*)\)\s*\{{", re.MULTILINE)
        for m in header_pattern.finditer(class_content):
            params_str = m.group(1)
            header_end = m.end() - 1  # 指向 '{'
            # 通过括号计数找到对应的结束 '}'
            brace_count = 0
            body_start = header_end + 1
            body_end = len(class_content)
            for i in range(header_end, len(class_content)):
                if class_content[i] == '{':
                    brace_count += 1
                elif class_content[i] == '}':
                    brace_count -= 1
                    if brace_count == 0:
                        body_end = i
                        break
            body = class_content[body_start:body_end]
            param_names = self._extract_param_names(params_str)
            constructors.append({
                'params': params_str,
                'param_names': param_names,
                'body': body
            })
        return constructors

    def _extract_param_names(self, params_str):
        """从参数字符串中提取参数名称列表"""
        names = []
        if not params_str.strip():
            return names
        # 分割参数，考虑泛型与数组，按逗号分隔后对每段取最后一个标识符
        parts = [p.strip() for p in params_str.split(',') if p.strip()]
        for p in parts:
            # 移除可能的注解与泛型
            p_no_ann = re.sub(r"@\w+(\([^)]*\))?\s*", "", p)
            # 去掉泛型尖括号内容
            p_no_generic = re.sub(r"<[^>]*>", "", p_no_ann)
            # 参数可能形如: final List<String> users, int[] arr, Map<K,V> m
            tokens = re.split(r"\s+", p_no_generic.strip())
            if tokens:
                last = tokens[-1]
                # 去掉数组标记
                last = re.sub(r"\[\]$", "", last)
                # 去掉可变参数
                last = last.replace('...', '')
                # 仅保留标识符
                m = re.search(r"([A-Za-z_][A-Za-z0-9_]*)$", last)
                if m:
                    names.append(m.group(1))
        return names

    def _extract_non_param_initializations(self, body, param_names):
        """提取不依赖传入参数的 this.field = value; 语句"""
        results = []
        # 粗略逐行扫描；也能覆盖单行与多行但简单场景
        # 先去掉注释行
        lines = body.split('\n')
        assign_pattern = re.compile(r"\bthis\.(\w+)\s*=\s*(.+?);\s*$")
        param_word_set = set(param_names)
        for raw_line in lines:
            line = raw_line.strip()
            if not line or line.startswith('//') or line.startswith('/*') or line.startswith('*'):
                continue
            m = assign_pattern.search(line)
            if not m:
                continue
            rhs = m.group(2).strip()
            # 如果右值包含任一参数名作为完整单词，则认为依赖参数，跳过
            depends_on_param = False
            for pn in param_word_set:
                if re.search(rf"\b{re.escape(pn)}\b", rhs):
                    depends_on_param = True
                    break
            if depends_on_param:
                continue
            # 保留原始赋值语句（规范化空格）
            # 使用匹配到的字段与 rhs 重新组装，避免携带前导缩进
            field = m.group(1)
            results.append(f"this.{field} = {rhs};")
        return results
    
    def process_file(self, file_path):
        """处理单个Java文件"""
        print(f"处理文件: {file_path}")
        
        content = self.parse_java_file(file_path)
        if content is None:
            return False
        
        # 检查是否为占位符文件
        if self.is_placeholder_file(content):
            print(f"  跳过占位符文件: {file_path}")
            return False
        
        # 查找所有类
        classes = self.find_classes(content)
        
        if not classes:
            print(f"  未找到类声明: {file_path}")
            return False
        
        modified = False
        new_content = content
        
        # 处理每个类（从后往前处理，避免位置偏移问题）
        for class_info in reversed(classes):
            has_default, has_any = self.has_default_constructor(class_info)
            
            print(f"  类 {class_info['name']}: 空构造函数={'存在' if has_default else '缺失'}")
            
            if not has_default:
                new_content, success = self.add_default_constructor(new_content, class_info)
                if success:
                    print(f"    已添加空构造函数到类 {class_info['name']}")
                    modified = True
                else:
                    print(f"    添加空构造函数失败: {class_info['name']}")
        
        # 如果文件被修改，写回文件
        if modified:
            try:
                with open(file_path, 'w', encoding='utf-8') as f:
                    f.write(new_content)
                print(f"  文件已更新: {file_path}")
                self.modified_files.append(file_path)
                return True
            except Exception as e:
                print(f"  写入文件失败 {file_path}: {e}")
                return False
        
        return False
    
    def process_all_files(self):
        """处理所有Java文件"""
        java_files = self.find_java_files()
        
        if not java_files:
            print("未找到Java文件")
            return
        
        print(f"找到 {len(java_files)} 个Java文件")
        print("=" * 50)
        
        for file_path in java_files:
            try:
                success = self.process_file(file_path)
                self.processed_files.append(file_path)
                print("-" * 30)
            except Exception as e:
                print(f"处理文件失败 {file_path}: {e}")
                print("-" * 30)
        
        # 输出总结
        print("=" * 50)
        print("处理完成!")
        print(f"总共处理文件: {len(self.processed_files)}")
        print(f"修改的文件: {len(self.modified_files)}")
        
        if self.modified_files:
            print("\n修改的文件列表:")
            for file_path in self.modified_files:
                print(f"  - {file_path}")


def main():
    # 设置要处理的根目录
    script_dir = Path(__file__).parent.absolute()
    sd_code_dir = script_dir / "sd-code"
    
    if not sd_code_dir.exists():
        print(f"目录不存在: {sd_code_dir}")
        sys.exit(1)
    
    print("🚀 Java空构造函数自动添加工具")
    print("🎯 扫描所有模型目录下的main文件夹")
    print("=" * 60)
    
    # 获取所有模型目录（二级子目录）
    model_dirs = [d for d in sd_code_dir.iterdir() if d.is_dir()]
    
    if not model_dirs:
        print(f"在 {sd_code_dir} 中未找到模型目录")
        sys.exit(1)
    
    total_processed = 0
    total_modified = 0
    all_main_dirs = []
    
    # 遍历每个模型目录
    for model_dir in sorted(model_dirs):
        print(f"\n📁 处理模型: {model_dir.name}")
        print("-" * 40)
        
        # 在每个模型目录下查找任务目录（如LS, OAGS, OFDS等）
        task_dirs = [d for d in model_dir.iterdir() if d.is_dir()]
        
        for task_dir in sorted(task_dirs):
            main_dir = task_dir / "main"
            
            if main_dir.exists() and main_dir.is_dir():
                # 检查main目录下是否有Java文件
                java_files = list(main_dir.rglob("*.java"))
                
                if java_files:
                    rel_path = main_dir.relative_to(script_dir)
                    all_main_dirs.append(rel_path)
                    print(f"  ✅ 找到: {rel_path} ({len(java_files)} 个Java文件)")
                else:
                    print(f"  ⏭️  跳过: {task_dir.name}/main (无Java文件)")
            else:
                print(f"  ⏭️  跳过: {task_dir.name} (无main目录)")
    
    if not all_main_dirs:
        print("\n❌ 未找到包含Java文件的main目录")
        return
    
    print(f"\n📊 总共找到 {len(all_main_dirs)} 个main目录包含Java文件")
    print("=" * 60)
    
    # 处理每个main目录
    for i, main_dir_path in enumerate(all_main_dirs, 1):
        full_main_dir = script_dir / main_dir_path
        print(f"\n🔄 [{i}/{len(all_main_dirs)}] 处理目录: {main_dir_path}")
        print("-" * 40)
        
        # 创建处理器并执行
        processor = JavaConstructorAdder(full_main_dir)
        processor.process_all_files()
        
        total_processed += len(processor.processed_files)
        total_modified += len(processor.modified_files)
    
    # 输出最终统计
    print("\n" + "=" * 60)
    print("🎉 所有目录处理完成！")
    print(f"📊 总统计:")
    print(f"  📁 处理的main目录: {len(all_main_dirs)}")
    print(f"  📄 处理的Java文件: {total_processed}")
    print(f"  ✏️  修改的Java文件: {total_modified}")


# ----------------------
# 追加增强函数（仅新增，不改原有定义）
# ----------------------
def _enhanced_add_default_constructor(self, content, class_info):
    """增强版：在生成无参构造前，复制有参构造中不依赖参数的初始化"""
    class_name = class_info['name']
    class_content = class_info['content']

    insertion_line, indent = self.find_insertion_point(class_content, class_name)
    if insertion_line == -1:
        return content, False

    constructor_inits = []
    if hasattr(self, '_collect_initializations_from_param_constructors'):
        constructor_inits = self._collect_initializations_from_param_constructors(class_content, class_name) or []

    if constructor_inits:
        inner_indent = indent + ("    ")
        body = "\n".join(f"{inner_indent}{line}" for line in constructor_inits)
        default_constructor = f"\n{indent}public {class_name}() {{\n{body}\n{indent}}}\n"
    else:
        default_constructor = f"\n{indent}public {class_name}() {{\n{indent}}}\n"

    class_lines = class_content.split('\n')
    class_lines.insert(insertion_line, default_constructor.strip())
    new_class_content = '\n'.join(class_lines)
    new_content = content[:class_info['start']] + new_class_content + content[class_info['end']:]
    return new_content, True

# 运行期绑定：用增强函数替换原方法
JavaConstructorAdder.add_default_constructor = _enhanced_add_default_constructor


if __name__ == "__main__":
    main()
