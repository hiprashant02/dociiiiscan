package v3;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.tU.Ry.jOT;
import java.io.File;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static Context f53862a = null;

    /* renamed from: b  reason: collision with root package name */
    private static String f53863b = null;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f53864c = false;

    /* renamed from: d  reason: collision with root package name */
    private static jOT f53865d = null;

    /* renamed from: e  reason: collision with root package name */
    private static int f53866e = 1;

    /* renamed from: f  reason: collision with root package name */
    public static boolean f53867f = false;

    public static int a() {
        return f53866e;
    }

    public static jOT b() {
        if (f53865d == null) {
            jOT.Ry ry = new jOT.Ry("v_config");
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            f53865d = ry.Ry(10000L, timeUnit).tU(10000L, timeUnit).zJ(10000L, timeUnit).Ry();
        }
        return f53865d;
    }

    public static boolean c() {
        return f53867f;
    }

    public static Context d() {
        return f53862a;
    }

    public static void e(int i10) {
        f53866e = i10;
    }

    public static void f(Context context, String str) {
        f53862a = context;
        f53863b = str;
    }

    public static void g(jOT jot) {
        f53865d = jot;
    }

    public static void h(boolean z10) {
        f53864c = z10;
    }

    public static String i() {
        if (TextUtils.isEmpty(f53863b)) {
            try {
                File file = new File(d().getFilesDir(), "ttad_dir");
                if (!file.exists()) {
                    file.mkdirs();
                }
                f53863b = file.getAbsolutePath();
            } catch (Throwable unused) {
            }
        }
        return f53863b;
    }

    public static boolean j() {
        return f53864c;
    }
}
