class Solution {
    static int countSquares(int n) {
        int c=0;
        for(int i=1;(i*i)<n;i++){
            c++;
        }
        return c;
        
    }
}

//Example : 
// input = 9
// output= 2
// explanation : 1 and 4 are perfect squares strictly less than 9.