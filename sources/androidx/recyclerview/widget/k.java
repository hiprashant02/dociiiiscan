package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GapWorker.java */
/* loaded from: classes.dex */
public final class k implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    static final ThreadLocal<k> f6421e = new ThreadLocal<>();

    /* renamed from: f  reason: collision with root package name */
    static Comparator<c> f6422f = new a();

    /* renamed from: b  reason: collision with root package name */
    long f6424b;

    /* renamed from: c  reason: collision with root package name */
    long f6425c;

    /* renamed from: a  reason: collision with root package name */
    ArrayList<RecyclerView> f6423a = new ArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    private ArrayList<c> f6426d = new ArrayList<>();

    /* compiled from: GapWorker.java */
    /* loaded from: classes.dex */
    class a implements Comparator<c> {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(c cVar, c cVar2) {
            boolean z10;
            boolean z11;
            RecyclerView recyclerView = cVar.f6434d;
            if (recyclerView == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (cVar2.f6434d == null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z10 != z11) {
                if (recyclerView == null) {
                    return 1;
                }
                return -1;
            }
            boolean z12 = cVar.f6431a;
            if (z12 != cVar2.f6431a) {
                if (!z12) {
                    return 1;
                }
                return -1;
            }
            int i10 = cVar2.f6432b - cVar.f6432b;
            if (i10 != 0) {
                return i10;
            }
            int i11 = cVar.f6433c - cVar2.f6433c;
            if (i11 == 0) {
                return 0;
            }
            return i11;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GapWorker.java */
    /* loaded from: classes.dex */
    public static class b implements RecyclerView.o.c {

        /* renamed from: a  reason: collision with root package name */
        int f6427a;

        /* renamed from: b  reason: collision with root package name */
        int f6428b;

        /* renamed from: c  reason: collision with root package name */
        int[] f6429c;

        /* renamed from: d  reason: collision with root package name */
        int f6430d;

        @Override // androidx.recyclerview.widget.RecyclerView.o.c
        public void a(int i10, int i11) {
            if (i10 >= 0) {
                if (i11 >= 0) {
                    int i12 = this.f6430d * 2;
                    int[] iArr = this.f6429c;
                    if (iArr == null) {
                        int[] iArr2 = new int[4];
                        this.f6429c = iArr2;
                        Arrays.fill(iArr2, -1);
                    } else if (i12 >= iArr.length) {
                        int[] iArr3 = new int[i12 * 2];
                        this.f6429c = iArr3;
                        System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                    }
                    int[] iArr4 = this.f6429c;
                    iArr4[i12] = i10;
                    iArr4[i12 + 1] = i11;
                    this.f6430d++;
                    return;
                }
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void b() {
            int[] iArr = this.f6429c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f6430d = 0;
        }

        void c(RecyclerView recyclerView, boolean z10) {
            this.f6430d = 0;
            int[] iArr = this.f6429c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.o oVar = recyclerView.f6108n;
            if (recyclerView.f6106m != null && oVar != null && oVar.B0()) {
                if (z10) {
                    if (!recyclerView.f6090e.p()) {
                        oVar.A(recyclerView.f6106m.getItemCount(), this);
                    }
                } else if (!recyclerView.t0()) {
                    oVar.z(this.f6427a, this.f6428b, recyclerView.f6101j0, this);
                }
                int i10 = this.f6430d;
                if (i10 > oVar.f6181m) {
                    oVar.f6181m = i10;
                    oVar.f6182n = z10;
                    recyclerView.f6086c.P();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean d(int i10) {
            if (this.f6429c != null) {
                int i11 = this.f6430d * 2;
                for (int i12 = 0; i12 < i11; i12 += 2) {
                    if (this.f6429c[i12] == i10) {
                        return true;
                    }
                }
            }
            return false;
        }

        void e(int i10, int i11) {
            this.f6427a = i10;
            this.f6428b = i11;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GapWorker.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public boolean f6431a;

        /* renamed from: b  reason: collision with root package name */
        public int f6432b;

        /* renamed from: c  reason: collision with root package name */
        public int f6433c;

        /* renamed from: d  reason: collision with root package name */
        public RecyclerView f6434d;

        /* renamed from: e  reason: collision with root package name */
        public int f6435e;

        c() {
        }

        public void a() {
            this.f6431a = false;
            this.f6432b = 0;
            this.f6433c = 0;
            this.f6434d = null;
            this.f6435e = 0;
        }
    }

    private void b() {
        c cVar;
        boolean z10;
        int size = this.f6423a.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView = this.f6423a.get(i11);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f6099i0.c(recyclerView, false);
                i10 += recyclerView.f6099i0.f6430d;
            }
        }
        this.f6426d.ensureCapacity(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView recyclerView2 = this.f6423a.get(i13);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.f6099i0;
                int abs = Math.abs(bVar.f6427a) + Math.abs(bVar.f6428b);
                for (int i14 = 0; i14 < bVar.f6430d * 2; i14 += 2) {
                    if (i12 >= this.f6426d.size()) {
                        cVar = new c();
                        this.f6426d.add(cVar);
                    } else {
                        cVar = this.f6426d.get(i12);
                    }
                    int[] iArr = bVar.f6429c;
                    int i15 = iArr[i14 + 1];
                    if (i15 <= abs) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    cVar.f6431a = z10;
                    cVar.f6432b = abs;
                    cVar.f6433c = i15;
                    cVar.f6434d = recyclerView2;
                    cVar.f6435e = iArr[i14];
                    i12++;
                }
            }
        }
        Collections.sort(this.f6426d, f6422f);
    }

    private void c(c cVar, long j10) {
        long j11;
        if (cVar.f6431a) {
            j11 = Long.MAX_VALUE;
        } else {
            j11 = j10;
        }
        RecyclerView.e0 i10 = i(cVar.f6434d, cVar.f6435e, j11);
        if (i10 != null && i10.mNestedRecyclerView != null && i10.isBound() && !i10.isInvalid()) {
            h(i10.mNestedRecyclerView.get(), j10);
        }
    }

    private void d(long j10) {
        for (int i10 = 0; i10 < this.f6426d.size(); i10++) {
            c cVar = this.f6426d.get(i10);
            if (cVar.f6434d != null) {
                c(cVar, j10);
                cVar.a();
            } else {
                return;
            }
        }
    }

    static boolean e(RecyclerView recyclerView, int i10) {
        int j10 = recyclerView.f6092f.j();
        for (int i11 = 0; i11 < j10; i11++) {
            RecyclerView.e0 l02 = RecyclerView.l0(recyclerView.f6092f.i(i11));
            if (l02.mPosition == i10 && !l02.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    private void h(RecyclerView recyclerView, long j10) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.F && recyclerView.f6092f.j() != 0) {
            recyclerView.f1();
        }
        b bVar = recyclerView.f6099i0;
        bVar.c(recyclerView, true);
        if (bVar.f6430d != 0) {
            try {
                androidx.core.os.p.a("RV Nested Prefetch");
                recyclerView.f6101j0.f(recyclerView.f6106m);
                for (int i10 = 0; i10 < bVar.f6430d * 2; i10 += 2) {
                    i(recyclerView, bVar.f6429c[i10], j10);
                }
            } finally {
                androidx.core.os.p.b();
            }
        }
    }

    private RecyclerView.e0 i(RecyclerView recyclerView, int i10, long j10) {
        if (e(recyclerView, i10)) {
            return null;
        }
        RecyclerView.v vVar = recyclerView.f6086c;
        try {
            recyclerView.P0();
            RecyclerView.e0 N = vVar.N(i10, false, j10);
            if (N != null) {
                if (N.isBound() && !N.isInvalid()) {
                    vVar.G(N.itemView);
                } else {
                    vVar.a(N, false);
                }
            }
            return N;
        } finally {
            recyclerView.R0(false);
        }
    }

    public void a(RecyclerView recyclerView) {
        this.f6423a.add(recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(RecyclerView recyclerView, int i10, int i11) {
        if (recyclerView.isAttachedToWindow() && this.f6424b == 0) {
            this.f6424b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.f6099i0.e(i10, i11);
    }

    void g(long j10) {
        b();
        d(j10);
    }

    public void j(RecyclerView recyclerView) {
        this.f6423a.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            androidx.core.os.p.a("RV Prefetch");
            if (!this.f6423a.isEmpty()) {
                int size = this.f6423a.size();
                long j10 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    RecyclerView recyclerView = this.f6423a.get(i10);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j10 = Math.max(recyclerView.getDrawingTime(), j10);
                    }
                }
                if (j10 != 0) {
                    g(TimeUnit.MILLISECONDS.toNanos(j10) + this.f6425c);
                }
            }
        } finally {
            this.f6424b = 0L;
            androidx.core.os.p.b();
        }
    }
}
