package com.dengdong.app;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.view.Window;
import android.graphics.Color;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  getWindow().setStatusBarColor(Color.rgb(16,24,39));
  getWindow().setNavigationBarColor(Color.rgb(11,18,32));
  WebView web = new WebView(this);
  web.setBackgroundColor(Color.rgb(11,18,32));
  WebSettings s=web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true);
  s.setAllowFileAccess(true); s.setAllowContentAccess(true);
  web.setWebViewClient(new WebViewClient()); web.setWebChromeClient(new WebChromeClient());
  web.loadUrl("file:///android_asset/index.html"); setContentView(web);
 }
 @Override public void onBackPressed() { super.onBackPressed(); }
}
