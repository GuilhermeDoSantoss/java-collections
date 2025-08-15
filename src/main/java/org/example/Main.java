package org.example;

import java.util.*;

public class Main {
    public static void main(String[] args){

        // estrutura de dados -> map, set, list e queue

        // map - estrutura de chave/valor
        // set - não permite duplicadas {1,2,3,4,5}
        // list - lista ordenada com elementos duplicados {1,2,3,4,5,5,5}
        // queue - filas usadas para processamento em ordem

        Carro carro = new Carro("Sandero", "Cinza", 2015, "BFR2024");
        System.out.println(carro.ano());
        System.out.println(carro.modelo());
        System.out.println(carro.placa());
        // Os record são imutáveis, a partir quando o valor é declarado, ele não pode ser mudado!
        // os records são usados muitos no DTOs(data transfer objects) e POJOs(plain old java objects)
        //

        List<String> list = new ArrayList<>();
        list.add("Oi");
        list.add("Guilherme");
        list.add("Santos");

        System.out.println("List: " + list);

        Set<String> setStrings = new HashSet<>();
        setStrings.add("Oi");
        setStrings.add("Guilherme");
        setStrings.add("Guilherme");

        System.out.println("setStrings: " + setStrings.contains("Guilherme"));
        // essas estruturas são boas quando queremmos trabalhar com dados que não podem ser duplicados!


        Map<String, String> map = new HashMap<>();
        map.put("nome", "Guilherme");
        map.put("sobrenome", "dos Santos");

        System.out.println(map.get("sobrenome")); // se colocar outro nome no map, ele não da erro, apenas entra como "null"

        Queue<String> queue = new LinkedList<>();
        queue.add("Guilherme");
        queue.add("Mendonça");
        queue.add("Java");

        System.out.println("Queue: " + queue);
        System.out.println("Queue: " + queue.poll()); // o "poll" apaga a primeira queue
        System.out.println("Queue: " + queue.poll());
        System.out.println("Queue: " + queue);

        LinkedList<String> linked = new LinkedList<>();

    }
}