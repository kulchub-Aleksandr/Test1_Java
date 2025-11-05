/*package com.mycompany.myapp;

class Dog1 {

    // поле
    String name;          // ✅ создаем переменную для будущего объекта (поле объекта)

    // методы
    String setName() {
        name = "Тузик ";  // ✅ меняем значение переменной будущего объекта (поле name)
        return name;      // ✅ отправляем значение переменной name по месту вызова этого метода
    }

    String speak() {        // ✔️ метод вернет текст
        return "говорит";
    }

    String speak1() {        // ✔️ метод вернет текст
        return "Ваф!";
    }
    String speak3() {
        return "гулять";
    }
    //"Тузик говорит: Ваф! Я хочу гулять!"
    String speak4() {
        return setName() + speak() + ": " + speak1() + "Я хочу " + speak3();
    }

    public class Main {   // ✔️ создаем тестовый класс

        // ✔️ главный метод main (точка входа)
        public static void main(String[] args) {

            Dog dog1 = new Dog();           // ☑️ создаем "контейнер" (объект) класса Cat
            String message = dog1.speak4(); // ✅ вызываем "зашитый" в него метод (вызывающий другие)
            // результат работы метода сохраняем в строковый объект message
            System.out.println(message);    // ☑️ выводим на экран значение из объекта строки message
        }
    }


}*/
