public class solve {
    public static void main(String[] args) {
        // int arr[]={1,2,3,4,5,6,8,9};
        // int target=13;
        // for(int i=0;i<arr.length;i++){
        //     for(int j=i+1;j<arr.length;j++){
        //         if(arr[i]+arr[j]==target){
        //             System.out.println("the pair is: "+arr[i]+" and "+arr[j]);
        //         }
        //     }
        // }
        // int array[]={10,20,30,40,50};
        // int  sum=0;
        // for(int i=0;i<array.length;i++){
        //     sum+=array[i]/array.length;
        // }
        //System.out.println("the average is: "+sum);



        // int array[]={10,20,30,40,80,50,60,100,};
        // int max=array[0];
        // for(int i=1;i<array.length;i++){
        //     if(array[i]>max){
        //         max=array[i];
        //     }
        // }       
        //  System.out.println("the maximum number is: "+max);


        //  int array[]={6,3,5,8};
        //  int count=0;
        //  for(int i=0;i<array.length-1;i++){
        //     if(array[i]%2==0){
        //         count++;
        //     }
        //     System.out.println("the even number is: "+array[i]);


      int array[]={10,20,30,40,20,10,50};
        for(int i=0;i<array.length;i++){
            for(int j=i+1;j<array.length;j++){
                if(array[i]==array[j]){
                     System.out.println("the duplicate number is: "+array[i]+" and "+array[j]);
            }
        }
    }
}
}
        
             
                 
                
                
            


      
        