package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.NotFoundException;
/* compiled from: AI013x0xDecoder.java */
/* loaded from: classes2.dex */
abstract class f extends i {
    /* JADX INFO: Access modifiers changed from: package-private */
    public f(he.a aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.j
    public String d() {
        if (c().l() == 60) {
            StringBuilder sb2 = new StringBuilder();
            f(sb2, 5);
            j(sb2, 45, 15);
            return sb2.toString();
        }
        throw NotFoundException.a();
    }
}
