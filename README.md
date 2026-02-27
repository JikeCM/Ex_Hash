# EJERCICIO DE EXAMEN
> Se pide la creación de un fichero en el que guarde los estados del jugador en una partida y que estén cifrados por SHA-256, luego que se conecte los hash de la versión actual con el anterior y así sucesivamente estilo blockchain, al final coger el fichero generado y cifrarlo por clave simetrica.
## DISEÑO
He creado clases especificas para que lean y escriban de los ficheros, al leer con un bucle añado al fichero jugador una a usando el método escribir para que cambie por cada bucle, luego lo paso al metodo de la clase hash que lo hice estatico porque no se llegará a usar en ninguna parte más que en el main y saco el hash por funcion SHA256, luego los juegos es variables para al final con un format pasarlo a la constante antes preparada.
## ESTRUCTURA
He dividido la paquetería en utilidades, en uso de métodos de ficheros y en métodos de uso de hash y cifrado.
La estructura de los ficheros es en jugador solo un jugador con una letra a y en partida están los bloques estructurados como se ve en el examen estilo bloque,dato,hanterior,hposterior.
## ARTEFACTOS DE PROGRAMACIÓN 
Se llegó a usar función hash por SHA256 y el cifrado no me da tiempo que si no hubiese usado el algoritmo RSA para intentar hacerlo por asimétrico ya que al final el simétrico me iba atascando a cada rato.
## EXCEPCIONES
Se creó excepciones personalizadas en Runtime del estilo NoSuchAlgorithmException, UnsupportedEncodingException, IOExcetion etc...
## FICHEROS DE REGISTRO
Se creó fichero jugador para sacar los datos, la partida para meter la estructura blockchain con sus hash y el fichero log que eliminé fue porque no me daba los logs en el fichero por lo que decidí sacarlos por consola.
