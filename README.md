Tarea 3:  ApplicationScoped, Dependent y Singleton

1. @ApplicationScoped

Se utiliza para beans que mantienen una lógica de negocio global o configuraciones que deben ser compartidas por todos los usuarios y componentes durante toda la vida de la aplicación.

-GestorDeSesionesGlobales: Mantiene el conteo y la gestión de cuántos usuarios están conectados simultáneamente al sistema.

-PoolDeConexionesExternas: Un bean que administra un grupo de conexiones hacia una API de terceros (como un servicio de mapas o clima) para reutilizarlas.

-EstadoDelSistema: Almacena si la veterinaria está "Abierta" o "Cerrada" para servicios de emergencia.

-ConversorMoneda: Servicio que provee el tipo de cambio del día para pagos en dólares o moneda local.

-PoliticaDescuento: Define los descuentos por temporada (ej. mes de la vacunación) aplicables a todos.

-InventarioGeneral: Mantiene el conteo total de vacunas disponibles en el stock compartido.

-BalanceadorDeCargaInterno: Un servicio que decide a qué servidor externo enviar una petición, manteniendo el contador de carga de cada uno.

2. @Dependent

Es el ámbito por defecto. Se crea una instancia nueva por cada punto de inyección. Es ideal para objetos que deben ser independientes y no compartir estado entre clases.

-HistorialClinico: Cada vez que un médico lo solicita, se crea un registro limpio para un paciente específico.

-GeneradorDeCodigoQR: Bean que genera una imagen de código QR única para una cita médica o pedido; se destruye tras su uso.

-ValidadorDeSeguridadDeToken: Verifica la firma y expiración de una clave de acceso única para cada solicitud entrante.

-GeneradorDeReporte: Crea un documento temporal con los resultados de un examen de laboratorio.

-ProcesadorDePagoTemporal: Gestiona los datos de una transacción específica antes de ser enviada al banco.

-FiltroDeBusquedaAvanzada: Almacena los criterios de filtrado (fecha, nombre, categoría) que un usuario eligió en una búsqueda específica.

-TicketDeTurno: Objeto que genera el número de espera para un cliente en la recepción.

3. @Singleton

Se utiliza para objetos utilitarios o servicios de infraestructura únicos. A diferencia de ApplicationScoped, no utiliza proxies de manera intensiva y suele ser para herramientas "sin estado" de negocio.

-DespachadorDeEventosAsincronos: Un motor central que recibe mensajes y los distribuye a diferentes partes de la app en segundo plano.

-MotorDePlantillasDeCorreo: Servicio único que carga los diseños de emails en memoria una sola vez y los rellena con datos cuando se solicita.

-ConectorBaseDatos: Servicio central que gestiona la comunicación técnica con el motor de persistencia.

-EncriptadorPassword: Utilitario para proteger las contraseñas de los usuarios del sistema.

-VerificadorConexion: Un hilo único que revisa si el servidor tiene acceso a internet para enviar reportes.

-LimpiadorDeTemporales: Servicio que borra archivos basura del sistema cada cierto tiempo.

-CacheEstatico: Un almacén único para datos que nunca cambian (ej. lista de razas de perros o provincias).