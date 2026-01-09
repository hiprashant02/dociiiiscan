package org.bouncycastle.openssl;
/* loaded from: classes5.dex */
public class EncryptionException extends PEMException {

    /* renamed from: b  reason: collision with root package name */
    private Throwable f49905b;

    @Override // org.bouncycastle.openssl.PEMException, java.lang.Throwable
    public Throwable getCause() {
        return this.f49905b;
    }
}
