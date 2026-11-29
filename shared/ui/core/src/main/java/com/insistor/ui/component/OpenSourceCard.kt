package com.insistor.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.insistor.design.system.colors.InsistorColors
import com.insistor.ui.R

const val INSISTORGitHubRepoUrl = "https://github.com/CROGNIZANT/INSISTOR"

@Composable
fun OpenSourceCard(
    modifier: Modifier = Modifier,
) {
    val uriHandler = LocalUriHandler.current
    ElevatedCard(
        modifier = modifier.fillMaxWidth(),
        onClick = {
            uriHandler.openUri(INSISTORGitHubRepoUrl)
        }
    ) {
        Row(
            modifier = Modifier.padding(
                horizontal = 16.dp,
                vertical = 12.dp,
            ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            GitHubLogo()
            Spacer(modifier = Modifier.width(12.dp))
            OpenSourceTexts()
        }
    }
}

@Composable
private fun GitHubLogo(modifier: Modifier = Modifier) {
    Icon(
        modifier = modifier,
        painter = painterResource(R.drawable.github_logo),
        contentDescription = null,
    )
}

@Composable
private fun OpenSourceTexts(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
    ) {
        Text(
            text = stringResource(R.string.insistor_wallet_open_source),
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = INSISTORGitHubRepoUrl,
            style = MaterialTheme.typography.labelSmall,
            color = InsistorColors.Blue.primary
        )
    }
}