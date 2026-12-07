package com.retrolink.messenger;
import android.media.*;
/* Native PCM adaptation of WhatsMSN src/renderer/js/sounds.js (MIT).
 * Copyright (c) 2026 Edd Mann. See bundled whatsmsn/LICENSE.txt.
 * No original Microsoft audio is bundled. */
final class RetroSound {
 static final int RATE=22050;
 static void tone(float[] pcm,double freq,double start,double duration,double gain){
  int from=(int)(start*RATE),n=(int)(duration*RATE);
  for(int i=0;i<n&&from+i<pcm.length;i++){double t=i/(double)RATE,phase=freq*t;double triangle=2/Math.PI*Math.asin(Math.sin(2*Math.PI*phase));double envelope=t<.01?t/.01:Math.exp(Math.log(.001/gain)*(t-.01)/Math.max(.001,duration-.01));pcm[from+i]+=triangle*gain*envelope;}
 }
 static short[] samples(String type){
  float[] mix=new float[(int)(RATE*(type.equals("signin")?.91:type.equals("online")?.65:type.equals("buzz")?.71:.55))];
  if(type.equals("buzz")){
   double phase=0;for(int i=0;i<mix.length;i++){double t=i/(double)RATE;phase+=(70+30*Math.sin(2*Math.PI*28*t))/RATE;double saw=2*(phase-Math.floor(phase+.5));mix[i]=(float)(saw*.25*Math.exp(Math.log(.001/.25)*t/.65));}
  }else if(type.equals("online")){tone(mix,523.25,0,.18,.18);tone(mix,659.25,.13,.18,.18);tone(mix,783.99,.26,.34,.18);}
  else if(type.equals("signin")){tone(mix,392,0,.16,.18);tone(mix,523.25,.12,.16,.18);tone(mix,659.25,.24,.16,.18);tone(mix,1046.5,.36,.5,.22);}
  else if(type.equals("wink")){tone(mix,523,0,.14,.18);tone(mix,784,.10,.18,.18);tone(mix,1047,.20,.30,.18);}
  else{tone(mix,880,0,.28,.22);tone(mix,1318.5,.09,.42,.18);}
  short[] pcm=new short[mix.length];for(int i=0;i<pcm.length;i++)pcm[i]=(short)(32767*Math.max(-1,Math.min(1,mix[i])));return pcm;
 }
 static void play(String type){new Thread(()->{AudioTrack a=null;try{short[] pcm=samples(type);a=new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION).setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(AudioFormat.ENCODING_PCM_16BIT).setSampleRate(RATE).setChannelMask(AudioFormat.CHANNEL_OUT_MONO).build()).setTransferMode(AudioTrack.MODE_STATIC).setBufferSizeInBytes(pcm.length*2).build();a.write(pcm,0,pcm.length);a.play();Thread.sleep(100+pcm.length*1000L/RATE);}catch(Exception e){android.util.Log.w("RetroLink","Sound unavailable",e);}finally{if(a!=null)a.release();}},"retro-audio").start();}
}
