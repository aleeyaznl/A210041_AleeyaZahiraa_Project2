package com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.screen

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.a210041_aleeyazahiraa_drnazatul_project2.R
import com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.UserViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: UserViewModel
) {

    val user = viewModel.user

    var inputName by remember {
        mutableStateOf(user?.username ?: "")
    }

    var savedName by remember {
        mutableStateOf(user?.username ?: "")
    }

    val campaigns = listOf(
        Pair("Sudan Aid", R.drawable.food1),
        Pair("Food Relief", R.drawable.food2)
    )

    val goals = listOf(
        Triple("55M Meals", "RM 3", R.drawable.food4),
        Triple("900K+ Families", "RM 1", R.drawable.food5)
    )

    Scaffold(
        bottomBar = {
            BottomBar(navController)
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp),

            verticalArrangement =
                Arrangement.spacedBy(16.dp)
        ) {

            item {

                HeaderCard(savedName)
            }

            item {

                PersonalCard(
                    inputName,
                    onInput = {
                        inputName = it
                    },
                    onSave = {
                        savedName = inputName
                    }
                )
            }

            item {

                StatsCard()
            }

            item {

                SectionTitle("Recommended Campaigns")
            }

            item {

                LazyRow {

                    items(campaigns) {

                        CampaignCard(
                            navController,
                            it.first,
                            it.second
                        )
                    }
                }
            }

            item {

                SectionTitle("Featured Goals")
            }

            item {

                LazyRow {

                    items(goals) {

                        GoalCard(
                            it.first,
                            it.second,
                            it.third
                        )
                    }
                }
            }

            item {

                GiftCard()
            }

            item {

                InviteCard()
            }

            item {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(6.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Text(
                            "NutriLink Meal Ideas 🍽️",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )

                        Text(
                            "Discover meals that can be sponsored for vulnerable communities."
                        )

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Button(
                            onClick = {
                                navController.navigate("meal")
                            }
                        ) {

                            Text("View Meals")
                        }
                    }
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

/* ===== HEADER ===== */

@Composable
fun HeaderCard(name: String) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.horizontalGradient(
                    listOf(
                        MaterialTheme.colorScheme.primary,
                        MaterialTheme.colorScheme.secondary
                    )
                ),
                RoundedCornerShape(24.dp)
            )
            .padding(20.dp)
    ) {

        Column {

            Text(
                "NutriLink",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onPrimary
            )

            Text(
                if (name.isBlank())
                    "Hello, Guest 👋"
                else
                    "Welcome back, $name 💖",

                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onPrimary
            )

            Text(
                "Together we reduce hunger",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f)
            )
        }
    }
}

/* ===== PERSONAL ===== */

@Composable
fun PersonalCard(
    input: String,
    onInput: (String) -> Unit,
    onSave: () -> Unit
) {

    Card(
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {

        Column(
            modifier = Modifier.padding(14.dp)
        ) {

            Text(
                "Personalise Your Experience ✨",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            OutlinedTextField(
                value = input,
                onValueChange = onInput,
                label = {
                    Text("Enter your name")
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            Button(
                onClick = onSave,
                modifier = Modifier.fillMaxWidth()
            ) {

                Text("Save Name")
            }
        }
    }
}

/* ===== STATS ===== */

@Composable
fun StatsCard() {

    Card(
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text("Your Impact")

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Text(
                "120 Meals Shared",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(
                modifier = Modifier.height(4.dp)
            )

            Text("You donated 2 meals today ✨")
        }
    }
}

/* ===== TITLE ===== */

@Composable
fun SectionTitle(title: String) {

    Text(
        title,
        style = MaterialTheme.typography.titleMedium
    )
}

/* ===== CAMPAIGN ===== */

@Composable
fun CampaignCard(
    navController: NavController,
    title: String,
    imageRes: Int
) {

    var expanded by remember {
        mutableStateOf(false)
    }

    Card(
        modifier = Modifier
            .width(260.dp)
            .padding(8.dp)
            .animateContentSize(),

        shape = RoundedCornerShape(20.dp),

        elevation =
            CardDefaults.cardElevation(6.dp),

        onClick = {
            expanded = !expanded
        }
    ) {

        Column {

            Image(
                painter = painterResource(imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp)
            )

            Column(
                modifier = Modifier.padding(14.dp)
            ) {

                Text(title)

                Spacer(
                    modifier = Modifier.height(6.dp)
                )

                if (expanded) {

                    Text(
                        "This campaign helps provide food 💖"
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        TextButton(
                            onClick = {
                                expanded = false
                            }
                        ) {

                            Text("Show less")
                        }

                        Spacer(
                            modifier = Modifier.weight(1f)
                        )

                        Button(
                            onClick = {

                                navController.navigate(
                                    "calculation/$title"
                                ) //pergi ke calculation screen sambill pass campaign title
                            }
                        ) {

                            Text("Donate")
                        }
                    }

                } else {

                    TextButton(
                        onClick = {
                            expanded = true
                        }
                    ) {

                        Text("See more")
                    }
                }
            }
        }
    }
}

/* ===== GOALS ===== */

@Composable
fun GoalCard(
    title: String,
    amount: String,
    imageRes: Int
) {

    Card(
        modifier = Modifier
            .width(240.dp)
            .padding(8.dp),

        shape = RoundedCornerShape(20.dp),

        elevation = CardDefaults.cardElevation(6.dp)
    ) {

        Column {

            Image(
                painter = painterResource(imageRes),
                contentDescription = null,

                contentScale = ContentScale.Crop,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
            )

            Column(
                modifier = Modifier.padding(14.dp)
            ) {

                Text(
                    title,
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(
                    modifier = Modifier.height(6.dp)
                )

                Text(
                    "Start from $amount"
                )
            }
        }
    }
}

/* ===== GIFT ===== */

@Composable
fun GiftCard() {

    Card(
        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(20.dp),

        elevation = CardDefaults.cardElevation(6.dp)
    ) {

        Row(
            modifier = Modifier.padding(20.dp),

            verticalAlignment =
                Alignment.CenterVertically
        ) {

            Icon(
                Icons.Filled.CardGiftcard,
                contentDescription = null,

                modifier = Modifier.size(42.dp)
            )

            Spacer(
                modifier = Modifier.width(14.dp)
            )

            Column {

                Text(
                    "Send a Gift 🎁",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    "Share meals with loved ones"
                )
            }
        }
    }
}

/* ===== INVITE ===== */

@Composable
fun InviteCard() {

    Card(
        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(20.dp),

        elevation = CardDefaults.cardElevation(6.dp)
    ) {

        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            Text(
                "Invite Friends 💌",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Text(
                "Spread kindness together"
            )

            Spacer(
                modifier = Modifier.height(14.dp)
            )

            Button(
                onClick = {}
            ) {

                Text("Invite Now")
            }
        }
    }
}

/* ===== BOTTOM BAR ===== */

@Composable
fun BottomBar(
    navController: NavController
) {

    NavigationBar {

        NavigationBarItem(
            selected = true,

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
            selected = false,

            onClick = {
                navController.navigate("donate")
            },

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