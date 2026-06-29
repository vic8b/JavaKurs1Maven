package Homework.Homework_15.Task1;

import java.lang.reflect.Field;

class PasswordValidator {
    public static boolean validate(Object object) throws IllegalAccessException {
        Field[] declaredFields = object.getClass().getDeclaredFields();

        for (Field declaredField : declaredFields) {
            if (declaredField.isAnnotationPresent(PasswordValidation.class)) {
                declaredField.setAccessible(true);
                String password = (String) declaredField.get(object);
                PasswordValidation annotation = declaredField.getAnnotation(PasswordValidation.class);

                if (password == null) return false;

                boolean checkConditions = password.length() >= annotation.minLength();

                if (annotation.requireDigit()) {
                    checkConditions = checkConditions && password.chars().anyMatch(Character::isDigit);
                }

                if (annotation.requireSpecialChar()) {
                    checkConditions = checkConditions && password
                            .chars()
                            .anyMatch(c -> !Character.isLetterOrDigit(c) && !Character.isWhitespace(c));
                }

                if (!checkConditions) return false;
            }
        }

        return true;
    }
}
