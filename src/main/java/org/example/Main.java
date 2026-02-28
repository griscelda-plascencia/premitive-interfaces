package org.example;

import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        Integer number = 2;

        Predicate<Integer> intPredicate = (n) -> {
            if (n <= 1) return false;
            if (n == 2) return true;
            if (n % 2 == 0) return false;
            for (int i = 3; i <= Math.sqrt(n); i += 2) {
                if (n % i == 0) return false;
            }
            return true;
        };

        if(intPredicate.test(number))
            System.out.println("The number is prime");
        else
            System.out.println("The number is NOT prime");

        Consumer<Integer> intConsumer = n -> {
            System.out.println(n*n);
        };
        intConsumer.accept(number);

        Supplier<Integer> intSupplier = () -> {
            Random rand = new Random();
            return rand.nextInt(4999);
        };
        System.out.println(intSupplier.get());
    }


}