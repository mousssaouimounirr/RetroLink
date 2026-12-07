package com.retrolink.messenger;
import android.content.Context;
import android.graphics.*;
import android.media.MediaPlayer;
import java.io.*;
import java.util.*;
import java.util.zip.*;

/** Optional user-provided media. Nothing is downloaded or bundled from Microsoft. */
final class ClassicAssets {
 static ClassicAssets instance;
 final Context context; final File directory;
 final Map<String,Bitmap> images=new HashMap<>(); final Map<String,Movie> movies=new HashMap<>();
 static final Set<String> ALLOWED=new HashSet<>(Arrays.asList("logo","login","watermark","buddy0","buddy1","buddy2","buddy3","buddy4","avatar0","avatar1","avatar2","avatar3","avatar4","avatar5","avatar6","avatar7","avatar8","avatar9","avatar10","avatar11","avatar12","avatar13","avatar14","avatar15","mail","file","font","buzz","wink","chat","video","voice","games","activities","bell","news","media","add","message","online"));
 ClassicAssets(Context c){context=c.getApplicationContext();directory=new File(context.getFilesDir(),"classic-pack");}
 static boolean permitted(String name){return name.matches("(emoticon(?:[0-9]|[1-9][0-9]))\\.(png|gif|webp)")||((name.matches("[a-z0-9]+\\.(png|gif|webp|wav|mp3|ogg)"))&&ALLOWED.contains(name.substring(0,name.lastIndexOf('.'))));}
 synchronized File file(String key,String...ext){for(String e:ext){File f=new File(directory,key+"."+e);if(f.isFile())return f;}return null;}
 synchronized Bitmap bitmap(String key){if(images.containsKey(key))return images.get(key);File f=file(key,"png","gif","webp");Bitmap b=null;if(f!=null){BitmapFactory.Options o=new BitmapFactory.Options();o.inJustDecodeBounds=true;BitmapFactory.decodeFile(f.getPath(),o);if(o.outWidth>0&&o.outHeight>0&&o.outWidth<=2048&&o.outHeight<=2048)b=BitmapFactory.decodeFile(f.getPath());}images.put(key,b);return b;}
 synchronized boolean draw(Canvas c,String key,RectF dst){Bitmap b=bitmap(key);if(b==null)return false;float scale=Math.min(dst.width()/b.getWidth(),dst.height()/b.getHeight());float w=b.getWidth()*scale,h=b.getHeight()*scale;RectF r=new RectF(dst.centerX()-w/2,dst.centerY()-h/2,dst.centerX()+w/2,dst.centerY()+h/2);Paint p=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.FILTER_BITMAP_FLAG);c.drawBitmap(b,null,r,p);return true;}
 synchronized boolean animated(Canvas c,String key,RectF dst,android.view.View owner){Movie movie;if(movies.containsKey(key))movie=movies.get(key);else{File f=file(key,"gif");movie=f==null?null:Movie.decodeFile(f.getPath());if(movie!=null&&(movie.width()<=0||movie.height()<=0||movie.width()>512||movie.height()>512||movie.duration()<=0))movie=null;movies.put(key,movie);}if(movie==null)return false;float scale=Math.min(dst.width()/movie.width(),dst.height()/movie.height());c.save();c.translate(dst.centerX()-movie.width()*scale/2,dst.centerY()-movie.height()*scale/2);c.scale(scale,scale);movie.setTime((int)(android.os.SystemClock.uptimeMillis()%movie.duration()));movie.draw(c,0,0);c.restore();if(owner!=null&&owner.isShown())owner.postInvalidateDelayed(45);return true;}
 synchronized boolean play(String key){File f=file(key,"wav","mp3","ogg");if(f==null)return false;MediaPlayer m=new MediaPlayer();try{m.setDataSource(f.getAbsolutePath());m.setAudioAttributes(new android.media.AudioAttributes.Builder().setUsage(android.media.AudioAttributes.USAGE_ASSISTANCE_SONIFICATION).build());m.setOnCompletionListener(MediaPlayer::release);m.setOnErrorListener((p,a,b)->{p.release();return true;});m.setOnPreparedListener(MediaPlayer::start);m.prepareAsync();return true;}catch(Exception e){m.release();return false;}}
 static void remove(File f){if(f.isDirectory()){File[] a=f.listFiles();if(a!=null)for(File x:a)remove(x);}f.delete();}
 synchronized int count(){File[] f=directory.listFiles();return f==null?0:f.length;}
 synchronized void clear(){remove(directory);images.clear();movies.clear();}
 synchronized int importZip(InputStream stream)throws IOException {
 File staging=new File(context.getFilesDir(),"classic-pack-stage"),old=new File(context.getFilesDir(),"classic-pack-old");remove(staging);if(!staging.mkdirs())throw new IOException("No se pudo preparar la importación");long total=0;int accepted=0,entries=0;Set<String> seen=new HashSet<>();
 try(ZipInputStream zip=new ZipInputStream(new BufferedInputStream(stream))){ZipEntry e;byte[] buffer=new byte[8192];while((e=zip.getNextEntry())!=null){if(++entries>300)throw new IOException("Demasiados archivos");String n=e.getName();boolean keep=!e.isDirectory()&&permitted(n);if(keep&&!seen.add(n))throw new IOException("Archivo repetido: "+n);long length=0;File f=keep?new File(staging,n):null;try(OutputStream out=keep?new FileOutputStream(f):null){int size;while((size=zip.read(buffer))!=-1){length+=size;total+=size;if(length>4*1024*1024||total>30*1024*1024)throw new IOException("Paquete demasiado grande");if(out!=null)out.write(buffer,0,size);}}if(keep){if(n.matches(".*\\.(png|gif|webp)")){BitmapFactory.Options o=new BitmapFactory.Options();o.inJustDecodeBounds=true;BitmapFactory.decodeFile(f.getAbsolutePath(),o);if(o.outWidth<=0||o.outHeight<=0||o.outWidth>2048||o.outHeight>2048)throw new IOException("Imagen inválida: "+n);}accepted++;}zip.closeEntry();}
 if(accepted==0)throw new IOException("El ZIP no contiene los nombres admitidos");remove(old);if(directory.exists()&&!directory.renameTo(old))throw new IOException("No se pudo sustituir el paquete");if(!staging.renameTo(directory)){old.renameTo(directory);throw new IOException("No se pudo guardar el paquete");}remove(old);images.clear();movies.clear();return accepted;
 }finally{remove(staging);}
 }
}
