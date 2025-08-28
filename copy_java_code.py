#!/usr/bin/env python3
"""
自动化脚本：将有效Java代码复制到占位符文件

该脚本的功能：
1. 扫描所有main目录下的Java文件
2. 识别占位符文件和包含实际代码的文件
3. 智能匹配并复制代码到占位符文件
"""

import os
import re
import sys
import shutil
from pathlib import Path
from collections import defaultdict


class JavaCodeCopier:
    def __init__(self, base_directory):
        self.base_directory = Path(base_directory)
        self.placeholder_files = []
        self.source_files = []
        self.copied_files = []
        
    def is_placeholder_file(self, content):
        """检查是否为占位符文件"""
        # 检查常见的占位符模式
        placeholder_patterns = [
            "<Your Java code here>",
            "Your Java code here",
            "// TODO: Implement",
            "/* TODO: Implement",
        ]
        
        content_clean = content.strip()
        
        # 如果文件几乎为空或只包含注释
        if len(content_clean) < 50:
            return True
            
        # 检查是否包含占位符文本
        for pattern in placeholder_patterns:
            if pattern in content:
                return True
                
        # 检查是否只包含编译错误日志
        if "=== COMPILE LOG ===" in content and "错误:" in content:
            lines = content.split('\n')
            non_comment_lines = [line for line in lines 
                               if line.strip() and 
                               not line.strip().startswith('//') and
                               not line.strip().startswith('/*') and
                               not line.strip().startswith('*') and
                               not '=== COMPILE LOG ===' in line and
                               not '错误:' in line]
            if len(non_comment_lines) <= 2:  # 只有很少的实际代码行
                return True
        
        return False
    
    def has_valid_java_code(self, content):
        """检查是否包含有效的Java代码"""
        if self.is_placeholder_file(content):
            return False
            
        # 检查是否包含Java关键词和结构
        java_indicators = [
            r'\bclass\s+\w+',
            r'\binterface\s+\w+',
            r'\benum\s+\w+',
            r'\bpublic\s+',
            r'\bprivate\s+',
            r'\bprotected\s+',
            r'\bstatic\s+',
            r'import\s+[\w.]+;'
        ]
        
        for pattern in java_indicators:
            if re.search(pattern, content):
                return True
                
        return False
    
    def scan_all_files(self):
        """扫描所有Java文件，分类为占位符文件和源文件"""
        print("🔍 扫描所有Java文件...")
        
        # 查找所有main目录
        main_dirs = []
        for root, dirs, files in os.walk(self.base_directory):
            if os.path.basename(root) == "main":
                main_dirs.append(Path(root))
        
        print(f"找到 {len(main_dirs)} 个main目录")
        
        total_files = 0
        placeholder_count = 0
        source_count = 0
        
        for main_dir in main_dirs:
            java_files = list(main_dir.rglob("*.java"))
            total_files += len(java_files)
            
            for java_file in java_files:
                try:
                    with open(java_file, 'r', encoding='utf-8') as f:
                        content = f.read()
                    
                    # 解析文件路径信息
                    rel_path = java_file.relative_to(self.base_directory)
                    path_parts = rel_path.parts
                    
                    if len(path_parts) >= 4:
                        model = path_parts[0]  # e.g., DeepSeek-R1-70b
                        task = path_parts[1]   # e.g., UES
                        sample = path_parts[3] # e.g., sample1
                        
                        file_info = {
                            'path': java_file,
                            'relative_path': rel_path,
                            'model': model,
                            'task': task,
                            'sample': sample,
                            'content': content
                        }
                        
                        if self.is_placeholder_file(content):
                            self.placeholder_files.append(file_info)
                            placeholder_count += 1
                        elif self.has_valid_java_code(content):
                            self.source_files.append(file_info)
                            source_count += 1
                            
                except Exception as e:
                    print(f"❌ 读取文件失败 {java_file}: {e}")
        
        print(f"📊 文件统计:")
        print(f"  📄 总文件数: {total_files}")
        print(f"  📝 占位符文件: {placeholder_count}")
        print(f"  ✅ 有效代码文件: {source_count}")
        print(f"  ⏭️  其他文件: {total_files - placeholder_count - source_count}")
    
    def find_best_match(self, placeholder_info):
        """为占位符文件找到最佳匹配的源文件"""
        target_task = placeholder_info['task']
        target_sample = placeholder_info['sample']
        
        # 匹配策略优先级：
        # 1. 相同任务 + 相同sample
        # 2. 相同任务 + 不同sample
        # 3. 相似任务 + 相同sample
        # 4. 相似任务 + 不同sample
        
        candidates = []
        
        for source_info in self.source_files:
            score = 0
            
            # 任务完全匹配
            if source_info['task'] == target_task:
                score += 100
            # 任务部分匹配（包含相同关键词）
            elif self._tasks_similar(source_info['task'], target_task):
                score += 50
            
            # Sample匹配
            if source_info['sample'] == target_sample:
                score += 20
            
            # 模型匹配（相同模型优先）
            if source_info['model'] == placeholder_info['model']:
                score += 10
            
            if score > 0:
                candidates.append((score, source_info))
        
        if candidates:
            # 返回得分最高的候选
            candidates.sort(key=lambda x: x[0], reverse=True)
            return candidates[0][1]
        
        return None
    
    def _tasks_similar(self, task1, task2):
        """检查两个任务名称是否相似"""
        # 提取任务中的关键词
        def extract_keywords(task_name):
            # 移除常见前缀如R数字_
            clean_name = re.sub(r'^R\d+_', '', task_name)
            # 转换为小写并分割
            return clean_name.lower()
        
        keywords1 = extract_keywords(task1)
        keywords2 = extract_keywords(task2)
        
        # 简单的字符串相似度检查
        return keywords1 == keywords2 or keywords1 in keywords2 or keywords2 in keywords1
    
    def copy_code(self, source_info, placeholder_info):
        """将源代码复制到占位符文件"""
        try:
            # 创建备份
            backup_path = placeholder_info['path'].with_suffix('.java.backup')
            shutil.copy2(placeholder_info['path'], backup_path)
            
            # 复制代码
            with open(placeholder_info['path'], 'w', encoding='utf-8') as f:
                f.write(source_info['content'])
            
            return True
            
        except Exception as e:
            print(f"❌ 复制失败: {e}")
            return False
    
    def process_all_files(self):
        """处理所有占位符文件"""
        if not self.placeholder_files:
            print("❌ 未找到占位符文件")
            return
        
        if not self.source_files:
            print("❌ 未找到有效源文件")
            return
        
        print(f"\n🔄 开始处理 {len(self.placeholder_files)} 个占位符文件...")
        print("=" * 60)
        
        success_count = 0
        failed_count = 0
        
        for i, placeholder_info in enumerate(self.placeholder_files, 1):
            print(f"\n[{i}/{len(self.placeholder_files)}] 处理文件:")
            print(f"  📄 目标: {placeholder_info['relative_path']}")
            
            # 查找最佳匹配
            source_info = self.find_best_match(placeholder_info)
            
            if source_info:
                print(f"  ✅ 找到匹配: {source_info['relative_path']}")
                print(f"     任务: {source_info['task']} -> {placeholder_info['task']}")
                print(f"     样本: {source_info['sample']} -> {placeholder_info['sample']}")
                
                # 复制代码
                if self.copy_code(source_info, placeholder_info):
                    print(f"  💾 复制成功!")
                    self.copied_files.append({
                        'target': placeholder_info['relative_path'],
                        'source': source_info['relative_path']
                    })
                    success_count += 1
                else:
                    print(f"  ❌ 复制失败!")
                    failed_count += 1
            else:
                print(f"  ⚠️  未找到匹配的源文件")
                failed_count += 1
        
        # 输出总结
        print("\n" + "=" * 60)
        print("🎉 处理完成!")
        print(f"📊 处理统计:")
        print(f"  ✅ 成功复制: {success_count}")
        print(f"  ❌ 失败/跳过: {failed_count}")
        print(f"  📄 总占位符文件: {len(self.placeholder_files)}")
        
        if self.copied_files:
            print(f"\n📋 成功复制的文件:")
            for copy_info in self.copied_files[:10]:  # 只显示前10个
                print(f"  {copy_info['target']} <- {copy_info['source']}")
            if len(self.copied_files) > 10:
                print(f"  ... 还有 {len(self.copied_files) - 10} 个文件")


def main():
    # 设置要处理的根目录
    script_dir = Path(__file__).parent.absolute()
    sd_code_dir = script_dir / "sd-code"
    
    if not sd_code_dir.exists():
        print(f"❌ 目录不存在: {sd_code_dir}")
        sys.exit(1)
    
    print("🚀 Java代码自动复制工具")
    print("🎯 将有效代码复制到占位符文件")
    print("=" * 60)
    
    # 创建处理器
    copier = JavaCodeCopier(sd_code_dir)
    
    # 扫描所有文件
    copier.scan_all_files()
    
    # 处理文件
    copier.process_all_files()


if __name__ == "__main__":
    main()
