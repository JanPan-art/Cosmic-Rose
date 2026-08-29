with open('/app/applet/app/src/main/java/com/example/Network.kt', 'r') as f:
    text = f.read()

# Extract the class body of NetworkInterceptor
import re
interceptor_match = re.search(r'(class NetworkInterceptor : Interceptor \{.*?\n\})', text, re.DOTALL)
if interceptor_match:
    interceptor_class = interceptor_match.group(1)
    
    # Remove it from its current position
    text = text.replace(interceptor_class, '')
    
    # And place it after all imports
    # Find the last import
    last_import = text.rfind('import java.util.concurrent.TimeUnit')
    if last_import != -1:
        insert_pos = last_import + len('import java.util.concurrent.TimeUnit\n')
        text = text[:insert_pos] + '\n' + interceptor_class + '\n' + text[insert_pos:]

# Remove the scattered imports that I inserted in the middle
text = text.replace('import okhttp3.Interceptor\nimport okhttp3.Response\nimport java.io.IOException\nimport java.net.SocketTimeoutException\nimport android.util.Log', '')

# Prepend them to the top of the file after the package declaration
new_imports = """
import okhttp3.Interceptor
import okhttp3.Response
import java.io.IOException
import java.net.SocketTimeoutException
import android.util.Log
"""
text = text.replace('package com.example', 'package com.example\n' + new_imports)

with open('/app/applet/app/src/main/java/com/example/Network.kt', 'w') as f:
    f.write(text)
