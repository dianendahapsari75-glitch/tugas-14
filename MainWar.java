public class MainWar {
    public static void main(String[] args) throws InterruptedException {
 
        // 1. Instansiasi SATU objek SistemTiket (stok = 10)
        SistemTiket sistemTiket = new SistemTiket();
 
        // 2. Instansiasi SATU objek BotCalo, masukkan sistemTiket yang sama
        BotCalo botCalo = new BotCalo(sistemTiket);
 
        // 3. Ciptakan 3 objek Thread dari BotCalo yang sama, beri nama berbeda
        Thread botA = new Thread(botCalo, "Bot A");
        Thread botB = new Thread(botCalo, "Bot B");
        Thread botC = new Thread(botCalo, "Bot C");
 
        System.out.println("=== SERVER TIKET DIBUKA! Stok awal: " + sistemTiket.getTiketTersedia() + " ===\n");
 
        // 4. Start ketiga thread secara berurutan
        botA.start();
        botB.start();
        botC.start();
 
        // Tunggu semua thread selesai sebelum mencetak hasil akhir
        botA.join();
        botB.join();
        botC.join();
 
        System.out.println("\n=== HASIL AKHIR: Sisa tiket = " + sistemTiket.getTiketTersedia() + " ===");
    }
}