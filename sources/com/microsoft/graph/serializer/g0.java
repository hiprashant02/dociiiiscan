package com.microsoft.graph.serializer;

import java.io.InputStream;
import java.util.List;
import java.util.Map;
/* compiled from: ISerializer.java */
/* loaded from: classes4.dex */
public interface g0 {
    <T> T a(InputStream inputStream, Class<T> cls, Map<String, List<String>> map);

    default <T> T b(com.google.gson.i iVar, Class<T> cls) {
        return (T) d(iVar, cls, null);
    }

    default <T> T c(InputStream inputStream, Class<T> cls) {
        return (T) a(inputStream, cls, null);
    }

    <T> T d(com.google.gson.i iVar, Class<T> cls, Map<String, List<String>> map);

    <T> String serializeObject(T t10);
}
