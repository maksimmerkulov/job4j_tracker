package ru.job4j.oop;

public class Wolf {

    public void eat(Girl girl) {
        System.out.println("The Wolf tried to eat Little Red Riding Hood...");
    }

    public void tryEat(Ball ball) {
        System.out.println("The Wolf tried to eat the Ball...");
        ball.tryRun(false);
    }
}
