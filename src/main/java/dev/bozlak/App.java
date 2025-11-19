package dev.bozlak;

public class App 
{
    public static void main( String[] args )
    {
        NoParameterVoidFunctionalInterface functionalInterface
                = () -> { System.out.println("with Lambda expression"); };
        functionalInterface.aMethod();

        System.out.println("-----------");

        NoParameterVoidFunctionalInterface functionalInterface2
                = new NoParameterVoidFunctionalInterface() {
            @Override
            public void aMethod() {
                System.out.println("with Anonymous Class");
            }
        };
        functionalInterface2.aMethod();

        System.out.println("------------");

        NoParameterVoidFunctionalInterface functionalInterface3
                = new AClass();
        functionalInterface3.aMethod();

        System.out.println("-------------1");

        AAnotherClass aAnotherClass = new AAnotherClass();
        aAnotherClass.doSomething(functionalInterface);

        System.out.println("-------------2");

        aAnotherClass.doSomething(() -> System.out.println("with another lambda expression"));

        System.out.println("-------------3");


    }
}
