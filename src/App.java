public class App {
    public static void main(String[] args) throws Exception {
        int[][] num = new int[4][5];
        int[] sumaFila = new int[4];
        int[] sumaCol = new int[5];
        int sumaTotal= 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                num[i][j] = (int)(Math.random()*900+100);
                sumaFila[i] += num[i][j];
                sumaCol[j] += num[i][j];
            }
            sumaTotal += sumaFila[i];
        }

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j <= 5; j++) {
                if (j < 5) {
                    System.out.printf("%7d", num[i][j]);
                } else {
                    System.out.printf(" | %5d", sumaFila[i]);
                }
            }
            System.out.println();
        }
        System.out.println("----------------------------------------------");
        for (int i = 0; i <= sumaCol.length; i++) {
            if (i < sumaCol.length) {
                System.out.printf("%7d", sumaCol[i]);
            } else {
                System.out.printf(" | %5d", sumaTotal);
            }
        }

    }
}