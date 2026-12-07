package com.retrolink.messenger;
import android.graphics.*;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.content.Context;
import android.view.View;

/** Hand-drawn chrome based on the provided 2004-era Messenger screenshot.
 * All geometry scales to the Android viewport; no screenshot pixels bundled. */
final class ClassicChrome extends Drawable {
 final String type; final Paint p=new Paint(3); final float d;
 ClassicChrome(Context c,String type){this.type=type;d=c.getResources().getDisplayMetrics().density;}
 int col(String s){return Color.parseColor(s);}
 void fill(Canvas c,RectF r,String[] colors,float radius){int[] a=new int[colors.length];for(int i=0;i<a.length;i++)a[i]=col(colors[i]);p.setShader(new LinearGradient(r.left,r.top,r.left,r.bottom,a,null,Shader.TileMode.CLAMP));p.setStyle(Paint.Style.FILL);c.drawRoundRect(r,radius,radius,p);p.setShader(null);}
 void edge(Canvas c,RectF r,String color,float radius){p.setColor(col(color));p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(Math.max(1,d*.75f));c.drawRoundRect(r,radius,radius,p);p.setStyle(Paint.Style.FILL);}
 @Override public void draw(Canvas c){Rect b=getBounds();if(b.isEmpty())return;c.save();c.translate(b.left,b.top);float w=b.width(),h=b.height();RectF r=new RectF(.5f,.5f,w-.5f,h-.5f);float rad=4*d;
 switch(type){
 case "window":
 fill(c,r,new String[]{"#FFFFFF","#DBEAF9","#CFE1F4"},rad);
 p.setShader(new RadialGradient(w*1.1f,h*1.1f,Math.max(w,h)*.8f,new int[]{0xe6ffffff,0x00ffffff},null,Shader.TileMode.CLAMP));c.drawRect(r,p);p.setShader(null);p.setColor(col("#D1D8EA"));Path wave=new Path();wave.moveTo(w,h*.57f);wave.cubicTo(w*.74f,h*.70f,w*.55f,h*.93f,0,h);wave.lineTo(w,h);wave.close();c.drawPath(wave,p);
 edge(c,r,"#91A7C1",rad);if(w>4*d&&h>4*d)edge(c,new RectF(d*2,d*2,w-d*2,h-d*2),"#FFFFFF",rad);break;
 case "title":
 fill(c,r,new String[]{"#FFFFFF","#F5F7FD","#D9E1EF"},rad);break;
 case "profile":
 fill(c,r,new String[]{"#FFFFFF","#F8F9FD","#D2D9EC","#F0F3FB"},rad);
 edge(c,r,"#ABB8CE",rad);break;
 case "toolbar":
 fill(c,r,new String[]{"#FFFFFF","#E9F0FA","#BDCDE2"},rad);
 p.setColor(col("#E6EBF6"));Path curve=new Path();curve.moveTo(w*.73f,h);curve.cubicTo(w*.82f,h*.85f,w*.79f,0,w*.95f,0);curve.lineTo(w,0);curve.lineTo(w,h);curve.close();c.drawPath(curve,p);edge(c,r,"#96A5BE",rad);break;
 case "rail":
 fill(c,r,new String[]{"#F9FAFE","#E0E6F3","#D4D9E9"},rad);
 edge(c,r,"#BAC4D7",rad);break;
 case "tab":
 fill(c,r,new String[]{"#FFFFFF","#F6F7FB","#D4DBEB"},rad);
 edge(c,r,"#A6B2C7",rad);break;
 case "button":
 fill(c,r,new String[]{"#FFFFFF","#F6F9FD","#D3DDED"},3*d);edge(c,r,"#9AAAC0",3*d);break;
 case "frame":
 fill(c,r,new String[]{"#A3AEBE","#F9FAFE","#D8DFEC"},6*d);edge(c,r,"#6F809B",6*d);
 if(w>4*d&&h>4*d)edge(c,new RectF(2*d,2*d,w-2*d,h-2*d),"#FFFFFF",4*d);break;
 case "paper":
 p.setColor(Color.WHITE);c.drawRect(r,p);edge(c,r,"#7F9DB9",1*d);break;
 default:
 fill(c,r,new String[]{"#F6F8FD","#D5DDEE"},rad);edge(c,r,"#A6B3C9",rad);break;
 }c.restore();}
 @Override public void setAlpha(int a){p.setAlpha(a);}
 @Override public void setColorFilter(ColorFilter f){p.setColorFilter(f);}
 @Override public int getOpacity(){return PixelFormat.TRANSLUCENT;}
}
