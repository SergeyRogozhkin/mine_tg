package ru.rssone.mine_tg.config;
public class BotConfig {
    private final String token;
    private final int chat_id;

    public BotConfig(String token, int chat_id) {
        this.token = token;
        this.chat_id = chat_id;
    }

    public int getChat_id() {
        return chat_id;
    }

    public String getToken() {
        return token;
    }
}
