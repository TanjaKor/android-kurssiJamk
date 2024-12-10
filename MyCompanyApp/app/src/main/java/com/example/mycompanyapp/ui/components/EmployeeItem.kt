package com.example.mycompanyapp.ui.components

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.mycompanyapp.R
import com.example.mycompanyapp.model.Employee

@Composable
fun EmployeeItem(employee: Employee, showDepartment: Boolean) {
    val ctx = LocalContext.current
    Column(modifier = Modifier
        .padding(8.dp)
        .fillMaxWidth()) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ){
            AsyncImage(
                model = employee.img,
                error = painterResource(R.drawable.ic_connection_error),
                placeholder = painterResource(R.drawable.loading_img),
                contentDescription = stringResource(R.string.avatar_desc)
            )
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Row for first and last name with horizontal spacing only
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = employee.first_name,
                        style = TextStyle(fontSize = 20.sp, fontWeight = FontWeight.Bold),
                    )
                    Text(
                        text = employee.last_name,
                        style = TextStyle(fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    )
                }

                if (showDepartment) {
                    Text(
                        text = employee.department,
                        style = TextStyle(
                            fontWeight = FontWeight.Bold,
                            fontStyle = FontStyle.Italic
                        ),
                    )
                }
                Row {
                    Icon(
                        modifier = Modifier.padding(end=5.dp),
                        imageVector = Icons.Filled.Call,
                        contentDescription = "Call Icon"
                    )
                    Text(
                        text = employee.phone,
                        style = TextStyle(Color.Blue),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 0.dp)
                            .clickable {

                                val intent = Intent(Intent.ACTION_VIEW).apply {
                                    data = Uri.parse("tel:${employee.phone}")
                                }

                                // Use Intent.createChooser to show available apps
                                val chooserIntent = Intent.createChooser(
                                    intent,
                                    "Choose an app to make a call"
                                )

                                if (chooserIntent.resolveActivity(ctx.packageManager) != null) {
                                    ctx.startActivity(chooserIntent)
                                } else {
                                    Toast
                                        .makeText(
                                            ctx,
                                            "No available app to handle the request",
                                            Toast.LENGTH_LONG
                                        )
                                        .show()
                                }
                            }
                    )
                }
                Row {
                    Icon(
                        modifier = Modifier.padding(end=5.dp),
                        imageVector = Icons.Filled.Email,
                        contentDescription = "Email Icon"
                    )
                    Text(
                        text = employee.email,
                        style = TextStyle(Color.Blue),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 0.dp)
                            .clickable {
                                val intent = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_EMAIL, arrayOf(employee.email))
                                }
                                if (intent.resolveActivity(ctx.packageManager) != null) {
                                    ctx.startActivity(intent)
                                }
                            }
                    )
                }

            }

        }

    }

}
