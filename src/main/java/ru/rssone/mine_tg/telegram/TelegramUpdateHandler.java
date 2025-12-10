package ru.rssone.mine_tg.telegram;

import ru.rssone.mine_tg.MessageDto;
import ru.rssone.mine_tg.minecraft.MinecraftChatService;

public class TelegramUpdateHandler {
    MinecraftChatService chatService;

    public TelegramUpdateHandler(MinecraftChatService chatService) {
        this.chatService = chatService;
    }

    public void handle(MessageDto message) {
        if (!message.getMessage().isEmpty()&& !message.getMessage().isBlank()){
            chatService.getMessageToChat(message);
        }
    }

}
//РЕШАЕТ, что делать с каждым входящим сообщением