package org.bouncycastle.cms;
/* loaded from: classes5.dex */
public class CMSRuntimeException extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    Exception f49866a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49866a;
    }
}
