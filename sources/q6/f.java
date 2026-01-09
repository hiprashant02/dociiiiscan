package q6;

import android.util.Base64;
import com.cv.lufick.common.helper.w4;
import com.google.android.gms.measurement.AppMeasurement;
/* compiled from: SE.java */
/* loaded from: classes2.dex */
public class f {
    public static void a() {
        try {
            if (!w4.s(c(), com.cv.lufick.common.helper.c.d().getPackageName())) {
                try {
                    Class.forName("dalvik.system.VMDebug").getMethod(AppMeasurement.CRASH_ORIGIN, new Class[0]).invoke(null, new Object[0]);
                } catch (Exception unused) {
                }
                System.exit(0);
            }
        } catch (Throwable unused2) {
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

    public static String c() {
        return b("Y29tLmN2LmRvY3NjYW5uZXI=");
    }
}
