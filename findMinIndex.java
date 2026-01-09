public class findMinIndex{
    public static int smallest(int [] arr){
        int small=arr[0];
        int index=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<small){
                small=arr[i];
                index=i;
            }
        }
        return index;
    }
}