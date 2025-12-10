package ru.rssone.mine_tg.telegram;

import java.io.IOException;
import java.net.http.HttpResponse;

public class TelegramLongPolling {
    private TelegramApiClient apiClient;

    public TelegramLongPolling(TelegramApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public void getUpdates() throws IOException, InterruptedException {
        int offset = 0;
        String answerString;

        while(true){
            HttpResponse<String> answer = apiClient.getUpdates(offset,30);
            offset += answer.body().length();
            answerString = answer.body();
            System.out.println(answerString.toString());
        }

    }
}
//второй — постоянно СПРАШИВАЕТ у телеги «есть ли новые сообщения?»