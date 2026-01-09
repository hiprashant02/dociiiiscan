package com.ironsource;

import com.ironsource.m3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes4.dex */
public interface j3 {

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final C0405a f24880a = new C0405a(null);

        /* renamed from: com.ironsource.j3$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C0405a {
            private C0405a() {
            }

            public /* synthetic */ C0405a(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final j3 a() {
                return new b(406, new ArrayList());
            }

            public final j3 b(n3... entity) {
                List o10;
                kotlin.jvm.internal.r.g(entity, "entity");
                o10 = yj.r.o(Arrays.copyOf(entity, entity.length));
                return new b(404, o10);
            }

            public final j3 c(n3... entity) {
                List o10;
                kotlin.jvm.internal.r.g(entity, "entity");
                o10 = yj.r.o(Arrays.copyOf(entity, entity.length));
                return new b(409, o10);
            }

            public final j3 d(n3... entity) {
                List o10;
                kotlin.jvm.internal.r.g(entity, "entity");
                o10 = yj.r.o(Arrays.copyOf(entity, entity.length));
                return new b(401, o10);
            }

            public final j3 e(n3... entity) {
                List o10;
                kotlin.jvm.internal.r.g(entity, "entity");
                o10 = yj.r.o(Arrays.copyOf(entity, entity.length));
                return new b(408, o10);
            }

            public final j3 f(n3... entity) {
                List o10;
                kotlin.jvm.internal.r.g(entity, "entity");
                o10 = yj.r.o(Arrays.copyOf(entity, entity.length));
                return new b(405, o10);
            }

            public final j3 a(m3.j errorCode, m3.k errorReason) {
                List o10;
                kotlin.jvm.internal.r.g(errorCode, "errorCode");
                kotlin.jvm.internal.r.g(errorReason, "errorReason");
                o10 = yj.r.o(errorCode, errorReason);
                return new b(403, o10);
            }

            public final j3 a(boolean z10) {
                return z10 ? new b(410, new ArrayList()) : new b(411, new ArrayList());
            }

            public final j3 a(n3... entity) {
                List o10;
                kotlin.jvm.internal.r.g(entity, "entity");
                o10 = yj.r.o(Arrays.copyOf(entity, entity.length));
                return new b(407, o10);
            }
        }

        /* loaded from: classes4.dex */
        public static final class b {

            /* renamed from: a  reason: collision with root package name */
            public static final b f24881a = new b();

            /* renamed from: b  reason: collision with root package name */
            public static final int f24882b = 401;

            /* renamed from: c  reason: collision with root package name */
            public static final int f24883c = 403;

            /* renamed from: d  reason: collision with root package name */
            public static final int f24884d = 404;

            /* renamed from: e  reason: collision with root package name */
            public static final int f24885e = 405;

            /* renamed from: f  reason: collision with root package name */
            public static final int f24886f = 406;

            /* renamed from: g  reason: collision with root package name */
            public static final int f24887g = 407;

            /* renamed from: h  reason: collision with root package name */
            public static final int f24888h = 408;

            /* renamed from: i  reason: collision with root package name */
            public static final int f24889i = 409;

            /* renamed from: j  reason: collision with root package name */
            public static final int f24890j = 410;

            /* renamed from: k  reason: collision with root package name */
            public static final int f24891k = 411;

            private b() {
            }
        }

        public static final j3 a() {
            return f24880a.a();
        }

        public static final j3 b(n3... n3VarArr) {
            return f24880a.b(n3VarArr);
        }

        public static final j3 c(n3... n3VarArr) {
            return f24880a.c(n3VarArr);
        }

        public static final j3 d(n3... n3VarArr) {
            return f24880a.d(n3VarArr);
        }

        public static final j3 e(n3... n3VarArr) {
            return f24880a.e(n3VarArr);
        }

        public static final j3 f(n3... n3VarArr) {
            return f24880a.f(n3VarArr);
        }

        public static final j3 a(m3.j jVar, m3.k kVar) {
            return f24880a.a(jVar, kVar);
        }

        public static final j3 a(boolean z10) {
            return f24880a.a(z10);
        }

        public static final j3 a(n3... n3VarArr) {
            return f24880a.a(n3VarArr);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements j3 {

        /* renamed from: a  reason: collision with root package name */
        private final int f24892a;

        /* renamed from: b  reason: collision with root package name */
        private final List<n3> f24893b;

        public b(int i10, List<n3> arrayList) {
            kotlin.jvm.internal.r.g(arrayList, "arrayList");
            this.f24892a = i10;
            this.f24893b = arrayList;
        }

        @Override // com.ironsource.j3
        public void a(q3 analytics) {
            kotlin.jvm.internal.r.g(analytics, "analytics");
            analytics.a(this.f24892a, this.f24893b);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public static final a f24894a = new a(null);

        /* loaded from: classes4.dex */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final j3 a() {
                return new b(201, new ArrayList());
            }

            public final j3 b() {
                return new b(206, new ArrayList());
            }

            public final j3 a(m3.j errorCode, m3.k errorReason, m3.f duration) {
                List o10;
                kotlin.jvm.internal.r.g(errorCode, "errorCode");
                kotlin.jvm.internal.r.g(errorReason, "errorReason");
                kotlin.jvm.internal.r.g(duration, "duration");
                o10 = yj.r.o(errorCode, errorReason, duration);
                return new b(203, o10);
            }

            public final j3 a(m3.l ext1) {
                List o10;
                kotlin.jvm.internal.r.g(ext1, "ext1");
                o10 = yj.r.o(ext1);
                return new b(207, o10);
            }

            public final j3 a(n3 duration) {
                List o10;
                kotlin.jvm.internal.r.g(duration, "duration");
                o10 = yj.r.o(duration);
                return new b(202, o10);
            }

            public final j3 a(n3... entity) {
                List o10;
                kotlin.jvm.internal.r.g(entity, "entity");
                o10 = yj.r.o(Arrays.copyOf(entity, entity.length));
                return new b(204, o10);
            }
        }

        /* loaded from: classes4.dex */
        public static final class b {

            /* renamed from: a  reason: collision with root package name */
            public static final b f24895a = new b();

            /* renamed from: b  reason: collision with root package name */
            public static final int f24896b = 201;

            /* renamed from: c  reason: collision with root package name */
            public static final int f24897c = 202;

            /* renamed from: d  reason: collision with root package name */
            public static final int f24898d = 203;

            /* renamed from: e  reason: collision with root package name */
            public static final int f24899e = 204;

            /* renamed from: f  reason: collision with root package name */
            public static final int f24900f = 205;

            /* renamed from: g  reason: collision with root package name */
            public static final int f24901g = 206;

            /* renamed from: h  reason: collision with root package name */
            public static final int f24902h = 207;

            private b() {
            }
        }

        public static final j3 a() {
            return f24894a.a();
        }

        public static final j3 b() {
            return f24894a.b();
        }

        public static final j3 a(m3.j jVar, m3.k kVar, m3.f fVar) {
            return f24894a.a(jVar, kVar, fVar);
        }

        public static final j3 a(m3.l lVar) {
            return f24894a.a(lVar);
        }

        public static final j3 a(n3 n3Var) {
            return f24894a.a(n3Var);
        }

        public static final j3 a(n3... n3VarArr) {
            return f24894a.a(n3VarArr);
        }
    }

    /* loaded from: classes4.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public static final a f24903a = new a(null);

        /* loaded from: classes4.dex */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final j3 a() {
                return new b(101, new ArrayList());
            }

            public final j3 b() {
                return new b(112, new ArrayList());
            }

            public final b c() {
                return new b(105, new ArrayList());
            }

            public final j3 a(m3.f duration) {
                List o10;
                kotlin.jvm.internal.r.g(duration, "duration");
                o10 = yj.r.o(duration);
                return new b(103, o10);
            }

            public final j3 b(n3... entity) {
                List o10;
                kotlin.jvm.internal.r.g(entity, "entity");
                o10 = yj.r.o(Arrays.copyOf(entity, entity.length));
                return new b(110, o10);
            }

            public final j3 a(m3.j errorCode, m3.k errorReason) {
                List o10;
                kotlin.jvm.internal.r.g(errorCode, "errorCode");
                kotlin.jvm.internal.r.g(errorReason, "errorReason");
                o10 = yj.r.o(errorCode, errorReason);
                return new b(109, o10);
            }

            public final j3 a(m3.j errorCode, m3.k errorReason, m3.f duration, m3.l loaderState) {
                List o10;
                kotlin.jvm.internal.r.g(errorCode, "errorCode");
                kotlin.jvm.internal.r.g(errorReason, "errorReason");
                kotlin.jvm.internal.r.g(duration, "duration");
                kotlin.jvm.internal.r.g(loaderState, "loaderState");
                o10 = yj.r.o(errorCode, errorReason, duration, loaderState);
                return new b(104, o10);
            }

            public final j3 a(n3 ext1) {
                List o10;
                kotlin.jvm.internal.r.g(ext1, "ext1");
                o10 = yj.r.o(ext1);
                return new b(111, o10);
            }

            public final j3 a(n3... entity) {
                List o10;
                kotlin.jvm.internal.r.g(entity, "entity");
                o10 = yj.r.o(Arrays.copyOf(entity, entity.length));
                return new b(102, o10);
            }
        }

        /* loaded from: classes4.dex */
        public static final class b {

            /* renamed from: a  reason: collision with root package name */
            public static final b f24904a = new b();

            /* renamed from: b  reason: collision with root package name */
            public static final int f24905b = 101;

            /* renamed from: c  reason: collision with root package name */
            public static final int f24906c = 102;

            /* renamed from: d  reason: collision with root package name */
            public static final int f24907d = 103;

            /* renamed from: e  reason: collision with root package name */
            public static final int f24908e = 104;

            /* renamed from: f  reason: collision with root package name */
            public static final int f24909f = 105;

            /* renamed from: g  reason: collision with root package name */
            public static final int f24910g = 109;

            /* renamed from: h  reason: collision with root package name */
            public static final int f24911h = 110;

            /* renamed from: i  reason: collision with root package name */
            public static final int f24912i = 111;

            /* renamed from: j  reason: collision with root package name */
            public static final int f24913j = 112;

            private b() {
            }
        }

        public static final j3 a() {
            return f24903a.a();
        }

        public static final j3 b() {
            return f24903a.b();
        }

        public static final b c() {
            return f24903a.c();
        }

        public static final j3 a(m3.f fVar) {
            return f24903a.a(fVar);
        }

        public static final j3 b(n3... n3VarArr) {
            return f24903a.b(n3VarArr);
        }

        public static final j3 a(m3.j jVar, m3.k kVar) {
            return f24903a.a(jVar, kVar);
        }

        public static final j3 a(m3.j jVar, m3.k kVar, m3.f fVar, m3.l lVar) {
            return f24903a.a(jVar, kVar, fVar, lVar);
        }

        public static final j3 a(n3 n3Var) {
            return f24903a.a(n3Var);
        }

        public static final j3 a(n3... n3VarArr) {
            return f24903a.a(n3VarArr);
        }
    }

    void a(q3 q3Var);
}
