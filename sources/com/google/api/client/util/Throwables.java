package com.google.api.client.util;
/* loaded from: classes3.dex */
public final class Throwables {
    private Throwables() {
    }

    public static RuntimeException propagate(Throwable th2) {
        return com.google.api.client.repackaged.com.google.common.base.Throwables.propagate(th2);
    }

    public static void propagateIfPossible(Throwable th2) {
        com.google.api.client.repackaged.com.google.common.base.Throwables.propagateIfPossible(th2);
    }

    public static <X extends Throwable> void propagateIfPossible(Throwable th2, Class<X> cls) {
        com.google.api.client.repackaged.com.google.common.base.Throwables.propagateIfPossible(th2, cls);
    }
}
