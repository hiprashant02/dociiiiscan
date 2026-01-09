package org.spongycastle.asn1;
/* loaded from: classes5.dex */
public class ASN1ParsingException extends IllegalStateException {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f49933a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49933a;
    }
}
