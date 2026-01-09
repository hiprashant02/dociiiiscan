package com.google.gson;

import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
/* loaded from: classes2.dex */
public abstract class TypeAdapter<T> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.gson.TypeAdapter$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass1 extends TypeAdapter<T> {
        AnonymousClass1() {
        }

        @Override // com.google.gson.TypeAdapter
        public T read(com.google.gson.stream.a aVar) {
            if (aVar.peek() == JsonToken.NULL) {
                aVar.nextNull();
                return null;
            }
            return (T) TypeAdapter.this.read(aVar);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(com.google.gson.stream.b bVar, T t10) {
            if (t10 == null) {
                bVar.x();
            } else {
                TypeAdapter.this.write(bVar, t10);
            }
        }
    }

    public final T fromJson(Reader reader) {
        return read(new com.google.gson.stream.a(reader));
    }

    public final T fromJsonTree(i iVar) {
        try {
            return read(new com.google.gson.internal.bind.a(iVar));
        } catch (IOException e10) {
            throw new JsonIOException(e10);
        }
    }

    public final TypeAdapter<T> nullSafe() {
        return new AnonymousClass1();
    }

    public abstract T read(com.google.gson.stream.a aVar);

    public final void toJson(Writer writer, T t10) {
        write(new com.google.gson.stream.b(writer), t10);
    }

    public final i toJsonTree(T t10) {
        try {
            com.google.gson.internal.bind.b bVar = new com.google.gson.internal.bind.b();
            write(bVar, t10);
            return bVar.X0();
        } catch (IOException e10) {
            throw new JsonIOException(e10);
        }
    }

    public abstract void write(com.google.gson.stream.b bVar, T t10);

    public final T fromJson(String str) {
        return fromJson(new StringReader(str));
    }

    public final String toJson(T t10) {
        StringWriter stringWriter = new StringWriter();
        try {
            toJson(stringWriter, t10);
            return stringWriter.toString();
        } catch (IOException e10) {
            throw new JsonIOException(e10);
        }
    }
}
