package hl;

import kotlinx.serialization.json.internal.WriteMode;
/* compiled from: JsonStreams.kt */
/* loaded from: classes5.dex */
public final class d0 {
    public static final <T> void a(kotlinx.serialization.json.a aVar, m0 writer, cl.i<? super T> serializer, T t10) {
        kotlin.jvm.internal.r.g(aVar, "<this>");
        kotlin.jvm.internal.r.g(writer, "writer");
        kotlin.jvm.internal.r.g(serializer, "serializer");
        new q0(writer, aVar, WriteMode.OBJ, new kotlinx.serialization.json.m[WriteMode.values().length]).B(serializer, t10);
    }
}
