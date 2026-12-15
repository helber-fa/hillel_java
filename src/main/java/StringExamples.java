public class StringExamples {
    public static void  stringInit(){
        int i = 5;
        i = 10;
        String declaredString;
        String anotherDeclaredString;
        String declaredAndInitializedString = "Hello ";
        String sameSting = "Hello ";
        String newString = declaredAndInitializedString;
        newString = sameSting;

        String constructorInitializedString = new String();
        String constructorInitializedStringWithValue = new String("Hi");
        String resultStr = declaredAndInitializedString + constructorInitializedStringWithValue;
        System.out.println(declaredAndInitializedString);
        System.out.println(sameSting);
        System.out.println(newString);
        System.out.println(constructorInitializedStringWithValue);
        System.out.println(resultStr);
    }

    public static void stringEquality(){
        String first = "String Example";
        String second = "String Example";
        String third = "String Exampleddddddd";

        String sameString = new String("String Example");
        String upperCaseStr = "STRING EXAMPLE";

        System.out.println(first == sameString); //порівнює комірки пам'яті НЕ МОЖНА ВИКОРИСТОВУВАТИ ДЛЯ STRING
        System.out.println(first.equals(sameString)); //порівнює вміст змінних ПОТРІБНО ВИКОРИСТОВУВАТИ ДЛЯ ПОРІВНЯННЯ STRING
        System.out.println(sameString.equals(upperCaseStr));
        System.out.println(sameString.equalsIgnoreCase(upperCaseStr));
    }

    public static void stringMethods(){
        String str = "Hello World";
        int strLength = str.length(); //повертає довжину рядка
        System.out.println(strLength);

//        String empty = "Hello";
//        System.out.println(empty.charAt(5)); // повертає символ за індексом

        System.out.println(str.indexOf("World"));
        System.out.println(str.indexOf("Worm"));
        System.out.println(str.indexOf("World", 7));

        String replaceString = str.replace("Hello", "Hi");
        String replaceStringRegex = str.replaceAll("Hello", "Hi"); // можна закинути регулярний вираз в якості аргумента
        System.out.println(replaceString);
        System.out.println(str);

        String fruitBucket = "apple,banana,orange";
        String[] fruits = fruitBucket.split(","); //fruits = ["apple", "banana", "orange"]
        int[] numbers = {1,2,3};
        for (int oneNumber :numbers) {
            System.out.println(oneNumber);
        }
        for (String frukt:fruits) {
            System.out.println(frukt);
        }

        String modifiedStr = "   Hello   ";
        String result = modifiedStr.trim();
        System.out.println(modifiedStr);
        System.out.println(result);
        System.out.println(modifiedStr.equals(result));
    }

    public static void stringBuilderExample(){
        StringBuilder stringBuilder = new StringBuilder(); //не безпечний для багатьох потоків
        stringBuilder.append("Hello");
        stringBuilder.append(" Stanislav.");
        stringBuilder.append(" How ");
        stringBuilder.append("are ");
        stringBuilder.append("you?");
        String result = stringBuilder.toString();
        System.out.println(stringBuilder);
        System.out.println(result);
        StringBuffer stringBuffer = new StringBuffer("Hello"); //безпечний для багатьох потоків

    }

    public static boolean hasLetter(String str, char letter){
        for (int i=0; i<str.length();i++){
            if (str.charAt(i) == letter){
                return true;
            }
        }
        return false;
    }
}
