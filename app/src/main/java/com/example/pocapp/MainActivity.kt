package com.example.pocapp

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import android.view.WindowManager
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.toSize
import androidx.compose.ui.window.Dialog
import androidx.core.content.ContextCompat
import androidx.core.content.ContextCompat.startActivity
import androidx.core.net.toUri
import com.example.pocapp.ui.theme.POCAppTheme
import org.json.JSONObject


data class LoginData(
    var opr: String,
)



class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val receivedData = if (intent.getStringExtra("Transaction").isNullOrBlank()) "" else intent.getStringExtra("Transaction")
        val status = if (intent.getStringExtra("Status").isNullOrBlank()) "" else intent.getStringExtra("Status")
        val tstatus = if (intent.getStringExtra("transactionStatus").isNullOrBlank()) "" else intent.getStringExtra("transactionStatus")
        val description = if (intent.getStringExtra("description").isNullOrBlank()) "" else intent.getStringExtra("description")

        val json = JSONObject();
        json.put("Status",status)
        json.put("transactionStatus",tstatus)
        json.put("description",description)
        Toast.makeText(this, json.toString(), Toast.LENGTH_SHORT).show()

        window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
        setContent {
            if (!receivedData.isNullOrEmpty()){
                //val obj = JSONObject(receivedData)
                DialogExamples(json.toString())
            }
            POCAppTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background

                ) {
                }
            }

            MyApp()
        }
    }
}

@Composable
fun  DialogExamples(receivedData: String) {
    var data by remember { mutableStateOf<String?>("") }
    data = receivedData
    var showDialog by remember { mutableStateOf(data != null) }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = {
                showDialog = false
                data = null
            },
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if(receivedData.contains("Cancel")) {
                        Icon(
                            Icons.Default.Warning,
                            contentDescription = "Warning",
                            tint = Color.Red
                        )
                        Text("Transaction Cancel")
                    }
                    else if (receivedData.contains("-1")) {
                        Icon(
                            Icons.Default.Warning,
                            contentDescription = "Warning",
                            tint = Color.Red
                        )
                        Text("Transaction Failed")
                    }
                    else {
                        Icon(
                            Icons.Default.CheckCircle,
                            contentDescription = "Check",
                            tint = Color.Green
                        )
                        Text("Transaction Successful")
                    }

                }
            },
            text = {
                Column {

                    Text(data!!)
//                Text("Status: ${receivedData.getJSONObject("Transaction").getInt("status")}")
//                Text(
//                    "Operation: ${
//                        receivedData.getJSONObject("Transaction").getString("operation")
//                    }"
//                )
//                Text(
//                    "Date: ${
//                        receivedData.getJSONObject("Transaction").getString("date")
//                    }"
//                )
//                //Text("Date: ${receivedData.getJSONObject("Transaction").getString("date")}")
//                Text("Amount: ${receivedData.getJSONObject("Transaction").getDouble("amount")}")
//                Text(
//                    "TipAmount: ${
//                        receivedData.getJSONObject("Transaction").getDouble("tip_amount")
//                    }"
//                )
//                Text("Currency: ${receivedData.getJSONObject("Transaction").getString("currency")}")
//                Text(
//                    "Voidable: ${
//                        receivedData.getJSONObject("Transaction").getBoolean("voidable")
//                    }"
//                )
//                Text(
//                    "RefundableAmount: ${
//                        receivedData.getJSONObject("Transaction").getDouble("refundable_amount")
//                    }"
//                )
//                Text("ScaType: ${receivedData.getJSONObject("Transaction").getBoolean("sca_type")}")
//                Text(
//                    "RetrievalReferenceNumber: ${
//                        receivedData.getJSONObject("Transaction")
//                            .getString("retrieval_reference_number")
//                    }"
//                )
//                Text(
//                    "AccountNumber: ${
//                        receivedData.getJSONObject("Transaction").getString("account_number")
//                    }"
//                )
//                Text(
//                    "SurchargeAmount: ${
//                        receivedData.getJSONObject("Transaction").getDouble("surcharge_amount")
//                    }"
//                )
//                Text(
//                    "TransactionKey: ${
//                        receivedData.getJSONObject("Transaction").getString("transaction_key")
//                    }"
//                )
//                Text("Stan: ${receivedData.getJSONObject("Transaction").getString("stan")}")
//                Text(
//                    "AuthCode: ${
//                        receivedData.getJSONObject("Transaction").getString("auth_code")
//                    }"
//                )
//                Text(
//                    "ApplicationID: ${
//                        receivedData.getJSONObject("Transaction").getString("application_id")
//                    }"
//                )
//                Text("Card: ${receivedData.getJSONObject("Transaction").getString("card")}")
//                Text(
//                    "CardType: ${
//                        receivedData.getJSONObject("Transaction").getString("card_type")
//                    }"
//                )

            }
            },
            confirmButton = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    TextButton(
                        onClick = {
                            showDialog = false
                            data = null
                        }
                    ) {
                        Text("OK")
                    }
                }
            },
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyApp() {
    var dataFromApp2 by remember { mutableStateOf<String?>(null) }
    var amount by remember { mutableStateOf("") }
    var tip by remember { mutableStateOf("") }
    var trxKey by remember { mutableStateOf("") }
    var mExpanded by remember { mutableStateOf(false) }
    val mCities = listOf("SALE","REFUND","VOID")
    var mSelectedText by remember { mutableStateOf("") }
    val context = LocalContext.current
    var mTextFieldSize by remember { mutableStateOf(Size.Zero)}
    val icon = if (mExpanded)
        Icons.Filled.KeyboardArrowUp
    else
        Icons.Filled.KeyboardArrowDown

    var showDialog by remember { mutableStateOf(false) }
    var dialogMessage by remember { mutableStateOf("") }

    val openApp2 = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == ComponentActivity.RESULT_OK) {
            dataFromApp2 = result.data?.getStringExtra("Transaction")
            dataFromApp2?.let { Log.i("response_key", it)
            }
        }
    }
    Box(modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center){
        Column (
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
                ){
                val targetPackageName = "com.sdp.appazul"
                val targetActivityName = "com.sdp.appazul.activities.home.MainMenuActivity"
                Column(
                    Modifier
                        .padding(30.dp)
                        .clickable { mExpanded = !mExpanded }) {

                    TextField(
                        value = mSelectedText,
                        onValueChange = { mSelectedText = it },
                        modifier = Modifier
                            .background(Color.White)
                            .onGloballyPositioned { coordinates ->
                                mTextFieldSize = coordinates.size.toSize()
                            },
                        label = {Text("Operations")},
                        trailingIcon = {
                            Icon(icon,"contentDescription",
                                Modifier.clickable { mExpanded = !mExpanded })
                        }
                    )
                    DropdownMenu(
                        expanded = mExpanded,
                        onDismissRequest = { mExpanded = false },
                        modifier = Modifier
                            .width(with(LocalDensity.current){mTextFieldSize.width.toDp()})
                    ) {
                        mCities.forEach { label ->
                            DropdownMenuItem(
                                onClick = {
                                    mSelectedText = label
                                    mExpanded = false
                                },
                                text = label
                            )
                        }
                    }
                }

            if (mSelectedText.equals("SALE")){
                TextField(
                    value = amount,
                    onValueChange = { amount = it },
                    modifier = Modifier
                        .padding(16.dp),
                    label = { Text("Amount") }
                )

                TextField(
                    value = tip,
                    onValueChange = { tip = it },
                    modifier = Modifier
                        .padding(16.dp),
                    label = { Text("Tip") }
                )
            }

//            else if(mSelectedText.equals("REFUND")){
//                TextField(
//                    value = trxKey,
//                    onValueChange = { trxKey = it },
//                    modifier = Modifier
//                        .padding(16.dp),
//                    label = { Text("Transaction Key") }
//                )
//            }

            Button(onClick = {
                var intent = Intent()
                if(mSelectedText == "SALE"){
                    intent = Intent().apply {
                        setPackage(targetPackageName)
                        setClassName(targetPackageName, targetActivityName)
                        putExtra("returnPackageName", "com.example.pocapp")
                        putExtra("returnActivityName", "com.example.pocapp.ResultActivity")
                        putExtra("isReqFromPOC", "true")
                        putExtra("operation", mSelectedText)
                        putExtra("amount", amount)
                        putExtra("tip", tip)
                        type = "text/json"
                    }
                }else if(mSelectedText == "REFUND"){
                    intent = Intent().apply {
                    setPackage(targetPackageName)
                    setClassName(targetPackageName, targetActivityName)
                    putExtra("returnPackageName", "com.example.pocapp")
                    putExtra("returnActivityName", "com.example.pocapp.ResultActivity")
                    putExtra("isReqFromPOC", "true")
                    putExtra("operation", mSelectedText)
                    putExtra("transactionKey", trxKey)
                    type = "text/json"
                }
            }
//                if(isAppInstalled(context, targetPackageName)){
//                    openApp2.launch(intent)
//                }else{
//                    val webUrl = "https://play.google.com/store/apps/details?id=com.sdp.appazul&hl=en&gl=US"
//                    val webIntent = Intent(Intent.ACTION_VIEW, webUrl.toUri())
//                    startActivity(context, webIntent, null)
//                }
                val secondAppPackageName = "com.sdp.appazul"  // Package name of the second app
                if (isAppInstalledd(context, secondAppPackageName)) {
                    try {
                        val intent = context.packageManager.getLaunchIntentForPackage(secondAppPackageName)
                        if (intent != null) {
                            ContextCompat.startActivity(context, intent, null)
                        } else {
                            dialogMessage = "The functionality is not available in the second app."
                            showDialog = true
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                        dialogMessage = "An error occurred while trying to open the second app."
                        showDialog = true
                    }
                } else {
                    dialogMessage = "The second app is not installed. Please install it to access this functionality."
                    showDialog = true
                }
            }){
                Text(
                    text = "Make a Payment",
                )
            }
        }
    }
    if (showDialog) {
        ErrorDialog(message = dialogMessage, onDismiss = { showDialog = false })
    }
}
@Composable
fun DropdownMenuItem(onClick: () -> Unit, text:String) {
       Column(modifier = Modifier
           .fillMaxSize()
           .clickable { onClick() }) {
           Text(
               text = text,
               fontSize = 12.sp,
               lineHeight = 14.sp,
               color = Color.Gray,
               modifier = Modifier.padding(8.dp)
           )
       }
}

fun isAppInstalled(context: Context, packageName: String): Boolean {
    val packageManager = context.packageManager
    val intent = Intent(Intent.ACTION_MAIN)
    intent.setPackage(packageName)
    val resolveInfoList = packageManager.queryIntentActivities(intent, 0)
    return resolveInfoList.isNotEmpty()
}


@Composable
fun ErrorDialog(message: String, onDismiss: () -> Unit) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier.padding(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Text(text = message)
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = onDismiss,
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("OK")
                }
            }
        }
    }
}


fun isAppInstalledd(context: Context, packageName: String): Boolean {
    val packageManager: PackageManager = context.packageManager
    return try {
        packageManager.getPackageInfo(packageName, PackageManager.GET_ACTIVITIES)
        true // App is installed
    } catch (e: PackageManager.NameNotFoundException) {
        false // App is not installed
    }
}



