package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
/* loaded from: classes4.dex */
public interface sl<T> {

    /* loaded from: classes4.dex */
    public static final class a<T> implements sl<T> {

        /* renamed from: a  reason: collision with root package name */
        private final IronSourceError f27625a;

        public a(IronSourceError error) {
            kotlin.jvm.internal.r.g(error, "error");
            this.f27625a = error;
        }

        public final IronSourceError a() {
            return this.f27625a;
        }

        public final IronSourceError b() {
            return this.f27625a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && kotlin.jvm.internal.r.b(this.f27625a, ((a) obj).f27625a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f27625a.hashCode();
        }

        public String toString() {
            return "Failure(error=" + this.f27625a + ')';
        }

        public final a<T> a(IronSourceError error) {
            kotlin.jvm.internal.r.g(error, "error");
            return new a<>(error);
        }

        public static /* synthetic */ a a(a aVar, IronSourceError ironSourceError, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                ironSourceError = aVar.f27625a;
            }
            return aVar.a(ironSourceError);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b<T> implements sl<T> {

        /* renamed from: a  reason: collision with root package name */
        private final T f27626a;

        public b(T t10) {
            this.f27626a = t10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ b a(b bVar, Object obj, int i10, Object obj2) {
            if ((i10 & 1) != 0) {
                obj = bVar.f27626a;
            }
            return bVar.a(obj);
        }

        public final T b() {
            return this.f27626a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && kotlin.jvm.internal.r.b(this.f27626a, ((b) obj).f27626a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            T t10 = this.f27626a;
            if (t10 == null) {
                return 0;
            }
            return t10.hashCode();
        }

        public String toString() {
            return "Success(value=" + this.f27626a + ')';
        }

        public final b<T> a(T t10) {
            return new b<>(t10);
        }

        public final T a() {
            return this.f27626a;
        }
    }
}
