package com.ironsource;

import com.ironsource.re;
import com.ironsource.ue;
import com.ironsource.yu;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes4.dex */
public interface h9 {

    /* renamed from: a  reason: collision with root package name */
    public static final c f24648a = c.f24655a;

    /* loaded from: classes4.dex */
    public static final class a implements h9 {

        /* renamed from: b  reason: collision with root package name */
        private final qe f24649b;

        /* renamed from: c  reason: collision with root package name */
        private final yu f24650c;

        /* renamed from: d  reason: collision with root package name */
        private final AtomicBoolean f24651d;

        /* renamed from: com.ironsource.h9$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C0402a implements yu.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ d f24652a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ a f24653b;

            C0402a(d dVar, a aVar) {
                this.f24652a = dVar;
                this.f24653b = aVar;
            }

            @Override // com.ironsource.yu.a
            public void a() {
                this.f24652a.a(new ue.a(new re.a(this.f24653b.f24649b.b())));
                this.f24653b.f24651d.set(false);
            }
        }

        public a(qe config, yu timer) {
            kotlin.jvm.internal.r.g(config, "config");
            kotlin.jvm.internal.r.g(timer, "timer");
            this.f24649b = config;
            this.f24650c = timer;
            this.f24651d = new AtomicBoolean(false);
        }

        @Override // com.ironsource.h9
        public synchronized void a() {
            this.f24650c.cancel();
            this.f24651d.set(false);
        }

        @Override // com.ironsource.h9
        public synchronized void a(d callback) {
            kotlin.jvm.internal.r.g(callback, "callback");
            if (this.f24651d.compareAndSet(false, true)) {
                this.f24650c.a(new C0402a(callback, this));
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements h9 {

        /* renamed from: b  reason: collision with root package name */
        public static final b f24654b = new b();

        private b() {
        }

        @Override // com.ironsource.h9
        public void a() {
        }

        @Override // com.ironsource.h9
        public void a(d callback) {
            kotlin.jvm.internal.r.g(callback, "callback");
        }
    }

    /* loaded from: classes4.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ c f24655a = new c();

        private c() {
        }

        public final h9 a() {
            return b.f24654b;
        }

        public final h9 a(se featureFlag) {
            kotlin.jvm.internal.r.g(featureFlag, "featureFlag");
            if (featureFlag.c()) {
                pe peVar = new pe(featureFlag);
                yu.b bVar = new yu.b();
                bVar.b(peVar.a());
                bVar.a(peVar.a());
                return new a(peVar, new yu.d().a(bVar));
            }
            return b.f24654b;
        }
    }

    /* loaded from: classes4.dex */
    public interface d {
        void a(ue ueVar);
    }

    static h9 a(se seVar) {
        return f24648a.a(seVar);
    }

    void a();

    void a(d dVar);
}
