public class mountain{
    public static int firstPeak(int [] arr, int start){
        int count=0;
        for(int i=start+1;i<arr.length-1;i++){
            if(arr[i]>arr[i+1] && arr[i]>arr[i-1]){
                count++;
            } else {
                count=-1;
            }
        }
        return count;
    }
}