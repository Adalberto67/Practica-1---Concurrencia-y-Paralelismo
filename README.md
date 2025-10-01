# **Reporte - Adalberto Enai Pech Us**

## **Introducción al problema de la condición de carrera**
Una condición de carrera ocurre cuando dos o más hilos (threads) acceden al mismo recurso compartido al mismo tiempo y al menos uno lo modifica sin coordinación. Esto provoca resultados impredecibles: el programa puede funcionar bien una vez y fallar en otra, aunque la entrada sea la misma.<br>
El ejemplo típico es un contador compartido. La operación x = x + 1 parece simple, pero en realidad implica tres pasos: leer, sumar y escribir. Si dos hilos leen el mismo valor antes de que alguno lo actualice, uno de los incrementos se pierde. Al final, el contador muestra un número menor al esperado.<br>
Este tipo de errores es peligroso porque no siempre se repiten de la misma manera. A veces el programa parece correcto y otras veces no, lo que complica mucho su detección y corrección. El problema se hace más grave en sistemas con múltiples núcleos, donde las operaciones sí ocurren en paralelo y el orden de acceso a memoria cambia constantemente.<br>
Para evitar estas situaciones se utilizan mecanismos de sincronización, que garantizan que sólo un hilo pueda entrar a la sección crítica (el fragmento de código que accede al recurso) en un momento dado. Este principio se conoce como exclusión mutua.<br>
Existen varias herramientas para lograrlo: los semáforos, los monitores o los locks. Todas buscan que operaciones que deberían ser atómicas (por ejemplo, “incrementar un contador”) se realicen de principio a fin sin interferencia de otros hilos.<br>
En esta práctica se estudiará cómo usar semáforos y monitores en Java para resolver el problema de la condición de carrera. Con ellos se puede asegurar que los programas concurrentes produzcan resultados correctos y consistentes, eliminando los efectos del acceso desordenado a recursos compartidos.

## **Semáforos y Monitores**
Un semáforo es una variable entera que se maneja con operaciones atómicas, es decir, que no pueden interrumpirse. En Java se usan los métodos acquire() (para pedir acceso) y release() (para liberar). Un semáforo binario sólo puede tener valor 0 o 1, por lo que se usa como un candado: si un hilo entra a la sección crítica y el semáforo está en 1, lo cambia a 0 y entra; si ya está en 0, el hilo debe esperar hasta que otro lo libere. Por otro lado, un semáforo contable permite que varios hilos pasen a la vez, hasta un número máximo definido. La principal ventaja de los semáforos es su flexibilidad: además de servir para exclusión mutua, también se usan para coordinar el orden en que ocurren ciertas acciones, como en el clásico problema productor–consumidor. En Java, la clase Semaphore incluso ofrece una versión “justa” que garantiza turnos más equitativos entre hilos, aunque con un ligero costo en rendimiento.<br>
Un monitor, en cambio, es una construcción que agrupa datos compartidos y los métodos que los manipulan, asegurando que solo un hilo pueda ejecutarlos al mismo tiempo. En Java, el concepto de monitor está integrado en la palabra clave synchronized. Cuando un método o bloque está marcado como synchronized, el lenguaje aplica automáticamente un candado intrínseco (lock) al objeto, impidiendo que dos hilos lo usen a la vez. Además, los monitores permiten usar condiciones de espera (wait(), notify(), notifyAll()) para que los hilos se suspendan y se despierten bajo ciertas reglas, ofreciendo un control más ordenado y legible.<br>
Entonces podemos decir que:<br>
- Si lo que necesitas es un candado sencillo, synchronized (monitor) es lo más directo.<br>
- Si lo que buscas es contar permisos o imponer límites de concurrencia, un semáforo es más útil.<br>

Ambos mecanismos pueden resolver el problema de la condición de carrera, ya que garantizan que las operaciones críticas se hagan de forma atómica y sin interferencias. En esta práctica se veremos los dos casos aplicados a un contador compartido, mostrando cómo el resultado pasa de ser incorrecto a exacto gracias al uso de estas técnicas.

## **Resultados**
Sin Exclusión Mutua (para mostrar la condición de carrera)<br>
<img width="709" height="274" alt="SinExclusionMutua" src="https://github.com/user-attachments/assets/0f622b19-8f2b-4dce-ac5d-5945b01e93a8" /><br>
Exclusión Mutua con Semáforo<br>
<img width="635" height="172" alt="Semaforo" src="https://github.com/user-attachments/assets/60a62d17-91bc-4fa2-b920-39df26401bf9" /><br>
Exclusión Mutua con Monitor <br>
<img width="559" height="136" alt="Monitor" src="https://github.com/user-attachments/assets/a191bbdd-6de6-49f5-9605-2b74b2fa42c6" /><br>
- Con semáforo o monitor el Valor OBTENIDO debe ser exactamente igual al Valor ESPERADO.<br>
- Sin exclusión mutua, el Valor OBTENIDO suele ser menor (y variará entre ejecuciones).

## **Conclusiones**
Las condiciones de carrera aparecen porque varias operaciones sobre un recurso compartido no se ejecutan de manera atómica, es decir, como una sola acción indivisible. Para resolver este problema es necesario aplicar exclusión mutua, de forma que sólo un hilo pueda entrar a la sección crítica a la vez.<br>
En Java, dos mecanismos muy usados son los semáforos (Semaphore) y los monitores (synchronized). Ambos logran el mismo objetivo: evitar que los hilos interfieran entre sí y garantizar resultados correctos y repetibles. <br>
En la realización de esta práctica se pudo comprobar que, al usar semáforos o monitores, el valor final del contador coincide con el esperado, mientras que sin protección aparecen resultados inconsistentes. Esto demuestra en la práctica cómo la concurrencia sin control lleva a errores, y cómo las técnicas de sincronización corrigen el problema.<br>
La enseñanza principal es que en la programación concurrente no basta con que el código “funcione la mayoría de las veces”: es necesario garantizar que siempre produzca resultados correctos. Aplicar mecanismos como semáforos y monitores no solo mejora la confiabilidad del software, sino que también facilita su mantenimiento y depuración en sistemas cada vez más complejos y en entornos con múltiples procesadores.<br<
En conclusión, esta práctica permitió entender de manera clara la importancia de la exclusión mutua y cómo las herramientas que ofrece Java ayudan a enfrentar uno de los problemas más comunes de la programación concurrente: las condiciones de carrera.

