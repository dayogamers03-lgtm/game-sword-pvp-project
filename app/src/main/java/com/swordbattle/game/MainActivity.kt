
package com.swordbattle.game

import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    private lateinit var gameView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        gameView = WebView(this)

        gameView.settings.javaScriptEnabled = true
        gameView.settings.domStorageEnabled = true
        gameView.settings.loadWithOverviewMode = true
        gameView.settings.useWideViewPort = true

        gameView.webViewClient = WebViewClient()
        gameView.webChromeClient = WebChromeClient()

        setContentView(gameView)

        gameView.loadUrl("file:///android_asset/index.html")
    }

    override fun onBackPressed() {
        if (gameView.canGoBack()) {
            gameView.goBack()
        } else {
            super.onBackPressed()
        }
    }
}
