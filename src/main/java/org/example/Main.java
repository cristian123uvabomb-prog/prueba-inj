package org.example;


import io.vavr.Tuple4;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.commons.lang3.tuple.Triple;

public class Main {
    public static void main(String[] args) {

        Task task = new Task();

        Tuple4 params = task.returningTuple4();
        System.out.println("Param1: " + params._1());
        System.out.println("Param2: " + params._2());
        System.out.println("Param3: " + params._3());
        System.out.println("Param4: " + params._4());
//
//        Triple<String, Integer, Boolean> params = task.returningTriple();
//        System.out.println("Param1: " + params.getLeft());
//        System.out.println("Param2: " + params.getMiddle());
//        System.out.println("Param3: " + params.getRight());



        //System.out.printf(task.returningNumber().toString());

//        Pair<String, Integer> params = task.returningTwoParams();
//        System.out.println("String: " + params.getLeft());
//        System.out.println("Number: " + params.getRight());


    }
}