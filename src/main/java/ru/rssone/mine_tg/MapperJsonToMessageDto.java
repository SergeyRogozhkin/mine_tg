package ru.rssone.mine_tg;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.http.HttpResponse;

public class MapperJsonToMessageDto {


    public MessageDto mappingToMessageDto(HttpResponse<String> json) {
        MessageDto messageDto = new MessageDto();
        try{
            ObjectMapper mapper = new ObjectMapper();
            JsonNode tree = mapper.readTree(json.body());
            messageDto.setNameAuthor(tree.findValue("first_name").toString());
            messageDto.setSonameAuthor(tree.findValue("last_name").toString());
            messageDto.setMessage(tree.findValue("text").toString());
        } catch (Exception e ){
            e.printStackTrace();
        }
        return messageDto;
    }
}
