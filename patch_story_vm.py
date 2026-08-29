with open('/app/applet/app/src/main/java/com/example/StoryViewModel.kt', 'r') as f:
    view_model = f.read()

old_vm_success = """    fun onRazorpaySuccess(paymentId: String?, paymentData: PaymentData?) {
        _isVipMember.value = true
        // For demonstration, appending signature info so the user sees we captured it.
        val extraInfo = if (paymentData != null) "\\nOrder: ${paymentData.orderId}\\nSig: ${paymentData.signature}" else ""
        val res = PaymentResult(true, (paymentId ?: "SUCCESS") + extraInfo, PaymentProvider.RAZORPAY, "₹500")
        _paymentHistory.value = listOf(res) + _paymentHistory.value
        pendingPaymentCallback?.invoke(res)
        pendingPaymentCallback = null
    }"""

new_vm_success = """    fun onRazorpaySuccess(paymentId: String?, paymentData: PaymentData?) {
        // Launch a coroutine to handle the network API call
        viewModelScope.launch {
            try {
                val pId = paymentId ?: paymentData?.paymentId ?: ""
                val oId = paymentData?.orderId ?: ""
                val sig = paymentData?.signature ?: ""

                // 1. Prepare the payload
                val request = com.example.data.RazorpayVerificationRequest(
                    razorpay_payment_id = pId,
                    razorpay_order_id = oId,
                    razorpay_signature = sig
                )

                // 2. Make the Retrofit POST request to your backend
                // Uncomment this when your backend URL is configured in RetrofitClient!
                /*
                val response = com.example.data.RetrofitClient.api.verifyPayment(request)
                if (!response.success) {
                    throw Exception(response.message ?: "Server rejected the payment signature")
                }
                */

                // 3. On success, update UI state
                _isVipMember.value = true
                val extraInfo = "\\nOrder: $oId\\nSig: ${sig.take(15)}..."
                val res = PaymentResult(true, "$pId$extraInfo", PaymentProvider.RAZORPAY, "₹500")
                _paymentHistory.value = listOf(res) + _paymentHistory.value
                pendingPaymentCallback?.invoke(res)
                pendingPaymentCallback = null
            } catch (e: Exception) {
                // Handle network timeout or signature rejection
                val res = PaymentResult(false, "", PaymentProvider.RAZORPAY, "₹500", errorMessage = "Verification failed: ${e.message}")
                pendingPaymentCallback?.invoke(res)
                pendingPaymentCallback = null
            }
        }
    }"""

view_model = view_model.replace(old_vm_success, new_vm_success)

with open('/app/applet/app/src/main/java/com/example/StoryViewModel.kt', 'w') as f:
    f.write(view_model)
