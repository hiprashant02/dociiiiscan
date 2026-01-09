package com.google.zxing.qrcode.decoder;

import com.google.zxing.j;
/* compiled from: QRCodeDecoderMetaData.java */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f20516a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(boolean z10) {
        this.f20516a = z10;
    }

    public void a(j[] jVarArr) {
        if (this.f20516a && jVarArr != null && jVarArr.length >= 3) {
            j jVar = jVarArr[0];
            jVarArr[0] = jVarArr[2];
            jVarArr[2] = jVar;
        }
    }
}
