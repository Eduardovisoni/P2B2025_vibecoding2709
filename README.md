# P2B2025_vibecoding2709
Programa de vibecoding, testeando con APIs implementadas en Aplicaciones android

Explicacion del programa: 

Hola, este proyecto básicamente lo hice solo ya que no tengo pareja. Genere un Prompt para que se me generara un Prompt específico para Gemini ya que GitHub Copilot no me está funcionando correctamente (me llego al límite) y no puedo usarlo. Este fue el Prompt para pedir Prompt: 

“Quiero hacer un Prompt para Android studio con JAVA con los siguientes parámetros: Quiero hacer una aplicación, con integración que consuma una API, específicamente con PokeApi, que muestra información específica sobre los Pokémon, y muestra una imagen. Quiero que la aplicación tenga simplemente la pantalla principal con un título diciendo "Aplicación de consumo de API" y abajo que aparezca un campo para ingresar el nombre del Pokémon, y al darle clic al botón, busque dentro de los parámetros de la api, el nombre y muestre en pantalla la imagen del Pokémon, y toda la información que tenga sobre ese Pokémon. Ayúdame a mejorar ese Prompt, se lo daré a Gemini en modo Agente para que haga la aplicación rápidamente. Quiero que especifiques cosas en relaciona las partes de la app como Activitys.java, archivos .xml y que siga buenas prácticas de programador, como no hardcodear los nombres de los textos que se ponga, y que genere bien la estructura de implementación de la API”

Las IA’s que use para la generación del Prompt a usarse en modo agente con Gemini fueron: 
-	ChatGpt
-	Grock
-	Gemini
Cada uno me dio diferentes resultados, e hice pruebas uno por uno en diferentes proyectos para ver que era lo que me generaba.


--- ChatGpt ---

Quiero que desarrolles una aplicación Android en Java usando Android Studio, que consuma la PokeAPI (https://pokeapi.co/) para mostrar información de Pokémon.
Requerimientos de la aplicación:
1.	Pantalla principal (MainActivity.java)
o	Un TextView en la parte superior que muestre el título: "Aplicación de consumo de API".
o	Un EditText para ingresar el nombre del Pokémon.
o	Un Button que, al hacer clic, realice la consulta a la API.
o	Un ImageView para mostrar la imagen del Pokémon.
o	Un TextView o un contenedor (por ejemplo, LinearLayout o ScrollView) para mostrar información detallada del Pokémon (altura, peso, habilidades, tipo, estadísticas, etc.).
2.	Diseño (XML en res/layout/activity_main.xml)
o	Usa ConstraintLayout o LinearLayout para estructurar los elementos.
o	No hardcodear textos: todos los textos deben ir en res/values/strings.xml.
o	Mantener buena legibilidad con ids descriptivos (ejemplo: editTextPokemonName, buttonSearch, imageViewPokemon, textViewInfo).
3.	Consumo de API
o	Usar Retrofit como cliente HTTP (buena práctica).
o	Crear una interfaz PokeApiService.java que defina los endpoints necesarios (por ejemplo, getPokemon(@Path("name") String name)).
o	Crear una clase Pokemon.java (modelo) que mapee la respuesta JSON.
o	Usar Glide o Picasso para cargar y mostrar la imagen del Pokémon en el ImageView.
4.	Buenas prácticas
o	No hardcodear valores (textos en strings.xml, colores en colors.xml, dimensiones en dimens.xml).
o	Separar responsabilidades:
	MainActivity.java solo maneja la lógica de UI.
	PokeApiService.java para definir la API.
	Pokemon.java y demás modelos para mapear datos.
o	Manejar errores: si el Pokémon no existe, mostrar un Toast con el mensaje "Pokémon no encontrado".
o	Mantener una estructura clara del proyecto (ui, network, models, utils).
5.	Flujo esperado:
o	El usuario abre la app → ve el título, el campo de búsqueda y el botón.
o	Ingresa un nombre de Pokémon → pulsa el botón → la app consulta la PokeAPI → muestra la imagen y toda la información del Pokémon en pantalla.
6.	Extras opcionales (si es posible):
o	Mostrar un ProgressBar mientras se carga la información.
o	Hacer que la búsqueda no distinga entre mayúsculas/minúsculas.

--- Grok ---

"Crea un proyecto completo en Android Studio usando Java para una aplicación simple que consume la PokeAPI. La app debe mostrar información de un Pokémon específico basado en el nombre ingresado por el usuario, incluyendo su imagen y todos los detalles disponibles de la API (como id, altura, peso, tipos, habilidades, estadísticas base, etc.).
Requisitos generales:
•	Usa Android Studio con Java como lenguaje principal.
•	Sigue buenas prácticas: no hardcodea strings (usa strings.xml para todos los textos, como títulos, hints, botones y mensajes de error). Usa constantes para URLs y endpoints.
•	Implementa un patrón simple como MVP o MVVM para separar la lógica de negocio del UI, pero manténlo minimalista ya que es una app simple.
•	Maneja errores: muestra un mensaje si el Pokémon no existe, hay problemas de red, o errores en la API (usa Toast o un TextView para feedback).
•	Añade permisos para internet en AndroidManifest.xml.
•	Usa librerías externas: Retrofit o Volley para llamadas HTTP asíncronas a la API, y Picasso o Glide para cargar y mostrar la imagen del Pokémon.
•	La app debe ser responsive y funcionar en dispositivos con API level 21 o superior.
•	Genera el código completo, incluyendo la estructura de carpetas, y explica brevemente cómo importar librerías via build.gradle.
Estructura de la app:
•	Pantalla principal (MainActivity.java): 
o	Extiende AppCompatActivity.
o	En onCreate, infla el layout activity_main.xml.
o	Incluye un TextView para el título (obtenido de strings.xml: "app_title" = "Aplicación de Consumo de API").
o	Un EditText para ingresar el nombre del Pokémon (hint de strings.xml: "pokemon_name_hint" = "Ingresa el nombre del Pokémon").
o	Un Button para buscar (texto de strings.xml: "search_button" = "Buscar").
o	Un ImageView para mostrar la imagen del Pokémon (inicialmente invisible o con placeholder).
o	Un ScrollView con un TextView o RecyclerView para mostrar toda la información del Pokémon en formato legible (por ejemplo, como una lista de clave-valor: "ID: 1\nAltura: 0.7 m\nPeso: 6.9 kg\nTipos: grass, poison\n etc."). Usa JSON parsing para extraer y formatear los datos.
o	Al clickear el botón, obtén el nombre del EditText, haz una llamada asíncrona a la PokeAPI endpoint '/pokemon/{nombre}' (por ejemplo, https://pokeapi.co/api/v2/pokemon/pikachu), parsea el JSON response, carga la imagen desde el campo 'sprites.front_default', y actualiza el UI en el hilo principal.
o	Usa un ProgressBar para mostrar loading durante la llamada API.
Archivos clave a generar:
•	activity_main.xml: Layout principal con LinearLayout vertical. Incluye: TextView (título, centrado, bold, size 24sp), EditText (single line, inputType text), Button, ProgressBar (inicialmente gone), ImageView (scaleType fitCenter, size 200dp), y un TextView o RecyclerView para la info (wrap_content).
•	strings.xml: Define todos los strings: app_title, pokemon_name_hint, search_button, error_message ("Pokémon no encontrado o error de red"), loading_message ("Cargando..."), etc.
•	AndroidManifest.xml: Añade <uses-permission android:name="android.permission.INTERNET" /> y declara la MainActivity como launcher.
•	build.gradle (app): Añade dependencias para Retrofit (implementation 'com.squareup.retrofit2:retrofit:2.9.0' y 'com.squareup.retrofit2:converter-gson:2.9.0') o Volley (implementation 'com.android.volley:volley:1.2.1'), y para imágenes Picasso (implementation 'com.squareup.picasso:picasso:2.71828') o Glide (implementation 'com.github.bumptech.glide:glide:4.12.0').
•	Clases adicionales: 
o	Crea una clase ApiService.java o similar para manejar la interfaz Retrofit (con @GET("/pokemon/{name}")) y el modelo Pokemon.java (con campos como id, name, height, weight, types (lista), abilities (lista), stats (lista), sprites (objeto con front_default)).
o	Usa Gson para parsear JSON automáticamente.
o	Añade comentarios en el código explicando cada sección.
Funcionalidad adicional:
•	Convierte el nombre ingresado a minúsculas antes de la llamada API (PokeAPI es case-insensitive pero mejor estandarizar).
•	Muestra la info en un formato amigable, como texto formateado o una lista.
•	Asegúrate de que la app no crashee si no hay internet (usa try-catch y ConnectivityManager si es necesario).

--- Gemini ---

Objetivo: Desarrollar una aplicación Android nativa en Java (versión 8 o superior) para consumir la PokeAPI de forma eficiente.
Requisitos de Arquitectura y Tecnológicos:
1.	Lenguaje Base: Java.
2.	Arquitectura: Implementar el patrón MVVM (Model-View-ViewModel).
3.	Librerías Obligatorias:
o	Retrofit: Para las llamadas a la API REST.
o	Gson: Para la serialización/deserialización de objetos JSON a POJOs de Java.
o	Android Architecture Components: Utilizar ViewModel y LiveData para la gestión del estado y la comunicación entre ViewModel y Activity.
o	Glide: Para la carga asíncrona y eficiente de imágenes (URL del Pokémon).
Estructura del Proyecto y Clases (Java):
1.	Modelos de Datos (POJO):
o	Archivo: PokemonResponse.java
o	Contenido: Clases POJO (Plain Old Java Object) para mapear la respuesta de la API. Mínimamente debe incluir campos para: id (int), name (String), URL del sprite (anidado en sprites.front_default), weight (int), y height (int).
2.	Servicio API:
o	Archivo: PokeApiService.java (Interfaz)
o	Función: Definir el método Call<PokemonResponse> para obtener un Pokémon por nombre.
3.	Repositorio:
o	Archivo: PokemonRepository.java
o	Responsabilidad: Manejar la fuente de datos. Debe contener la lógica para inicializar Retrofit y realizar la llamada a la API en un hilo de fondo (background thread), y luego notificar al ViewModel usando el patrón de callback de Retrofit o manejando el resultado internamente para actualizar el LiveData.
4.	ViewModel (Gestor de Estado):
o	Archivo: PokemonViewModel.java
o	Estado: Utilizar MutableLiveData<PokemonResponse> para el resultado exitoso y MutableLiveData<String> para manejar mensajes de error/estado (incluyendo "Cargando").
o	Método: Incluir un método público searchPokemon(String name) que use el Repository.
5.	Vista Principal:
o	Archivo: MainActivity.java
o	Responsabilidad: Inicializar el ViewModel, observar los objetos LiveData, y actualizar la UI.
Diseño de la Interfaz de Usuario (UI):
1.	Layout Principal:
o	Archivo: activity_main.xml
o	Componente Base: Usar ConstraintLayout.
2.	Elementos Requeridos:
o	Título (TextView): El texto debe ser Aplicación de consumo de API.
o	Campo de Texto (EditText): Para ingresar el nombre del Pokémon.
o	Botón (Button): Con el texto Buscar Pokémon.
o	Indicador de Carga (ProgressBar): Debe estar visible solo mientras la API responde.
o	Contenedor de Resultados (LinearLayout o CardView): Inicialmente oculto (android:visibility="gone").
	Imagen (ImageView): Donde se carga la imagen del Pokémon usando Glide.
	TextViews: Para mostrar el nombre, ID, peso, altura y un mensaje de estado/error si aplica.
Buenas Prácticas Obligatorias:
•	No Hardcoding: Todos los textos visibles en la UI (títulos, hints del campo de texto, texto del botón, etiquetas de información, y mensajes de error) DEBEN ser definidos en el archivo de recursos res/values/strings.xml usando @string/.
•	Gestión de Errores:
o	Manejar explícitamente el código de respuesta 404 de la API (Pokémon no encontrado) mostrando un mensaje amigable.
o	Manejar errores de conexión de red.
•	Comentarios: El código Java debe estar bien comentado, explicando la lógica de la llamada asíncrona y la observación de LiveData.
•	Nombres: Usar nombres de variables, clases y funciones en Inglés (ej. searchPokemon, getPokemonByName, PokemonViewModel).





