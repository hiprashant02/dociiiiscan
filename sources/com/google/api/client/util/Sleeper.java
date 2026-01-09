package com.google.api.client.util;
/* loaded from: classes3.dex */
public interface Sleeper {
    public static final Sleeper DEFAULT = new AnonymousClass1();

    /* renamed from: com.google.api.client.util.Sleeper$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    static class AnonymousClass1 implements Sleeper {
        AnonymousClass1() {
        }

        @Override // com.google.api.client.util.Sleeper
        public void sleep(long j10) {
            Thread.sleep(j10);
        }
    }

    void sleep(long j10);
}
