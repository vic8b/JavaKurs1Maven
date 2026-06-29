package Homework.Homework_15.Task1;

class Main {
    public static void main(String[] args) throws IllegalAccessException {

        User user1 = new User("abcdf");
        User user2 = new User("abcdfghijklmn");
        User user3 = new User("abcdfghijklmn1");
        User user4 = new User("abcdfghijklmn1$");

        System.out.println("Validation 1 -> result should be false: " + PasswordValidator.validate(user1));
        System.out.println("Validation 2 -> result should be false: " + PasswordValidator.validate(user2));
        System.out.println("Validation 3 -> result should be false: " + PasswordValidator.validate(user3));
        System.out.println("Validation 4 -> result should be true: " + PasswordValidator.validate(user4));
    }
}
