import re

with open('/app/applet/app/src/main/java/com/example/StoryViewModel.kt', 'r') as f:
    vm = f.read()

old_block = """                // 2. Make the Retrofit POST request to your backend
                // Uncomment this when your backend URL is configured in RetrofitClient!
                /*
                val response = com.example.data.RetrofitClient.api.verifyPayment(request)
                if (!response.success) {
                    throw Exception(response.message ?: "Server rejected the payment signature")
                }
                */"""

new_block = """                // 2. Make the Retrofit POST request to your backend
                val response = com.example.data.RetrofitClient.api.verifyPayment(request)
                if (!response.success) {
                    throw Exception(response.message ?: "Server rejected the payment signature")
                }"""

vm = vm.replace(old_block, new_block)

with open('/app/applet/app/src/main/java/com/example/StoryViewModel.kt', 'w') as f:
    f.write(vm)
