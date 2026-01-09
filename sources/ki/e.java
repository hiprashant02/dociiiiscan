package ki;

import cl.h;
import com.vungle.ads.internal.util.q;
import el.f;
import gl.a2;
import gl.f2;
import gl.h0;
import gl.i0;
import gl.p1;
import gl.q1;
import gl.r0;
import java.util.List;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlinx.serialization.UnknownFieldException;
import yj.z;
/* compiled from: SessionContext.kt */
@h
/* loaded from: classes4.dex */
public final class e {
    public static final b Companion = new b(null);
    private List<String> friends;
    private Float healthPercentile;
    private Float inGamePurchasesUSD;
    private Float levelPercentile;
    private String page;
    private Integer sessionDuration;
    private Integer sessionStartTime;
    private Integer signupDate;
    private Integer timeSpent;
    private String userID;
    private Float userLevelPercentile;
    private Float userScorePercentile;

    /* compiled from: SessionContext.kt */
    /* loaded from: classes4.dex */
    public static final class a implements i0<e> {
        public static final a INSTANCE;
        public static final /* synthetic */ f descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            q1 q1Var = new q1("com.vungle.ads.fpd.SessionContext", aVar, 12);
            q1Var.l("level_percentile", true);
            q1Var.l("page", true);
            q1Var.l("time_spent", true);
            q1Var.l("signup_date", true);
            q1Var.l("user_score_percentile", true);
            q1Var.l("user_id", true);
            q1Var.l("friends", true);
            q1Var.l("user_level_percentile", true);
            q1Var.l("health_percentile", true);
            q1Var.l("session_start_time", true);
            q1Var.l("session_duration", true);
            q1Var.l("in_game_purchases_usd", true);
            descriptor = q1Var;
        }

        private a() {
        }

        @Override // gl.i0
        public cl.c<?>[] childSerializers() {
            h0 h0Var = h0.f43881a;
            f2 f2Var = f2.f43867a;
            r0 r0Var = r0.f43954a;
            return new cl.c[]{dl.a.s(h0Var), dl.a.s(f2Var), dl.a.s(r0Var), dl.a.s(r0Var), dl.a.s(h0Var), dl.a.s(f2Var), dl.a.s(new gl.f(f2Var)), dl.a.s(h0Var), dl.a.s(h0Var), dl.a.s(r0Var), dl.a.s(r0Var), dl.a.s(h0Var)};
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
        public e deserialize(fl.e decoder) {
            Object obj;
            Object obj2;
            Object obj3;
            Object obj4;
            Object obj5;
            Object obj6;
            Object obj7;
            Object obj8;
            Object obj9;
            int i10;
            Object obj10;
            Object obj11;
            Object obj12;
            Object obj13;
            Object obj14;
            r.g(decoder, "decoder");
            f descriptor2 = getDescriptor();
            fl.c c10 = decoder.c(descriptor2);
            Object obj15 = null;
            if (c10.n()) {
                h0 h0Var = h0.f43881a;
                obj12 = c10.D(descriptor2, 0, h0Var, null);
                f2 f2Var = f2.f43867a;
                Object D = c10.D(descriptor2, 1, f2Var, null);
                r0 r0Var = r0.f43954a;
                obj8 = c10.D(descriptor2, 2, r0Var, null);
                obj11 = c10.D(descriptor2, 3, r0Var, null);
                Object D2 = c10.D(descriptor2, 4, h0Var, null);
                obj7 = c10.D(descriptor2, 5, f2Var, null);
                obj10 = c10.D(descriptor2, 6, new gl.f(f2Var), null);
                obj9 = c10.D(descriptor2, 7, h0Var, null);
                obj5 = c10.D(descriptor2, 8, h0Var, null);
                obj = c10.D(descriptor2, 9, r0Var, null);
                obj4 = c10.D(descriptor2, 10, r0Var, null);
                obj6 = c10.D(descriptor2, 11, h0Var, null);
                obj3 = D;
                obj2 = D2;
                i10 = 4095;
            } else {
                boolean z10 = true;
                int i11 = 0;
                Object obj16 = null;
                Object obj17 = null;
                Object obj18 = null;
                obj = null;
                Object obj19 = null;
                Object obj20 = null;
                Object obj21 = null;
                Object obj22 = null;
                Object obj23 = null;
                obj2 = null;
                Object obj24 = null;
                while (z10) {
                    int E = c10.E(descriptor2);
                    switch (E) {
                        case -1:
                            obj13 = obj16;
                            z10 = false;
                            obj16 = obj13;
                            break;
                        case 0:
                            obj13 = obj16;
                            obj15 = c10.D(descriptor2, 0, h0.f43881a, obj15);
                            i11 |= 1;
                            obj16 = obj13;
                            break;
                        case 1:
                            obj14 = obj15;
                            obj16 = c10.D(descriptor2, 1, f2.f43867a, obj16);
                            i11 |= 2;
                            obj15 = obj14;
                            break;
                        case 2:
                            obj14 = obj15;
                            obj17 = c10.D(descriptor2, 2, r0.f43954a, obj17);
                            i11 |= 4;
                            obj15 = obj14;
                            break;
                        case 3:
                            obj14 = obj15;
                            obj24 = c10.D(descriptor2, 3, r0.f43954a, obj24);
                            i11 |= 8;
                            obj15 = obj14;
                            break;
                        case 4:
                            obj14 = obj15;
                            obj2 = c10.D(descriptor2, 4, h0.f43881a, obj2);
                            i11 |= 16;
                            obj15 = obj14;
                            break;
                        case 5:
                            obj14 = obj15;
                            obj23 = c10.D(descriptor2, 5, f2.f43867a, obj23);
                            i11 |= 32;
                            obj15 = obj14;
                            break;
                        case 6:
                            obj14 = obj15;
                            obj20 = c10.D(descriptor2, 6, new gl.f(f2.f43867a), obj20);
                            i11 |= 64;
                            obj15 = obj14;
                            break;
                        case 7:
                            obj14 = obj15;
                            obj22 = c10.D(descriptor2, 7, h0.f43881a, obj22);
                            i11 |= 128;
                            obj15 = obj14;
                            break;
                        case 8:
                            obj14 = obj15;
                            obj19 = c10.D(descriptor2, 8, h0.f43881a, obj19);
                            i11 |= 256;
                            obj15 = obj14;
                            break;
                        case 9:
                            obj14 = obj15;
                            obj = c10.D(descriptor2, 9, r0.f43954a, obj);
                            i11 |= 512;
                            obj15 = obj14;
                            break;
                        case 10:
                            obj14 = obj15;
                            obj18 = c10.D(descriptor2, 10, r0.f43954a, obj18);
                            i11 |= 1024;
                            obj15 = obj14;
                            break;
                        case 11:
                            obj21 = c10.D(descriptor2, 11, h0.f43881a, obj21);
                            i11 |= 2048;
                            obj15 = obj15;
                            break;
                        default:
                            throw new UnknownFieldException(E);
                    }
                }
                obj3 = obj16;
                obj4 = obj18;
                obj5 = obj19;
                obj6 = obj21;
                obj7 = obj23;
                obj8 = obj17;
                obj9 = obj22;
                i10 = i11;
                obj10 = obj20;
                obj11 = obj24;
                obj12 = obj15;
            }
            c10.b(descriptor2);
            return new e(i10, (Float) obj12, (String) obj3, (Integer) obj8, (Integer) obj11, (Float) obj2, (String) obj7, (List) obj10, (Float) obj9, (Float) obj5, (Integer) obj, (Integer) obj4, (Float) obj6, null);
        }

        @Override // cl.i
        public void serialize(fl.f encoder, e value) {
            r.g(encoder, "encoder");
            r.g(value, "value");
            f descriptor2 = getDescriptor();
            fl.d c10 = encoder.c(descriptor2);
            e.write$Self(value, c10, descriptor2);
            c10.b(descriptor2);
        }
    }

    /* compiled from: SessionContext.kt */
    /* loaded from: classes4.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(j jVar) {
            this();
        }

        public final cl.c<e> serializer() {
            return a.INSTANCE;
        }
    }

    public e() {
    }

    public static final void write$Self(e self, fl.d output, f serialDesc) {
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
        r.g(self, "self");
        r.g(output, "output");
        r.g(serialDesc, "serialDesc");
        boolean z21 = false;
        if (output.m(serialDesc, 0) || self.levelPercentile != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            output.k(serialDesc, 0, h0.f43881a, self.levelPercentile);
        }
        if (output.m(serialDesc, 1) || self.page != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            output.k(serialDesc, 1, f2.f43867a, self.page);
        }
        if (output.m(serialDesc, 2) || self.timeSpent != null) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            output.k(serialDesc, 2, r0.f43954a, self.timeSpent);
        }
        if (output.m(serialDesc, 3) || self.signupDate != null) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (z13) {
            output.k(serialDesc, 3, r0.f43954a, self.signupDate);
        }
        if (output.m(serialDesc, 4) || self.userScorePercentile != null) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (z14) {
            output.k(serialDesc, 4, h0.f43881a, self.userScorePercentile);
        }
        if (output.m(serialDesc, 5) || self.userID != null) {
            z15 = true;
        } else {
            z15 = false;
        }
        if (z15) {
            output.k(serialDesc, 5, f2.f43867a, self.userID);
        }
        if (output.m(serialDesc, 6) || self.friends != null) {
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            output.k(serialDesc, 6, new gl.f(f2.f43867a), self.friends);
        }
        if (output.m(serialDesc, 7) || self.userLevelPercentile != null) {
            z17 = true;
        } else {
            z17 = false;
        }
        if (z17) {
            output.k(serialDesc, 7, h0.f43881a, self.userLevelPercentile);
        }
        if (output.m(serialDesc, 8) || self.healthPercentile != null) {
            z18 = true;
        } else {
            z18 = false;
        }
        if (z18) {
            output.k(serialDesc, 8, h0.f43881a, self.healthPercentile);
        }
        if (output.m(serialDesc, 9) || self.sessionStartTime != null) {
            z19 = true;
        } else {
            z19 = false;
        }
        if (z19) {
            output.k(serialDesc, 9, r0.f43954a, self.sessionStartTime);
        }
        if (output.m(serialDesc, 10) || self.sessionDuration != null) {
            z20 = true;
        } else {
            z20 = false;
        }
        if (z20) {
            output.k(serialDesc, 10, r0.f43954a, self.sessionDuration);
        }
        if (output.m(serialDesc, 11) || self.inGamePurchasesUSD != null) {
            z21 = true;
        }
        if (z21) {
            output.k(serialDesc, 11, h0.f43881a, self.inGamePurchasesUSD);
        }
    }

    public final e setFriends(List<String> list) {
        List<String> list2;
        if (list != null) {
            list2 = z.k0(list);
        } else {
            list2 = null;
        }
        this.friends = list2;
        return this;
    }

    public final e setHealthPercentile(float f10) {
        if (q.INSTANCE.isInRange(f10, 0.0f, 100.0f)) {
            this.healthPercentile = Float.valueOf(f10);
        }
        return this;
    }

    public final e setInGamePurchasesUSD(float f10) {
        if (q.isInRange$default(q.INSTANCE, f10, 0.0f, 0.0f, 4, (Object) null)) {
            this.inGamePurchasesUSD = Float.valueOf(f10);
        }
        return this;
    }

    public final e setLevelPercentile(float f10) {
        if (q.INSTANCE.isInRange(f10, 0.0f, 100.0f)) {
            this.levelPercentile = Float.valueOf(f10);
        }
        return this;
    }

    public final e setPage(String page) {
        r.g(page, "page");
        this.page = page;
        return this;
    }

    public final e setSessionDuration(int i10) {
        this.sessionDuration = Integer.valueOf(i10);
        return this;
    }

    public final e setSessionStartTime(int i10) {
        this.sessionStartTime = Integer.valueOf(i10);
        return this;
    }

    public final e setSignupDate(int i10) {
        this.signupDate = Integer.valueOf(i10);
        return this;
    }

    public final e setTimeSpent(int i10) {
        this.timeSpent = Integer.valueOf(i10);
        return this;
    }

    public final e setUserID(String userID) {
        r.g(userID, "userID");
        this.userID = userID;
        return this;
    }

    public final e setUserLevelPercentile(float f10) {
        if (q.INSTANCE.isInRange(f10, 0.0f, 100.0f)) {
            this.userLevelPercentile = Float.valueOf(f10);
        }
        return this;
    }

    public final e setUserScorePercentile(float f10) {
        if (q.INSTANCE.isInRange(f10, 0.0f, 100.0f)) {
            this.userScorePercentile = Float.valueOf(f10);
        }
        return this;
    }

    public /* synthetic */ e(int i10, Float f10, String str, Integer num, Integer num2, Float f11, String str2, List list, Float f12, Float f13, Integer num3, Integer num4, Float f14, a2 a2Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.INSTANCE.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.levelPercentile = null;
        } else {
            this.levelPercentile = f10;
        }
        if ((i10 & 2) == 0) {
            this.page = null;
        } else {
            this.page = str;
        }
        if ((i10 & 4) == 0) {
            this.timeSpent = null;
        } else {
            this.timeSpent = num;
        }
        if ((i10 & 8) == 0) {
            this.signupDate = null;
        } else {
            this.signupDate = num2;
        }
        if ((i10 & 16) == 0) {
            this.userScorePercentile = null;
        } else {
            this.userScorePercentile = f11;
        }
        if ((i10 & 32) == 0) {
            this.userID = null;
        } else {
            this.userID = str2;
        }
        if ((i10 & 64) == 0) {
            this.friends = null;
        } else {
            this.friends = list;
        }
        if ((i10 & 128) == 0) {
            this.userLevelPercentile = null;
        } else {
            this.userLevelPercentile = f12;
        }
        if ((i10 & 256) == 0) {
            this.healthPercentile = null;
        } else {
            this.healthPercentile = f13;
        }
        if ((i10 & 512) == 0) {
            this.sessionStartTime = null;
        } else {
            this.sessionStartTime = num3;
        }
        if ((i10 & 1024) == 0) {
            this.sessionDuration = null;
        } else {
            this.sessionDuration = num4;
        }
        if ((i10 & 2048) == 0) {
            this.inGamePurchasesUSD = null;
        } else {
            this.inGamePurchasesUSD = f14;
        }
    }

    private static /* synthetic */ void getFriends$annotations() {
    }

    private static /* synthetic */ void getHealthPercentile$annotations() {
    }

    private static /* synthetic */ void getInGamePurchasesUSD$annotations() {
    }

    private static /* synthetic */ void getLevelPercentile$annotations() {
    }

    private static /* synthetic */ void getPage$annotations() {
    }

    private static /* synthetic */ void getSessionDuration$annotations() {
    }

    private static /* synthetic */ void getSessionStartTime$annotations() {
    }

    private static /* synthetic */ void getSignupDate$annotations() {
    }

    private static /* synthetic */ void getTimeSpent$annotations() {
    }

    private static /* synthetic */ void getUserID$annotations() {
    }

    private static /* synthetic */ void getUserLevelPercentile$annotations() {
    }

    private static /* synthetic */ void getUserScorePercentile$annotations() {
    }
}
