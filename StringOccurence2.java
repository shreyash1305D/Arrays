public class StringOccurence2 {
    public static void main(String[] args) {
        String str = "abcabcabcsdf";
        String sub = "abc";
        System.out.println(getCount(str, sub));

    }
    public static int getCount(String str, String sub){
        int index=0;
        int count=0;
        while ((index=str.indexOf(sub,index)) != -1) {
            count++;
            index += sub.length();
        }
        return count;
    }
}
