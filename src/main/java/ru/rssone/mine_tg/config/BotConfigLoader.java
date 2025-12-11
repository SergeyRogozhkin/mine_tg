package ru.rssone.mine_tg.config;

public class BotConfigLoader {

    public static BotConfig load() {
        String token = "8467085767:AAEWPeI77lhsizeQ1PX8OqbTlVk3cGoY8l8";
        int chatId = 397415743;
        BotConfig config = new BotConfig(token, chatId);
        return config;

    }

}
