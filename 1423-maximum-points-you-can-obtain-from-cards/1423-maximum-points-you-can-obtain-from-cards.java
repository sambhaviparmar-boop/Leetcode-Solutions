class Solution {
    public int maxScore(int[] arr, int k) {
        int n = arr.length;
        // int window = n-k;
        // int minSum = 0;
        // int windowSum = 0;
        // int oldSum = 0;
        //  int totalSum = 0;


        // for (int num : cardPoints) {
        //     totalSum += num;
        // }

        // for(int i = 0; i<window; i++){
        //    windowSum = windowSum + cardPoints[i];
        // }
        
        //  minSum = windowSum;

        //  for(int i = window; i<n; i++){
        // windowSum = windowSum - cardPoints[i - window] + cardPoints[i];
        //  minSum = Math.min(minSum, windowSum);
        //  }
        //  return totalSum - minSum;


        // k size window
        int sum = 0;
        for(int i = 0 ; i < k ; i++){
            sum += arr[i];
        }

        int maxE = sum;
        int j = n-1;
        //shift 
        for(int i= k-1 ; i>=0 ; i--){
            sum -= arr[i];
            sum += arr[j];

            maxE = Math.max(sum , maxE);
            j--;
        }
        return maxE;
    }
}