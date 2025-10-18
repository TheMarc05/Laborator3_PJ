package Lab3;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void problema1() throws IOException {
        List<Parabola> parabole = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader("src/Lab3/in.txt"));

        String linie;

        while ((linie = br.readLine()) != null) {
            linie = linie.trim();
            if (!linie.isEmpty()) {
                String[] coeficienti = linie.split(" ");

                if (coeficienti.length == 3) {
                    int a = Integer.parseInt(coeficienti[0]);
                    int b = Integer.parseInt(coeficienti[1]);
                    int c = Integer.parseInt(coeficienti[2]);

                    Parabola p = new Parabola(a, b, c);
                    parabole.add(p);
                }
            }
        }

        for (int i = 0; i < parabole.size(); i++) {
            Parabola p = parabole.get(i);
            Punct varf = p.calculeazaVarf();

            System.out.println("Parabola " + p);
            System.out.println("Varful Parabolei " + (i + 1) + " " + varf);
        }

        for (int i = 0; i < parabole.size() - 1; i++) {
            for (int j = i + 1; j < parabole.size(); j++) {
                Parabola p1 = parabole.get(i);
                Parabola p2 = parabole.get(j);

                Punct mijloc = Parabola.mijlocSegment2(p1, p2);
                double lungimeSeg = Parabola.lungimeSegment2(p1, p2);

                System.out.println("Parabola " + p1 + " si " + p2 + " au mijlocul seg ce uneste varfurile " + mijloc + " si lungimea segmentului ce uneste varfurile " + lungimeSeg);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        int optiune;

        System.out.print("Alege optiune: ");
        Scanner sc = new Scanner(System.in);
        optiune = sc.nextInt();

        switch (optiune) {
            case 1:
                problema1();
                break;
            default:
                System.out.println("Optiune invalide");
                break;
        }
    }
}