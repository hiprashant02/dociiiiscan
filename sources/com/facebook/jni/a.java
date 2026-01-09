package com.facebook.jni;

import androidx.camera.view.i;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: DestructorThread.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: d  reason: collision with root package name */
    private static Thread f15916d;

    /* renamed from: b  reason: collision with root package name */
    private static d f15914b = new d(null);

    /* renamed from: c  reason: collision with root package name */
    private static ReferenceQueue f15915c = new ReferenceQueue();

    /* renamed from: a  reason: collision with root package name */
    private static c f15913a = new c();

    /* compiled from: DestructorThread.java */
    /* renamed from: com.facebook.jni.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0312a extends Thread {
        C0312a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    b bVar = (b) a.f15915c.remove();
                    bVar.e();
                    if (bVar.f15918b == null) {
                        a.f15914b.b();
                    }
                    c.b(bVar);
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* compiled from: DestructorThread.java */
    /* loaded from: classes2.dex */
    public static abstract class b extends PhantomReference<Object> {

        /* renamed from: a  reason: collision with root package name */
        private b f15917a;

        /* renamed from: b  reason: collision with root package name */
        private b f15918b;

        /* synthetic */ b(C0312a c0312a) {
            this();
        }

        abstract void e();

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(Object obj) {
            super(obj, a.f15915c);
            a.f15914b.a(this);
        }

        private b() {
            super(null, a.f15915c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DestructorThread.java */
    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private b f15919a;

        public c() {
            e eVar = new e(null);
            this.f15919a = eVar;
            ((b) eVar).f15917a = new e(null);
            this.f15919a.f15917a.f15918b = this.f15919a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(b bVar) {
            bVar.f15917a.f15918b = bVar.f15918b;
            bVar.f15918b.f15917a = bVar.f15917a;
        }

        public void c(b bVar) {
            bVar.f15917a = this.f15919a.f15917a;
            this.f15919a.f15917a = bVar;
            bVar.f15917a.f15918b = bVar;
            bVar.f15918b = this.f15919a;
        }
    }

    /* compiled from: DestructorThread.java */
    /* loaded from: classes2.dex */
    private static class e extends b {
        private e() {
            super((C0312a) null);
        }

        @Override // com.facebook.jni.a.b
        void e() {
            throw new IllegalStateException("Cannot destroy Terminus Destructor.");
        }

        /* synthetic */ e(C0312a c0312a) {
            this();
        }
    }

    static {
        C0312a c0312a = new C0312a("HybridData DestructorThread");
        f15916d = c0312a;
        c0312a.start();
    }

    /* compiled from: DestructorThread.java */
    /* loaded from: classes2.dex */
    private static class d {

        /* renamed from: a  reason: collision with root package name */
        private AtomicReference<b> f15920a;

        private d() {
            this.f15920a = new AtomicReference<>();
        }

        public void a(b bVar) {
            b bVar2;
            do {
                bVar2 = this.f15920a.get();
                bVar.f15917a = bVar2;
            } while (!i.a(this.f15920a, bVar2, bVar));
        }

        public void b() {
            b andSet = this.f15920a.getAndSet(null);
            while (andSet != null) {
                b bVar = andSet.f15917a;
                a.f15913a.c(andSet);
                andSet = bVar;
            }
        }

        /* synthetic */ d(C0312a c0312a) {
            this();
        }
    }
}
