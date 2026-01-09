package com.google.common.base;
/* compiled from: Ticker.java */
/* loaded from: classes3.dex */
public abstract class w {

    /* renamed from: a  reason: collision with root package name */
    private static final w f18203a = new a();

    /* compiled from: Ticker.java */
    /* loaded from: classes3.dex */
    class a extends w {
        a() {
        }

        @Override // com.google.common.base.w
        public long a() {
            return System.nanoTime();
        }
    }

    protected w() {
    }

    public static w b() {
        return f18203a;
    }

    public abstract long a();
}
