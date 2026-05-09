import java.util.LinkedList;
import java.util.Arrays;

public class TugasPraktik1 {
    public static void main(String[] args) {
        
        float StrukturBaris = 10.5f; 

        String SusunanKataBaru = "Pemrograman Struktur Data Java";

        int[] DelapanAngka = {10, 12, 18, 23, 33, 58, 67, 82};

        String[][] DuaAngka = {
            {"2", "4", "6"},
            {"8", "10", "12"},
            {"14", "16", "18"}
        };

        LinkedList<Integer> UrutanListAngka = new LinkedList<>();
        UrutanListAngka.add(15);
        UrutanListAngka.add(28);
        UrutanListAngka.add(33);
        UrutanListAngka.add(47);
        UrutanListAngka.add(59);

        System.out.println("=== OUTPUT TUGAS PRAKTIK 1 ===");
        System.out.println("Nilai StrukturBaris (float): " + StrukturBaris); 
        System.out.println("Nilai SusunanKataBaru: " + SusunanKataBaru);
        System.out.println("Nilai DelapanAngka: " + Arrays.toString(DelapanAngka));
        System.out.println("Nilai DuaAngka: " + Arrays.deepToString(DuaAngka));
        System.out.println("Nilai UrutanListAngka: " + UrutanListAngka);
    }
}