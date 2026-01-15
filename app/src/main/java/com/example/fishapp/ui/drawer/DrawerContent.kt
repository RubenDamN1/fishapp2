package com.example.fishapp.ui.drawer


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.example.fishapp.R
import com.example.fishapp.ui.navigation.Routes
import com.example.fishapp.ui.navigation.Webs

data class DrawerItem(
    val title: String,
    val route: String
)

private val drawerItems = listOf(
    DrawerItem("Inicio", Routes.INICIO),
    /*DrawerItem("Nueva Captura", Routes.CAPTURE),
    DrawerItem("Especies", Routes.SPECIES),
    DrawerItem("Galeria", Routes.GALERY)*/
)
private val weatherItems = listOf(
    DrawerItem("Predicción Windguru", Webs.WINDGURU),
    DrawerItem("Tabla de Mareas", Webs.TABLAMAREAS),
    DrawerItem("El tiempo.es", Webs.ELTIEMPO),
    DrawerItem("Webcam San Pedro", Webs.SANPEDRO),
    DrawerItem("Youtube", Webs.YOUTUBE)
)

@Composable
fun DrawerContent(
    onDestinationClicked: (String) -> Unit
) {
    Box(modifier=Modifier.width(250.dp)) {
        Image(
            painter = painterResource(id = R.drawable.sanpedro),
            contentDescription = null,
            contentScale = ContentScale.FillHeight,
            modifier = Modifier.fillMaxSize(),
            alpha = 0.1f
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .zIndex(1f)
        )
        {
            Text(
                text = "Enlaces útiles",
                modifier = Modifier.padding(bottom = 16.dp)
            )
            drawerItems.forEach { item ->
                NavigationDrawerItem(
                    label = { Text(item.title) },
                    selected = false, // puedes gestionar seleccionado según ruta actual
                    onClick = { onDestinationClicked(item.route) },
                    modifier = Modifier.padding(vertical = 4.dp),
                    colors = NavigationDrawerItemDefaults.colors()

                )
            }


            weatherItems.forEach { item ->
                NavigationDrawerItem(
                    label = { Text(item.title) },
                    selected = false, // puedes gestionar seleccionado según ruta actual
                    onClick = { onDestinationClicked(item.route) },
                    modifier = Modifier.padding(vertical = 4.dp),
                    colors = NavigationDrawerItemDefaults.colors()
                )
            }



        }//Cierre del column


    }
}