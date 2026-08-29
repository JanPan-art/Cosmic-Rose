with open('/app/applet/app/src/main/java/com/example/data/AuthRepository.kt', 'r') as f:
    text = f.read()

text = text.replace('io.github.jan.supabase.gotrue.auth', 'io.github.jan.supabase.auth.auth')
text = text.replace('io.github.jan.supabase.gotrue.providers.Google', 'io.github.jan.supabase.auth.providers.Google')
text = text.replace('io.github.jan.supabase.gotrue.providers.builtin.IDToken', 'io.github.jan.supabase.auth.providers.builtin.IDToken')

with open('/app/applet/app/src/main/java/com/example/data/AuthRepository.kt', 'w') as f:
    f.write(text)

with open('/app/applet/app/src/main/java/com/example/data/SupabaseClient.kt', 'r') as f:
    text2 = f.read()

text2 = text2.replace('io.github.jan.supabase.gotrue.Auth', 'io.github.jan.supabase.auth.Auth')

with open('/app/applet/app/src/main/java/com/example/data/SupabaseClient.kt', 'w') as f:
    f.write(text2)
