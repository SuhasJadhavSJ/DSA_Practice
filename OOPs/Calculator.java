package OOPs;

/**
 * Calculator
 */
public class Calculator {

    int sum;

    void calculate(int a, int b){
        int result = a + b;
        sum = result;
    }

    void display(){
        System.out.println("Sum :"+ sum);
    }
}