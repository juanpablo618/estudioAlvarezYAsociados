-- Migración aditiva, ejecutar únicamente después de comprobar respaldo y esquema.
-- No actualizar registros anteriores. La versión previa no necesita estas columnas.
ALTER TABLE Expediente
    ADD COLUMN previsionalLeyMoratoria VARCHAR(32) NULL DEFAULT NULL,
    ADD COLUMN previsionalOrganismo VARCHAR(80) NULL DEFAULT NULL;
