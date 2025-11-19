package model;

public class User {
    private String user_name;
    private String password;
    private String role;
    //Определяем конструктор
    public User(String user_name, String password, String role) {
        this.user_name = user_name;
        this.password = password;
        this.role = role;
    }
    //стандартный геттер
    public String getUser_name() {
        return this.user_name;
    }
    public String getPassword() {
        return this.password;
    }
    public String getRole() {
        return this.role;
    }
    public User[] getAll() {
        //Заполнить и вернуть всех пользователей (3-4)
        User[] users = new User[3];
        User user1 = new User("Блум", "1234","admin");
        User user2 = new User("Флора", "abcd", "user");
        User user3= new User("Муза", "0000", "user");
        users[0] = user1;
        users[1] = user2;
        users[2] = user3;
        return users;
    }
}
