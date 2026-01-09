package org.bouncycastle.tsp;
/* loaded from: classes5.dex */
public class TSPException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    Throwable f49912a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49912a;
    }
}
