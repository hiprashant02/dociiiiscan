package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ViewInfoStore.java */
/* loaded from: classes.dex */
public class b0 {

    /* renamed from: a  reason: collision with root package name */
    final androidx.collection.h<RecyclerView.e0, a> f6281a = new androidx.collection.h<>();

    /* renamed from: b  reason: collision with root package name */
    final androidx.collection.e<RecyclerView.e0> f6282b = new androidx.collection.e<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewInfoStore.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: d  reason: collision with root package name */
        static androidx.core.util.f<a> f6283d = new androidx.core.util.g(20);

        /* renamed from: a  reason: collision with root package name */
        int f6284a;

        /* renamed from: b  reason: collision with root package name */
        RecyclerView.l.c f6285b;

        /* renamed from: c  reason: collision with root package name */
        RecyclerView.l.c f6286c;

        private a() {
        }

        static void a() {
            do {
            } while (f6283d.b() != null);
        }

        static a b() {
            a b10 = f6283d.b();
            if (b10 == null) {
                return new a();
            }
            return b10;
        }

        static void c(a aVar) {
            aVar.f6284a = 0;
            aVar.f6285b = null;
            aVar.f6286c = null;
            f6283d.a(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewInfoStore.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(RecyclerView.e0 e0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2);

        void b(RecyclerView.e0 e0Var);

        void c(RecyclerView.e0 e0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2);

        void d(RecyclerView.e0 e0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2);
    }

    private RecyclerView.l.c l(RecyclerView.e0 e0Var, int i10) {
        a n10;
        RecyclerView.l.c cVar;
        int g10 = this.f6281a.g(e0Var);
        if (g10 >= 0 && (n10 = this.f6281a.n(g10)) != null) {
            int i11 = n10.f6284a;
            if ((i11 & i10) != 0) {
                int i12 = (~i10) & i11;
                n10.f6284a = i12;
                if (i10 == 4) {
                    cVar = n10.f6285b;
                } else if (i10 == 8) {
                    cVar = n10.f6286c;
                } else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if ((i12 & 12) == 0) {
                    this.f6281a.l(g10);
                    a.c(n10);
                }
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(RecyclerView.e0 e0Var, RecyclerView.l.c cVar) {
        a aVar = this.f6281a.get(e0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f6281a.put(e0Var, aVar);
        }
        aVar.f6284a |= 2;
        aVar.f6285b = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(RecyclerView.e0 e0Var) {
        a aVar = this.f6281a.get(e0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f6281a.put(e0Var, aVar);
        }
        aVar.f6284a |= 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(long j10, RecyclerView.e0 e0Var) {
        this.f6282b.k(j10, e0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(RecyclerView.e0 e0Var, RecyclerView.l.c cVar) {
        a aVar = this.f6281a.get(e0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f6281a.put(e0Var, aVar);
        }
        aVar.f6286c = cVar;
        aVar.f6284a |= 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(RecyclerView.e0 e0Var, RecyclerView.l.c cVar) {
        a aVar = this.f6281a.get(e0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f6281a.put(e0Var, aVar);
        }
        aVar.f6285b = cVar;
        aVar.f6284a |= 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        this.f6281a.clear();
        this.f6282b.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecyclerView.e0 g(long j10) {
        return this.f6282b.e(j10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean h(RecyclerView.e0 e0Var) {
        a aVar = this.f6281a.get(e0Var);
        if (aVar != null && (aVar.f6284a & 1) != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean i(RecyclerView.e0 e0Var) {
        a aVar = this.f6281a.get(e0Var);
        if (aVar != null && (aVar.f6284a & 4) != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j() {
        a.a();
    }

    public void k(RecyclerView.e0 e0Var) {
        p(e0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecyclerView.l.c m(RecyclerView.e0 e0Var) {
        return l(e0Var, 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecyclerView.l.c n(RecyclerView.e0 e0Var) {
        return l(e0Var, 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(b bVar) {
        for (int size = this.f6281a.size() - 1; size >= 0; size--) {
            RecyclerView.e0 j10 = this.f6281a.j(size);
            a l10 = this.f6281a.l(size);
            int i10 = l10.f6284a;
            if ((i10 & 3) == 3) {
                bVar.b(j10);
            } else if ((i10 & 1) != 0) {
                RecyclerView.l.c cVar = l10.f6285b;
                if (cVar == null) {
                    bVar.b(j10);
                } else {
                    bVar.c(j10, cVar, l10.f6286c);
                }
            } else if ((i10 & 14) == 14) {
                bVar.a(j10, l10.f6285b, l10.f6286c);
            } else if ((i10 & 12) == 12) {
                bVar.d(j10, l10.f6285b, l10.f6286c);
            } else if ((i10 & 4) != 0) {
                bVar.c(j10, l10.f6285b, null);
            } else if ((i10 & 8) != 0) {
                bVar.a(j10, l10.f6285b, l10.f6286c);
            }
            a.c(l10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(RecyclerView.e0 e0Var) {
        a aVar = this.f6281a.get(e0Var);
        if (aVar == null) {
            return;
        }
        aVar.f6284a &= -2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(RecyclerView.e0 e0Var) {
        int o10 = this.f6282b.o() - 1;
        while (true) {
            if (o10 < 0) {
                break;
            } else if (e0Var == this.f6282b.p(o10)) {
                this.f6282b.m(o10);
                break;
            } else {
                o10--;
            }
        }
        a remove = this.f6281a.remove(e0Var);
        if (remove != null) {
            a.c(remove);
        }
    }
}
