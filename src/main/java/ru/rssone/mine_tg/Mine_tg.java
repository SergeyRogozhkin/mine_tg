package ru.rssone.mine_tg;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.message.v1.ServerMessageEvents;
import ru.rssone.mine_tg.config.BotConfig;
import ru.rssone.mine_tg.config.BotConfigLoader;
import ru.rssone.mine_tg.minecraft.MinecraftChatService;
import ru.rssone.mine_tg.telegram.LocalUpdate;
import ru.rssone.mine_tg.telegram.TelegramApiClient;
import ru.rssone.mine_tg.telegram.TelegramUpdateHandler;

import java.net.http.HttpClient;

public class Mine_tg implements ModInitializer {
    private MinecraftChatService chatService;
    private TelegramApiClient telegramApiClient;

    @Override
    public void onInitialize() {
        BotConfig botConfig = BotConfigLoader.load();
        HttpClient httpClient = HttpClient.newHttpClient();
        telegramApiClient = new TelegramApiClient(httpClient, botConfig);
        chatService = new MinecraftChatService();
        MapperJsonToMessageDto mapperJsonToMessageDto = new MapperJsonToMessageDto();
        TelegramUpdateHandler telegramUpdateHandler = new TelegramUpdateHandler(chatService);
        LocalUpdate localUpdate = new LocalUpdate(telegramApiClient, mapperJsonToMessageDto, telegramUpdateHandler);


        Thread updateThread = new Thread(localUpdate);
        updateThread.start();

        System.out.println("=======================мод загрузился");

        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            System.out.println("=======================сервер запустился");
            chatService.getServerInfo(server);
        });

        ServerMessageEvents.CHAT_MESSAGE.register((message, sender, params) -> {
            System.out.println("Игрок написал: " + message.getSignedContent().toString());
            try {
                telegramApiClient.sendMessage(message.getSignedContent().toString());
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("ошибка. гг");
            }

        });


    }
}