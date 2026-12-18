public class Main {
    public static final double PI = 3.14;
    public static void main(String[] args) {
//        Operations.operationTypes();
//        Operations.ifElseExamples();
//        Operations.whileExample();
//        Operations.switchExample();
//        variablesInit();
//        sayHello("Oleksandr");
//        StringExamples.stringInit();
//        StringExamples.stringEquality();
//        StringExamples.stringMethods();
//        System.out.println(StringExamples.hasLetter("Hello", 'H'));
//        System.out.println(StringExamples.hasLetter("Hello", 'h'));
//        StringExamples.stringBuilderExample();
        ArraysExample.workWithArrays();
    }

    // модифікатор_доступу static final тип_повернення назва_метод(Тип_аргументу назва_аргументу, ...){
        //тіло методу
    // }

    public static void sayHello(String name){
        System.out.println("Hi " + name);
        System.out.println(PI);
    }

    public static void variablesInit(){
        System.out.println("Hello Java");

        // ctrl + /
        //variables
        String name = "Oleksandr";

        int age;

        Integer age1 = 10;

        age = 30;

        double pi = 3.14;
        pi = 3.15;

        boolean isJavaAutomation = true;
        final boolean SOME_BOOL_VARIABLE = false;

        System.out.println(name);
        System.out.println(age);
        System.out.println(pi);
        System.out.println(isJavaAutomation);
    }
}
