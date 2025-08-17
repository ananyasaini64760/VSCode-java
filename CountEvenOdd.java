public class CountEvenOdd{
    
        public static int[] evenOddCount(int num){
            //Base Case
            if(num==0){
                return new int[2];
            }
            // [0] = evenCount
            // [1] = oddOCunt
            int arr[] = evenOddCount(num - 1);
            // Stack Fall
            if(num % 2 == 0){
                arr[0]++;  // evenCount
            }
            else{
                arr[1]++;
            }
            return arr;
        }    
    }

