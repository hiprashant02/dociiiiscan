package io.grpc;

import io.grpc.a;
import io.grpc.k0;
/* compiled from: InternalConfigSelector.java */
/* loaded from: classes5.dex */
public abstract class a0 {

    /* renamed from: a  reason: collision with root package name */
    public static final a.c<a0> f45275a = a.c.a("internal:io.grpc.config-selector");

    /* compiled from: InternalConfigSelector.java */
    /* loaded from: classes5.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final Status f45276a;

        /* renamed from: b  reason: collision with root package name */
        private final Object f45277b;

        /* renamed from: c  reason: collision with root package name */
        public g f45278c;

        /* compiled from: InternalConfigSelector.java */
        /* loaded from: classes5.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private Object f45279a;

            /* renamed from: b  reason: collision with root package name */
            private g f45280b;

            private a() {
            }

            public b a() {
                boolean z10;
                if (this.f45279a != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                com.google.common.base.o.u(z10, "config is not set");
                return new b(Status.f45239f, this.f45279a, this.f45280b);
            }

            public a b(Object obj) {
                this.f45279a = com.google.common.base.o.o(obj, "config");
                return this;
            }
        }

        public static a d() {
            return new a();
        }

        public Object a() {
            return this.f45277b;
        }

        public g b() {
            return this.f45278c;
        }

        public Status c() {
            return this.f45276a;
        }

        private b(Status status, Object obj, g gVar) {
            this.f45276a = (Status) com.google.common.base.o.o(status, "status");
            this.f45277b = obj;
            this.f45278c = gVar;
        }
    }

    public abstract b a(k0.f fVar);
}
