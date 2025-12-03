package Days;

import java.util.ArrayList;

public class Day3 {
    public static long p1(ArrayList<String> data) {
        long ret = 0;
        for(String str : data) {
            int max = 0;
            int maxIndex = -1;
            for(int i = 0; i < str.length() - 1; i++) {
                int cmp = Integer.parseInt(str.substring(i, i + 1));
                if(cmp > max) {
                    max = cmp;
                    maxIndex = i;
                }
            }
            int max2 = 0;
            for(int i = maxIndex + 1; i < str.length(); i++) {
                int cmp = Integer.parseInt(str.substring(i, i + 1));
                if(cmp > max2) {
                    max2 = cmp;
                }
            }
            ret += Integer.parseInt(max + "" + max2);
        }
        return ret;
    }
    public static long p2(ArrayList<String> data) {
        long ret = 0;


        for(String str : data) {
            int numLeft = 11;
            int prev = 0;
            String retTemp = "";

            while(numLeft >= 0) {
                int max = 0;
                for (int i = prev; i < str.length() - numLeft; i++) {
                    int cmp = Integer.parseInt(str.substring(i, i + 1));
                    if (cmp > max) {
                        max = cmp;
                        prev = i + 1;
                    }
                }
                retTemp += Integer.toString(max);
                numLeft--;
            }
            ret += Long.parseLong(retTemp);
        }
        return ret;
    }
}
