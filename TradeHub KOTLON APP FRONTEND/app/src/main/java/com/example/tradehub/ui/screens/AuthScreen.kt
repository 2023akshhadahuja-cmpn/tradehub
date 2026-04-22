package com.example.tradehub.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp

@Composable
fun AuthScreen(modifier: Modifier = Modifier) {
    var isLoginMode by remember { mutableStateOf(true) }

    Row(
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .requiredWidth(width = 392.dp)
            .requiredHeight(height = 852.dp)
            .background(color = Color.White)
            .padding(start = 0.000003814697265625.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(23.98.dp, Alignment.Top),
            modifier = Modifier
                .requiredWidth(width = 360.dp)
                .requiredHeight(height = 751.dp)
        ) {
            // Header Section
            Column(
                verticalArrangement = Arrangement.spacedBy(15.98.dp, Alignment.Top),
                modifier = Modifier
                    .fillMaxWidth()
                    .requiredHeight(height = 132.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .requiredHeight(height = 48.dp)
                ) {
                    Text(
                        text = "🏺",
                        color = Color(0xff0a0a0a),
                        textAlign = TextAlign.Center,
                        lineHeight = 1.em,
                        style = TextStyle(fontSize = 48.sp),
                        modifier = Modifier
                            .align(alignment = Alignment.TopCenter)
                            .offset(y = (-5.95).dp)
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .requiredHeight(height = 36.dp)
                ) {
                    Text(
                        text = "Trade Hub",
                        color = Color(0xff0a0a0a),
                        textAlign = TextAlign.Center,
                        lineHeight = 1.2.em,
                        style = TextStyle(fontSize = 30.sp, fontWeight = FontWeight.Bold),
                        modifier = Modifier
                            .align(alignment = Alignment.TopCenter)
                            .offset(y = (-2.79).dp)
                    )
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .requiredHeight(height = 24.dp)
                ) {
                    Text(
                        text = "Discover timeless treasures on Trade Hub",
                        color = Color(0xff717182),
                        textAlign = TextAlign.Center,
                        lineHeight = 1.5.em,
                        style = TextStyle(fontSize = 16.sp),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // Tab Switcher and Content
            Column(
                verticalArrangement = Arrangement.spacedBy(15.98.dp, Alignment.Top),
                modifier = Modifier
                    .fillMaxWidth()
                    .requiredHeight(height = 595.dp)
            ) {
                // Tab Switcher
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .requiredHeight(height = 48.dp)
                        .clip(shape = RoundedCornerShape(12.dp))
                        .background(color = Color(0xffececf0))
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    // Login Tab
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .requiredHeight(height = 40.dp)
                            .clip(shape = RoundedCornerShape(10.dp))
                            .background(
                                if (isLoginMode) Color(0xffbb4d00) else Color.Transparent
                            )
                            .clickable { isLoginMode = true },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Login",
                            color = if (isLoginMode) Color.White else Color(0xff0a0a0a),
                            textAlign = TextAlign.Center,
                            lineHeight = 1.43.em,
                            style = TextStyle(
                                fontSize = 14.sp,
                                fontWeight = if (isLoginMode) FontWeight.Bold else FontWeight.Normal
                            )
                        )
                    }

                    // Sign Up Tab
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .requiredHeight(height = 40.dp)
                            .clip(shape = RoundedCornerShape(10.dp))
                            .background(
                                if (!isLoginMode) Color(0xffbb4d00) else Color.Transparent
                            )
                            .clickable { isLoginMode = false },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Sign Up",
                            color = if (!isLoginMode) Color.White else Color(0xff0a0a0a),
                            textAlign = TextAlign.Center,
                            lineHeight = 1.43.em,
                            style = TextStyle(
                                fontSize = 14.sp,
                                fontWeight = if (!isLoginMode) FontWeight.Bold else FontWeight.Normal
                            )
                        )
                    }
                }

                // Content based on selected tab
                if (isLoginMode) {
                    LoginContent()
                } else {
                    SignupContent()
                }
            }
        }
    }
}

@Composable
private fun LoginContent() {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = Color.White,
        border = BorderStroke(1.7907299995422363.dp, Color.Black.copy(alpha = 0.1f)),
        modifier = Modifier
            .clip(shape = RoundedCornerShape(14.dp))
            .fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .requiredWidth(width = 360.dp)
                .requiredHeight(height = 441.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(15.98.dp)
            ) {
                // Header
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Welcome Back",
                        color = Color(0xff0a0a0a),
                        lineHeight = 1.em,
                        style = TextStyle(fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    )
                    Text(
                        text = "Login to continue your antique journey",
                        color = Color(0xff717182),
                        lineHeight = 1.5.em,
                        style = TextStyle(fontSize = 14.sp)
                    )
                }

                // Email Field
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(7.97.dp)
                ) {
                    Text(
                        text = "Email or Phone",
                        color = Color(0xff0a0a0a),
                        lineHeight = 1.em,
                        style = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .requiredHeight(height = 44.dp)
                            .clip(shape = RoundedCornerShape(8.dp))
                            .background(color = Color(0xfff3f3f5))
                            .border(border = BorderStroke(1.0.dp, Color.Black.copy(alpha = 0.1f)), shape = RoundedCornerShape(8.dp))
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text(
                            text = "john@example.com",
                            color = Color(0xff717182),
                            style = TextStyle(fontSize = 14.sp)
                        )
                    }
                }

                // Password Field
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(7.97.dp)
                ) {
                    Text(
                        text = "Password",
                        color = Color(0xff0a0a0a),
                        lineHeight = 1.em,
                        style = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .requiredHeight(height = 44.dp)
                            .clip(shape = RoundedCornerShape(8.dp))
                            .background(color = Color(0xfff3f3f5))
                            .border(border = BorderStroke(1.0.dp, Color.Black.copy(alpha = 0.1f)), shape = RoundedCornerShape(8.dp))
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text(
                            text = "••••••••",
                            color = Color(0xff717182),
                            style = TextStyle(fontSize = 14.sp)
                        )
                    }
                }

                // Forgot Password Link
                Text(
                    text = "Forgot password?",
                    color = Color(0xffbb4d00),
                    style = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Medium),
                    modifier = Modifier.clickable { }
                )

                // Login Button
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .requiredHeight(height = 48.dp)
                        .clip(shape = RoundedCornerShape(8.dp))
                        .background(color = Color(0xffbb4d00))
                        .clickable { },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Login",
                        color = Color.White,
                        textAlign = TextAlign.Center,
                        lineHeight = 1.43.em,
                        style = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    )
                }

                // Divider
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Spacer(modifier = Modifier
                        .weight(1f)
                        .requiredHeight(1.dp)
                        .background(Color.Black.copy(alpha = 0.1f)))
                    Text(
                        text = "OR",
                        color = Color(0xff717182),
                        style = TextStyle(fontSize = 12.sp),
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )
                    Spacer(modifier = Modifier
                        .weight(1f)
                        .requiredHeight(1.dp)
                        .background(Color.Black.copy(alpha = 0.1f)))
                }

                // Google Sign In
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color.White,
                    border = BorderStroke(1.0.dp, Color.Black.copy(alpha = 0.1f)),
                    modifier = Modifier
                        .clip(shape = RoundedCornerShape(8.dp))
                        .fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .requiredHeight(height = 48.dp)
                            .clickable { },
                        contentAlignment = Alignment.Center
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "Continue with Google",
                                color = Color(0xff0a0a0a),
                                textAlign = TextAlign.Center,
                                lineHeight = 1.43.em,
                                style = TextStyle(fontSize = 14.sp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SignupContent() {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = Color.White,
        border = BorderStroke(1.7907299995422363.dp, Color.Black.copy(alpha = 0.1f)),
        modifier = Modifier
            .clip(shape = RoundedCornerShape(14.dp))
            .fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .requiredWidth(width = 360.dp)
                .requiredHeight(height = 480.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(15.98.dp)
            ) {
                // Header
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Create Account",
                        color = Color(0xff0a0a0a),
                        lineHeight = 1.em,
                        style = TextStyle(fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    )
                    Text(
                        text = "Join our community of collectors and sellers",
                        color = Color(0xff717182),
                        lineHeight = 1.5.em,
                        style = TextStyle(fontSize = 14.sp)
                    )
                }

                // Full Name Field
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(7.97.dp)
                ) {
                    Text(
                        text = "Full Name",
                        color = Color(0xff0a0a0a),
                        lineHeight = 1.em,
                        style = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .requiredHeight(height = 44.dp)
                            .clip(shape = RoundedCornerShape(8.dp))
                            .background(color = Color(0xfff3f3f5))
                            .border(border = BorderStroke(1.0.dp, Color.Black.copy(alpha = 0.1f)), shape = RoundedCornerShape(8.dp))
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text(
                            text = "John Collector",
                            color = Color(0xff717182),
                            style = TextStyle(fontSize = 14.sp)
                        )
                    }
                }

                // Email Field
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(7.97.dp)
                ) {
                    Text(
                        text = "Email",
                        color = Color(0xff0a0a0a),
                        lineHeight = 1.em,
                        style = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .requiredHeight(height = 44.dp)
                            .clip(shape = RoundedCornerShape(8.dp))
                            .background(color = Color(0xfff3f3f5))
                            .border(border = BorderStroke(1.0.dp, Color.Black.copy(alpha = 0.1f)), shape = RoundedCornerShape(8.dp))
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text(
                            text = "john@example.com",
                            color = Color(0xff717182),
                            style = TextStyle(fontSize = 14.sp)
                        )
                    }
                }

                // Create Account Button
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .requiredHeight(height = 48.dp)
                        .clip(shape = RoundedCornerShape(8.dp))
                        .background(color = Color(0xffbb4d00))
                        .clickable { },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Create Account",
                        color = Color.White,
                        textAlign = TextAlign.Center,
                        lineHeight = 1.43.em,
                        style = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    )
                }
            }
        }
    }
}

@Preview(widthDp = 392, heightDp = 852)
@Composable
private fun AuthScreenPreview() {
    AuthScreen(Modifier)
}

