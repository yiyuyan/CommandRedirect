package cn.ksmcbrigade.crd;

import net.minecraftforge.common.ForgeConfigSpec;

import java.util.HashMap;
import java.util.Map;

public class Config {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    private static final ForgeConfigSpec.Builder CLIENT_BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.ConfigValue<String> COMMANDS = BUILDER.define("commands","gamemode;gm|gamerule;gr|summon;sum");
    public static final ForgeConfigSpec.ConfigValue<String> CLIENT_COMMANDS = CLIENT_BUILDER.define("commands","");

    public static final ForgeConfigSpec SPEC = BUILDER.build();
    public static final ForgeConfigSpec CLIENT_SPEC = CLIENT_BUILDER.build();

    public static Map<String,String> getCommandRedirectMap(ForgeConfigSpec.ConfigValue<String> CONFIG){
        HashMap<String,String> stringHashMap = new HashMap<>();
        String values = CONFIG.get();
        for (String str : values.split("\\|")) {
            if(str.contains(";")){
                String[] ss = str.split(";");
                stringHashMap.put(processStr(ss[0]),processStr(ss[1]));
            }
        }
        return stringHashMap;
    }

    private static String processStr(String str){
        return str.trim().substring(str.startsWith("/")?1:0).trim();
    }
}
