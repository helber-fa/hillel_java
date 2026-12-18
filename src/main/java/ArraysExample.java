import java.util.Arrays;

public class ArraysExample {

    public static void workWithArrays(){
        int[] numbers = {1,2,3,4,5};
        int[] emptyArray = {};
        String[] strings = {"First", "Second", "Last"};

        int[] newNumbers = new int[5];
        String[] newString = new String[10];

        String firstString = strings[0];
        System.out.println(firstString);
//        System.out.println(strings[3]);
//        System.out.println(newNumbers[0]);
        for (int number:newNumbers) {
            System.out.println(number);
        }

        String[] names = new String[4];
        names[0] = "Alex";
        names[1] = "Stas";
        names[3] = "Ivan";
        for (String row:names) {
            System.out.println("Hi "+row);
        }
        System.out.println(names.length);

        for (int i = 0;i<numbers.length;i++){
            numbers[i] = numbers[i] + 10;
        }

        for (int i=numbers.length-1; i>=0; i--){
            numbers[i] = numbers[i] * 2;
            System.out.println(numbers[i]);
        }

        System.out.println(Arrays.toString(numbers));

        int[] randomNumbers = {7,-10,20,42,99,-17};
        System.out.println(Arrays.toString(randomNumbers));
//        Arrays.sort(randomNumbers);
        System.out.println(Arrays.toString(randomNumbers));
        int essential = Arrays.binarySearch(randomNumbers, 42);
        System.out.println(essential);
//        for (int num:numbers) {
//            System.out.println(num);
//        }
//
        int[] copyNumbers = Arrays.copyOf(randomNumbers, 6);
        Arrays.sort(copyNumbers);
        System.out.println(Arrays.toString(copyNumbers));

        System.out.println(Arrays.equals(randomNumbers,copyNumbers));

        int[][] matrix = {{1,2,3},{4,5,6}};
        System.out.println(matrix[0][2]);

        for (int i = 0; i< matrix.length; i++){
            for (int j=0; j<matrix[i].length; j++){
                System.out.println(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
 }
