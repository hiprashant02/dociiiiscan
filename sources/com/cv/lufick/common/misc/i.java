package com.cv.lufick.common.misc;

import android.app.Activity;
import android.app.ActivityManager;
import android.util.Size;
import com.cv.docscanner.R;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
/* compiled from: ExportSettings.java */
/* loaded from: classes2.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public static int f13731a;

    /* renamed from: b  reason: collision with root package name */
    private static Long f13732b;

    /* compiled from: ExportSettings.java */
    /* loaded from: classes2.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f13733a;

        static {
            int[] iArr = new int[ExportModeEnum.values().length];
            f13733a = iArr;
            try {
                iArr[ExportModeEnum.ULTRA_Q.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13733a[ExportModeEnum.CUSTOM_Q.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13733a[ExportModeEnum.MEDIUM_Q.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13733a[ExportModeEnum.LOW_Q.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13733a[ExportModeEnum.HIGH_Q.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static void a(Activity activity, long j10) {
        if (j10 >= 10000 && com.cv.lufick.common.helper.c.d().f().d("LONG_PROCESS_SAVE_QUALITY_INFO_KEY", true)) {
            com.cv.lufick.common.helper.c.d().f().k("LONG_PROCESS_SAVE_QUALITY_INFO_KEY", false);
            if (b() == ExportModeEnum.HIGH_Q) {
                w4.H0(com.cv.lufick.common.helper.c.d()).o(w4.f13628d, ExportModeEnum.MEDIUM_Q.name());
                w4.z1(activity, q3.e(R.string.long_process_save_quality_warning));
            }
        }
    }

    public static ExportModeEnum b() {
        try {
            return ExportModeEnum.valueOf(com.cv.lufick.common.helper.c.d().f().j(w4.f13628d, ExportModeEnum.HIGH_Q.name()));
        } catch (Exception e10) {
            o6.a.h(e10);
            return ExportModeEnum.HIGH_Q;
        }
    }

    public static int c() {
        if (b() == ExportModeEnum.ULTRA_Q) {
            return 0;
        }
        if (b() == ExportModeEnum.HIGH_Q) {
            return 1;
        }
        if (b() == ExportModeEnum.MEDIUM_Q) {
            return 2;
        }
        if (b() == ExportModeEnum.LOW_Q) {
            return 3;
        }
        if (b() != ExportModeEnum.CUSTOM_Q) {
            return 1;
        }
        return 4;
    }

    public static int d(ExportModeEnum exportModeEnum) {
        int k10;
        if (h() < 2500) {
            k10 = k(exportModeEnum, IronSourceConstants.IS_CAP_PLACEMENT, IronSourceConstants.BN_PLACEMENT_CAPPED, 4000, UserMetadata.MAX_INTERNAL_KEY_SIZE);
        } else {
            k10 = k(exportModeEnum, IronSourceConstants.IS_CAP_PLACEMENT, IronSourceConstants.BN_PLACEMENT_CAPPED, 5664, UserMetadata.MAX_INTERNAL_KEY_SIZE);
        }
        return j(k10, 16);
    }

    public static long e() {
        if (b() == ExportModeEnum.ULTRA_Q) {
            return 5242880L;
        }
        return 1048576L;
    }

    public static int f() {
        if (f13732b == null) {
            f13732b = Long.valueOf(h());
        }
        if (f13732b.longValue() < 2500) {
            return IronSourceConstants.IS_CAP_PLACEMENT;
        }
        return 3300;
    }

    public static Size g() {
        int i10 = a.f13733a[b().ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                if (i10 != 4) {
                    return new Size(4000, 3000);
                }
                return new Size(IronSourceConstants.IS_CAP_PLACEMENT, 1800);
            }
            return new Size(IronSourceConstants.BN_SKIP_RELOAD, IronSourceConstants.IS_CAP_PLACEMENT);
        }
        return new Size(8000, 6000);
    }

    public static long h() {
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) com.cv.lufick.common.helper.c.d().getSystemService("activity")).getMemoryInfo(memoryInfo);
            long j10 = memoryInfo.totalMem / 1048576;
            if (j10 <= 1500) {
                return 2048L;
            }
            return j10;
        } catch (Throwable th2) {
            o6.a.h(th2);
            return 2048L;
        }
    }

    public static int i() {
        ExportModeEnum b10 = b();
        if (b10 == ExportModeEnum.ULTRA_Q) {
            return 95;
        }
        if (b10 == ExportModeEnum.HIGH_Q) {
            return 80;
        }
        if (b10 == ExportModeEnum.MEDIUM_Q) {
            return 60;
        }
        if (b10 == ExportModeEnum.LOW_Q) {
            return 50;
        }
        if (b10 != ExportModeEnum.CUSTOM_Q) {
            return 80;
        }
        return g.g();
    }

    private static int j(int i10, int i11) {
        return Math.max(i11, (i10 / i11) * i11);
    }

    private static int k(ExportModeEnum exportModeEnum, int i10, int i11, int i12, int i13) {
        if (exportModeEnum == ExportModeEnum.ULTRA_Q) {
            return i13;
        }
        if (exportModeEnum == ExportModeEnum.HIGH_Q) {
            return i12;
        }
        if (exportModeEnum == ExportModeEnum.MEDIUM_Q) {
            return i11;
        }
        if (exportModeEnum == ExportModeEnum.LOW_Q) {
            return i10;
        }
        if (exportModeEnum == ExportModeEnum.CUSTOM_Q) {
            return g.f();
        }
        o6.a.h(new DSException("Wrong export size error.", true));
        return i12;
    }

    public static int l() {
        ExportModeEnum b10 = b();
        if (b10 == ExportModeEnum.ULTRA_Q) {
            return 95;
        }
        if (b10 == ExportModeEnum.HIGH_Q) {
            return 75;
        }
        if (b10 == ExportModeEnum.MEDIUM_Q) {
            return 60;
        }
        if (b10 == ExportModeEnum.LOW_Q) {
            return 30;
        }
        if (b10 == ExportModeEnum.CUSTOM_Q) {
            return Math.max(5, g.g());
        }
        return 80;
    }
}
