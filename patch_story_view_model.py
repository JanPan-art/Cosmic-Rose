import re

with open('/app/applet/app/src/main/java/com/example/StoryViewModel.kt', 'r') as f:
    view_model = f.read()

old_vm_success = """    fun onRazorpaySuccess(paymentId: String?, paymentData: PaymentData?) {
        _isVipMember.value = true
        val res = PaymentResult(true, paymentId ?: "SUCCESS", PaymentProvider.RAZORPAY, "₹500")
        _paymentHistory.value = listOf(res) + _paymentHistory.value
        pendingPaymentCallback?.invoke(res)
        pendingPaymentCallback = null
    }"""

new_vm_success = """    fun onRazorpaySuccess(paymentId: String?, paymentData: PaymentData?) {
        _isVipMember.value = true
        // For demonstration, appending signature info so the user sees we captured it.
        val extraInfo = if (paymentData != null) "\\nOrder: ${paymentData.orderId}\\nSig: ${paymentData.signature}" else ""
        val res = PaymentResult(true, (paymentId ?: "SUCCESS") + extraInfo, PaymentProvider.RAZORPAY, "₹500")
        _paymentHistory.value = listOf(res) + _paymentHistory.value
        pendingPaymentCallback?.invoke(res)
        pendingPaymentCallback = null
    }"""

view_model = view_model.replace(old_vm_success, new_vm_success)

with open('/app/applet/app/src/main/java/com/example/StoryViewModel.kt', 'w') as f:
    f.write(view_model)
