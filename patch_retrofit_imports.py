with open('/app/applet/app/src/main/java/com/example/data/RazorpayVerificationApi.kt', 'r') as f:
    lines = f.readlines()

imports = []
code = []

for line in lines:
    if line.startswith('import '):
        imports.append(line)
    else:
        code.append(line)

final_lines = [code[0]] + imports + code[1:]

with open('/app/applet/app/src/main/java/com/example/data/RazorpayVerificationApi.kt', 'w') as f:
    f.writelines(final_lines)
