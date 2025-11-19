package dev.bozlak;

public class AAnotherClass {
    public void doSomething(NoParameterVoidFunctionalInterface functionalInterface){
        System.out.println("doSomethingMethod start");
        functionalInterface.aMethod();
        System.out.println("doSomethingMethod end");
    }
}
