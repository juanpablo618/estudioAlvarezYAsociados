-- Consulta.telefono: resolver 1267 al buscar duplicados y 1366 al guardar.
-- MariaDB 10.11. Ejecutar manualmente solo después de validar en copia aislada,
-- con backup cuya restauración se haya probado y ventana de mantenimiento.
-- ALTER TABLE puede reconstruir la tabla, bloquear escrituras y hace COMMIT implícito.
-- Antes: comprobar espacio libre, índices/FK y compatibilidad con Jelastic/espejo.
-- No ejecutar si la columna ya tiene la definición final abajo. Si difiere
-- de ambas definiciones, detenerse y revisar (no sobrescribir atributos).
--
-- Preflight:
-- SELECT COLUMN_TYPE, IS_NULLABLE, COLUMN_DEFAULT, CHARACTER_SET_NAME, COLLATION_NAME,
--        EXTRA, COLUMN_COMMENT
-- FROM information_schema.COLUMNS
-- WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'Consulta' AND COLUMN_NAME = 'telefono';
-- Esperado: estudioAlvarez, VARCHAR(200) NULL DEFAULT NULL latin1/latin1_swedish_ci,
-- sin atributos extra ni comentarios por preservar.
-- Comparar SHOW INDEX FROM Consulta y SELECT COUNT(*) FROM Consulta antes/después.
--
-- No cambia telefonoAuxiliar, otras columnas ni la configuración global.
ALTER TABLE `estudioAlvarez`.`Consulta`
    MODIFY COLUMN `telefono` VARCHAR(200)
    CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL;

-- Validar de nuevo el preflight: única diferencia esperada utf8mb4/utf8mb4_general_ci.
-- Prueba de aplicación en copia aislada:
-- 1. Crear consulta ficticia con teléfono ASCII; buscar otro que no exista.
-- 2. Crear y editar consulta ficticia con un teléfono con separador de ancho completo
--    (p. ej. 351－5550100, U+FF0D) y reabrirla: debe mantenerse el valor exacto.
-- 3. Crear otra consulta ficticia con el mismo valor Unicode: debe advertir
--    teléfono duplicado, permitir guardar y no emitir 1267 ni 1366.
-- 4. Verificar conservación de NULL y ciclo de sincronización con el entorno espejo.
-- El rollback no debe convertir a latin1 si ya hubo escrituras no representables;
-- detener escrituras y recuperar/conciliar desde el respaldo según el incidente.
