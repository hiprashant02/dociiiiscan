package com.inmobi.media;

import android.os.HandlerThread;
import android.os.Looper;
import java.util.LinkedHashMap;
/* loaded from: classes4.dex */
public final class H2 extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public static final H2 f21533a = new H2();

    public H2() {
        super(0);
    }

    @Override // jk.a
    public final Object invoke() {
        LinkedHashMap linkedHashMap = K2.f21604a;
        HandlerThread handlerThread = new HandlerThread(K2.b());
        AbstractC1043q4.a(handlerThread, K2.b());
        Looper looper = handlerThread.getLooper();
        kotlin.jvm.internal.r.f(looper, "getLooper(...)");
        return new E2(looper);
    }
}
