package com.google.protobuf;
/* compiled from: MapFieldSchemas.java */
/* loaded from: classes2.dex */
final class q0 {
    private static final o0 FULL_SCHEMA = loadSchemaForFullRuntime();
    private static final o0 LITE_SCHEMA = new p0();

    q0() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static o0 full() {
        return FULL_SCHEMA;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static o0 lite() {
        return LITE_SCHEMA;
    }

    private static o0 loadSchemaForFullRuntime() {
        try {
            return (o0) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
