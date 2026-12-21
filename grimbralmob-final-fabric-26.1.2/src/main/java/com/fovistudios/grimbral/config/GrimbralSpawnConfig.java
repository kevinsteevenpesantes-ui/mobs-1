package com.fovistudios.grimbral.config;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
public final class GrimbralSpawnConfig {
  public enum MobSpawnKey {
    DEVORADOR("devorador","spawn.devorador"), DESOLLADO("desollado","spawn.desollado"),
    VIGIA("vigia","spawn.vigia"), CAMPANERO("campanero","spawn.campanero"),
    FERMENTADO("fermentado","spawn.fermentado"), REY_RATA("rey_rata","spawn.rey_rata"),
    ADOSADO("adosado","spawn.adosado");
    public final String argName, propKey;
    MobSpawnKey(String a, String p){argName=a;propKey=p;}
  }
  private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("grimbralmob_spawn.properties");
  private static final Map<MobSpawnKey,Boolean> STATES = new LinkedHashMap<>();
  private static boolean horrorCuesEnabled = true;
  static { for (MobSpawnKey k : MobSpawnKey.values()) STATES.put(k,false); }
  public static void load(){
    if(!Files.exists(PATH)){save();return;}
    try{for(String l:Files.readAllLines(PATH,StandardCharsets.UTF_8)){String t=l.trim();int eq=t.indexOf('=');if(t.isEmpty()||t.startsWith("#")||eq<=0)continue;String k=t.substring(0,eq).trim();boolean v=Boolean.parseBoolean(t.substring(eq+1).trim());if("horror.cues".equals(k)){horrorCuesEnabled=v;continue;}for(MobSpawnKey key:MobSpawnKey.values())if(key.propKey.equals(k))STATES.put(key,v);}}catch(Exception ignored){}
  }
  public static void save(){
    try{Files.createDirectories(PATH.getParent());StringBuilder sb=new StringBuilder("horror.cues=").append(horrorCuesEnabled).append('\n');for(MobSpawnKey k:MobSpawnKey.values())sb.append(k.propKey).append('=').append(isEnabled(k)).append('\n');Files.writeString(PATH,sb.toString(),StandardCharsets.UTF_8);}catch(Exception ignored){}
  }
  public static boolean isEnabled(MobSpawnKey k){return STATES.getOrDefault(k,false);}
  public static void setEnabled(MobSpawnKey k,boolean v){STATES.put(k,v);save();}
  public static void setAll(boolean v){for(MobSpawnKey k:MobSpawnKey.values())STATES.put(k,v);save();}
  public static boolean isHorrorCuesEnabled(){return horrorCuesEnabled;}
  public static void setHorrorCuesEnabled(boolean v){horrorCuesEnabled=v;save();}
}
