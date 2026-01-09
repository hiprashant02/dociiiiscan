package org.bouncycastle.crypto;
/* loaded from: classes5.dex */
public class CryptoException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49868a;

    public CryptoException() {
    }

    public CryptoException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49868a;
    }
}
