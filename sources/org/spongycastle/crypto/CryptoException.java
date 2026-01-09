package org.spongycastle.crypto;
/* loaded from: classes5.dex */
public class CryptoException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49934a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49934a;
    }
}
