package com.cv.lufick.common.helper;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.SuccessActivity;
import com.cv.docscanner.model.SuccessInfoModel;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
/* compiled from: ShareHelper.java */
/* loaded from: classes2.dex */
public class o4 {

    /* renamed from: a  reason: collision with root package name */
    public static SuccessInfoModel f13554a;

    private static ArrayList<Uri> c(Context context, ArrayList<File> arrayList, Intent intent) {
        ArrayList<Uri> arrayList2 = new ArrayList<>();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (arrayList.get(i10).getPath() != null) {
                Uri f10 = FileProvider.f(context, context.getApplicationContext().getPackageName() + ".provider", arrayList.get(i10));
                w4.M(context, intent, f10);
                arrayList2.add(f10);
            }
        }
        return arrayList2;
    }

    public static String d(ArrayList<File> arrayList) {
        String str;
        String e10;
        try {
            if (arrayList.size() == 1) {
                str = arrayList.get(0).getName();
            } else {
                int size = arrayList.size() - 1;
                if (size == 1) {
                    e10 = q3.e(R.string.document);
                } else {
                    e10 = q3.e(R.string.and_other_documents);
                }
                String a02 = w4.a0(arrayList.get(0).getName());
                str = w4.d0(arrayList.get(0).getName()) + TokenAuthenticationScheme.SCHEME_DELIMITER + q3.e(R.string.and_other) + TokenAuthenticationScheme.SCHEME_DELIMITER + size + TokenAuthenticationScheme.SCHEME_DELIMITER + e10 + "." + a02;
            }
        } catch (Exception e11) {
            o6.a.h(e11);
            str = null;
        }
        return t(str);
    }

    public static boolean e(Activity activity) {
        try {
            activity.getPackageManager().getPackageInfo("com.google.android.apps.docs", 1);
            return true;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object f(List list, Activity activity, Intent intent, ArrayList arrayList) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (((File) list.get(i10)).getPath() != null) {
                Uri f10 = FileProvider.f(activity, activity.getApplicationContext().getPackageName() + ".provider", (File) list.get(i10));
                w4.M(activity, intent, f10);
                arrayList.add(f10);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object g(k3 k3Var, ArrayList arrayList, Intent intent, Activity activity, SuccessInfoModel successInfoModel, List list, m2.e eVar) {
        k3Var.e();
        if (!eVar.m()) {
            if (arrayList.size() == 1) {
                intent.setAction("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.STREAM", (Uri) arrayList.get(0));
            } else {
                intent.setAction("android.intent.action.SEND_MULTIPLE");
                intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
            }
            try {
                activity.startActivity(Intent.createChooser(intent, activity.getString(R.string.share_via)));
                successInfoModel.setFilesCount(list.size());
                successInfoModel.setTotalSize(e0.H(list));
                successInfoModel.snapCurrentTime();
                f13554a = successInfoModel;
                return null;
            } catch (ActivityNotFoundException unused) {
                Toast.makeText(activity, activity.getString(R.string.activity_not_found), 0).show();
                return null;
            } catch (Exception e10) {
                Toast.makeText(activity, o6.a.h(e10), 0).show();
                return null;
            }
        }
        o6.a.h(eVar.i());
        Toast.makeText(activity, q3.e(R.string.unable_to_process_request), 0).show();
        return null;
    }

    public static void h(Activity activity, ArrayList<File> arrayList, String[] strArr, SuccessInfoModel successInfoModel) {
        try {
        } catch (Exception e10) {
            Toast.makeText(activity, o6.a.h(e10), 0).show();
        }
        if (arrayList.size() == 0 && strArr.length <= 0) {
            return;
        }
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse("mailto:"));
        Intent intent2 = new Intent();
        String d10 = d(arrayList);
        intent2.putExtra("android.intent.extra.SUBJECT", d10);
        intent2.putExtra("android.intent.extra.EMAIL", strArr);
        intent2.setSelector(intent);
        ArrayList<Uri> c10 = c(activity, arrayList, intent2);
        if (arrayList.size() > 1) {
            intent2.setAction("android.intent.action.SEND_MULTIPLE");
            intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", c10);
        } else {
            intent2.setAction("android.intent.action.SEND");
            intent2.putExtra("android.intent.extra.STREAM", c10.get(0));
        }
        successInfoModel.setFilesCount(arrayList.size());
        successInfoModel.setFileName(d10);
        successInfoModel.setTotalSize(e0.H(arrayList));
        activity.startActivityForResult(intent2, 10234);
        successInfoModel.snapCurrentTime();
        f13554a = successInfoModel;
        w4.j1("Send To Me");
    }

    public static void i(String str, Context context) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            Uri f10 = FileProvider.f(context, context.getApplicationContext().getPackageName() + ".provider", new File(str));
            w4.M(context, intent, f10);
            intent.setDataAndType(f10, "application/pdf");
            intent.putExtra("DOC_SCANNER_INTENT_FLAG", true);
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(context, q3.e(R.string.activity_not_found), 0).show();
        } catch (Exception e10) {
            Toast.makeText(context, o6.a.h(e10), 0).show();
        }
    }

    public static void j(String str, Context context) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            Uri f10 = FileProvider.f(context, context.getApplicationContext().getPackageName() + ".provider", new File(str));
            w4.M(context, intent, f10);
            intent.setDataAndType(f10, w4.r0(str));
            intent.putExtra("DOC_SCANNER_INTENT_FLAG", true);
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(context, q3.e(R.string.activity_not_found), 0).show();
        } catch (Exception e10) {
            Toast.makeText(context, o6.a.h(e10), 0).show();
        }
    }

    public static void k(Activity activity) {
        SuccessInfoModel successInfoModel = f13554a;
        if (successInfoModel == null) {
            return;
        }
        if (!successInfoModel.hasValidTimeAfterReturn()) {
            f13554a = null;
        } else {
            l(activity, f13554a);
        }
    }

    public static void l(Activity activity, SuccessInfoModel successInfoModel) {
        if (successInfoModel == null) {
            return;
        }
        Intent intent = new Intent(activity, SuccessActivity.class);
        intent.putExtra("success_msg_key", successInfoModel);
        activity.startActivity(intent);
        f13554a = null;
    }

    public static void m(Activity activity, ArrayList<File> arrayList, String str, SuccessInfoModel successInfoModel) {
        try {
            if (arrayList.size() == 0) {
                return;
            }
            Intent intent = androidx.core.app.d1.b(activity).d(str).c().setPackage("com.google.android.apps.docs");
            ArrayList<Uri> c10 = c(activity, arrayList, intent);
            if (arrayList.size() > 1) {
                intent.setAction("android.intent.action.SEND_MULTIPLE");
                intent.putParcelableArrayListExtra("android.intent.extra.STREAM", c10);
            } else {
                intent.setAction("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.STREAM", c10.get(0));
            }
            activity.startActivity(intent);
            successInfoModel.setFilesCount(arrayList.size());
            successInfoModel.setTotalSize(e0.H(arrayList));
            successInfoModel.snapCurrentTime();
            f13554a = successInfoModel;
        } catch (Exception e10) {
            Toast.makeText(activity, o6.a.h(e10), 0).show();
        }
    }

    public static void n(ArrayList<File> arrayList, Context context, SuccessInfoModel successInfoModel) {
        if (arrayList != null && arrayList.size() != 0) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.SUBJECT", d(arrayList));
            String r02 = w4.r0(arrayList.get(0).getPath());
            if (TextUtils.isEmpty(r02)) {
                intent.setType("*/*");
            } else {
                intent.setType(r02);
            }
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                if (arrayList.get(i10).getPath() != null) {
                    Uri f10 = FileProvider.f(context, context.getApplicationContext().getPackageName() + ".provider", arrayList.get(i10));
                    w4.M(context, intent, f10);
                    arrayList2.add(f10);
                }
            }
            if (arrayList.size() > 1) {
                intent.setAction("android.intent.action.SEND_MULTIPLE");
                intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList2);
            } else {
                intent.setAction("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.STREAM", (Uri) arrayList2.get(0));
            }
            try {
                context.startActivity(Intent.createChooser(intent, context.getString(R.string.share_via)));
                successInfoModel.setFilesCount(arrayList.size());
                successInfoModel.setTotalSize(e0.H(arrayList));
                successInfoModel.snapCurrentTime();
                f13554a = successInfoModel;
                return;
            } catch (ActivityNotFoundException unused) {
                Toast.makeText(context, context.getString(R.string.activity_not_found), 0).show();
                return;
            } catch (Exception e10) {
                Toast.makeText(context, o6.a.h(e10), 0).show();
                return;
            }
        }
        Toast.makeText(context, (int) R.string.doc_not_found, 0).show();
    }

    public static void o(Activity activity, List<File> list, String str, SuccessInfoModel successInfoModel) {
        p(activity, list, str, successInfoModel, true);
    }

    public static void p(final Activity activity, final List<File> list, String str, final SuccessInfoModel successInfoModel, boolean z10) {
        if (list != null && list.size() != 0) {
            successInfoModel.setThumbFile(list.get(0).getPath());
            final Intent intent = new Intent();
            intent.putExtra("android.intent.extra.SUBJECT", t(str));
            intent.setType("image/jpeg");
            intent.putExtra("DOC_SCANNER_INTENT_FLAG", true);
            final ArrayList arrayList = new ArrayList();
            final k3 k3Var = new k3(activity);
            if (z10) {
                k3Var.j();
            }
            m2.e.d(new Callable() { // from class: com.cv.lufick.common.helper.m4
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Object f10;
                    f10 = o4.f(list, activity, intent, arrayList);
                    return f10;
                }
            }).g(new m2.d() { // from class: com.cv.lufick.common.helper.n4
                @Override // m2.d
                public final Object a(m2.e eVar) {
                    Object g10;
                    g10 = o4.g(k3.this, arrayList, intent, activity, successInfoModel, list, eVar);
                    return g10;
                }
            }, m2.e.f48664k);
            return;
        }
        Toast.makeText(activity, (int) R.string.doc_not_found, 0).show();
    }

    public static void q(File file, Activity activity) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("application/json");
        Uri f10 = FileProvider.f(activity, activity.getApplicationContext().getPackageName() + ".provider", file);
        w4.M(activity, intent, f10);
        intent.putExtra("android.intent.extra.STREAM", f10);
        intent.putExtra("DOC_SCANNER_INTENT_FLAG", true);
        intent.putExtra("android.intent.extra.SUBJECT", t(file.getName()));
        try {
            activity.startActivity(Intent.createChooser(intent, q3.e(R.string.share_via)));
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(activity, activity.getString(R.string.activity_not_found), 0).show();
        } catch (Exception e10) {
            Toast.makeText(activity, o6.a.h(e10), 0).show();
        }
    }

    public static void r(String str, Context context, String str2) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("application/pdf");
        Uri f10 = FileProvider.f(context, context.getApplicationContext().getPackageName() + ".provider", new File(str));
        w4.M(context, intent, f10);
        intent.putExtra("android.intent.extra.STREAM", f10);
        intent.putExtra("DOC_SCANNER_INTENT_FLAG", true);
        intent.putExtra("android.intent.extra.SUBJECT", t(str2));
        try {
            context.startActivity(Intent.createChooser(intent, q3.e(R.string.share_via)));
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(context, context.getString(R.string.activity_not_found), 0).show();
        } catch (Exception e10) {
            Toast.makeText(context, o6.a.h(e10), 0).show();
        }
    }

    public static void s(ArrayList<File> arrayList, Context context, String str, SuccessInfoModel successInfoModel) {
        if (arrayList != null && arrayList.size() != 0) {
            Intent intent = new Intent("android.intent.action.SEND");
            if (!TextUtils.isEmpty(str)) {
                intent.putExtra("android.intent.extra.SUBJECT", str);
            }
            intent.setType("application/zip");
            ArrayList<Uri> c10 = c(context, arrayList, intent);
            if (arrayList.size() > 1) {
                intent.setAction("android.intent.action.SEND_MULTIPLE");
                intent.putParcelableArrayListExtra("android.intent.extra.STREAM", c10);
            } else {
                intent.setAction("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.STREAM", c10.get(0));
            }
            try {
                context.startActivity(Intent.createChooser(intent, context.getString(R.string.share_via)));
                successInfoModel.setFilesCount(arrayList.size());
                successInfoModel.setTotalSize(e0.H(arrayList));
                successInfoModel.snapCurrentTime();
                f13554a = successInfoModel;
                return;
            } catch (ActivityNotFoundException unused) {
                Toast.makeText(context, context.getString(R.string.activity_not_found), 0).show();
                return;
            } catch (Exception e10) {
                Toast.makeText(context, o6.a.h(e10), 0).show();
                return;
            }
        }
        Toast.makeText(context, (int) R.string.doc_not_found, 0).show();
    }

    public static String t(String str) {
        if (TextUtils.isEmpty(str)) {
            return q3.e(R.string.doc_scanner);
        }
        return str;
    }
}
