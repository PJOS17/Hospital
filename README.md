Pablo Orantes 25563

Instrucciones para correr el Sistema de Colas con Prioridad del Hospital

1. Abrir la terminal o consola de comandos (Command Prompt).

2. Asegurarse de estar en la carpeta principal del proyecto.
   
3. Para COMPILAR todo el código (esto creará los archivos ejecutables), ejécuta el siguiente comando:
   javac -source 1.8 -target 1.8 src/main/java/urgency/*.java src/test/java/urgency/VectorHeapTest.java

   Nota: Si te sale un mensaje de "warning: [options] bootstrap class path not set...", puedes ignorarlo totalmente. Es una indicación inofensiva de compatibilidad.

4. Para EJECUTAR el programa principal que utiliza nuestra implementación (VectorHeap), corre este comando:
   java -cp src/main/java urgency.Main

5. Para EJECUTAR la segunda versión del programa, la que utiliza la cola de Java (Java Collection Framework), corre este comando:
   java -cp src/main/java urgency.MainJCF

6. (Opcional) Para EJECUTAR las Pruebas Unitarias y verificar que todo funcione internamente, corre:
   java -cp src/main/java;src/test/java urgency.VectorHeapTest

