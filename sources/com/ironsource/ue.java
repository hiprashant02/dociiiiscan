package com.ironsource;
/* loaded from: classes4.dex */
public interface ue {

    /* loaded from: classes4.dex */
    public static final class a implements ue {

        /* renamed from: a  reason: collision with root package name */
        private final re f27954a;

        public a(re failure) {
            kotlin.jvm.internal.r.g(failure, "failure");
            this.f27954a = failure;
        }

        public final re a() {
            return this.f27954a;
        }

        public final re b() {
            return this.f27954a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && kotlin.jvm.internal.r.b(this.f27954a, ((a) obj).f27954a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f27954a.hashCode();
        }

        public String toString() {
            return "Failure(failure=" + this.f27954a + ')';
        }

        public final a a(re failure) {
            kotlin.jvm.internal.r.g(failure, "failure");
            return new a(failure);
        }

        public static /* synthetic */ a a(a aVar, re reVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                reVar = aVar.f27954a;
            }
            return aVar.a(reVar);
        }

        @Override // com.ironsource.ue
        public void a(ve handler) {
            kotlin.jvm.internal.r.g(handler, "handler");
            handler.a(this.f27954a);
        }
    }

    default void a(ve handler) {
        kotlin.jvm.internal.r.g(handler, "handler");
    }
}
