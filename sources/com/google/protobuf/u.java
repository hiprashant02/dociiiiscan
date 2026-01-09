package com.google.protobuf;
/* compiled from: ExtensionSchemas.java */
/* loaded from: classes2.dex */
final class u {
    private static final s<?> LITE_SCHEMA = new t();
    private static final s<?> FULL_SCHEMA = loadSchemaForFullRuntime();

    u() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static s<?> full() {
        s<?> sVar = FULL_SCHEMA;
        if (sVar != null) {
            return sVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static s<?> lite() {
        return LITE_SCHEMA;
    }

    private static s<?> loadSchemaForFullRuntime() {
        try {
            return (s) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
