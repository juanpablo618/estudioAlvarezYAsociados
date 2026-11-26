package com.estudioAlvarezVersion2.jpacontroller.util;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.primefaces.model.StreamedContent;

/** A bounded-memory snapshot, deleted after streaming or request cleanup. */
public final class TemporaryDocument implements StreamedContent, AutoCloseable, Serializable {
    private static final long serialVersionUID = 1L;
    private final String file;
    private final String contentType;
    private final String name;
    private transient InputStream active;

    public TemporaryDocument(InputStream source, String contentType, String name) throws IOException {
        if (source == null) throw new IOException("El documento no tiene contenido.");
        this.contentType = contentType;
        this.name = name == null ? "documento" : name;
        Path target = Files.createTempFile("estudio-document-", ".tmp");
        boolean copied = false;
        try {
            try (OutputStream output = Files.newOutputStream(target)) {
            byte[] buffer = new byte[8192];
            int count;
            while ((count = source.read(buffer)) != -1) output.write(buffer, 0, count);
            }
            copied = true;
        } finally {
            if (!copied) Files.deleteIfExists(target);
        }
        file = target.toString();
    }

    @Override
    public synchronized InputStream getStream() {
        if (active == null) {
            try {
                active = new FilterInputStream(Files.newInputStream(Paths.get(file))) {
                    @Override public void close() throws IOException {
                        try { super.close(); } finally { Files.deleteIfExists(Paths.get(file)); }
                    }
                };
            } catch (IOException ex) {
                throw new IllegalStateException("No se pudo leer el documento temporal.", ex);
            }
        }
        return active;
    }

    @Override public String getContentType() { return contentType; }
    @Override public String getName() { return name; }
    @Override public String getContentEncoding() { return null; }

    @Override public synchronized void close() throws IOException {
        try { if (active != null) active.close(); }
        finally { Files.deleteIfExists(Paths.get(file)); }
    }
}
