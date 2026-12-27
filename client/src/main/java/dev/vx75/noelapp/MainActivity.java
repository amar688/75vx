package dev.vx75.noelapp;
import android.app.Activity; import android.content.Intent; import android.os.Bundle; import android.webkit.*;
public class MainActivity extends Activity {
  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    WebView w = new WebView(this);
    w.getSettings().setJavaScriptEnabled(true);
    w.setWebViewClient(new WebViewClient() {
      @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
        startActivity(new Intent(Intent.ACTION_VIEW, r.getUrl())); return true; }
    });
    setContentView(w);
    int code = 1;
    try { code = getPackageManager().getPackageInfo(getPackageName(), 0).versionCode; } catch (Exception e) {}
    w.loadUrl("file:///android_asset/index.html?v=" + code);
  }
}
