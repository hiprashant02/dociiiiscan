package q6;

import android.util.Base64;
import com.cv.lufick.common.helper.w4;
import com.google.android.gms.measurement.AppMeasurement;
/* compiled from: S.java */
/* loaded from: classes2.dex */
public class e {
    public static void a() {
        if (!w4.s(d(), com.cv.lufick.common.helper.c.d().getPackageName())) {
            try {
                Class.forName("dalvik.system.VMDebug").getMethod(AppMeasurement.CRASH_ORIGIN, new Class[0]).invoke(null, new Object[0]);
            } catch (Exception unused) {
            }
            System.exit(0);
        }
    }

    public static String b(String str) {
        try {
            return new String(Base64.decode(str, 2), "UTF-8");
        } catch (Exception e10) {
            o6.a.h(e10);
            return null;
        }
    }

    public static void c() {
        if (!w4.s(d(), com.cv.lufick.common.helper.c.d().getPackageName())) {
            System.exit(0);
        }
    }

    public static String d() {
        return b("Y29tLmN2LmRvY3NjYW5uZXI=");
    }
}
