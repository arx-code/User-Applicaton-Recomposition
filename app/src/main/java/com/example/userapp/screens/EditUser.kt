package com.example.userapp.screens

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.userapp.api.DataManager
import com.example.userapp.model.User
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import kotlinx.coroutines.launch



@Composable
fun EditUser(user: User) {

    val scope = rememberCoroutineScope()
    val context = LocalContext.current


    BackHandler {
        scope.launch {
            DataManager.backToDetails(user.id)
        }
    }

    var name by remember { mutableStateOf(user.name) }
    var age by remember { mutableStateOf(user.age.toString()) }
    var city by remember { mutableStateOf(user.city) }


    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center){
    Card(modifier = Modifier.wrapContentSize()) {
        Column(
            modifier = Modifier
                .wrapContentSize()
                .padding(16.dp), // Removed incorrect internal .align() call
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Edit User",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.align(Alignment.CenterHorizontally)
                    .padding(bottom = 8.dp)
            )

            //fix user id to locate user on DB
            Text(
                text = "ID Of User : ${user.id}",
                style = MaterialTheme.typography.titleSmall,
                textAlign = TextAlign.Start
            )


            TextInputFiled(label = "User Name", inputFiled = name, onValueChange = { name = it })

            TextInputFiled(label = "Age Of User", inputFiled = age, onValueChange = { age = it }, keyboardType = KeyboardType.Number)

            TextInputFiled(label = "City Of User", inputFiled = city, onValueChange = { city = it })


            Button(
                onClick = {
                    scope.launch {
                        DataManager.updateUser(User(id = user.id, name = name, city = city, age = age.toInt()))
                        Toast.makeText(context,"Update success to DB", Toast.LENGTH_SHORT).show()
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Blue),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.align(Alignment.CenterHorizontally),
            ) {
                Text(text = "Update to DB", fontWeight = FontWeight.Bold, color = Color.White)
            }

        }
    }
}
}

@Composable
fun TextInputFiled(label: String, inputFiled: String, onValueChange:(String)-> Unit,keyboardType: KeyboardType= KeyboardType.Text){

    TextField(value = inputFiled,
        onValueChange = onValueChange,
        label = {Text(text = label)},
        textStyle = MaterialTheme.typography.titleSmall,
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType
        ))
}