package vf;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Parcelable;
import android.text.format.DateFormat;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.box.androidsdk.content.models.BoxEvent;
import com.lufick.globalappsmodule.R$string;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
/* compiled from: GlobalHelper.java */
/* loaded from: classes4.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static String f53906a;

    public static int a(int i10) {
        return ((i10 % 360) + 360) % 360;
    }

    public static void b(MaterialDialog materialDialog) {
        if (materialDialog != null) {
            try {
                materialDialog.dismiss();
            } catch (Exception unused) {
            }
        }
    }

    public static boolean c(String str, String str2) {
        try {
            return str.equalsIgnoreCase(str2);
        } catch (Exception unused) {
            return false;
        }
    }

    public static int[] d() {
        return new int[]{86, 127, 112, 115, 109, 117, 74, 78};
    }

    public static Activity e(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    public static String f() {
        try {
            if (f53906a == null) {
                String f10 = a.c().f("PREF_APP_SCOPE_UNIQUE_ID", null);
                f53906a = f10;
                if (f10 == null) {
                    f53906a = UUID.randomUUID().toString();
                    a.c().h("PREF_APP_SCOPE_UNIQUE_ID", f53906a);
                }
            }
            return f53906a;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String g() {
        try {
            String format = new SimpleDateFormat("HH.mm.ss", Locale.getDefault()).format(new Date());
            return (DateFormat.getLongDateFormat(a.a()).format(new Date()) + TokenAuthenticationScheme.SCHEME_DELIMITER + format).replace(":", ".");
        } catch (Exception e10) {
            b.a(e10);
            return "";
        }
    }

    public static HashMap<String, String> h() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("in1", "hed_input:0");
        hashMap.put("in2", "is_training:0");
        hashMap.put("out", "hed/dsn_fuse/conv2d/BiasAdd:0");
        hashMap.put(BoxEvent.FIELD_SOURCE, "signature_fonts/Historia2.ttf");
        return hashMap;
    }

    public static Parcelable i(RecyclerView recyclerView) {
        if (recyclerView != null && recyclerView.getLayoutManager() != null) {
            try {
                return recyclerView.getLayoutManager().l1();
            } catch (Exception e10) {
                b.a(e10);
            }
        }
        return null;
    }

    public static boolean j() {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) a.a().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                if (activeNetworkInfo.isConnected()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e10) {
            b.a(e10);
            return true;
        }
    }

    public static void k(String str) {
        if (!new File(str).exists()) {
            new File(str).mkdirs();
        }
    }

    public static void l(RecyclerView recyclerView, Parcelable parcelable) {
        if (recyclerView != null && recyclerView.getLayoutManager() != null) {
            try {
                recyclerView.getLayoutManager().k1(parcelable);
            } catch (Exception e10) {
                b.a(e10);
            }
        }
    }

    public static void m(View view, int[] iArr) {
        if (view != null && iArr != null) {
            try {
                if (iArr.length == 4 && (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    marginLayoutParams.setMargins(bg.f.b(iArr[0]), bg.f.b(iArr[1]), bg.f.b(iArr[2]), bg.f.b(iArr[3]));
                    view.setLayoutParams(marginLayoutParams);
                }
            } catch (Exception unused) {
            }
        }
    }

    public static MaterialDialog n(Activity activity) {
        try {
            return new MaterialDialog.e(activity).k(R$string.loading).N(true, 0).f(false).P();
        } catch (Exception unused) {
            return null;
        }
    }
}
