package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
/* renamed from: com.inmobi.media.m5  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0984m5 extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public static final C0984m5 f22709a = new C0984m5();

    public C0984m5() {
        super(0);
    }

    @Override // jk.a
    public final Object invoke() {
        Context d10 = Kb.d();
        if (d10 != null) {
            ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
            return AbstractC0850d6.a(d10, "inmobi_store");
        }
        return null;
    }
}
