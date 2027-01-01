class Solution {
    public int maxVowels(String s, int k) {

        int low=0;
        int high=low+k-1;
        int count=0;
        int array[]=new int[s.length()];
        int j=0;

            for(int i=0;i<=high;i++){
                 if(s.charAt(i)=='a' ||
                   s.charAt(i)=='e' ||
                   s.charAt(i)=='i' ||
                   s.charAt(i)=='o' ||
                   s.charAt(i)=='u')
                          
                          
                {
                    count++;
                    }
                    array[j]=count;
                    j++;

            }


        while(high+1<s.length()){
        
                 
                if(s.charAt(low)=='a' ||
                   s.charAt(low)=='e' ||
                   s.charAt(low)=='i' ||
                   s.charAt(low)=='o' ||
                   s.charAt(low)=='u')
                          
                          
                {
                    count--;
                    }

                low++;
                high=low+k-1;
            

                if(s.charAt(high)=='a' ||
                   s.charAt(high)=='e' ||
                   s.charAt(high)=='i' ||
                   s.charAt(high)=='o' ||
                   s.charAt(high)=='u')
                          
                          
                {
                    count++;
                    }
            array[j]=count;
            j++;
           

            }

            int max=0;

            for(int i=0;i<array.length;i++){
                if(array[i]>max){
                    max=array[i];
                }
            }
             return max;

        }
       
        
    }
