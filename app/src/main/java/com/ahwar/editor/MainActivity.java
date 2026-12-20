package com.ahwar.editor;
import android.app.Activity;import android.os.Bundle;import android.webkit.*;
import java.io.*;import java.net.*;
public class MainActivity extends Activity{
 WebView w;
 protected void onCreate(Bundle b){super.onCreate(b);
  w=new WebView(this);WebSettings s=w.getSettings();
  s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setAllowFileAccess(true);
  setContentView(w);
  File local=new File(getFilesDir(),"editor.html");
  if(local.exists())w.loadUrl("file://"+local.getAbsolutePath());
  else w.loadUrl("file:///android_asset/editor.html");
  new Thread(()->{
   try{
    URL u=new URL("https://raw.githubusercontent.com/Ahmadeyad4/ahwar-editor/main/app/src/main/assets/editor.html");
    HttpURLConnection c=(HttpURLConnection)u.openConnection();c.setConnectTimeout(8000);
    if(c.getResponseCode()==200){
     InputStream in=c.getInputStream();ByteArrayOutputStream out=new ByteArrayOutputStream();
     byte[] buf=new byte[8192];int n;while((n=in.read(buf))>0)out.write(buf,0,n);
     String html=out.toString("UTF-8");
     if(html.contains("محرر عودة الماء")){
      String old="";if(local.exists())old=new String(java.nio.file.Files.readAllBytes(local.toPath()),"UTF-8");
      if(!html.equals(old)){java.nio.file.Files.write(local.toPath(),html.getBytes("UTF-8"));
       runOnUiThread(()->w.loadUrl("file://"+local.getAbsolutePath()));}
     }
    }
   }catch(Exception e){}
  }).start();
 }
}
