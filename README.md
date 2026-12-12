# Segundo-Lote
Segundo lote de ejercicios de leetcode (easy)

Ejercicio 70: Para este ejercicio se crea el método recursivo "climb()" que recibe la variable "restantes", si "restantes == 0" regresa 1 y si "restantes &lt; 0" regresa 0, de lo contrario regresa la suma de las llamadas recursivas "climb(restantes - 1) + climb(restantes - 2)" para sacar el total de formas de subir los escalones.

Ejercicio 83: Para este ejercicio se crea un nodo auxiliar "actual" que empieza en "head", se recorre la lista con un ciclo while mientras "actual" y "actual.next" no sean null, si el valor de "actual" es igual al de "actual.next" se elimina el duplicado haciendo "actual.next = actual.next.next", y si no son iguales se avanza al siguiente nodo.

Ejercicio 88: Para este ejercicio se declaran las variables i = m - 1, j = n - 1 y k = m + n - 1 para recorrer "nums1" y "nums2" desde el final, mientras "i" y "j" sean mayores o iguales a 0 se compara si nums1[i] es mayor que nums2[j] y el numero mas grande se guarda en "nums1" en la posicion "k" decrementando los indices, despues se usa otro ciclo while para copiar los elementos restantes de "nums2" en "nums1" mientras "j" sea mayor o igual a 0.

Ejercicio 100: Para este ejercicio se crea el método "isSameTree" que compara los nodos "p" y "q", si ambos son null regresa true, si uno es null o sus valores son diferentes regresa false, y al final comprueba con recursividad si las ramas izquierdas y derechas de ambos árboles son iguales.

Ejercicio 112: Para este ejercicio se usa el método "hasPathSum" que recibe "root" y "targetSum", si "root" es null regresa false, si es un nodo hoja revisa si su valor es igual a "targetSum", y si no es hoja vuelve a llamar al método para la izquierda y la derecha restándole el valor del nodo actual a "targetSum".

Ejercicio 118: Para este ejercicio se crea una lista de listas "resultado" y se recorre con un ciclo for desde "i = 0" hasta "numRows", en cada iteracion se crea la lista "fila" y con un ciclo en "j" de 0 a "i" se agregan unos a las orillas cuando "j == 0" o "j == i", para los elementos del centro se suman los dos valores superiores con "resultado.get(i - 1).get(j - 1) + resultado.get(i - 1).get(j)" y se agregan a "fila", al terminar el ciclo se guarda "fila" en "resultado" y se regresa la lista completa.

Ejercicio 119: Para este ejercicio se crea la lista de listas "resultado" y se recorre con un for de "i = 0" hasta "rowIndex" construyendo la lista "fila", si "j == 0" o "j == i" se agrega 1 a "fila" y si es una posicion interna se suman los valores de la fila anterior "i - 1", al terminar de armar las filas en "resultado" se devuelve unicamente la fila pedida con "resultado.get(rowIndex)".

Ejercicio 125: Para este ejercicio se pasa la cadena "s" a minúsculas, se le quitan los acentos con "Normalizer" y reemplazos, y se guardan solo los caracteres alfanuméricos en un StringBuilder "limpio", después se recorre la cadena limpia para comparar si el carácter del inicio es igual al del final comprobando si es palíndromo y se regresa el booleano, se agrego la biblioteca Normalizer para utilizar NFD que separa las letras con acento en 2 (la letra y el simbolo de acento) y para eliminar todos los simbolos.

*Ejercicio 141: Para este ejercicio se crea un "HashSet" para guardar los nodos recorridos de la lista "head", en un ciclo while se van agregando los nodos al "Set", si un nodo ya existía dentro del "Set" regresa true porque hay un ciclo, y si llega a null se sale del ciclo y regresa false.

Ejercicio 168: Para este ejercicio se crea un StringBuilder "resultado", mientras "columnNumber" sea mayor a 0 se le resta 1, se saca el residuo con módulo 26 para ver la letra sumando "A" + residuo, se agrega a "resultado" y se divide "columnNumber" entre 26, al final se regresa la cadena invertida con "reverse().toString".
