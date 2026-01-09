package ki;

import cl.h;
import com.vungle.ads.fpd.AgeRange;
import com.vungle.ads.fpd.LengthOfResidence;
import com.vungle.ads.fpd.MedianHomeValueUSD;
import com.vungle.ads.fpd.MonthlyHousingCosts;
import el.f;
import gl.a2;
import gl.i0;
import gl.p1;
import gl.q1;
import gl.r0;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlinx.serialization.UnknownFieldException;
/* compiled from: Demographic.kt */
@h
/* loaded from: classes4.dex */
public final class a {
    public static final b Companion = new b(null);
    private Integer ageRange;
    private Integer lengthOfResidence;
    private Integer medianHomeValueUSD;
    private Integer monthlyHousingPaymentUSD;

    /* compiled from: Demographic.kt */
    /* renamed from: ki.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0611a implements i0<a> {
        public static final C0611a INSTANCE;
        public static final /* synthetic */ f descriptor;

        static {
            C0611a c0611a = new C0611a();
            INSTANCE = c0611a;
            q1 q1Var = new q1("com.vungle.ads.fpd.Demographic", c0611a, 4);
            q1Var.l("age_range", true);
            q1Var.l("length_of_residence", true);
            q1Var.l("median_home_value_usd", true);
            q1Var.l("monthly_housing_payment_usd", true);
            descriptor = q1Var;
        }

        private C0611a() {
        }

        @Override // gl.i0
        public cl.c<?>[] childSerializers() {
            r0 r0Var = r0.f43954a;
            return new cl.c[]{dl.a.s(r0Var), dl.a.s(r0Var), dl.a.s(r0Var), dl.a.s(r0Var)};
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
        public a deserialize(fl.e decoder) {
            Object obj;
            int i10;
            Object obj2;
            Object obj3;
            Object obj4;
            r.g(decoder, "decoder");
            f descriptor2 = getDescriptor();
            fl.c c10 = decoder.c(descriptor2);
            Object obj5 = null;
            if (c10.n()) {
                r0 r0Var = r0.f43954a;
                obj2 = c10.D(descriptor2, 0, r0Var, null);
                obj3 = c10.D(descriptor2, 1, r0Var, null);
                Object D = c10.D(descriptor2, 2, r0Var, null);
                obj4 = c10.D(descriptor2, 3, r0Var, null);
                obj = D;
                i10 = 15;
            } else {
                boolean z10 = true;
                int i11 = 0;
                Object obj6 = null;
                obj = null;
                Object obj7 = null;
                while (z10) {
                    int E = c10.E(descriptor2);
                    if (E == -1) {
                        z10 = false;
                    } else if (E == 0) {
                        obj5 = c10.D(descriptor2, 0, r0.f43954a, obj5);
                        i11 |= 1;
                    } else if (E == 1) {
                        obj6 = c10.D(descriptor2, 1, r0.f43954a, obj6);
                        i11 |= 2;
                    } else if (E == 2) {
                        obj = c10.D(descriptor2, 2, r0.f43954a, obj);
                        i11 |= 4;
                    } else if (E != 3) {
                        throw new UnknownFieldException(E);
                    } else {
                        obj7 = c10.D(descriptor2, 3, r0.f43954a, obj7);
                        i11 |= 8;
                    }
                }
                i10 = i11;
                obj2 = obj5;
                obj3 = obj6;
                obj4 = obj7;
            }
            c10.b(descriptor2);
            return new a(i10, (Integer) obj2, (Integer) obj3, (Integer) obj, (Integer) obj4, null);
        }

        @Override // cl.i
        public void serialize(fl.f encoder, a value) {
            r.g(encoder, "encoder");
            r.g(value, "value");
            f descriptor2 = getDescriptor();
            fl.d c10 = encoder.c(descriptor2);
            a.write$Self(value, c10, descriptor2);
            c10.b(descriptor2);
        }
    }

    /* compiled from: Demographic.kt */
    /* loaded from: classes4.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(j jVar) {
            this();
        }

        public final cl.c<a> serializer() {
            return C0611a.INSTANCE;
        }
    }

    public a() {
    }

    public static final void write$Self(a self, fl.d output, f serialDesc) {
        boolean z10;
        boolean z11;
        boolean z12;
        r.g(self, "self");
        r.g(output, "output");
        r.g(serialDesc, "serialDesc");
        boolean z13 = false;
        if (output.m(serialDesc, 0) || self.ageRange != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            output.k(serialDesc, 0, r0.f43954a, self.ageRange);
        }
        if (output.m(serialDesc, 1) || self.lengthOfResidence != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            output.k(serialDesc, 1, r0.f43954a, self.lengthOfResidence);
        }
        if (output.m(serialDesc, 2) || self.medianHomeValueUSD != null) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            output.k(serialDesc, 2, r0.f43954a, self.medianHomeValueUSD);
        }
        if (output.m(serialDesc, 3) || self.monthlyHousingPaymentUSD != null) {
            z13 = true;
        }
        if (z13) {
            output.k(serialDesc, 3, r0.f43954a, self.monthlyHousingPaymentUSD);
        }
    }

    public final a setAgeRange(int i10) {
        this.ageRange = Integer.valueOf(AgeRange.Companion.fromAge$vungle_ads_release(i10).getId());
        return this;
    }

    public final a setLengthOfResidence(int i10) {
        this.lengthOfResidence = Integer.valueOf(LengthOfResidence.Companion.fromYears$vungle_ads_release(i10).getId());
        return this;
    }

    public final a setMedianHomeValueUSD(int i10) {
        this.medianHomeValueUSD = Integer.valueOf(MedianHomeValueUSD.Companion.fromPrice$vungle_ads_release(i10).getId());
        return this;
    }

    public final a setMonthlyHousingCosts(int i10) {
        this.monthlyHousingPaymentUSD = Integer.valueOf(MonthlyHousingCosts.Companion.fromCost$vungle_ads_release(i10).getId());
        return this;
    }

    public /* synthetic */ a(int i10, Integer num, Integer num2, Integer num3, Integer num4, a2 a2Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, C0611a.INSTANCE.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.ageRange = null;
        } else {
            this.ageRange = num;
        }
        if ((i10 & 2) == 0) {
            this.lengthOfResidence = null;
        } else {
            this.lengthOfResidence = num2;
        }
        if ((i10 & 4) == 0) {
            this.medianHomeValueUSD = null;
        } else {
            this.medianHomeValueUSD = num3;
        }
        if ((i10 & 8) == 0) {
            this.monthlyHousingPaymentUSD = null;
        } else {
            this.monthlyHousingPaymentUSD = num4;
        }
    }

    private static /* synthetic */ void getAgeRange$annotations() {
    }

    private static /* synthetic */ void getLengthOfResidence$annotations() {
    }

    private static /* synthetic */ void getMedianHomeValueUSD$annotations() {
    }

    private static /* synthetic */ void getMonthlyHousingPaymentUSD$annotations() {
    }
}
