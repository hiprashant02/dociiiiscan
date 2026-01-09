package ki;

import cl.h;
import com.facebook.spectrum.image.ImageSize;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.vungle.ads.internal.util.q;
import el.f;
import gl.a2;
import gl.f2;
import gl.h0;
import gl.i;
import gl.i0;
import gl.p1;
import gl.q1;
import java.util.List;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlinx.serialization.UnknownFieldException;
import okhttp3.internal.http2.Http2;
import yj.z;
/* compiled from: Revenue.kt */
@h
/* loaded from: classes4.dex */
public final class d {
    public static final b Companion = new b(null);
    private Float earningsByPlacementUSD;
    private Boolean isUserAPurchaser;
    private Boolean isUserASubscriber;
    private Float last30DaysMeanSpendUSD;
    private Float last30DaysMedianSpendUSD;
    private Float last30DaysPlacementFillRate;
    private Float last30DaysTotalSpendUSD;
    private Float last30DaysUserLtvUSD;
    private Float last30DaysUserPltvUSD;
    private Float last7DaysMeanSpendUSD;
    private Float last7DaysMedianSpendUSD;
    private Float last7DaysPlacementFillRate;
    private Float last7DaysTotalSpendUSD;
    private Float last7DaysUserLtvUSD;
    private Float last7DaysUserPltvUSD;
    private List<String> topNAdomain;
    private Float totalEarningsUSD;

    /* compiled from: Revenue.kt */
    /* loaded from: classes4.dex */
    public static final class a implements i0<d> {
        public static final a INSTANCE;
        public static final /* synthetic */ f descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            q1 q1Var = new q1("com.vungle.ads.fpd.Revenue", aVar, 17);
            q1Var.l("total_earnings_usd", true);
            q1Var.l("earnings_by_placement_usd", true);
            q1Var.l("top_n_adomain", true);
            q1Var.l("is_user_a_purchaser", true);
            q1Var.l("is_user_a_subscriber", true);
            q1Var.l("last_7_days_total_spend_usd", true);
            q1Var.l("last_7_days_median_spend_usd", true);
            q1Var.l("last_7_days_mean_spend_usd", true);
            q1Var.l("last_30_days_total_spend_usd", true);
            q1Var.l("last_30_days_median_spend_usd", true);
            q1Var.l("last_30_days_mean_spend_usd", true);
            q1Var.l("last_7_days_user_pltv_usd", true);
            q1Var.l("last_7_days_user_ltv_usd", true);
            q1Var.l("last_30_days_user_pltv_usd", true);
            q1Var.l("last_30_days_user_ltv_usd", true);
            q1Var.l("last_7_days_placement_fill_rate", true);
            q1Var.l("last_30_days_placement_fill_rate", true);
            descriptor = q1Var;
        }

        private a() {
        }

        @Override // gl.i0
        public cl.c<?>[] childSerializers() {
            h0 h0Var = h0.f43881a;
            i iVar = i.f43886a;
            return new cl.c[]{dl.a.s(h0Var), dl.a.s(h0Var), dl.a.s(new gl.f(f2.f43867a)), dl.a.s(iVar), dl.a.s(iVar), dl.a.s(h0Var), dl.a.s(h0Var), dl.a.s(h0Var), dl.a.s(h0Var), dl.a.s(h0Var), dl.a.s(h0Var), dl.a.s(h0Var), dl.a.s(h0Var), dl.a.s(h0Var), dl.a.s(h0Var), dl.a.s(h0Var), dl.a.s(h0Var)};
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
        public d deserialize(fl.e decoder) {
            Float f10;
            Float f11;
            int i10;
            Object obj;
            Object obj2;
            Object obj3;
            Object obj4;
            Object obj5;
            Object obj6;
            Object obj7;
            Object obj8;
            Object obj9;
            Object obj10;
            Object obj11;
            Object obj12;
            Object obj13;
            Object obj14;
            Object obj15;
            Object obj16;
            Object obj17;
            Object obj18;
            Object obj19;
            Object obj20;
            Float f12;
            r.g(decoder, "decoder");
            f descriptor2 = getDescriptor();
            fl.c c10 = decoder.c(descriptor2);
            if (c10.n()) {
                h0 h0Var = h0.f43881a;
                Object D = c10.D(descriptor2, 0, h0Var, null);
                Object D2 = c10.D(descriptor2, 1, h0Var, null);
                Object D3 = c10.D(descriptor2, 2, new gl.f(f2.f43867a), null);
                i iVar = i.f43886a;
                Object D4 = c10.D(descriptor2, 3, iVar, null);
                obj8 = c10.D(descriptor2, 4, iVar, null);
                obj12 = c10.D(descriptor2, 5, h0Var, null);
                obj14 = c10.D(descriptor2, 6, h0Var, null);
                obj11 = c10.D(descriptor2, 7, h0Var, null);
                obj13 = c10.D(descriptor2, 8, h0Var, null);
                obj10 = c10.D(descriptor2, 9, h0Var, null);
                obj15 = c10.D(descriptor2, 10, h0Var, null);
                obj9 = c10.D(descriptor2, 11, h0Var, null);
                obj7 = c10.D(descriptor2, 12, h0Var, null);
                obj6 = c10.D(descriptor2, 13, h0Var, null);
                obj5 = c10.D(descriptor2, 14, h0Var, null);
                Object D5 = c10.D(descriptor2, 15, h0Var, null);
                obj = c10.D(descriptor2, 16, h0Var, null);
                i10 = 131071;
                obj3 = D4;
                f11 = D;
                f10 = D2;
                obj4 = D5;
                obj2 = D3;
            } else {
                boolean z10 = true;
                Object obj21 = null;
                Object obj22 = null;
                Object obj23 = null;
                f10 = null;
                Object obj24 = null;
                Object obj25 = null;
                Object obj26 = null;
                Object obj27 = null;
                Object obj28 = null;
                Object obj29 = null;
                Object obj30 = null;
                Object obj31 = null;
                Object obj32 = null;
                Object obj33 = null;
                Object obj34 = null;
                Float f13 = null;
                int i11 = 0;
                Object obj35 = null;
                while (z10) {
                    int E = c10.E(descriptor2);
                    switch (E) {
                        case -1:
                            obj16 = obj35;
                            obj17 = obj23;
                            obj18 = f13;
                            obj19 = obj21;
                            z10 = false;
                            obj23 = obj17;
                            obj21 = obj19;
                            f13 = obj18;
                            obj35 = obj16;
                            break;
                        case 0:
                            obj16 = obj35;
                            obj17 = obj23;
                            Float f14 = f13;
                            obj19 = obj21;
                            obj18 = c10.D(descriptor2, 0, h0.f43881a, f14);
                            i11 |= 1;
                            obj23 = obj17;
                            obj21 = obj19;
                            f13 = obj18;
                            obj35 = obj16;
                            break;
                        case 1:
                            f10 = c10.D(descriptor2, 1, h0.f43881a, f10);
                            i11 |= 2;
                            obj23 = obj23;
                            obj35 = obj35;
                            break;
                        case 2:
                            obj20 = obj23;
                            f12 = f10;
                            obj35 = c10.D(descriptor2, 2, new gl.f(f2.f43867a), obj35);
                            i11 |= 4;
                            obj23 = obj20;
                            f10 = f12;
                            break;
                        case 3:
                            obj20 = obj23;
                            f12 = f10;
                            obj22 = c10.D(descriptor2, 3, i.f43886a, obj22);
                            i11 |= 8;
                            obj23 = obj20;
                            f10 = f12;
                            break;
                        case 4:
                            obj20 = obj23;
                            f12 = f10;
                            obj21 = c10.D(descriptor2, 4, i.f43886a, obj21);
                            i11 |= 16;
                            obj23 = obj20;
                            f10 = f12;
                            break;
                        case 5:
                            obj20 = obj23;
                            f12 = f10;
                            obj28 = c10.D(descriptor2, 5, h0.f43881a, obj28);
                            i11 |= 32;
                            obj23 = obj20;
                            f10 = f12;
                            break;
                        case 6:
                            obj20 = obj23;
                            f12 = f10;
                            obj29 = c10.D(descriptor2, 6, h0.f43881a, obj29);
                            i11 |= 64;
                            obj23 = obj20;
                            f10 = f12;
                            break;
                        case 7:
                            obj20 = obj23;
                            f12 = f10;
                            obj27 = c10.D(descriptor2, 7, h0.f43881a, obj27);
                            i11 |= 128;
                            obj23 = obj20;
                            f10 = f12;
                            break;
                        case 8:
                            obj20 = obj23;
                            f12 = f10;
                            obj26 = c10.D(descriptor2, 8, h0.f43881a, obj26);
                            i11 |= 256;
                            obj23 = obj20;
                            f10 = f12;
                            break;
                        case 9:
                            obj20 = obj23;
                            f12 = f10;
                            obj25 = c10.D(descriptor2, 9, h0.f43881a, obj25);
                            i11 |= 512;
                            obj23 = obj20;
                            f10 = f12;
                            break;
                        case 10:
                            obj20 = obj23;
                            f12 = f10;
                            obj30 = c10.D(descriptor2, 10, h0.f43881a, obj30);
                            i11 |= 1024;
                            obj23 = obj20;
                            f10 = f12;
                            break;
                        case 11:
                            obj20 = obj23;
                            f12 = f10;
                            obj24 = c10.D(descriptor2, 11, h0.f43881a, obj24);
                            i11 |= 2048;
                            obj23 = obj20;
                            f10 = f12;
                            break;
                        case 12:
                            f12 = f10;
                            obj31 = c10.D(descriptor2, 12, h0.f43881a, obj31);
                            i11 |= 4096;
                            obj23 = obj23;
                            obj32 = obj32;
                            f10 = f12;
                            break;
                        case 13:
                            f12 = f10;
                            obj32 = c10.D(descriptor2, 13, h0.f43881a, obj32);
                            i11 |= UserMetadata.MAX_INTERNAL_KEY_SIZE;
                            obj23 = obj23;
                            obj33 = obj33;
                            f10 = f12;
                            break;
                        case 14:
                            f12 = f10;
                            obj33 = c10.D(descriptor2, 14, h0.f43881a, obj33);
                            i11 |= Http2.INITIAL_MAX_FRAME_SIZE;
                            obj23 = obj23;
                            obj34 = obj34;
                            f10 = f12;
                            break;
                        case 15:
                            f12 = f10;
                            obj20 = obj23;
                            obj34 = c10.D(descriptor2, 15, h0.f43881a, obj34);
                            i11 |= 32768;
                            obj23 = obj20;
                            f10 = f12;
                            break;
                        case 16:
                            obj23 = c10.D(descriptor2, 16, h0.f43881a, obj23);
                            i11 |= ImageSize.MAX_IMAGE_SIDE_DIMENSION;
                            f10 = f10;
                            break;
                        default:
                            throw new UnknownFieldException(E);
                    }
                }
                Object obj36 = obj35;
                Float f15 = f13;
                Object obj37 = obj21;
                f11 = f15;
                i10 = i11;
                obj = obj23;
                obj2 = obj36;
                obj3 = obj22;
                obj4 = obj34;
                obj5 = obj33;
                obj6 = obj32;
                obj7 = obj31;
                obj8 = obj37;
                Object obj38 = obj30;
                obj9 = obj24;
                obj10 = obj25;
                obj11 = obj27;
                obj12 = obj28;
                obj13 = obj26;
                obj14 = obj29;
                obj15 = obj38;
            }
            c10.b(descriptor2);
            return new d(i10, f11, f10, (List) obj2, (Boolean) obj3, (Boolean) obj8, (Float) obj12, (Float) obj14, (Float) obj11, (Float) obj13, (Float) obj10, (Float) obj15, (Float) obj9, (Float) obj7, (Float) obj6, (Float) obj5, (Float) obj4, (Float) obj, null);
        }

        @Override // cl.i
        public void serialize(fl.f encoder, d value) {
            r.g(encoder, "encoder");
            r.g(value, "value");
            f descriptor2 = getDescriptor();
            fl.d c10 = encoder.c(descriptor2);
            d.write$Self(value, c10, descriptor2);
            c10.b(descriptor2);
        }
    }

    /* compiled from: Revenue.kt */
    /* loaded from: classes4.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(j jVar) {
            this();
        }

        public final cl.c<d> serializer() {
            return a.INSTANCE;
        }
    }

    public d() {
    }

    public static final void write$Self(d self, fl.d output, f serialDesc) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        r.g(self, "self");
        r.g(output, "output");
        r.g(serialDesc, "serialDesc");
        boolean z26 = false;
        if (output.m(serialDesc, 0) || self.totalEarningsUSD != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            output.k(serialDesc, 0, h0.f43881a, self.totalEarningsUSD);
        }
        if (output.m(serialDesc, 1) || self.earningsByPlacementUSD != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            output.k(serialDesc, 1, h0.f43881a, self.earningsByPlacementUSD);
        }
        if (output.m(serialDesc, 2) || self.topNAdomain != null) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            output.k(serialDesc, 2, new gl.f(f2.f43867a), self.topNAdomain);
        }
        if (output.m(serialDesc, 3) || self.isUserAPurchaser != null) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (z13) {
            output.k(serialDesc, 3, i.f43886a, self.isUserAPurchaser);
        }
        if (output.m(serialDesc, 4) || self.isUserASubscriber != null) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (z14) {
            output.k(serialDesc, 4, i.f43886a, self.isUserASubscriber);
        }
        if (output.m(serialDesc, 5) || self.last7DaysTotalSpendUSD != null) {
            z15 = true;
        } else {
            z15 = false;
        }
        if (z15) {
            output.k(serialDesc, 5, h0.f43881a, self.last7DaysTotalSpendUSD);
        }
        if (output.m(serialDesc, 6) || self.last7DaysMedianSpendUSD != null) {
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            output.k(serialDesc, 6, h0.f43881a, self.last7DaysMedianSpendUSD);
        }
        if (output.m(serialDesc, 7) || self.last7DaysMeanSpendUSD != null) {
            z17 = true;
        } else {
            z17 = false;
        }
        if (z17) {
            output.k(serialDesc, 7, h0.f43881a, self.last7DaysMeanSpendUSD);
        }
        if (output.m(serialDesc, 8) || self.last30DaysTotalSpendUSD != null) {
            z18 = true;
        } else {
            z18 = false;
        }
        if (z18) {
            output.k(serialDesc, 8, h0.f43881a, self.last30DaysTotalSpendUSD);
        }
        if (output.m(serialDesc, 9) || self.last30DaysMedianSpendUSD != null) {
            z19 = true;
        } else {
            z19 = false;
        }
        if (z19) {
            output.k(serialDesc, 9, h0.f43881a, self.last30DaysMedianSpendUSD);
        }
        if (output.m(serialDesc, 10) || self.last30DaysMeanSpendUSD != null) {
            z20 = true;
        } else {
            z20 = false;
        }
        if (z20) {
            output.k(serialDesc, 10, h0.f43881a, self.last30DaysMeanSpendUSD);
        }
        if (output.m(serialDesc, 11) || self.last7DaysUserPltvUSD != null) {
            z21 = true;
        } else {
            z21 = false;
        }
        if (z21) {
            output.k(serialDesc, 11, h0.f43881a, self.last7DaysUserPltvUSD);
        }
        if (output.m(serialDesc, 12) || self.last7DaysUserLtvUSD != null) {
            z22 = true;
        } else {
            z22 = false;
        }
        if (z22) {
            output.k(serialDesc, 12, h0.f43881a, self.last7DaysUserLtvUSD);
        }
        if (output.m(serialDesc, 13) || self.last30DaysUserPltvUSD != null) {
            z23 = true;
        } else {
            z23 = false;
        }
        if (z23) {
            output.k(serialDesc, 13, h0.f43881a, self.last30DaysUserPltvUSD);
        }
        if (output.m(serialDesc, 14) || self.last30DaysUserLtvUSD != null) {
            z24 = true;
        } else {
            z24 = false;
        }
        if (z24) {
            output.k(serialDesc, 14, h0.f43881a, self.last30DaysUserLtvUSD);
        }
        if (output.m(serialDesc, 15) || self.last7DaysPlacementFillRate != null) {
            z25 = true;
        } else {
            z25 = false;
        }
        if (z25) {
            output.k(serialDesc, 15, h0.f43881a, self.last7DaysPlacementFillRate);
        }
        if (output.m(serialDesc, 16) || self.last30DaysPlacementFillRate != null) {
            z26 = true;
        }
        if (z26) {
            output.k(serialDesc, 16, h0.f43881a, self.last30DaysPlacementFillRate);
        }
    }

    public final d setEarningsByPlacement(float f10) {
        if (q.isInRange$default(q.INSTANCE, f10, 0.0f, 0.0f, 4, (Object) null)) {
            this.earningsByPlacementUSD = Float.valueOf(f10);
        }
        return this;
    }

    public final d setIsUserAPurchaser(boolean z10) {
        this.isUserAPurchaser = Boolean.valueOf(z10);
        return this;
    }

    public final d setIsUserASubscriber(boolean z10) {
        this.isUserASubscriber = Boolean.valueOf(z10);
        return this;
    }

    public final d setLast30DaysMeanSpendUsd(float f10) {
        if (q.isInRange$default(q.INSTANCE, f10, 0.0f, 0.0f, 4, (Object) null)) {
            this.last30DaysMeanSpendUSD = Float.valueOf(f10);
        }
        return this;
    }

    public final d setLast30DaysMedianSpendUsd(float f10) {
        if (q.isInRange$default(q.INSTANCE, f10, 0.0f, 0.0f, 4, (Object) null)) {
            this.last30DaysMedianSpendUSD = Float.valueOf(f10);
        }
        return this;
    }

    public final d setLast30DaysPlacementFillRate(float f10) {
        if (q.INSTANCE.isInRange(f10, 0.0f, 100.0f)) {
            this.last30DaysPlacementFillRate = Float.valueOf(f10);
        }
        return this;
    }

    public final d setLast30DaysTotalSpendUsd(float f10) {
        if (q.isInRange$default(q.INSTANCE, f10, 0.0f, 0.0f, 4, (Object) null)) {
            this.last30DaysTotalSpendUSD = Float.valueOf(f10);
        }
        return this;
    }

    public final d setLast30DaysUserLtvUsd(float f10) {
        if (q.isInRange$default(q.INSTANCE, f10, 0.0f, 0.0f, 4, (Object) null)) {
            this.last30DaysUserLtvUSD = Float.valueOf(f10);
        }
        return this;
    }

    public final d setLast30DaysUserPltvUsd(float f10) {
        if (q.isInRange$default(q.INSTANCE, f10, 0.0f, 0.0f, 4, (Object) null)) {
            this.last30DaysUserPltvUSD = Float.valueOf(f10);
        }
        return this;
    }

    public final d setLast7DaysMeanSpendUsd(float f10) {
        if (q.isInRange$default(q.INSTANCE, f10, 0.0f, 0.0f, 4, (Object) null)) {
            this.last7DaysMeanSpendUSD = Float.valueOf(f10);
        }
        return this;
    }

    public final d setLast7DaysMedianSpendUsd(float f10) {
        if (q.isInRange$default(q.INSTANCE, f10, 0.0f, 0.0f, 4, (Object) null)) {
            this.last7DaysMedianSpendUSD = Float.valueOf(f10);
        }
        return this;
    }

    public final d setLast7DaysPlacementFillRate(float f10) {
        if (q.INSTANCE.isInRange(f10, 0.0f, 100.0f)) {
            this.last7DaysPlacementFillRate = Float.valueOf(f10);
        }
        return this;
    }

    public final d setLast7DaysTotalSpendUsd(float f10) {
        if (q.isInRange$default(q.INSTANCE, f10, 0.0f, 0.0f, 4, (Object) null)) {
            this.last7DaysTotalSpendUSD = Float.valueOf(f10);
        }
        return this;
    }

    public final d setLast7DaysUserLtvUsd(float f10) {
        if (q.isInRange$default(q.INSTANCE, f10, 0.0f, 0.0f, 4, (Object) null)) {
            this.last7DaysUserLtvUSD = Float.valueOf(f10);
        }
        return this;
    }

    public final d setLast7DaysUserPltvUsd(float f10) {
        if (q.isInRange$default(q.INSTANCE, f10, 0.0f, 0.0f, 4, (Object) null)) {
            this.last7DaysUserPltvUSD = Float.valueOf(f10);
        }
        return this;
    }

    public final d setTopNAdomain(List<String> list) {
        List<String> list2;
        if (list != null) {
            list2 = z.k0(list);
        } else {
            list2 = null;
        }
        this.topNAdomain = list2;
        return this;
    }

    public final d setTotalEarningsUsd(float f10) {
        if (q.isInRange$default(q.INSTANCE, f10, 0.0f, 0.0f, 4, (Object) null)) {
            this.totalEarningsUSD = Float.valueOf(f10);
        }
        return this;
    }

    public /* synthetic */ d(int i10, Float f10, Float f11, List list, Boolean bool, Boolean bool2, Float f12, Float f13, Float f14, Float f15, Float f16, Float f17, Float f18, Float f19, Float f20, Float f21, Float f22, Float f23, a2 a2Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.INSTANCE.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.totalEarningsUSD = null;
        } else {
            this.totalEarningsUSD = f10;
        }
        if ((i10 & 2) == 0) {
            this.earningsByPlacementUSD = null;
        } else {
            this.earningsByPlacementUSD = f11;
        }
        if ((i10 & 4) == 0) {
            this.topNAdomain = null;
        } else {
            this.topNAdomain = list;
        }
        if ((i10 & 8) == 0) {
            this.isUserAPurchaser = null;
        } else {
            this.isUserAPurchaser = bool;
        }
        if ((i10 & 16) == 0) {
            this.isUserASubscriber = null;
        } else {
            this.isUserASubscriber = bool2;
        }
        if ((i10 & 32) == 0) {
            this.last7DaysTotalSpendUSD = null;
        } else {
            this.last7DaysTotalSpendUSD = f12;
        }
        if ((i10 & 64) == 0) {
            this.last7DaysMedianSpendUSD = null;
        } else {
            this.last7DaysMedianSpendUSD = f13;
        }
        if ((i10 & 128) == 0) {
            this.last7DaysMeanSpendUSD = null;
        } else {
            this.last7DaysMeanSpendUSD = f14;
        }
        if ((i10 & 256) == 0) {
            this.last30DaysTotalSpendUSD = null;
        } else {
            this.last30DaysTotalSpendUSD = f15;
        }
        if ((i10 & 512) == 0) {
            this.last30DaysMedianSpendUSD = null;
        } else {
            this.last30DaysMedianSpendUSD = f16;
        }
        if ((i10 & 1024) == 0) {
            this.last30DaysMeanSpendUSD = null;
        } else {
            this.last30DaysMeanSpendUSD = f17;
        }
        if ((i10 & 2048) == 0) {
            this.last7DaysUserPltvUSD = null;
        } else {
            this.last7DaysUserPltvUSD = f18;
        }
        if ((i10 & 4096) == 0) {
            this.last7DaysUserLtvUSD = null;
        } else {
            this.last7DaysUserLtvUSD = f19;
        }
        if ((i10 & UserMetadata.MAX_INTERNAL_KEY_SIZE) == 0) {
            this.last30DaysUserPltvUSD = null;
        } else {
            this.last30DaysUserPltvUSD = f20;
        }
        if ((i10 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
            this.last30DaysUserLtvUSD = null;
        } else {
            this.last30DaysUserLtvUSD = f21;
        }
        if ((32768 & i10) == 0) {
            this.last7DaysPlacementFillRate = null;
        } else {
            this.last7DaysPlacementFillRate = f22;
        }
        if ((i10 & ImageSize.MAX_IMAGE_SIDE_DIMENSION) == 0) {
            this.last30DaysPlacementFillRate = null;
        } else {
            this.last30DaysPlacementFillRate = f23;
        }
    }

    private static /* synthetic */ void getEarningsByPlacementUSD$annotations() {
    }

    private static /* synthetic */ void getLast30DaysMeanSpendUSD$annotations() {
    }

    private static /* synthetic */ void getLast30DaysMedianSpendUSD$annotations() {
    }

    private static /* synthetic */ void getLast30DaysPlacementFillRate$annotations() {
    }

    private static /* synthetic */ void getLast30DaysTotalSpendUSD$annotations() {
    }

    private static /* synthetic */ void getLast30DaysUserLtvUSD$annotations() {
    }

    private static /* synthetic */ void getLast30DaysUserPltvUSD$annotations() {
    }

    private static /* synthetic */ void getLast7DaysMeanSpendUSD$annotations() {
    }

    private static /* synthetic */ void getLast7DaysMedianSpendUSD$annotations() {
    }

    private static /* synthetic */ void getLast7DaysPlacementFillRate$annotations() {
    }

    private static /* synthetic */ void getLast7DaysTotalSpendUSD$annotations() {
    }

    private static /* synthetic */ void getLast7DaysUserLtvUSD$annotations() {
    }

    private static /* synthetic */ void getLast7DaysUserPltvUSD$annotations() {
    }

    private static /* synthetic */ void getTopNAdomain$annotations() {
    }

    private static /* synthetic */ void getTotalEarningsUSD$annotations() {
    }

    private static /* synthetic */ void isUserAPurchaser$annotations() {
    }

    private static /* synthetic */ void isUserASubscriber$annotations() {
    }
}
