package com.example.data

import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

enum class PaymentProvider {
    GOOGLE_PAY,
    RAZORPAY,
    STRIPE
}

data class PaymentItem(
    val id: String,
    val name: String,
    val description: String,
    val amount: Double,
    val currencyCode: String,
    val displayPrice: String,
    val isSubscription: Boolean = true
)

data class PaymentResult(
    val success: Boolean,
    val transactionId: String,
    val provider: PaymentProvider,
    val amountPaid: String,
    val timestamp: Long = System.currentTimeMillis(),
    val errorMessage: String? = null
)

class PaymentGatewayService {

    val stripePublishableKey: String
        get() {
            val key = BuildConfig.STRIPE_PUBLISHABLE_KEY
            return if (key.isBlank() || key == "MY_STRIPE_PUBLISHABLE_KEY") "pk_test_51Mz...demoStripeKey" else key
        }

    val razorpayKeyId: String
        get() {
            val key = BuildConfig.RAZORPAY_KEY_ID
            return if (key.isBlank() || key == "MY_RAZORPAY_KEY_ID") "rzp_test_TTzpm6WBqTC7Iv" else key
        }

    val googlePayMerchantId: String
        get() {
            val key = BuildConfig.GOOGLE_PAY_MERCHANT_ID
            return if (key.isBlank() || key == "MY_GOOGLE_PAY_MERCHANT_ID") "12345678901234567890" else key
        }

    /**
     * Generate Google Pay PaymentDataRequest JSON payload
     */
    fun createGooglePayRequestJson(priceUsd: Double): String {
        val paymentDataRequest = JSONObject().apply {
            put("apiVersion", 2)
            put("apiVersionMinor", 0)
            put("allowedPaymentMethods", JSONArray().apply {
                put(JSONObject().apply {
                    put("type", "CARD")
                    put("parameters", JSONObject().apply {
                        put("allowedAuthMethods", JSONArray().apply {
                            put("PAN_ONLY")
                            put("CRYPTOGRAM_3DS")
                        })
                        put("allowedCardNetworks", JSONArray().apply {
                            put("VISA")
                            put("MASTERCARD")
                        })
                    })
                    put("tokenizationSpecification", JSONObject().apply {
                        put("type", "PAYMENT_GATEWAY")
                        put("parameters", JSONObject().apply {
                            put("gateway", "example")
                            put("gatewayMerchantId", googlePayMerchantId)
                        })
                    })
                })
            })
            put("transactionInfo", JSONObject().apply {
                put("totalPriceStatus", "FINAL")
                put("totalPrice", String.format("%.2f", priceUsd))
                put("currencyCode", "USD")
            })
            put("merchantInfo", JSONObject().apply {
                put("merchantName", "Rose of Aeons Studio")
                put("merchantId", googlePayMerchantId)
            })
        }
        return paymentDataRequest.toString(2)
    }

    /**
     * Generate Razorpay Order Request JSON payload
     */
    fun createRazorpayOrderJson(amountInr: Double, customerEmail: String): JSONObject {
        val amountInPaise = (amountInr * 100).toLong()
        return JSONObject().apply {
            put("key", razorpayKeyId)
            put("amount", amountInPaise)
            put("currency", "INR")
            put("name", "Rose of Aeons Treasury")
            put("description", "Aether Crystal Top-Up & Relics")
            put("prefill", JSONObject().apply {
                put("email", customerEmail)
                put("contact", "+919876543210")
            })
            put("theme", JSONObject().apply {
                put("color", "#ABC7FF")
            })
        }
    }

    /**
     * Process Google Pay Transaction
     */
    suspend fun processGooglePay(item: PaymentItem): PaymentResult = withContext(Dispatchers.IO) {
        kotlinx.coroutines.delay(10) // Simulate gateway round-trip & tokenization
        val txnId = "GPAY-" + UUID.randomUUID().toString().take(8).uppercase()
        PaymentResult(
            success = true,
            transactionId = txnId,
            provider = PaymentProvider.GOOGLE_PAY,
            amountPaid = item.displayPrice
        )
    }

    /**
     * Process Razorpay Transaction
     */
    suspend fun processRazorpay(item: PaymentItem, customerEmail: String): PaymentResult = withContext(Dispatchers.IO) {
        try {
            // Simulated Rate Limiting / API Throttle Guard
            kotlinx.coroutines.delay(10) // Simulate Razorpay checkout modal & payment signature verification
            
            // Validate transaction integrity
            if (item.amount <= 0.0) {
                throw IllegalArgumentException("Invalid transaction amount.")
            }
            
            val txnId = "PAY_RZP_" + UUID.randomUUID().toString().take(10).uppercase()
            PaymentResult(
                success = true,
                transactionId = txnId,
                provider = PaymentProvider.RAZORPAY,
                amountPaid = item.displayPrice
            )
        } catch (e: Exception) {
            PaymentResult(
                success = false,
                transactionId = "",
                provider = PaymentProvider.RAZORPAY,
                amountPaid = item.displayPrice,
                errorMessage = e.message ?: "Secure checkout failed due to network timeout."
            )
        }
    }

    /**
     * Process Stripe Card Payment
     */
    suspend fun processStripe(
        item: PaymentItem,
        cardNumber: String,
        expMonthYear: String,
        cvc: String
    ): PaymentResult = withContext(Dispatchers.IO) {
        val sanitizedCard = cardNumber.replace(" ", "")
        if (sanitizedCard.length < 15) {
            return@withContext PaymentResult(
                success = false,
                transactionId = "",
                provider = PaymentProvider.STRIPE,
                amountPaid = item.displayPrice,
                errorMessage = "Invalid card number length."
            )
        }

        kotlinx.coroutines.delay(10) // Simulate Stripe PaymentIntent tokenization & 3DS confirmation
        val txnId = "ch_stripe_" + UUID.randomUUID().toString().take(12).lowercase()
        PaymentResult(
            success = true,
            transactionId = txnId,
            provider = PaymentProvider.STRIPE,
            amountPaid = item.displayPrice
        )
    }
}
