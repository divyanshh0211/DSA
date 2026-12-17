class Solution {
    public char nextGreatestLetter(char[] letters, char target) {

        int low  = 0;
        int high = letters.length-1;

        while(low <=high){
            int mid = low + (high - low)/2;

            if(letters[mid] > target){
                high = mid -1;



            }else{
                low = low+1;
            }
        }
        return letters[low% letters.length];
        
    }
}