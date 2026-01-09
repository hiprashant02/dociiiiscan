package com.inmobi.media;

import java.util.concurrent.ThreadFactory;
/* renamed from: com.inmobi.media.p5  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class ThreadFactoryC1029p5 implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f22817a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22818b;

    public ThreadFactoryC1029p5(String name, boolean z10) {
        kotlin.jvm.internal.r.g(name, "name");
        this.f22817a = z10;
        this.f22818b = AbstractC0889g0.a("TIM-", name);
    }

    public final boolean a() {
        return this.f22817a;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable r10) {
        kotlin.jvm.internal.r.g(r10, "r");
        try {
            Thread thread = new Thread(r10, this.f22818b);
            thread.setDaemon(this.f22817a);
            return thread;
        } catch (InternalError e10) {
            e10.toString();
            return null;
        }
    }

    public /* synthetic */ ThreadFactoryC1029p5(String str, boolean z10, int i10, kotlin.jvm.internal.j jVar) {
        this(str, (i10 & 2) != 0 ? false : z10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThreadFactoryC1029p5(String name) {
        this(name, false);
        kotlin.jvm.internal.r.g(name, "name");
    }
}
