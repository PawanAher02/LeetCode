class Solution {
    public String defangIPaddr(String address) {
        
        String name="";

        for(int i=0;i<address.length();i++){
            if(address.charAt(i)=='.'){
                name=name+"[.]";
            }
            else{
                name=name+address.charAt(i);
            }
        }
         return name;
    }
   
}

