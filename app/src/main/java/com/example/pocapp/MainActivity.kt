package com.example.pocapp

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.core.content.ContextCompat
import com.example.pocapp.ui.theme.POCAppTheme
import com.example.pocapp.ui.theme.White
import org.json.JSONObject
import androidx.compose.ui.text.input.KeyboardType


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val receivedData =
            if (intent.getStringExtra("Transaction").isNullOrBlank()) "" else intent.getStringExtra(
                "Transaction"
            )
        val status = if (intent.getStringExtra("Status")
                .isNullOrBlank()
        ) "" else intent.getStringExtra("Status")
        val tstatus = if (intent.getStringExtra("transactionStatus")
                .isNullOrBlank()
        ) "" else intent.getStringExtra("transactionStatus")
        val description =
            if (intent.getStringExtra("description").isNullOrBlank()) "" else intent.getStringExtra(
                "description"
            )

        val json = JSONObject();
        window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
        setContent {
            if (!receivedData.isNullOrEmpty()) {
                DialogExamples(json.toString())
            }
            POCAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = White
                ) {
                }
            }

            MyApp()
        }
    }
}

@Composable
fun DialogExamples(receivedData: String) {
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
                    if (receivedData.contains("Cancel")) {
                        Icon(
                            Icons.Default.Warning,
                            contentDescription = "Warning",
                            tint = Color.Red
                        )
                        Text("Transaction Cancel")
                    } else if (receivedData.contains("-1")) {
                        Icon(
                            Icons.Default.Warning,
                            contentDescription = "Warning",
                            tint = Color.Red
                        )
                        Text("Transaction Failed")
                    } else {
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

@OptIn(ExperimentalMaterial3Api::class, ExperimentalComposeUiApi::class)
@Composable
fun MyApp() {
    var amount by remember { mutableStateOf("") }
    var tip by remember { mutableStateOf("") }
    var trxKey by remember { mutableStateOf("") }
    var mExpanded by remember { mutableStateOf(false) }
    val mCities = listOf("SALE", "REFUND", "VOID")
    var mSelectedText by remember { mutableStateOf("") }
    val context = LocalContext.current
    var showDialog by remember { mutableStateOf(false) }
    var dialogMessage by remember { mutableStateOf("") }
    var formSubmitted by remember { mutableStateOf(false) }
    val targetPackageName = "com.sdp.appazul"
    val targetActivityName = "com.sdp.azulcore.AzulActivity"
    val focusManager = LocalFocusManager.current
    val focusRequester = remember { FocusRequester() }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 48.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = "POC App",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            Column(modifier = Modifier.fillMaxWidth(0.9f)) {
                ExposedDropdownMenuBox(
                    expanded = mExpanded,
                    onExpandedChange = {
                        mExpanded = !mExpanded
                    }

                ) {
                    OutlinedTextField(
                        value = mSelectedText,
                        onValueChange = {},
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor()
                            .focusRequester(focusRequester)
                            .onFocusChanged {
                                if (it.isFocused) focusManager.clearFocus()
                            },
                        enabled = true,
                        readOnly = true,
                        singleLine = true,
                        label = { Text("Operation") },
                        placeholder = {
                            if (mSelectedText.isEmpty()) {
                                Text("Choose Operation")
                            }
                        },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = mExpanded)
                        },
                        isError = formSubmitted && mSelectedText.isEmpty()
                    )
                    ExposedDropdownMenu(
                        expanded = mExpanded,
                        onDismissRequest = { mExpanded = false },
                    ) {
                        mCities.forEach { label ->
                            DropdownMenuItem(
                                text = { Text(label) },
                                onClick = {
                                    mSelectedText = label
                                    mExpanded = false
                                    formSubmitted = false
                                },
                                contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                            )
                        }
                    }
                }
            }
            if (mSelectedText.equals("SALE", ignoreCase = true)) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    OutlinedTextField(
                        value = amount,
                        onValueChange = { amount = it },
                        label = { Text("Amount") },
                        placeholder = { Text("0.00") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(
                            onDone = { focusManager.clearFocus() }
                        ),
                        isError = formSubmitted && amount.isEmpty(),
                    )
                    if (formSubmitted && amount.isEmpty()) {
                        Text(
                            text = "Amount cannot be empty.",
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall,
                            textAlign = TextAlign.Left,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 18.dp),
                        )
                    }
                }
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,

                    ) {
                    OutlinedTextField(
                        value = tip,
                        onValueChange = { tip = it },
                        label = { Text("Tip") },
                        placeholder = { Text("0.00") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(
                            onDone = { focusManager.clearFocus() }
                        ),
                        isError = formSubmitted && tip.isEmpty()
                    )
                    if (formSubmitted && tip.isEmpty()) {
                        Text(
                            text = "Tip cannot be empty.",
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall,
                            textAlign = TextAlign.Left,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 18.dp),
                        )
                    }
                }


            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    formSubmitted = true
                    var intent: Intent? = null
                    if (mSelectedText.equals("SALE") && (amount.isEmpty() || tip.isEmpty())) {
                        return@Button
                    }
                    if (mSelectedText.isBlank()) {
                        dialogMessage = "Please select an operation."
                        showDialog = true
                        return@Button
                    }

                    if (mSelectedText.equals("SALE", ignoreCase = true)) {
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
                    } else if (mSelectedText.equals(
                            "REFUND",
                            ignoreCase = true
                        ) || mSelectedText.equals("VOID", ignoreCase = true)
                    ) {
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

                    val secondAppPackageName = "com.sdp.appazul"
                    if (isAppInstalledd(context, secondAppPackageName)) {
                        try {
                            if (intent != null) {
                                ContextCompat.startActivity(context, intent, null)
                            } else {
                                dialogMessage = "Intent setup failed for this operation."
                                showDialog = true
                            }
                        } catch (e: Exception) {
                            dialogMessage = "An error occurred launching the app."
                            showDialog = true
                        }
                    } else {
                        dialogMessage = "The target app is not installed."
                        showDialog = true
                    }

                },
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .height(56.dp)
            ) {
                Text(
                    text = "Execute ${mSelectedText.uppercase()}",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
    if (showDialog) {
        ErrorDialog(message = dialogMessage, onDismiss = { showDialog = false })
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
        true
    } catch (e: PackageManager.NameNotFoundException) {
        false
    }
}
