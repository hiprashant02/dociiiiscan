package com.dropbox.core.json;

import com.fasterxml.jackson.core.JsonGenerator;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.TimeZone;
import r8.c;
/* compiled from: JsonWriter.java */
/* loaded from: classes2.dex */
public abstract class a<T> {

    /* renamed from: a  reason: collision with root package name */
    private static final TimeZone f15550a = TimeZone.getTimeZone("UTC");

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f15551b = {null, "Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f15552c = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec", null};

    public abstract void a(T t10, JsonGenerator jsonGenerator);

    public final String b(T t10) {
        return c(t10, true);
    }

    public final String c(T t10, boolean z10) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            JsonGenerator o10 = JsonReader.f15549l.o(byteArrayOutputStream);
            if (z10) {
                o10 = o10.n();
            }
            a(t10, o10);
            o10.flush();
            return new String(byteArrayOutputStream.toByteArray(), "UTF-8");
        } catch (IOException e10) {
            throw c.a("Impossible", e10);
        }
    }
}
