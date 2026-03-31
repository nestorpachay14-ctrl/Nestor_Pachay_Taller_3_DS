# Ejercicio 1

### 1. ¿Qué estructura de datos usaste?
 Se utilizó un ArrayList en Java.
Técnicamente, es una colección dinámica que permite almacenar elementos sin un tamaño fijo, a diferencia de los arrays tradicionales, podemos verlo como una libreta de compras: siempre puedes añadir más productos o quitar los que ya no necesitas. Es flexible, como la vida misma, donde nuestras necesidades cambian día a día.

### 2. ¿Cómo agregaste un nuevo producto?
este método inserta un nuevo elemento al final de la lista.
Humanitariamente, es como cuando recuerdas que olvidaste apuntar “Azúcar” en tu lista de compras y lo agregas para no quedarte sin él. Representa la capacidad de corregir y mejorar nuestra organización en cualquier momento.

### 3. ¿Cómo verificaste si un producto existe? 
este método devuelve true si el producto está en la lista y false si no lo está.
Humanitariamente, es como revisar tu lista antes de salir al supermercado: miras si “Leche” ya está apuntada para no comprar de más ni olvidar lo esencial. Es un acto de previsión y cuidado, que evita errores y asegura que cumplamos nuestras necesidades.

---

## Ejercicios 2 

### 1. ¿Cómo recorres la lista?
La lista notas se recorre utilizando un bucle for-each en Java. Este tipo de bucle es una estructura especializada que permite iterar sobre todos los elementos de un arreglo o colección sin necesidad de manejar índices manualmente. En cada iteración, la variable nota toma el valor de un elemento del arreglo notas.Esto significa que el bucle se ejecuta tantas veces como elementos tenga el arreglo, garantizando que cada nota sea procesada. El for-each es más seguro y legible que un for tradicional con índices, porque evita errores como desbordamientos de índice.
### 2. ¿Cómo calculas el promedio?
 Acumulación Se inicializa una variable suma en 0 y se van agregando todas las notas mediante el bucle for-each.
División Una vez obtenida la suma total, se divide entre el número de elementos del arreglo (notas.length). El operador (double) convierte la suma en un número decimal para evitar la división entera y conservar la precisión.Esto asegura que el resultado sea un valor con decimales, representando con exactitud el promedio.
### 3. ¿Qué tipo de dato devuelve la función?
La función calculateAverage devuelve un valor de tipo double. Este tipo de dato en Java es un número de punto flotante de 64 bits, capaz de representar valores con decimales. Se eligió double porque el promedio de notas no siempre es un número entero; por ejemplo, puede ser 86.6. Si se usara int, el resultado perdería precisión al truncar los decimales.

---

### Ejercicio 3

### 1. ¿Qué método usaste para eliminar objetos?
  En la implementación se utilizó el método remove(Object o) de la clase ArrayList. Este método recibe como parámetro el objeto a eliminar, busca la primera ocurrencia dentro de la lista y lo elimina si existe.
### 2. ¿Cómo verificas si el jugador tiene una poción?
 Para comprobar la existencia de un objeto específico, se emplea el método contains(Object o) de ArrayList. Este método retorna un valor booleano (true si el objeto está presente, false en caso contrario.
### 3. ¿Qué hace la función showInventory?
La función showInventory() es un método definido por el programador que recorre la lista inventory utilizando un bucle for.  Si la lista está vacía (inventory.isEmpty()), imprime un mensaje indicando que no hay elementos. Si contiene objetos, los imprime uno por uno junto con su índice, usando inventory.get(i). técnicamente, este método realiza una iteración secuencial sobre la estructura ArrayList y su complejidad es O(n), donde n es el número de elementos en el inventario.

---

### Ejercicio 4

### 1. ¿Cómo sumaste los precios? 
Los precios se sumaron utilizando un ciclo for que recorre cada elemento de la lista prices. En cada iteración, el valor del precio se acumula en una variable llamada total.
Esto asegura que todos los precios, uno por uno, se vayan agregando hasta obtener la suma final.
### 2. ¿Qué hace la función calculateTotal? 
a función calculateTotal tiene un papel muy claro dentro del programa:
Recibe como parámetro la lista de precios (prices). Procesa esa lista recorriendo todos los valores. Suma cada precio en una variable acumuladora.
Devuelve el resultado final de la suma. En otras palabras, esta función encapsula la lógica de calcular el total de la compra. Gracias a ella, el código es más ordenado y reutilizable, porque si en otro momento necesitas calcular el total de otra lista de precios, simplemente llamas a la función sin repetir el código.
### 3. ¿Qué tipo de dato devuelve?
  La función devuelve un dato de tipo double. Esto es importante porque los     precios suelen tener decimales (por ejemplo, $10.50 o $7.75). Si se usara un tipo entero (int), se perdería la parte decimal y el cálculo no sería correcto.

---

## Ejercicio 5

### 1. Cómo pedí el nombre al usuario:
El programa utiliza la clase  de la biblioteca estándar de Java, que permite leer datos desde la entrada estándar (el teclado). Se crea un objeto  asociado a  y luego se emplea el método  para capturar la cadena completa que el usuario escribe. De esta forma, el nombre ingresado se almacena en una variable tipo  para ser procesado posteriormente.
### 2. Cómo verifiqué si existe en la lista:
La verificación se realiza recorriendo el arreglo de estudiantes mediante un ciclo . En cada iteración, se compara el valor ingresado por el usuario con el elemento actual del arreglo utilizando el método , el cual permite comparar cadenas ignorando diferencias entre mayúsculas y minúsculas. Para controlar el resultado de la búsqueda, se emplea una variable booleana () que cambia a  en caso de encontrar coincidencia y detiene el ciclo con la instrucción .
### 3. Qué ocurre si no existe:
Al finalizar el ciclo, si la variable  permanece en , significa que el nombre no se encontró en la lista. En ese caso, el programa ejecuta la rama del  dentro de la estructura condicional , mostrando en consola el mensaje . Esto asegura que el usuario reciba una respuesta clara y precisa, incluso cuando el nombre buscado no está registrado en el arreglo.

git 