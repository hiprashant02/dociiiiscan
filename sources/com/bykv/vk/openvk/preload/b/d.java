package com.bykv.vk.openvk.preload.b;

import java.util.concurrent.atomic.AtomicLong;
/* compiled from: Interceptor.java */
/* loaded from: classes.dex */
public abstract class d<IN, OUT> {

    /* renamed from: d  reason: collision with root package name */
    private static AtomicLong f10340d = new AtomicLong();

    /* renamed from: a  reason: collision with root package name */
    d f10341a;

    /* renamed from: b  reason: collision with root package name */
    IN f10342b;

    /* renamed from: c  reason: collision with root package name */
    OUT f10343c;

    /* renamed from: e  reason: collision with root package name */
    private com.bykv.vk.openvk.preload.b.b.a f10344e;

    /* renamed from: f  reason: collision with root package name */
    private b f10345f;

    /* renamed from: g  reason: collision with root package name */
    private long f10346g;

    public abstract Object a(b<OUT> bVar, IN in2);

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Object... objArr) {
    }

    public final long b() {
        return this.f10346g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c() {
        com.bykv.vk.openvk.preload.b.b.a aVar = this.f10344e;
        if (aVar == null) {
            return;
        }
        aVar.a(this.f10345f, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void d() {
        com.bykv.vk.openvk.preload.b.b.a aVar = this.f10344e;
        if (aVar == null) {
            return;
        }
        aVar.c(this.f10345f, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void e() {
        com.bykv.vk.openvk.preload.b.b.a aVar = this.f10344e;
        if (aVar == null) {
            return;
        }
        aVar.b(this.f10345f, this);
    }

    public final OUT f() {
        return this.f10343c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(b bVar, d dVar, IN in2, com.bykv.vk.openvk.preload.b.b.a aVar, Object[] objArr) {
        this.f10345f = new c(bVar);
        this.f10341a = dVar;
        this.f10342b = in2;
        this.f10344e = aVar;
        if (dVar != null) {
            this.f10346g = dVar.f10346g;
        } else {
            long andIncrement = f10340d.getAndIncrement();
            this.f10346g = andIncrement;
            if (andIncrement < 0) {
                throw new RuntimeException("Pipeline ID use up!");
            }
        }
        a(objArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(Throwable th2) {
        com.bykv.vk.openvk.preload.b.b.a aVar = this.f10344e;
        if (aVar == null) {
            return;
        }
        aVar.a(this.f10345f, this, th2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c(Throwable th2) {
        com.bykv.vk.openvk.preload.b.b.a aVar = this.f10344e;
        if (aVar == null) {
            return;
        }
        aVar.b(this.f10345f, this, th2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void d(Throwable th2) {
        com.bykv.vk.openvk.preload.b.b.a aVar = this.f10344e;
        if (aVar == null) {
            return;
        }
        aVar.c(this.f10345f, this, th2);
    }
}
