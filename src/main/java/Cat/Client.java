/* package Cat;

public static class Client {
    public String name;
    public String whatsApp;
    public int order;

    public Client(String name, String whatsApp, int order) {
        this.name = name;
        this.whatsApp = whatsApp;
        this.order = order;
    }
    public Client(String name, String whatsApp) {
        this.whatsApp = whatsApp;
        this.name = name;
        this.order = order;

    }
    public Client(String name, int order) {
        this.whatsApp = whatsApp;
        this.name = name;
        this.order = order;
    }


}

//1
public void client(String whatsApp, String name, int order) {
    System.out.println("Ватсап: " + whatsApp
            + "\nИмя: " + name
            + "\nЗаказ: " + order);
}
public void client(String whatsApp, String name) {
    System.out.println("Ватсап: " + whatsApp
            + "\nИмя: " + name);
}
public void client( String name, int order) {
    System.out.println("Имя: " + name
            + "\nЗаказ: " + order);


class Test1 {
    public static void main(String[] args) {
        Client client1 = new Client("Елена", "+1234567890", 123);


    }
}
    /* Заказ 1:
Имя клиента: Елена
Ватсап: +1234567890
Номер заказа: 123
Кличка животного: Барсик
Порода: тайская
Возраст: 2

Заказ 2:
Имя клиента: Ирина
Ватсап: +1234567890
Кличка животного: Луна
Порода: шотландская

Заказ 3:
Имя клиента: Ашот
Номер заказа: 234
Порода: сиамская
Возраст животного: 5

Заказ 4:
Информация о животном отсутствует */

