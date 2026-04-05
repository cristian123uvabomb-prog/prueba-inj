package org.example;

import io.vavr.Tuple;
import io.vavr.Tuple4;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.commons.lang3.tuple.Triple;

import java.util.Comparator;

public class Task {

    //String

    public String returninString(){
        return "Hello, World!";
    }

    // Number


    public Integer returningNumber(){
        return 42;
    }

    // Returning two params - Pair

    public Pair<String, Integer> returningTwoParams(){
        return Pair.of("Hello, World!", 42);
    }

    // Returning triple params - Pair

    public Triple<String, Integer, Boolean> returningTriple(){
        return Triple.of("Hello, World!", 42, true);
    }

    // Returning four params - Tuple4
    public Tuple4<String, Integer, Boolean, Character> returningTuple4 (){
        return Tuple.of("Hello, World!", 42, true, 'A');
    }


}
