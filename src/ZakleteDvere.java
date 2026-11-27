import java.math.BigInteger;

public class ZakleteDvere implements Runnable {
    private String jmeno;
    private int m1;
    private int m2;

    public ZakleteDvere(String jmeno, int m1, int m2) {
        this.jmeno = jmeno;
        this.m1 = m1;
        this.m2 = m2;
    }

    @Override
    public void run() {
        Integer vysledek = null;
        for (int i = m1; i <= m2; i++) {
            if (jePalindrom(i) && BigInteger.valueOf(i).isProbablePrime(i)) {
                vysledek = i;
                break;
            }
        }

        if (vysledek != null) {
            System.out.println(jmeno + " našel kód: " + vysledek);
        } else {
            System.out.println(jmeno + " nenašel v intervalu (" + m1 + "–" + m2 + ") žádný platný kód.");
        }

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public boolean jePalindrom(int cislo) {
        String text = String.valueOf(cislo);
        String obracene = new StringBuilder(text).reverse().toString();
        return text.equals(obracene);
    }
}
