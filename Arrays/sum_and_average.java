class sum_and_average{
    public static  void main (String[] args){
        int array[] = {10,20,30};
        int sum = 0;
        for(int i=0; i<array.length; i++){
            sum += array[i];
        }
        int average = sum / array.length-1;

        System.out.println("Sum : "+sum);
        System.out.println("Average :"+average);
    }
}