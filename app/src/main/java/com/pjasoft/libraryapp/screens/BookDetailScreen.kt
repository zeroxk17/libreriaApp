package com.pjasoft.libraryapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.pjasoft.libraryapp.models.books
import com.pjasoft.libraryapp.ui.theme.HeaderGreen

@Composable
fun BookDetailScreen(
    id: Int
) {
    val book = books.firstOrNull { b -> b.id == id }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxWidth()
            .background(HeaderGreen)
            .padding(vertical = 24.dp)
    ) {
        AsyncImage(
            model = book?.image,
            contentDescription = book?.title,
            modifier = Modifier
                .width(160.dp)
                .height(230.dp)
        )
        Text(
            text = book?.title ?: "Sin titulo",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            modifier = Modifier.padding(top = 12.dp)
        )
        Text(
            text = book?.author ?: "Sin autor",
            color = Color.White,
            fontSize = 14.sp,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun BookDetailScreenPreview() {
    BookDetailScreen(id = 1)
}

