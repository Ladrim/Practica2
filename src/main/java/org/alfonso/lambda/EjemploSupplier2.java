package org.alfonso.lambda;

import org.alfonso.lambda.ejemplobiconsumer2.Usuario;

import java.util.function.Supplier;

public class EjemploSupplier2
        //nada -> output (Supplier) get
{
    Supplier<Usuario> creaUsuario = Usuario::new; //()-> new Usuario() //Es lo mismo

    Usuario usuario = creaUsuario.get();

}
