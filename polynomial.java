import java.util.*;

class polynomial {
    static int convert(String value, int base) {
        return Integer.parseInt(value, base);
    }

    public static double func(List<int[]> l, int k) {
        double c = 0.0;
        for (int i = 0; i < k; i++) {
            int xi = l.get(i)[0];
            int yi = l.get(i)[1];
            double p = yi;
            for (int j = 0; j < k; j++) {
                if (j != i) {
                    int xj = l.get(j)[0];
                    p *= (double) (0 - xj) / (xi - xj);
                }
            }
            c += p;
        }
        return c;
    }

    public static void main(String args[]) {
        int n = 4, k = 3;
        Map<Integer, String[]> map = new LinkedHashMap<>();
        map.put(1, new String[] { "10", "4" });
        map.put(2, new String[] { "2", "111" });
        map.put(3, new String[] { "10", "12" });
        map.put(6, new String[] { "4", "213" });
        List<int[]> l = new ArrayList<>();
        for (Map.Entry<Integer, String[]> i : map.entrySet()) {
            int x = i.getKey();
            String base = i.getValue()[0];
            String val = i.getValue()[1];
            int y = convert(val, Integer.parseInt(base));
            l.add(new int[] { x, y });
        }
        double c = func(l, k);
        System.out.println("Value of c:" + c);
    }
}