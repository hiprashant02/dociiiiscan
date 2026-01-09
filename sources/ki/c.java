package ki;

import cl.h;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import el.f;
import gl.a2;
import gl.f2;
import gl.i0;
import gl.p1;
import gl.q1;
import gl.r0;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlinx.serialization.UnknownFieldException;
/* compiled from: Location.kt */
@h
/* loaded from: classes4.dex */
public final class c {
    public static final b Companion = new b(null);
    private String country;
    private Integer dma;
    private String regionState;

    /* compiled from: Location.kt */
    /* loaded from: classes4.dex */
    public static final class a implements i0<c> {
        public static final a INSTANCE;
        public static final /* synthetic */ f descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            q1 q1Var = new q1("com.vungle.ads.fpd.Location", aVar, 3);
            q1Var.l(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY, true);
            q1Var.l("region_state", true);
            q1Var.l("dma", true);
            descriptor = q1Var;
        }

        private a() {
        }

        @Override // gl.i0
        public cl.c<?>[] childSerializers() {
            f2 f2Var = f2.f43867a;
            return new cl.c[]{dl.a.s(f2Var), dl.a.s(f2Var), dl.a.s(r0.f43954a)};
        }

        @Override // cl.c, cl.i, cl.b
        public f getDescriptor() {
            return descriptor;
        }

        @Override // gl.i0
        public cl.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        @Override // cl.b
        public c deserialize(fl.e decoder) {
            int i10;
            Object obj;
            Object obj2;
            r.g(decoder, "decoder");
            f descriptor2 = getDescriptor();
            fl.c c10 = decoder.c(descriptor2);
            Object obj3 = null;
            if (c10.n()) {
                f2 f2Var = f2.f43867a;
                Object D = c10.D(descriptor2, 0, f2Var, null);
                obj = c10.D(descriptor2, 1, f2Var, null);
                obj2 = c10.D(descriptor2, 2, r0.f43954a, null);
                obj3 = D;
                i10 = 7;
            } else {
                boolean z10 = true;
                int i11 = 0;
                Object obj4 = null;
                Object obj5 = null;
                while (z10) {
                    int E = c10.E(descriptor2);
                    if (E == -1) {
                        z10 = false;
                    } else if (E == 0) {
                        obj3 = c10.D(descriptor2, 0, f2.f43867a, obj3);
                        i11 |= 1;
                    } else if (E == 1) {
                        obj4 = c10.D(descriptor2, 1, f2.f43867a, obj4);
                        i11 |= 2;
                    } else if (E != 2) {
                        throw new UnknownFieldException(E);
                    } else {
                        obj5 = c10.D(descriptor2, 2, r0.f43954a, obj5);
                        i11 |= 4;
                    }
                }
                i10 = i11;
                obj = obj4;
                obj2 = obj5;
            }
            c10.b(descriptor2);
            return new c(i10, (String) obj3, (String) obj, (Integer) obj2, null);
        }

        @Override // cl.i
        public void serialize(fl.f encoder, c value) {
            r.g(encoder, "encoder");
            r.g(value, "value");
            f descriptor2 = getDescriptor();
            fl.d c10 = encoder.c(descriptor2);
            c.write$Self(value, c10, descriptor2);
            c10.b(descriptor2);
        }
    }

    /* compiled from: Location.kt */
    /* loaded from: classes4.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(j jVar) {
            this();
        }

        public final cl.c<c> serializer() {
            return a.INSTANCE;
        }
    }

    public c() {
    }

    public static final void write$Self(c self, fl.d output, f serialDesc) {
        boolean z10;
        boolean z11;
        r.g(self, "self");
        r.g(output, "output");
        r.g(serialDesc, "serialDesc");
        boolean z12 = false;
        if (output.m(serialDesc, 0) || self.country != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            output.k(serialDesc, 0, f2.f43867a, self.country);
        }
        if (output.m(serialDesc, 1) || self.regionState != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            output.k(serialDesc, 1, f2.f43867a, self.regionState);
        }
        if (output.m(serialDesc, 2) || self.dma != null) {
            z12 = true;
        }
        if (z12) {
            output.k(serialDesc, 2, r0.f43954a, self.dma);
        }
    }

    public final c setCountry(String country) {
        r.g(country, "country");
        this.country = country;
        return this;
    }

    public final c setDma(int i10) {
        this.dma = Integer.valueOf(i10);
        return this;
    }

    public final c setRegionState(String regionState) {
        r.g(regionState, "regionState");
        this.regionState = regionState;
        return this;
    }

    public /* synthetic */ c(int i10, String str, String str2, Integer num, a2 a2Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.INSTANCE.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.country = null;
        } else {
            this.country = str;
        }
        if ((i10 & 2) == 0) {
            this.regionState = null;
        } else {
            this.regionState = str2;
        }
        if ((i10 & 4) == 0) {
            this.dma = null;
        } else {
            this.dma = num;
        }
    }

    private static /* synthetic */ void getCountry$annotations() {
    }

    private static /* synthetic */ void getDma$annotations() {
    }

    private static /* synthetic */ void getRegionState$annotations() {
    }
}
