package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.NotFoundException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AI01392xDecoder.java */
/* loaded from: classes2.dex */
public final class c extends h {
    /* JADX INFO: Access modifiers changed from: package-private */
    public c(he.a aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.j
    public String d() {
        if (c().l() >= 48) {
            StringBuilder sb2 = new StringBuilder();
            f(sb2, 8);
            int f10 = b().f(48, 2);
            sb2.append("(392");
            sb2.append(f10);
            sb2.append(')');
            sb2.append(b().c(50, null).b());
            return sb2.toString();
        }
        throw NotFoundException.a();
    }
}
