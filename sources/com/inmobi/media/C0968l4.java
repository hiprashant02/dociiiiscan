package com.inmobi.media;

import java.util.concurrent.ScheduledThreadPoolExecutor;
/* renamed from: com.inmobi.media.l4  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0968l4 extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public static final C0968l4 f22657a = new C0968l4();

    public C0968l4() {
        super(0);
    }

    @Override // jk.a
    public final Object invoke() {
        return new ScheduledThreadPoolExecutor(AbstractC0983m4.f22705a, new ThreadFactoryC1029p5("ExecutorProvider.normal"));
    }
}
