package el;

import java.util.Iterator;
import kotlin.jvm.internal.r;
/* compiled from: SerialDescriptor.kt */
/* loaded from: classes5.dex */
public final class h {

    /* compiled from: SerialDescriptor.kt */
    /* loaded from: classes5.dex */
    public static final class a implements Iterator<f>, kk.a {

        /* renamed from: a  reason: collision with root package name */
        private int f42169a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f f42170b;

        a(f fVar) {
            this.f42170b = fVar;
            this.f42169a = fVar.e();
        }

        @Override // java.util.Iterator
        /* renamed from: a */
        public f next() {
            f fVar = this.f42170b;
            int e10 = fVar.e();
            int i10 = this.f42169a;
            this.f42169a = i10 - 1;
            return fVar.h(e10 - i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f42169a > 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* compiled from: SerialDescriptor.kt */
    /* loaded from: classes5.dex */
    public static final class b implements Iterator<String>, kk.a {

        /* renamed from: a  reason: collision with root package name */
        private int f42171a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f f42172b;

        b(f fVar) {
            this.f42172b = fVar;
            this.f42171a = fVar.e();
        }

        @Override // java.util.Iterator
        /* renamed from: a */
        public String next() {
            f fVar = this.f42172b;
            int e10 = fVar.e();
            int i10 = this.f42171a;
            this.f42171a = i10 - 1;
            return fVar.f(e10 - i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f42171a > 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* compiled from: Iterables.kt */
    /* loaded from: classes5.dex */
    public static final class c implements Iterable<f>, kk.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f42173a;

        public c(f fVar) {
            this.f42173a = fVar;
        }

        @Override // java.lang.Iterable
        public Iterator<f> iterator() {
            return new a(this.f42173a);
        }
    }

    /* compiled from: Iterables.kt */
    /* loaded from: classes5.dex */
    public static final class d implements Iterable<String>, kk.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f42174a;

        public d(f fVar) {
            this.f42174a = fVar;
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return new b(this.f42174a);
        }
    }

    public static final Iterable<f> a(f fVar) {
        r.g(fVar, "<this>");
        return new c(fVar);
    }

    public static final Iterable<String> b(f fVar) {
        r.g(fVar, "<this>");
        return new d(fVar);
    }
}
