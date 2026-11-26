package com.estudioAlvarezVersion2.jsf.util;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import javax.faces.context.FacesContext;

/** Deduplicates render evaluations only within one HTTP request. Never session-caches SQL. */
public final class RequestCache {
    private static final String KEY = RequestCache.class.getName();
    private RequestCache() { }

    @SuppressWarnings("unchecked")
    public static <T> T get(Object key, Supplier<T> loader) {
        FacesContext faces = FacesContext.getCurrentInstance();
        if (faces == null) return loader.get();
        Map<String, Object> request = faces.getExternalContext().getRequestMap();
        Map<Object, Object> cache = (Map<Object, Object>) request.get(KEY);
        if (cache == null) {
            cache = new HashMap<>();
            request.put(KEY, cache);
        }
        if (!cache.containsKey(key)) cache.put(key, loader.get());
        return (T) cache.get(key);
    }

    public static void clear() {
        FacesContext faces = FacesContext.getCurrentInstance();
        if (faces != null) faces.getExternalContext().getRequestMap().remove(KEY);
    }
}
