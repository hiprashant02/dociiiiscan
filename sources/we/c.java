package we;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.j;
import com.google.zxing.k;
import com.google.zxing.qrcode.decoder.g;
import he.h;
import java.util.Map;
/* compiled from: Detector.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private final he.b f54242a;

    /* renamed from: b  reason: collision with root package name */
    private k f54243b;

    public c(he.b bVar) {
        this.f54242a = bVar;
    }

    private float b(j jVar, j jVar2) {
        float j10 = j((int) jVar.c(), (int) jVar.d(), (int) jVar2.c(), (int) jVar2.d());
        float j11 = j((int) jVar2.c(), (int) jVar2.d(), (int) jVar.c(), (int) jVar.d());
        if (Float.isNaN(j10)) {
            return j11 / 7.0f;
        }
        if (Float.isNaN(j11)) {
            return j10 / 7.0f;
        }
        return (j10 + j11) / 14.0f;
    }

    private static int c(j jVar, j jVar2, j jVar3, float f10) {
        int c10 = ((ie.a.c(j.b(jVar, jVar2) / f10) + ie.a.c(j.b(jVar, jVar3) / f10)) / 2) + 7;
        int i10 = c10 & 3;
        if (i10 != 0) {
            if (i10 != 2) {
                if (i10 == 3) {
                    throw NotFoundException.a();
                }
                return c10;
            }
            return c10 - 1;
        }
        return c10 + 1;
    }

    private static he.j d(j jVar, j jVar2, j jVar3, j jVar4, int i10) {
        float c10;
        float d10;
        float f10;
        float f11 = i10 - 3.5f;
        if (jVar4 != null) {
            c10 = jVar4.c();
            d10 = jVar4.d();
            f10 = f11 - 3.0f;
        } else {
            c10 = (jVar2.c() - jVar.c()) + jVar3.c();
            d10 = (jVar2.d() - jVar.d()) + jVar3.d();
            f10 = f11;
        }
        return he.j.b(3.5f, 3.5f, f11, 3.5f, f10, f10, 3.5f, f11, jVar.c(), jVar.d(), jVar2.c(), jVar2.d(), c10, d10, jVar3.c(), jVar3.d());
    }

    private static he.b h(he.b bVar, he.j jVar, int i10) {
        return h.b().d(bVar, i10, i10, jVar);
    }

    private float i(int i10, int i11, int i12, int i13) {
        boolean z10;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        c cVar;
        boolean z11;
        boolean z12;
        boolean z13 = true;
        if (Math.abs(i13 - i11) > Math.abs(i12 - i10)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i15 = i10;
            i14 = i11;
            i17 = i12;
            i16 = i13;
        } else {
            i14 = i10;
            i15 = i11;
            i16 = i12;
            i17 = i13;
        }
        int abs = Math.abs(i16 - i14);
        int abs2 = Math.abs(i17 - i15);
        int i23 = 2;
        int i24 = (-abs) / 2;
        int i25 = -1;
        if (i14 < i16) {
            i18 = 1;
        } else {
            i18 = -1;
        }
        if (i15 < i17) {
            i25 = 1;
        }
        int i26 = i16 + i18;
        int i27 = i14;
        int i28 = i15;
        int i29 = 0;
        while (true) {
            if (i27 != i26) {
                if (z10) {
                    i21 = i28;
                } else {
                    i21 = i27;
                }
                if (z10) {
                    i22 = i27;
                } else {
                    i22 = i28;
                }
                if (i29 == z13) {
                    z11 = z10;
                    z12 = z13;
                    i19 = i26;
                    cVar = this;
                } else {
                    cVar = this;
                    z11 = z10;
                    i19 = i26;
                    z12 = false;
                }
                if (z12 == cVar.f54242a.e(i21, i22)) {
                    if (i29 == 2) {
                        return ie.a.b(i27, i28, i14, i15);
                    }
                    i29++;
                }
                i24 += abs2;
                if (i24 > 0) {
                    if (i28 != i17) {
                        i28 += i25;
                        i24 -= abs;
                    } else {
                        i20 = 2;
                        break;
                    }
                }
                i27 += i18;
                i26 = i19;
                z10 = z11;
                z13 = true;
                i23 = 2;
            } else {
                i19 = i26;
                i20 = i23;
                break;
            }
        }
        if (i29 == i20) {
            return ie.a.b(i19, i17, i14, i15);
        }
        return Float.NaN;
    }

    private float j(int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float i14 = i(i10, i11, i12, i13);
        int i15 = i10 - (i12 - i10);
        int i16 = 0;
        if (i15 < 0) {
            f10 = i10 / (i10 - i15);
            i15 = 0;
        } else if (i15 >= this.f54242a.l()) {
            f10 = ((this.f54242a.l() - 1) - i10) / (i15 - i10);
            i15 = this.f54242a.l() - 1;
        } else {
            f10 = 1.0f;
        }
        float f12 = i11;
        int i17 = (int) (f12 - ((i13 - i11) * f10));
        if (i17 < 0) {
            f11 = f12 / (i11 - i17);
        } else if (i17 >= this.f54242a.i()) {
            f11 = ((this.f54242a.i() - 1) - i11) / (i17 - i11);
            i16 = this.f54242a.i() - 1;
        } else {
            i16 = i17;
            f11 = 1.0f;
        }
        return (i14 + i(i10, i11, (int) (i10 + ((i15 - i10) * f11)), i16)) - 1.0f;
    }

    protected final float a(j jVar, j jVar2, j jVar3) {
        return (b(jVar, jVar2) + b(jVar, jVar3)) / 2.0f;
    }

    public final he.f e(Map<DecodeHintType, ?> map) {
        k kVar;
        if (map == null) {
            kVar = null;
        } else {
            kVar = (k) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        }
        this.f54243b = kVar;
        return g(new e(this.f54242a, kVar).f(map));
    }

    protected final a f(float f10, int i10, int i11, float f11) {
        int i12 = (int) (f11 * f10);
        int max = Math.max(0, i10 - i12);
        int min = Math.min(this.f54242a.l() - 1, i10 + i12) - max;
        float f12 = 3.0f * f10;
        if (min >= f12) {
            int max2 = Math.max(0, i11 - i12);
            int min2 = Math.min(this.f54242a.i() - 1, i11 + i12) - max2;
            if (min2 >= f12) {
                return new b(this.f54242a, max, max2, min, min2, f10, this.f54243b).c();
            }
            throw NotFoundException.a();
        }
        throw NotFoundException.a();
    }

    protected final he.f g(f fVar) {
        a aVar;
        d b10 = fVar.b();
        d c10 = fVar.c();
        d a10 = fVar.a();
        float a11 = a(b10, c10, a10);
        if (a11 >= 1.0f) {
            int c11 = c(b10, c10, a10, a11);
            g g10 = g.g(c11);
            int e10 = g10.e() - 7;
            if (g10.d().length > 0) {
                float c12 = (c10.c() - b10.c()) + a10.c();
                float d10 = (c10.d() - b10.d()) + a10.d();
                float f10 = 1.0f - (3.0f / e10);
                int c13 = (int) (b10.c() + ((c12 - b10.c()) * f10));
                int d11 = (int) (b10.d() + (f10 * (d10 - b10.d())));
                for (int i10 = 4; i10 <= 16; i10 <<= 1) {
                    try {
                        aVar = f(a11, c13, d11, i10);
                        break;
                    } catch (NotFoundException unused) {
                    }
                }
            }
            aVar = null;
            return new he.f(h(this.f54242a, d(b10, c10, a10, aVar, c11), c11), aVar == null ? new j[]{a10, b10, c10} : new j[]{a10, b10, c10, aVar});
        }
        throw NotFoundException.a();
    }
}
