package Homework.Homework_15.Task2.Lombok;

import lombok.ToString;
import lombok.experimental.SuperBuilder;

@SuperBuilder(toBuilder = true, builderMethodName = "create", buildMethodName = "complete")
@ToString
class User {
    private String name;
    private int age;
    private int id;
}
