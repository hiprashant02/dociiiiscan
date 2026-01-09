package com.cv.lufick.common.helper;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.widget.Toast;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.model.SuccessInfoModel;
import com.cv.lufick.common.exceptions.DSException;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import g5.b8;
import g5.j8;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
/* compiled from: SaveToGalleryHelper.java */
/* loaded from: classes2.dex */
public class w3 {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f13624a = new Object();

    public static void e(File file, String str, String str2, Context context) {
        String g10;
        if (TextUtils.isEmpty(str2)) {
            g10 = w4.J0();
        } else {
            if (!TextUtils.isEmpty(str)) {
                str2 = str + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + str2 + "(" + w4.L0() + ")";
            }
            g10 = g(str2, file);
        }
        p(context, file, w4.y0(g10), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(final ArrayList<com.cv.lufick.common.model.p> arrayList, final String str, final Activity activity) {
        final MaterialDialog B1 = w4.B1(activity);
        m2.e.d(new Callable() { // from class: com.cv.lufick.common.helper.u3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object k10;
                k10 = w3.k(arrayList, str, activity);
                return k10;
            }
        }).g(new m2.d() { // from class: com.cv.lufick.common.helper.v3
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object l10;
                l10 = w3.l(MaterialDialog.this, arrayList, activity, eVar);
                return l10;
            }
        }, m2.e.f48664k);
    }

    public static String g(String str, File file) {
        try {
            String a02 = w4.a0(file.getName());
            return str + "." + a02;
        } catch (Exception e10) {
            o6.a.h(e10);
            return str;
        }
    }

    private static void h(final ArrayList<com.cv.lufick.common.model.p> arrayList) {
        m2.e.d(new Callable() { // from class: com.cv.lufick.common.helper.s3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object m10;
                m10 = w3.m(arrayList);
                return m10;
            }
        });
    }

    public static void i(ArrayList<com.cv.lufick.common.model.p> arrayList, Activity activity) {
        if (!j()) {
            return;
        }
        if (j8.m()) {
            if (bp.b.a(activity, "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE")) {
                h(arrayList);
                return;
            }
            return;
        }
        h(arrayList);
    }

    public static boolean j() {
        return c.d().f().d("AUTO_ADD_GALLERY_SAVE", q3.a(R.bool.auto_save_to_gallery_visibility_dv).booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object k(ArrayList arrayList, String str, Activity activity) {
        String i10 = x3.i(c.d());
        File P = com.cv.lufick.common.model.p.P(i10);
        File f10 = com.cv.lufick.common.model.p.f(i10);
        Iterator it2 = arrayList.iterator();
        int i11 = 1;
        while (it2.hasNext()) {
            com.cv.lufick.common.model.p pVar = (com.cv.lufick.common.model.p) it2.next();
            e(pVar.R(P, f10), str, pVar.n(String.valueOf(i11)), activity);
            i11++;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object l(MaterialDialog materialDialog, ArrayList arrayList, Activity activity, m2.e eVar) {
        w4.k(materialDialog);
        if (!eVar.m() && arrayList.size() > 0) {
            SuccessInfoModel successInfoModel = new SuccessInfoModel(q3.e(R.string.saved_successfully));
            successInfoModel.setFileName(arrayList.size() + " Image Files");
            successInfoModel.setThumbFile(((com.cv.lufick.common.model.p) arrayList.get(0)).Q().getPath());
            successInfoModel.setFilesCount(arrayList.size());
            successInfoModel.setTotalSize(e0.I(arrayList));
            successInfoModel.setFilesLocationUrl(x3.C().getPath());
            o4.l(activity, successInfoModel);
            return null;
        }
        Toast.makeText(activity, o6.a.h(eVar.i()), 1).show();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object m(ArrayList arrayList) {
        try {
            synchronized (f13624a) {
                r2.j("Auto Save Image To Gallery Started, Size:" + arrayList.size(), 3);
                String i10 = x3.i(c.d());
                File P = com.cv.lufick.common.model.p.P(i10);
                File f10 = com.cv.lufick.common.model.p.f(i10);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    File R = ((com.cv.lufick.common.model.p) it2.next()).R(P, f10);
                    if (R.exists()) {
                        p(c.d(), R, w4.J0(), true);
                    }
                }
                r2.j("Auto Save Image To Gallery Completed, Size:" + arrayList.size(), 3);
            }
            return null;
        } catch (Exception e10) {
            o6.a.h(e10);
            return null;
        }
    }

    public static void o(final ArrayList<com.cv.lufick.common.model.p> arrayList, final String str, final Activity activity) {
        if (g5.h3.g(activity) == null) {
            return;
        }
        if (j8.m()) {
            g5.h3.g(activity).f(new b8() { // from class: com.cv.lufick.common.helper.t3
                @Override // g5.b8
                public final void a() {
                    w3.f(arrayList, str, activity);
                }
            });
        } else {
            f(arrayList, str, activity);
        }
    }

    private static void p(Context context, File file, String str, boolean z10) {
        Uri uri;
        OutputStream outputStream;
        File C;
        FileInputStream fileInputStream = null;
        if (j8.m()) {
            if (z10) {
                C = x3.f();
            } else {
                C = x3.C();
            }
            File file2 = new File(C, w4.y0(str));
            if (file != null && file.exists()) {
                w4.u(file, file2);
                q(context, file2);
                return;
            }
            throw DSException.g(null);
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", w4.r0(str));
        contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + File.separator + "DocScanner");
        contentValues.put("date_added", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        if (Build.VERSION.SDK_INT >= 29) {
            uri = MediaStore.Images.Media.getContentUri("external_primary");
        } else {
            uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        }
        Uri insert = context.getContentResolver().insert(uri, contentValues);
        if (insert != null) {
            try {
                outputStream = context.getContentResolver().openOutputStream(insert);
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(file);
                    try {
                        ml.a.a(fileInputStream2, outputStream);
                        w4.q(fileInputStream2);
                        w4.q(outputStream);
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStream2;
                        w4.q(fileInputStream);
                        w4.q(outputStream);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                outputStream = null;
            }
        } else {
            throw new DSException("Unable to create file in gallery", true);
        }
    }

    private static void q(Context context, File file) {
        try {
            Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            intent.setData(Uri.fromFile(file));
            context.sendBroadcast(intent);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }
}
