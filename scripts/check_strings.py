import os
import re
import sys
import xml.etree.ElementTree as ET

RES_DIR = "app/src/main/res"
BASE_DIR = "values"
PLACEHOLDER_PATTERN = re.compile(r'%(?:\d+\$)?[sdfo]')

def parse_strings_xml(file_path):
    """解析 strings.xml，返回 {name: (text, placeholders)} 字典"""
    if not os.path.exists(file_path):
        return None
    tree = ET.parse(file_path)
    root = tree.getroot()
    result = {}
    for string_elem in root.findall("string"):
        # 忽略标记为 translatable="false" 的无需翻译字段
        if string_elem.get("translatable") == "false":
            continue
        name = string_elem.get("name")
        # 获取完整文本（包含子节点文本）
        text = "".join(string_elem.itertext()).strip()
        placeholders = sorted(PLACEHOLDER_PATTERN.findall(text))
        result[name] = (text, placeholders)
    return result

def main():
    base_file = os.path.join(RES_DIR, BASE_DIR, "strings.xml")
    base_data = parse_strings_xml(base_file)
    if base_data is None:
        print(f"❌ 基准文件不存在: {base_file}")
        sys.exit(1)

    has_error = False
    # 遍历所有 values-xx 目录
    for folder in sorted(os.listdir(RES_DIR)):
        if not folder.startswith("values-"):
            continue
        target_file = os.path.join(RES_DIR, folder, "strings.xml")
        if not os.path.exists(target_file):
            continue

        target_data = parse_strings_xml(target_file)
        print(f"\n🔍 正在校验 [{folder}/strings.xml] ...")

        # 1. 检查缺失的 Key
        missing_keys = set(base_data.keys()) - set(target_data.keys())
        if missing_keys:
            has_error = True
            print(f"  ❌ 缺失 Key ({len(missing_keys)} 个): {sorted(missing_keys)}")

        # 2. 检查多余的废弃 Key
        extra_keys = set(target_data.keys()) - set(base_data.keys())
        if extra_keys:
            print(f"  ⚠️ 多余 Key ({len(extra_keys)} 个): {sorted(extra_keys)}")

        # 3. 检查格式化占位符是否一致（防止运行时崩溃）
        for key in set(base_data.keys()) & set(target_data.keys()):
            base_ph = base_data[key][1]
            target_ph = target_data[key][1]
            if base_ph != target_ph:
                has_error = True
                print(f"  ❌ 占位符不匹配 [{key}]: 基准为 {base_ph}, 当前为 {target_ph}")

    if has_error:
        print("\n💥 国际化文案校验失败，请修复上述问题后再提交代码！")
        sys.exit(1)
    else:
        print("\n✅ 所有语言资源校验通过！")

if __name__ == "__main__":
    main()