package com.inmobi.media;

import java.util.Iterator;
/* loaded from: classes4.dex */
public final class Q4 extends kotlin.properties.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ R4 f21904a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q4(I9 i92, R4 r42) {
        super(i92);
        this.f21904a = r42;
    }

    @Override // kotlin.properties.b
    public final void afterChange(pk.j property, Object obj, Object obj2) {
        kotlin.jvm.internal.r.g(property, "property");
        I9 i92 = (I9) obj2;
        if (J9.a((I9) obj) != J9.a(i92)) {
            Iterator it2 = this.f21904a.f21926b.iterator();
            while (it2.hasNext()) {
                ((L9) it2.next()).a(i92);
            }
        }
    }
}
