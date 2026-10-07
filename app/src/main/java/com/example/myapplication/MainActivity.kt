package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFF5F5F5)
                ) {
                    HUSTStudentIdCard()
                }
            }
        }
    }
}

@Composable
fun HUSTStudentIdCard() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .width(343.dp)
                .height(540.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFFEAEAEA))
                .border(1.dp, Color(0xFFE0E0E0), RoundedCornerShape(16.dp))
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo),
                    contentDescription = "Logo HUST",
                    modifier = Modifier.size(45.dp, 60.dp),
                    contentScale = ContentScale.Fit
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = "ĐẠI HỌC\nBÁCH KHOA HÀ NỘI",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        lineHeight = 18.sp,
                        color = Color(0xFF333333)
                    )
                    Text(
                        text = "HANOI UNIVERSITY\nOF SCIENCE AND TECHNOLOGY",
                        fontSize = 10.sp,
                        lineHeight = 12.sp,
                        color = Color.DarkGray
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = Color(0xFFD32F2F), thickness = 1.5.dp)
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "THẺ SINH VIÊN",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 18.sp,
                color = Color(0xFF4A4A4A)
            )
            Text(
                text = "Student ID Card",
                fontSize = 12.sp,
                lineHeight = 16.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(8.dp))

            Image(
                painter = painterResource(id = R.drawable.avatar),
                contentDescription = "Ảnh đại diện",
                modifier = Modifier
                    .size(170.dp, 170.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "NGUYỄN ĐẠI DƯƠNG",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 23.sp,
                color = Color(0xFF333333)
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = "TRƯỜNG CÔNG NGHỆ THÔNG TIN VÀ TRUYỀN THÔNG",
                fontWeight = FontWeight.Bold,
                fontSize = 10.sp,
                lineHeight = 16.sp,
                color = Color(0xFF4A4A4A),
                textAlign = TextAlign.Center
            )
            Text(
                text = "School of Information and Communication Technology",
                fontSize = 10.sp,
                lineHeight = 14.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.weight(1f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Box(contentAlignment = Alignment.CenterStart) {
                    Image(
                        painter = painterResource(id = R.drawable.hust_text),
                        contentDescription = "Watermark",
                        modifier = Modifier
                            .width(177.5.dp)
                            .offset(x = 7.dp, y = (0).dp),
                        contentScale = ContentScale.FillWidth,
                        alpha = 0.10f,
                        colorFilter = ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(0f) })
                    )
                        Column {
                            InfoRow(label = "Ngày sinh/ DOB", value = ": 19/01/2006")
                            InfoRow(label = "MSSV/ Student ID", value = ": 202416467")
                            InfoRow(label = "Khoá/ Intake", value = ": K69")
                            InfoRow(label = "Giá trị đến/ Valid until", value = ": 30/07/2028")
                        }
                }
                Image(
                    painter = painterResource(id = R.drawable.qr),
                    contentDescription = "Mã QR",
                    modifier = Modifier.size(72.5.dp),
                    contentScale = ContentScale.Fit,
                )
            }
        }
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier.padding(vertical = 1.dp)
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            lineHeight = 16.sp,
            color = Color.DarkGray,
            modifier = Modifier.width(135.dp)
        )
        Text(
            text = value,
            fontSize = 12.sp,
            lineHeight = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF333333)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HUSTStudentIdCardPreview() {
    MyApplicationTheme {
        HUSTStudentIdCard()
    }
}