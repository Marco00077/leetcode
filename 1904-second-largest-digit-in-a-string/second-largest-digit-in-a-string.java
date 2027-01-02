class Solution {
    public int secondHighest(String s) {
        int secondLargest = -1, largest = -1;
        int digit;

        for(int i = 0; i < s.length(); i++){
            if(Character.isDigit(s.charAt(i))){
                digit = s.charAt(i) - '0';
                if(digit > largest){
                    secondLargest = largest;
                    largest = digit;
                }
                else if(digit > secondLargest && digit != largest){
                    secondLargest = digit;
                }
            }
            else continue;
        }
        return secondLargest;
    }
}