package urgency;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.PriorityQueue;

public class MainJCF {
    public static void main(String[] args) {
        PriorityQueue<Paciente> queue = new PriorityQueue<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader("pacientes.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    Paciente p = new Paciente(parts[0].trim(), parts[1].trim(), parts[2].trim());
                    queue.add(p);
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }
        
        System.out.println("Orden de atencion (Java Collection Framework):");
        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
    }
}
