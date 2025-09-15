package com.example.mywishlistapp

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Card
import androidx.compose.material.DismissDirection
import androidx.compose.material.DismissValue
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.FloatingActionButton
import androidx.compose.material.FractionalThreshold
import androidx.compose.material.Icon
import androidx.compose.material.Scaffold
import androidx.compose.material.SwipeToDismiss
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.rememberDismissState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.mywishlistapp.data.Wish

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun HomeView(
    navController: NavHostController ,
    viewModel: WishViewModel
) {
    Scaffold (
        topBar = {AppBarView(modifier = Modifier.statusBarsPadding() , title = "WishList")} ,
        floatingActionButton = {
            FloatingActionButton(
                modifier = Modifier.padding(all = 20.dp),
                contentColor = Color.White,
                backgroundColor = Color.Black,
                onClick = {
                    navController.navigate(Screen.editScreen.route + "/0L")
                }) {
                Icon(
                    imageVector = Icons.Default.Add ,
                    contentDescription = null
                )
            }
        }
    ) {
        val wishlist = viewModel.getAllWishes.collectAsState(initial = listOf())
        LazyColumn (modifier = Modifier.fillMaxSize().padding(it)) {
            items(
                wishlist.value ,
                key ={wish -> wish.id}
            ) {
                wish ->

                val dismissState = rememberDismissState(
                    confirmStateChange = {
                        if(it==DismissValue.DismissedToEnd || it == DismissValue.DismissedToStart) {
                            viewModel.deleteWish(wish)
                        }
                        true
                    }
                )

                SwipeToDismiss(
                    state = dismissState ,
                    background = {
                        val color by animateColorAsState(
                            if(dismissState.dismissDirection == DismissDirection.EndToStart) Color.Red else Color.Transparent ,
                            label = ""
                        )
                        val allignemnt = Alignment.CenterEnd
                        Box(
                            modifier = Modifier.fillMaxSize().background(color).padding(horizontal = 20.dp) ,
                            contentAlignment = allignemnt
                        ) {
                            Icon(Icons.Default.Delete , contentDescription = null , tint = Color.White)
                        }
                    } ,
                    directions = setOf(DismissDirection.EndToStart , DismissDirection.StartToEnd) ,
                    dismissThresholds = {FractionalThreshold(0.25f)} ,
                    dismissContent = {
                        WishItems(wish = wish) {
                            val id = wish.id
                            navController.navigate(Screen.editScreen.route + "/$id")
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun WishItems(wish : Wish, onClick:()->Unit) {
    Card (
        modifier = Modifier.fillMaxWidth()
            .padding(start = 8.dp , end = 8.dp , top = 8.dp)
            .clickable {
                onClick()
            },
        elevation = 10.dp ,
        backgroundColor = Color.White
    ) {
        Column (
            modifier = Modifier.padding(16.dp) ,
        ) {
            Text(text = wish.title , fontWeight = FontWeight.ExtraBold , color = Color.Black)
            Text(text = wish.description , color = Color.DarkGray)
        }
    }
}
