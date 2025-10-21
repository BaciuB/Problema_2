public class Zahlen {
    public int maxZahl(int[] zahlen) {
        int max = zahlen[0];
        for (int zahl : zahlen) {
            if (zahl > max) {
                max = zahl;
            }
        }
        return max;
    }

    public int minZahl(int[] zahlen) {
        int min = zahlen[0];
        for (int zahl : zahlen) {
            if (zahl < min) {
                min = zahl;
            }
        }
        return min;
    }

    public int maxSumme(int[] zahlen) {
        int summe = 0;
        int min = minZahl(zahlen);
        for (int zahl : zahlen) {
            summe += zahl;
        }
        return summe - min;
    }

    public int minSumme(int[] zahlen) {
        int summe = 0;
        int max = maxZahl(zahlen);
        for (int zahl : zahlen) {
            summe += zahl;
        }
        return summe - max;
    }
}
