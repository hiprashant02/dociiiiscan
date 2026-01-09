package org.bouncycastle.dvcs;
/* loaded from: classes5.dex */
public class DVCSException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49889a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49889a;
    }
}
