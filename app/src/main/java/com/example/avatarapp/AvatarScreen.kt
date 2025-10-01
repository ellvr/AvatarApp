package com.example.avatarapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.avatarapp.R


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AvatarScreen() {
    var isBrowVisible by remember { mutableStateOf(true) }
    var isEyeVisible by remember { mutableStateOf(true) }
    var isNoseVisible by remember { mutableStateOf(true) }
    var isMouthVisible by remember { mutableStateOf(true) }


    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("AvatarApp", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFE57373))
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.face_0004),
                    contentDescription = "Base Avatar",
                    modifier = Modifier.fillMaxWidth()
                )

                if (isEyeVisible) {
                    Image(
                        painter = painterResource(id = R.drawable.face_0003),
                        contentDescription = "Eyes",
                        modifier = Modifier.fillMaxWidth(0.6f).offset(y = (-5).dp)
                    )
                }

                if (isBrowVisible) {
                    Image(
                        painter = painterResource(id = R.drawable.face_0001),
                        contentDescription = "Brows",
                        modifier = Modifier.fillMaxWidth().offset(y = (-45).dp)
                    )
                }


                if (isNoseVisible) {
                    Image(
                        painter = painterResource(id = R.drawable.face_0002),
                        contentDescription = "Nose",
                        modifier = Modifier.fillMaxWidth(0.15f).offset(y = (40).dp)
                    )
                }

                if (isMouthVisible) {
                    Image(
                        painter = painterResource(id = R.drawable.face_0000),
                        contentDescription = "Mouth",
                        modifier = Modifier.fillMaxWidth().offset(y = (90).dp)
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CheckboxWithLabel(
                    label = "Brow",
                    checked = isBrowVisible,
                    onCheckedChange = { isBrowVisible = it }
                )
                CheckboxWithLabel(
                    label = "Eye",
                    checked = isEyeVisible,
                    onCheckedChange = { isEyeVisible = it }
                )
                CheckboxWithLabel(
                    label = "Nose",
                    checked = isNoseVisible,
                    onCheckedChange = { isNoseVisible = it }
                )
                CheckboxWithLabel(
                    label = "Mouth",
                    checked = isMouthVisible,
                    onCheckedChange = { isMouthVisible = it }
                )
            }
        }
    }
}

@Composable
fun CheckboxWithLabel(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(horizontal = 4.dp)
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(checkedColor = Color(0xFFE57373))
        )
        Text(text = label, style = MaterialTheme.typography.bodyMedium)
    }
}