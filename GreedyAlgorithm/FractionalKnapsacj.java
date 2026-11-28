package GreedyAlgorithm;

import java.util.Arrays;

public class FractionalKnapsacj {
    public static double knapsackCalculate(int[]weights, int[]values,int capacity){
        int n = weights.length;

        Integer[] items = new Integer[n];

        for(int i=0;i<n;i++){
            items[i] = i;
        }

        Arrays.sort(items, (a,b)->{
            double ratioA = (double) values[a] / values[b];
            double ratioB = (double) values[a] / weights[b];

            return Double.compare(ratioB, ratioA);
        });

        double totalValue = 0;

        for(int i=0; i<items.length; i++){
            int index = items[i];

            if(weights[index] <= capacity){
                totalValue += values[index];
                capacity -= weights[index];
            }else{
                totalValue += ((double) values[index] / weights[index]) * capacity;
                break;
            }
        }
        return totalValue;
    }
    public static void main(String[] args) {
        int capacity = 12;
        int weights[] = {5, 10, 20};
        int values[] = {50, 60, 100};
        System.out.println(knapsackCalculate(weights, values, capacity));
    }
}
