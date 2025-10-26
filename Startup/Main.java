package Startup;



public class Main {
    public static void main(String[] args) {

            TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
            botsApi.registerBot(new TelegramBot());
            System.out.println("Бот запущен!");
    }
}
