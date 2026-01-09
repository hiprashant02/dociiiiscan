package com.cv.lufick.common.helper;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.pdf.PdfRenderer;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.webkit.MimeTypeMap;
import android.widget.Toast;
import com.afollestad.materialdialogs.MaterialDialog;
import com.box.androidsdk.content.models.BoxRepresentation;
import com.bumptech.glide.load.DecodeFormat;
import com.cv.docscanner.R;
import com.cv.docscanner.cameraX.CaptureTypeMenuEnum;
import com.cv.lufick.common.ViewTypeModels.ViewLayout;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.DateTimeFormatEnum;
import com.cv.lufick.common.enums.PDFPageOrientationEnum;
import com.cv.lufick.common.enums.PassportUnitEnum;
import com.cv.lufick.common.enums.UploadFormatEnum;
import com.cv.lufick.common.misc.SORTBY;
import com.dropbox.core.util.IOUtil;
import com.facebook.spectrum.image.ImageSize;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.gson.Gson;
import com.lowagie.text.PageSize;
import com.microsoft.identity.client.internal.MsalUtils;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import com.shockwave.pdfium.PdfDocument;
import com.shockwave.pdfium.PdfiumCore;
import g5.g7;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
/* compiled from: Utility.java */
/* loaded from: classes2.dex */
public class w4 {

    /* renamed from: a  reason: collision with root package name */
    public static String f13625a = "COLLAGEIMAGES";

    /* renamed from: b  reason: collision with root package name */
    public static String f13626b = "COLLAGEFOLSERID";

    /* renamed from: c  reason: collision with root package name */
    public static String f13627c = "START_BATCH_EDITOR_ACTIVITY";

    /* renamed from: d  reason: collision with root package name */
    public static String f13628d = "IMAGE_QUALITY";

    /* renamed from: e  reason: collision with root package name */
    public static boolean f13629e = false;

    /* renamed from: f  reason: collision with root package name */
    public static boolean f13630f = false;

    /* renamed from: g  reason: collision with root package name */
    public static final g7 f13631g = new g7();

    /* renamed from: h  reason: collision with root package name */
    static int f13632h = 0;

    /* renamed from: i  reason: collision with root package name */
    public static Boolean f13633i = null;

    /* renamed from: j  reason: collision with root package name */
    public static int f13634j = 1080;

    /* renamed from: k  reason: collision with root package name */
    public static int f13635k = 1654;

    /* renamed from: l  reason: collision with root package name */
    public static int f13636l = 2048;

    /* renamed from: m  reason: collision with root package name */
    public static int f13637m = 2480;

    /* renamed from: n  reason: collision with root package name */
    private static final Object f13638n = new Object();

    /* compiled from: Utility.java */
    /* loaded from: classes2.dex */
    class a implements com.google.gson.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f13639a;

        a(Object obj) {
            this.f13639a = obj;
        }

        @Override // com.google.gson.e
        public Object a(Type type) {
            return this.f13639a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Utility.java */
    /* loaded from: classes2.dex */
    public class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Utility.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f13640a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f13641b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f13642c;

        static {
            int[] iArr = new int[DateTimeFormatEnum.values().length];
            f13642c = iArr;
            try {
                iArr[DateTimeFormatEnum.COMPACT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13642c[DateTimeFormatEnum.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13642c[DateTimeFormatEnum.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13642c[DateTimeFormatEnum.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ViewLayout.values().length];
            f13641b = iArr2;
            try {
                iArr2[ViewLayout.LIST_VIEW_COMPACT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13641b[ViewLayout.GRID_VIEW_COMPAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13641b[ViewLayout.GRID_VIEW.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13641b[ViewLayout.LIST_VIEW.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr3 = new int[SORTBY.values().length];
            f13640a = iArr3;
            try {
                iArr3[SORTBY.ASCENDING_DATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13640a[SORTBY.DESCENDING_DATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13640a[SORTBY.ASCENDING_NAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13640a[SORTBY.DESCENDING_NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f13640a[SORTBY.ITEM_SEQUENCE.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f13640a[SORTBY.LAST_MODIFY_ASCENDING_DATE.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f13640a[SORTBY.LAST_MODIFY_DESCENDING_DATE.ordinal()] = 7;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f13640a[SORTBY.DM_TYPE_ASCENDING.ordinal()] = 8;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f13640a[SORTBY.DM_TYPE_DESCENDING.ordinal()] = 9;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* compiled from: Utility.java */
    /* loaded from: classes2.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public final int f13643a;

        /* renamed from: b  reason: collision with root package name */
        public final int f13644b;

        public d(int i10, int i11) {
            this.f13643a = i10;
            this.f13644b = i11;
        }
    }

    public static File A(Context context) {
        return new File(x3.g(context), I0());
    }

    public static int A0() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Q0().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    public static androidx.appcompat.app.c A1(Activity activity, String str, String str2) {
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            bb.b d10 = new bb.b(activity).i(str2).p(R.string.f11025ok, new b()).d(false);
            if (!TextUtils.isEmpty(str)) {
                d10.u(str);
            }
            return d10.w();
        } catch (Exception unused) {
            return null;
        }
    }

    public static int B(int i10, int i11) {
        int i12 = i10 % i11;
        if (i12 == 0) {
            return i10;
        }
        return i10 + (i11 - i12);
    }

    public static b3.b B0(File file) {
        if (file != null) {
            try {
                if (file.exists()) {
                    return new s3.d(String.valueOf(file.lastModified()));
                }
            } catch (Exception unused) {
                return new s3.d(String.valueOf(System.currentTimeMillis()));
            }
        }
        return new s3.d(String.valueOf(System.currentTimeMillis()));
    }

    public static MaterialDialog B1(Activity activity) {
        return C1(activity, q3.e(R.string.loading));
    }

    public static void C(File file, String str) {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    fileOutputStream2.write(str.getBytes());
                    fileOutputStream2.close();
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    try {
                        o6.a.h(th);
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th3) {
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th4) {
                                o6.a.h(th4);
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            o6.a.h(th6);
        }
    }

    public static b3.b C0(String str) {
        try {
            if (str != null) {
                return new s3.d(String.valueOf(new File(str).lastModified()));
            }
            return new s3.d(String.valueOf(System.currentTimeMillis()));
        } catch (Exception unused) {
            return new s3.d(String.valueOf(System.currentTimeMillis()));
        }
    }

    public static MaterialDialog C1(Activity activity, String str) {
        try {
            return new MaterialDialog.e(activity).m(str).N(true, 0).f(false).P();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String D(String str) {
        return new String(Base64.decode(str, 2));
    }

    public static b3.b D0(String str, int i10, float f10) {
        try {
            if (str != null) {
                return new s3.d(String.valueOf(new File(str).lastModified()) + i10 + f10);
            }
            return new s3.d(String.valueOf(System.currentTimeMillis()) + i10 + f10);
        } catch (Exception unused) {
            return new s3.d(String.valueOf(System.currentTimeMillis()) + i10 + f10);
        }
    }

    public static void D1(String str) {
        if (str != null) {
            to.c.d().m(new com.cv.lufick.common.misc.m(str));
        }
    }

    public static void E(File file) {
        try {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (file2.exists() && x1.e(file2)) {
                        file2.delete();
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public static File E0(Context context) {
        File D = x3.D(context);
        if (!D.exists() && !D.mkdirs()) {
            Toast.makeText(context, context.getString(R.string.unable_to_get_directory), 0).show();
            return null;
        }
        return D;
    }

    public static String[] E1(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return str.split("\\s+");
        } catch (Exception unused) {
            return null;
        }
    }

    public static void F(Activity activity) {
        if (activity != null) {
            try {
                activity.getWindow().clearFlags(128);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    public static b3.b F0(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return new s3.d(String.valueOf(System.currentTimeMillis()));
            }
            return new s3.d(str);
        } catch (Exception unused) {
            return new s3.d(String.valueOf(System.currentTimeMillis()));
        }
    }

    public static String F1(String str) {
        if (str == null) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf > 0) {
            return str.substring(0, lastIndexOf);
        }
        return str;
    }

    public static void G(Activity activity) {
        if (activity != null) {
            try {
                activity.getWindow().addFlags(128);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    public static u4 G0() {
        return com.cv.lufick.common.helper.c.d().f();
    }

    public static void G1(ViewLayout viewLayout) {
        int i10 = c.f13641b[viewLayout.ordinal()];
        int i11 = 1;
        if (i10 != 1) {
            i11 = 3;
            if (i10 != 2) {
                if (i10 != 3) {
                    i11 = 2;
                } else {
                    i11 = 4;
                }
            }
        }
        com.cv.lufick.common.helper.c.d().f().l("layerCount", i11);
    }

    public static String H(String str) {
        try {
            return new String(Base64.decode(str, 2), "UTF-8");
        } catch (Throwable th2) {
            o6.a.h(th2);
            return null;
        }
    }

    public static u4 H0(Context context) {
        return com.cv.lufick.common.helper.c.d().f();
    }

    public static String I(String str) {
        try {
            return Base64.encodeToString(str.getBytes("UTF-8"), 2);
        } catch (Exception e10) {
            o6.a.h(e10);
            return null;
        }
    }

    public static String I0() {
        long L0 = L0();
        return "CV_" + L0 + ".jpg";
    }

    public static boolean J(String str, String str2) {
        try {
            return str.toLowerCase().endsWith(str2.toLowerCase());
        } catch (Exception unused) {
            return false;
        }
    }

    public static String J0() {
        long L0 = L0();
        return "DocScanner_" + L0 + ".jpg";
    }

    public static boolean K(String str, String str2) {
        try {
            return str.equalsIgnoreCase(str2);
        } catch (Exception unused) {
            return false;
        }
    }

    public static String K0() {
        long L0 = L0();
        return "DocScanner_" + L0;
    }

    public static boolean L(String str, String str2) {
        try {
            return str.equals(str2);
        } catch (Exception unused) {
            return false;
        }
    }

    public static long L0() {
        long nanoTime = System.nanoTime();
        int i10 = f13632h + 1;
        f13632h = i10;
        return nanoTime + i10 + v0();
    }

    public static void M(Context context, Intent intent, Uri uri) {
        intent.addFlags(3);
        for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(intent, ImageSize.MAX_IMAGE_SIDE_DIMENSION)) {
            String str = resolveInfo.activityInfo.packageName;
            if (!TextUtils.isEmpty(str)) {
                context.grantUriPermission(str, uri, 3);
            }
        }
    }

    public static String M0() {
        long L0 = L0();
        return "CV_" + L0 + ".pdf";
    }

    public static String N(String str, boolean z10) {
        Date parse;
        if (str != null && !str.equals("")) {
            try {
                Long m12 = m1(str);
                if (m12 != null) {
                    parse = new Date(m12.longValue());
                } else {
                    parse = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ENGLISH).parse(str);
                }
                if (z10) {
                    return W(str, DateTimeFormatEnum.COMPACT);
                }
                return DateFormat.getMediumDateFormat(com.cv.lufick.common.helper.c.d()).format(parse) + TokenAuthenticationScheme.SCHEME_DELIMITER + DateFormat.getTimeFormat(com.cv.lufick.common.helper.c.d()).format(parse);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
        return "";
    }

    public static float N0(float f10, float f11, float f12) {
        return Math.min(Math.max(f10, f12), f11);
    }

    public static String O(String str) {
        if (str != null && !str.equals("")) {
            try {
                Date parse = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(str);
                long days = TimeUnit.MILLISECONDS.toDays(Math.abs(System.currentTimeMillis() - parse.getTime()));
                if (days >= 7 && days <= 30) {
                    return String.valueOf(DateUtils.getRelativeTimeSpanString(parse.getTime(), System.currentTimeMillis(), 604800000L));
                }
                return String.valueOf(DateUtils.getRelativeTimeSpanString(parse.getTime()));
            } catch (Throwable th2) {
                o6.a.h(th2);
            }
        }
        return "";
    }

    public static ViewLayout O0(int i10) {
        if (i10 != 1) {
            if (i10 != 3) {
                if (i10 != 4) {
                    return ViewLayout.LIST_VIEW;
                }
                return ViewLayout.GRID_VIEW;
            }
            return ViewLayout.GRID_VIEW_COMPAT;
        }
        return ViewLayout.LIST_VIEW_COMPACT;
    }

    public static int P() {
        return com.lufick.globalappsmodule.theme.b.f30219c;
    }

    public static float P0(View view) {
        int[] iArr = {0, (int) view.getY()};
        ((View) view.getParent()).getLocationInWindow(iArr);
        return iArr[1];
    }

    public static String[] Q() {
        return new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"};
    }

    public static WindowManager Q0() {
        return (WindowManager) com.cv.lufick.common.helper.c.d().getSystemService("window");
    }

    public static File R(String str) {
        return new File(x3.j(com.cv.lufick.common.helper.c.d()), str);
    }

    public static int R0(float f10, int i10) {
        return (int) (f10 * i10);
    }

    public static File S(Context context) {
        File k10 = x3.k(context);
        if (!k10.exists() && !k10.mkdirs()) {
            Toast.makeText(context, context.getString(R.string.unable_to_get_directory), 0).show();
            return null;
        }
        return k10;
    }

    public static boolean S0(List list, int i10) {
        if (list == null || i10 < 0 || i10 >= list.size()) {
            return false;
        }
        return true;
    }

    public static String T() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis()));
    }

    public static boolean T0(Object[] objArr, int i10) {
        if (objArr == null || i10 < 0 || i10 >= objArr.length) {
            return false;
        }
        return true;
    }

    public static String U() {
        return H0(com.cv.lufick.common.helper.c.d()).j("CURRENT_OCR_MODE", "");
    }

    public static boolean U0() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) com.cv.lufick.common.helper.c.d().getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        return false;
    }

    public static DateTimeFormatEnum V() {
        try {
            return DateTimeFormatEnum.valueOf(G0().j(s4.g.f52229c, DateTimeFormatEnum.SHORT.name()));
        } catch (Exception e10) {
            o6.a.h(e10);
            return DateTimeFormatEnum.SHORT;
        }
    }

    public static boolean V0() {
        return W0(com.cv.lufick.common.helper.c.d());
    }

    public static String W(String str, DateTimeFormatEnum dateTimeFormatEnum) {
        Date date;
        int i10 = 0;
        SimpleDateFormat[] simpleDateFormatArr = {new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS", Locale.getDefault())};
        while (true) {
            if (i10 < 2) {
                try {
                    date = simpleDateFormatArr[i10].parse(str);
                    break;
                } catch (ParseException e10) {
                    o6.a.h(e10);
                    i10++;
                }
            } else {
                date = null;
                break;
            }
        }
        if (date != null) {
            com.cv.lufick.common.helper.c d10 = com.cv.lufick.common.helper.c.d();
            int i11 = c.f13642c[dateTimeFormatEnum.ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        return DateFormat.getMediumDateFormat(d10).format(date);
                    }
                    return DateFormat.getLongDateFormat(d10).format(date) + TokenAuthenticationScheme.SCHEME_DELIMITER + DateFormat.getTimeFormat(d10).format(date);
                }
                return DateFormat.getMediumDateFormat(d10).format(date) + TokenAuthenticationScheme.SCHEME_DELIMITER + DateFormat.getTimeFormat(d10).format(date);
            }
            return DateFormat.getDateFormat(d10).format(date);
        }
        return str;
    }

    public static boolean W0(Context context) {
        return l5.c.b();
    }

    public static int X() {
        return Color.parseColor("#ffff00");
    }

    public static boolean X0(String str) {
        if (str != null && str.startsWith("application/vnd.google-apps.")) {
            return true;
        }
        return false;
    }

    public static MaterialDialog.e Y(Context context, String str, String str2) {
        return new MaterialDialog.e(context).T(str).m(str2);
    }

    public static boolean Y0(String str) {
        ArrayList<String> g10 = com.cv.lufick.common.helper.c.d().f().g("setting_new_items_key");
        if (g10 == null) {
            return false;
        }
        return g10.contains(str);
    }

    public static int Z(Context context, String str, boolean z10) {
        SORTBY valueOf = SORTBY.valueOf(H0(context).j(str, SORTBY.DESCENDING_DATE.name()));
        if (z10) {
            switch (c.f13640a[valueOf.ordinal()]) {
                case 1:
                case 2:
                    return 0;
                case 3:
                case 4:
                    return 1;
                case 5:
                    return 4;
                case 6:
                case 7:
                    return 2;
                case 8:
                case 9:
                    return 3;
                default:
                    return -1;
            }
        }
        switch (c.f13640a[valueOf.ordinal()]) {
            case 1:
            case 2:
                return 0;
            case 3:
            case 4:
                return 1;
            case 5:
                return 3;
            case 6:
            case 7:
                return 2;
            default:
                return -1;
        }
    }

    public static boolean Z0(Uri uri) {
        return true;
    }

    public static void a(Context context, File file) {
        if (file == null) {
            return;
        }
        try {
            if (!file.exists()) {
                return;
            }
            Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            intent.setData(Uri.fromFile(file));
            context.sendBroadcast(intent);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static String a0(String str) {
        if (str == null) {
            return null;
        }
        String[] split = str.split("\\.");
        if (split.length > 0) {
            return split[split.length - 1];
        }
        return "";
    }

    public static boolean a1() {
        return true;
    }

    public static void b() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("analytics_setting");
        arrayList.add("favourite_item_key");
        arrayList.add("recent_item_key");
        arrayList.add("tag_item_key");
        arrayList.add("tool_shortcut_key");
        arrayList.add("date_and_time_setting");
        arrayList.add("import_export_option");
        arrayList.add("cloud_storage");
        arrayList.add("feedback_via_email");
        arrayList.add("max_doc_size_pref_key");
        arrayList.add("open_auto_upload_setting");
        com.cv.lufick.common.helper.c.d().f().m("setting_new_items_key", arrayList);
    }

    public static String b0(Activity activity, Uri uri) {
        String str = null;
        try {
            if (uri.getScheme().equals("content")) {
                Cursor query = activity.getContentResolver().query(uri, null, null, null, null);
                if (query != null && query.moveToFirst()) {
                    str = query.getString(query.getColumnIndex("_display_name"));
                }
                query.close();
            }
            if (str == null) {
                String path = uri.getPath();
                int lastIndexOf = path.lastIndexOf(47);
                if (lastIndexOf != -1) {
                    return path.substring(lastIndexOf + 1);
                }
                return path;
            }
            return str;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean b1(Context context) {
        List<ActivityManager.RunningServiceInfo> runningServices;
        try {
            runningServices = ((ActivityManager) context.getSystemService("activity")).getRunningServices(Integer.MAX_VALUE);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        if (runningServices.size() <= 0) {
            return false;
        }
        for (int i10 = 0; i10 < runningServices.size(); i10++) {
            if (runningServices.get(i10).service.getClassName().equals("lufick.cloudsystem.SyncService")) {
                return true;
            }
        }
        return false;
    }

    public static String c(String str, String str2) {
        if (str.toLowerCase().endsWith(str2)) {
            return str;
        }
        return str + str2;
    }

    public static String c0(String str, String str2) {
        try {
            String d02 = d0(str2);
            String a02 = a0(str2);
            File file = new File(str, str2);
            int i10 = 0;
            while (file.exists()) {
                i10++;
                String str3 = d02 + "(" + i10 + ")";
                if (!a02.equals("")) {
                    str3 = str3 + "." + a02;
                }
                File file2 = new File(str, str3);
                if (!file2.exists()) {
                    str2 = str3;
                }
                file = file2;
            }
            return y0(str2);
        } catch (Exception e10) {
            o6.a.h(e10);
            return J0();
        }
    }

    public static boolean c1() {
        return com.cv.lufick.common.helper.c.d().f().c("auto_sync");
    }

    public static void d(Context context) {
        try {
            FirebaseAnalytics.getInstance(context).b(com.cv.lufick.common.helper.c.d().f().d("analytics_setting_key", true));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static String d0(String str) {
        int i10;
        if (g1(str)) {
            i10 = str.lastIndexOf(".");
        } else {
            i10 = -1;
        }
        if (i10 > 0) {
            return str.substring(0, i10);
        }
        return str;
    }

    public static boolean d1() {
        return com.cv.lufick.common.helper.c.d().f().d("SYSTEM_DEFAULT_GALLERY", q3.a(R.bool.system_gallery_visibility_dv).booleanValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.cv.lufick.common.helper.c] */
    public static boolean e(Uri uri, Activity activity, ArrayList<Exception> arrayList) {
        InputStream openInputStream;
        boolean z10 = false;
        if (uri == null) {
            return false;
        }
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        ?? d10 = com.cv.lufick.common.helper.c.d();
        if (activity == null) {
            activity = d10;
        }
        InputStream inputStream = null;
        try {
            try {
                openInputStream = activity.getContentResolver().openInputStream(uri);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e10) {
            e = e10;
        }
        if (openInputStream != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(openInputStream, null, options);
                if (options.outWidth > 0) {
                    if (options.outHeight > 0) {
                        z10 = true;
                    }
                }
                IOUtil.b(openInputStream);
                return z10;
            } catch (Exception e11) {
                e = e11;
                inputStream = openInputStream;
                o6.a.h(e);
                arrayList.add(o6.a.l(e));
                IOUtil.b(inputStream);
                return false;
            } catch (Throwable th3) {
                th = th3;
                inputStream = openInputStream;
                IOUtil.b(inputStream);
                throw th;
            }
        }
        IOUtil.b(openInputStream);
        return false;
    }

    public static long e0(Uri uri, Activity activity) {
        AssetFileDescriptor openAssetFileDescriptor;
        try {
            if (activity != null) {
                openAssetFileDescriptor = activity.getContentResolver().openAssetFileDescriptor(uri, "r");
            } else {
                openAssetFileDescriptor = com.cv.lufick.common.helper.c.d().getContentResolver().openAssetFileDescriptor(uri, "r");
            }
            return openAssetFileDescriptor.getLength();
        } catch (Throwable th2) {
            o6.a.h(th2);
            return 0L;
        }
    }

    public static boolean e1() {
        try {
            if ((com.cv.lufick.common.helper.c.d().getResources().getConfiguration().screenLayout & 15) < 3) {
                return false;
            }
            return true;
        } catch (Exception e10) {
            o6.a.h(e10);
            return false;
        }
    }

    public static boolean f(Context context, String[] strArr) {
        return bp.b.a(context, strArr);
    }

    public static String f0(int i10) {
        return q3.e(R.string.color) + TokenAuthenticationScheme.SCHEME_DELIMITER + NumberFormat.getInstance().format(i10);
    }

    public static boolean f1(Context context) {
        if (context == null) {
            return false;
        }
        try {
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        if (!"true".equals(Settings.System.getString(context.getContentResolver(), "firebase.test.lab"))) {
            return false;
        }
        return true;
    }

    public static void g(File file) {
        File[] listFiles;
        if (file.exists() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    g(file2);
                } else {
                    file2.delete();
                }
            }
        }
    }

    public static String g0(int i10) {
        return q3.e(R.string.styles_overlay) + TokenAuthenticationScheme.SCHEME_DELIMITER + NumberFormat.getInstance().format(i10);
    }

    public static boolean g1(String str) {
        String a02 = a0(str);
        if (TextUtils.isEmpty(a02)) {
            return false;
        }
        String lowerCase = a02.toLowerCase();
        if (!lowerCase.equals(BoxRepresentation.TYPE_PDF) && !lowerCase.equals("doc") && !lowerCase.equals("docx") && !lowerCase.equals("xls") && !lowerCase.equals("xlsx") && !lowerCase.equals("ppt") && !lowerCase.equals("pptx") && !lowerCase.equals("odt") && !lowerCase.equals("txt") && !lowerCase.equals(BoxRepresentation.TYPE_JPG) && !lowerCase.equals("jpeg") && !lowerCase.equals(BoxRepresentation.TYPE_PNG) && !lowerCase.equals("webp")) {
            return false;
        }
        return true;
    }

    public static void h(Context context) {
        if (b1(context)) {
            return;
        }
        try {
            String j10 = x3.j(com.cv.lufick.common.helper.c.d());
            v("Clearing Cache Directory,cacheDirPath:" + j10);
            x1.b(new File(j10));
        } catch (Throwable unused) {
        }
    }

    public static String h0(Context context) {
        u4 H0 = H0(context);
        long h10 = H0.h("DOC_NUMBER", 0L);
        H0.n("DOC_NUMBER", 1 + h10);
        if (h10 == 0) {
            return "New Doc";
        }
        return "New Doc " + h10;
    }

    public static boolean h1(int i10, int i11) {
        if (i11 < 0 || i11 >= i10) {
            return true;
        }
        return false;
    }

    public static void i(Context context) {
        if (b1(context)) {
            return;
        }
        try {
            String w10 = x3.w(com.cv.lufick.common.helper.c.d());
            v("Clearing TEMP Cache Directory,tempPath:" + w10);
            x1.b(new File(w10));
        } catch (Throwable unused) {
        }
    }

    public static int i0(String str, int i10) {
        d l02 = l0(str);
        int i11 = l02.f13644b;
        int i12 = l02.f13643a;
        int max = Math.max(i11, i12);
        if (max > i10) {
            return (int) (Math.min(i11, i12) * (i10 / max));
        }
        return Integer.MIN_VALUE;
    }

    public static void i1() {
        synchronized (f13638n) {
            try {
                try {
                    System.loadLibrary("opencv_java3");
                } catch (Throwable unused) {
                    p9.b.a(com.cv.lufick.common.helper.c.d(), "opencv_java3");
                }
                try {
                    System.loadLibrary("native-lib");
                } catch (Throwable unused2) {
                    p9.b.a(com.cv.lufick.common.helper.c.d(), "native-lib");
                }
            }
        }
    }

    public static void j(ProgressDialog progressDialog) {
        if (progressDialog != null) {
            try {
                progressDialog.dismiss();
            } catch (Exception unused) {
            }
        }
    }

    public static Gson j0(Object obj) {
        return new com.google.gson.d().d().e(obj.getClass(), new a(obj)).b();
    }

    public static void j1(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            FirebaseAnalytics.getInstance(com.cv.lufick.common.helper.c.d()).a(str.replaceAll("\\W", "_").toUpperCase(), null);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static void k(MaterialDialog materialDialog) {
        if (materialDialog != null) {
            try {
                materialDialog.dismiss();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int k0(Context context) {
        boolean z10;
        String j10 = H0(context).j("FOLDER_GROUPING", " strftime ('%Y-%m-%d', create_date) ");
        j10.hashCode();
        switch (j10.hashCode()) {
            case -1937047627:
                if (j10.equals(" strftime ('%Y-%m-%d', create_date) ")) {
                    z10 = false;
                    break;
                }
                z10 = true;
                break;
            case -20847970:
                if (j10.equals(" strftime ('%Y', create_date) ")) {
                    z10 = true;
                    break;
                }
                z10 = true;
                break;
            case 225153905:
                if (j10.equals(" strftime ('%Y-%m', create_date) ")) {
                    z10 = true;
                    break;
                }
                z10 = true;
                break;
            default:
                z10 = true;
                break;
        }
        switch (z10) {
            case false:
                return 0;
            case true:
                return 2;
            case true:
                return 1;
            default:
                return -1;
        }
    }

    public static void k1(String str, String str2, String str3) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String upperCase = str.replaceAll("\\W", "_").toUpperCase();
            String upperCase2 = str2.replaceAll("\\W", "_").toUpperCase();
            String upperCase3 = str3.replaceAll("\\W", "_").toUpperCase();
            Bundle bundle = new Bundle();
            bundle.putString(upperCase2, upperCase3);
            FirebaseAnalytics.getInstance(com.cv.lufick.common.helper.c.d()).a(upperCase, bundle);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static void l(PdfRenderer pdfRenderer) {
        if (pdfRenderer != null) {
            try {
                pdfRenderer.close();
            } catch (Exception unused) {
            }
        }
    }

    public static d l0(String str) {
        FileInputStream fileInputStream;
        d dVar = new d(-1, -1);
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (Exception unused) {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(fileInputStream, null, options);
            d dVar2 = new d(options.outHeight, options.outWidth);
            q(fileInputStream);
            return dVar2;
        } catch (Exception unused2) {
            fileInputStream2 = fileInputStream;
            q(fileInputStream2);
            return dVar;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            q(fileInputStream2);
            throw th;
        }
    }

    public static int l1(float f10, int i10) {
        return (int) ((f10 * i10) / 25.4d);
    }

    public static void m(com.lowagie.text.i iVar) {
        if (iVar != null) {
            try {
                iVar.close();
            } catch (Exception unused) {
            }
        }
    }

    public static String m0(Context context) {
        String e10 = p3.e();
        if (!TextUtils.isEmpty(e10)) {
            return e10;
        }
        return h0(context);
    }

    static Long m1(String str) {
        try {
            return Long.valueOf(Long.parseLong(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public static void n(com.lowagie.text.pdf.z0 z0Var) {
        if (z0Var != null) {
            try {
                z0Var.close();
            } catch (Exception unused) {
            }
        }
    }

    public static InputMethodManager n0() {
        return (InputMethodManager) com.cv.lufick.common.helper.c.d().getSystemService("input_method");
    }

    public static <T> ArrayList<T> n1(ArrayList<T> arrayList) {
        try {
            LinkedHashSet linkedHashSet = new LinkedHashSet(arrayList);
            arrayList.clear();
            arrayList.addAll(linkedHashSet);
            return arrayList;
        } catch (Exception e10) {
            o6.a.h(e10);
            return arrayList;
        }
    }

    public static void o(com.lowagie.text.pdf.f3 f3Var) {
        if (f3Var != null) {
            try {
                f3Var.a();
            } catch (Exception unused) {
            }
        }
    }

    public static PDFPageOrientationEnum o0() {
        try {
            return PDFPageOrientationEnum.valueOf(G0().j("LAST_SELECTED_PDF_ORIENTATION", PDFPageOrientationEnum.PORTRAIT.name()));
        } catch (Exception e10) {
            o6.a.h(e10);
            return PDFPageOrientationEnum.PORTRAIT;
        }
    }

    public static void o1(String str) {
        try {
            ArrayList<String> g10 = com.cv.lufick.common.helper.c.d().f().g("setting_new_items_key");
            if (g10 != null && g10.contains(str)) {
                g10.remove(str);
                com.cv.lufick.common.helper.c.d().f().m("setting_new_items_key", g10);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static void p(PdfiumCore pdfiumCore, PdfDocument pdfDocument) {
        if (pdfDocument != null && pdfiumCore != null) {
            try {
                pdfiumCore.closeDocument(pdfDocument);
            } catch (Exception unused) {
            }
        }
    }

    public static UploadFormatEnum p0() {
        try {
            return UploadFormatEnum.valueOf(G0().j("LAST_SELECTED_AUTO_UPLOAD_TYPE", UploadFormatEnum.PDF.name()));
        } catch (Exception e10) {
            o6.a.h(e10);
            return UploadFormatEnum.PDF;
        }
    }

    public static void p1() {
        f13633i = null;
    }

    public static void q(Closeable closeable) {
        if (closeable != null) {
            try {
                if (closeable instanceof FileOutputStream) {
                    try {
                        ((FileOutputStream) closeable).getFD().sync();
                        ((FileOutputStream) closeable).flush();
                    } catch (Exception unused) {
                    }
                }
                closeable.close();
            } catch (Exception unused2) {
            }
        }
    }

    public static int q0() {
        return com.lufick.globalappsmodule.theme.b.f30219c;
    }

    public static Bitmap q1(String str, int i10, int i11) {
        return (Bitmap) com.bumptech.glide.b.u(com.cv.lufick.common.helper.c.d()).c().Q0(str).g(com.bumptech.glide.load.engine.i.f9681b).o0(true).q(DecodeFormat.PREFER_RGB_565).h().p().c0(i10, i11).U0(i10, i11).get();
    }

    public static int r(float f10) {
        return (int) (f10 * 10.0f);
    }

    public static String r0(String str) {
        try {
            MimeTypeMap singleton = MimeTypeMap.getSingleton();
            String substring = str.substring(str.lastIndexOf(".") + 1);
            if (TextUtils.isEmpty(substring)) {
                return "";
            }
            return singleton.getMimeTypeFromExtension(substring.toLowerCase());
        } catch (Exception unused) {
            return "";
        }
    }

    public static int[] r1(int i10, int i11, int i12, int i13) {
        if (Math.max(i10, i11) <= Math.max(i12, i13)) {
            return new int[]{i10, i11};
        }
        float f10 = i10 / i11;
        float f11 = i12;
        float f12 = i13;
        if (f11 / f12 > f10) {
            i12 = (int) (f12 * f10);
        } else {
            i13 = (int) (f11 / f10);
        }
        return new int[]{i12, i13};
    }

    public static boolean s(String str, String str2) {
        try {
            return str.toLowerCase().contains(str2.toLowerCase());
        } catch (Exception unused) {
            return false;
        }
    }

    public static String s0(String str) {
        return new File(x3.H(com.cv.lufick.common.helper.c.d()), str).getPath();
    }

    public static void s1(Bitmap bitmap, String str) {
        FileOutputStream fileOutputStream;
        Throwable th2;
        Exception e10;
        try {
            fileOutputStream = new FileOutputStream(new File(str));
            try {
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, com.cv.lufick.common.misc.i.i(), fileOutputStream);
                    fileOutputStream.flush();
                } catch (Exception e11) {
                    e10 = e11;
                    o6.a.h(e10);
                    IOUtil.b(fileOutputStream);
                    e0.T(bitmap);
                }
            } catch (Throwable th3) {
                th2 = th3;
                IOUtil.b(fileOutputStream);
                e0.T(bitmap);
                throw th2;
            }
        } catch (Exception e12) {
            fileOutputStream = null;
            e10 = e12;
        } catch (Throwable th4) {
            fileOutputStream = null;
            th2 = th4;
            IOUtil.b(fileOutputStream);
            e0.T(bitmap);
            throw th2;
        }
        IOUtil.b(fileOutputStream);
        e0.T(bitmap);
    }

    public static int t(PassportUnitEnum passportUnitEnum, float f10, int i10) {
        if (passportUnitEnum == PassportUnitEnum.MILLIMETERS) {
            return l1(f10, i10);
        }
        if (passportUnitEnum == PassportUnitEnum.INCHES) {
            return R0(f10, i10);
        }
        if (passportUnitEnum == PassportUnitEnum.CENTIMETERS) {
            return l1(r(f10), i10);
        }
        return (int) f10;
    }

    public static String t0() {
        return com.cv.lufick.common.helper.c.d().getPackageName();
    }

    public static void t1(Bitmap bitmap, String str, Bitmap.CompressFormat compressFormat) {
        FileOutputStream fileOutputStream;
        Throwable th2;
        Exception e10;
        try {
            try {
                fileOutputStream = new FileOutputStream(new File(str));
                try {
                    bitmap.compress(compressFormat, com.cv.lufick.common.misc.i.i(), fileOutputStream);
                    fileOutputStream.flush();
                } catch (Exception e11) {
                    e10 = e11;
                    o6.a.h(e10);
                    IOUtil.b(fileOutputStream);
                    e0.T(bitmap);
                }
            } catch (Throwable th3) {
                th2 = th3;
                IOUtil.b(fileOutputStream);
                e0.T(bitmap);
                throw th2;
            }
        } catch (Exception e12) {
            fileOutputStream = null;
            e10 = e12;
        } catch (Throwable th4) {
            fileOutputStream = null;
            th2 = th4;
            IOUtil.b(fileOutputStream);
            e0.T(bitmap);
            throw th2;
        }
        IOUtil.b(fileOutputStream);
        e0.T(bitmap);
    }

    public static void u(File file, File file2) {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    ml.a.a(fileInputStream2, fileOutputStream);
                    q(fileInputStream2);
                    q(fileOutputStream);
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    q(fileInputStream);
                    q(fileOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    public static b3.b u0(String str) {
        if (TextUtils.isEmpty(str)) {
            return s3.c.c();
        }
        if (new File(str).exists()) {
            return B0(new File(str));
        }
        return new s3.d(str);
    }

    public static void u1(String str, Bitmap bitmap, Bitmap.CompressFormat compressFormat) {
        FileOutputStream fileOutputStream;
        Throwable th2;
        Exception e10;
        try {
            fileOutputStream = new FileOutputStream(new File(x3.H(com.cv.lufick.common.helper.c.d()), str));
            try {
                try {
                    bitmap.compress(compressFormat, com.cv.lufick.common.misc.i.i(), fileOutputStream);
                    fileOutputStream.flush();
                } catch (Exception e11) {
                    e10 = e11;
                    e10.printStackTrace();
                    IOUtil.b(fileOutputStream);
                }
            } catch (Throwable th3) {
                th2 = th3;
                IOUtil.b(fileOutputStream);
                throw th2;
            }
        } catch (Exception e12) {
            fileOutputStream = null;
            e10 = e12;
        } catch (Throwable th4) {
            fileOutputStream = null;
            th2 = th4;
            IOUtil.b(fileOutputStream);
            throw th2;
        }
        IOUtil.b(fileOutputStream);
    }

    public static void v(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                FirebaseCrashlytics.getInstance().log(str);
                bg.h.a(str);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private static int v0() {
        try {
            return ThreadLocalRandom.current().nextInt(1, 1001);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static void v1(Context context, int i10, File file) {
        Bitmap decodeResource = BitmapFactory.decodeResource(context.getResources(), i10);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            decodeResource.compress(Bitmap.CompressFormat.JPEG, 70, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Throwable unused) {
        }
    }

    private static long w(long j10, String str) {
        com.cv.lufick.common.model.e eVar = new com.cv.lufick.common.model.e();
        eVar.B(j10);
        eVar.G(str);
        eVar.C(T());
        eVar.E(0);
        eVar.H(0L);
        CVDatabaseHandler.c2().b(eVar);
        return j10;
    }

    public static String w0(String str) {
        ViewLayout i10 = h6.a.i(com.cv.lufick.common.helper.c.d(), "HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
        if (V() == DateTimeFormatEnum.LONG) {
            if (i10 != ViewLayout.LIST_VIEW_COMPACT && i10 != ViewLayout.GRID_VIEW_COMPAT) {
                return N(str, false);
            }
            return N(str, true);
        } else if (i10 != ViewLayout.LIST_VIEW_COMPACT && i10 != ViewLayout.GRID_VIEW_COMPAT) {
            return O(str);
        } else {
            return N(str, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void w1(android.graphics.Bitmap r2, java.lang.String r3, boolean r4) {
        /*
            java.io.File r0 = new java.io.File
            r0.<init>(r3)
            r3 = 0
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L1d java.lang.Exception -> L21
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L1d java.lang.Exception -> L21
            android.graphics.Bitmap$CompressFormat r3 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Exception -> L1b java.lang.Throwable -> L30
            r0 = 97
            r2.compress(r3, r0, r1)     // Catch: java.lang.Exception -> L1b java.lang.Throwable -> L30
            r1.flush()     // Catch: java.lang.Exception -> L1b java.lang.Throwable -> L30
            com.dropbox.core.util.IOUtil.b(r1)
            if (r4 == 0) goto L2f
            goto L2c
        L1b:
            r3 = move-exception
            goto L24
        L1d:
            r0 = move-exception
            r1 = r3
            r3 = r0
            goto L31
        L21:
            r0 = move-exception
            r1 = r3
            r3 = r0
        L24:
            o6.a.h(r3)     // Catch: java.lang.Throwable -> L30
            com.dropbox.core.util.IOUtil.b(r1)
            if (r4 == 0) goto L2f
        L2c:
            com.cv.lufick.common.helper.e0.T(r2)
        L2f:
            return
        L30:
            r3 = move-exception
        L31:
            com.dropbox.core.util.IOUtil.b(r1)
            if (r4 == 0) goto L39
            com.cv.lufick.common.helper.e0.T(r2)
        L39:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.common.helper.w4.w1(android.graphics.Bitmap, java.lang.String, boolean):void");
    }

    public static void x(int i10, int i11, int i12, String str) {
        String str2;
        int i13 = i10;
        if (i13 <= 0) {
            return;
        }
        try {
            if (TextUtils.equals(str, "TXT")) {
                str2 = "dummy_test.txt";
            } else {
                str2 = "dummy_test.pdf";
            }
            File file = new File(x3.j(com.cv.lufick.common.helper.c.d()), str2);
            int i14 = 0;
            while (i14 < i13) {
                long L0 = L0();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Bucket ");
                i14++;
                sb2.append(i14);
                long w10 = w(L0, sb2.toString());
                if (i11 > 0) {
                    int i15 = 0;
                    while (i15 < i11) {
                        if (!file.exists()) {
                            if (TextUtils.equals(str, "TXT")) {
                                C(file, "Dummy Text For Testing");
                            } else {
                                z(file, i12);
                                long L02 = L0();
                                File file2 = new File(x3.o(com.cv.lufick.common.helper.c.d()), L02 + "." + str.trim().toLowerCase());
                                u(file, file2);
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append("Document_");
                                i15++;
                                sb3.append(i15);
                                sb3.append(".");
                                sb3.append(str.trim().toLowerCase());
                                p0.d(w10, new m4.a(file2, sb3.toString(), L02));
                            }
                        }
                        long L022 = L0();
                        File file22 = new File(x3.o(com.cv.lufick.common.helper.c.d()), L022 + "." + str.trim().toLowerCase());
                        u(file, file22);
                        StringBuilder sb32 = new StringBuilder();
                        sb32.append("Document_");
                        i15++;
                        sb32.append(i15);
                        sb32.append(".");
                        sb32.append(str.trim().toLowerCase());
                        p0.d(w10, new m4.a(file22, sb32.toString(), L022));
                    }
                }
                i13 = i10;
            }
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }

    public static String[] x0() {
        return new String[]{"|", "\\", MsalUtils.QUERY_STRING_SYMBOL, "*", "<", "\"", ":", ">", "/", "\""};
    }

    public static void y(int i10, int i11, int i12) {
        if (i10 <= 0) {
            return;
        }
        try {
            File file = new File(x3.j(com.cv.lufick.common.helper.c.d()), "dummy_test.jpg");
            int i13 = 0;
            while (i13 < i10) {
                long L0 = L0();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Bucket ");
                i13++;
                sb2.append(i13);
                long w10 = w(L0, sb2.toString());
                if (i12 > 0 && i11 > 0) {
                    for (int i14 = 0; i14 < i11; i14++) {
                        com.cv.lufick.common.model.q h10 = j.h(0L, w10, 0, "");
                        if (!file.exists()) {
                            v1(com.cv.lufick.common.helper.c.d(), R.drawable.doc_scanner_icon, file);
                        }
                        for (int i15 = 0; i15 < i12; i15++) {
                            long A = h10.A();
                            long L02 = L0();
                            j.c(file, A, L02);
                            j.d(file, A, L02);
                            j.i(CaptureTypeMenuEnum.DOCUMENT.name(), A, L02, 1);
                        }
                    }
                }
            }
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable unused) {
        }
    }

    public static String y0(String str) {
        if (TextUtils.isEmpty(str)) {
            return String.valueOf(L0());
        }
        for (String str2 : x0()) {
            str = str.replace(str2, CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR);
        }
        return str.trim();
    }

    public static void y1(Activity activity) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", activity.getString(R.string.scanner_tip) + "\n\nhttps://play.google.com/store/apps/details?id=" + activity.getPackageName());
        activity.startActivity(Intent.createChooser(intent, activity.getString(R.string.share_with_friends)));
    }

    public static void z(File file, int i10) {
        try {
            com.lowagie.text.i iVar = new com.lowagie.text.i(PageSize.A4);
            com.lowagie.text.pdf.q3.X(iVar, new FileOutputStream(file));
            iVar.b();
            for (int i11 = 1; i11 <= i10; i11++) {
                iVar.f(new com.lowagie.text.c0(TokenAuthenticationScheme.SCHEME_DELIMITER));
                if (i11 < 5) {
                    iVar.d();
                }
            }
            iVar.close();
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }

    public static int z0() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Q0().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static androidx.appcompat.app.c z1(Activity activity, String str) {
        return A1(activity, null, str);
    }

    public static void x1(Window window, int i10) {
    }
}
