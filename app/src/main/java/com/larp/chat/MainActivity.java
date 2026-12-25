package com.larp.chat;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;

public class MainActivity extends Activity {
    private WebView webView;
    private static final String URL = "http://127.0.0.1:8081";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        webView = new WebView(this);
        webView.setBackgroundColor(0xFF0F1117);
        WebSettings s = webView.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setCacheMode(WebSettings.LOAD_NO_CACHE);
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedError(WebView view, WebResourceRequest req, WebResourceError err) {
                if (req.isForMainFrame()) {
                    String html = "<html><body style='background:#0f1117;color:#e5e7eb;"
                        + "font-family:sans-serif;display:flex;flex-direction:column;"
                        + "align-items:center;justify-content:center;height:100vh;margin:0;padding:24px;text-align:center;'>"
                        + "<h2>Larp сервер не запущен</h2>"
                        + "<p style='color:#9ca3af;font-size:14px;'>Запусти в Termux:<br>"
                        + "<code style='color:#60a5fa;'>python3 /mnt/sdcard/Download/Larp_bronze_max/app.py</code></p>"
                        + "<button onclick=\"location.href='" + URL + "'\" "
                        + "style='margin-top:20px;padding:12px 24px;border:none;border-radius:10px;"
                        + "background:#2563eb;color:#fff;font-size:15px;'>Переподключиться</button></body></html>";
                    view.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null);
                }
            }
        });
        setContentView(webView);
        webView.loadUrl(URL);
    }
    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
    }
}
