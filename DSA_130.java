import java.util.*;
public class DSA_130 {

    public static String sherlok_longestunique(String s){
        Map<Character, Integer> charFreq = new HashMap<>();
        for(char ch : s.toCharArray()){
            charFreq.put(ch, charFreq.getOrDefault(ch, 0)+1);
        }
        int[] arr = new int[5];
        int i = 0;
        for(Map.Entry<Character, Integer> charEntry : charFreq.entrySet()){
            arr[i++] = charEntry.getValue();
        }
        Arrays.sort(arr);

        int first = arr[0];
        int second = arr[1];
        int second_last = arr[arr.length-2];
        int last = arr[arr.length-1];

        if( first == last) return "Yes";

        if(first == 1 && second == last) return "YES";

        if(first == second && second == second_last && second == last-1) return "YES";

        return "NO";

    }

    public static void main(String[] args){
        String s = "bbaacceee";
        System.out.println(sherlok_longestunique(s));
    }
}
