package com.harry.elevatedcards

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun CardsActivity(modifier: Modifier){

    val visibilityToggle = remember { mutableStateOf(false) }
    Column(
        modifier.fillMaxSize()
    ) {

        BalanceCard(
            balance = "KES 24.00",
            availableFuliza = "100",
            isBalanceVisible = visibilityToggle.value,
            onToggleVisibility = {visibilityToggle.value = !visibilityToggle.value}
        )
        Spacer(modifier = Modifier.height(10.dp))
        ElevatedServiceCard(title = "Sample title") {
            ServiceIcon("Finance 1", R.drawable.pay)
            ServiceIcon("Finance 2", R.drawable.pay)
            ServiceIcon("Finance 3", R.drawable.pay)
            ServiceIcon("Finance 4", R.drawable.pay)
        }

        Spacer(modifier = Modifier.height(10.dp))
        ElevatedServiceCardColumn (title = "Sample title") {
            ServiceIcon("Finance 1", R.drawable.pay)
            ServiceIcon("Finance 2", R.drawable.pay)
            ServiceIcon("Finance 3", R.drawable.pay)
            ServiceIcon("Finance 4", R.drawable.pay)
        }
    }

}

@Composable
fun BalanceCard(
    balance: String,
    availableFuliza: String,
    isBalanceVisible: Boolean,
    onToggleVisibility: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 20.dp, horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Title
            Text(
                text = "Balance",
                style = MaterialTheme.typography.labelLarge.copy(
                    color = Color.Gray
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Balance + Eye Icon
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                if (isBalanceVisible) {
                    Text("Ksh. $balance")
                } else {
                    Box {
                        Text("Ksh. $balance", modifier = Modifier.blur(radius = 10.dp))
                        Box(
                            modifier = Modifier
                                .matchParentSize()

                        )
                    }
                }



                IconButton(
                    onClick = onToggleVisibility,
                    modifier = Modifier.size(24.dp)
                ) {
                    Icon(
                        painter = if (isBalanceVisible)
                            painterResource(R.drawable.outline_visibility_24)
                        else
                            painterResource(R.drawable.outline_visibility_off_24),
                        contentDescription = "Toggle balance visibility",
                        tint = Color.Gray
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Fuliza info
            if (isBalanceVisible) {
                Text(text = "Available FULIZA: $availableFuliza",)
            } else {
                Box {
                    Text("Ksh. $availableFuliza", modifier = Modifier.blur(radius = 10.dp))
                    Box(
                        modifier = Modifier
                            .matchParentSize()

                    )
                }
            }

        }
    }
}

@Composable
fun ElevatedServiceCard(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White // or MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A1A1A)
                    )
                )

                Text(
                    text = "View all",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = Color(0xFF00B050), // green accent
                        fontWeight = FontWeight.SemiBold
                    )
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Row of items
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth(),
                content = content
            )
        }
    }
}

@Composable
fun ElevatedServiceCardColumn(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White // or MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A1A1A)
                    )
                )

                Text(
                    text = "View all",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = Color(0xFF00B050), // green accent
                        fontWeight = FontWeight.SemiBold
                    )
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Column of items
            Column (
                verticalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth(),
                content = content
            )
        }
    }
}

@Composable
fun ServiceIcon(label: String, icon: Int) {
    // Use icon parameter which is a Painter
    // to draw the icon. The Painter is obtained
    // from painterResource(id = R.drawable.icon)
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(

            painter = painterResource(icon),
            contentDescription = label,
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(12.dp))
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall.copy(
                color = Color(0xFF444444)
            ),
            textAlign = TextAlign.Center
        )
    }
}

