public class vowelPairs{
    public static boolean isVowel(String letter){
        if (letter.equals("a") || letter.equals("e")||letter.equals("i")||letter.equals("o")||letter.equals("u")){
            return true;
        } else {
            return false;
        }
    }
    
    public static int vowelPairs(String str){
        int count=0;
        if(str.length()<=1){
            return 0;
        }
        for(int i=0;i<str.length()-1;i++){
            if(isVowel(str.substring(i,i+1))==true){
                count++;
            }
        }
        return count;
    }
}