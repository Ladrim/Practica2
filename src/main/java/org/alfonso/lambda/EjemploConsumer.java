package org.alfonso.lambda;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.function.Consumer;

public class EjemploConsumer
{
    /*

    input -> void (Consumer)                 accept
    input1, input2 -> void (Biconsumer)      accept
    input -> output (Function)               apply
    (input1,input2) -> output (Bifunction)   apply
    input -> boolean (Predicate)             test
    (input1,input2) -> boolean (Bipredicate) test
    nada -> output (Supplier)                get

    */

    public static void main(String[] args)
    {

        Consumer<String> consumer1 = string -> System.out.println(string);
        consumer1.accept("consumer1 test");


        Consumer<String> consumerOldWay = new Consumer<String>()
        {
            @Override
            public void accept(String string)
            {
                System.out.println(string);
            }
        };

        Consumer<Date> consumer2 = fecha ->
        {
            SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd");
            System.out.println(f.format(fecha));
        };
        consumer2.accept(new Date());


        Consumer<Date> consumer3 = fecha -> fechaConFormato(fecha);
        consumer3.accept(new Date());



        Consumer<String> consumer4 = System.out::println; //mensaje -> System.out.println(mensaje); Es lo mismo
        //consumer4.accept("consumer4 test");


        List<String> nombres = new ArrayList<>();
        nombres.add("andres");
        nombres.add("pepe");
        nombres.add("luz");
        nombres.add("paco");S
        nombres.forEach(consumer4);


    }

    public static void fechaConFormato (Date fecha)
    {
        SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd");
        System.out.println(f.format(fecha));
    }


    public static class ConsumerToConsole implements Consumer<String>
    {
        @Override
        public void accept(String s)
        {
            System.out.println(s);
        }
    }
}

