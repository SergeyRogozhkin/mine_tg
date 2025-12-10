package ru.rssone.mine_tg.telegram;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import ru.rssone.mine_tg.MapperJsonToMessageDto;

import java.net.http.HttpResponse;
import java.util.Map;

public class LocalUpdate implements Runnable {
    TelegramUpdateHandler updateHandler;
    MapperJsonToMessageDto mapperToDto;


    @Override
    public void run() {
        TelegramApiClient apiClient = new TelegramApiClient();
        int offset = 0;
        int timeout = 30;
        while (true) {
            try {
                Thread.sleep(0);
                HttpResponse<String> answer = apiClient.getUpdates(offset,timeout);
                System.out.println(answer.body().toString());
               // answer.
               // offset += 1;//получать из апдейта
                ObjectMapper mapper = new ObjectMapper();
                JsonNode tree = mapper.readTree(answer.body());
                int lastOffset = tree.findValue("update_id").asInt();
                //есть джейсон там ласт id
                offset = lastOffset+1;
                System.out.println(" оффсет после инкремента   "+offset);

                var r = mapperToDto.mappingToMessageDto(answer);
                updateHandler.handle(r);

            } catch (Exception e) {
                try {
                    Thread.sleep(100);
                }catch (InterruptedException ie) {
                    ie.printStackTrace();
                }
                e.printStackTrace();
            }
        }

    }
}
