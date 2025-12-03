package Days;

import java.util.ArrayList;

public class Day2 {
    public static long p1(ArrayList<String> data) {
        String st = data.get(0);
        long ret = 0;
        while(st.contains(",")) {
            String tmp = st.substring(0, st.indexOf(","));
            long a = Long.parseLong(tmp.substring(0, tmp.indexOf("-")));
            long b = Long.parseLong(tmp.substring(tmp.indexOf("-") + 1));
            for(long i = a; i < b; i++) {
                String len = Long.toString(i);
                int sze = len.length() / 2;
                if(len.substring(0,sze).equals(len.substring(sze))) {
                    ret += i;
                }
            }
            st = st.substring(st.indexOf(",") + 1);
        }
        return ret;
    }
    public static long p2(ArrayList<String> data) {
        String st = data.get(0);
        long ret = 0;
        while(st.contains(",")) {
            String tmp = st.substring(0, st.indexOf(","));
            long a = Long.parseLong(tmp.substring(0, tmp.indexOf("-")));
            long b = Long.parseLong(tmp.substring(tmp.indexOf("-") + 1));
            for(long i = a; i < b; i++) {
                String len = Long.toString(i);
                int sze = len.length() / 2;

                while(sze > 0) {
                    String ee = len.substring(0, sze);
                    String tempo = len;
                    while(!tempo.isEmpty() && tempo.length() >= sze && tempo.substring(0, sze).equals(ee)) {
                        tempo = tempo.substring(sze);

                    }

                    sze -= 1;
                    if(tempo.isEmpty()) {
                        ret += i;
                        break;
                    }
                }

            }
            st = st.substring(st.indexOf(",") + 1);
        }

        long a = Long.parseLong(st.substring(0, st.indexOf("-")));
        long b = Long.parseLong(st.substring(st.indexOf("-") + 1));
        for(long i = a; i < b; i++) {
            String len = Long.toString(i);
            int sze = len.length() / 2;

            while(sze > 0) {
                String ee = len.substring(0, sze);
                String tempo = len;
                while(!tempo.isEmpty() && tempo.length() >= sze && tempo.substring(0, sze).equals(ee)) {
                    tempo = tempo.substring(sze);

                }

                sze -= 1;
                if(tempo.isEmpty()) {
                    ret += i;
                    break;
                }
            }

        }
        return ret;
    }
}
