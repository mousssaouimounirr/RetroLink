package com.retrolink.messenger;

import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.content.Context;
import android.view.View;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ReplacementSpan;
import java.util.regex.*;

/** Original vector art; no extracted Microsoft assets. */
final class RetroArt {
 static int c(String s){return Color.parseColor(s);}
 static GradientDrawable bg(String a,String b,String border,float r){GradientDrawable d=new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,new int[]{c(a),c(b)});d.setCornerRadius(r);if(border!=null)d.setStroke(1,c(border));return d;}
 static final String[] KEYS={":-)",":-D",";-)",":-P",":-O",":-(",";_;",":-@","B-)","(L)","(U)","(Y)","(N)","(K)","(H)","(A)","(6)","(Z)","(F)","(G)","(8)",":-|",":-S",":-*" };
 static final String[] NAMES={"Sonrisa","Risa","Guiño","Lengua","Sorpresa","Triste","Llanto","Enfado","Gafas","Corazón","Corazón roto","Pulgar arriba","Pulgar abajo","Beso","Genial","Ángel","Diablillo","Dormido","Flor","Regalo","Música","Serio","Confuso","Beso"};
 static final Pattern TOKENS=Pattern.compile("(?i)"+java.util.Arrays.stream(KEYS).map(Pattern::quote).collect(java.util.stream.Collectors.joining("|"))+"|[:;][-]?[)D(PpOo@|]|<3");
 static CharSequence styled(String value,int px){SpannableString out=new SpannableString(value);Matcher m=TOKENS.matcher(value);while(m.find()){String s=m.group();int n=-1;for(int i=0;i<KEYS.length;i++)if(KEYS[i].equalsIgnoreCase(s)){n=i;break;}if(n<0){String k=s.replace("-","");n=k.equals(":)")?0:k.equals(":D")?1:k.equals(";)")?2:k.equalsIgnoreCase(":P")?3:k.equalsIgnoreCase(":O")?4:k.equals(":(")?5:k.equals(":@")?7:k.equals(":|")?21:k.equals("<3")?9:0;}out.setSpan(new FaceSpan(n,px),m.start(),m.end(),Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);}return out;}
 static class FaceSpan extends ReplacementSpan {
  int n,s;FaceSpan(int n,int s){this.n=n;this.s=s;}
  @Override public int getSize(Paint p,CharSequence t,int a,int b,Paint.FontMetricsInt fm){if(fm!=null){fm.ascent=Math.min(fm.ascent,-s);fm.top=Math.min(fm.top,-s);}return s+3;}
  @Override public void draw(Canvas c,CharSequence t,int a,int b,float x,int top,int y,int bottom,Paint p){c.save();c.translate(x,y-s+2);c.scale(s/40f,s/40f);face(c,n);c.restore();}
 }
 static class Art extends View {
  final String kind;final int index; Art(Context c,String kind,int i){super(c);this.kind=kind;index=i;setContentDescription(kind.equals("face")?NAMES[i]:kind);}
  @Override protected void onDraw(Canvas c){float s=Math.min(getWidth(),getHeight())/40f;c.save();c.translate((getWidth()-40*s)/2,(getHeight()-40*s)/2);c.scale(s,s);if(kind.equals("face"))face(c,index);else if(kind.equals("buddy"))buddy(c,index);else if(kind.equals("logo")){c.save();c.translate(13,2);c.scale(.65f,.85f);buddy(c,4);c.restore();c.save();c.scale(.85f,.85f);buddy(c,0);c.restore();}else symbol(c,kind);c.restore();}
 }
 static Paint p(){return new Paint(Paint.ANTI_ALIAS_FLAG);}
 static void buddy(Canvas c,int state){Paint p=p();int mid=c(state==0?"#81C53D":state==1?"#E7B842":state==2?"#DB6B43":state==4?"#6FA9D9":"#B4BDC5"),dark=c(state==0?"#397E22":state==1?"#A87819":state==2?"#A34325":state==4?"#245D9B":"#71808D");p.setColor(0x33708090);c.drawOval(3,34,37,39,p);p.setShader(new LinearGradient(7,15,32,35,new int[]{Color.WHITE,mid,dark},null,Shader.TileMode.CLAMP));c.drawRoundRect(6,17,34,36,9,9,p);p.setShader(null);p.setStyle(Paint.Style.STROKE);p.setColor(dark);p.setStrokeWidth(.9f);c.drawRoundRect(6,17,34,36,9,9,p);p.setStyle(Paint.Style.FILL);p.setShader(new RadialGradient(15,6,16,new int[]{Color.WHITE,mid,dark},null,Shader.TileMode.CLAMP));c.drawCircle(20,11,9,p);p.setShader(null);p.setStyle(Paint.Style.STROKE);p.setColor(dark);c.drawCircle(20,11,9,p);}
 static void heart(Canvas c,Paint p,int color){p.setColor(color);Path h=new Path();h.moveTo(20,35);h.cubicTo(3,22,0,9,10,5);h.cubicTo(15,3,20,7,20,11);h.cubicTo(25,1,39,3,37,15);h.cubicTo(35,24,27,30,20,35);c.drawPath(h,p);}
 static void face(Canvas c,int n){Paint p=p();if(n==9||n==10){heart(c,p,c("#E74B59"));if(n==10){p.setColor(Color.WHITE);p.setStrokeWidth(3);c.drawLine(23,7,16,19,p);c.drawLine(16,19,24,22,p);c.drawLine(24,22,18,33,p);}return;}if(n==18){p.setColor(c("#49913C"));p.setStrokeWidth(3);c.drawLine(20,17,20,38,p);for(int i=0;i<6;i++){double a=i*Math.PI/3;p.setColor(c("#E85775"));c.drawCircle(20+(float)Math.cos(a)*8,13+(float)Math.sin(a)*8,6,p);}p.setColor(c("#F8CE42"));c.drawCircle(20,13,5,p);return;}if(n==19){p.setColor(c("#D84E4A"));c.drawRect(5,13,35,35,p);p.setColor(c("#F7CD48"));c.drawRect(17,8,23,35,p);c.drawRect(3,11,37,16,p);return;}if(n==20){p.setColor(c("#316DAA"));p.setStrokeWidth(4);c.drawLine(17,30,17,8,p);c.drawLine(17,8,32,5,p);c.drawLine(32,5,32,25,p);c.drawOval(5,25,19,35,p);c.drawOval(20,21,34,31,p);return;}
  int base=c(n==7||n==16?"#ED7948":"#FFD94B");p.setShader(new RadialGradient(13,9,32,new int[]{c("#FFF9C9"),base,c("#CE811D")},null,Shader.TileMode.CLAMP));c.drawCircle(20,20,17.5f,p);p.setShader(null);p.setColor(c("#9D671B"));p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(1);c.drawCircle(20,20,17.5f,p);p.setStyle(Paint.Style.FILL);p.setColor(c("#54351B"));
  if(n==8||n==14){c.drawRoundRect(7,12,19,21,3,3,p);c.drawRoundRect(21,12,33,21,3,3,p);c.drawRect(18,14,22,16,p);}else{c.drawOval(12,11,16,18,p);if(n==2){p.setStrokeWidth(2);c.drawLine(23,15,29,15,p);}else c.drawOval(24,11,28,18,p);}
  p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(2.2f);p.setStrokeCap(Paint.Cap.ROUND);
  if(n==5||n==6||n==7||n==22){c.drawArc(11,24,29,37,205,130,false,p);}else if(n==21||n==17){c.drawLine(13,26,27,26,p);}else if(n==4){p.setStyle(Paint.Style.FILL);c.drawOval(15,22,25,32,p);}else if(n==1||n==3){p.setStyle(Paint.Style.FILL);c.drawArc(9,17,31,34,0,180,true,p);p.setColor(Color.WHITE);c.drawRect(12,25,28,27,p);if(n==3){p.setColor(c("#EC707C"));c.drawOval(19,27,28,35,p);}}else c.drawArc(10,16,30,32,15,150,false,p);
  p.setStyle(Paint.Style.FILL);if(n==6){p.setColor(c("#52B5F1"));c.drawOval(10,17,15,27,p);}if(n==15){p.setStyle(Paint.Style.STROKE);p.setColor(c("#6B9DE5"));c.drawOval(10,1,30,8,p);}if(n==16){p.setColor(c("#AC352A"));Path horns=new Path();horns.moveTo(5,12);horns.lineTo(3,1);horns.lineTo(15,8);horns.moveTo(25,8);horns.lineTo(37,1);horns.lineTo(35,12);c.drawPath(horns,p);}if(n==11||n==12||n==13||n==23){p.setColor(c("#C44142"));p.setTextSize(13);p.setTypeface(Typeface.DEFAULT_BOLD);c.drawText(n==11?"+":n==12?"−":"♥",26,35,p);}
 }
 static void symbol(Canvas c,String kind){Paint p=p();p.setStrokeWidth(2);p.setStrokeJoin(Paint.Join.ROUND);if(kind.equals("buzz")){Path a=new Path();a.moveTo(24,2);a.lineTo(7,23);a.lineTo(18,23);a.lineTo(13,38);a.lineTo(34,15);a.lineTo(23,15);a.close();p.setColor(c("#FFCE40"));c.drawPath(a,p);p.setStyle(Paint.Style.STROKE);p.setColor(c("#A06E16"));c.drawPath(a,p);}else if(kind.equals("mail")){p.setColor(c("#FFF6C5"));c.drawRoundRect(3,8,37,32,3,3,p);p.setStyle(Paint.Style.STROKE);p.setColor(c("#8D723D"));c.drawRoundRect(3,8,37,32,3,3,p);c.drawLine(3,9,20,22,p);c.drawLine(20,22,37,9,p);}else if(kind.equals("file")){p.setColor(c("#F6D779"));c.drawRect(4,13,36,32,p);c.drawRect(4,8,18,15,p);p.setStyle(Paint.Style.STROKE);p.setColor(c("#A8893D"));c.drawRect(4,13,36,32,p);}else if(kind.equals("font")){p.setColor(c("#3267A4"));p.setTypeface(Typeface.SERIF);p.setTextSize(33);c.drawText("A",7,31,p);}else if(kind.equals("wink")){face(c,2);}else{p.setColor(c("#5A90C9"));c.drawRoundRect(4,5,36,29,5,5,p);Path a=new Path();a.moveTo(11,26);a.lineTo(9,36);a.lineTo(21,27);c.drawPath(a,p);p.setColor(Color.WHITE);c.drawCircle(12,17,2,p);c.drawCircle(20,17,2,p);c.drawCircle(28,17,2,p);}}
}
