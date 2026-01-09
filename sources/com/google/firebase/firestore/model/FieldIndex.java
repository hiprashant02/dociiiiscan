package com.google.firebase.firestore.model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes2.dex */
public abstract class FieldIndex {

    /* renamed from: a */
    public static b f19088a = b.a(0, a.f19090a);

    /* renamed from: b */
    public static final Comparator<FieldIndex> f19089b = new n();

    /* loaded from: classes2.dex */
    public static abstract class Segment implements Comparable<Segment> {

        /* loaded from: classes2.dex */
        public enum Kind {
            ASCENDING,
            DESCENDING,
            CONTAINS
        }

        public static Segment b(p pVar, Kind kind) {
            return new d(pVar, kind);
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(Segment segment) {
            int compareTo = c().compareTo(segment.c());
            if (compareTo != 0) {
                return compareTo;
            }
            return d().compareTo(segment.d());
        }

        public abstract p c();

        public abstract Kind d();
    }

    /* loaded from: classes2.dex */
    public static abstract class a implements Comparable<a> {

        /* renamed from: a */
        public static final a f19090a = c(t.f19126b, k.c(), -1);

        /* renamed from: b */
        public static final Comparator<MutableDocument> f19091b = new o();

        public static a c(t tVar, k kVar, int i10) {
            return new com.google.firebase.firestore.model.b(tVar, kVar, i10);
        }

        public static a d(t tVar, int i10) {
            com.google.firebase.m mVar;
            long f10 = tVar.b().f();
            int e10 = tVar.b().e() + 1;
            if (e10 == 1.0E9d) {
                mVar = new com.google.firebase.m(f10 + 1, 0);
            } else {
                mVar = new com.google.firebase.m(f10, e10);
            }
            return c(new t(mVar), k.c(), i10);
        }

        public static a e(h hVar) {
            return c(hVar.k(), hVar.getKey(), -1);
        }

        public static /* synthetic */ int i(MutableDocument mutableDocument, MutableDocument mutableDocument2) {
            return e(mutableDocument).compareTo(e(mutableDocument2));
        }

        @Override // java.lang.Comparable
        /* renamed from: b */
        public int compareTo(a aVar) {
            int compareTo = h().compareTo(aVar.h());
            if (compareTo != 0) {
                return compareTo;
            }
            int compareTo2 = f().compareTo(aVar.f());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            return Integer.compare(g(), aVar.g());
        }

        public abstract k f();

        public abstract int g();

        public abstract t h();
    }

    /* loaded from: classes2.dex */
    public static abstract class b {
        public static b a(long j10, a aVar) {
            return new c(j10, aVar);
        }

        public static b b(long j10, t tVar, k kVar, int i10) {
            return a(j10, a.c(tVar, kVar, i10));
        }

        public abstract a c();

        public abstract long d();
    }

    public static FieldIndex b(int i10, String str, List<Segment> list, b bVar) {
        return new com.google.firebase.firestore.model.a(i10, str, list, bVar);
    }

    public static /* synthetic */ int i(FieldIndex fieldIndex, FieldIndex fieldIndex2) {
        int compareTo = fieldIndex.d().compareTo(fieldIndex2.d());
        if (compareTo != 0) {
            return compareTo;
        }
        Iterator<Segment> it2 = fieldIndex.h().iterator();
        Iterator<Segment> it3 = fieldIndex2.h().iterator();
        while (it2.hasNext() && it3.hasNext()) {
            int compareTo2 = it2.next().compareTo(it3.next());
            if (compareTo2 != 0) {
                return compareTo2;
            }
        }
        return Boolean.compare(it2.hasNext(), it3.hasNext());
    }

    public Segment c() {
        for (Segment segment : h()) {
            if (segment.d().equals(Segment.Kind.CONTAINS)) {
                return segment;
            }
        }
        return null;
    }

    public abstract String d();

    public List<Segment> e() {
        ArrayList arrayList = new ArrayList();
        for (Segment segment : h()) {
            if (!segment.d().equals(Segment.Kind.CONTAINS)) {
                arrayList.add(segment);
            }
        }
        return arrayList;
    }

    public abstract int f();

    public abstract b g();

    public abstract List<Segment> h();
}
