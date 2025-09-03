package org.alfonso.lambda.ejemplosupplier3;

import java.util.*;

public class TreeSetLinkedList<K, V>
        //nada -> output (Supplier) get
{
    private Map<K, List<V>> map = new TreeMap<>();

    public void add(K key, V value)
    {
        List<V> list = map.get(key);

        if (list != null)
        {
            list.add(value);
        }
        else
        {
            list = new LinkedList<>();
            list.add(value);
            map.put(key, list);
        }
    }
}
