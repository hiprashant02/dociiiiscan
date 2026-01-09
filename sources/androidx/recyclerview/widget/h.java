package androidx.recyclerview.widget;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
/* compiled from: DiffUtil.java */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private static final Comparator<d> f6361a = new a();

    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    class a implements Comparator<d> {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(d dVar, d dVar2) {
            return dVar.f6364a - dVar2.f6364a;
        }
    }

    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static abstract class b {
        public abstract boolean areContentsTheSame(int i10, int i11);

        public abstract boolean areItemsTheSame(int i10, int i11);

        public Object getChangePayload(int i10, int i11) {
            return null;
        }

        public abstract int getNewListSize();

        public abstract int getOldListSize();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private final int[] f6362a;

        /* renamed from: b  reason: collision with root package name */
        private final int f6363b;

        c(int i10) {
            int[] iArr = new int[i10];
            this.f6362a = iArr;
            this.f6363b = iArr.length / 2;
        }

        int[] a() {
            return this.f6362a;
        }

        int b(int i10) {
            return this.f6362a[i10 + this.f6363b];
        }

        void c(int i10, int i11) {
            this.f6362a[i10 + this.f6363b] = i11;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public final int f6364a;

        /* renamed from: b  reason: collision with root package name */
        public final int f6365b;

        /* renamed from: c  reason: collision with root package name */
        public final int f6366c;

        d(int i10, int i11, int i12) {
            this.f6364a = i10;
            this.f6365b = i11;
            this.f6366c = i12;
        }

        int a() {
            return this.f6364a + this.f6366c;
        }

        int b() {
            return this.f6365b + this.f6366c;
        }
    }

    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        private final List<d> f6367a;

        /* renamed from: b  reason: collision with root package name */
        private final int[] f6368b;

        /* renamed from: c  reason: collision with root package name */
        private final int[] f6369c;

        /* renamed from: d  reason: collision with root package name */
        private final b f6370d;

        /* renamed from: e  reason: collision with root package name */
        private final int f6371e;

        /* renamed from: f  reason: collision with root package name */
        private final int f6372f;

        /* renamed from: g  reason: collision with root package name */
        private final boolean f6373g;

        e(b bVar, List<d> list, int[] iArr, int[] iArr2, boolean z10) {
            this.f6367a = list;
            this.f6368b = iArr;
            this.f6369c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f6370d = bVar;
            this.f6371e = bVar.getOldListSize();
            this.f6372f = bVar.getNewListSize();
            this.f6373g = z10;
            a();
            d();
        }

        private void a() {
            d dVar;
            if (this.f6367a.isEmpty()) {
                dVar = null;
            } else {
                dVar = this.f6367a.get(0);
            }
            if (dVar == null || dVar.f6364a != 0 || dVar.f6365b != 0) {
                this.f6367a.add(0, new d(0, 0, 0));
            }
            this.f6367a.add(new d(this.f6371e, this.f6372f, 0));
        }

        private void c(int i10) {
            int i11;
            int size = this.f6367a.size();
            int i12 = 0;
            for (int i13 = 0; i13 < size; i13++) {
                d dVar = this.f6367a.get(i13);
                while (i12 < dVar.f6365b) {
                    if (this.f6369c[i12] == 0 && this.f6370d.areItemsTheSame(i10, i12)) {
                        if (this.f6370d.areContentsTheSame(i10, i12)) {
                            i11 = 8;
                        } else {
                            i11 = 4;
                        }
                        this.f6368b[i10] = (i12 << 4) | i11;
                        this.f6369c[i12] = (i10 << 4) | i11;
                        return;
                    }
                    i12++;
                }
                i12 = dVar.b();
            }
        }

        private void d() {
            int i10;
            for (d dVar : this.f6367a) {
                for (int i11 = 0; i11 < dVar.f6366c; i11++) {
                    int i12 = dVar.f6364a + i11;
                    int i13 = dVar.f6365b + i11;
                    if (this.f6370d.areContentsTheSame(i12, i13)) {
                        i10 = 1;
                    } else {
                        i10 = 2;
                    }
                    this.f6368b[i12] = (i13 << 4) | i10;
                    this.f6369c[i13] = (i12 << 4) | i10;
                }
            }
            if (this.f6373g) {
                e();
            }
        }

        private void e() {
            int i10 = 0;
            for (d dVar : this.f6367a) {
                while (i10 < dVar.f6364a) {
                    if (this.f6368b[i10] == 0) {
                        c(i10);
                    }
                    i10++;
                }
                i10 = dVar.a();
            }
        }

        private static g f(Collection<g> collection, int i10, boolean z10) {
            g gVar;
            Iterator<g> it2 = collection.iterator();
            while (true) {
                if (it2.hasNext()) {
                    gVar = it2.next();
                    if (gVar.f6374a == i10 && gVar.f6376c == z10) {
                        it2.remove();
                        break;
                    }
                } else {
                    gVar = null;
                    break;
                }
            }
            while (it2.hasNext()) {
                g next = it2.next();
                if (z10) {
                    next.f6375b--;
                } else {
                    next.f6375b++;
                }
            }
            return gVar;
        }

        public void b(s sVar) {
            androidx.recyclerview.widget.e eVar;
            int i10;
            if (sVar instanceof androidx.recyclerview.widget.e) {
                eVar = (androidx.recyclerview.widget.e) sVar;
            } else {
                eVar = new androidx.recyclerview.widget.e(sVar);
            }
            int i11 = this.f6371e;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i12 = this.f6371e;
            int i13 = this.f6372f;
            for (int size = this.f6367a.size() - 1; size >= 0; size--) {
                d dVar = this.f6367a.get(size);
                int a10 = dVar.a();
                int b10 = dVar.b();
                while (true) {
                    if (i12 <= a10) {
                        break;
                    }
                    i12--;
                    int i14 = this.f6368b[i12];
                    if ((i14 & 12) != 0) {
                        int i15 = i14 >> 4;
                        g f10 = f(arrayDeque, i15, false);
                        if (f10 != null) {
                            int i16 = (i11 - f10.f6375b) - 1;
                            eVar.onMoved(i12, i16);
                            if ((i14 & 4) != 0) {
                                eVar.onChanged(i16, 1, this.f6370d.getChangePayload(i12, i15));
                            }
                        } else {
                            arrayDeque.add(new g(i12, (i11 - i12) - 1, true));
                        }
                    } else {
                        eVar.onRemoved(i12, 1);
                        i11--;
                    }
                }
                while (i13 > b10) {
                    i13--;
                    int i17 = this.f6369c[i13];
                    if ((i17 & 12) != 0) {
                        int i18 = i17 >> 4;
                        g f11 = f(arrayDeque, i18, true);
                        if (f11 == null) {
                            arrayDeque.add(new g(i13, i11 - i12, false));
                        } else {
                            eVar.onMoved((i11 - f11.f6375b) - 1, i12);
                            if ((i17 & 4) != 0) {
                                eVar.onChanged(i12, 1, this.f6370d.getChangePayload(i18, i13));
                            }
                        }
                    } else {
                        eVar.onInserted(i12, 1);
                        i11++;
                    }
                }
                int i19 = dVar.f6364a;
                int i20 = dVar.f6365b;
                for (i10 = 0; i10 < dVar.f6366c; i10++) {
                    if ((this.f6368b[i19] & 15) == 2) {
                        eVar.onChanged(i19, 1, this.f6370d.getChangePayload(i19, i20));
                    }
                    i19++;
                    i20++;
                }
                i12 = dVar.f6364a;
                i13 = dVar.f6365b;
            }
            eVar.a();
        }
    }

    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static abstract class f<T> {
        public abstract boolean a(T t10, T t11);

        public abstract boolean b(T t10, T t11);

        public Object c(T t10, T t11) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        int f6374a;

        /* renamed from: b  reason: collision with root package name */
        int f6375b;

        /* renamed from: c  reason: collision with root package name */
        boolean f6376c;

        g(int i10, int i11, boolean z10) {
            this.f6374a = i10;
            this.f6375b = i11;
            this.f6376c = z10;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.h$h  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0094h {

        /* renamed from: a  reason: collision with root package name */
        int f6377a;

        /* renamed from: b  reason: collision with root package name */
        int f6378b;

        /* renamed from: c  reason: collision with root package name */
        int f6379c;

        /* renamed from: d  reason: collision with root package name */
        int f6380d;

        public C0094h() {
        }

        int a() {
            return this.f6380d - this.f6379c;
        }

        int b() {
            return this.f6378b - this.f6377a;
        }

        public C0094h(int i10, int i11, int i12, int i13) {
            this.f6377a = i10;
            this.f6378b = i11;
            this.f6379c = i12;
            this.f6380d = i13;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static class i {

        /* renamed from: a  reason: collision with root package name */
        public int f6381a;

        /* renamed from: b  reason: collision with root package name */
        public int f6382b;

        /* renamed from: c  reason: collision with root package name */
        public int f6383c;

        /* renamed from: d  reason: collision with root package name */
        public int f6384d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f6385e;

        i() {
        }

        int a() {
            return Math.min(this.f6383c - this.f6381a, this.f6384d - this.f6382b);
        }

        boolean b() {
            if (this.f6384d - this.f6382b != this.f6383c - this.f6381a) {
                return true;
            }
            return false;
        }

        boolean c() {
            if (this.f6384d - this.f6382b > this.f6383c - this.f6381a) {
                return true;
            }
            return false;
        }

        d d() {
            if (b()) {
                if (this.f6385e) {
                    return new d(this.f6381a, this.f6382b, a());
                }
                if (c()) {
                    return new d(this.f6381a, this.f6382b + 1, a());
                }
                return new d(this.f6381a + 1, this.f6382b, a());
            }
            int i10 = this.f6381a;
            return new d(i10, this.f6382b, this.f6383c - i10);
        }
    }

    private static i a(C0094h c0094h, b bVar, c cVar, c cVar2, int i10) {
        boolean z10;
        int b10;
        int i11;
        int i12;
        int i13;
        if ((c0094h.b() - c0094h.a()) % 2 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        int b11 = c0094h.b() - c0094h.a();
        int i14 = -i10;
        for (int i15 = i14; i15 <= i10; i15 += 2) {
            if (i15 != i14 && (i15 == i10 || cVar2.b(i15 + 1) >= cVar2.b(i15 - 1))) {
                b10 = cVar2.b(i15 - 1);
                i11 = b10 - 1;
            } else {
                b10 = cVar2.b(i15 + 1);
                i11 = b10;
            }
            int i16 = c0094h.f6380d - ((c0094h.f6378b - i11) - i15);
            if (i10 != 0 && i11 == b10) {
                i12 = i16 + 1;
            } else {
                i12 = i16;
            }
            while (i11 > c0094h.f6377a && i16 > c0094h.f6379c && bVar.areItemsTheSame(i11 - 1, i16 - 1)) {
                i11--;
                i16--;
            }
            cVar2.c(i15, i11);
            if (z10 && (i13 = b11 - i15) >= i14 && i13 <= i10 && cVar.b(i13) >= i11) {
                i iVar = new i();
                iVar.f6381a = i11;
                iVar.f6382b = i16;
                iVar.f6383c = b10;
                iVar.f6384d = i12;
                iVar.f6385e = true;
                return iVar;
            }
        }
        return null;
    }

    public static e b(b bVar) {
        return c(bVar, true);
    }

    public static e c(b bVar, boolean z10) {
        C0094h c0094h;
        int oldListSize = bVar.getOldListSize();
        int newListSize = bVar.getNewListSize();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C0094h(0, oldListSize, 0, newListSize));
        int i10 = ((((oldListSize + newListSize) + 1) / 2) * 2) + 1;
        c cVar = new c(i10);
        c cVar2 = new c(i10);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            C0094h c0094h2 = (C0094h) arrayList2.remove(arrayList2.size() - 1);
            i e10 = e(c0094h2, bVar, cVar, cVar2);
            if (e10 != null) {
                if (e10.a() > 0) {
                    arrayList.add(e10.d());
                }
                if (arrayList3.isEmpty()) {
                    c0094h = new C0094h();
                } else {
                    c0094h = (C0094h) arrayList3.remove(arrayList3.size() - 1);
                }
                c0094h.f6377a = c0094h2.f6377a;
                c0094h.f6379c = c0094h2.f6379c;
                c0094h.f6378b = e10.f6381a;
                c0094h.f6380d = e10.f6382b;
                arrayList2.add(c0094h);
                c0094h2.f6378b = c0094h2.f6378b;
                c0094h2.f6380d = c0094h2.f6380d;
                c0094h2.f6377a = e10.f6383c;
                c0094h2.f6379c = e10.f6384d;
                arrayList2.add(c0094h2);
            } else {
                arrayList3.add(c0094h2);
            }
        }
        Collections.sort(arrayList, f6361a);
        return new e(bVar, arrayList, cVar.a(), cVar2.a(), z10);
    }

    private static i d(C0094h c0094h, b bVar, c cVar, c cVar2, int i10) {
        int b10;
        int i11;
        int i12;
        boolean z10 = true;
        if (Math.abs(c0094h.b() - c0094h.a()) % 2 != 1) {
            z10 = false;
        }
        int b11 = c0094h.b() - c0094h.a();
        int i13 = -i10;
        for (int i14 = i13; i14 <= i10; i14 += 2) {
            if (i14 != i13 && (i14 == i10 || cVar.b(i14 + 1) <= cVar.b(i14 - 1))) {
                b10 = cVar.b(i14 - 1);
                i11 = b10 + 1;
            } else {
                b10 = cVar.b(i14 + 1);
                i11 = b10;
            }
            int i15 = (c0094h.f6379c + (i11 - c0094h.f6377a)) - i14;
            int i16 = (i10 != 0 && i11 == b10) ? i15 - 1 : i15;
            while (i11 < c0094h.f6378b && i15 < c0094h.f6380d && bVar.areItemsTheSame(i11, i15)) {
                i11++;
                i15++;
            }
            cVar.c(i14, i11);
            if (z10 && (i12 = b11 - i14) >= i13 + 1 && i12 <= i10 - 1 && cVar2.b(i12) <= i11) {
                i iVar = new i();
                iVar.f6381a = b10;
                iVar.f6382b = i16;
                iVar.f6383c = i11;
                iVar.f6384d = i15;
                iVar.f6385e = false;
                return iVar;
            }
        }
        return null;
    }

    private static i e(C0094h c0094h, b bVar, c cVar, c cVar2) {
        if (c0094h.b() >= 1 && c0094h.a() >= 1) {
            int b10 = ((c0094h.b() + c0094h.a()) + 1) / 2;
            cVar.c(1, c0094h.f6377a);
            cVar2.c(1, c0094h.f6378b);
            for (int i10 = 0; i10 < b10; i10++) {
                i d10 = d(c0094h, bVar, cVar, cVar2, i10);
                if (d10 != null) {
                    return d10;
                }
                i a10 = a(c0094h, bVar, cVar, cVar2, i10);
                if (a10 != null) {
                    return a10;
                }
            }
        }
        return null;
    }
}
