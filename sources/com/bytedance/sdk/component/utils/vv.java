package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.b9;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
public final class vv {
    private static boolean KN = false;
    private static String LbE = null;
    private static boolean QlQ = false;
    private static Context Ry;
    private static String tU;
    private static Resources zJ;

    public static int ISU(Context context, String str) {
        return tU(context).getColor(jC(context, str));
    }

    public static int KN(Context context, String str) {
        return Ry(context, str, "style");
    }

    private static String LbE(Context context) {
        if (LbE == null) {
            LbE = context.getPackageName();
        }
        return LbE;
    }

    public static int QM(Context context, String str) {
        return Ry(context, str, "anim");
    }

    public static int QlQ(Context context, String str) {
        return Ry(context, str, "id");
    }

    public static void Ry(Context context) {
        Ry = context;
    }

    public static int jC(Context context, String str) {
        return Ry(context, str, b9.h.S);
    }

    public static int tU(Context context, String str) {
        return Ry(context, str, "string");
    }

    public static Drawable zJ(Context context, String str) {
        try {
            return tU(context).getDrawable(LbE(context, str));
        } catch (Exception unused) {
            return null;
        }
    }

    public static void Ry(String str) {
        LbE = str;
    }

    public static Resources tU(Context context) {
        Resources resources = zJ;
        if (resources == null) {
            resources = null;
        }
        Context context2 = Ry;
        if (context2 != null) {
            resources = context2.getResources();
        }
        return resources == null ? context.getResources() : resources;
    }

    private static int Ry(Context context, String str, String str2) {
        int identifier = tU(context).getIdentifier(str, str2, LbE(context));
        if (identifier == 0) {
            if (!QlQ) {
                zJ(context);
                return tU(context).getIdentifier(str, str2, LbE(context));
            }
            return context.getResources().getIdentifier(str, str2, LbE(context));
        }
        return identifier;
    }

    public static synchronized void zJ(Context context) {
        synchronized (vv.class) {
            try {
                if (TextUtils.isEmpty(tU)) {
                    return;
                }
                Resources resources = context.getResources();
                zJ = new Resources(tU(resources.getAssets(), tU + "/apk/base-1.apk"), resources.getDisplayMetrics(), resources.getConfiguration());
                LbE = context.getPackageName();
                QlQ = true;
            } catch (Throwable th2) {
                Log.e("ResourceHelp", "makePluginResources failed", th2);
            }
        }
    }

    public static int LbE(Context context, String str) {
        try {
            return Ry(context, str, "drawable");
        } catch (Exception unused) {
            return 0;
        }
    }

    private static AssetManager tU(AssetManager assetManager, String str) {
        AssetManager assetManager2;
        try {
            if (assetManager.getClass().getName().equals("android.content.res.BaiduAssetManager")) {
                assetManager2 = (AssetManager) Class.forName("android.content.res.BaiduAssetManager").getConstructor(new Class[0]).newInstance(new Object[0]);
            } else {
                assetManager2 = (AssetManager) AssetManager.class.newInstance();
            }
            Ry(assetManager2, str);
            assetManager = assetManager2;
        } catch (Exception unused) {
            Ry(assetManager, str);
        }
        try {
            Gn.Ry(assetManager, "ensureStringBlocks", new Object[0]);
        } catch (Exception unused2) {
        }
        return assetManager;
    }

    public static String Ry(Context context, String str) {
        return tU(context).getString(tU(context, str));
    }

    public static boolean Ry(AssetManager assetManager, String str) {
        Method Ry2 = Gn.Ry((Class<?>) AssetManager.class, "addAssetPath", (Class<?>[]) new Class[]{String.class});
        if (Ry2 == null) {
            Ry2 = Gn.Ry((Class<?>) AssetManager.class, "addAssetPath", (Class<?>[]) new Class[]{String.class});
        }
        if (Ry2 != null) {
            int i10 = 3;
            while (true) {
                int i11 = i10 - 1;
                if (i10 < 0) {
                    break;
                } else if (((Integer) Ry2.invoke(assetManager, str)).intValue() != 0) {
                    return true;
                } else {
                    i10 = i11;
                }
            }
        }
        return false;
    }
}
