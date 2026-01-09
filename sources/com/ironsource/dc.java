package com.ironsource;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
/* loaded from: classes4.dex */
public interface dc<T> {

    /* loaded from: classes4.dex */
    public static final class a<T> implements dc<T> {

        /* renamed from: a  reason: collision with root package name */
        private final ArrayList<T> f23988a;

        /* renamed from: b  reason: collision with root package name */
        private final ArrayList<T> f23989b;

        public a(ArrayList<T> a10, ArrayList<T> b10) {
            kotlin.jvm.internal.r.g(a10, "a");
            kotlin.jvm.internal.r.g(b10, "b");
            this.f23988a = a10;
            this.f23989b = b10;
        }

        @Override // com.ironsource.dc
        public boolean contains(T t10) {
            if (!this.f23988a.contains(t10) && !this.f23989b.contains(t10)) {
                return false;
            }
            return true;
        }

        @Override // com.ironsource.dc
        public int size() {
            return this.f23988a.size() + this.f23989b.size();
        }

        @Override // com.ironsource.dc
        public List<T> value() {
            List<T> W;
            W = yj.z.W(this.f23988a, this.f23989b);
            return W;
        }
    }

    /* loaded from: classes4.dex */
    public static final class b<T> implements dc<T> {

        /* renamed from: a  reason: collision with root package name */
        private final dc<T> f23990a;

        /* renamed from: b  reason: collision with root package name */
        private final Comparator<T> f23991b;

        public b(dc<T> collection, Comparator<T> comparator) {
            kotlin.jvm.internal.r.g(collection, "collection");
            kotlin.jvm.internal.r.g(comparator, "comparator");
            this.f23990a = collection;
            this.f23991b = comparator;
        }

        @Override // com.ironsource.dc
        public boolean contains(T t10) {
            return this.f23990a.contains(t10);
        }

        @Override // com.ironsource.dc
        public int size() {
            return this.f23990a.size();
        }

        @Override // com.ironsource.dc
        public List<T> value() {
            List<T> c02;
            c02 = yj.z.c0(this.f23990a.value(), this.f23991b);
            return c02;
        }
    }

    /* loaded from: classes4.dex */
    public static final class c<T> implements dc<T> {

        /* renamed from: a  reason: collision with root package name */
        private final int f23992a;

        /* renamed from: b  reason: collision with root package name */
        private final List<T> f23993b;

        public c(dc<T> collection, int i10) {
            kotlin.jvm.internal.r.g(collection, "collection");
            this.f23992a = i10;
            this.f23993b = collection.value();
        }

        public final List<T> a() {
            List<T> j10;
            int size = this.f23993b.size();
            int i10 = this.f23992a;
            if (size <= i10) {
                j10 = yj.r.j();
                return j10;
            }
            List<T> list = this.f23993b;
            return list.subList(i10, list.size());
        }

        public final List<T> b() {
            int d10;
            List<T> list = this.f23993b;
            d10 = ok.g.d(list.size(), this.f23992a);
            return list.subList(0, d10);
        }

        @Override // com.ironsource.dc
        public boolean contains(T t10) {
            return this.f23993b.contains(t10);
        }

        @Override // com.ironsource.dc
        public int size() {
            return this.f23993b.size();
        }

        @Override // com.ironsource.dc
        public List<T> value() {
            return this.f23993b;
        }
    }

    boolean contains(T t10);

    int size();

    List<T> value();
}
