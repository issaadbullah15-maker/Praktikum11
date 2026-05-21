import java.util.*;

public class Searching {

    public static void main(String[] args) {

        List<Player> timA = new ArrayList<>();
        List<Player> timB = new ArrayList<>();

        timA.add(new Player(168, 50, "A"));
        timA.add(new Player(170, 60, "A"));
        timA.add(new Player(165, 56, "A"));
        timA.add(new Player(168, 55, "A"));
        timA.add(new Player(172, 60, "A"));
        timA.add(new Player(170, 70, "A"));
        timA.add(new Player(169, 66, "A"));
        timA.add(new Player(165, 56, "A"));
        timA.add(new Player(171, 72, "A"));
        timA.add(new Player(166, 56, "A"));

        timB.add(new Player(170, 66, "B"));
        timB.add(new Player(167, 60, "B"));
        timB.add(new Player(165, 59, "B"));
        timB.add(new Player(166, 58, "B"));
        timB.add(new Player(168, 58, "B"));
        timB.add(new Player(175, 71, "B"));
        timB.add(new Player(172, 68, "B"));
        timB.add(new Player(171, 68, "B"));
        timB.add(new Player(168, 65, "B"));
        timB.add(new Player(169, 60, "B"));

        timA.sort(Comparator.comparingInt(p -> p.tinggi));
        timB.sort(Comparator.comparingInt(p -> p.tinggi));

        System.out.println("\n-------------------------------------");
        System.out.println("Nama : Radya Hukma Shabiyyaa Harbani");
        System.out.println("NIM : 255150707111004");
        System.out.println("Kelas : Teknologi Informasi - A");
        System.out.println("-------------------------------------\n");

        int count168 = 0;
        int count160 = 0;

        for (Player p : timB) {
            if (p.tinggi == 168) {
                count168++;
            }
            if (p.tinggi == 160) {
                count160++;
            }
        }

        System.out.println("=== HASIL PENCARIAN TIM B ===");
        System.out.println("Jumlah pemain tinggi 168 cm: " + count168);
        System.out.println("Jumlah pemain tinggi 160 cm: " + count160);

        int count56 = 0;
        int count53 = 0;

        for (Player p : timA) {
            if (p.berat == 56) {
                count56++;
            }
            if (p.berat == 53) {
                count53++;
            }
        }

        System.out.println("=== HASIL PENCARIAN TIM A ===");
        System.out.println("Jumlah pemain berat 56 kg: " + count56);
        System.out.println("Jumlah pemain berat 53 kg: " + count53);

        int target = 170;

        System.out.println("=== TIM A ===");
        binarySearch(timA, target);

        System.out.println("\n=== TIM B ===");
        binarySearch(timB, target);

        boolean foundSame = false;

        for (Player a : timA) {
            for (Player b : timB) {

                if (a.tinggi == b.tinggi || a.berat == b.berat) {
                    System.out.println("Ditemukan kesamaan:");
                    System.out.println("Tim A -> Tinggi: " + a.tinggi + ", Berat: " + a.berat);
                    System.out.println("Tim B -> Tinggi: " + b.tinggi + ", Berat: " + b.berat);
                    System.out.println("------------------------");
                    foundSame = true;
                }
            }
        }

        if (!foundSame) {
            System.out.println("Tidak ada pemain Tim A yang memiliki tinggi atau berat sama dengan Tim B");
        }
    }

    static void binarySearch(List<Player> list, int target) {

        int left = 0;
        int right = list.size() - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            if (list.get(mid).tinggi == target) {
                System.out.println("Ditemukan -> Tinggi: " +
                        list.get(mid).tinggi +
                        " | Berat: " + list.get(mid).berat +
                        " | Tim: " + list.get(mid).tim);
                return;
            }

            if (list.get(mid).tinggi < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        System.out.println("Data tidak ditemukan");
    }
}