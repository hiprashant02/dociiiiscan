package org.bouncycastle.eac;
/* loaded from: classes5.dex */
public class EACException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49890a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49890a;
    }
}
