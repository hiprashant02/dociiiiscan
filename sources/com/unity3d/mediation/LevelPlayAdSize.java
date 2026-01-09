package com.unity3d.mediation;

import android.content.Context;
import com.ironsource.f3;
import com.ironsource.l1;
import com.ironsource.mediationsdk.l;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class LevelPlayAdSize {

    /* renamed from: f  reason: collision with root package name */
    private static final int f40946f = 320;

    /* renamed from: g  reason: collision with root package name */
    private static final int f40947g = 50;

    /* renamed from: h  reason: collision with root package name */
    private static final int f40948h = 320;

    /* renamed from: i  reason: collision with root package name */
    private static final int f40949i = 90;

    /* renamed from: j  reason: collision with root package name */
    private static final int f40950j = 300;

    /* renamed from: k  reason: collision with root package name */
    private static final int f40951k = 250;

    /* renamed from: m  reason: collision with root package name */
    private static final int f40953m = 90;

    /* renamed from: a  reason: collision with root package name */
    private int f40954a;

    /* renamed from: b  reason: collision with root package name */
    private int f40955b;

    /* renamed from: c  reason: collision with root package name */
    private final String f40956c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f40957d;

    /* renamed from: e  reason: collision with root package name */
    private final LevelPlayAdSize f40958e;
    public static final Companion Companion = new Companion(null);
    public static final LevelPlayAdSize BANNER = new LevelPlayAdSize(Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 50, l.f25738a, false, null, 16, null);
    public static final LevelPlayAdSize MEDIUM_RECTANGLE = new LevelPlayAdSize(300, 250, l.f25744g, false, null, 16, null);

    /* renamed from: l  reason: collision with root package name */
    private static final int f40952l = 728;
    public static final LevelPlayAdSize LEADERBOARD = new LevelPlayAdSize(f40952l, 90, l.f25741d, false, null, 16, null);
    public static final LevelPlayAdSize LARGE = new LevelPlayAdSize(Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 90, l.f25739b, false, null, 16, null);

    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(j jVar) {
            this();
        }

        public static /* synthetic */ LevelPlayAdSize createAdaptiveAdSize$default(Companion companion, Context context, Integer num, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                num = null;
            }
            return companion.createAdaptiveAdSize(context, num);
        }

        public final LevelPlayAdSize createAdSize$mediationsdk_release(String adSize) {
            r.g(adSize, "adSize");
            int hashCode = adSize.hashCode();
            if (hashCode != -96588539) {
                if (hashCode != 72205083) {
                    if (hashCode != 446888797) {
                        if (hashCode == 1951953708 && adSize.equals(l.f25738a)) {
                            return LevelPlayAdSize.BANNER;
                        }
                    } else if (adSize.equals(l.f25741d)) {
                        return LevelPlayAdSize.LEADERBOARD;
                    }
                } else if (adSize.equals(l.f25739b)) {
                    return LevelPlayAdSize.LARGE;
                }
            } else if (adSize.equals(l.f25744g)) {
                return LevelPlayAdSize.MEDIUM_RECTANGLE;
            }
            throw new IllegalArgumentException("Wrong Ad Size");
        }

        public final LevelPlayAdSize createAdaptiveAdSize(Context context) {
            r.g(context, "context");
            return createAdaptiveAdSize$default(this, context, null, 2, null);
        }

        public final LevelPlayAdSize createCustomBanner(int i10, int i11) {
            return createCustomSize(i10, i11);
        }

        public final LevelPlayAdSize createCustomSize(int i10, int i11) {
            return new LevelPlayAdSize(i10, i11, l.f25743f, false, null, 16, null);
        }

        public final LevelPlayAdSize createAdaptiveAdSize(Context context, Integer num) {
            r.g(context, "context");
            return new f3(new l1()).a(context, num);
        }
    }

    public LevelPlayAdSize(int i10, int i11, String str, boolean z10, LevelPlayAdSize levelPlayAdSize) {
        this.f40954a = i10;
        this.f40955b = i11;
        this.f40956c = str;
        this.f40957d = z10;
        this.f40958e = levelPlayAdSize;
    }

    public static final LevelPlayAdSize createAdaptiveAdSize(Context context) {
        return Companion.createAdaptiveAdSize(context);
    }

    public static final LevelPlayAdSize createCustomBanner(int i10, int i11) {
        return Companion.createCustomBanner(i10, i11);
    }

    public static final LevelPlayAdSize createCustomSize(int i10, int i11) {
        return Companion.createCustomSize(i10, i11);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!r.b(LevelPlayAdSize.class, cls)) {
            return false;
        }
        r.e(obj, "null cannot be cast to non-null type com.unity3d.mediation.LevelPlayAdSize");
        LevelPlayAdSize levelPlayAdSize = (LevelPlayAdSize) obj;
        if (this.f40954a == levelPlayAdSize.f40954a && this.f40955b == levelPlayAdSize.f40955b && r.b(this.f40956c, levelPlayAdSize.f40956c)) {
            return true;
        }
        return false;
    }

    public final String getDescription() {
        return String.valueOf(this.f40956c);
    }

    public final LevelPlayAdSize getFallbackAdSize$mediationsdk_release() {
        return this.f40958e;
    }

    public final int getHeight() {
        return this.f40955b;
    }

    public final int getWidth() {
        return this.f40954a;
    }

    public int hashCode() {
        int i10;
        int i11 = ((this.f40954a * 31) + this.f40955b) * 31;
        String str = this.f40956c;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        return i11 + i10;
    }

    public final boolean isAdaptive() {
        return this.f40957d;
    }

    public String toString() {
        return this.f40956c + ' ' + this.f40954a + 'x' + this.f40955b;
    }

    public /* synthetic */ LevelPlayAdSize(int i10, int i11, String str, boolean z10, LevelPlayAdSize levelPlayAdSize, int i12, j jVar) {
        this(i10, i11, (i12 & 4) != 0 ? null : str, z10, (i12 & 16) != 0 ? null : levelPlayAdSize);
    }

    public static final LevelPlayAdSize createAdaptiveAdSize(Context context, Integer num) {
        return Companion.createAdaptiveAdSize(context, num);
    }
}
