package org.bouncycastle.cmc;
/* loaded from: classes5.dex */
public class CMCException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private final Throwable f49863a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49863a;
    }
}
