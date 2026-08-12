import java.util.Arrays;

public class FindLongestCommonPrefix {
    public static void main(String[] args) {
        //InnerFindLongestCommonPrefix lg = new InnerFindLongestCommonPrefix();
        String[] strs = {"flower","flow","flight"};
        
        //System.out.println(lg.longestCommonPrefix(strs));
        // String result = longestCommonPrefix(strs);
        // System.out.println(result);
        System.out.println(longestCommonPrefix(strs));
    }
//}
//class InnerFindLongestCommonPrefix {
    public static String longestCommonPrefix(String[] strs){
        StringBuilder ans = new StringBuilder();
        Arrays.sort(strs);
        String first=strs[0];
        String last = strs[strs.length-1];
        for(int i=0;i<Math.min(first.length(), last.length());i++){
            if(first.charAt(i) != last.charAt(i) ){
                return ans.toString();
            }
            ans.append(first.charAt(i));
        }
        return ans.toString();
    }
    
}
