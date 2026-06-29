package Homework.Homework_15.Task2.Lombok;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@Data
@AllArgsConstructor
class Order {
    @ToString.Exclude
    private int quantity;
}
