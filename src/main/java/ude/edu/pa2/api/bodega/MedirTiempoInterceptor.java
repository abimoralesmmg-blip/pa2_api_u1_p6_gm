package ude.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

//vinculando con la declaracion
@MedirTiempo
@Interceptor
@Priority(2)
public class MedirTiempoInterceptor {
    // programamos el interceptor

    //2. dice al metodo q se va a ejecutar al rededor de la ejecucion de un metodo
    @AroundInvoke
    // 1.metodo con la firma return object, argumento Invocation y una exception
    public Object medir(InvocationContext context) throws Exception{

        System.out.println("--SE EJECUTO ANTES DEL METODO---");
        System.out.println("Metodo interceptado: "+ context.getMethod().getName());

        long inicio = System.currentTimeMillis();

        // el interceptor puede hacer q se ejecute el metodo 
        // inicia la ejecucion del metodo, si no se lo llama nunca se ejecuta el metodo (espera hasta q termina el metodo original)
        Object resultado = context.proceed();
        // pasa a la linea 23, una vez q se termine de ejecutar el metodo de negocio

        long fin = System.currentTimeMillis();

        long tiempoTranscurrido = fin - inicio;
        System.out.println("Tiempo transcurrido: "+ tiempoTranscurrido);
        return resultado;

    }


}
