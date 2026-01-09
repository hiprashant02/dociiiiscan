package com.google.zxing.oned.rss.expanded.decoders;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AI01320xDecoder.java */
/* loaded from: classes2.dex */
public final class b extends f {
    /* JADX INFO: Access modifiers changed from: package-private */
    public b(he.a aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.i
    protected void h(StringBuilder sb2, int i10) {
        if (i10 < 10000) {
            sb2.append("(3202)");
        } else {
            sb2.append("(3203)");
        }
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.i
    protected int i(int i10) {
        if (i10 < 10000) {
            return i10;
        }
        return i10 - 10000;
    }
}
