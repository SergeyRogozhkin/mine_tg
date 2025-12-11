package ru.rssone.mine_tg.telegram;

import ru.rssone.mine_tg.config.BotConfig;
import ru.rssone.mine_tg.config.BotConfigLoader;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class TelegramApiClient {
    private final HttpClient httpClient;
    private final BotConfig botConfig;

    public TelegramApiClient(HttpClient httpClient, BotConfig botConfig) {
        this.httpClient = httpClient;
        this.botConfig = botConfig;
    }

    public void sendMessage(String message) throws IOException, InterruptedException {
        URI url = URI.create("https://api.telegram.org/bot" + botConfig.getToken() + "/sendMessage");
        String json =
                "{ \"chat_id\": 397415743, " +
                        "\"text\": \"" + message.toString() + "\" }";
        HttpRequest request = HttpRequest.newBuilder()
                .uri(url)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
    }

    public HttpResponse<String> getUpdates(int offset, int timeout) throws IOException, InterruptedException {
        URI url = URI.create("https://api.telegram.org/bot" + botConfig.getToken() + "/getUpdates?offset=" + offset + "&timeout=" + timeout);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(url)
                .GET()
                .build();
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        return response;
    }
}