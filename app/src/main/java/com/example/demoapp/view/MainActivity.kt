package com.example.demoapp.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import com.example.demoapp.MyApp
import com.example.demoapp.MyApp.Companion.db
import com.example.demoapp.model.UserData
import com.example.demoapp.repository.ObjectRepository
import com.example.demoapp.service.api.RetrofitObject
import com.example.demoapp.service.database.ObjectDatabase
import com.example.demoapp.viewModel.ObjectViewModel

class MainActivity : ComponentActivity() {
    //used when no db/cache
    private val viewModel: ObjectViewModel by viewModels()//explain this delegate
    private val responseObject = mutableStateListOf<UserData>()//explain why mutableState was used

    private val viewModelE: ObjectViewModel by viewModels {
        val dao = db.objectDao()
        val repo = ObjectRepository(RetrofitObject.api, dao)

        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return ObjectViewModel(repo) as T
            }
        }
    }//explain this delegate

        override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

//        lifecycleScope.launch {//not as efficient as Launched effect
//            repeatOnLifecycle(Lifecycle.State.STARTED){//explain repeatOnLifecycle(Lifecycle.State.STARTED)
//                viewModel.loadObjects()
//                viewModel.objects.collect{items ->
//                    items.forEach {item ->
//                        Log.d("TAG>>>", "Item Name: ${item.name}")
//                        responseObject.add(item)
//                    }
//                }
//            }
//        }

        setContent {
            //used when no db/cache
//            val viewModel: ObjectViewModel = viewModel()
//            val res = viewModel.objects.collectAsState()

            val items = viewModelE.objects.collectAsState()

            LaunchedEffect(Unit) {//explain LaunchedEffect(Unit)
                //viewModel.loadObjects()
                viewModelE.loadObjects()
            }

            Scaffold(modifier = Modifier.Companion.fillMaxSize()) { padding ->
                DisplayObjects(
                    response = items.value,//res.value,//responseObject,
                    modifier = Modifier.Companion.padding(padding)
                )
            }
        }
    }
}


@Composable
fun DisplayObjects(response: List<UserData>, modifier: Modifier = Modifier.Companion){
    LazyColumn(modifier) {//see compose from work project
        items(response) { item ->
            Text(
                text = item.name ?: "test",
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DisplayObjects(response = ArrayList())
}