class Solution {
    public int secondHighest(String s) {
        int secondLargest = -1;
        int largest = -1;
        int digit;

        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                digit = ch - '0';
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