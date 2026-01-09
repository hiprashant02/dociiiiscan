package com.google.api.client.util;
/* loaded from: classes3.dex */
public interface NanoClock {
    public static final NanoClock SYSTEM = new AnonymousClass1();

    /* renamed from: com.google.api.client.util.NanoClock$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    static class AnonymousClass1 implements NanoClock {
        AnonymousClass1() {
        }

        @Override // com.google.api.client.util.NanoClock
        public long nanoTime() {
            return System.nanoTime();
        }
    }

    long nanoTime();
}
