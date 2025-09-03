package org.alfonso.lambda.ejemplosupplier3;

import java.util.*;
import java.util.function.Supplier;

public class Main
        //nada -> output (Supplier) get
{
    public static void main(String[] args)
    {
        Supplier<Map<String, List<String>>> mapSupplier = () -> new TreeMap<>();
        Supplier<List<String>> listSupplier = () -> new LinkedList<>();

        MapList<String, String>mapList = new MapList<>(mapSupplier, listSupplier);

        MapList<String, Integer>mapList2 = new MapList<>(HashMap::new, ArrayList::new);
    }
}
