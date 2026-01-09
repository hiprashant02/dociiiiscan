package org.bouncycastle.util;
/* loaded from: classes5.dex */
public class StoreException extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49915a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49915a;
    }
}
