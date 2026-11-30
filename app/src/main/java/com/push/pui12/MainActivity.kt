package com.push.pui12

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.TextView

class MainActivity : Activity() {

    private var webView: WebView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            val view = WebView(this)
            webView = view

            view.settings.javaScriptEnabled = true
            view.settings.domStorageEnabled = true
            view.webViewClient = object : WebViewClient() {
                override fun onReceivedError(
                    view: WebView,
                    request: WebResourceRequest,
                    error: WebResourceError
                ) {
                    super.onReceivedError(view, request, error)
                    if (request.isForMainFrame) {
                        showError("Не удалось загрузить экран PUi 12. Проверь файл index.html.")
                    }
                }

                override fun onRenderProcessGone(
                    view: WebView,
                    detail: android.webkit.RenderProcessGoneDetail
                ): Boolean {
                    showError("Компонент WebView завершил работу. Попробуй перезапустить PUi 12.")
                    return true
                }
            }

            setContentView(view)
            view.loadUrl("file:///android_asset/index.html")
        } catch (error: Exception) {
            showError(
                "PUi 12 не удалось запустить.\n\n" +
                    "Ошибка: ${error.javaClass.simpleName}\n" +
                    (error.message ?: "Подробности недоступны")
            )
        }
    }

    private fun showError(message: String) {
        val errorView = TextView(this).apply {
            text = "PUi 12\n\n$message"
            textSize = 18f
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
        }
        setContentView(errorView)
    }

    @Suppress("DEPRECATION")
    override fun onBackPressed() {
        val view = webView
        if (view != null && view.canGoBack()) {
            view.goBack()
        } else {
            super.onBackPressed()
        }
    }

    override fun onDestroy() {
        webView?.destroy()
        webView = null
        super.onDestroy()
    }
}
