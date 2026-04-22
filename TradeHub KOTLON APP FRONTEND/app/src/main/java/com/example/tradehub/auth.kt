package com.example.tradehub

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp

// Main Auth Screen with Tab Switching
@Composable
fun AuthScreen(
    modifier: Modifier = Modifier,
    onLoginSuccess: () -> Unit = {}
) {
    var isLoginSelected by remember { mutableStateOf(true) }

    Box(
        modifier = modifier
            .requiredWidth(width = 392.dp)
            .requiredHeight(height = 852.dp)
            .background(color = Color.White)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
        ) {
            // Header Section
            Spacer(modifier = Modifier.requiredHeight(16.dp))

            // App Icon
            Text(
                text = "🏺",
                color = Color(0xff0a0a0a),
                textAlign = TextAlign.Center,
                lineHeight = 1.em,
                style = TextStyle(fontSize = 48.sp),
                modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(modifier = Modifier.requiredHeight(8.dp))

            // App Name
            Text(
                text = "TradeHub",
                color = Color(0xff0a0a0a),
                textAlign = TextAlign.Center,
                lineHeight = 1.2.em,
                style = TextStyle(fontSize = 30.sp)
            )

            Spacer(modifier = Modifier.requiredHeight(8.dp))

            // Tagline
            Text(
                text = "Discover timeless treasures from the past",
                color = Color(0xff717182),
                textAlign = TextAlign.Center,
                lineHeight = 1.5.em,
                style = TextStyle(fontSize = 16.sp),
                modifier = Modifier.padding(horizontal = 24.dp)
            )

            Spacer(modifier = Modifier.requiredHeight(16.dp))

            // Tab Switcher (moved below header)
            TabSwitcher(
                isLoginSelected = isLoginSelected,
                onTabSelected = { isLogin -> isLoginSelected = isLogin }
            )

            Spacer(modifier = Modifier.requiredHeight(16.dp))

            // Show Login or Signup based on selection
            if (isLoginSelected) {
                Login(onLoginSuccess = onLoginSuccess)
            } else {
                Signup()
            }
        }
    }
}

// Custom Tab Switcher Component
@Composable
fun TabSwitcher(
    isLoginSelected: Boolean,
    onTabSelected: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        horizontalArrangement = Arrangement.Center,
        modifier = modifier
            .requiredWidth(width = 360.dp)
            .requiredHeight(height = 36.dp)
            .clip(shape = RoundedCornerShape(14.dp))
            .background(color = Color(0xffececf0))
            .padding(4.dp)
    ) {
        // Login Tab
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .weight(1f)
                .requiredHeight(height = 28.dp)
                .clip(shape = RoundedCornerShape(10.dp))
                .background(
                    color = if (isLoginSelected) Color.White else Color.Transparent
                )
                .clickable { onTabSelected(true) }
        ) {
            Text(
                text = "Login",
                color = if (isLoginSelected) Color(0xff0a0a0a) else Color(0xff717182),
                textAlign = TextAlign.Center,
                style = TextStyle(fontSize = 14.sp)
            )
        }

        // Sign Up Tab
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .weight(1f)
                .requiredHeight(height = 28.dp)
                .clip(shape = RoundedCornerShape(10.dp))
                .background(
                    color = if (!isLoginSelected) Color.White else Color.Transparent
                )
                .clickable { onTabSelected(false) }
        ) {
            Text(
                text = "Sign Up",
                color = if (!isLoginSelected) Color(0xff0a0a0a) else Color(0xff717182),
                textAlign = TextAlign.Center,
                style = TextStyle(fontSize = 14.sp)
            )
        }
    }
}

@Composable
fun Login(
    modifier: Modifier = Modifier,
    onLoginSuccess: () -> Unit = {}
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
            .background(color = Color.White)
            .padding(horizontal = 16.dp)
    ) {
        // Removed duplicate header - now shown in AuthScreen
        Column(
            verticalArrangement = Arrangement.spacedBy(7.97.dp, Alignment.Top),
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = Color.White,
                border = BorderStroke(1.7907299995422363.dp, Color.Black.copy(alpha = 0.1f)),
                modifier = Modifier
                    .clip(shape = RoundedCornerShape(14.dp))
            ) {
                    Box(
                        modifier = Modifier
                            .requiredWidth(width = 360.dp)
                            .requiredHeight(height = 441.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .align(alignment = Alignment.TopStart)
                                .offset(x = 1.79.dp,
                                    y = 1.79.dp)
                                .requiredWidth(width = 357.dp)
                                .requiredHeight(height = 70.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .align(alignment = Alignment.TopStart)
                                    .offset(x = 23.98.dp,
                                        y = 23.98.dp)
                                    .requiredWidth(width = 309.dp)
                                    .requiredHeight(height = 16.dp)
                            ) {
                                Text(
                                    text = "Welcome Back",
                                    color = Color(0xff0a0a0a),
                                    lineHeight = 1.em,
                                    style = TextStyle(
                                        fontSize = 16.sp),
                                    modifier = Modifier
                                        .align(alignment = Alignment.TopStart)
                                        .offset(x = 0.dp,
                                            y = (-2.58).dp))
                            }
                            Row(
                                modifier = Modifier
                                    .align(alignment = Alignment.TopStart)
                                    .offset(x = 23.98.dp,
                                        y = 45.97.dp)
                                    .requiredWidth(width = 309.dp)
                                    .requiredHeight(height = 24.dp)
                            ) {
                                Text(
                                    text = "Login to continue your antique journey",
                                    color = Color(0xff717182),
                                    lineHeight = 1.5.em,
                                    style = TextStyle(
                                        fontSize = 16.sp),
                                    modifier = Modifier
                                        .fillMaxWidth())
                            }
                        }
                        Box(
                            modifier = Modifier
                                .align(alignment = Alignment.TopStart)
                                .offset(x = 25.77.dp,
                                    y = 95.75.dp)
                                .requiredWidth(width = 309.dp)
                                .requiredHeight(height = 320.dp)
                        ) {
                            Column(
                                verticalArrangement = Arrangement.spacedBy(7.97.dp, Alignment.Top),
                                modifier = Modifier
                                    .requiredWidth(width = 309.dp)
                                    .requiredHeight(height = 58.dp)
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.Start),
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .requiredHeight(height = 14.dp)
                                ) {
                                    Text(
                                        text = "Email or Phone",
                                        color = Color(0xff0a0a0a),
                                        lineHeight = 1.em,
                                        style = TextStyle(
                                            fontSize = 14.sp))
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .requiredHeight(height = 36.dp)
                                        .clip(shape = RoundedCornerShape(8.dp))
                                        .background(color = Color(0xfff3f3f5))
                                        .border(border = BorderStroke(1.7907299995422363.dp, Color.Black),
                                            shape = RoundedCornerShape(8.dp))
                                        .padding(horizontal = 12.dp,
                                            vertical = 4.dp)
                                ) {
                                    Text(
                                        text = "john@example.com",
                                        color = Color(0xff717182),
                                        style = TextStyle(
                                            fontSize = 16.sp))
                                }
                            }
                            Column(
                                verticalArrangement = Arrangement.spacedBy(7.97.dp, Alignment.Top),
                                modifier = Modifier
                                    .align(alignment = Alignment.TopStart)
                                    .offset(x = 0.dp,
                                        y = 73.92.dp)
                                    .requiredWidth(width = 309.dp)
                                    .requiredHeight(height = 58.dp)
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.Start),
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .requiredHeight(height = 14.dp)
                                ) {
                                    Text(
                                        text = "Password",
                                        color = Color(0xff0a0a0a),
                                        lineHeight = 1.em,
                                        style = TextStyle(
                                            fontSize = 14.sp))
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .requiredHeight(height = 36.dp)
                                        .clip(shape = RoundedCornerShape(8.dp))
                                        .background(color = Color(0xfff3f3f5))
                                        .border(border = BorderStroke(1.7907299995422363.dp, Color.Black),
                                            shape = RoundedCornerShape(8.dp))
                                        .padding(horizontal = 12.dp,
                                            vertical = 4.dp)
                                ) {
                                    Text(
                                        text = "••••••••",
                                        color = Color(0xff717182),
                                        style = TextStyle(
                                            fontSize = 16.sp))
                                }
                            }
                            Box(
                                modifier = Modifier
                                    .align(alignment = Alignment.TopStart)
                                    .offset(x = 0.dp,
                                        y = 147.85.dp)
                                    .requiredWidth(width = 112.dp)
                                    .requiredHeight(height = 36.dp)
                                    .clip(shape = RoundedCornerShape(8.dp))
                            ) {
                                Text(
                                    text = "Forgot password?",
                                    color = Color(0xffbb4d00),
                                    textAlign = TextAlign.Center,
                                    lineHeight = 1.43.em,
                                    style = TextStyle(
                                        fontSize = 14.sp),
                                    modifier = Modifier
                                        .align(alignment = Alignment.TopStart)
                                        .offset(x = 0.dp,
                                            y = 6.dp))
                            }
                            Box(
                                modifier = Modifier
                                    .align(alignment = Alignment.TopStart)
                                    .offset(x = 0.dp,
                                        y = 199.81.dp)
                                    .requiredWidth(width = 309.dp)
                                    .requiredHeight(height = 36.dp)
                                    .clip(shape = RoundedCornerShape(8.dp))
                                    .background(color = Color(0xffbb4d00))
                                    .clickable { onLoginSuccess() }
                            ) {
                                Text(
                                    text = "Login",
                                    color = Color.White,
                                    textAlign = TextAlign.Center,
                                    lineHeight = 1.43.em,
                                    style = TextStyle(
                                        fontSize = 14.sp),
                                    modifier = Modifier
                                        .align(alignment = Alignment.TopStart)
                                        .offset(x = 137.6.dp,
                                            y = 6.dp))
                            }
                            Box(
                                modifier = Modifier
                                    .align(alignment = Alignment.TopStart)
                                    .offset(x = 0.dp,
                                        y = 251.77.dp)
                                    .requiredWidth(width = 309.dp)
                                    .requiredHeight(height = 16.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .requiredWidth(width = 309.dp)
                                        .requiredHeight(height = 16.dp)
                                ) {
                                    Spacer(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .requiredHeight(height = 2.dp))
                                }
                                Row(
                                    horizontalArrangement = Arrangement.Center,
                                    modifier = Modifier
                                        .requiredWidth(width = 309.dp)
                                        .requiredHeight(height = 16.dp)
                                        .padding(end = 0.0000152587890625.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .requiredWidth(width = 126.dp)
                                            .requiredHeight(height = 16.dp)
                                            .background(color = Color.White)
                                    ) {
                                        Text(
                                            text = "OR CONTINUE WITH",
                                            color = Color(0xff717182),
                                            lineHeight = 1.33.em,
                                            style = TextStyle(
                                                fontSize = 12.sp),
                                            modifier = Modifier
                                                .align(alignment = Alignment.TopStart)
                                                .offset(x = 7.97.dp,
                                                    y = (-2.79).dp))
                                    }
                                }
                            }
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = Color.White,
                                border = BorderStroke(1.7907299995422363.dp, Color.Black.copy(alpha = 0.1f)),
                                modifier = Modifier
                                    .align(alignment = Alignment.TopStart)
                                    .offset(x = 0.dp,
                                        y = 283.72.dp)
                                    .clip(shape = RoundedCornerShape(8.dp))
                            ) {
                                Box(
                                    modifier = Modifier
                                        .requiredWidth(width = 309.dp)
                                        .requiredHeight(height = 36.dp)
                                ) {
                                    Text(
                                        text = "Continue with Google",
                                        color = Color(0xff0a0a0a),
                                        textAlign = TextAlign.Center,
                                        lineHeight = 1.43.em,
                                        style = TextStyle(
                                            fontSize = 14.sp),
                                        modifier = Modifier
                                            .align(alignment = Alignment.TopStart)
                                            .offset(x = 102.92.dp,
                                                y = 6.dp))
                                    // Google icon would go here
                                    /*
                                    Image(
                                        painter = painterResource(id = R.drawable.authscreen),
                                        contentDescription = "AuthScreen",
                                        modifier = Modifier
                                            .align(alignment = Alignment.TopStart)
                                            .offset(x = 69.dp,
                                                y = 9.99.dp)
                                            .requiredSize(size = 16.dp))
                                    */
                                }
                            }
                        }
                    }
                }
            } // End Surface
        } // End inner Column
    } // End outer Column

@Preview(widthDp = 392, heightDp = 852)
@Composable
private fun LoginPreview() {
    Login(Modifier)
}

@Composable
fun Signup(modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
            .background(color = Color.White)
            .padding(horizontal = 16.dp)
    ) {
        // Removed duplicate header - now shown in AuthScreen
        Column(
            verticalArrangement = Arrangement.spacedBy(7.97.dp, Alignment.Top),
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = Color.White,
                border = BorderStroke(1.7907299995422363.dp, Color.Black.copy(alpha = 0.1f)),
                modifier = Modifier
                    .clip(shape = RoundedCornerShape(14.dp))
            ) {
                    Box(
                        modifier = Modifier
                            .requiredWidth(width = 360.dp)
                            .requiredHeight(height = 551.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .align(alignment = Alignment.TopStart)
                                .offset(x = 1.79.dp,
                                    y = 1.79.dp)
                                .requiredWidth(width = 357.dp)
                                .requiredHeight(height = 94.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .align(alignment = Alignment.TopStart)
                                    .offset(x = 23.98.dp,
                                        y = 23.98.dp)
                                    .requiredWidth(width = 309.dp)
                                    .requiredHeight(height = 16.dp)
                            ) {
                                Text(
                                    text = "Create Account",
                                    color = Color(0xff0a0a0a),
                                    lineHeight = 1.em,
                                    style = TextStyle(
                                        fontSize = 16.sp),
                                    modifier = Modifier
                                        .align(alignment = Alignment.TopStart)
                                        .offset(x = 0.dp,
                                            y = (-2.58).dp))
                            }
                            Box(
                                modifier = Modifier
                                    .align(alignment = Alignment.TopStart)
                                    .offset(x = 23.98.dp,
                                        y = 45.97.dp)
                                    .requiredWidth(width = 309.dp)
                                    .requiredHeight(height = 48.dp)
                            ) {
                                Text(
                                    text = "Join our community of collectors and sellers",
                                    color = Color(0xff717182),
                                    lineHeight = 1.5.em,
                                    style = TextStyle(
                                        fontSize = 16.sp),
                                    modifier = Modifier
                                        .align(alignment = Alignment.TopStart)
                                        .offset(x = 0.dp,
                                            y = (-3).dp)
                                        .requiredWidth(width = 262.dp))
                            }
                        }
                        Column(
                            verticalArrangement = Arrangement.spacedBy(15.98.dp, Alignment.Top),
                            modifier = Modifier
                                .align(alignment = Alignment.TopStart)
                                .offset(x = 25.77.dp,
                                    y = 119.76.dp)
                                .requiredWidth(width = 309.dp)
                                .requiredHeight(height = 406.dp)
                        ) {
                            Column(
                                verticalArrangement = Arrangement.spacedBy(7.97.dp, Alignment.Top),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .requiredHeight(height = 58.dp)
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.Start),
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .requiredHeight(height = 14.dp)
                                ) {
                                    Text(
                                        text = "Full Name",
                                        color = Color(0xff0a0a0a),
                                        lineHeight = 1.em,
                                        style = TextStyle(
                                            fontSize = 14.sp))
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .requiredHeight(height = 36.dp)
                                        .clip(shape = RoundedCornerShape(8.dp))
                                        .background(color = Color(0xfff3f3f5))
                                        .border(border = BorderStroke(1.7907299995422363.dp, Color.Black),
                                            shape = RoundedCornerShape(8.dp))
                                        .padding(horizontal = 12.dp,
                                            vertical = 4.dp)
                                ) {
                                    Text(
                                        text = "John Collector",
                                        color = Color(0xff717182),
                                        style = TextStyle(
                                            fontSize = 16.sp))
                                }
                            }
                            Column(
                                verticalArrangement = Arrangement.spacedBy(7.97.dp, Alignment.Top),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .requiredHeight(height = 58.dp)
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.Start),
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .requiredHeight(height = 14.dp)
                                ) {
                                    Text(
                                        text = "Email",
                                        color = Color(0xff0a0a0a),
                                        lineHeight = 1.em,
                                        style = TextStyle(
                                            fontSize = 14.sp))
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .requiredHeight(height = 36.dp)
                                        .clip(shape = RoundedCornerShape(8.dp))
                                        .background(color = Color(0xfff3f3f5))
                                        .border(border = BorderStroke(1.7907299995422363.dp, Color.Black),
                                            shape = RoundedCornerShape(8.dp))
                                        .padding(horizontal = 12.dp,
                                            vertical = 4.dp)
                                ) {
                                    Text(
                                        text = "john@example.com",
                                        color = Color(0xff717182),
                                        style = TextStyle(
                                            fontSize = 16.sp))
                                }
                            }
                            Column(
                                verticalArrangement = Arrangement.spacedBy(7.97.dp, Alignment.Top),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .requiredHeight(height = 58.dp)
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.Start),
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .requiredHeight(height = 14.dp)
                                ) {
                                    Text(
                                        text = "Phone Number",
                                        color = Color(0xff0a0a0a),
                                        lineHeight = 1.em,
                                        style = TextStyle(
                                            fontSize = 14.sp))
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .requiredHeight(height = 36.dp)
                                        .clip(shape = RoundedCornerShape(8.dp))
                                        .background(color = Color(0xfff3f3f5))
                                        .border(border = BorderStroke(1.7907299995422363.dp, Color.Black),
                                            shape = RoundedCornerShape(8.dp))
                                        .padding(horizontal = 12.dp,
                                            vertical = 4.dp)
                                ) {
                                    Text(
                                        text = "+1 (555) 000-0000",
                                        color = Color(0xff717182),
                                        style = TextStyle(
                                            fontSize = 16.sp))
                                }
                            }
                            Column(
                                verticalArrangement = Arrangement.spacedBy(7.97.dp, Alignment.Top),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .requiredHeight(height = 58.dp)
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.Start),
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .requiredHeight(height = 14.dp)
                                ) {
                                    Text(
                                        text = "Password",
                                        color = Color(0xff0a0a0a),
                                        lineHeight = 1.em,
                                        style = TextStyle(
                                            fontSize = 14.sp))
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .requiredHeight(height = 36.dp)
                                        .clip(shape = RoundedCornerShape(8.dp))
                                        .background(color = Color(0xfff3f3f5))
                                        .border(border = BorderStroke(1.7907299995422363.dp, Color.Black),
                                            shape = RoundedCornerShape(8.dp))
                                        .padding(horizontal = 12.dp,
                                            vertical = 4.dp)
                                ) {
                                    Text(
                                        text = "••••••••",
                                        color = Color(0xff717182),
                                        style = TextStyle(
                                            fontSize = 16.sp))
                                }
                            }
                            Column(
                                verticalArrangement = Arrangement.spacedBy(7.97.dp, Alignment.Top),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .requiredHeight(height = 58.dp)
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.Start),
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .requiredHeight(height = 14.dp)
                                ) {
                                    Text(
                                        text = "I want to",
                                        color = Color(0xff0a0a0a),
                                        lineHeight = 1.em,
                                        style = TextStyle(
                                            fontSize = 14.sp))
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .requiredHeight(height = 36.dp)
                                        .clip(shape = RoundedCornerShape(8.dp))
                                        .background(color = Color(0xfff3f3f5))
                                        .border(border = BorderStroke(1.7907299995422363.dp, Color.Black),
                                            shape = RoundedCornerShape(8.dp))
                                        .padding(horizontal = 12.dp,
                                            vertical = 4.dp)
                                ) {
                                    Text(
                                        text = "Buy Items",
                                        color = Color(0xff717182),
                                        style = TextStyle(
                                            fontSize = 16.sp))
                                }
                            }
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .requiredHeight(height = 36.dp)
                                    .clip(shape = RoundedCornerShape(8.dp))
                                    .background(color = Color(0xffbb4d00))
                            ) {
                                Text(
                                    text = "Create Account",
                                    color = Color.White,
                                    textAlign = TextAlign.Center,
                                    lineHeight = 1.43.em,
                                    style = TextStyle(
                                        fontSize = 14.sp),
                                    modifier = Modifier
                                        .align(alignment = Alignment.TopStart)
                                        .offset(x = 106.82.dp,
                                            y = 6.dp))
                            }
                        }
                    }
                }
            } // End Surface
        } // End inner Column
    } // End outer Column

@Preview(widthDp = 392, heightDp = 852)
@Composable
private fun SignupPreview() {
    Signup(Modifier)
}

@Preview(widthDp = 392, heightDp = 852)
@Composable
private fun AuthScreenPreview() {
    AuthScreen()
}


