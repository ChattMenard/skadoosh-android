package com.skadoosh.skadoosh.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.android.gms.wallet.PaymentsClient
import com.google.android.gms.wallet.Wallet

@Composable
fun SubscriptionScreen(onSubscribeSuccess: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Upgrade to Pro",
            style = MaterialTheme.typography.headlineMedium
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = "Get unlimited API requests and advanced features",
            style = MaterialTheme.typography.bodyLarge
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Pro Plan",
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text("• 50,000 API requests/month")
                Text("• AI interconnectivity")
                Text("• System control")
                Text("• Automated posting")
                Text("• Cloud sync")
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "$9.99/month",
                    style = MaterialTheme.typography.headlineSmall
                )
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Button(
            onClick = { /* TODO: Implement Google Pay */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Subscribe with Google Pay")
        }
    }
}
