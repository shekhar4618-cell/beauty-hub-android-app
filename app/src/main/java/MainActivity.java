package com.beautyhub.salon;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.content.Intent;
import android.net.Uri;
import android.webkit.WebResourceRequest;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle b){super.onCreate(b);
  WebView w=new WebView(this); setContentView(w);
  w.getSettings().setJavaScriptEnabled(true); w.getSettings().setDomStorageEnabled(true);
  w.setWebChromeClient(new WebChromeClient());
  w.setWebViewClient(new WebViewClient(){
   @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r){
    Uri u=r.getUrl(); String s=u.toString();
    if(s.startsWith("https://")||s.startsWith("http://")){try{startActivity(new Intent(Intent.ACTION_VIEW,u));}catch(Exception e){} return true;}
    return false;
   }
  });
  w.loadUrl("file:///android_asset/index.html");
 }
 @Override public void onBackPressed(){super.onBackPressed();}
}
