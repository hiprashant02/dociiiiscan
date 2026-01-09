package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.camera.view.i;
import com.ironsource.ge;
import com.ironsource.mediationsdk.metadata.a;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class KN {
    private static final AtomicReference<Boolean> Ry = new AtomicReference<>(null);
    private static final AtomicReference<String> tU = new AtomicReference<>(null);

    private static boolean BOt(Context context) {
        try {
            Class.forName("com.facebook.react.ReactActivity");
            return true;
        } catch (ClassNotFoundException unused) {
            if (context == null) {
                return false;
            }
            try {
                return new File(context.getApplicationInfo().nativeLibraryDir + "/libreactnativejni.so").exists();
            } catch (Throwable unused2) {
                return false;
            }
        }
    }

    public static boolean ISU(Context context) {
        boolean z10;
        boolean z11;
        boolean z12;
        try {
            AtomicReference<Boolean> atomicReference = Ry;
            Boolean bool = atomicReference.get();
            if (bool != null) {
                return bool.booleanValue();
            }
            String str = Build.BRAND;
            if (!TextUtils.isEmpty(str)) {
                str = str.toLowerCase();
            }
            String str2 = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str2)) {
                str2 = str2.toLowerCase();
            }
            if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                i.a(atomicReference, null, Boolean.FALSE);
                return false;
            }
            char c10 = 65535;
            if (TextUtils.isEmpty(str)) {
                z10 = false;
                z11 = false;
            } else {
                switch (str.hashCode()) {
                    case -759499589:
                        if (str.equals("xiaomi")) {
                            z12 = true;
                            break;
                        }
                        z12 = true;
                        break;
                    case 3418016:
                        if (str.equals("oppo")) {
                            z12 = false;
                            break;
                        }
                        z12 = true;
                        break;
                    case 3620012:
                        if (str.equals("vivo")) {
                            z12 = true;
                            break;
                        }
                        z12 = true;
                        break;
                    case 1864941562:
                        if (str.equals("samsung")) {
                            z12 = true;
                            break;
                        }
                        z12 = true;
                        break;
                    default:
                        z12 = true;
                        break;
                }
                if (!z12) {
                    z10 = QM();
                } else if (z12) {
                    z10 = KN();
                } else if (z12) {
                    z10 = QlQ();
                } else if (!z12) {
                    z10 = false;
                    z11 = true;
                } else {
                    z10 = LbE();
                }
                z11 = false;
            }
            if (z11 && !TextUtils.isEmpty(str2)) {
                switch (str2.hashCode()) {
                    case -759499589:
                        if (str2.equals("xiaomi")) {
                            c10 = 2;
                            break;
                        }
                        break;
                    case 3418016:
                        if (str2.equals("oppo")) {
                            c10 = 0;
                            break;
                        }
                        break;
                    case 3620012:
                        if (str2.equals("vivo")) {
                            c10 = 1;
                            break;
                        }
                        break;
                    case 1864941562:
                        if (str2.equals("samsung")) {
                            c10 = 3;
                            break;
                        }
                        break;
                }
                if (c10 == 0) {
                    z10 = QM();
                } else if (c10 == 1) {
                    z10 = KN();
                } else if (c10 != 2) {
                    z10 = c10 != 3 ? false : LbE();
                } else {
                    z10 = QlQ();
                }
            }
            i.a(atomicReference, null, Boolean.valueOf(z10));
            return z10;
        } catch (Throwable unused) {
            i.a(Ry, null, Boolean.FALSE);
            return false;
        }
    }

    public static PackageInfo KN(Context context) {
        PackageInfo currentWebViewPackage;
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                currentWebViewPackage = WebView.getCurrentWebViewPackage();
                return currentWebViewPackage;
            }
            PackageInfo packageInfo = (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", new Class[0]).invoke(null, new Object[0]);
            return packageInfo != null ? packageInfo : jOT(context);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    public static int LbE(Context context) {
        try {
            Class.forName("com.google.android.play.core.splitinstall.SplitInstallManager");
            return 1;
        } catch (ClassNotFoundException unused) {
            return 0;
        }
    }

    private static boolean QM(Context context) {
        try {
            Class.forName("io.flutter.embedding.android.FlutterActivity");
            return true;
        } catch (ClassNotFoundException unused) {
            if (context == null) {
                return false;
            }
            try {
                return new File(context.getApplicationInfo().nativeLibraryDir + "/libflutter.so").exists();
            } catch (Throwable unused2) {
                return false;
            }
        }
    }

    public static String QlQ(Context context) {
        try {
            AtomicReference<String> atomicReference = tU;
            String str = atomicReference.get();
            if (str != null) {
                return str;
            }
            PackageInfo KN = KN(context);
            String str2 = KN != null ? KN.versionName : "";
            i.a(atomicReference, null, str2);
            return str2;
        } catch (Throwable unused) {
            i.a(tU, null, "");
            return "";
        }
    }

    public static void Ry(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (tU()) {
                com.bytedance.sdk.openadsdk.core.zJ Ry2 = com.bytedance.sdk.openadsdk.core.zJ.Ry(context);
                Ry2.Ry("w_ver", QlQ(context));
                Ry2.Ry("bp", tU(context));
                Ry2.Ry("is_fold", ISU(context) ? 1 : 0);
                Ry2.Ry("abi", Ry());
                Ry2.Ry("t_ver", zJ(context));
                Ry2.Ry("aab", LbE(context));
            }
        } catch (Throwable unused) {
        }
    }

    private static boolean jC(Context context) {
        try {
            Class.forName("com.unity3d.player.UnityPlayerActivity");
            return true;
        } catch (ClassNotFoundException unused) {
            if (context == null) {
                return false;
            }
            try {
                return new File(context.getApplicationInfo().nativeLibraryDir + "/libunity.so").exists();
            } catch (Throwable unused2) {
                return false;
            }
        }
    }

    private static PackageInfo jOT(Context context) {
        try {
            String str = (String) Class.forName("android.webkit.WebViewUpdateService").getMethod("getCurrentWebViewPackageName", new Class[0]).invoke(null, new Object[0]);
            if (str == null) {
                return null;
            }
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int tU(Context context) {
        if (jC(context)) {
            return 1;
        }
        if (QM(context)) {
            return 2;
        }
        return BOt(context) ? 3 : 4;
    }

    public static String zJ(Context context) {
        try {
            return String.valueOf(context.getApplicationInfo().targetSdkVersion);
        } catch (Throwable unused) {
            return "";
        }
    }

    private static boolean LbE() {
        String lowerCase;
        if (jOT()) {
            return true;
        }
        String[] strArr = {"sm-f9000", "sm-f9160", "sm-f9260", "sm-f9360", "sm-f9460", "sm-f9560", "sm-f7000", "sm-f7070", "sm-f7110", "sm-f7210", "sm-f7310", "sm-f7410"};
        String[] strArr2 = {"winner", "f2q", "q2q", "q4q", "q5q", "q6q", "bloomq", "bloomxq", "b2q", "b4q", "b5q", "b6q"};
        try {
            String lowerCase2 = Build.DEVICE.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase2)) {
                for (int i10 = 0; i10 < 12; i10++) {
                    if (lowerCase2.contains(strArr2[i10])) {
                        return true;
                    }
                }
            }
            lowerCase = Build.MODEL.toLowerCase();
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(lowerCase)) {
            return false;
        }
        for (int i11 = 0; i11 < 12; i11++) {
            if (lowerCase.contains(strArr[i11])) {
                return true;
            }
        }
        if (tU()) {
            String Ry2 = com.bytedance.sdk.openadsdk.ri.Ry.Ry("fold_config", "fold_samung", "");
            if (TextUtils.isEmpty(Ry2)) {
                return false;
            }
            for (String str : Ry2.split(SchemaConstants.SEPARATOR_COMMA)) {
                if (lowerCase.contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String zJ() {
        return com.bytedance.sdk.openadsdk.ri.Ry.Ry("fold_config", "fold_default", "");
    }

    private static boolean BOt() {
        try {
            Class<?> cls = Class.forName("com.oplus.content.OplusFeatureConfigManager");
            Object invoke = cls.getDeclaredMethod("hasFeature", String.class).invoke(cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]), "oplus.hardware.type.fold");
            if (invoke instanceof Boolean) {
                return ((Boolean) invoke).booleanValue();
            }
            return false;
        } catch (ClassNotFoundException e10) {
            e = e10;
            com.bytedance.sdk.component.utils.AC.Ry("BED", "get oppo fold properties error, msg: " + e.getMessage());
            return false;
        } catch (IllegalAccessException e11) {
            e = e11;
            com.bytedance.sdk.component.utils.AC.Ry("BED", "get oppo fold properties error, msg: " + e.getMessage());
            return false;
        } catch (NoSuchMethodException e12) {
            e = e12;
            com.bytedance.sdk.component.utils.AC.Ry("BED", "get oppo fold properties error, msg: " + e.getMessage());
            return false;
        } catch (InvocationTargetException e13) {
            e = e13;
            com.bytedance.sdk.component.utils.AC.Ry("BED", "get oppo fold properties error, msg: " + e.getMessage());
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean QM() {
        if (BOt()) {
            return true;
        }
        String[] strArr = {"CPH2439", "CPH2437", "CPH2499", "CPH2519", "PEUM00", "PGU110", "PGT110", "PHN110", "PHT110"};
        try {
            String lowerCase = Build.MODEL.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i10 = 0; i10 < 9; i10++) {
                    if (lowerCase.contains(strArr[i10].toLowerCase())) {
                        return true;
                    }
                }
                if (tU()) {
                    String zJ = zJ();
                    if (TextUtils.isEmpty(zJ)) {
                        return false;
                    }
                    for (String str : zJ.split(SchemaConstants.SEPARATOR_COMMA)) {
                        if (lowerCase.contains(str.toLowerCase())) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean jC() {
        try {
            return ((Integer) Class.forName("android.os.SystemProperties").getMethod("getInt", String.class, Integer.TYPE).invoke(null, "persist.sys.muiltdisplay_type", 0)).intValue() == 2;
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("BED", "isXiaomiFold return false " + th2.getMessage());
            return false;
        }
    }

    public static boolean tU() {
        return com.bytedance.sdk.openadsdk.ri.Ry.Ry("fold_config", a.f25795j, 0) == 1;
    }

    private static boolean QlQ() {
        if (jC()) {
            return true;
        }
        String[] strArr = {"M2011J18C", "22061218C", "2308CPXD0C", "24072PX77C", "2405CPX3DC", "2405CPX3DG"};
        try {
            String lowerCase = Build.MODEL.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i10 = 0; i10 < 6; i10++) {
                    if (lowerCase.contains(strArr[i10])) {
                        return true;
                    }
                }
                if (tU()) {
                    String zJ = zJ();
                    if (TextUtils.isEmpty(zJ)) {
                        return false;
                    }
                    for (String str : zJ.split(SchemaConstants.SEPARATOR_COMMA)) {
                        if (lowerCase.contains(str)) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean jOT() {
        try {
            Class<?> cls = Class.forName("com.samsung.android.feature.SemFloatingFeature");
            Object invoke = cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            Method declaredMethod = cls.getDeclaredMethod("getString", String.class);
            if ("TRUE".equalsIgnoreCase((String) declaredMethod.invoke(invoke, "SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FOLD"))) {
                return true;
            }
            return "TRUE".equalsIgnoreCase((String) declaredMethod.invoke(invoke, "SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FLIP"));
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
            com.bytedance.sdk.component.utils.AC.Ry("PAG_BANNER", "get ss fold device error: " + e10.getMessage());
            return false;
        }
    }

    private static boolean KN() {
        if (ISU()) {
            return true;
        }
        String[] strArr = {"V2330", "V2178A", "V2229A", "V2303A", "V2337A", "V2256A", "V2266A"};
        try {
            String lowerCase = Build.MODEL.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i10 = 0; i10 < 7; i10++) {
                    if (lowerCase.contains(strArr[i10].toLowerCase())) {
                        return true;
                    }
                }
                if (tU()) {
                    String zJ = zJ();
                    if (TextUtils.isEmpty(zJ)) {
                        return false;
                    }
                    for (String str : zJ.split(SchemaConstants.SEPARATOR_COMMA)) {
                        if (lowerCase.contains(str.toLowerCase())) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static String Ry() {
        try {
            return Build.SUPPORTED_ABIS[0];
        } catch (Exception unused) {
            return "";
        }
    }

    public static void Ry(JSONObject jSONObject, Context context) {
        if (context == null) {
            return;
        }
        try {
            if (tU()) {
                com.bytedance.sdk.openadsdk.core.zJ Ry2 = com.bytedance.sdk.openadsdk.core.zJ.Ry(context);
                String tU2 = Ry2.tU(ge.f24559u, com.bytedance.sdk.openadsdk.core.QM.tU().QlQ());
                if (!TextUtils.isEmpty(tU2)) {
                    jSONObject.put(ge.f24559u, tU2);
                }
                int tU3 = Ry2.tU("bp", tU(context));
                if (tU3 != 4) {
                    jSONObject.put("bp", tU3);
                }
                String tU4 = Ry2.tU("t_ver", zJ(context));
                if (!TextUtils.isEmpty(tU4)) {
                    jSONObject.put("t_ver", tU4);
                }
                jSONObject.put("is_fold", Ry2.tU("is_fold", ISU(context) ? 1 : 0));
                jSONObject.put("aab", Ry2.tU("aab", LbE(context)));
                String tU5 = Ry2.tU("w_ver", QlQ(context));
                if (!TextUtils.isEmpty(tU5)) {
                    jSONObject.put("w_ver", tU5);
                }
                String tU6 = Ry2.tU("abi", Ry());
                if (TextUtils.isEmpty(tU6)) {
                    return;
                }
                jSONObject.put("abi", tU6);
            }
        } catch (Throwable unused) {
        }
    }

    private static boolean ISU() {
        try {
            return "foldable".equals(Class.forName("android.util.FtDeviceInfo").getMethod("getDeviceType", new Class[0]).invoke(null, new Object[0]));
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("BED", "isVIVOFoldDevice return false " + th2.getMessage());
            return false;
        }
    }
}
