package org.bouncycastle.tsp.ers;
/* loaded from: classes5.dex */
public class ERSException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private final Throwable f49914a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49914a;
    }
}
