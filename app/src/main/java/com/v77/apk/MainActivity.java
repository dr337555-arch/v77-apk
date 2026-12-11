package com.v77.apk;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import android.widget.*;
import android.view.View;
public class MainActivity extends Activity {
 WebView wv;
 String CSS = "ytd-topbar,#masthead,ytd-masthead,#logo,#guide-button{display:none!important} body,ytd-app,#content{background:#0a0014!important;color:#fff!important} ytd-video-renderer{background:#15002b!important;border:1px solid #7c3aed!important;border-radius:14px!important;margin:8px!important} #video-title{color:#fff!important;font-weight:800!important} #channel-name,#metadata-line{color:#c084fc!important}";
 public void onCreate(Bundle b){
  super.onCreate(b);
  setContentView(R.layout.activity_main);
  wv=findViewById(R.id.webview);
  WebSettings s=wv.getSettings();
  s.setJavaScriptEnabled(true);
  s.setDomStorageEnabled(true);
  s.setMediaPlaybackRequiresUserGesture(false);
  wv.setWebViewClient(new WebViewClient(){
   public void onPageFinished(WebView v,String u){
    v.evaluateJavascript("var st=document.createElement('style');st.innerHTML=`"+CSS+"`;document.head.appendChild(st);",null);
   }
  });
  wv.loadUrl("https://www.youtube.com/");
     ((EditText)findViewById(R.id.search)).setOnEditorActionListener((v,a,e)->{
   if(a==android.view.inputmethod.EditorInfo.IME_ACTION_SEARCH){
    String q=((EditText)v).getText().toString();
    if(!q.isEmpty()) wv.loadUrl("https://www.youtube.com/results?search_query="+q.replace(" ","+"));
    return true;
   }
   return false;
  });
  setBtn(R.id.btn_home,"https://www.youtube.com/");
  setBtn(R.id.btn_shorts,"https://www.youtube.com/shorts");
  setBtn(R.id.btn_ai,"https://www.youtube.com/results?search_query=AI");
  setBtn(R.id.btn_live,"https://www.youtube.com/results?search_query=live");
  setBtn(R.id.btn_profile,"https://www.youtube.com/feed/you");
 }
 void setBtn(int id,String url){
  findViewById(id).setOnClickListener(v->wv.loadUrl(url));
 }
 public void onBackPressed(){
  if(wv.canGoBack()) wv.goBack(); else super.onBackPressed();
 }
    }
