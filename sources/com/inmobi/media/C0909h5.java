package com.inmobi.media;

import java.util.ArrayList;
/* renamed from: com.inmobi.media.h5  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0909h5 extends kotlin.jvm.internal.s implements jk.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f22521a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0909h5(ArrayList arrayList) {
        super(1);
        this.f22521a = arrayList;
    }

    @Override // jk.l
    public final Object invoke(Object obj) {
        D5 it2 = (D5) obj;
        kotlin.jvm.internal.r.g(it2, "it");
        this.f22521a.add(new H5(it2));
        return xj.e0.f54843a;
    }
}
