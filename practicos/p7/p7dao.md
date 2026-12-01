# Practico 7 - Conexion DAO

El objetivo es realizr un programa que implemente los patrones de diseño

* DAO
* Abstract Factory
* Singleton

Y muestra en la pantalla una tabla con los datos principales:

Persona
* Id
* Ci
* FechaNacimiento
* Correo
* NombreCompleto
* Altura
* Genero (Masculino: true, Femenino: false)

La pantalla muestra la lista de personas, si no hay personas dice lista vacía.

La pantalla muestra un campo de texto para buscar. Solo uno. Cuando hacemos clic en el 
boton Buscar, entonces el sistema filtra la lista de personas haciendo una llamada DAO.
La búsqueda es por Ci, Correo, NombreCompleto

La pantalla muestra solamente los primeros N elementos de la tabla. Tiene los botones 
para paginación y cada interacción llama a un método DAO.

Debe mostrar la pantalla cuanttos elementos hay en total en todo momento.

