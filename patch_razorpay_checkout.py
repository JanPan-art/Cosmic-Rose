import re

# 1. Update MainActivity
with open('/app/applet/app/src/main/java/com/example/MainActivity.kt', 'r') as f:
    main_activity = f.read()

main_activity = main_activity.replace(
    'class MainActivity : ComponentActivity() {',
    'import com.razorpay.Checkout\nimport com.razorpay.PaymentResultListener\n\nclass MainActivity : ComponentActivity(), PaymentResultListener {'
)

main_activity = main_activity.replace(
    'super.onCreate(savedInstanceState)',
    'Checkout.preload(applicationContext)\n        super.onCreate(savedInstanceState)'
)

main_activity = main_activity.replace(
    '} // End of else block',
    '} // End of else block\n            }\n        }\n    }\n\n    override fun onPaymentSuccess(razorpayPaymentID: String?) {\n        viewModel.onRazorpaySuccess(razorpayPaymentID)\n    }\n\n    override fun onPaymentError(code: Int, response: String?) {\n        viewModel.onRazorpayError(code, response)\n    }'
)

main_activity = main_activity.replace('} // End of else block\n            }\n        }\n    }\n\n    override fun onPaymentSuccess(razorpayPaymentID: String?) {\n        viewModel.onRazorpaySuccess(razorpayPaymentID)\n    }\n\n    override fun onPaymentError(code: Int, response: String?) {\n        viewModel.onRazorpayError(code, response)\n    }\n            }\n        }\n    }', '} // End of else block\n            }\n        }\n    }\n\n    override fun onPaymentSuccess(razorpayPaymentID: String?) {\n        viewModel.onRazorpaySuccess(razorpayPaymentID)\n    }\n\n    override fun onPaymentError(code: Int, response: String?) {\n        viewModel.onRazorpayError(code, response)\n    }\n')

with open('/app/applet/app/src/main/java/com/example/MainActivity.kt', 'w') as f:
    f.write(main_activity)

# 2. Update StoryViewModel
with open('/app/applet/app/src/main/java/com/example/StoryViewModel.kt', 'r') as f:
    view_model = f.read()

vm_import = 'import android.app.Activity\nimport com.razorpay.Checkout\nimport org.json.JSONObject\n'
view_model = view_model.replace('import androidx.lifecycle.ViewModel', vm_import + 'import androidx.lifecycle.ViewModel')

old_razorpay_func = """    fun executeRazorpayPurchase(item: PaymentItem, email: String, onComplete: (PaymentResult) -> Unit) {
        viewModelScope.launch {
            val res = paymentService.processRazorpay(item, email)
            if (res.success) {
                if (item.isSubscription) _isVipMember.value = true
                _paymentHistory.value = listOf(res) + _paymentHistory.value
            }
            onComplete(res)
        }
    }"""

new_razorpay_func = """    private var pendingPaymentCallback: ((PaymentResult) -> Unit)? = null

    fun startRazorpayCheckout(activity: Activity, item: PaymentItem, email: String, onComplete: (PaymentResult) -> Unit) {
        pendingPaymentCallback = onComplete
        val checkout = Checkout()
        checkout.setKeyID(paymentService.razorpayKeyId)
        try {
            val options = JSONObject()
            options.put("name", "Acme Corp")
            options.put("description", "Credits towards consultation")
            options.put("image", "https://i.imgur.com/3g7nmJC.jpg")
            options.put("theme", JSONObject().apply { put("color", "#53a20e") })
            options.put("currency", "INR")
            options.put("amount", "50000") // 500 INR
            options.put("prefill.email", email)
            options.put("prefill.contact", "9988776655")
            checkout.open(activity, options)
        } catch (e: Exception) {
            e.printStackTrace()
            onComplete(PaymentResult(false, "", PaymentProvider.RAZORPAY, "", errorMessage = e.message))
        }
    }

    fun onRazorpaySuccess(paymentId: String?) {
        _isVipMember.value = true
        val res = PaymentResult(true, paymentId ?: "SUCCESS", PaymentProvider.RAZORPAY, "₹500")
        _paymentHistory.value = listOf(res) + _paymentHistory.value
        pendingPaymentCallback?.invoke(res)
        pendingPaymentCallback = null
    }

    fun onRazorpayError(code: Int, response: String?) {
        val res = PaymentResult(false, "", PaymentProvider.RAZORPAY, "₹500", errorMessage = response)
        pendingPaymentCallback?.invoke(res)
        pendingPaymentCallback = null
    }"""

view_model = view_model.replace(old_razorpay_func, new_razorpay_func)

with open('/app/applet/app/src/main/java/com/example/StoryViewModel.kt', 'w') as f:
    f.write(view_model)

# 3. Update PaymentsScreen
with open('/app/applet/app/src/main/java/com/example/ui/screens/PaymentsScreen.kt', 'r') as f:
    payments = f.read()

payments = payments.replace('import androidx.compose.runtime.*', 'import androidx.compose.runtime.*\nimport androidx.compose.ui.platform.LocalContext\nimport android.app.Activity')

old_click = """                            viewModel.executeRazorpayPurchase(subscriptionPlan, razorpayEmail) { res ->
                                isProcessing = false
                                lastPaymentResult = res
                            }"""

new_click = """                            val activity = context as Activity
                            viewModel.startRazorpayCheckout(activity, subscriptionPlan, razorpayEmail) { res ->
                                isProcessing = false
                                lastPaymentResult = res
                            }"""

payments = payments.replace(old_click, new_click)
payments = payments.replace('var lastPaymentResult by remember { mutableStateOf<PaymentResult?>(null) }', 'var lastPaymentResult by remember { mutableStateOf<PaymentResult?>(null) }\n    val context = LocalContext.current')

with open('/app/applet/app/src/main/java/com/example/ui/screens/PaymentsScreen.kt', 'w') as f:
    f.write(payments)
