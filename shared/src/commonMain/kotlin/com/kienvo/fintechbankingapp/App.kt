package com.kienvo.fintechbankingapp

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.kienvo.fintechbankingapp.ui.navigation.AppNavigation
import com.kienvo.fintechbankingapp.ui.theme.FintechBankingTheme

@Composable
@Preview
fun App() {
    FintechBankingTheme {
        AppNavigation()
    }
}