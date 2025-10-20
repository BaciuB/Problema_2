class Main{
    public static void main(String[] args) {
        Zahlen zahlen = new Zahlen();
        int[] array = {4, 8, 3, 10, 17};

        System.out.println("Maximale Zahl: " + zahlen.maxZahl(array));
        System.out.println("Minimale Zahl: " + zahlen.minZahl(array));
        System.out.println("Maximale Summe: " + zahlen.maxSumme(array));
        System.out.println("Minimale Summe: " + zahlen.minSumme(array));
    }
}
