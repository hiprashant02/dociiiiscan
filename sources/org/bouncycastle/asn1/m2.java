package org.bouncycastle.asn1;

import java.io.InputStream;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public abstract class m2 extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    protected final InputStream f49791a;

    /* renamed from: b  reason: collision with root package name */
    private int f49792b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m2(InputStream inputStream, int i10) {
        this.f49791a = inputStream;
        this.f49792b = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f49792b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(boolean z10) {
        InputStream inputStream = this.f49791a;
        if (inputStream instanceof j2) {
            ((j2) inputStream).f(z10);
        }
    }
}
