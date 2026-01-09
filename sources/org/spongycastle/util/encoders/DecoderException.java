package org.spongycastle.util.encoders;
/* loaded from: classes5.dex */
public class DecoderException extends IllegalStateException {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49940a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49940a;
    }
}
