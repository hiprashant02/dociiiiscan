package com.bytedance.sdk.openadsdk.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Picture;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes.dex */
public class uV {
    private static boolean AC = true;
    private static Boolean BOt = null;
    private static ViewConfiguration ISU = null;
    private static WindowManager KN = null;
    private static int LbE = -1;
    private static float QM = -1.0f;
    private static int QlQ = -1;
    private static float Ry = -1.0f;
    private static int jC = -1;
    private static final Object jOT = new Object();
    private static int tU = -1;
    private static float zJ = -1.0f;

    public static boolean AC(Context context) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("android.util.FtFeature");
            return ((Boolean) loadClass.getMethod("isFeatureSupport", Integer.TYPE).invoke(loadClass, 32)).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    public static int BOt(Context context) {
        return ((Integer) jC(context).first).intValue();
    }

    public static int ISU(Context context) {
        Ry(context);
        return tU;
    }

    public static float KN(Context context) {
        Ry(context);
        return zJ;
    }

    public static int LbE(Context context, float f10) {
        Ry(context, true);
        float QlQ2 = QlQ(context);
        if (QlQ2 <= 0.0f) {
            QlQ2 = 1.0f;
        }
        return (int) ((f10 / QlQ2) + 0.5f);
    }

    public static int QM(Context context) {
        return ((Integer) jC(context).second).intValue();
    }

    public static float QlQ(Context context) {
        Ry(context, true);
        return Ry;
    }

    private static boolean Ry(int i10) {
        return i10 == 0 || i10 == 8 || i10 == 4;
    }

    public static boolean fzd(Context context) {
        String str;
        try {
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("config_mainBuiltInDisplayCutout", "string", "android");
            if (identifier > 0) {
                str = resources.getString(identifier);
            } else {
                str = null;
            }
            if (str != null) {
                if (!TextUtils.isEmpty(str)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static Pair<Integer, Integer> jC(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.FtF.Ry();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return new Pair<>(Integer.valueOf(point.x), Integer.valueOf(point.y));
    }

    public static boolean jOT(Context context) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) loadClass.getMethod("hasNotchInScreen", new Class[0]).invoke(loadClass, new Object[0])).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    public static boolean kj(Context context) {
        return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    public static boolean yN(Context context) {
        String str = Build.MODEL;
        if (!str.equals("IN2010") && !str.equals("IN2020") && !str.equals("KB2000") && !str.startsWith("ONEPLUS")) {
            return false;
        }
        return true;
    }

    private static boolean zJ() {
        return Ry < 0.0f || tU < 0 || zJ < 0.0f || LbE < 0 || QlQ < 0;
    }

    public static void Ry(Context context) {
        Ry(context, false);
    }

    public static int tU(Context context, float f10) {
        Ry(context);
        float KN2 = KN(context);
        if (KN2 <= 0.0f) {
            KN2 = 1.0f;
        }
        return (int) ((f10 / KN2) + 0.5f);
    }

    public static int zJ(Context context, float f10) {
        return Float.valueOf(Ry(context, f10, true)).intValue();
    }

    public static void ISU(View view) {
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
    }

    public static void KN(View view) {
        if (view == null) {
            return;
        }
        Ry(view, 0);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.utils.uV.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationEnd(animator);
            }
        });
        ofFloat.setDuration(300L);
        ofFloat.start();
    }

    public static int LbE(Context context) {
        Ry(context);
        return QlQ;
    }

    public static void QlQ(View view) {
        if (view == null) {
            return;
        }
        final WeakReference weakReference = new WeakReference(view);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.utils.uV.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                View view2 = (View) weakReference.get();
                if (view2 != null) {
                    uV.Ry(view2, 8);
                    view2.setAlpha(1.0f);
                }
            }
        });
        ofFloat.setDuration(800L);
        ofFloat.start();
    }

    public static void Ry(Context context, boolean z10) {
        Context Ry2 = context == null ? com.bytedance.sdk.openadsdk.core.FtF.Ry() : context;
        if (Ry2 == null) {
            return;
        }
        KN = (WindowManager) Ry2.getSystemService("window");
        if (zJ() || z10) {
            DisplayMetrics displayMetrics = Ry2.getResources().getDisplayMetrics();
            Ry = displayMetrics.density;
            tU = displayMetrics.densityDpi;
            zJ = displayMetrics.scaledDensity;
            LbE = displayMetrics.widthPixels;
            QlQ = displayMetrics.heightPixels;
        }
        if (context == null || context.getResources() == null || context.getResources().getConfiguration() == null) {
            return;
        }
        if (context.getResources().getConfiguration().orientation == 1) {
            int i10 = LbE;
            int i11 = QlQ;
            if (i10 > i11) {
                LbE = i11;
                QlQ = i10;
                return;
            }
            return;
        }
        int i12 = LbE;
        int i13 = QlQ;
        if (i12 < i13) {
            LbE = i13;
            QlQ = i12;
        }
    }

    public static int zJ(Context context) {
        Ry(context);
        return LbE;
    }

    public static int[] tU(Context context) {
        if (context == null) {
            return null;
        }
        if (KN == null) {
            KN = (WindowManager) com.bytedance.sdk.openadsdk.core.FtF.Ry().getSystemService("window");
        }
        int[] iArr = new int[2];
        WindowManager windowManager = KN;
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            int i10 = displayMetrics.widthPixels;
            int i11 = displayMetrics.heightPixels;
            try {
                Point point = new Point();
                Display.class.getMethod("getRealSize", Point.class).invoke(defaultDisplay, point);
                i10 = point.x;
                i11 = point.y;
            } catch (Exception unused) {
            }
            iArr[0] = i10;
            iArr[1] = i11;
        }
        if (iArr[0] <= 0 || iArr[1] <= 0) {
            DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
            iArr[0] = displayMetrics2.widthPixels;
            iArr[1] = displayMetrics2.heightPixels;
        }
        return iArr;
    }

    public static boolean LbE(View view) {
        return view != null && view.getVisibility() == 0;
    }

    public static int[] zJ(View view) {
        if (view != null) {
            return new int[]{view.getWidth(), view.getHeight()};
        }
        return null;
    }

    public static boolean LbE(Activity activity) {
        DisplayCutout displayCutout;
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                WindowInsets rootWindowInsets = activity.getWindow().getDecorView().getRootWindowInsets();
                if (rootWindowInsets != null) {
                    displayCutout = rootWindowInsets.getDisplayCutout();
                    AC = false;
                } else {
                    displayCutout = null;
                }
                return displayCutout != null;
            } catch (Exception e10) {
                com.bytedance.sdk.component.utils.AC.Ry("UIUtils", e10.getMessage());
                return false;
            }
        }
        return false;
    }

    public static boolean zJ(Activity activity) {
        if (BOt == null) {
            synchronized (jOT) {
                if (BOt == null) {
                    String Ry2 = com.bytedance.sdk.openadsdk.ri.Ry.Ry("cutout_devices", "");
                    String str = Build.MODEL;
                    boolean z10 = false;
                    if (!TextUtils.isEmpty(Ry2) && !TextUtils.isEmpty(str)) {
                        try {
                            JSONArray jSONArray = new JSONArray(Ry2);
                            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                                if (str.equals(jSONArray.getString(i10))) {
                                    BOt = Boolean.TRUE;
                                    return true;
                                }
                            }
                        } catch (Exception e10) {
                            eJ.tU("UIUtils", e10.getMessage());
                        }
                    }
                    BOt = Boolean.valueOf((LbE(activity) || Ry("ro.miui.notch", activity) == 1 || jOT(activity) || kj(activity) || AC(activity) || yN(activity) || fzd(activity)) ? true : true);
                }
            }
        }
        return BOt.booleanValue();
    }

    public static int[] tU(View view) {
        if (view != null) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            return iArr;
        }
        return null;
    }

    public static float Ry(Context context, float f10) {
        Ry(context);
        return f10 * KN(context);
    }

    public static void tU(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            activity.getWindow().getDecorView().setSystemUiVisibility(1792);
            activity.getWindow().clearFlags(1792);
        } catch (Exception unused) {
        }
    }

    public static float Ry(Context context, float f10, boolean z10) {
        Ry(context);
        return (f10 * QlQ(context)) + (z10 ? 0.5f : 0.0f);
    }

    public static boolean tU() {
        return AC && Build.VERSION.SDK_INT >= 28;
    }

    public static int[] Ry(View view) {
        if (view == null || view.getVisibility() != 0) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    private static Bitmap tU(com.bytedance.sdk.component.QM.LbE lbE) {
        if (lbE == null) {
            return null;
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(lbE.getWidth(), lbE.getHeight(), Bitmap.Config.RGB_565);
            lbE.draw(new Canvas(createBitmap));
            return createBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void Ry(View view, int i10) {
        if (view == null || view.getVisibility() == i10 || !Ry(i10)) {
            return;
        }
        view.setVisibility(i10);
    }

    public static void Ry(TextView textView, CharSequence charSequence) {
        if (textView == null || TextUtils.isEmpty(charSequence)) {
            return;
        }
        textView.setText(charSequence);
    }

    private static ArrayList<Integer> tU(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i10 = width * height;
            int[] iArr = new int[i10];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = iArr[i11];
                arrayList.add(Integer.valueOf(Color.rgb((16711680 & i12) >> 16, (65280 & i12) >> 8, i12 & LoaderCallbackInterface.INIT_FAILED)));
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zJ(final com.bytedance.sdk.openadsdk.core.model.vv vvVar, String str, String str2, final Bitmap bitmap, final String str3, final long j10) {
        if (bitmap != null) {
            try {
                if (bitmap.getWidth() > 0 && bitmap.getHeight() > 0 && !bitmap.isRecycled()) {
                    com.bytedance.sdk.openadsdk.LbE.zJ.Ry(System.currentTimeMillis(), vvVar, str, str2, new com.bytedance.sdk.openadsdk.fzd.zJ.Ry() { // from class: com.bytedance.sdk.openadsdk.utils.uV.4
                        @Override // com.bytedance.sdk.openadsdk.fzd.zJ.Ry
                        public JSONObject Ry() {
                            int i10;
                            int i11;
                            try {
                                int Ry2 = uV.Ry(bitmap);
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("url", str3);
                                long j11 = j10;
                                if (j11 != -1) {
                                    jSONObject.put("page_id", j11);
                                }
                                jSONObject.put("render_type", "h5");
                                int i12 = 0;
                                jSONObject.put("render_type_2", 0);
                                if (Ry2 == 100) {
                                    i10 = 1;
                                } else {
                                    i10 = 0;
                                }
                                jSONObject.put("is_blank", i10);
                                if (com.bytedance.sdk.openadsdk.core.model.pIU.tU(vvVar)) {
                                    i11 = 1;
                                } else {
                                    i11 = 0;
                                }
                                jSONObject.put("is_playable", i11);
                                if (com.bytedance.sdk.openadsdk.core.yN.zJ.Ry.Ry().Ry(vvVar)) {
                                    i12 = 1;
                                }
                                jSONObject.put("usecache", i12);
                                JSONObject jSONObject2 = new JSONObject();
                                try {
                                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                                    return jSONObject2;
                                } catch (JSONException unused) {
                                    return jSONObject2;
                                }
                            } catch (JSONException unused2) {
                                return null;
                            }
                        }
                    });
                }
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.AC.Ry("UIUtils", "(Developers can ignore this detection exception)checkWebViewIsTransparent->throwable ex>>>".concat(String.valueOf(th2)));
            }
        }
    }

    public static void Ry(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        Ry(view, (ViewGroup.MarginLayoutParams) layoutParams, i10, i11, i12, i13);
    }

    private static void Ry(View view, ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11, int i12, int i13) {
        if (view == null || marginLayoutParams == null) {
            return;
        }
        if (marginLayoutParams.leftMargin == i10 && marginLayoutParams.topMargin == i11 && marginLayoutParams.rightMargin == i12 && marginLayoutParams.bottomMargin == i13) {
            return;
        }
        if (i10 != -3) {
            marginLayoutParams.leftMargin = i10;
        }
        if (i11 != -3) {
            marginLayoutParams.topMargin = i11;
        }
        if (i12 != -3) {
            marginLayoutParams.rightMargin = i12;
        }
        if (i13 != -3) {
            marginLayoutParams.bottomMargin = i13;
        }
        view.setLayoutParams(marginLayoutParams);
    }

    public static void tU(View view, final float f10) {
        if (view != null && f10 > 0.0f) {
            view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.bytedance.sdk.openadsdk.utils.uV.5
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view2, Outline outline) {
                    if (outline == null) {
                        return;
                    }
                    outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), f10);
                }
            });
            view.setClipToOutline(true);
        }
    }

    private static Bitmap Ry(WebView webView) {
        Bitmap bitmap = null;
        try {
            Picture capturePicture = webView.capturePicture();
            bitmap = Bitmap.createBitmap(capturePicture.getWidth(), capturePicture.getHeight(), Bitmap.Config.ARGB_8888);
            capturePicture.draw(new Canvas(bitmap));
            return bitmap;
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("UIUtils", th2.getMessage());
            return bitmap;
        }
    }

    public static float Ry() {
        float f10 = QM;
        if (f10 > 0.0f) {
            return f10;
        }
        Resources resources = com.bytedance.sdk.openadsdk.core.FtF.Ry().getResources();
        int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            float dimensionPixelSize = resources.getDimensionPixelSize(identifier);
            QM = dimensionPixelSize;
            return dimensionPixelSize;
        }
        return 0.0f;
    }

    public static void Ry(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        try {
            activity.getWindow().getDecorView().setSystemUiVisibility(3846);
            activity.getWindow().addFlags(1792);
        } catch (Exception e10) {
            com.bytedance.sdk.component.utils.AC.Ry("UIUtils", e10.getMessage());
        }
    }

    public static int Ry(String str, Activity activity) {
        if (Gn.QlQ()) {
            try {
                Class<?> loadClass = activity.getClassLoader().loadClass("android.os.SystemProperties");
                return ((Integer) loadClass.getMethod("getInt", String.class, Integer.TYPE).invoke(loadClass, new String(str), 0)).intValue();
            } catch (ClassNotFoundException e10) {
                com.bytedance.sdk.component.utils.AC.Ry("UIUtils", e10.getMessage());
                return 0;
            } catch (IllegalAccessException e11) {
                com.bytedance.sdk.component.utils.AC.Ry("UIUtils", e11.getMessage());
                return 0;
            } catch (IllegalArgumentException e12) {
                com.bytedance.sdk.component.utils.AC.Ry("UIUtils", e12.getMessage());
                return 0;
            } catch (NoSuchMethodException e13) {
                com.bytedance.sdk.component.utils.AC.Ry("UIUtils", e13.getMessage());
                return 0;
            } catch (InvocationTargetException e14) {
                com.bytedance.sdk.component.utils.AC.Ry("UIUtils", e14.getMessage());
                return 0;
            }
        }
        return 0;
    }

    public static void Ry(View view, View.OnClickListener onClickListener, String str) {
        if (view == null) {
            com.bytedance.sdk.component.utils.AC.Ry("OnclickListener ", str + " is null , can not set OnClickListener !!!");
            return;
        }
        view.setOnClickListener(onClickListener);
    }

    public static void Ry(View view, View.OnTouchListener onTouchListener, String str) {
        if (view == null) {
            com.bytedance.sdk.component.utils.AC.Ry("OnTouchListener ", str + " is null , can not set OnTouchListener !!!");
            return;
        }
        view.setOnTouchListener(onTouchListener);
    }

    public static void Ry(View view, float f10) {
        if (view == null) {
            return;
        }
        view.setAlpha(f10);
    }

    public static void Ry(TextView textView, com.bytedance.sdk.openadsdk.core.widget.pjf pjfVar, com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        Ry(textView, pjfVar, vvVar, 14);
    }

    public static void Ry(TextView textView, com.bytedance.sdk.openadsdk.core.widget.pjf pjfVar, com.bytedance.sdk.openadsdk.core.model.vv vvVar, int i10) {
        Ry(textView, pjfVar, (vvVar == null || vvVar.XXD() == null) ? -1.0d : vvVar.XXD().LbE(), i10);
    }

    public static void Ry(TextView textView, com.bytedance.sdk.openadsdk.core.widget.pjf pjfVar, double d10, int i10) {
        if (d10 == -1.0d) {
            if (textView != null) {
                textView.setVisibility(8);
            }
            pjfVar.setVisibility(8);
            return;
        }
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%.1f", Double.valueOf(d10)));
        }
        Ry(pjfVar, d10, i10);
    }

    public static void Ry(com.bytedance.sdk.openadsdk.core.widget.pjf pjfVar, double d10, int i10) {
        if (d10 < 0.0d) {
            pjfVar.setVisibility(8);
            return;
        }
        pjfVar.setVisibility(0);
        pjfVar.Ry(d10, i10);
    }

    public static Bitmap Ry(com.bytedance.sdk.component.QM.LbE lbE) {
        WebView webView = lbE.getWebView();
        int layerType = webView.getLayerType();
        webView.setLayerType(1, null);
        Bitmap tU2 = tU(lbE);
        if (tU2 == null) {
            tU2 = Ry(webView);
        }
        webView.setLayerType(layerType, null);
        if (tU2 == null) {
            return null;
        }
        return com.bytedance.sdk.component.utils.LbE.Ry(tU2, tU2.getWidth() / 6, tU2.getHeight() / 6);
    }

    public static void Ry(final com.bytedance.sdk.openadsdk.core.model.vv vvVar, final String str, final String str2, final Bitmap bitmap, final String str3, final long j10) {
        qi.tU(new com.bytedance.sdk.component.jC.jC("startCheckPlayableStatusPercentage") { // from class: com.bytedance.sdk.openadsdk.utils.uV.3
            @Override // java.lang.Runnable
            public void run() {
                uV.zJ(vvVar, str, str2, bitmap, str3, j10);
            }
        }, 10);
    }

    public static int Ry(Bitmap bitmap) {
        try {
            ArrayList<Integer> tU2 = tU(bitmap);
            if (tU2 == null) {
                return -1;
            }
            HashMap hashMap = new HashMap();
            Iterator<Integer> it2 = tU2.iterator();
            while (it2.hasNext()) {
                Integer next = it2.next();
                if (hashMap.containsKey(next)) {
                    Integer valueOf = Integer.valueOf(((Integer) hashMap.get(next)).intValue() + 1);
                    hashMap.remove(next);
                    hashMap.put(next, valueOf);
                } else {
                    hashMap.put(next, 1);
                }
            }
            int i10 = 0;
            int i11 = 0;
            for (Map.Entry entry : hashMap.entrySet()) {
                int intValue = ((Integer) entry.getValue()).intValue();
                if (i11 < intValue) {
                    i10 = ((Integer) entry.getKey()).intValue();
                    i11 = intValue;
                }
            }
            if (i10 == 0) {
                return -1;
            }
            return (int) ((i11 / ((bitmap.getWidth() * bitmap.getHeight()) * 1.0f)) * 100.0f);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static boolean Ry(float f10, float f11, Context context) {
        if (f10 != -1.0f && f11 != -1.0f) {
            if (ISU == null) {
                ISU = ViewConfiguration.get(context);
            }
            if (jC == -1) {
                jC = ISU.getScaledTouchSlop();
            }
            if (f10 - f11 > jC) {
                return true;
            }
        }
        return false;
    }

    public static void Ry(boolean z10) {
        BOt = Boolean.valueOf(z10);
    }
}
