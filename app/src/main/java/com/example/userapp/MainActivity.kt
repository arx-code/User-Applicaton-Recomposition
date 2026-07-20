package com.example.userapp

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.userapp.api.DataManager
import com.example.userapp.api.NetworkResponse
import com.example.userapp.api.RetrofitInstance
import com.example.userapp.model.User
import com.example.userapp.api.UserApi
import com.example.userapp.api.UserRepository
import com.example.userapp.model.screens
import com.example.userapp.screens.AddUser
import com.example.userapp.screens.EditUser
import com.example.userapp.screens.UserDetails
import com.example.userapp.screens.UsersListScreen
import com.example.userapp.ui.theme.UserAppTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

//        CoroutineScope(Dispatchers.IO).launch {
//            DataManager.loadAllUser()
//            Log.d("arx", DataManager.users.toString())
//        }

        setContent {
            Apps()
        }



    }
}


@Composable
fun Apps() {

    //switch controler
    when (DataManager.currentScreen.value) {

        screens.userList -> {

            LaunchedEffect(Unit) {
                DataManager.loadAllUser()
            }


            when (val response = DataManager.users) {
                is NetworkResponse.Loading -> {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        CircularProgressIndicator()
                        Text(text = "Loading ...")
                    }
                }
                is NetworkResponse.Success -> {
                    UsersListScreen(
                        users = response.data,
                        onClock = { user ->
                            DataManager.openDetailsScreen(user)
                        }
                    )
                }
                is NetworkResponse.Error -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "Failed to load users")
                    }
                }
            }
        }

        screens.userDetails -> {
            UserDetails(DataManager.currentUser)
        }

        screens.EditeUser -> {
            DataManager.currentUser?.let { targetUser ->
                EditUser(user = targetUser)
            } ?: run {
                DataManager.backToList()
            }
        }

        screens.addUser -> {
            AddUser()
        }
    }
}



@Composable
fun App(){

    LaunchedEffect(Unit) {
        DataManager.loadAllUser()
    }

    when (val response = DataManager.users){

        is NetworkResponse.Loading ->{
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxSize(1f)
            ){
                Text(text = " Loading ....")
            }
        }

        is NetworkResponse.Success ->{

//            if (DataManager.currentScreen.value == screens.userList) {
//                UsersListScreen(users = response.data) {
//                    DataManager.switchScreen(it)
//                }
//            }else{
//                UserDetails(DataManager.currentUser)
//            }

            when(DataManager.currentScreen.value){

                screens.userList ->{
                    UsersListScreen(users = response.data) {
                        //handling onClick
                        DataManager.switchScreen(it,)
                    }
                }

                screens.userDetails ->{
                    UserDetails(DataManager.currentUser)
                }

                screens.EditeUser -> {
                    DataManager.currentUser?.let { EditUser(it) }
                }

                screens.addUser -> {
                    AddUser()
                }

                else -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "Something Error")
                    }
                }
            }
        }

        is NetworkResponse.Error ->{

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Something Error")
            }
        }
    }
}