package Homework.Homework_15.Task2.Lombok;

import lombok.ToString;
import lombok.experimental.SuperBuilder;

@SuperBuilder(toBuilder = true, builderMethodName = "create", buildMethodName = "complete")
@ToString(callSuper = true)
class CompanyUser extends User {
    private String company;
}
