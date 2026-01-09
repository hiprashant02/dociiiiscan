package com.ironsource;

import com.ironsource.av;
/* loaded from: classes4.dex */
public interface yu {

    /* loaded from: classes4.dex */
    public interface a {
        void a();
    }

    /* loaded from: classes4.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private long f28568a;

        /* renamed from: b  reason: collision with root package name */
        private long f28569b;

        public final long a() {
            return this.f28569b;
        }

        public final long b() {
            return this.f28568a;
        }

        public final void a(long j10) {
            this.f28569b = j10;
        }

        public final void b(long j10) {
            this.f28568a = j10;
        }
    }

    /* loaded from: classes4.dex */
    public interface c {
        yu a(b bVar);
    }

    /* loaded from: classes4.dex */
    public static final class d implements c {
        @Override // com.ironsource.yu.c
        public yu a(b timerConfig) {
            kotlin.jvm.internal.r.g(timerConfig, "timerConfig");
            return new e(new av(timerConfig.b()));
        }
    }

    /* loaded from: classes4.dex */
    private static final class e implements yu {

        /* renamed from: a  reason: collision with root package name */
        private final av f28570a;

        /* loaded from: classes4.dex */
        public static final class a implements av.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ a f28571a;

            a(a aVar) {
                this.f28571a = aVar;
            }

            @Override // com.ironsource.av.a
            public void a() {
                this.f28571a.a();
            }
        }

        public e(av timer) {
            kotlin.jvm.internal.r.g(timer, "timer");
            this.f28570a = timer;
        }

        @Override // com.ironsource.yu
        public void a(a callback) {
            kotlin.jvm.internal.r.g(callback, "callback");
            this.f28570a.a((av.a) new a(callback));
        }

        @Override // com.ironsource.yu
        public void cancel() {
            this.f28570a.e();
        }
    }

    void a(a aVar);

    void cancel();
}
