#!/usr/bin/env python3
"""
重复无参构造函数清理器

该脚本能够：
1. 检查Java文件中是否存在重复的无参构造函数
2. 分析有参构造函数中的默认值初始化
3. 删除不正确的无参构造函数，保留正确的
4. 按照智能构造函数分析器的逻辑处理
"""

import os
import re
import sys
from pathlib import Path
from typing import List, Dict, Tuple, Optional


class ConstructorStatement:
    """表示构造函数中的一个语句"""
    def __init__(self, statement: str, uses_parameter: bool, field_name: str = None):
        self.statement = statement.strip()
        self.uses_parameter = uses_parameter
        self.field_name = field_name
    
    def __repr__(self):
        return f"ConstructorStatement('{self.statement}', uses_param={self.uses_parameter})"


class DuplicateConstructorCleaner:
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
    
    def extract_constructor_parameters(self, constructor_signature: str) -> List[str]:
        """提取构造函数参数名"""
        # 匹配参数列表
        param_match = re.search(r'\(([^)]*)\)', constructor_signature)
        if not param_match:
            return []
        
        params_str = param_match.group(1).strip()
        if not params_str:
            return []
        
        parameters = []
        # 分割参数，处理泛型类型
        param_parts = []
        current_part = ""
        bracket_count = 0
        
        for char in params_str:
            if char == '<':
                bracket_count += 1
            elif char == '>':
                bracket_count -= 1
            elif char == ',' and bracket_count == 0:
                param_parts.append(current_part.strip())
                current_part = ""
                continue
            current_part += char
        
        if current_part.strip():
            param_parts.append(current_part.strip())
        
        # 提取每个参数的名称
        for param in param_parts:
            param = param.strip()
            if param:
                # 移除final等修饰符，提取参数名
                words = param.split()
                if len(words) >= 2:
                    param_name = words[-1]  # 最后一个词是参数名
                    parameters.append(param_name)
        
        return parameters
    
    def analyze_constructor_body(self, constructor_body: str, parameters: List[str]) -> List[ConstructorStatement]:
        """分析构造函数体中的语句"""
        statements = []
        
        # 使用正则表达式分割语句，更准确地处理Java语法
        # 匹配 this.field = value; 或 this.field = value 模式
        statement_pattern = r'\s*(this\.\w+\s*=\s*[^;]+;?)'
        matches = re.finditer(statement_pattern, constructor_body)
        
        for match in matches:
            stmt = match.group(1).strip()
            # 确保语句以分号结尾
            if not stmt.endswith(';'):
                stmt += ';'
            
            # 分析这个语句
            uses_param = self.statement_uses_parameters(stmt, parameters)
            field_name = self.extract_field_name(stmt)
            statements.append(ConstructorStatement(stmt, uses_param, field_name))
        
        return statements
    
    def statement_uses_parameters(self, statement: str, parameters: List[str]) -> bool:
        """检查语句是否使用了构造函数参数"""
        if not parameters:
            return False
        
        # 移除字符串字面量，避免误判
        cleaned_stmt = re.sub(r'"[^"]*"', '""', statement)
        cleaned_stmt = re.sub(r"'[^']*'", "''", cleaned_stmt)
        
        for param in parameters:
            # 检查参数是否在赋值操作的右侧被使用
            if re.search(rf'\b{param}\b', cleaned_stmt):
                return True
        
        return False
    
    def extract_field_name(self, statement: str) -> Optional[str]:
        """从赋值语句中提取字段名"""
        # 匹配 this.fieldName = ... 模式
        match = re.match(r'\s*this\.(\w+)\s*=', statement)
        if match:
            return match.group(1)
        return None
    
    def find_classes(self, content: str):
        """查找Java文件中的所有类声明"""
        class_pattern = r'(?:^|\n)\s*(?:public\s+|private\s+|protected\s+|static\s+|final\s+|abstract\s+)*\s*class\s+(\w+)(?:\s+extends\s+\w+)?(?:\s+implements\s+[\w\s,]+)?\s*\{'
        
        classes = []
        matches = re.finditer(class_pattern, content, re.MULTILINE)
        
        for match in matches:
            class_name = match.group(1)
            start_pos = match.start()
            
            # 查找类的完整范围
            brace_count = 0
            class_start = match.end() - 1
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
    
    def find_constructors(self, class_info: Dict) -> Tuple[Optional[Dict], List[Dict]]:
        """查找类中的有参构造函数和所有无参构造函数"""
        class_name = class_info['name']
        class_content = class_info['content']
        
        # 查找所有构造函数 - 修复正则表达式，更准确地匹配
        constructor_pattern = rf'(?:public\s+|private\s+|protected\s+)?\s*{re.escape(class_name)}\s*\([^)]*\)\s*\{{'
        constructors = list(re.finditer(constructor_pattern, class_content))
        
        print(f"      DEBUG: 找到 {len(constructors)} 个构造函数")
        
        parametered_constructor = None
        default_constructors = []
        
        for i, match in enumerate(constructors):
            constructor_signature = match.group(0)
            print(f"      DEBUG: 构造函数 {i+1}: {constructor_signature}")
            
            # 提取参数列表
            params = self.extract_constructor_parameters(constructor_signature)
            print(f"      DEBUG: 参数: {params}")
            
            if params:
                # 有参构造函数
                parametered_constructor = {
                    'signature': constructor_signature,
                    'parameters': params,
                    'start': match.start(),
                    'match': match
                }
                print(f"      DEBUG: 有参构造函数: {match.start()}-{match.end()}")
            else:
                # 无参构造函数
                default_constructors.append({
                    'signature': constructor_signature,
                    'start': match.start(),
                    'match': match
                })
                print(f"      DEBUG: 无参构造函数 {len(default_constructors)}: {match.start()}-{match.end()}")
        
        print(f"      DEBUG: 有参构造函数: {parametered_constructor is not None}")
        print(f"      DEBUG: 无参构造函数数量: {len(default_constructors)}")
        
        return parametered_constructor, default_constructors
    
    def extract_constructor_body(self, class_content: str, constructor_match) -> str:
        """提取构造函数体"""
        start_pos = constructor_match.end() - 1  # 开始大括号位置
        brace_count = 0
        body_start = start_pos + 1
        body_end = len(class_content)
        
        print(f"        DEBUG: 构造函数体提取 - 开始位置: {start_pos}")
        
        # 从开始大括号位置开始查找匹配的结束大括号
        for i in range(start_pos, len(class_content)):
            if class_content[i] == '{':
                brace_count += 1
            elif class_content[i] == '}':
                brace_count -= 1
                if brace_count == 0:
                    body_end = i
                    break
        
        # 提取构造函数体内容
        body_content = class_content[body_start:body_end]
        
        print(f"        DEBUG: 构造函数体内容: '{body_content}'")
        
        # 清理内容，移除注释和空行
        cleaned_lines = []
        for line in body_content.split('\n'):
            line = line.strip()
            if line and not line.startswith('//') and not line.startswith('/*') and not line.startswith('*'):
                cleaned_lines.append(line)
        
        cleaned_content = '\n'.join(cleaned_lines)
        print(f"        DEBUG: 清理后的构造函数体: '{cleaned_content}'")
        
        return cleaned_content
    
    def evaluate_constructor_quality(self, constructor_body: str, required_statements: List[str]) -> Tuple[int, List[str]]:
        """评估构造函数的质量，返回分数和缺失的语句"""
        if not required_statements:
            return 100, []
        
        # 计算包含的必需语句数量
        contained_statements = []
        missing_statements = []
        
        for stmt in required_statements:
            if stmt in constructor_body:
                contained_statements.append(stmt)
            else:
                missing_statements.append(stmt)
        
        # 计算质量分数 (0-100)
        quality_score = int((len(contained_statements) / len(required_statements)) * 100)
        
        return quality_score, missing_statements
    
    def process_class(self, class_info: Dict, file_content: str) -> Tuple[str, bool]:
        """处理单个类"""
        class_name = class_info['name']
        print(f"  分析类: {class_name}")
        
        # 查找构造函数
        parametered_constructor, default_constructors = self.find_constructors(class_info)
        
        if not parametered_constructor:
            print(f"    跳过：没有有参构造函数")
            return file_content, False
        
        if len(default_constructors) <= 1:
            print(f"    跳过：无参构造函数数量正常")
            return file_content, False
        
        print(f"    ⚠️  发现 {len(default_constructors)} 个无参构造函数，需要清理")
        
        # 分析有参构造函数体，找出需要的默认值初始化
        constructor_body = self.extract_constructor_body(class_info['content'], parametered_constructor['match'])
        statements = self.analyze_constructor_body(constructor_body, parametered_constructor['parameters'])
        required_statements = [stmt.statement for stmt in statements if not stmt.uses_parameter]
        
        if not required_statements:
            print(f"    跳过：有参构造函数中没有默认值初始化")
            return file_content, False
        
        print(f"    需要包含的默认值初始化: {len(required_statements)} 个")
        for stmt in required_statements:
            print(f"      - {stmt}")
        
        # 评估每个无参构造函数的质量
        constructor_scores = []
        for i, default_constructor in enumerate(default_constructors):
            default_body = self.extract_constructor_body(class_info['content'], default_constructor['match'])
            quality_score, missing_statements = self.evaluate_constructor_quality(default_body, required_statements)
            
            constructor_scores.append({
                'index': i,
                'constructor': default_constructor,
                'body': default_body,
                'quality_score': quality_score,
                'missing_statements': missing_statements
            })
            
            print(f"      无参构造函数 {i+1}: 质量分数 {quality_score}/100")
            if missing_statements:
                print(f"        缺失: {', '.join(missing_statements)}")
        
        # 找出最佳的无参构造函数（质量分数最高）
        best_constructor = max(constructor_scores, key=lambda x: x['quality_score'])
        print(f"    最佳无参构造函数: 第{best_constructor['index']+1}个 (分数: {best_constructor['quality_score']}/100)")
        
        # 删除其他质量较低的无参构造函数
        constructors_to_remove = [cs for cs in constructor_scores if cs['index'] != best_constructor['index']]
        
        if not constructors_to_remove:
            print(f"    无需删除：所有无参构造函数质量相同")
            return file_content, False
        
        print(f"    需要删除 {len(constructors_to_remove)} 个低质量无参构造函数")
        
        # 从后往前删除，避免位置偏移问题
        modified_content = file_content
        for cs in sorted(constructors_to_remove, key=lambda x: x['index'], reverse=True):
            constructor_to_remove = cs['constructor']
            print(f"      删除第{cs['index']+1}个无参构造函数")
            
            # 找到构造函数的完整范围（包括大括号）
            start_pos = constructor_to_remove['start']
            end_pos = constructor_to_remove['match'].end()
            
            print(f"        DEBUG: 删除范围: {start_pos}-{end_pos}")
            print(f"        DEBUG: 删除前内容: '{modified_content[start_pos:end_pos+50]}'")
            
            # 查找构造函数的结束位置
            brace_count = 0
            for i in range(end_pos - 1, len(modified_content)):
                if modified_content[i] == '{':
                    brace_count += 1
                elif modified_content[i] == '}':
                    brace_count -= 1
                    if brace_count == 0:
                        end_pos = i + 1
                        break
            
            print(f"        DEBUG: 最终删除范围: {start_pos}-{end_pos}")
            print(f"        DEBUG: 要删除的内容: '{modified_content[start_pos:end_pos]}'")
            
            # 删除构造函数
            modified_content = modified_content[:start_pos] + modified_content[end_pos:]
            
            print(f"        DEBUG: 删除后内容长度: {len(modified_content)}")
        
        print(f"    ✅ 已清理重复的无参构造函数")
        return modified_content, True
    
    def process_file(self, file_path: Path) -> bool:
        """处理单个Java文件"""
        print(f"处理文件: {file_path}")
        
        content = self.parse_java_file(file_path)
        if content is None:
            return False
        
        # 检查是否为占位符文件
        if "<Your Java code here>" in content or content.strip() == "":
            print(f"  跳过占位符文件")
            return False
        
        # 查找所有类
        classes = self.find_classes(content)
        
        if not classes:
            print(f"  未找到类声明")
            return False
        
        modified = False
        new_content = content
        
        # 处理每个类（从后往前处理，避免位置偏移）
        for class_info in reversed(classes):
            new_content, class_modified = self.process_class(class_info, new_content)
            if class_modified:
                modified = True
        
        # 写回文件
        if modified:
            try:
                with open(file_path, 'w', encoding='utf-8') as f:
                    f.write(new_content)
                print(f"  ✅ 文件已更新")
                self.modified_files.append(file_path)
                return True
            except Exception as e:
                print(f"  ❌ 写入失败: {e}")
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
    
    # 检查用户指定的目录结构
    target_dirs = [
        script_dir / "sd-code",
        script_dir / "sd+operationNames-code", 
        script_dir / "sd+uml-code"
    ]
    
    print("🧹 重复无参构造函数清理器")
    print("📋 检查并删除重复的无参构造函数，保留质量最高的")
    print("=" * 70)
    
    total_processed = 0
    total_modified = 0
    
    for base_dir in target_dirs:
        if not base_dir.exists():
            print(f"⏭️  目录不存在，跳过: {base_dir}")
            continue
        
        print(f"\n📁 处理目录: {base_dir.name}")
        print("=" * 50)
        
        # 获取所有模型目录
        model_dirs = [d for d in base_dir.iterdir() if d.is_dir()]
        
        for model_dir in sorted(model_dirs):
            print(f"\n🤖 处理模型: {model_dir.name}")
            print("-" * 40)
            
            # 查找任务目录下的main文件夹
            task_dirs = [d for d in model_dir.iterdir() if d.is_dir()]
            
            for task_dir in sorted(task_dirs):
                main_dir = task_dir / "main"
                
                if main_dir.exists() and main_dir.is_dir():
                    # 递归检查main目录及其子目录中是否有Java文件
                    java_files = list(main_dir.rglob("*.java"))
                    
                    if java_files:
                        print(f"  📂 处理: {task_dir.name}/main ({len(java_files)} 个Java文件)")
                        
                        # 创建处理器并执行
                        cleaner = DuplicateConstructorCleaner(main_dir)
                        cleaner.process_all_files()
                        
                        total_processed += len(cleaner.processed_files)
                        total_modified += len(cleaner.modified_files)
                    else:
                        print(f"  ⏭️  跳过: {task_dir.name}/main (无Java文件)")
                else:
                    print(f"  ⏭️  跳过: {task_dir.name} (无main目录)")
    
    # 输出最终统计
    print("\n" + "=" * 70)
    print("🎉 所有目录处理完成！")
    print(f"📊 总统计:")
    print(f"  📄 处理的Java文件: {total_processed}")
    print(f"  ✏️  修改的Java文件: {total_modified}")


if __name__ == "__main__":
    main()
