package com.google.api.client.util;
/* loaded from: classes3.dex */
public interface BackOff {
    public static final long STOP = -1;
    public static final BackOff ZERO_BACKOFF = new AnonymousClass1();
    public static final BackOff STOP_BACKOFF = new AnonymousClass2();

    long nextBackOffMillis();

    void reset();

    /* renamed from: com.google.api.client.util.BackOff$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    static class AnonymousClass1 implements BackOff {
        AnonymousClass1() {
        }

        @Override // com.google.api.client.util.BackOff
        public long nextBackOffMillis() {
            return 0L;
        }

        @Override // com.google.api.client.util.BackOff
        public void reset() {
        }
    }

    /* renamed from: com.google.api.client.util.BackOff$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    static class AnonymousClass2 implements BackOff {
        AnonymousClass2() {
        }

        @Override // com.google.api.client.util.BackOff
        public long nextBackOffMillis() {
            return -1L;
        }

        @Override // com.google.api.client.util.BackOff
        public void reset() {
        }
    }
}
