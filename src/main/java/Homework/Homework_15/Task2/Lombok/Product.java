package Homework.Homework_15.Task2.Lombok;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
class Product {
    @EqualsAndHashCode.Include
    @ToString.Include
    private int quantity;
    @EqualsAndHashCode.Include
    @ToString.Include
    private String color;
    @EqualsAndHashCode.Include
    @ToString.Exclude
    private boolean expiration;
}
