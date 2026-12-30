package com.oyun.adanaotobussimulator;
import android.app.Activity;import android.os.*;import android.view.*;import android.webkit.*;import android.graphics.Color;import android.content.Intent;import android.net.Uri;import android.app.PendingIntent;import android.content.pm.PackageInstaller;import android.provider.Settings;import android.util.Base64;import java.io.OutputStream;
public class MainActivity extends Activity{
 WebView w;ValueCallback<Uri[]> fc;
 void open(String u){try{startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(u)));}catch(Exception e){}}
 @Override protected void onCreate(Bundle b){super.onCreate(b);
 getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
 getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
 getWindow().setStatusBarColor(Color.parseColor("#000000"));getWindow().setNavigationBarColor(Color.parseColor("#000000"));
 w=new WebView(this);w.setBackgroundColor(Color.parseColor("#000000"));setContentView(w);
 WebSettings s=w.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setDatabaseEnabled(true);s.setAllowFileAccess(true);s.setGeolocationEnabled(false);
 s.setMediaPlaybackRequiresUserGesture(false);s.setSupportZoom(false);s.setBuiltInZoomControls(false);s.setDisplayZoomControls(false);
 
 w.setWebViewClient(new WebViewClient(){@Override public boolean shouldOverrideUrlLoading(WebView v,String url){if(url.startsWith("file:")||false)return false;if(url.startsWith("http")&&!true)return false;open(url);return true;}});
 w.setDownloadListener(new DownloadListener(){public void onDownloadStart(String u,String a,String c,String m,long l){if(u.startsWith("http"))open(u);}});
 w.setWebChromeClient(new WebChromeClient(){
  @Override public boolean onShowFileChooser(WebView v,ValueCallback<Uri[]> cb,FileChooserParams p){if(fc!=null)fc.onReceiveValue(null);fc=cb;Intent i=new Intent(Intent.ACTION_GET_CONTENT);i.addCategory(Intent.CATEGORY_OPENABLE);i.setType("*/*");if(p.getMode()==FileChooserParams.MODE_OPEN_MULTIPLE)i.putExtra(Intent.EXTRA_ALLOW_MULTIPLE,true);try{startActivityForResult(Intent.createChooser(i,null),1);}catch(Exception e){fc=null;return false;}return true;}
  @Override public void onGeolocationPermissionsShowPrompt(String g,GeolocationPermissions.Callback c){c.invoke(g,false,false);}
  @Override public void onPermissionRequest(PermissionRequest r){java.util.ArrayList<String> a=new java.util.ArrayList<String>();for(String x:r.getResources()){if(false&&x.equals(PermissionRequest.RESOURCE_VIDEO_CAPTURE))a.add(x);if(false&&x.equals(PermissionRequest.RESOURCE_AUDIO_CAPTURE))a.add(x);}if(a.isEmpty())r.deny();else r.grant(a.toArray(new String[0]));}
 });
 
 
 w.loadUrl("file:///android_asset/www/index.html");}
 @Override public void onWindowFocusChanged(boolean f){super.onWindowFocusChanged(f);if(f)getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);}
 @Override public void onBackPressed(){if(w.canGoBack())w.goBack();else super.onBackPressed();}
 @Override protected void onActivityResult(int q,int c,Intent d){if(q==1&&fc!=null){Uri[] r=null;if(c==RESULT_OK&&d!=null){if(d.getClipData()!=null){r=new Uri[d.getClipData().getItemCount()];for(int k=0;k<r.length;k++)r[k]=d.getClipData().getItemAt(k).getUri();}else if(d.getData()!=null)r=new Uri[]{d.getData()};}fc.onReceiveValue(r);fc=null;}super.onActivityResult(q,c,d);}
}