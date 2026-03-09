class Solution {
    int missingNum(int arr[]) {
int expectedSum =0;
for(int i=1;i<=arr.length+1;i++){
    expectedSum +=i;
}

       

        int actualSum = 0;

        for(int i = 0; i < arr.length; i++) {
            actualSum += arr[i];
        }

        return expectedSum - actualSum;
    }
}
    
