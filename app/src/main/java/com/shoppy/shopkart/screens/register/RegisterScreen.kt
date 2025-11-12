package com.shoppy.shopkart.screens.register

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.shoppy.shopkart.R
import com.shoppy.shopkart.ShopKartUtils
import com.shoppy.shopkart.components.BackButton
import com.shoppy.shopkart.components.PasswordTextBox
import com.shoppy.shopkart.components.PillButton
import com.shoppy.shopkart.components.TextBox
import com.shoppy.shopkart.screens.login.Quotes
import com.shoppy.shopkart.ui.theme.roboto
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

@Composable
fun RegisterScreen(navController: NavController, viewModel: RegisterViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {

    val nameState = rememberSaveable { mutableStateOf("") }
    val emailState = rememberSaveable { mutableStateOf("") }
    val passwordState = rememberSaveable { mutableStateOf("") }
    val phoneState = rememberSaveable { mutableStateOf("") }
    val addressState = rememberSaveable { mutableStateOf("") }
    val errorState = rememberSaveable { mutableStateOf("") }

    val context = LocalContext.current

    Surface(modifier = Modifier.fillMaxSize(), color = ShopKartUtils.white) {

        // Make the content scrollable
        val scrollState = rememberScrollState()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState), // Enable scrolling
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Back Button
            BackButton(navController = navController)



            Text(
                text = "Welcome To SagiShop",
                style = TextStyle(
                    fontSize = 20.sp, // Smaller font size
                    fontWeight = FontWeight.ExtraBold,
                    fontFamily = roboto
                ),
                textAlign = TextAlign.Center,
                modifier = Modifier
//                    .padding(bottom = 5.dp)
//                    .padding(top = 10.dp)
            )

//            Quotes(title = "Stay home shop online")
            Spacer(modifier = Modifier.height(6.dp)) // Reduce spacing
            Image(
                painter = painterResource(id = R.drawable.sign_up),
                contentDescription = "Sign Up Image",
                // Adjust image size to fit better on mobile
                modifier = Modifier.size(90.dp)
            )
            // Text fields with reduced padding and font size
            TextBox(
                value = nameState.value, labelId = "Name",
                onChange = nameState,
                keyBoardType = KeyboardType.Text,
                leadingIcon = R.drawable.profile,
                modifier = Modifier.padding(horizontal = 16.dp) // Reduce padding for better fit
            )

            TextBox(
                value = emailState.value, labelId = "Email",
                onChange = emailState,
                keyBoardType = KeyboardType.Email,
                leadingIcon = R.drawable.email,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            PasswordTextBox(
                value = passwordState.value,
                onChange = passwordState,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            TextBox(
                value = phoneState.value, labelId = "Phone no",
                onChange = phoneState,
                keyBoardType = KeyboardType.Phone,
                leadingIcon = R.drawable.call,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            TextBox(
                value = addressState.value, labelId = "Address",
                onChange = addressState,
                keyBoardType = KeyboardType.Text,
                leadingIcon = R.drawable.address,
                isSingleLine = false,
                imeAction = ImeAction.Done,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(6.dp)) // Reduce spacing

            Text(
                text = errorState.value,
                modifier = Modifier.padding(start = 5.dp, end = 5.dp),
                textAlign = TextAlign.Center,
                style = TextStyle(fontFamily = roboto, fontSize = 14.sp) // Smaller text size
            )

//            Spacer(modifier = Modifier.height(8.dp))

            PillButton(
                title = "Register",
                color = 0xFF000000.toInt(),
                onClick = {
                    if (nameState.value.isNotEmpty() &&
                        emailState.value.isNotEmpty() &&
                        passwordState.value.isNotEmpty() &&
                        phoneState.value.isNotEmpty() &&
                        addressState.value.isNotEmpty()
                    ) {
                        if (emailState.value.contains("admin.")) {
                            errorState.value = "Email cannot have admin"
                        } else if (phoneState.value.length > 10) {
                            errorState.value = "Enter a valid Phone number"
                        } else {
                            viewModel.createUser(
                                emailState.value,
                                passwordState.value,
                                nav = {
                                    viewModel.addUserToDB(
                                        uName = nameState.value,
                                        uEmail = emailState.value.trim(),
                                        uPassword = passwordState.value.trim(),
                                        uPhone = phoneState.value.trim(),
                                        uAddress = addressState.value.trim()
                                    )
                                    navController.popBackStack()
                                    Toast.makeText(context, "Account Created", Toast.LENGTH_SHORT).show()
                                },
                                regExcept = { errorState.value = it }
                            )
                        }
                    } else {
                        errorState.value = "Fields cannot be empty"
                    }
                },
                modifier = Modifier.padding(horizontal = 16.dp) // Adjust padding
            )

            Spacer(modifier = Modifier.height(20.dp)) // Slightly reduce spacing

            Row {

                Text(
                    text = "Already a member? ",
                    style = TextStyle(fontWeight = FontWeight.Bold, fontSize = 14.sp, fontFamily = roboto), // Smaller text size
                    color = Color.Black.copy(alpha = 0.4f)
                )

                Text(
                    text = "Login",
                    style = TextStyle(fontWeight = FontWeight.Bold, fontSize = 14.sp, fontFamily = roboto), // Smaller text size
                    modifier = Modifier.clickable {
                        navController.popBackStack()
                    },
                    color = ShopKartUtils.pink
                )

            }

        }
    }
}
