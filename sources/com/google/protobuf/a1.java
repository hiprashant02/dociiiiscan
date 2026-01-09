package com.google.protobuf;
/* compiled from: NewInstanceSchemas.java */
/* loaded from: classes2.dex */
final class a1 {
    private static final y0 FULL_SCHEMA = loadSchemaForFullRuntime();
    private static final y0 LITE_SCHEMA = new z0();

    a1() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static y0 full() {
        return FULL_SCHEMA;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static y0 lite() {
        return LITE_SCHEMA;
    }

    private static y0 loadSchemaForFullRuntime() {
        try {
            return (y0) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
