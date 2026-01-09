package org.spongycastle.util.encoders;
/* loaded from: classes5.dex */
public class EncoderException extends IllegalStateException {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49941a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49941a;
    }
}
