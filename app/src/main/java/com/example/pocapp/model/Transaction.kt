import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Transaction(
    @SerialName("status")
    val status: Int,
    @SerialName("operation")
    val operation: String?,
    @SerialName("add_date")
    val addDate: String?,
    @SerialName("amount")
    val amount: Int,
    @SerialName("tip_amount")
    val tipAmount: Int,
    @SerialName("currency")
    val currency: String?,
    @SerialName("voidable")
    val voidable: Boolean,
    @SerialName("refundable_amount")
    val refundableAmount: Int,
    @SerialName("sca_type")
    val scaType: Boolean,
    @SerialName("retrieval_reference_number")
    val retrievalReferenceNumber: String?,
    @SerialName("account_number")
    val accountNumber: String?,
    @SerialName("surcharge_amount")
    val surchargeAmount: Int,
    @SerialName("transaction_key")
    val transactionKey: String?,
    @SerialName("stan")
    val stan: String?,
    @SerialName("authCode")
    val authCode: String?,
    @SerialName("application_id")
    val applicationId: String?,
    @SerialName("card")
    val card: String?,
    @SerialName("card_type")
    val cardType: String?
)