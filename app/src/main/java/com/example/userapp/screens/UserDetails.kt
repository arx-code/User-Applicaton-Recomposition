package com.example.userapp.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.fontResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.userapp.api.DataManager
import com.example.userapp.model.User
import com.example.userapp.model.screens


@Composable
fun UserDetails(user: User?){

    BackHandler {
        DataManager.backToList()
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center){
        Card(modifier = Modifier.wrapContentSize()) {
            Column(
                modifier = Modifier
                    .wrapContentSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
        Text(text = "User Info", textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(bottom = 8.dp))

        Text(text = "ID Of User : ${user?.id}",
            style = MaterialTheme.typography.titleSmall,
            textAlign = TextAlign.Start)

        Text(text = "Name Of User : ${user?.name}",
            style = MaterialTheme.typography.titleSmall,
            textAlign = TextAlign.Start)

        Text(text = "Age Of User : ${user?.age}",
            style = MaterialTheme.typography.titleSmall,
            textAlign = TextAlign.Start)

        Text(text = "City Of User : ${user?.city}",
            style = MaterialTheme.typography.titleSmall,
            textAlign = TextAlign.Start)

        Button(onClick = {
            DataManager.switchScreen(user)
        },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Blue),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(text = "Edit User", fontWeight = FontWeight.Bold, color = Color.White)
        }

    }
            }
    }


}