import re

with open('/app/applet/app/build.gradle.kts', 'r') as f:
    build_file = f.read()

build_file = build_file.replace(
    '// implementation(libs.androidx.credentials)\n  // implementation(libs.androidx.credentials.play.services)\n  // implementation(libs.googleid)',
    'implementation(libs.androidx.credentials)\n  implementation(libs.androidx.credentials.play.services)\n  implementation(libs.googleid)'
)

with open('/app/applet/app/build.gradle.kts', 'w') as f:
    f.write(build_file)
