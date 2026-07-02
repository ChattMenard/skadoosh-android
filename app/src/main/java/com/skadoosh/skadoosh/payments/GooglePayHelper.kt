package com.skadoosh.skadoosh.payments

import android.app.Activity
import com.google.android.gms.wallet.*
import org.json.JSONArray
import org.json.JSONObject

class GooglePayHelper(private val activity: Activity) {
    
    private val paymentsClient: PaymentsClient by lazy {
        Wallet.getPaymentsClient(
            activity,
            Wallet.WalletOptions.Builder()
                .setEnvironment(WalletConstants.ENVIRONMENT_TEST)
                .build()
        )
    }
    
    fun isReadyToPay(callback: (Boolean) -> Unit) {
        val request = IsReadyToPayRequestBuilder()
            .addAllowedPaymentMethods(ALLOWED_PAYMENT_METHODS)
            .build()
        
        paymentsClient.isReadyToPay(request)
            .addOnSuccessListener { result ->
                callback(result)
            }
            .addOnFailureListener { e ->
                callback(false)
            }
    }
    
    fun requestPayment(price: String, callback: (PaymentData?) -> Unit) {
        val paymentDataRequestJson = createPaymentDataRequest(price)
        
        val request = PaymentDataRequest.fromJson(paymentDataRequestJson.toString())
        
        paymentsClient.loadPaymentData(request)
            .addOnSuccessListener { paymentData ->
                callback(paymentData)
            }
            .addOnFailureListener { e ->
                callback(null)
            }
    }
    
    private fun createPaymentDataRequest(price: String): JSONObject {
        return JSONObject().apply {
            put("apiVersion", 2)
            put("apiVersionMinor", 0)
            put("merchantInfo", JSONObject().apply {
                put("merchantName", "Skadoosh")
            })
            put("allowedPaymentMethods", JSONArray().apply {
                put(JSONObject().apply {
                    put("type", "CARD")
                    put("parameters", JSONObject().apply {
                        put("allowedAuthMethods", JSONArray(listOf("PAN_ONLY", "CRYPTOGRAM_3DS")))
                        put("allowedCardNetworks", JSONArray(listOf("VISA", "MASTERCARD")))
                        put("billingAddressRequired", true)
                        put("billingAddressParameters", JSONObject().apply {
                            put("format", "FULL")
                        })
                    })
                    put("tokenizationSpecification", JSONObject().apply {
                        put("type", "PAYMENT_GATEWAY")
                        put("parameters", JSONObject().apply {
                            put("gateway", "example")
                            put("gatewayMerchantId", "exampleGatewayMerchantId")
                        })
                    })
                })
            })
            put("transactionInfo", JSONObject().apply {
                put("totalPrice", price)
                put("totalPriceStatus", "FINAL")
                put("currencyCode", "USD")
            })
        }
    }
    
    companion object {
        private const val ALLOWED_PAYMENT_METHODS = "CARD,CRYPTOGRAM_3DS"
    }
}
