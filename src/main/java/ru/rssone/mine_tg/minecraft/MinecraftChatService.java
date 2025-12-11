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
        if (server == null) {
            System.out.println("MinecraftChatService: сервер ещё не инициализирован, не могу отправить сообщение в чат");
            return;
        }

        String userName = message.getNameAuthor();
        String userName2 = message.getSonameAuthor();
        String text = message.getMessage();
        String finalText = "[TG] " + userName + " "+ userName2 + " : " + text;

        server.execute(() -> {

            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {

                player.sendMessage(Text.of(finalText));
            }
        });
    }
}