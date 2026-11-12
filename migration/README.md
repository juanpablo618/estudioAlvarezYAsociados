# Migración Hércules → Jelastic — preparación, no ejecutada

## Estado y evidencia local

Inspección iniciada el 07/11/2026. Corte previsto: 11/11/2026, zona America/Argentina/Buenos_Aires. Falta precisar hora inicial y final. Este documento NO acredita backups, conciliación ni migración completada.

- No se accedió a los servidores. El 09/11 el usuario proporcionó el destino hercules@186.189.249.96, puerto 22. Sigue pendiente el acceso a Jelastic (posiblemente disponible en Hércules).
- Pruebas del 09/11: SSH en entorno restringido devolvió Permission denied al conectar; con ejecución ampliada devolvió `banner exchange: Connection to UNKNOWN port -1: Connection refused`. La configuración efectiva confirmó usuario hercules, host 186.189.249.96 y puerto 22. Test-NetConnection informó `TCP connect to (186.189.249.96 : 22) failed`. No se llegó a autenticación ni se comprobó la contraseña. No se puede atribuir todavía el fallo al servidor, firewall o red de salida.
- Existen claves locales id_ed25519 e id_rsa; no se leyeron claves privadas. No existe archivo de configuración SSH en el inventario observado.
- JPA: src/conf/persistence.xml utiliza java:app/AlvarezVersion2.
- DAO.java contiene una URL JDBC directa a 10.100.23.234:3306/estudioAlvarez y otra referencia a localhost. No se ha identificado a qué entorno corresponde la IP ni verificado el artefacto desplegado.
- glassfish-resources.xml contiene referencias a ambas direcciones. La configuración local no prueba la configuración efectiva de producción.
- Hay cambios locales preexistentes, incluyendo glassfish-resources.xml, agendas, turnos y login; no fueron alterados.
- SHA256 del WAR local dist/EstudioAlvarezVersion2.war: F0F7807C7063BB53DA516516FAC348259E1BE35FBAA27E95B9A34B0CA73B0F72. No se comparó con el WAR desplegado.
- Se detectaron campos de credenciales en archivos locales; no se imprimieron sus valores ni se copiaron a este informe.
- Última sincronización correcta, recuperación de 15 documentos, tareas remotas, backups y pruebas de escritura: NO VERIFICADOS.

## Inspección remota pendiente

Registrar UTC y hora local, identidad del host, versiones exactas de MariaDB/Payara/Java, espacio e inodos, montajes, servicios, certificados y rutas del portal. Verificar identidad SSH sin desactivar controles de host key.

Inventariar crontabs de todos los usuarios relevantes, /etc/cron*, timers systemd, procesos activos y tareas internas de la aplicación. Guardar configuración original con permisos restringidos, sin mostrar secretos. Revisar los cinco scripts indicados por el usuario, sus dependencias, locks, filtros, manejo de errores, transacciones, BLOB, borrados y logs. No ejecutar scripts desconocidos ni siquiera con --help.

Inspeccionar motores, PK simples/compuestas, claves foráneas, índices, vistas, triggers, eventos, rutinas, charset/collation, sql_mode, zona horaria, max_allowed_packet, binlogs/GTID y privilegios. No mostrar autenticadores ni contraseñas de usuarios. Identificar todos los escritores, incluidas sesiones, eventos SQL y trabajos programados.

## Conjunto operativo y conciliación

Construir una lista explícita de inclusión contrastando esquema real, JPA, SQL directo y dependencias. El código referencia entidades, empleados_equipos, sesiones_activas y numerosas familias documentales. No excluir tablas por contener palabras como Historial: pueden ser documentos operativos. Registrar cada exclusión histórica, eliminada o de backup con motivo y evidencia; no eliminarla físicamente.

Comparar snapshots consistentes de ambos entornos. Una comparación de bases activas tomadas en distintos momentos es preliminar, no una prueba de igualdad final. Para cada tabla: PK, filas solo en cada lado, filas modificadas, conteos y hash determinista por fila con serialización inequívoca de tipos, NULL, longitudes y binarios. Comparar por PK real; no asumir id, rango continuo ni marca de modificación. No usar solo COUNT, MAX(id), CHECKSUM TABLE o una suma de hashes como prueba definitiva.

Para cada BLOB comparar PK completa, NULL, longitud OCTET_LENGTH y SHA-256 del contenido íntegro. No truncar ni mostrar documentos. Obtener de logs la lista exacta de los 15 pendientes (tabla + PK); sin lista no se puede certificar que sean esos 15. Verificar lectura completa, hash origen/destino y descarga por la aplicación. Investigar límites de paquete, memoria, timeout, tamaño de dump y errores previos antes de transferirlos.

Conservar conflictos en un informe privado y copias inmutables. Una ausencia no prueba un borrado: sin historial/base común resolver su procedencia antes de aplicar DELETE. No usar REPLACE/INSERT IGNORE para ocultar conflictos. No modificar masivamente horaYDia.

## Backups y recuperación verificable

Respaldar ambos entornos antes de cualquier mutación: base, WAR desplegado, dominio Payara, configuración MariaDB, proxy, servicios, cron/timers y scripts. Archivos sensibles con permisos restringidos, cifrado y copia independiente; manifiesto de tamaños, SHA256, fecha y versión. No eliminar respaldos existentes.

Para InnoDB evaluar mariadb-dump con --single-transaction --quick --hex-blob --routines --events --triggers, sin DDL concurrente. Las tablas no transaccionales requieren bloqueo o una estrategia física consistente; single-transaction no basta. Credenciales en archivo protegido o autenticación socket, nunca en argumentos ni logs. Detectar fallos de todos los componentes de pipelines y no publicar archivos parciales como completos.

Restaurar cada backup en instancias aisladas sin red hacia producción, eventos deshabilitados y sin trabajos de aplicación. Validar estructura, conteos, PK, hashes y documentos; medir tiempo de recuperación. Un dump o checksum correcto por sí solo no demuestra restaurabilidad. No restaurar sobre producción para probar.

## Ensayo de sincronización lógica

Probar los scripts Hércules → Jelastic en copias aisladas: inserciones, cambios y borrados controlados, relaciones FK, BLOB grande, interrupción y reintento. Segunda ejecución sin cambios debe dejar iguales datos, claves y relaciones. Revisar triggers y efectos secundarios. Reconciliar también eliminaciones con evidencia; un upsert solo no mantiene una réplica exacta.

La sincronización periódica es una réplica lógica por lotes, no replicación nativa MariaDB. El mecanismo de exclusión debe cubrir todos los entrypoints y ambos sentidos: un flock local en un solo script no protege una tarea iniciada desde otro servidor. No hacer ensayos de sentidos opuestos sobre producción.

## Corte único, condicionado a ventana y verificaciones

1. Verificar fecha y horario explícitos, conectividad, acceso de recuperación, backups restaurados, conciliación preliminar resuelta y tiempo suficiente. Ante cualquier fallo crítico, NO-GO.
2. Abrir registro único de ejecución y obtener exclusión global. Guardar cron/configuración y suspender disparadores; esperar procesos existentes. Bloquear escritores en ambos entornos, incluidos portal, APIs, tareas, eventos y accesos administrativos; drenar transacciones y comprobar que no hay escrituras. read_only por sí solo no cubre usuarios privilegiados.
3. Tomar backups finales consistentes. Conciliar contra la fuente vigente previamente verificada y resolver cambios de ambos lados sin perder información. No presumir que Hércules ya contiene todos los cambios.
4. Verificar igualdad del conjunto operativo, FK, BLOB y los 15 pendientes. Si falla, mantener mantenimiento y recuperar el estado anterior controladamente.
5. Desactivar definitivamente Jelastic → Hércules en todos sus puntos de entrada, conservando copias de configuración. Configurar aplicación y rutas para Hércules, incluidas conexiones JDBC directas y JNDI. No desplegar automáticamente el WAR local modificado.
6. Mantener Jelastic sin escritores de aplicación y con acceso exclusivo del sincronizador controlado. Comprobar privilegios efectivos; no asumir que read_only frena al usuario sincronizador o al administrador.
7. Habilitar Hércules como único escritor. Con registros de prueba identificados, verificar login/roles, expedientes, consultas, agendas, turnos y documentos. Probar altas, modificaciones y eliminaciones con limpieza limitada a datos de prueba y registro de sus PK. Verificar los cambios en Jelastic tras cada sincronización y la ausencia de conexiones del portal a la base de respaldo.
8. Ejecutar dos ciclos consecutivos satisfactorios y revisar idempotencia. Medir duración completa con documentos y carga representativa antes de habilitar periodicidad de tres horas.
9. Programar cada tres horas solo si existe margen operativo. Un único lock, rechazo explícito de superposición, timeout con recuperación segura y alerta de ejecución omitida/fallida. No confundir un ciclo omitido con éxito. Fijar zona horaria y registrar inicio, fin, duración, conteos y último éxito únicamente tras verificaciones completas. No hay cron instalado por esta preparación.

## Rollback

Antes de admitir escrituras nuevas en Hércules: mantener ambos lados bloqueados, comprobar que Jelastic conserva el estado conciliado, restaurar configuración/rutas originales y habilitar un único escritor. No reactivar sincronizaciones inversas automáticamente.

Después de admitir escrituras en Hércules: volver al backup anterior perdería datos. Bloquear ambos lados, conservar backups y logs nuevos, identificar todas las escrituras posteriores, conciliarlas hacia el destino de recuperación y verificar igualdad antes de redirigir el portal. Si no se puede demostrar conservación de los cambios, mantener mantenimiento y escalar; no forzar rollback.

## Cierre requerido

Informe con manifiestos de backups y restauraciones, diferencias antes/después, exclusiones justificadas, los 15 documentos por PK y hash, pruebas por módulo, configuración efectiva de conexiones, cron/timers definitivos, duración, logs protegidos, última sincronización comprobada y RPO/RTO medidos. El éxito exige escrituras reales controladas y su posterior sincronización verificada.

Referencias técnicas: https://mariadb.com/docs/server/clients-and-utilities/backup-restore-and-import-clients/mariadb-dump y https://mariadb.com/docs/server/ha-and-performance/standard-replication/read-only-replicas . Revisar comportamiento según versión exacta de cada servidor.
