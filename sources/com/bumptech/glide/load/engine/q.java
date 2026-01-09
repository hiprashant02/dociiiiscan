package com.bumptech.glide.load.engine;

import java.util.HashMap;
import java.util.Map;
/* compiled from: Jobs.java */
/* loaded from: classes.dex */
final class q {

    /* renamed from: a  reason: collision with root package name */
    private final Map<b3.b, k<?>> f9760a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map<b3.b, k<?>> f9761b = new HashMap();

    private Map<b3.b, k<?>> b(boolean z10) {
        if (z10) {
            return this.f9761b;
        }
        return this.f9760a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k<?> a(b3.b bVar, boolean z10) {
        return b(z10).get(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(b3.b bVar, k<?> kVar) {
        b(kVar.p()).put(bVar, kVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(b3.b bVar, k<?> kVar) {
        Map<b3.b, k<?>> b10 = b(kVar.p());
        if (kVar.equals(b10.get(bVar))) {
            b10.remove(bVar);
        }
    }
}
