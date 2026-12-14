1. ¿Qué ventajas proporciona la herencia multinivel?
La herencia multinivel reutiliza atributos y comportamiento de Animal y de categorías intermedias
2. ¿Por qué las capacidades son interfaces?
Las interfaces representan capacidades independientes de la jerarquía; una especie puede implementar varias
3. ¿Qué diferencia existe entre extends e implements?
extends hereda de una clase implements establece un contrato de interfaz
4. ¿Por qué un animal puede pertenecer a varias colecciones?
Un animal puede tener varias capacidades y estar referenciado en cada colección correspondiente
5. ¿Qué ventaja proporciona el retorno covariante?
El retorno covariante permite devolver el tipo concreto de la copia sin casting adicional
6. ¿Por qué usar instanceof antes de un casting?
instanceof verifica compatibilidad antes del casting y evita ClassCastException
7. ¿Qué ventajas ofrece HashMap frente a ArrayList al buscar por ID?
HashMap permite buscar por ID en tiempo promedio constante ArrayList requiere recorrer elementos
8. ¿Cómo incorporar una nueva especie sin modificar las clases existentes?
Crear una subclase de la categoría apropiada, implementar sus capacidades y copia registrar su opción en la fábrica del menú no es necesario cambiar las clases de animales existentes
