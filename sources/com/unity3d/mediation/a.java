package com.unity3d.mediation;

import com.ironsource.mediationsdk.IronSource;
import com.unity3d.mediation.LevelPlay;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f40968a = new a();

    /* renamed from: com.unity3d.mediation.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public /* synthetic */ class C0456a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f40969a;

        static {
            int[] iArr = new int[LevelPlay.AdFormat.values().length];
            try {
                iArr[LevelPlay.AdFormat.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LevelPlay.AdFormat.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LevelPlay.AdFormat.REWARDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LevelPlay.AdFormat.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f40969a = iArr;
        }
    }

    private a() {
    }

    public static final IronSource.AD_UNIT a(LevelPlay.AdFormat adFormat) {
        r.g(adFormat, "<this>");
        int i10 = C0456a.f40969a[adFormat.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        return IronSource.AD_UNIT.NATIVE_AD;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return IronSource.AD_UNIT.REWARDED_VIDEO;
            }
            return IronSource.AD_UNIT.INTERSTITIAL;
        }
        return IronSource.AD_UNIT.BANNER;
    }
}
