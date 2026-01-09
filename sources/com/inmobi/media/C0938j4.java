package com.inmobi.media;

import java.util.concurrent.ScheduledThreadPoolExecutor;
/* renamed from: com.inmobi.media.j4  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0938j4 extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public static final C0938j4 f22607a = new C0938j4();

    public C0938j4() {
        super(0);
    }

    @Override // jk.a
    public final Object invoke() {
        int i10 = AbstractC0983m4.f22705a;
        return new ScheduledThreadPoolExecutor(5, new ThreadFactoryC1029p5("ExecutorProvider.high"));
    }
}
