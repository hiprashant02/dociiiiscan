package w2;

import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Locale;
import java.util.Map;
/* compiled from: BoxLogger.java */
/* loaded from: classes.dex */
public class c implements e {
    @Override // w2.e
    public void a(String str, String str2) {
        if (f()) {
            Log.e(str, str2);
        }
    }

    @Override // w2.e
    public void b(String str, Throwable th2) {
        if (f() && th2 != null) {
            StringWriter stringWriter = new StringWriter();
            th2.printStackTrace(new PrintWriter(stringWriter));
            Log.e(str, stringWriter.toString());
        }
    }

    @Override // w2.e
    public void c(String str, String str2, Throwable th2) {
        if (f()) {
            Log.e("NON_FATAL" + str, str2, th2);
        }
    }

    @Override // w2.e
    public void d(String str, String str2, Map<String, String> map) {
        if (f() && map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                Log.i(str, String.format(Locale.ENGLISH, "%s:  %s:%s", str2, entry.getKey(), entry.getValue()));
            }
        }
    }

    @Override // w2.e
    public void e(String str, String str2) {
        if (f()) {
            Log.i(str, str2);
        }
    }

    public boolean f() {
        if (com.box.androidsdk.content.f.f9374a && com.box.androidsdk.content.f.f9375b) {
            return true;
        }
        return false;
    }

    @Override // w2.e
    public void e(String str, String str2, Throwable th2) {
        if (f()) {
            Log.e(str, str2, th2);
        }
    }
}
