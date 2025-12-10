package ru.rssone.mine_tg.minecraft;


import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import ru.rssone.mine_tg.MessageDto;

public class MinecraftChatService {

    MinecraftServer server;

    public void getServerInfo(MinecraftServer server) {
        System.out.println("Пишу из метода класса MinecraftChatService метод getServerInfo");
        this.server = server;
    }

    public void getMessageToChat(MessageDto message) {
        // 1. Проверяем, что сервер уже известен
        if (server == null) {
            System.out.println("MinecraftChatService: сервер ещё не инициализирован, не могу отправить сообщение в чат");
            return;
        }

        // 2. Собираем строку, которую хотим показать игрокам
        // Например: [TG] sergey11: Привет из телеги
        String userName = message.getNameAuthor();   // предполагаем, что в MessageDto есть это поле
        String userName2 = message.getSonameAuthor();   // предполагаем, что в MessageDto есть это поле
        String text = message.getMessage();        // и текст сообщения
        String finalText = "[TG] " + userName + " "+ userName2 + ": " + text;

        // 3. Передаём задачу в основной серверный поток Minecraft
        //    server.execute(...) говорит: "выполни вот этот код в своём (правильном) потоке"
        server.execute(() -> {
            // 4. Здесь мы уже в потоке сервера — можно безопасно работать с игроками и миром

            // Проходим по всем игрокам на сервере
            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
                // 5. Отправляем сообщение в чат игроку
                // Text.of(...) создаёт простой текстовый объект из строки
                player.sendMessage(Text.of(finalText));
            }
        });


    }

}

//MinecraftChatService — «служба чата»
//Этот класс знает только про Minecraft-чат и сервер.
//Он умеет:
//хранить ссылку на MinecraftServer (сервер, который фабрик даст, когда он запустится);
//по этой ссылке отправлять сообщение:
//всем игрокам
//(позже — конкретному игроку, если надо)
//То есть у него логика типа:
//«У меня есть сервер → значит я могу всем отправить текст в чат».
//Когда сервер ещё не запущен — сервер = null, и этот класс ничего не делает.