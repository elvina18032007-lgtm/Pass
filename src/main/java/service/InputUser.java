package service;

import model.User;
import java.util.Scanner;
public class InputUser {
    public User checkUser() {
        //1. Ввод логина (exit - отказ от ввода)
        //2. Ввод пароля
        //3. Проверка логина и пароля в "базе данных" - массив User[]
        //4. Если нашли в массиве пользователя с указанным логином и паролем
        //login, password, то взращаем его, иначе null
        Scanner scanner = new Scanner(System.in);
        System.out.println("Для отказа от ввода введите: \"exit\" ");
        System.out.print("Введите логин: " );
        String login = scanner.nextLine();
        if (login.equals("exit")) return null;
        System.out.print("Введите пароль: " );
        String pas = scanner.nextLine();
        if (pas.equals("exit")) return null;
        User user = new User(login, pas, "");
        User[] users = user.getAll();
        for (int i = 0; i < users.length; i++) {
            if (users[i].getUser_name().equals(login) &&
                    users[i].getPassword().equals(pas)) {
                return users[i];
            }
        }
        return null;
    }
}