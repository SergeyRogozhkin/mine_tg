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

    public TelegramApiClient() {
        this.httpClient = HttpClient.newHttpClient();;
    }

    HttpRequest reguest = HttpRequest.newBuilder()
            .uri(URI.create("https://api.telegram.org/bot"+ BotConfigLoader.load() +"/getUpdates"))
            .build();

    public void sendMessage(String message) throws IOException, InterruptedException {
        BotConfig config = BotConfigLoader.load();
        URI url2= URI.create("https://api.telegram.org/bot"+ config.getToken() +"/sendMessage");
        URI url= URI.create("https://api.telegram.org/bot8467085767:AAEWPeI77lhsizeQ1PX8OqbTlVk3cGoY8l8/sendMessage");
        String json =
                "{ \"chat_id\": 397415743, " +
               // "\"text\": \"Hello!\" }";
                "\"text\": \""+message.toString()+"\" }"; //"текст"
        HttpClient client = httpClient;
        HttpRequest request = HttpRequest.newBuilder()
                .uri(url)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    //https://api.telegram.org/bot<TOKEN>/getUpdates
    public HttpResponse<String> getUpdates(int offset, int timeout) throws IOException, InterruptedException{
        BotConfig config = BotConfigLoader.load();

        URI url = URI.create("https://api.telegram.org/bot"+  config.getToken()+"/getUpdates?offset="+offset+"&timeout="+timeout);
        HttpClient client = httpClient;
        HttpRequest request = HttpRequest.newBuilder()
                .uri(url)
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        // System.out.println(response.body());


        return  response;
    }


}
//TelegramApiClient — «руки», которые ходят к Telegram
//Это самый низкий уровень, «технарь без мозгов».
//Он не думает, кому что слать, он просто умеет:
//отправить запрос в интернет;
//получить ответ;
//вернуть его в удобном виде.
//https://api.telegram.org/bot<TOKEN>/sendMessage

//https://api.telegram.org/bot<TOKEN>/getUpdates

//https://api.telegram.org/bot<TOKEN>/sendPhot