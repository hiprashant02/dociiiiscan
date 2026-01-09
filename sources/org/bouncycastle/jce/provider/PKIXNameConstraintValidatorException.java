package org.bouncycastle.jce.provider;
/* loaded from: classes5.dex */
public class PKIXNameConstraintValidatorException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49903a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49903a;
    }
}
