
public class Arrays1295{
     public static  int EvenNum(int nums[]){
    int evencount=0;
    for(int i=0; i<nums.length; i++){
        int digits=0;
        int current = nums[i];
        while(current>0){
            current = current/10;
            digits++;
        }
        if(digits%2==0){
            evencount++;
        }
    }
    return evencount;

   }
   public static void main(String[] args) {
    int nums[]={123,33,456,77};
    int ans =EvenNum(nums);
    System.out.println(ans);
    
}

}




 


    
