package ru.rssone.mine_tg.telegram;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import ru.rssone.mine_tg.MapperJsonToMessageDto;

import java.net.http.HttpResponse;

public class LocalUpdate implements Runnable {
    TelegramApiClient telegramApiClient;
    MapperJsonToMessageDto mapperJsonToMessageDto;
    TelegramUpdateHandler telegramUpdateHandler;

    public LocalUpdate(TelegramApiClient telegramApiClient,
                       MapperJsonToMessageDto mapperJsonToMessageDto,
                       TelegramUpdateHandler telegramUpdateHandler) {
        this.telegramApiClient = telegramApiClient;
        this.mapperJsonToMessageDto = mapperJsonToMessageDto;
        this.telegramUpdateHandler = telegramUpdateHandler;
    }

    @Override
    public void run() {
        int offset = 0;
        int timeout = 30;
        while (true) {
            try {
                HttpResponse<String> answer = telegramApiClient.getUpdates(offset, timeout);
                System.out.println(answer.body().toString());
                ObjectMapper mapper = new ObjectMapper();
                JsonNode tree = mapper.readTree(answer.body());
                int lastOffset = tree.findValue("update_id").asInt();
                offset = lastOffset + 1;
                System.out.println(" оффсет после инкремента   " + offset);

                var r = mapperJsonToMessageDto.mappingToMessageDto(answer);
                telegramUpdateHandler.handle(r);

            } catch (Exception e) {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException ie) {
                    ie.printStackTrace();
                }
                e.printStackTrace();
            }
        }

    }
}
