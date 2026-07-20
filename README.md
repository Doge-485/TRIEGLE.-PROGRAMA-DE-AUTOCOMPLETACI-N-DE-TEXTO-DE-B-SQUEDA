# TRIEGLE - Sistema de Autocompletado de Texto de Búsqueda con Grafo Trie

Este proyecto consiste en el análisis, diseño e implementación de un sistema de autocompletado de texto de búsqueda en tiempo real. Utiliza la Teoría de Grafos mediante la implementación de un árbol de prefijos (Trie) optimizado con TreeMap para garantizar el despliegue dinámico de sugerencias en estricto orden alfabético.

La aplicación está desarrollada bajo la arquitectura Modelo-Vista-Controlador (MVC), garantizando una alta cohesión y un bajo acoplamiento entre la lógica de datos y la interfaz gráfica.


**REQUISITOS PREVIOS**

Antes de empezar con la instalación y configuración, asegúrese de contar con las siguientes herramientas instaladas en su equipo:

* ***Java Development Kit (JDK):*** Versión 17 o superior.
* ***IDE NetBeans:*** Versión 12.0 o superior (compatible con proyectos Ant/Maven de Java).
* ***Git:*** Para clonar el repositorio de manera local **(opcional)**.





**INSTALACIÓN Y CONFIGURACIÓN**

***1. Clonar o Descargar el Repositorio***

Clone este repositorio en su máquina local utilizando la terminal:
```bash
git clone [https://github.com/Doge-485/TRIEGLE.-PROGRAMA-DE-AUTOCOMPLETACI-N-DE-TEXTO-DE-B-SQUEDA.git](https://github.com/Doge-485/TRIEGLE.-PROGRAMA-DE-AUTOCOMPLETACI-N-DE-TEXTO-DE-B-SQUEDA.git)
```
(Nota: Si no tiene Git, o el método anterior falla, puede descargar el proyecto en formato ZIP desde el botón verde "Code" de GitHub y extraerlo en su equipo).

***2. Verificar la Base de Datos de Palabras (diccionario.txt)***
El sistema depende de un archivo de persistencia no volátil para alimentar el árbol Trie.
Asegúrese de que el archivo llamado diccionario.txt esté ubicado exactamente en la raíz del proyecto (al mismo nivel que los archivos .java y este archivo README.md). El archivo tiene al rededor de unas 80000 palabras, las cuales, se les puede añadir o quitar y se verán reflejados en el programa.

***3. Apertura en NetBeans IDE***
Inicie su entorno NetBeans IDE.
* En la barra superior, haga clic en File (Archivo) > Open Project (Abrir proyecto).
* Busque y seleccione la carpeta raíz donde clonó o extrajo el proyecto. NetBeans la reconocerá automáticamente con el ícono de proyecto de Java.
* Haga clic en Open Project.

***4. Limpieza y Construcción del Proyecto***
Para resolver las dependencias nativas y compilar los componentes de la interfaz gráfica (javax.swing):
* Haga clic derecho sobre el nombre del proyecto en el panel izquierdo de NetBeans.
* Seleccione la opción Clean and Build (Limpiar y Construir).
* Espere a que la consola de NetBeans muestre el mensaje BUILD SUCCESSFUL.

***5. Ejecución de la Aplicación***
* Busque la clase principal Main.java que inicializa el patrón MVC.
* Haga clic derecho sobre dicho archivo en NetBeans y seleccione Run File (Ejecutar archivo).





**INSTRUCCIONES DE USO**
* Al abrirse la ventana gráfica Triegle, el sistema leerá el archivo diccionario.txt e ingresará los caracteres en memoria.
* Dé un click sobre la caja de texto superior (la más pequeña).
* Comience a ingresar caracteres (por ejemplo, ara o árbol). El programa no cuenta los acentos ni los carácteres especiales (ñ), pero sí las comas y los guiones, no distingue entre mayúsculas y minúsculas. Una vez ingresado los caracteres, se desplegará inmediatamente todas las palabras sugeridas en orden alfabético.
* Puede hacer clic sobre cualquier sugerencia de la lista para rellenar de forma automática el campo de texto.





**AUTOR**

**Alumno:** Alain Flores

**C.I.:** 32.506.329

**Institución:** Universidad Nacional Experimental de Guayana

**Asignatura:** TPIII Sección 2 - Semestre IV

**Docente:** Dubraska Roca
