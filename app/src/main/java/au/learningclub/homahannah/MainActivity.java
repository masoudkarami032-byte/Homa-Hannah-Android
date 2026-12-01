package au.learningclub.homahannah;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.view.View;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle state) { super.onCreate(state); WebView web = new WebView(this); web.setFitsSystemWindows(true); web.getSettings().setJavaScriptEnabled(true); web.getSettings().setDomStorageEnabled(true); web.getSettings().setAllowContentAccess(false); web.getSettings().setAllowFileAccess(false); web.getSettings().setBlockNetworkLoads(true); web.setWebViewClient(new WebViewClient(){ @Override public boolean shouldOverrideUrlLoading(WebView v, android.webkit.WebResourceRequest r){return true;} }); setContentView(web); web.loadUrl("file:///android_asset/index.html"); }
}
