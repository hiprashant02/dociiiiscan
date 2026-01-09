package org.bouncycastle.jce.provider;
/* loaded from: classes5.dex */
public class AnnotatedException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49902a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49902a;
    }
}
