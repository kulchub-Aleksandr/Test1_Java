package com.mycompany.myapp;
import java.io.Console;

public class Main {
    public static void main(String[] args) {

        Console cs = System.console();

        // ❗️ теперь имя объекта уже НЕ ❌ console, а ✅ cs

        // создай "интовый" примитив и помести в него целое число из консоли

        // p.s. (строку парсим c помощью "парсИнта" - он лучше подходит для примитивов)

        // твой код должен быть ❗️ ТОЛЬКО в 1 СТРОКУ !!!

        int n = Integer.parseInt(cs.readLine());

    }
}
