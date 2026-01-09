package com.google.common.hash;
/* loaded from: classes3.dex */
enum Funnels$ByteArrayFunnel implements c<byte[]> {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "Funnels.byteArrayFunnel()";
    }

    public void funnel(byte[] bArr, i iVar) {
        iVar.a(bArr);
    }
}
