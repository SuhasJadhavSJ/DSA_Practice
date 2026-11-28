public class TimeToBuyAndSellStocks {
    public static  int maxProfit(int[] prices) {
        int max = 0;
        for(int i=0; i<prices.length -1; i++){
            for(int j=i+1; j<prices.length; j++){
                int sum = prices[j] - prices[i];
                if(sum>max){
                    max = sum;
                }
            }
        }
        return max;
    }
    public static void main(String[] args) {
        
    }
}