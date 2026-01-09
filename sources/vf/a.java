package vf;

import android.content.Context;
import bg.i;
/* compiled from: GlobalAppConfig.java */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: c  reason: collision with root package name */
    private static a f53903c;

    /* renamed from: a  reason: collision with root package name */
    private Context f53904a;

    /* renamed from: b  reason: collision with root package name */
    private i f53905b;

    public static Context a() {
        return b().f53904a;
    }

    public static a b() {
        if (f53903c == null) {
            f53903c = new a();
        }
        return f53903c;
    }

    public static i c() {
        if (b().f53905b == null) {
            b().f53905b = new i(a());
        }
        return b().f53905b;
    }

    public static String e(int i10) {
        return a().getString(i10);
    }

    public void d(Context context) {
        this.f53904a = context;
    }
}
