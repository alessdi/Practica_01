Programación Concurrente: Exclusión Mutua con Semáforos y Monitores
Por: Alessandro Novelo

Este repositorio contiene un análisis y una implementación de mecanismos de exclusión mutua en Java, enfocándose en el uso de semáforos y monitores para resolver problemas de concurrencia y evitar condiciones de carrera.

1. Introducción al Problema de la Condición de Carrera
Una condición de carrera (race condition) es un error que ocurre en sistemas concurrentes cuando el resultado de una operación depende del orden o del tiempo en que se ejecutan múltiples hilos o procesos. Surge específicamente cuando dos o más hilos intentan acceder y manipular un recurso compartido (como una variable, un archivo o una base de datos) de manera simultánea, y al menos una de esas manipulaciones es una operación de escritura.

El problema fundamental es que las operaciones que parecen atómicas en el código fuente (por ejemplo, contador++) en realidad se descomponen en múltiples instrucciones a nivel de máquina (leer el valor, incrementarlo y escribir el nuevo valor). Si un hilo es interrumpido por el planificador del sistema operativo después de leer el valor, pero antes de escribir el nuevo, otro hilo puede leer el mismo valor original. Cuando ambos hilos completan sus operaciones, el resultado final será incorrecto, ya que la actualización de uno de ellos se habrá perdido.

Por ejemplo, si dos hilos intentan incrementar un contador que vale 5, ambos podrían leer el 5, calcular 6, y escribir 6. El resultado final sería 6, en lugar del esperado 7. El resultado se vuelve impredecible y depende de la "carrera" entre los hilos para completar sus secuencias de instrucciones. Prevenir estas situaciones es uno de los desafíos más importantes en la programación concurrente, y para ello se utilizan mecanismos de exclusión mutua.

2. Explicación de Semáforos y Monitores
Para garantizar la integridad de los datos en entornos concurrentes, se utilizan mecanismos de sincronización que aseguran la exclusión mutua, es decir, que solo un hilo a la vez pueda acceder a la sección crítica del código donde se manipula el recurso compartido.

Semáforos

Un semáforo es una variable entera protegida que actúa como un contador y es uno de los mecanismos de sincronización más antiguos. Se utiliza para controlar el acceso a un conjunto de recursos compartidos. Su funcionamiento se basa en dos operaciones atómicas principales:

wait() o acquire(): Esta operación decrementa el valor del semáforo. Si el valor resultante es negativo, el hilo que la ejecuta se bloquea y se pone en una cola de espera. Si el valor es mayor o igual a cero, el hilo continúa su ejecución.

signal() o release(): Incrementa el valor del semáforo. Si hay hilos bloqueados en la cola de espera, uno de ellos es despertado para que pueda intentar acceder al recurso nuevamente.

Un semáforo inicializado en 1 se denomina semáforo binario o mutex, y se usa para garantizar exclusión mutua simple (solo un hilo a la vez). Si se inicializa con un valor N > 1, se llama semáforo contador, permitiendo que hasta N hilos accedan al recurso simultáneamente.

Monitores

Un monitor es una construcción de más alto nivel de abstracción que un semáforo. Es un objeto o módulo diseñado para ser utilizado de forma segura por múltiples hilos. Un monitor encapsula tanto los datos compartidos (recursos) como los procedimientos que operan sobre esos datos, garantizando implícitamente la exclusión mutua.

Las características principales de un monitor son:

Encapsulación: Los datos compartidos son privados dentro del monitor y solo se pueden acceder a través de sus métodos públicos.

Exclusión Mutua Implícita: Solo un hilo puede estar ejecutando activamente uno de los métodos del monitor en un momento dado. Si un hilo intenta llamar a un método del monitor mientras otro ya está dentro, el segundo hilo se bloqueará hasta que el primero salga.

Variables de Condición: Los monitores incluyen variables de condición que permiten a los hilos esperar (wait()) por una condición específica dentro del monitor y ser notificados (notify() o notifyAll()) por otro hilo cuando la condición se cumple.

En Java, cualquier objeto puede actuar como un monitor utilizando la palabra clave synchronized en sus métodos o en bloques de código.

3. Código Fuente Completo del Programa
A continuación se presentan dos ejemplos en Java que demuestran el uso de semáforos y monitores para gestionar el acceso concurrente a un recurso.

Ejemplo con Semáforo

Este programa simula el acceso a un número limitado de "puestos de atención" (recursos). Varios "usuarios" (hilos) intentan acceder a ellos.

Capturas cuando fue ejecutado:

### Salida Esperada del Semáforo
![Ejecución del programa de semáforo](ejemplo1.jpeg)

### Salida Esperada del Monitor
![Ejecución del programa de monitor](ejemplo2.jpeg)


## 5. Conclusiones

La programación concurrente es esencial en el desarrollo de software moderno para aprovechar al máximo el hardware con múltiples núcleos, pero introduce desafíos significativos como las condiciones de carrera, que pueden corromper datos y generar resultados impredecibles.

El estudio y la aplicación de mecanismos de exclusión mutua como los *semáforos* y los *monitores* son fundamentales para mitigar estos riesgos. Los semáforos ofrecen un control de bajo nivel, ideal para gestionar el acceso a un pool de recursos finitos. Por otro lado, los monitores, implementados en Java a través de ⁠ synchronized ⁠, proporcionan un enfoque de más alto nivel y orientado a objetos, encapsulando el estado compartido y su comportamiento de forma segura, lo que reduce la complejidad y la probabilidad de errores.

Comprender y saber cuándo utilizar cada uno de estos mecanismos es crucial para cualquier desarrollador de sistemas concurrentes. Permiten construir aplicaciones robustas, eficientes y correctas, garantizando la integridad de los datos y la estabilidad del sistema, desde sistemas operativos y bases de datos hasta aplicaciones web de alto rendimiento.


