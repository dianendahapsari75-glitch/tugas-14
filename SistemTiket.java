public class SistemTiket {
 
    private int tiketTersedia = 10;
 
    public synchronized void beliTiket(int jumlah, String namaBot) {
        System.out.println(namaBot + " mencoba membeli " + jumlah + " tiket. Sisa saat ini: " + tiketTersedia);
 
        if (tiketTersedia >= jumlah) {
            try {
                // Simulasi loading / delay proses server
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
 
            tiketTersedia -= jumlah;
            System.out.println(">> BERHASIL! " + namaBot + " mendapatkan " + jumlah
                    + " tiket. Sisa tiket sekarang: " + tiketTersedia);
        } else {
            System.out.println(">> GAGAL! " + namaBot + " tidak bisa membeli " + jumlah
                    + " tiket. Sisa tiket hanya: " + tiketTersedia);
        }
    }
 
    public int getTiketTersedia() {
        return tiketTersedia;
    }
}
 