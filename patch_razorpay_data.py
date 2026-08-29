import re

# 1. Update MainActivity
with open('/app/applet/app/src/main/java/com/example/MainActivity.kt', 'r') as f:
    main_activity = f.read()

main_activity = main_activity.replace(
    'import com.razorpay.PaymentResultListener',
    'import com.razorpay.PaymentResultWithDataListener\nimport com.razorpay.PaymentData'
)

main_activity = main_activity.replace(
    'class MainActivity : ComponentActivity(), PaymentResultListener {',
    'class MainActivity : ComponentActivity(), PaymentResultWithDataListener {'
)

old_success = 'override fun onPaymentSuccess(razorpayPaymentID: String?) {\n        viewModel.onRazorpaySuccess(razorpayPaymentID)\n    }'
new_success = 'override fun onPaymentSuccess(razorpayPaymentID: String?, paymentData: PaymentData?) {\n        viewModel.onRazorpaySuccess(razorpayPaymentID, paymentData)\n    }'
main_activity = main_activity.replace(old_success, new_success)

old_error = 'override fun onPaymentError(code: Int, response: String?) {\n        viewModel.onRazorpayError(code, response)\n    }'
new_error = 'override fun onPaymentError(code: Int, response: String?, paymentData: PaymentData?) {\n        viewModel.onRazorpayError(code, response, paymentData)\n    }'
main_activity = main_activity.replace(old_error, new_error)

with open('/app/applet/app/src/main/java/com/example/MainActivity.kt', 'w') as f:
    f.write(main_activity)

# 2. Update StoryViewModel
with open('/app/applet/app/src/main/java/com/example/StoryViewModel.kt', 'r') as f:
    view_model = f.read()

view_model = view_model.replace(
    'import com.razorpay.Checkout',
    'import com.razorpay.Checkout\nimport com.razorpay.PaymentData'
)

old_vm_success = 'fun onRazorpaySuccess(paymentId: String?) {'
new_vm_success = 'fun onRazorpaySuccess(paymentId: String?, paymentData: PaymentData?) {'
view_model = view_model.replace(old_vm_success, new_vm_success)

old_vm_error = 'fun onRazorpayError(code: Int, response: String?) {'
new_vm_error = 'fun onRazorpayError(code: Int, response: String?, paymentData: PaymentData?) {'
view_model = view_model.replace(old_vm_error, new_vm_error)

with open('/app/applet/app/src/main/java/com/example/StoryViewModel.kt', 'w') as f:
    f.write(view_model)
