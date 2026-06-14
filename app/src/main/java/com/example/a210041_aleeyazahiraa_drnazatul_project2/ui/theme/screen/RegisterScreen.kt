package com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.UserViewModel

@Composable
fun RegisterScreen(
    navController: NavController,
    viewModel: UserViewModel
) {

    var username by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    var phone by remember {
        mutableStateOf("")
    }

    var email by remember {
        mutableStateOf("")
    }

    val countryCodes = listOf(
        "+60",
        "+65",
        "+62"
    )

    var expanded by remember {
        mutableStateOf(false)
    }

    var selectedCode by remember {
        mutableStateOf("+60")
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.primaryContainer,
                        MaterialTheme.colorScheme.background
                    )
                )
            )
            .padding(20.dp),

        verticalArrangement =
            Arrangement.Center,

        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        item {

            Card(
                shape = RoundedCornerShape(28.dp),
                elevation =
                    CardDefaults.cardElevation(8.dp)
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),

                    verticalArrangement =
                        Arrangement.spacedBy(16.dp)
                ) {

                    Text(
                        "Create Account",
                        style =
                            MaterialTheme.typography.headlineMedium
                    )

                    Text(
                        "Join NutriLink and help share meals 💖"
                    )

                    /* ================= USERNAME ================= */

                    OutlinedTextField(
                        value = username,
                        onValueChange = {
                            username = it
                        },

                        label = {
                            Text("Username")
                        },

                        modifier = Modifier.fillMaxWidth()
                    )

                    /* ================= EMAIL ================= */

                    OutlinedTextField(
                        value = email,
                        onValueChange = {
                            email = it
                        },

                        label = {
                            Text("Email")
                        },

                        modifier = Modifier.fillMaxWidth()
                    )

                    /* ================= PASSWORD ================= */

                    OutlinedTextField(
                        value = password,
                        onValueChange = {
                            password = it
                        },

                        label = {
                            Text("Password")
                        },

                        visualTransformation =
                            PasswordVisualTransformation(),

                        modifier = Modifier.fillMaxWidth()
                    )

                    /* ================= PHONE ================= */

                    Row(
                        horizontalArrangement =
                            Arrangement.spacedBy(8.dp),

                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        Box {

                            OutlinedButton(
                                onClick = {
                                    expanded = true
                                }
                            ) {

                                Text(selectedCode)
                            }

                            DropdownMenu(
                                expanded = expanded,

                                onDismissRequest = {
                                    expanded = false
                                }
                            ) {

                                countryCodes.forEach {

                                    DropdownMenuItem(
                                        text = {
                                            Text(it)
                                        },

                                        onClick = {

                                            selectedCode = it
                                            expanded = false
                                        }
                                    )
                                }
                            }
                        }

                        OutlinedTextField(
                            value = phone,
                            onValueChange = {
                                phone = it
                            },

                            label = {
                                Text("Phone Number")
                            },

                            modifier = Modifier.weight(1f)
                        )
                    }

                    /* ================= BUTTON ================= */

                    Button(
                        onClick = {

                            viewModel.updateUser(
                                username,
                                password,
                                phone = "$selectedCode$phone",
                                email = email
                            )

                            navController.navigate("home") {

                                popUpTo("register") {
                                    inclusive = true
                                }
                            }
                        },

                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Text("Register")
                    }
                }
            }
        }
    }
}