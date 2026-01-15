package com.example.fishapp


//import androidx.compose.material3.icons.Icons
//import androidx.compose.material3.icons.filled.Menu
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CameraEnhance
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.Dangerous
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.RemoveRedEye
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import com.example.fishapp.ui.drawer.DrawerContent
import com.example.fishapp.ui.navigation.AppNavHost
import com.example.fishapp.ui.navigation.Routes
import com.example.fishapp.ui.navigation.Webs
import com.example.fishapp.ui.theme.TopAppBarBackground
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable

fun MyApp(context: Context,onRequestImagesPermission: () -> Unit) {

    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val navController = rememberNavController()

    //Declaro una variable para guardar el título según se navegue
    var titulo by remember { mutableStateOf("Pantalla inicial") }
    //Otra variable booleana para el menu desplegable de añadir
    var addExpanded by remember { mutableStateOf(false) }
    var gestExpanded by remember { mutableStateOf(false) }
    var showFbaDialogIzda by remember { mutableStateOf(false) }
    var showFbaDialogDcha by remember { mutableStateOf(false) }


    //Al cargar la función
    LaunchedEffect(navController) {
        navController.currentBackStackEntryFlow.collect { entry ->
            val route = entry.destination.route
            titulo = when (route) {
                "inicio" -> context.getString(R.string.tituloInicio)
                "especies" -> context.getString(R.string.tituloEspecies)
                "especieDetail/-1" -> context.getString(R.string.tituloNuevaEspecie)
                "edita_especies" -> context.getString(R.string.tituloEditaEspecie)
                "sitios" -> context.getString(R.string.tituloSitios)
                "edita_sitio" -> context.getString(R.string.tituloEditaSitio)
                "blankDetail?spotId=1" -> context.getString(R.string.tituloNuevoSitio)
                "diafallido" -> context.getString(R.string.tituloFallidos)
                "nuevo_dia_fallido" -> context.getString(R.string.tituloNuevoDiaFallido)
                "edita_dia_fallido" -> context.getString(R.string.tituloEditaDiaFallido)
                "capturas" -> context.getString(R.string.tituloCapturas)
                "nueva_captura" -> context.getString(R.string.tituloNuevaCaptura)
                "edita_captura" -> context.getString(R.string.tituloEditaCaptura)

                else -> "Pantalla sin titulo"
            }
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                DrawerContent(
                    onDestinationClicked = { route ->
                        //Evaluacion de la ruta web
                        when (route) {
                            Webs.TABLAMAREAS -> {
                                // Abrir navegador con Tabla de Mareas
                                val intent = Intent(
                                    Intent.ACTION_VIEW,
                                    Uri.parse(Webs.TABLAMAREAS_URL)
                                )
                                context.startActivity(intent)

                                //scope.launch { drawerState.close() }
                            }
                            Webs.WINDGURU -> {
                                // Abrir navegador con WindGuru
                                val intent = Intent(
                                    Intent.ACTION_VIEW,
                                    Uri.parse(Webs.WINDGURU_URL)
                                )
                                context.startActivity(intent)

                            }
                            Webs.ELTIEMPO -> {
                                // Abrir navegador con ElTiempo.es
                                val intent = Intent(
                                    Intent.ACTION_VIEW,
                                    Uri.parse(Webs.ELTIEMPO_URL)
                                )
                                context.startActivity(intent)

                            }
                            Webs.SANPEDRO -> {
                                // Abrir navegador con WebcamsdeAsturias
                                val intent = Intent(
                                    Intent.ACTION_VIEW,
                                    Uri.parse(Webs.SANPEDRO_URL)
                                )
                                context.startActivity(intent)

                            }

                            Webs.YOUTUBE -> {
                                // Abrir navegador con Tabla de Mareas
                                val intent = Intent(
                                    Intent.ACTION_VIEW,
                                    Uri.parse(Webs.YOUTUBE_URL)
                                )
                                context.startActivity(intent)
                            }

                            else -> {
                                navController.navigate(route) {
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        }
                        scope.launch { drawerState.close() }
                    }
                )
            }
        }
    ) {
        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { showFbaDialogIzda = true },
                    modifier = Modifier.size(64.dp),  // Grande y visible
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = "Añadir",
                        modifier = Modifier.size(36.dp),
                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            },
            floatingActionButtonPosition = FabPosition.Start,

            topBar = {
                CenterAlignedTopAppBar(
                    title = { Text(titulo) },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = TopAppBarBackground
                    ),
                    navigationIcon = {
                        IconButton(onClick = { scope.launch {
                            if (drawerState.isClosed) {
                                drawerState.open()
                            } else {
                                drawerState.close()
                            }
                        }            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                modifier = Modifier.size(16.dp),
                                contentDescription = "Menú"
                            )
                        }
                    },
                    actions = {
                        // Icono cámara + (+) alineado DERECHA
                        IconButton(onClick = { navController.navigate(Routes.NUEVACAPTURA) }) {
                            BadgedBox(
                                badge = {
                                    Badge(
                                        containerColor = MaterialTheme.colorScheme.primary,
                                        contentColor = MaterialTheme.colorScheme.onPrimary
                                    ) { Text("+") }
                                }
                            ) {
                                Icon(
                                    Icons.Default.CameraEnhance,
                                    modifier = Modifier.size((16.dp)),
                                    contentDescription = "Nueva captura",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                )
            }
        ) { padding ->
            Box(Modifier.padding(padding)) {
                AppNavHost(
                    navController = navController,
                    onRequestImagesPermission = onRequestImagesPermission,
                )
                FloatingActionButton(
                    onClick = {showFbaDialogDcha = true },
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(16.dp)
                        .size(72.dp),
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Icon(
                        Icons.Default.RemoveRedEye,
                        contentDescription = "Consulta informacion",
                        modifier = Modifier.size(28.dp),
                        tint = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }
        if (showFbaDialogIzda) {
            FbaBottomSheetIzda(
                onDismiss = { showFbaDialogIzda = false },
                onNavigate = { route ->
                    navController.navigate(route) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                    showFbaDialogIzda = false
                }
            )
        }
        if (showFbaDialogDcha) {
            FbaBottomSheetDcha (
                onDismiss = { showFbaDialogDcha = false },
                onNavigate = { route ->
                    navController.navigate(route) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                    showFbaDialogDcha = false
                }
            )
        }
    }

}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FbaBottomSheetIzda(
    onDismiss: () -> Unit,
    onNavigate: (String) -> Unit
) {
    ModalBottomSheet(
        modifier = Modifier.fillMaxWidth(0.9F),
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surfaceContainer
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .imePadding()
                .background(MaterialTheme.colorScheme.primary),
            contentPadding = PaddingValues(16.dp)

        ) {
            item {
                FbaOption(
                    icon = Icons.Default.Celebration,
                    text = " Nueva Captura",
                    route = Routes.NUEVACAPTURA,  // ← Tu Routes.CAPTURE
                    onClick = onNavigate
                )
                Spacer(Modifier.height(8.dp))

                FbaOption(
                    icon = Icons.Default.Place,
                    text = " Nuevo Spot",
                    route = Routes.NUEVOSITIO,    // ← Tu Routes.SPOTS (nuevo)
                    onClick = onNavigate
                )
                Spacer(Modifier.height(8.dp))

                FbaOption(
                    icon = ImageVector.vectorResource(R.drawable.ic_pez),
                    text = " Nueva Especie",
                    route = "especieDetail/-1", //HAY QUE CAMBIARLO POR EL ROUTES
                    onClick = onNavigate
                )
                Spacer(Modifier.height(8.dp))

                FbaOption(
                    icon = Icons.Default.Dangerous,  // 📅 Icono calendario
                    text = " Nuevo Bolo",
                    route = "blankDetail?spotId=1",//HAY QUE CAMBIARLO
                    onClick = onNavigate
                )
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FbaBottomSheetDcha(
    onDismiss: () -> Unit,
    onNavigate: (String) -> Unit
) {
    ModalBottomSheet(
        modifier = Modifier.fillMaxWidth(0.9F),
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surfaceContainer
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .imePadding()
                .background(MaterialTheme.colorScheme.primary),
            contentPadding = PaddingValues(16.dp)

        ) {
            item {
                FbaOption(
                    icon = Icons.Default.Celebration,
                    text = " Ver Capturas",
                    route = Routes.CAPTURAS,  // ← Tu Routes.CAPTURE
                    onClick = onNavigate
                )
                Spacer(Modifier.height(8.dp))

                FbaOption(
                    icon = Icons.Default.Place,
                    text = " Ver Spots",
                    route = Routes.SITIOS,    // ← Tu Routes.SPOTS (nuevo)
                    onClick = onNavigate
                )
                Spacer(Modifier.height(8.dp))

                FbaOption(
                    icon = ImageVector.vectorResource(R.drawable.ic_pez),
                    text = " Ver Especies",
                    route = Routes.ESPECIES,
                    onClick = onNavigate
                )
                Spacer(Modifier.height(8.dp))

                FbaOption(
                    icon = Icons.Default.Dangerous,  // 📅 Icono calendario
                    text = " Ver Fallidos",
                    route = Routes.DIASFALLIDOS,
                    onClick = onNavigate
                )
            }
        }
    }
}

@Composable
private fun FbaOption(
    icon: ImageVector,
    text: String,
    route: String,
    onClick: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick(route) }
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),  // Separación entre icono y texto
        verticalAlignment = Alignment.CenterVertically
    ) {
        // ← PADDING ESPECÍFICO AL ICONO
        Box(
            modifier = Modifier
                .size(36.dp)  // Contenedor cuadrado más grande
                .padding(start = 8.dp)  // ← Mueve icono desde izquierda
        ) {
            Icon(
                icon,
                contentDescription = null,
                modifier = Modifier
                    .size(28.dp)
                    .align(Alignment.Center)  // Centra dentro del Box
            )
        }

        Text(
            text = text,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
    }
}
