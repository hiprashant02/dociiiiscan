package okio;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.List;
import java.util.RandomAccess;
/* compiled from: Options.kt */
/* loaded from: classes5.dex */
public final class t extends yj.c<h> implements RandomAccess {

    /* renamed from: d  reason: collision with root package name */
    public static final a f49636d = new a(null);

    /* renamed from: b  reason: collision with root package name */
    private final h[] f49637b;

    /* renamed from: c  reason: collision with root package name */
    private final int[] f49638c;

    /* compiled from: Options.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        private final void a(long j10, e eVar, int i10, List<? extends h> list, int i11, int i12, List<Integer> list2) {
            boolean z10;
            int i13;
            int i14;
            boolean z11;
            int i15;
            int i16;
            e eVar2;
            boolean z12;
            int i17 = i10;
            if (i11 < i12) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                for (int i18 = i11; i18 < i12; i18++) {
                    if (list.get(i18).u() >= i17) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (!z12) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                }
                h hVar = list.get(i11);
                h hVar2 = list.get(i12 - 1);
                int i19 = -1;
                if (i17 == hVar.u()) {
                    int i20 = i11 + 1;
                    i13 = i20;
                    i14 = list2.get(i11).intValue();
                    hVar = list.get(i20);
                } else {
                    i13 = i11;
                    i14 = -1;
                }
                if (hVar.e(i17) != hVar2.e(i17)) {
                    int i21 = 1;
                    for (int i22 = i13 + 1; i22 < i12; i22++) {
                        if (list.get(i22 - 1).e(i17) != list.get(i22).e(i17)) {
                            i21++;
                        }
                    }
                    long c10 = j10 + c(eVar) + 2 + (i21 * 2);
                    eVar.writeInt(i21);
                    eVar.writeInt(i14);
                    for (int i23 = i13; i23 < i12; i23++) {
                        byte e10 = list.get(i23).e(i17);
                        if (i23 == i13 || e10 != list.get(i23 - 1).e(i17)) {
                            eVar.writeInt(e10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                        }
                    }
                    e eVar3 = new e();
                    while (i13 < i12) {
                        byte e11 = list.get(i13).e(i17);
                        int i24 = i13 + 1;
                        int i25 = i24;
                        while (true) {
                            if (i25 < i12) {
                                if (e11 != list.get(i25).e(i17)) {
                                    i15 = i25;
                                    break;
                                }
                                i25++;
                            } else {
                                i15 = i12;
                                break;
                            }
                        }
                        if (i24 == i15 && i17 + 1 == list.get(i13).u()) {
                            eVar.writeInt(list2.get(i13).intValue());
                            i16 = i15;
                            eVar2 = eVar3;
                        } else {
                            eVar.writeInt(((int) (c10 + c(eVar3))) * i19);
                            i16 = i15;
                            eVar2 = eVar3;
                            a(c10, eVar3, i17 + 1, list, i13, i15, list2);
                        }
                        eVar3 = eVar2;
                        i13 = i16;
                        i19 = -1;
                    }
                    eVar.S(eVar3);
                    return;
                }
                int min = Math.min(hVar.u(), hVar2.u());
                int i26 = 0;
                for (int i27 = i17; i27 < min && hVar.e(i27) == hVar2.e(i27); i27++) {
                    i26++;
                }
                long c11 = j10 + c(eVar) + 2 + i26 + 1;
                eVar.writeInt(-i26);
                eVar.writeInt(i14);
                int i28 = i17 + i26;
                while (i17 < i28) {
                    eVar.writeInt(hVar.e(i17) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                    i17++;
                }
                if (i13 + 1 == i12) {
                    if (i28 == list.get(i13).u()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        eVar.writeInt(list2.get(i13).intValue());
                        return;
                    }
                    throw new IllegalStateException("Check failed.".toString());
                }
                e eVar4 = new e();
                eVar.writeInt(((int) (c(eVar4) + c11)) * (-1));
                a(c11, eVar4, i28, list, i13, i12, list2);
                eVar.S(eVar4);
                return;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        static /* synthetic */ void b(a aVar, long j10, e eVar, int i10, List list, int i11, int i12, List list2, int i13, Object obj) {
            long j11;
            int i14;
            int i15;
            int i16;
            if ((i13 & 1) != 0) {
                j11 = 0;
            } else {
                j11 = j10;
            }
            if ((i13 & 4) != 0) {
                i14 = 0;
            } else {
                i14 = i10;
            }
            if ((i13 & 16) != 0) {
                i15 = 0;
            } else {
                i15 = i11;
            }
            if ((i13 & 32) != 0) {
                i16 = list.size();
            } else {
                i16 = i12;
            }
            aVar.a(j11, eVar, i14, list, i15, i16, list2);
        }

        private final long c(e eVar) {
            return eVar.C0() / 4;
        }

        /* JADX WARN: Code restructure failed: missing block: B:54:0x00e9, code lost:
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final okio.t d(okio.h... r17) {
            /*
                Method dump skipped, instructions count: 320
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.t.a.d(okio.h[]):okio.t");
        }
    }

    public /* synthetic */ t(h[] hVarArr, int[] iArr, kotlin.jvm.internal.j jVar) {
        this(hVarArr, iArr);
    }

    @Override // yj.b
    public int b() {
        return this.f49637b.length;
    }

    @Override // yj.b, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        return d((h) obj);
    }

    public /* bridge */ boolean d(h hVar) {
        return super.contains(hVar);
    }

    @Override // yj.c, java.util.List
    /* renamed from: f */
    public h get(int i10) {
        return this.f49637b[i10];
    }

    public final h[] g() {
        return this.f49637b;
    }

    public final int[] h() {
        return this.f49638c;
    }

    public /* bridge */ int i(h hVar) {
        return super.indexOf(hVar);
    }

    @Override // yj.c, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof h)) {
            return -1;
        }
        return i((h) obj);
    }

    public /* bridge */ int j(h hVar) {
        return super.lastIndexOf(hVar);
    }

    @Override // yj.c, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof h)) {
            return -1;
        }
        return j((h) obj);
    }

    private t(h[] hVarArr, int[] iArr) {
        this.f49637b = hVarArr;
        this.f49638c = iArr;
    }
}
