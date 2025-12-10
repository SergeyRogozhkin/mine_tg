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

public class Mine_tg implements ModInitializer {
    private MinecraftChatService chatService;

    @Override
    public void onInitialize() {
        LocalUpdate update = new LocalUpdate();
        Thread updateThread = new Thread(update);
        updateThread.start();

        BotConfig config = BotConfigLoader.load(); //в конфиге у нас есть
        chatService = new MinecraftChatService();
        System.out.println("=======================мод загрузился");

        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            System.out.println("=======================сервер запустился");
            chatService.getServerInfo(server);
        });

        ServerMessageEvents.CHAT_MESSAGE.register((message, sender, params) -> {
            System.out.println("Игрок написал: " + message.getContent());
            TelegramApiClient client = new TelegramApiClient();
            try {
                client.sendMessage(message.getContent().toString());
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("ошибка. гг");
            }

        });

        TelegramUpdateHandler telegramUpdateHandler = new TelegramUpdateHandler(chatService);




    }
}
//MineTgMod — главный мод
//Это как @SpringBootApplication в Spring.
//Он вызывается Fabric’ом при старте мода.
//Внутри он:
//создаёт все нужные сервисы (чат, мост, телегу и т.д.),
//говорит Fabric’у: «когда будут такие-то события — зови вот эти наши обработчики».
//Важно: он сам не делает «магии», он просто всё связывает.