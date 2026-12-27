package dev.vx75.noel;
import android.app.Activity; import android.content.Intent; import android.net.Uri; import android.os.Bundle; import android.webkit.*;
public class MainActivity extends Activity {
  private ValueCallback<Uri[]> pick;
  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    WebView w = new WebView(this);
    w.getSettings().setJavaScriptEnabled(true);
    w.getSettings().setDomStorageEnabled(true);
    w.setWebViewClient(new WebViewClient() {
      @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
        startActivity(new Intent(Intent.ACTION_VIEW, r.getUrl())); return true; }
    });
    w.setWebChromeClient(new WebChromeClient() {
      @Override public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> cb, FileChooserParams p) {
        if (pick != null) pick.onReceiveValue(null);
        pick = cb; startActivityForResult(p.createIntent(), 1); return true; }
    });
    setContentView(w);
    w.loadUrl("file:///android_asset/index.html");
  }
  @Override protected void onActivityResult(int req, int res, Intent data) {
    if (req == 1 && pick != null) { pick.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(res, data)); pick = null; }
  }
}
