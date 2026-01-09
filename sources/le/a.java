package le;

import com.google.zxing.NotFoundException;
import com.google.zxing.j;
import he.f;
import he.h;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
/* compiled from: Detector.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final he.b f48463a;

    /* renamed from: b  reason: collision with root package name */
    private final ie.b f48464b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Detector.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final j f48465a;

        /* renamed from: b  reason: collision with root package name */
        private final j f48466b;

        /* renamed from: c  reason: collision with root package name */
        private final int f48467c;

        j a() {
            return this.f48465a;
        }

        j b() {
            return this.f48466b;
        }

        int c() {
            return this.f48467c;
        }

        public String toString() {
            return this.f48465a + "/" + this.f48466b + '/' + this.f48467c;
        }

        private b(j jVar, j jVar2, int i10) {
            this.f48465a = jVar;
            this.f48466b = jVar2;
            this.f48467c = i10;
        }
    }

    /* compiled from: Detector.java */
    /* loaded from: classes2.dex */
    private static final class c implements Serializable, Comparator<b> {
        private c() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(b bVar, b bVar2) {
            return bVar.c() - bVar2.c();
        }
    }

    public a(he.b bVar) {
        this.f48463a = bVar;
        this.f48464b = new ie.b(bVar);
    }

    private j a(j jVar, j jVar2, j jVar3, j jVar4, int i10) {
        float f10 = i10;
        float d10 = d(jVar, jVar2) / f10;
        float d11 = d(jVar3, jVar4);
        j jVar5 = new j(jVar4.c() + (((jVar4.c() - jVar3.c()) / d11) * d10), jVar4.d() + (d10 * ((jVar4.d() - jVar3.d()) / d11)));
        float d12 = d(jVar, jVar3) / f10;
        float d13 = d(jVar2, jVar4);
        j jVar6 = new j(jVar4.c() + (((jVar4.c() - jVar2.c()) / d13) * d12), jVar4.d() + (d12 * ((jVar4.d() - jVar2.d()) / d13)));
        if (!f(jVar5)) {
            if (f(jVar6)) {
                return jVar6;
            }
            return null;
        } else if (!f(jVar6)) {
            return jVar5;
        } else {
            if (Math.abs(h(jVar3, jVar5).c() - h(jVar2, jVar5).c()) <= Math.abs(h(jVar3, jVar6).c() - h(jVar2, jVar6).c())) {
                return jVar5;
            }
            return jVar6;
        }
    }

    private j b(j jVar, j jVar2, j jVar3, j jVar4, int i10, int i11) {
        float d10 = d(jVar, jVar2) / i10;
        float d11 = d(jVar3, jVar4);
        j jVar5 = new j(jVar4.c() + (((jVar4.c() - jVar3.c()) / d11) * d10), jVar4.d() + (d10 * ((jVar4.d() - jVar3.d()) / d11)));
        float d12 = d(jVar, jVar3) / i11;
        float d13 = d(jVar2, jVar4);
        j jVar6 = new j(jVar4.c() + (((jVar4.c() - jVar2.c()) / d13) * d12), jVar4.d() + (d12 * ((jVar4.d() - jVar2.d()) / d13)));
        if (!f(jVar5)) {
            if (f(jVar6)) {
                return jVar6;
            }
            return null;
        } else if (!f(jVar6)) {
            return jVar5;
        } else {
            if (Math.abs(i10 - h(jVar3, jVar5).c()) + Math.abs(i11 - h(jVar2, jVar5).c()) <= Math.abs(i10 - h(jVar3, jVar6).c()) + Math.abs(i11 - h(jVar2, jVar6).c())) {
                return jVar5;
            }
            return jVar6;
        }
    }

    private static int d(j jVar, j jVar2) {
        return ie.a.c(j.b(jVar, jVar2));
    }

    private static void e(Map<j, Integer> map, j jVar) {
        Integer num = map.get(jVar);
        int i10 = 1;
        if (num != null) {
            i10 = 1 + num.intValue();
        }
        map.put(jVar, Integer.valueOf(i10));
    }

    private boolean f(j jVar) {
        if (jVar.c() >= 0.0f && jVar.c() < this.f48463a.l() && jVar.d() > 0.0f && jVar.d() < this.f48463a.i()) {
            return true;
        }
        return false;
    }

    private static he.b g(he.b bVar, j jVar, j jVar2, j jVar3, j jVar4, int i10, int i11) {
        float f10 = i10 - 0.5f;
        float f11 = i11 - 0.5f;
        return h.b().c(bVar, i10, i11, 0.5f, 0.5f, f10, 0.5f, f10, f11, 0.5f, f11, jVar.c(), jVar.d(), jVar4.c(), jVar4.d(), jVar3.c(), jVar3.d(), jVar2.c(), jVar2.d());
    }

    private b h(j jVar, j jVar2) {
        boolean z10;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int c10 = (int) jVar.c();
        int d10 = (int) jVar.d();
        int c11 = (int) jVar2.c();
        int d11 = (int) jVar2.d();
        int i15 = 0;
        int i16 = 1;
        if (Math.abs(d11 - d10) > Math.abs(c11 - c10)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            d10 = c10;
            c10 = d10;
            d11 = c11;
            c11 = d11;
        }
        int abs = Math.abs(c11 - c10);
        int abs2 = Math.abs(d11 - d10);
        int i17 = (-abs) / 2;
        if (d10 < d11) {
            i10 = 1;
        } else {
            i10 = -1;
        }
        if (c10 >= c11) {
            i16 = -1;
        }
        he.b bVar = this.f48463a;
        if (z10) {
            i11 = d10;
        } else {
            i11 = c10;
        }
        if (z10) {
            i12 = c10;
        } else {
            i12 = d10;
        }
        boolean e10 = bVar.e(i11, i12);
        while (c10 != c11) {
            he.b bVar2 = this.f48463a;
            if (z10) {
                i13 = d10;
            } else {
                i13 = c10;
            }
            if (z10) {
                i14 = c10;
            } else {
                i14 = d10;
            }
            boolean e11 = bVar2.e(i13, i14);
            if (e11 != e10) {
                i15++;
                e10 = e11;
            }
            i17 += abs2;
            if (i17 > 0) {
                if (d10 == d11) {
                    break;
                }
                d10 += i10;
                i17 -= abs;
            }
            c10 += i16;
        }
        return new b(jVar, jVar2, i15);
    }

    public f c() {
        j jVar;
        j jVar2;
        he.b g10;
        j[] c10 = this.f48464b.c();
        j jVar3 = c10[0];
        j jVar4 = c10[1];
        j jVar5 = c10[2];
        j jVar6 = c10[3];
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(h(jVar3, jVar4));
        arrayList.add(h(jVar3, jVar5));
        arrayList.add(h(jVar4, jVar6));
        arrayList.add(h(jVar5, jVar6));
        j jVar7 = null;
        Collections.sort(arrayList, new c());
        b bVar = (b) arrayList.get(0);
        b bVar2 = (b) arrayList.get(1);
        HashMap hashMap = new HashMap();
        e(hashMap, bVar.a());
        e(hashMap, bVar.b());
        e(hashMap, bVar2.a());
        e(hashMap, bVar2.b());
        j jVar8 = null;
        j jVar9 = null;
        for (Map.Entry entry : hashMap.entrySet()) {
            j jVar10 = (j) entry.getKey();
            if (((Integer) entry.getValue()).intValue() == 2) {
                jVar8 = jVar10;
            } else if (jVar7 == null) {
                jVar7 = jVar10;
            } else {
                jVar9 = jVar10;
            }
        }
        if (jVar7 != null && jVar8 != null && jVar9 != null) {
            j[] jVarArr = {jVar7, jVar8, jVar9};
            j.e(jVarArr);
            j jVar11 = jVarArr[0];
            j jVar12 = jVarArr[1];
            j jVar13 = jVarArr[2];
            if (!hashMap.containsKey(jVar3)) {
                jVar = jVar3;
            } else if (!hashMap.containsKey(jVar4)) {
                jVar = jVar4;
            } else if (!hashMap.containsKey(jVar5)) {
                jVar = jVar5;
            } else {
                jVar = jVar6;
            }
            int c11 = h(jVar13, jVar).c();
            int c12 = h(jVar11, jVar).c();
            if ((c11 & 1) == 1) {
                c11++;
            }
            int i10 = c11 + 2;
            if ((c12 & 1) == 1) {
                c12++;
            }
            int i11 = c12 + 2;
            if (i10 * 4 < i11 * 7 && i11 * 4 < i10 * 7) {
                j a10 = a(jVar12, jVar11, jVar13, jVar, Math.min(i11, i10));
                if (a10 != null) {
                    jVar = a10;
                }
                int max = Math.max(h(jVar13, jVar).c(), h(jVar11, jVar).c()) + 1;
                if ((max & 1) == 1) {
                    max++;
                }
                int i12 = max;
                g10 = g(this.f48463a, jVar13, jVar12, jVar11, jVar, i12, i12);
                jVar2 = jVar13;
            } else {
                jVar2 = jVar13;
                j b10 = b(jVar12, jVar11, jVar13, jVar, i10, i11);
                if (b10 != null) {
                    jVar = b10;
                }
                int c13 = h(jVar2, jVar).c();
                int c14 = h(jVar11, jVar).c();
                if ((c13 & 1) == 1) {
                    c13++;
                }
                int i13 = c13;
                if ((c14 & 1) == 1) {
                    c14++;
                }
                g10 = g(this.f48463a, jVar2, jVar12, jVar11, jVar, i13, c14);
            }
            return new f(g10, new j[]{jVar2, jVar12, jVar11, jVar});
        }
        throw NotFoundException.a();
    }
}
