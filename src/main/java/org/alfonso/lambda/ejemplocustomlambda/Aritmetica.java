package org.alfonso.lambda.ejemplocustomlambda;

@FunctionalInterface
public interface Aritmetica<T>
{
    public T operacion(T a, T b);
}
