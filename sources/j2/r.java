package j2;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
/* compiled from: PackageManagerHelper.java */
/* loaded from: classes.dex */
public class r {

    /* renamed from: a  reason: collision with root package name */
    private static final String f46906a = androidx.work.n.i("PackageManagerHelper");

    private static int a(Context context, String str) {
        return context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, str));
    }

    private static boolean b(int i10, boolean z10) {
        if (i10 == 0) {
            return z10;
        }
        if (i10 == 1) {
            return true;
        }
        return false;
    }

    public static void c(Context context, Class<?> cls, boolean z10) {
        int i10;
        String str;
        String str2 = "enabled";
        try {
            if (z10 == b(a(context, cls.getName()), false)) {
                androidx.work.n.e().a(f46906a, "Skipping component enablement for " + cls.getName());
                return;
            }
            PackageManager packageManager = context.getPackageManager();
            ComponentName componentName = new ComponentName(context, cls.getName());
            if (z10) {
                i10 = 1;
            } else {
                i10 = 2;
            }
            packageManager.setComponentEnabledSetting(componentName, i10, 1);
            androidx.work.n e10 = androidx.work.n.e();
            String str3 = f46906a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cls.getName());
            sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
            if (z10) {
                str = "enabled";
            } else {
                str = "disabled";
            }
            sb2.append(str);
            e10.a(str3, sb2.toString());
        } catch (Exception e11) {
            androidx.work.n e12 = androidx.work.n.e();
            String str4 = f46906a;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(cls.getName());
            sb3.append("could not be ");
            if (!z10) {
                str2 = "disabled";
            }
            sb3.append(str2);
            e12.b(str4, sb3.toString(), e11);
        }
    }
}
