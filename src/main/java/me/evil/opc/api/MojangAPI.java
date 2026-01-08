package me.evil.opc.api;

import me.evil.opc.util.HttpUtil;

public class MojangAPI {

    public static boolean isValidJavaPlayer(String username) {
        try {
            String url = "https://api.ashcon.app/mojang/v2/user/" + username;
            String response = HttpUtil.get(url);

            return !response.contains("\"code\":404");
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isBedrockUsername(String username) {
        return username.startsWith("_");
    }
}
