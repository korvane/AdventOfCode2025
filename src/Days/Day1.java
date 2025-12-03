package Days;

import java.util.ArrayList;

public class Day1 {
    public static int p1(ArrayList<String> data) {
        int ret = 0;
        int total = 50;
        int sign;
        for(String a : data) {
            if(a.charAt(0) == 'R') {
                sign = 1;
            } else {
                sign = -1;
            }
            int num = Integer.parseInt(a.substring(1));
            total = (total + num*sign) % 100;
            if(total == 0) {
                ret++;
            }
        }
        return ret;
    }
    public static int p2(ArrayList<String> data) {
        int ret = 0;
        int total = 50;
        int sign;
        for(String a : data) {
            if(a.charAt(0) == 'R') {
                sign = 1;
            } else {
                sign = -1;
            }
            int num = Integer.parseInt(a.substring(1));
            total = (total + num*sign);
//            if(total == 0) {
//                ret++;
//                System.out.println(total + "WaaaADSA");
//            }
            while(total < 0) {
                total += 100;
                ret++;
            }
            while(total >= 100) {
                total -= 100;
                ret++;
            }

        }
        return ret;
    }
}
