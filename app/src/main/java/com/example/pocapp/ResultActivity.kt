//package com.example.pocapp
//
//import android.widget.RemoteViews.RemoteView
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.width
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material3.Button
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.Icon
//import androidx.compose.material3.IconButton
//import androidx.compose.material3.OutlinedTextField
//import androidx.compose.material3.Text
//import androidx.compose.material3.TextField
//import androidx.compose.material3.TextFieldDefaults
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.rotate
//import androidx.compose.ui.focus.focusRequester
//import androidx.compose.ui.focus.onFocusChanged
//import androidx.compose.ui.platform.testTag
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.text.TextStyle
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import com.example.pocapp.ui.theme.White
//
//@Composable
//fun ResultActivity () {
//    Text(text = "devendra")
//}
//@Preview
//@Composable
//fun RemoteView(){
//    ResultActivity ()
//}
//
//@Composable
//fun DropDwn(
//) {
//    var event = remember {
//        mutableStateOf(false)
//    }
//   Column() {
//       OutlinedTextField(
//           value = {},
//           onValueChange = {
//           },
//           textStyle = TextStyle(
//               color = White,
//               fontSize = 16.sp,
//
//           ),
//           placeholder = {
//             ""
//           },
//           modifier = Modifier
//               .fillMaxWidth()
//               .testTag("text")
//             ,
//           shape = RoundedCornerShape(8.dp),
//
//           trailingIcon = {
//               IconButton(modifier = Modifier,
//                   onClick = {}) {
//                   Icon(
//                       painter = painterResource(id = R.drawable.ic_drop_down),
//                       contentDescription = "DropDown",
//                       modifier = Modifier
//                           .height(24.dp)
//                           .width(24.dp),
//                   )
//               }
//           }
//       )
//
//       Button(onClick = {event.value = !event.value }) {
//           Text(text = "click me",)
//       }
//
//       if (event.value == true) {
//           LazyColumn() {
//               item { getReviews().forEach{a ->  Texting(a.title)}  }
//           }
//       }
//   }
//}
//
//@Composable
//fun Texting (text : String) {
//    Text(text = text)
//}