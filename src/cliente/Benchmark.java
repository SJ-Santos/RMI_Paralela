package cliente;

import java.io.FileWriter;
import java.io.IOException;

public class Benchmark {

    public static void main(String[] args) throws Exception {

        int repeticoes = 1000;
        long seed = 42;

        var rand = new java.util.Random(seed);
        Cliente cliente = new Cliente();           // instância criada
        var op = cliente.conectar();               // chamada correta

        FileWriter fw = new FileWriter("logs/resultado.csv", true);
        fw.write("repeticao,tempo_ms\n");

        for (int i = 0; i < repeticoes; i++) {
            int a = rand.nextInt(1000);
            int b = rand.nextInt(1000);

            long t1 = System.nanoTime();
            op.soma(a, b);
            long t2 = System.nanoTime();
            System.out.println(op.soma(a, b));
            double ms = (t2 - t1) / 1_000_000.0;
            fw.write(i + "," + ms + "\n");
        }

        fw.close();
        System.out.println("Benchmark finalizado.");
    }
}
