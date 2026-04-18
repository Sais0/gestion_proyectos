Informe de Desarrollo - Sistema de Gestión de Proyectos

Estudiante: Santiago Andres Babativa Castro

1\. Herramientas, Credenciales y Cómo correr el proyecto

Para este proyecto utilicé las siguientes versiones exactas:

•	Java: JDK 21.0.10

•	IDE: Apache NetBeans 24

•	Servidor: Apache Tomcat 11.0.18

•	Base de Datos: MySQL (usando XAMPP)

Credenciales de MySQL:

•	Nombre de la base de datos: gestion\_proyectos

•	Usuario: root

•	Contraseña: (Vacía / Sin contraseña)

Pasos para desplegar el proyecto:

1\.	Primero, hay que encender el módulo de MySQL en XAMPP.

2\.	Ir a phpMyAdmin y crear una base de datos vacía que se llame gestion\_proyectos. (No hay que crear las tablas, el código de Java las crea solas).

3\.	Abrir la carpeta del proyecto en NetBeans 24.

4\.	Darle clic derecho al proyecto y seleccionar "Clean and Build". Esto es súper importante para que Maven descargue todas las herramientas (el conector de MySQL, Jersey y EclipseLink).

5\.	Darle al botón de "Run" para encender Tomcat.

6\.	La página se abrirá en el navegador (http://localhost:8080/gestion\_proyectos/) y todo el sistema estará listo para usarse.

2\. Informe de Solución:

Para darle solución a este trabajo, decidí organizar todo el código separándolo muy bien por paquetes. Para la base de datos usé JPA, lo que me ayudó a generar las 5 tablas que pedía el ejercicio (Estudiantes, Docentes, Proyectos, Actividades y Entregables) directamente desde las clases de Java, incluyendo sus relaciones, sin tener que escribir código SQL a mano. Toda la parte de guardar, buscar y eliminar la dejé en un paquete de Servicios para mantener el orden.

Luego, armé los controladores (los endpoints REST) para que la aplicación pudiera enviar y recibir datos en formato JSON. Para la vista, usé un solo archivo HTML y JavaScript puro. Usando fetch, logré que el frontend se comunique con Java y actualice las tablas en pantalla sin tener que recargar la página cada vez que guardo o elimino un registro.

3\. Desafíos que encontré en el camino:

Durante el desarrollo me encontré con un par de dolores de cabeza, sobre todo configurando el servidor Tomcat:

•	El problema con las tablas de JPA: Me di cuenta de que Tomcat, no crea las tablas de la base de datos apenas lo enciendes, sino que espera hasta el último segundo cuando uno intenta guardar algo. Para arreglar esto y que las tablas aparecieran desde el principio, tuve que crear un "despertador" (una clase WebListener) que obliga a JPA a conectarse a MySQL apenas arranca el servidor.

•	El error 404 con las rutas REST: El otro problema fue que Tomcat por defecto no entiende las rutas REST que estaba haciendo. Al principio me salían puros errores 404 porque no encontraba los enlaces. Esto lo solucioné agregando unas dependencias llamadas "Jersey" en el archivo pom.xml y creando una clase de configuración para que Tomcat supiera leer la carpeta de recursos.

•	Finalmente, aprendí a las malas que siempre hay que hacer "Clean and Build" y reiniciar el servidor por completo después de crear archivos nuevos en Java, porque si no, Tomcat se queda leyendo la versión vieja del proyecto y lanza errores igualmente siempre recargar la página con shift + F5.





