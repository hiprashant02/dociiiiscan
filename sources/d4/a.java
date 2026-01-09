package d4;

import a4.b;
import com.ironsource.t;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static b f41317a = null;

    /* renamed from: b  reason: collision with root package name */
    public static int f41318b = 10;

    /* renamed from: c  reason: collision with root package name */
    public static int f41319c = 10;

    /* renamed from: d  reason: collision with root package name */
    public static int f41320d = 10;

    /* renamed from: e  reason: collision with root package name */
    public static int f41321e = 10;

    public static int a() {
        return f41320d;
    }

    public static int b() {
        return f41321e;
    }

    public static void c() {
        b bVar = f41317a;
        if (bVar != null) {
            bVar.LbE();
        }
    }

    public static void d(b bVar) {
        f41317a = bVar;
    }

    public static void e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            f41318b = jSONObject.optInt("splash", 10);
            f41319c = jSONObject.optInt(t.f27677j, 10);
            f41320d = jSONObject.optInt("brand", 10);
            int optInt = jSONObject.optInt("other", 10);
            f41321e = optInt;
            if (f41318b < 0) {
                f41318b = 10;
            }
            if (f41319c < 0) {
                f41319c = 10;
            }
            if (f41320d < 0) {
                f41320d = 10;
            }
            if (optInt < 0) {
                f41321e = 10;
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    public static int f() {
        return f41318b;
    }

    public static int g() {
        return f41319c;
    }
}
