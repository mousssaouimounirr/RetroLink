package com.retrolink.messenger;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.*;
import java.util.*;

/** Offline transport boundary. All data belongs to the demo; never impersonates a network. */
final class LocalStore {
 static final class Contact { final String id,name,status;final int presence;Contact(String id,String name,String status,int p){this.id=id;this.name=name;this.status=status;presence=p;} }
 static final Contact[] CONTACTS={new Contact("alex","Alex","♪ Escuchando música",0),new Contact("sara","Sara","De vuelta al 2005 :-)",0),new Contact("sam","Sam","Ahora vuelvo",1),new Contact("nora","Nora","Ocupada",2),new Contact("leo","Leo","Sin conexión",3),new Contact("ines","Inés","Sin conexión",3)};
 static final class Message {final boolean mine;final String kind,text;final long time;final int color,size,style;Message(boolean mine,String kind,String text,long time,int color,int size,int style){this.mine=mine;this.kind=kind;this.text=text;this.time=time;this.color=color;this.size=size;this.style=style;} }
 final SharedPreferences p;
 LocalStore(Context c){p=c.getSharedPreferences("retro_local_v2",Context.MODE_PRIVATE);}
 String get(String key,String def){return p.getString(key,def);}void put(String key,String value){p.edit().putString(key,value).apply();}
 int number(String key,int def){return p.getInt(key,def);}void numberPut(String key,int value){p.edit().putInt(key,value).apply();}
 boolean bool(String key,boolean def){return p.getBoolean(key,def);}void boolPut(String key,boolean value){p.edit().putBoolean(key,value).apply();}
 List<Message> history(String id){List<Message> out=new ArrayList<>();try{JSONArray a=new JSONArray(get("chat_"+id,"[]"));for(int i=0;i<a.length();i++){JSONObject o=a.getJSONObject(i);out.add(new Message(o.getBoolean("mine"),o.getString("kind"),o.getString("text"),o.getLong("time"),o.optInt("color",0xff17386d),o.optInt("size",16),o.optInt("style",0)));}}catch(JSONException ignored){}return out;}
 void add(String id,Message m){try{JSONArray a=new JSONArray(get("chat_"+id,"[]"));JSONObject o=new JSONObject();o.put("mine",m.mine);o.put("kind",m.kind);o.put("text",m.text);o.put("time",m.time);o.put("color",m.color);o.put("size",m.size);o.put("style",m.style);a.put(o);put("chat_"+id,a.toString());}catch(JSONException e){throw new IllegalStateException(e);}}
 void clear(String id){p.edit().remove("chat_"+id).apply();}
 static Contact contact(String id){for(Contact c:CONTACTS)if(c.id.equals(id))return c;return CONTACTS[0];}
}
