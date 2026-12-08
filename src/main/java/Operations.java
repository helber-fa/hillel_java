public class Operations {
    public static void operationTypes(){
        double number = 7;
        double secondNumber;
//        secondNumber = number++;
//        System.out.println(secondNumber);
//        System.out.println(number);
        secondNumber = 2;
//        System.out.println(secondNumber);
//        System.out.println(number);
        double result;
//        result = number + secondNumber;
//        System.out.println(result);
//        result = number - secondNumber;
//        System.out.println(result);
//        result = number * secondNumber;
//        System.out.println(result);
//        result = number / secondNumber;
//        System.out.println(result);
//        result = number % secondNumber;
//        System.out.println(result);
//        == оператор порівняння
        System.out.println(5 == 6);
        System.out.println(5 != 6);
        String resultString = number == secondNumber ? "True" : "False";
        System.out.println(resultString);
//        умова ? вираз якщо істина : вираз якщо хиба
//        number++;
//        ++number;
//        System.out.println(number);
    }

    public static void ifElseExamples(){
        int number = 2;
        int secondNumber = 1;
        System.out.println("First we can see this");
//        if (number==7) {
//            System.out.println("Second we can see this");
//            System.out.println("If statement correct");
//        }
//        > < >= <= == != оператори порівняння (застосовуються до не булевих операндів)
//        && || логічні оператори (застосовуються до булевих операндів)
        if (number>=3 && secondNumber == 0) {
            System.out.println("If statement correct");
        } else if (number<=2 && secondNumber != 0) {
            System.out.println("Problem with both variables");
        } else if (number<2){
            System.out.println("Problem with number variable");
        } else if (secondNumber != 0) {
            System.out.println("Problem with secondNumber variable");
        }
//        if (true) {
//            System.out.println("Code running");
//        }
        System.out.println("Finally we can see this");
    }

    public static void whileExample(){
//        int timer = 0;
//        while (timer>0){
//            System.out.println(timer);
//            System.out.println("Waiting");
//            timer--;
//        }
//
//        do {
//            System.out.println(timer);
//            System.out.println("Waiting");
//            timer--;
//        } while (timer>0);

//        for(int i=0;i<10;i=i+2){
//            System.out.println(i);
//        }

        String[] tabs = {"Main Page", "Login Page", "Register", "Add something"};
//        System.out.println(tabs[0]);
//        System.out.println(tabs[1]);
//        System.out.println(tabs[2]);
//        System.out.println(tabs[3]);
        for (String tab: tabs) {
//            if (tab.equals("Login Page")){
//                break;
//            }
            if (tab.equals("Login Page")){
                continue;
            }
            System.out.println(tab);
        }
    }

    public static void switchExample(){
        int day = 5;
        switch (day){
            case 1:
                System.out.println("Понеділок");
                break;
            case 2:
                System.out.println("Вівторок");
                break;
            case 3:
                System.out.println("Середа");
                break;
            case 4:
                System.out.println("Четвер");
                break;
            case 5:
                System.out.println("П'ятниця");
                break;
            default:
                System.out.println("Wrong number");
        }
    }
}
