package com.inmobi.media;

import android.content.Context;
import com.ironsource.b9;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public final class Ha extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public static final Ha f21541a = new Ha();

    public Ha() {
        super(0);
    }

    @Override // jk.a
    public final Object invoke() {
        ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
        Context d10 = Kb.d();
        kotlin.jvm.internal.r.d(d10);
        C0865e6 a10 = AbstractC0850d6.a(d10, "default");
        kotlin.jvm.internal.r.g("enableImraidLogs", b9.h.W);
        return Boolean.valueOf(a10.f22432a.getBoolean("enableImraidLogs", false));
    }
}
