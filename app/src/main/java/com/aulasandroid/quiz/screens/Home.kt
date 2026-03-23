package com.aulasandroid.quiz.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aulasandroid.quiz.R

@Composable
fun HomeScreen(modifier: Modifier) {
    var name by remember {
        mutableStateOf("")
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(95, 208, 240, 255))
            .padding(vertical = 100.dp, horizontal = 60.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(70.dp)
    ) {
        Image(
            painterResource(R.drawable.quiz),
            contentDescription = "Quiz"
        )

        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                text = "QUIZATRON 3000",
                fontSize = 36.sp
            )

            OutlinedTextField(
                value = name,
                onValueChange = {
                    name = it
                },
                label = {
                    Text(
                        text = "Nome"
                    )
                },
                placeholder = {
                    Text(
                        text = "Digite ser nome"
                    )
                },
                modifier = Modifier
                    .fillMaxWidth(),
                shape = CircleShape,
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color(242, 141, 202, 255),
                    focusedBorderColor = Color(242, 141, 202, 255),
                    focusedLabelColor = Color(242, 141, 202, 255),
                    unfocusedLabelColor = Color(242, 141, 202, 255),
                    focusedPlaceholderColor = Color(242, 141, 202, 255),
                    unfocusedPlaceholderColor = Color(242, 141, 202, 255),
                    focusedContainerColor = Color(255, 224, 234, 255),
                    focusedTextColor = Color(242, 141, 202, 255),
                    unfocusedTextColor = Color(242, 141, 202, 255),
                    cursorColor = Color(242, 141, 202, 255)
                )
            )

            Button(
                onClick = {/*TODO*/},
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(242, 212, 49, 255),
                ),
                modifier = Modifier
                    .padding(horizontal = 50.dp)
                    .fillMaxWidth(),
                border = ButtonDefaults.outlinedButtonBorder(true)
            ) {
                Text(
                    text = "COMEÇAR!",
                    fontSize = 24.sp,
                    color = Color.Black
                )
            }
        }

    }
}
