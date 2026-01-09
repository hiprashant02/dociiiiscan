package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.cg;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.BasePlacement;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.Calendar;
import java.util.TimeZone;
/* loaded from: classes4.dex */
public class pp implements cg, cg.a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f26700a = "CappingManager.IS_DELIVERY_ENABLED";

    /* renamed from: b  reason: collision with root package name */
    private static final String f26701b = "CappingManager.IS_CAPPING_ENABLED";

    /* renamed from: c  reason: collision with root package name */
    private static final String f26702c = "CappingManager.IS_PACING_ENABLED";

    /* renamed from: d  reason: collision with root package name */
    private static final String f26703d = "CappingManager.MAX_NUMBER_OF_SHOWS";

    /* renamed from: e  reason: collision with root package name */
    private static final String f26704e = "CappingManager.CAPPING_TYPE";

    /* renamed from: f  reason: collision with root package name */
    private static final String f26705f = "CappingManager.SECONDS_BETWEEN_SHOWS";

    /* renamed from: g  reason: collision with root package name */
    private static final String f26706g = "CappingManager.CURRENT_NUMBER_OF_SHOWS";

    /* renamed from: h  reason: collision with root package name */
    private static final String f26707h = "CappingManager.CAPPING_TIME_THRESHOLD";

    /* renamed from: i  reason: collision with root package name */
    private static final String f26708i = "CappingManager.TIME_OF_THE_PREVIOUS_SHOW";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f26709a;

        static {
            int[] iArr = new int[qp.values().length];
            f26709a = iArr;
            try {
                iArr[qp.PER_DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26709a[qp.PER_HOUR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public enum b {
        CAPPED_PER_DELIVERY,
        CAPPED_PER_COUNT,
        CAPPED_PER_PACE,
        NOT_CAPPED
    }

    private long a(qp qpVar) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        int i10 = a.f26709a[qpVar.ordinal()];
        if (i10 == 1) {
            calendar.set(14, 0);
            calendar.set(13, 0);
            calendar.set(12, 0);
            calendar.set(11, 0);
            calendar.add(6, 1);
        } else if (i10 == 2) {
            calendar.set(14, 0);
            calendar.set(13, 0);
            calendar.set(12, 0);
            calendar.add(11, 1);
        }
        return calendar.getTimeInMillis();
    }

    private b b(Context context, String str, String str2) {
        long currentTimeMillis = System.currentTimeMillis();
        if (IronSourceUtils.getBooleanFromSharedPrefs(context, a(str, f26700a, str2), true)) {
            if (IronSourceUtils.getBooleanFromSharedPrefs(context, a(str, f26702c, str2), false)) {
                if (currentTimeMillis - IronSourceUtils.getLongFromSharedPrefs(context, a(str, f26708i, str2), 0L) < IronSourceUtils.getIntFromSharedPrefs(context, a(str, f26705f, str2), 0) * 1000) {
                    return b.CAPPED_PER_PACE;
                }
            }
            if (IronSourceUtils.getBooleanFromSharedPrefs(context, a(str, f26701b, str2), false)) {
                int intFromSharedPrefs = IronSourceUtils.getIntFromSharedPrefs(context, a(str, f26703d, str2), 0);
                String a10 = a(str, f26706g, str2);
                int intFromSharedPrefs2 = IronSourceUtils.getIntFromSharedPrefs(context, a10, 0);
                String a11 = a(str, f26707h, str2);
                if (currentTimeMillis >= IronSourceUtils.getLongFromSharedPrefs(context, a11, 0L)) {
                    IronSourceUtils.saveIntToSharedPrefs(context, a10, 0);
                    IronSourceUtils.saveLongToSharedPrefs(context, a11, 0L);
                } else if (intFromSharedPrefs2 >= intFromSharedPrefs) {
                    return b.CAPPED_PER_COUNT;
                }
            }
            return b.NOT_CAPPED;
        }
        return b.CAPPED_PER_DELIVERY;
    }

    @Override // com.ironsource.cg.a
    public synchronized void c(Context context, BasePlacement basePlacement, IronSource.AD_UNIT ad_unit) {
        if (context != null && basePlacement != null) {
            mp placementAvailabilitySettings = basePlacement.getPlacementAvailabilitySettings();
            if (placementAvailabilitySettings == null) {
                return;
            }
            a(context, a(ad_unit), basePlacement.getPlacementName(), placementAvailabilitySettings);
        }
    }

    @Override // com.ironsource.cg
    public synchronized b a(Context context, BasePlacement basePlacement, IronSource.AD_UNIT ad_unit) {
        if (context == null) {
            return b.NOT_CAPPED;
        } else if (basePlacement == null) {
            return b.NOT_CAPPED;
        } else {
            String a10 = a(ad_unit);
            if (basePlacement.getPlacementName() == null) {
                return b.NOT_CAPPED;
            } else if (basePlacement.getPlacementAvailabilitySettings() == null) {
                return b.NOT_CAPPED;
            } else {
                return b(context, a10, basePlacement.getPlacementName());
            }
        }
    }

    @Override // com.ironsource.cg
    public synchronized boolean b(Context context, BasePlacement basePlacement, IronSource.AD_UNIT ad_unit) {
        return a(context, basePlacement, ad_unit) != b.NOT_CAPPED;
    }

    private String a(IronSource.AD_UNIT ad_unit) {
        return ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO ? IronSourceConstants.REWARDED_VIDEO_AD_UNIT : ad_unit == IronSource.AD_UNIT.INTERSTITIAL ? "Interstitial" : ad_unit == IronSource.AD_UNIT.BANNER ? "Banner" : ad_unit == IronSource.AD_UNIT.NATIVE_AD ? IronSourceConstants.NATIVE_AD_UNIT : ad_unit.toString();
    }

    private String a(String str, String str2, String str3) {
        return str + "_" + str2 + "_" + str3;
    }

    @Override // com.ironsource.cg.a
    public synchronized void a(Context context, String str, IronSource.AD_UNIT ad_unit) {
        if (context == null) {
            return;
        }
        if (str == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(context, a(ad_unit), str);
    }

    private void a(Context context, String str, String str2) {
        qp qpVar;
        int i10 = 0;
        if (IronSourceUtils.getBooleanFromSharedPrefs(context, a(str, f26702c, str2), false)) {
            IronSourceUtils.saveLongToSharedPrefs(context, a(str, f26708i, str2), System.currentTimeMillis());
        }
        if (IronSourceUtils.getBooleanFromSharedPrefs(context, a(str, f26701b, str2), false)) {
            String a10 = a(str, f26706g, str2);
            int intFromSharedPrefs = IronSourceUtils.getIntFromSharedPrefs(context, a10, 0);
            if (intFromSharedPrefs == 0) {
                String stringFromSharedPrefs = IronSourceUtils.getStringFromSharedPrefs(context, a(str, f26704e, str2), qp.PER_DAY.toString());
                qp[] values = qp.values();
                int length = values.length;
                while (true) {
                    if (i10 >= length) {
                        qpVar = null;
                        break;
                    }
                    qpVar = values[i10];
                    if (qpVar.f26883a.equals(stringFromSharedPrefs)) {
                        break;
                    }
                    i10++;
                }
                IronSourceUtils.saveLongToSharedPrefs(context, a(str, f26707h, str2), a(qpVar));
            }
            IronSourceUtils.saveIntToSharedPrefs(context, a10, intFromSharedPrefs + 1);
        }
    }

    private void a(Context context, String str, String str2, mp mpVar) {
        boolean e10 = mpVar.e();
        IronSourceUtils.saveBooleanToSharedPrefs(context, a(str, f26700a, str2), e10);
        if (e10) {
            boolean d10 = mpVar.d();
            IronSourceUtils.saveBooleanToSharedPrefs(context, a(str, f26701b, str2), d10);
            if (d10) {
                IronSourceUtils.saveIntToSharedPrefs(context, a(str, f26703d, str2), mpVar.b());
                IronSourceUtils.saveStringToSharedPrefs(context, a(str, f26704e, str2), mpVar.a().toString());
            }
            boolean f10 = mpVar.f();
            IronSourceUtils.saveBooleanToSharedPrefs(context, a(str, f26702c, str2), f10);
            if (f10) {
                IronSourceUtils.saveIntToSharedPrefs(context, a(str, f26705f, str2), mpVar.c());
            }
        }
    }
}
