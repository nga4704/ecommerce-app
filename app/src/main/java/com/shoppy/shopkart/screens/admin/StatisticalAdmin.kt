package com.shoppy.shopkart.screens.admin

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.shoppy.shopkart.R
import com.shoppy.shopkart.ShopKartUtils
import com.shoppy.shopkart.components.BackButton
import com.shoppy.shopkart.ui.theme.roboto
import java.text.DecimalFormat

@Composable
fun StatisticalAdmin(
    navHostController: NavHostController,
    viewModel: AdminScreenViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    var revenue by remember { mutableStateOf("") }
    var productCount by remember { mutableStateOf("") }
    var stockCount by remember { mutableStateOf("") }
    var orderedCount by remember { mutableStateOf("") }
    var deliveredCount by remember { mutableStateOf("") }
    var userCount by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.getTotalRevenue(
            onSuccess = { totalRevenue ->
                revenue = " ${DecimalFormat("###,###,###,###").format(totalRevenue.toDouble())}đ"
            },
            onFailure = { error ->
                Toast.makeText(context, error, Toast.LENGTH_LONG).show()
            }
        )
    }
    LaunchedEffect(Unit) {
        viewModel.countAllProducts(
            onSuccess = { count ->
                productCount = count.toString()
            },
            onFailure = { error ->
                Toast.makeText(context, error, Toast.LENGTH_LONG).show()
            }
        )
    }
    LaunchedEffect(Unit) {
        viewModel.getTotalStock(
            onSuccess = { count ->
                stockCount = count.toString()
            },
            onFailure = { error ->
                Toast.makeText(context, error, Toast.LENGTH_LONG).show()
            }
        )
    }
    LaunchedEffect(Unit) {
        viewModel.getTotalOrderedOrders(
            onSuccess = { count ->
                orderedCount = count.toString()
            },
            onFailure = { error ->
                Toast.makeText(context, error, Toast.LENGTH_LONG).show()
            }
        )
    }
    LaunchedEffect(Unit) {
        viewModel.getTotalDeliveredOrders(
            onSuccess = { count ->
                deliveredCount = count.toString()
            },
            onFailure = { error ->
                Toast.makeText(context, error, Toast.LENGTH_LONG).show()
            }
        )
    }
    LaunchedEffect(Unit) {
        viewModel.countUsers(
            onSuccess = { count ->
                userCount = count.toString()
            },
            onFailure = { error ->
                Toast.makeText(context, error, Toast.LENGTH_LONG).show()
            }
        )
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            BackButton(
                navController = navHostController,
                topBarTitle = "Statistical",
                spacing = 60.dp
            )
        },
        backgroundColor = ShopKartUtils.offWhite
    ) { innerPadding ->
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
                .padding(horizontal = 15.dp)
                .verticalScroll(
                    rememberScrollState()
                )
        ) {
            Spacer(modifier = Modifier.height(15.dp))
            TagLink("Total revenue: ", revenue, Color(0xFFc4cbff), navHostController, "revenue_screen", R.drawable.ic_statistical)
            Spacer(modifier = Modifier.height(15.dp))
            TagLink("All products: ", " $productCount products", Color(0xFFb8ecf3), navHostController, "products_screen", R.drawable.ic_cart)
            Spacer(modifier = Modifier.height(15.dp))
            TagLink("Stock: ", " $stockCount products", Color(0xFFd7e9e0), navHostController, "stock_screen", R.drawable.ic_info)
            Spacer(modifier = Modifier.height(15.dp))
            TagLink("Total ordered: ", " $orderedCount orders", Color(0xFFf9dbe5), navHostController, "ordered_screen", R.drawable.ic_orders)
            Spacer(modifier = Modifier.height(15.dp))
            TagLink("Total delivered: ", " $deliveredCount orders", Color(0xFFf9f3d2), navHostController, "delivered_screen", R.drawable.on_the_way)
            Spacer(modifier = Modifier.height(15.dp))
            TagLink("Users: ", " $userCount users", Color(0xFFc4cbff), navHostController, "users_screen", R.drawable.ic_profile)
        }
    }
}

@Composable
fun TagLink(
    title: String,
    value: String,
    backgroundColor: Color,
    navHostController: NavHostController,
    destination: String,
    iconResId: Int // Tham số để truyền ID biểu tượng
) {
    Button(
        onClick = { navHostController.navigate(destination) },
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp) // Chiều cao của nút
            .padding(horizontal = 15.dp), // Khoảng đệm ngang
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            backgroundColor = backgroundColor,
            contentColor = Color.Black
        )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start, // Khoảng cách giữa tiêu đề và giá trị
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                painter = painterResource(id = iconResId), // Sử dụng iconResId để lấy biểu tượng tương ứng
                contentDescription = "Icon",
                modifier = Modifier.size(25.dp).padding(end=8.dp)
            )
            Text(
                text = title,
                style = TextStyle(
                    fontSize = 16.sp, // Kích thước phông chữ
                    fontWeight = FontWeight.Bold,
                    fontFamily = roboto
                )
            )
            Text(
                text = value,
                style = TextStyle(
                    fontSize = 16.sp, // Kích thước phông chữ
                    fontWeight = FontWeight.Bold,
                    fontFamily = roboto
                )
            )
        }
    }
}
