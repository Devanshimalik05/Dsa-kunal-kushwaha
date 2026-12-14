public class Arrays1304{
    public static int[] Sumzero(int n){
        int arr[]=new int[n];
        int index=0;
        for(int i=1; i<=n/2; i++){
            arr[index]=i;
            index++;
            arr[index]=-i;
            index++;
        }
        if(n%2!=0){
            arr[index]=0;
        }
        return arr;

    }
    
public static void main(String[] args) {
    int n=5;
    int ans[]=Sumzero(n);
    for(int i=0; i<ans.length; i++){
        System.out.println(ans[i]);


    }

    
}
}



 


    
