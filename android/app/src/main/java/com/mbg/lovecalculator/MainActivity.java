package com.mbg.lovecalculator;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    // الموقع هو الأساس: أي تعديل عليه يظهر هنا مباشرة بدون تحديث التطبيق
    private static final String SITE = "https://basemmbgai-beep.github.io/love-calculator/";
    private static final String HOST = "basemmbgai-beep.github.io";
    private WebView web;
    private boolean fellBack = false;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        web = new WebView(this);
        setContentView(web);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setCacheMode(WebSettings.LOAD_DEFAULT);
        web.setBackgroundColor(0xFF0B0610);
        web.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
                Uri u = r.getUrl();
                if (HOST.equals(u.getHost()) || "file".equals(u.getScheme())) return false;
                startActivity(new Intent(Intent.ACTION_VIEW, u));
                return true;
            }
            @Override
            public void onReceivedError(WebView v, WebResourceRequest r, WebResourceError e) {
                // بدون إنترنت: افتح النسخة المحفوظة داخل التطبيق
                if (r.isForMainFrame() && !fellBack) {
                    fellBack = true;
                    v.loadUrl("file:///android_asset/index.html");
                }
            }
        });
        web.loadUrl(b == null ? SITE : SITE);
    }

    @Override
    public void onBackPressed() {
        if (web.canGoBack()) web.goBack(); else super.onBackPressed();
    }
}
