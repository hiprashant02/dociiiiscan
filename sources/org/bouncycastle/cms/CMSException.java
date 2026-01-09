package org.bouncycastle.cms;
/* loaded from: classes5.dex */
public class CMSException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    Exception f49865a;

    public CMSException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49865a;
    }

    public CMSException(String str, Exception exc) {
        super(str);
        this.f49865a = exc;
    }
}
