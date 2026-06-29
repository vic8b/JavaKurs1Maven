package Homework.Homework_15.Task2.Lombok;

import lombok.Builder;
import lombok.Singular;
import lombok.ToString;

import java.util.List;

@Builder
@ToString
class Company {
    private String name;
    @Singular
    private List<User> users;
}
