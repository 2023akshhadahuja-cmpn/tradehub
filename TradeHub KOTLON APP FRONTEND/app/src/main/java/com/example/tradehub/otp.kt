package com.example.tradehub

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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

@Composable
fun Mad(modifier: Modifier = Modifier) {
    Row(
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .requiredWidth(width = 393.dp)
            .requiredHeight(height = 851.dp)
            .background(color = Color.White)
            .padding(end = 0.0000095367431640625.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = Color.White,
            border = BorderStroke(1.187790036201477.dp, Color.Black.copy(alpha = 0.1f)),
            modifier = Modifier
                .clip(shape = RoundedCornerShape(14.dp))
        ) {
            Box(
                modifier = Modifier
                    .requiredWidth(width = 361.dp)
                    .requiredHeight(height = 306.dp)
            ) {
                Box(
                    modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 1.19.dp,
                            y = 1.19.dp)
                        .requiredWidth(width = 359.dp)
                        .requiredHeight(height = 94.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .align(alignment = Alignment.TopStart)
                            .offset(x = 24.dp,
                                y = 24.dp)
                            .requiredWidth(width = 311.dp)
                            .requiredHeight(height = 16.dp)
                    ) {
                        Text(
                            text = "Verify OTP",
                            color = Color(0xff0a0a0a),
                            textAlign = TextAlign.Center,
                            lineHeight = 1.em,
                            style = TextStyle(
                                fontSize = 16.sp),
                            modifier = Modifier
                                .align(alignment = Alignment.TopStart)
                                .offset(x = 116.5.dp,
                                    y = (-2.56).dp))
                    }
                    Box(
                        modifier = Modifier
                            .align(alignment = Alignment.TopStart)
                            .offset(x = 24.dp,
                                y = 45.99.dp)
                            .requiredWidth(width = 311.dp)
                            .requiredHeight(height = 48.dp)
                    ) {
                        Text(
                            text = "Enter the verification code sent to your phone",
                            color = Color(0xff717182),
                            textAlign = TextAlign.Center,
                            lineHeight = 1.5.em,
                            style = TextStyle(
                                fontSize = 16.sp),
                            modifier = Modifier
                                .align(alignment = Alignment.TopStart)
                                .offset(x = 18.41.dp,
                                    y = (-1.81).dp)
                                .requiredWidth(width = 274.dp))
                    }
                }
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.Top),
                    modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 25.18.dp,
                            y = 119.17.dp)
                        .requiredWidth(width = 311.dp)
                        .requiredHeight(height = 162.dp)
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp, Alignment.Top),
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
                                text = "Verification Code",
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
                                .border(border = BorderStroke(1.187790036201477.dp, Color.Black),
                                    shape = RoundedCornerShape(8.dp))
                                .padding(horizontal = 12.dp,
                                    vertical = 4.dp)
                        ) {
                            Text(
                                text = "000000",
                                color = Color(0xff717182),
                                textAlign = TextAlign.Center,
                                style = TextStyle(
                                    fontSize = 24.sp,
                                    letterSpacing = 2.4.sp))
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
                            text = "Verify & Continue",
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            lineHeight = 1.43.em,
                            style = TextStyle(
                                fontSize = 14.sp),
                            modifier = Modifier
                                .align(alignment = Alignment.TopStart)
                                .offset(x = 101.42.dp,
                                    y = 6.dp))
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .requiredHeight(height = 36.dp)
                            .clip(shape = RoundedCornerShape(8.dp))
                    ) {
                        Text(
                            text = "Back to Login",
                            color = Color(0xff0a0a0a),
                            textAlign = TextAlign.Center,
                            lineHeight = 1.43.em,
                            style = TextStyle(
                                fontSize = 14.sp),
                            modifier = Modifier
                                .align(alignment = Alignment.TopStart)
                                .offset(x = 113.32.dp,
                                    y = 6.dp))
                    }
                }
            }
        }
    }
}

@Preview(widthDp = 393, heightDp = 851)
@Composable
private fun MadPreview() {
    Mad(Modifier)
}