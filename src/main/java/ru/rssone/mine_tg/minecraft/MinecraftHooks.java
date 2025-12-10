package ru.rssone.mine_tg.minecraft;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;

public class MinecraftHooks {

}
//3️⃣ MinecraftHooks — «хуки / слушатели событий»
//Это класс, который подписывается на события Fabric.
//Он ничего не хранит, он просто реагирует:
//на запуск/остановку сервера,
//на сообщение в чат.
//И при срабатывании событий вызывает другие сервисы:
//когда сервер запустился → сообщает MinecraftChatService, передаёт туда объект сервера;
//когда игрок написал в чат → сообщает ChatBridgeService (мосту) «вот ник, вот текст».
//То есть это как «уши», которые слушают Fabric-события и переводят их во вызовы наших классов.