package com.example.userapp.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.userapp.model.User

@Composable
fun CardList(users: List<User>, onClick: (user: User) -> Unit, modifier: Modifier){
    LazyColumn(modifier = modifier
        ,content = {
        items(users){
            UserCard(user = it,onClick)
        }
    })
}