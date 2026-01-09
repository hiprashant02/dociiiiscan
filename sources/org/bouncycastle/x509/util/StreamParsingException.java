package org.bouncycastle.x509.util;
/* loaded from: classes5.dex */
public class StreamParsingException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    Throwable f49924a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49924a;
    }
}
