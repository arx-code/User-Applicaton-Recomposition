package com.example.userapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.userapp.model.User
import com.example.userapp.R
import com.example.userapp.api.DataManager

@Composable
fun UsersListScreen(users: List<User>, onClock: (user:User)-> Unit){
    Column(modifier = Modifier.fillMaxSize()
                        .padding(bottom = 16.dp)) {
        Text(
            text = "All Users",
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp,24.dp),
            style = MaterialTheme.typography.headlineMedium,
            fontFamily = FontFamily(Font(R.font.rustic_delight))
        )
        CardList(users,onClock, modifier = Modifier
            .weight(1f) // Pushes the button to stay visible at the bottom
            .fillMaxWidth())
        Button(
            onClick = {
                DataManager.openAddUser()
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Blue),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(vertical = 6.dp)
        ) {
            Text(text = "Add New User", fontWeight = FontWeight.Bold, color = Color.White)
        }
    }
}