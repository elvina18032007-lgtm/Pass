package service;
/*
Описываем осн сценарий программы
В зависимости от роли
 */
import model.User;
public class Program {
    public void doProgram(User user) {
        //Если роль "ADMIN" - "доброе пожаловать администратор"
        //"USER" - ... пользователь
        if (user.getRole().equals("admin")) System.out.println("Добро пожаловать администратор");
        else System.out.println("Добро пожаловать пользователь");
    }
}