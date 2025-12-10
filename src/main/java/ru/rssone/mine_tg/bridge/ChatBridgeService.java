package ru.rssone.mine_tg.bridge;

public class ChatBridgeService {
}
//ChatBridgeService — мост Minecraft ↔ Telegram
//
//Этот класс — переводчик между мирами:
//
//🔸 Направление Minecraft → Telegram
//Получает от MinecraftHooks: «игрок Вася написал: привет».
//Решает, как это отправить в Telegram (формирует строку и зовёт Telegram-клиент).
//
//🔸 Направление Telegram → Minecraft
//Получает от телеграм-части: «пользователь @petya написал: /mc hi».
//Формирует строку [TG] @petya: hi и просит MinecraftChatService:
//«покажи это в игровом чате».
//
//Он не знает деталей Fabric и HTTP — он просто говорит с двумя сторонами через методы.