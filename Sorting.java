import java.util.*;

class Player {
    int tinggi;
    int berat;
    String tim;

    Player(int tinggi, int berat, String tim) {
        this.tinggi = tinggi;
        this.berat = berat;
        this.tim = tim;
    }
}

public class Sorting {
    public static void main(String[] args) {

        List<Player> players = new ArrayList<>();

        players.add(new Player(168, 50, "A"));
        players.add(new Player(170, 60, "A"));
        players.add(new Player(165, 56, "A"));
        players.add(new Player(168, 55, "A"));
        players.add(new Player(172, 60, "A"));
        players.add(new Player(170, 70, "A"));
        players.add(new Player(169, 66, "A"));
        players.add(new Player(165, 56, "A"));
        players.add(new Player(171, 72, "A"));
        players.add(new Player(166, 56, "A"));

        players.add(new Player(170, 66, "B"));
        players.add(new Player(167, 60, "B"));
        players.add(new Player(165, 59, "B"));
        players.add(new Player(166, 58, "B"));
        players.add(new Player(168, 58, "B"));
        players.add(new Player(175, 71, "B"));
        players.add(new Player(172, 68, "B"));
        players.add(new Player(171, 68, "B"));
        players.add(new Player(168, 65, "B"));
        players.add(new Player(169, 60, "B"));

        Collections.sort(players, (a, b) -> a.tinggi - b.tinggi);

        System.out.println("\n-------------------------------------");
        System.out.println("Nama : Radya Hukma Shabiyyaa Harbani");
        System.out.println("NIM : 255150707111004");
        System.out.println("Kelas : Teknologi Informasi - A");
        System.out.println("-------------------------------------\n");

        System.out.println("=== Ascending (Tinggi) ===");
        for (Player p : players) {
            System.out.println("Tim " + p.tim + " | Tinggi: " + p.tinggi + " | Berat: " +
                    p.berat);
        }

        Collections.sort(players, (a, b) -> b.tinggi - a.tinggi);

        System.out.println("\n=== Descending (Tinggi) ===");
        for (Player p : players) {
            System.out.println("Tim " + p.tim + " | Tinggi: " + p.tinggi + " | Berat: " +
                    p.berat);
        }

        int maxTinggiA = Integer.MIN_VALUE;
        int minTinggiA = Integer.MAX_VALUE;
        int maxBeratA = Integer.MIN_VALUE;
        int minBeratA = Integer.MAX_VALUE;

        int maxTinggiB = Integer.MIN_VALUE;
        int minTinggiB = Integer.MAX_VALUE;
        int maxBeratB = Integer.MIN_VALUE;
        int minBeratB = Integer.MAX_VALUE;

        for (Player p : players) {
            if (p.tim.equals("A")) {

                if (p.tinggi > maxTinggiA)
                    maxTinggiA = p.tinggi;
                if (p.tinggi < minTinggiA)
                    minTinggiA = p.tinggi;

                if (p.berat > maxBeratA)
                    maxBeratA = p.berat;
                if (p.berat < minBeratA)
                    minBeratA = p.berat;

            } else if (p.tim.equals("B")) {

                if (p.tinggi > maxTinggiB)
                    maxTinggiB = p.tinggi;
                if (p.tinggi < minTinggiB)
                    minTinggiB = p.tinggi;

                if (p.berat > maxBeratB)
                    maxBeratB = p.berat;
                if (p.berat < minBeratB)
                    minBeratB = p.berat;
            }

        }

        System.out.println("TIM A");
        System.out.println("Tinggi Max : " + maxTinggiA);
        System.out.println("Tinggi Min : " + minTinggiA);
        System.out.println("Berat Max : " + maxBeratA);
        System.out.println("Berat Min : " + minBeratA);

        System.out.println("\nTIM B");
        System.out.println("Tinggi Max : " + maxTinggiB);
        System.out.println("Tinggi Min : " + minTinggiB);
        System.out.println("Berat Max : " + maxBeratB);
        System.out.println("Berat Min : " + minBeratB);

        List<Player> teamC = new ArrayList<>();

        for (Player p : players) {
            if (p.tim.equals("B")) {
                teamC.add(new Player(p.tinggi, p.berat, "C"));
            }
        }

        System.out.println("=== TIM C (HASIL COPY DARI TIM B) ===");
        for (Player p : teamC) {
            System.out.println("Tim " + p.tim + " | Tinggi: " + p.tinggi + " | Berat: " + p.berat);
        }
    }
}