package com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import android.Manifest
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationServices
import android.location.Geocoder
import java.util.Locale

@Composable
fun DonateScreen(
    navController: NavController
) {

    val context = LocalContext.current

    var latitude by remember {
        mutableStateOf("Not Available")
    }

    var longitude by remember {
        mutableStateOf("Not Available")
    }

    var locationName by remember {
        mutableStateOf("Unknown Location")
    }

    val fusedLocationClient =
        LocationServices.getFusedLocationProviderClient(context)

    val locationPermissionLauncher =
        rememberLauncherForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->

            if (granted) {

                @SuppressLint("MissingPermission")
                fun getLocation() {

                    fusedLocationClient.lastLocation
                        .addOnSuccessListener { location ->

                            location?.let {

                                latitude = it.latitude.toString()
                                longitude = it.longitude.toString()
                                try {

                                    val geocoder = Geocoder(
                                        context,
                                        Locale.getDefault()
                                    )

                                    val addresses = geocoder.getFromLocation(
                                        it.latitude,
                                        it.longitude,
                                        1
                                    )

                                    if (!addresses.isNullOrEmpty()) {

                                        locationName =
                                            "${addresses[0].locality ?: ""}, ${addresses[0].adminArea ?: ""}"
                                    }

                                } catch (e: Exception) {

                                    e.printStackTrace()
                                }
                            }
                        }
                }

                getLocation()
            }
        }

    val campaigns = listOf(
        Pair("Sudan Aid", "Help families in crisis"),
        Pair("Palestinian Aid", "Emergency food support"),
        Pair("Malaysia Relief", "Local community aid")
    )

    Scaffold(

        bottomBar = {

            NavigationBar {

                NavigationBarItem(
                    selected = false,
                    onClick = {
                        navController.navigate("home")
                    },
                    icon = {
                        Icon(Icons.Filled.Home, null)
                    },
                    label = {
                        Text("Home")
                    }
                )

                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = {
                        Icon(Icons.Filled.Favorite, null)
                    },
                    label = {
                        Text("Donate")
                    }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = {
                        navController.navigate("profile")
                    },
                    icon = {
                        Icon(Icons.Filled.Person, null)
                    },
                    label = {
                        Text("You")
                    }
                )
            }
        }

    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(20.dp),

            verticalArrangement =
                Arrangement.spacedBy(20.dp)
        ) {

            item {

                Text(
                    "Linkees Donate ♡",
                    style = MaterialTheme.typography.headlineMedium
                )
            }

            item {

                LazyRow(
                    horizontalArrangement =
                        Arrangement.spacedBy(16.dp)
                ) {

                    items(campaigns) {

                        DonationCard(
                            navController,
                            it.first,
                            it.second
                        )
                    }
                }
            }

            item {

                Card(
                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(28.dp),

                    elevation =
                        CardDefaults.cardElevation(8.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(22.dp)
                    ) {

                        Text(
                            "Donation Progress",
                            style =
                                MaterialTheme.typography.titleLarge
                        )

                        Spacer(
                            modifier = Modifier.height(14.dp)
                        )

                        LinearProgressIndicator(
                            progress = { 0.67f },

                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                        )

                        Spacer(
                            modifier = Modifier.height(10.dp)
                        )

                        Text(
                            "67% funded"
                        )
                    }
                }
            }

            item {

                Card(
                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(28.dp),

                    elevation =
                        CardDefaults.cardElevation(8.dp)
                ) {

                    Box(
                        modifier = Modifier
                            .background(
                                Brush.horizontalGradient(
                                    listOf(
                                        MaterialTheme.colorScheme.primaryContainer,
                                        MaterialTheme.colorScheme.secondaryContainer
                                    )
                                )
                            )
                    ) {

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),

                            verticalAlignment =
                                Alignment.CenterVertically
                        ) {

                            Icon(
                                Icons.Filled.LocalFireDepartment,
                                contentDescription = null,

                                modifier = Modifier.size(50.dp)
                            )

                            Spacer(
                                modifier = Modifier.width(18.dp)
                            )

                            Column {

                                Text(
                                    "Donation Streak 🔥",
                                    style =
                                        MaterialTheme.typography.titleLarge
                                )

                                Spacer(
                                    modifier = Modifier.height(6.dp)
                                )

                                Text(
                                    "5 days in a row!"
                                )

                                Text(
                                    "Keep spreading kindness 💖"
                                )
                            }
                        }
                    }
                }
            }

            item {

                Card(
                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(28.dp),

                    elevation =
                        CardDefaults.cardElevation(8.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(24.dp)
                    ) {

                        Text(
                            "Global Donations 🌍",
                            style =
                                MaterialTheme.typography.titleLarge
                        )

                        Spacer(
                            modifier = Modifier.height(20.dp)
                        )

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp),

                            horizontalArrangement =
                                Arrangement.SpaceEvenly,

                            verticalAlignment =
                                Alignment.Bottom
                        ) {

                            ChartBar(0.8f, "Asia")

                            ChartBar(0.6f, "Europe")

                            ChartBar(0.9f, "Africa")

                            ChartBar(0.5f, "US")
                        }
                    }
                }
            }

            item {

                Button(
                    onClick = {

                        navController.navigate(
                            "calculation/Quick Donation"
                        )
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp),

                    shape = RoundedCornerShape(20.dp)
                ) {

                    Text(
                        "Donate with →",
                        style =
                            MaterialTheme.typography.titleMedium
                    )
                }
            }

            item {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Text(
                            "Your Current Location 📍",
                            style = MaterialTheme.typography.titleLarge
                        )

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Text("Location: $locationName")

                        Spacer(
                            modifier = Modifier.height(6.dp)
                        )

                        Text("Latitude: $latitude")

                        Text("Longitude: $longitude")

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Button(
                            onClick = {

                                when {

                                    ContextCompat.checkSelfPermission(
                                        context,
                                        Manifest.permission.ACCESS_FINE_LOCATION
                                    ) == PackageManager.PERMISSION_GRANTED -> {

                                        @SuppressLint("MissingPermission")
                                        fun getLocation() {

                                            fusedLocationClient.lastLocation
                                                .addOnSuccessListener { location ->

                                                    location?.let {

                                                        latitude = it.latitude.toString()
                                                        longitude = it.longitude.toString()

                                                        try {

                                                            val geocoder = Geocoder(
                                                                context,
                                                                Locale.getDefault()
                                                            )

                                                            val addresses = geocoder.getFromLocation(
                                                                it.latitude,
                                                                it.longitude,
                                                                1
                                                            )

                                                            if (!addresses.isNullOrEmpty()) {

                                                                locationName =
                                                                    "${addresses[0].locality ?: "Unknown"}, ${addresses[0].adminArea ?: "Unknown"}"
                                                            }

                                                        } catch (e: Exception) {

                                                            e.printStackTrace()
                                                        }
                                                    }
                                                }
                                        }

                                        getLocation()
                                    }

                                    else -> {

                                        locationPermissionLauncher.launch(
                                            Manifest.permission.ACCESS_FINE_LOCATION
                                        )
                                    }
                                }
                            }
                        ) {

                            Text("Get Current Location")
                        }
                    }
                }
            }

            item {

                Button(
                    onClick = {
                        navController.navigate("community")
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp),

                    shape = RoundedCornerShape(20.dp)
                ) {

                    Text(
                        "Community Donations",
                        style =
                            MaterialTheme.typography.titleMedium
                    )
                }
            }

            item {

                Spacer(
                    modifier = Modifier.height(80.dp)
                )
            }
        }
    }
}

@Composable
fun DonationCard(
    navController: NavController,
    title: String,
    description: String
) {

    Card(
        modifier = Modifier
            .width(220.dp),

        shape = RoundedCornerShape(24.dp),

        elevation = CardDefaults.cardElevation(8.dp)
    ) {

        Column(
            modifier = Modifier
                .padding(20.dp)
        ) {

            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Text(
                text = description
            )

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            Button(
                onClick = {
                    navController.navigate(
                        "calculation/$title"
                    )
                }
            ) {

                Text("Donate")
            }
        }
    }
}

@Composable
fun ChartBar(
    percentage: Float,
    label: String
) {

    Column(
        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier
                .width(40.dp)
                .height((percentage * 140).dp)
                .background(
                    MaterialTheme.colorScheme.primary,
                    RoundedCornerShape(12.dp)
                )
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(label)
    }
}