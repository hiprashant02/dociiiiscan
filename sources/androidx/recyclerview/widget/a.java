package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t;
import com.ironsource.b9;
import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AdapterHelper.java */
/* loaded from: classes.dex */
public final class a implements t.a {

    /* renamed from: a  reason: collision with root package name */
    private androidx.core.util.f<b> f6261a;

    /* renamed from: b  reason: collision with root package name */
    final ArrayList<b> f6262b;

    /* renamed from: c  reason: collision with root package name */
    final ArrayList<b> f6263c;

    /* renamed from: d  reason: collision with root package name */
    final InterfaceC0091a f6264d;

    /* renamed from: e  reason: collision with root package name */
    Runnable f6265e;

    /* renamed from: f  reason: collision with root package name */
    final boolean f6266f;

    /* renamed from: g  reason: collision with root package name */
    final t f6267g;

    /* renamed from: h  reason: collision with root package name */
    private int f6268h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AdapterHelper.java */
    /* renamed from: androidx.recyclerview.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0091a {
        void a(int i10, int i11);

        void b(b bVar);

        void c(b bVar);

        void d(int i10, int i11);

        void e(int i10, int i11, Object obj);

        RecyclerView.e0 f(int i10);

        void g(int i10, int i11);

        void h(int i10, int i11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AdapterHelper.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        int f6269a;

        /* renamed from: b  reason: collision with root package name */
        int f6270b;

        /* renamed from: c  reason: collision with root package name */
        Object f6271c;

        /* renamed from: d  reason: collision with root package name */
        int f6272d;

        b(int i10, int i11, int i12, Object obj) {
            this.f6269a = i10;
            this.f6270b = i11;
            this.f6272d = i12;
            this.f6271c = obj;
        }

        String a() {
            int i10 = this.f6269a;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 4) {
                        if (i10 != 8) {
                            return "??";
                        }
                        return "mv";
                    }
                    return "up";
                }
                return "rm";
            }
            return "add";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i10 = this.f6269a;
            if (i10 != bVar.f6269a) {
                return false;
            }
            if (i10 == 8 && Math.abs(this.f6272d - this.f6270b) == 1 && this.f6272d == bVar.f6270b && this.f6270b == bVar.f6272d) {
                return true;
            }
            if (this.f6272d != bVar.f6272d || this.f6270b != bVar.f6270b) {
                return false;
            }
            Object obj2 = this.f6271c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f6271c)) {
                    return false;
                }
            } else if (bVar.f6271c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f6269a * 31) + this.f6270b) * 31) + this.f6272d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + b9.i.f23666d + a() + ",s:" + this.f6270b + "c:" + this.f6272d + ",p:" + this.f6271c + b9.i.f23668e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(InterfaceC0091a interfaceC0091a) {
        this(interfaceC0091a, false);
    }

    private void c(b bVar) {
        v(bVar);
    }

    private void d(b bVar) {
        v(bVar);
    }

    private void f(b bVar) {
        boolean z10;
        char c10;
        int i10 = bVar.f6270b;
        int i11 = bVar.f6272d + i10;
        char c11 = 65535;
        int i12 = i10;
        int i13 = 0;
        while (i12 < i11) {
            if (this.f6264d.f(i12) == null && !h(i12)) {
                if (c11 == 1) {
                    v(a(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                c10 = 0;
            } else {
                if (c11 == 0) {
                    k(a(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                c10 = 1;
            }
            if (z10) {
                i12 -= i13;
                i11 -= i13;
                i13 = 1;
            } else {
                i13++;
            }
            i12++;
            c11 = c10;
        }
        if (i13 != bVar.f6272d) {
            b(bVar);
            bVar = a(2, i10, i13, null);
        }
        if (c11 == 0) {
            k(bVar);
        } else {
            v(bVar);
        }
    }

    private void g(b bVar) {
        int i10 = bVar.f6270b;
        int i11 = bVar.f6272d + i10;
        int i12 = 0;
        boolean z10 = true;
        int i13 = i10;
        while (i10 < i11) {
            if (this.f6264d.f(i10) == null && !h(i10)) {
                if (z10) {
                    v(a(4, i13, i12, bVar.f6271c));
                    i13 = i10;
                    i12 = 0;
                }
                z10 = false;
            } else {
                if (!z10) {
                    k(a(4, i13, i12, bVar.f6271c));
                    i13 = i10;
                    i12 = 0;
                }
                z10 = true;
            }
            i12++;
            i10++;
        }
        if (i12 != bVar.f6272d) {
            Object obj = bVar.f6271c;
            b(bVar);
            bVar = a(4, i13, i12, obj);
        }
        if (!z10) {
            k(bVar);
        } else {
            v(bVar);
        }
    }

    private boolean h(int i10) {
        int size = this.f6263c.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f6263c.get(i11);
            int i12 = bVar.f6269a;
            if (i12 == 8) {
                if (n(bVar.f6272d, i11 + 1) == i10) {
                    return true;
                }
            } else if (i12 == 1) {
                int i13 = bVar.f6270b;
                int i14 = bVar.f6272d + i13;
                while (i13 < i14) {
                    if (n(i13, i11 + 1) == i10) {
                        return true;
                    }
                    i13++;
                }
                continue;
            } else {
                continue;
            }
        }
        return false;
    }

    private void k(b bVar) {
        int i10;
        boolean z10;
        int i11 = bVar.f6269a;
        if (i11 != 1 && i11 != 8) {
            int z11 = z(bVar.f6270b, i11);
            int i12 = bVar.f6270b;
            int i13 = bVar.f6269a;
            if (i13 != 2) {
                if (i13 == 4) {
                    i10 = 1;
                } else {
                    throw new IllegalArgumentException("op should be remove or update." + bVar);
                }
            } else {
                i10 = 0;
            }
            int i14 = 1;
            for (int i15 = 1; i15 < bVar.f6272d; i15++) {
                int z12 = z(bVar.f6270b + (i10 * i15), bVar.f6269a);
                int i16 = bVar.f6269a;
                if (i16 == 2 ? z12 != z11 : i16 != 4 || z12 != z11 + 1) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    i14++;
                } else {
                    b a10 = a(i16, z11, i14, bVar.f6271c);
                    l(a10, i12);
                    b(a10);
                    if (bVar.f6269a == 4) {
                        i12 += i14;
                    }
                    i14 = 1;
                    z11 = z12;
                }
            }
            Object obj = bVar.f6271c;
            b(bVar);
            if (i14 > 0) {
                b a11 = a(bVar.f6269a, z11, i14, obj);
                l(a11, i12);
                b(a11);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("should not dispatch add or move for pre layout");
    }

    private void v(b bVar) {
        this.f6263c.add(bVar);
        int i10 = bVar.f6269a;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 4) {
                    if (i10 == 8) {
                        this.f6264d.a(bVar.f6270b, bVar.f6272d);
                        return;
                    }
                    throw new IllegalArgumentException("Unknown update op type for " + bVar);
                }
                this.f6264d.e(bVar.f6270b, bVar.f6272d, bVar.f6271c);
                return;
            }
            this.f6264d.d(bVar.f6270b, bVar.f6272d);
            return;
        }
        this.f6264d.g(bVar.f6270b, bVar.f6272d);
    }

    private int z(int i10, int i11) {
        int i12;
        int i13;
        for (int size = this.f6263c.size() - 1; size >= 0; size--) {
            b bVar = this.f6263c.get(size);
            int i14 = bVar.f6269a;
            if (i14 == 8) {
                int i15 = bVar.f6270b;
                int i16 = bVar.f6272d;
                if (i15 < i16) {
                    i13 = i15;
                    i12 = i16;
                } else {
                    i12 = i15;
                    i13 = i16;
                }
                if (i10 >= i13 && i10 <= i12) {
                    if (i13 == i15) {
                        if (i11 == 1) {
                            bVar.f6272d = i16 + 1;
                        } else if (i11 == 2) {
                            bVar.f6272d = i16 - 1;
                        }
                        i10++;
                    } else {
                        if (i11 == 1) {
                            bVar.f6270b = i15 + 1;
                        } else if (i11 == 2) {
                            bVar.f6270b = i15 - 1;
                        }
                        i10--;
                    }
                } else if (i10 < i15) {
                    if (i11 == 1) {
                        bVar.f6270b = i15 + 1;
                        bVar.f6272d = i16 + 1;
                    } else if (i11 == 2) {
                        bVar.f6270b = i15 - 1;
                        bVar.f6272d = i16 - 1;
                    }
                }
            } else {
                int i17 = bVar.f6270b;
                if (i17 <= i10) {
                    if (i14 == 1) {
                        i10 -= bVar.f6272d;
                    } else if (i14 == 2) {
                        i10 += bVar.f6272d;
                    }
                } else if (i11 == 1) {
                    bVar.f6270b = i17 + 1;
                } else if (i11 == 2) {
                    bVar.f6270b = i17 - 1;
                }
            }
        }
        for (int size2 = this.f6263c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f6263c.get(size2);
            if (bVar2.f6269a == 8) {
                int i18 = bVar2.f6272d;
                if (i18 == bVar2.f6270b || i18 < 0) {
                    this.f6263c.remove(size2);
                    b(bVar2);
                }
            } else if (bVar2.f6272d <= 0) {
                this.f6263c.remove(size2);
                b(bVar2);
            }
        }
        return i10;
    }

    @Override // androidx.recyclerview.widget.t.a
    public b a(int i10, int i11, int i12, Object obj) {
        b b10 = this.f6261a.b();
        if (b10 == null) {
            return new b(i10, i11, i12, obj);
        }
        b10.f6269a = i10;
        b10.f6270b = i11;
        b10.f6272d = i12;
        b10.f6271c = obj;
        return b10;
    }

    @Override // androidx.recyclerview.widget.t.a
    public void b(b bVar) {
        if (!this.f6266f) {
            bVar.f6271c = null;
            this.f6261a.a(bVar);
        }
    }

    public int e(int i10) {
        int size = this.f6262b.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f6262b.get(i11);
            int i12 = bVar.f6269a;
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 == 8) {
                        int i13 = bVar.f6270b;
                        if (i13 == i10) {
                            i10 = bVar.f6272d;
                        } else {
                            if (i13 < i10) {
                                i10--;
                            }
                            if (bVar.f6272d <= i10) {
                                i10++;
                            }
                        }
                    }
                } else {
                    int i14 = bVar.f6270b;
                    if (i14 <= i10) {
                        int i15 = bVar.f6272d;
                        if (i14 + i15 > i10) {
                            return -1;
                        }
                        i10 -= i15;
                    } else {
                        continue;
                    }
                }
            } else if (bVar.f6270b <= i10) {
                i10 += bVar.f6272d;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i() {
        int size = this.f6263c.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f6264d.c(this.f6263c.get(i10));
        }
        x(this.f6263c);
        this.f6268h = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j() {
        i();
        int size = this.f6262b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f6262b.get(i10);
            int i11 = bVar.f6269a;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 4) {
                        if (i11 == 8) {
                            this.f6264d.c(bVar);
                            this.f6264d.a(bVar.f6270b, bVar.f6272d);
                        }
                    } else {
                        this.f6264d.c(bVar);
                        this.f6264d.e(bVar.f6270b, bVar.f6272d, bVar.f6271c);
                    }
                } else {
                    this.f6264d.c(bVar);
                    this.f6264d.h(bVar.f6270b, bVar.f6272d);
                }
            } else {
                this.f6264d.c(bVar);
                this.f6264d.g(bVar.f6270b, bVar.f6272d);
            }
            Runnable runnable = this.f6265e;
            if (runnable != null) {
                runnable.run();
            }
        }
        x(this.f6262b);
        this.f6268h = 0;
    }

    void l(b bVar, int i10) {
        this.f6264d.b(bVar);
        int i11 = bVar.f6269a;
        if (i11 != 2) {
            if (i11 == 4) {
                this.f6264d.e(i10, bVar.f6272d, bVar.f6271c);
                return;
            }
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
        this.f6264d.h(i10, bVar.f6272d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int m(int i10) {
        return n(i10, 0);
    }

    int n(int i10, int i11) {
        int size = this.f6263c.size();
        while (i11 < size) {
            b bVar = this.f6263c.get(i11);
            int i12 = bVar.f6269a;
            if (i12 == 8) {
                int i13 = bVar.f6270b;
                if (i13 == i10) {
                    i10 = bVar.f6272d;
                } else {
                    if (i13 < i10) {
                        i10--;
                    }
                    if (bVar.f6272d <= i10) {
                        i10++;
                    }
                }
            } else {
                int i14 = bVar.f6270b;
                if (i14 > i10) {
                    continue;
                } else if (i12 == 2) {
                    int i15 = bVar.f6272d;
                    if (i10 < i14 + i15) {
                        return -1;
                    }
                    i10 -= i15;
                } else if (i12 == 1) {
                    i10 += bVar.f6272d;
                }
            }
            i11++;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean o(int i10) {
        if ((i10 & this.f6268h) != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean p() {
        if (this.f6262b.size() > 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean q() {
        if (!this.f6263c.isEmpty() && !this.f6262b.isEmpty()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean r(int i10, int i11, Object obj) {
        if (i11 < 1) {
            return false;
        }
        this.f6262b.add(a(4, i10, i11, obj));
        this.f6268h |= 4;
        if (this.f6262b.size() != 1) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean s(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.f6262b.add(a(1, i10, i11, null));
        this.f6268h |= 1;
        if (this.f6262b.size() != 1) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean t(int i10, int i11, int i12) {
        if (i10 == i11) {
            return false;
        }
        if (i12 == 1) {
            this.f6262b.add(a(8, i10, i11, null));
            this.f6268h |= 8;
            if (this.f6262b.size() != 1) {
                return false;
            }
            return true;
        }
        throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean u(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.f6262b.add(a(2, i10, i11, null));
        this.f6268h |= 2;
        if (this.f6262b.size() != 1) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w() {
        this.f6267g.b(this.f6262b);
        int size = this.f6262b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f6262b.get(i10);
            int i11 = bVar.f6269a;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 4) {
                        if (i11 == 8) {
                            d(bVar);
                        }
                    } else {
                        g(bVar);
                    }
                } else {
                    f(bVar);
                }
            } else {
                c(bVar);
            }
            Runnable runnable = this.f6265e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f6262b.clear();
    }

    void x(List<b> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            b(list.get(i10));
        }
        list.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y() {
        x(this.f6262b);
        x(this.f6263c);
        this.f6268h = 0;
    }

    a(InterfaceC0091a interfaceC0091a, boolean z10) {
        this.f6261a = new androidx.core.util.g(30);
        this.f6262b = new ArrayList<>();
        this.f6263c = new ArrayList<>();
        this.f6268h = 0;
        this.f6264d = interfaceC0091a;
        this.f6266f = z10;
        this.f6267g = new t(this);
    }
}
