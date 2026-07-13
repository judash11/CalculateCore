package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        System.out.println(calculate("1+2*2-1"));
    }
    public static double calculate(String a) {
        char[] charArr = a.toCharArray();
        int intArrLength = 1;
        int intArrLength2 = 1;
        // int intArrLength2 = 1;
        for (char i : charArr) {
            if (i == '+' || i == '-' || i == '/' || i == '*') {
                intArrLength++;
                // intArrLength2++;
            }else{
                intArrLength2++;
            }
        }
        double[] intArr = new double[intArrLength];
        char[] cArr = new char[intArrLength - 1];
        int index = 0;
        String x = null;
        int w = 0;
        for (char i : charArr) {
            w++;

            if (i == '+' || i == '-' || i == '/' || i == '*') {

                intArr[index] = Float.parseFloat(x);
                cArr[index] = i;
                index++;
                x = null;
                System.out.println(intArr[index]);
            } else {
                if (x == null) {
                    x = String.valueOf(i);
                }else{
                    x = x + String.valueOf(i);
                }
                System.out.println(x);
            }
            if(w == charArr.length){

                intArr[index] = Float.parseFloat(x);
                System.out.println(intArr[index]);
            }

        }
        index = 0;
        int[] intArr2 = new int[intArrLength2];
        for(char i : cArr){
            if(i == '/'){
                intArr[index] = intArr[index]/intArr[index+1];
                System.out.println(intArr[index]);
                intArr[index+1] = intArr[index];
                System.out.println(intArr[index+1]);
            } else if (i == '*') {
                intArr[index] = intArr[index]*intArr[index+1];
                System.out.println(intArr[index]);
                intArr[index+1] = intArr[index];
                System.out.println(intArr[index+1]);
            }


            index++;
        }
        index = 0;
        double sum = intArr[0];
        for(char i : cArr){
            if(i == '+'){
                sum = sum + intArr[index+1];
                System.out.println(sum);
            } else if (i == '-') {
                sum = sum - intArr[index+1];
                System.out.println(sum);
            }


            index++;
        }
        return sum;
    }
}
