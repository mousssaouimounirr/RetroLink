package com.retrolink.messenger;
import android.content.Context;
import android.graphics.*;
import com.caverock.androidsvg.SVG;
import java.io.InputStream;
import java.util.HashMap;

/** Licensed artwork from WhatsMSN. Imported user assets always take priority. */
final class UpstreamArt {
 private static final HashMap<String,Bitmap> cache=new HashMap<>();
 static String asset(String kind,int index){
  switch(kind){
   case "buddy":return index==1?"buddy-away":index==3?"buddy-offline":index==2?null:"buddy-online";
   case "invite":return "icon-invite";
   case "file":return "icon-files";
   case "video":return "icon-video";
   case "voice":return "icon-voice";
   case "activities":return "icon-activities";
   case "games":return "icon-games";
   case "buzz":return "icon-nudge";
   case "font":return "icon-pen";
   case "info":return "icon-info";
   case "login":return "buddy-large";
   default:return null;
  }
 }
 static synchronized boolean draw(Context context,Canvas canvas,String kind,int index,RectF box){
  String key=asset(kind,index);if(key==null)return false;
  Bitmap b=cache.get(key);
  if(!cache.containsKey(key)){
   try(InputStream input=context.getAssets().open("whatsmsn/"+key+".svg")){
    SVG svg=SVG.getFromInputStream(input);
    Picture picture=svg.renderToPicture(128,128);
    b=Bitmap.createBitmap(128,128,Bitmap.Config.ARGB_8888);
    Canvas raster=new Canvas(b);raster.drawPicture(picture);
   }catch(Exception e){android.util.Log.w("RetroLink","Unable to load artwork "+key,e);b=null;}
   cache.put(key,b);
  }
  if(b==null)return false;
  Paint p=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.FILTER_BITMAP_FLAG);
  canvas.drawBitmap(b,null,box,p);return true;
 }
}
