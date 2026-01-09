package com.ironsource;

import com.ironsource.sdk.utils.IronSourceStorageUtils;
import xj.p;
/* loaded from: classes4.dex */
public interface hb<T> extends qo {
    String b();

    void b(oh ohVar);

    xc c();

    default boolean h() {
        return j().exists();
    }

    jk.l<xj.p<? extends T>, xj.e0> i();

    oh j();

    pf k();

    default void l() {
        k().a(this);
        if (j().exists()) {
            IronSourceStorageUtils.deleteFile(j());
        }
        try {
            k().a(j(), c().value(), 5, 5);
        } catch (Exception e10) {
            o9.d().a(e10);
            jk.l<xj.p<? extends T>, xj.e0> i10 = i();
            p.a aVar = xj.p.f54856b;
            i10.invoke(xj.p.a(xj.p.b(xj.q.a(e10))));
        }
    }
}
