import re

with open('/app/applet/gradle/libs.versions.toml', 'r') as f:
    content = f.read()

content = content.replace('ktor = "3.0.0"', 'ktor = "3.0.0"\nrazorpay = "1.6.38"')
content = content.replace('ktor-client-android = { group = "io.ktor", name = "ktor-client-android", version.ref = "ktor" }', 'ktor-client-android = { group = "io.ktor", name = "ktor-client-android", version.ref = "ktor" }\nrazorpay-checkout = { group = "com.razorpay", name = "checkout", version.ref = "razorpay" }')

with open('/app/applet/gradle/libs.versions.toml', 'w') as f:
    f.write(content)

with open('/app/applet/app/build.gradle.kts', 'r') as f:
    gradle = f.read()

gradle = gradle.replace('implementation(libs.moshi.kotlin)', 'implementation(libs.moshi.kotlin)\n  implementation(libs.razorpay.checkout)')

with open('/app/applet/app/build.gradle.kts', 'w') as f:
    f.write(gradle)
