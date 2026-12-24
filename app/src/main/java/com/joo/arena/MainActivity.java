package com.joo.arena;
import android.app.Activity;import android.os.Bundle;import android.webkit.*;import android.content.Intent;
import androidx.webkit.WebViewAssetLoader;
public class MainActivity extends Activity{
 public void onCreate(Bundle b){super.onCreate(b);getWindow().addFlags(128);
  requestPermissions(new String[]{"android.permission.CAMERA"},1);}
 public void onRequestPermissionsResult(int c,String[] p,int[] r){
  WebView w=new WebView(this);setContentView(w);
  w.getSettings().setJavaScriptEnabled(true);w.getSettings().setMediaPlaybackRequiresUserGesture(false);
  WebViewAssetLoader l=new WebViewAssetLoader.Builder().addPathHandler("/assets/",new WebViewAssetLoader.AssetsPathHandler(this)).build();
  w.setWebViewClient(new WebViewClient(){
   public WebResourceResponse shouldInterceptRequest(WebView v,WebResourceRequest q){return l.shouldInterceptRequest(q.getUrl());}
   public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest q){startActivity(new Intent(Intent.ACTION_VIEW,q.getUrl()));return true;}});
  w.setWebChromeClient(new WebChromeClient(){public void onPermissionRequest(PermissionRequest q){q.grant(q.getResources());}});
  w.loadUrl("https://appassets.androidplatform.net/assets/index.html");}
}
