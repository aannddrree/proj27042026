package org.example;

import java.util.PriorityQueue;
import java.util.Collections;
public class Exemplo2 {
    public static void main(String[] args) {
        PriorityQueue<Integer> fila = new
                PriorityQueue<>(Collections.reverseOrder());
        fila.add(30);
        fila.add(10);
        fila.add(20);
        while (!fila.isEmpty()) {
            System.out.println(fila.poll());
        }
    }
}
