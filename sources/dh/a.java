package dh;

import android.content.Context;
import android.util.Log;
import eh.i;
import java.util.HashMap;
/* compiled from: Iconics.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final String f41463a = "a";

    /* renamed from: b  reason: collision with root package name */
    private static boolean f41464b = false;

    /* renamed from: c  reason: collision with root package name */
    private static final HashMap<String, hh.b> f41465c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private static final HashMap<String, Class<? extends i>> f41466d = new HashMap<>();

    public static hh.b a(Context context, String str) {
        c(context);
        return f41465c.get(str);
    }

    public static i b(Context context, String str) {
        c(context);
        Class<? extends i> cls = f41466d.get(str);
        if (cls != null) {
            try {
                return cls.newInstance();
            } catch (IllegalAccessException e10) {
                String str2 = f41463a;
                Log.d(str2, "Can't create processor for animation tag " + str, e10);
                return null;
            } catch (InstantiationException e11) {
                String str3 = f41463a;
                Log.d(str3, "Can't create processor for animation tag " + str, e11);
                return null;
            }
        }
        return null;
    }

    public static void c(Context context) {
        String[] a10;
        String[] c10;
        if (!f41464b) {
            for (String str : ih.a.a(context)) {
                try {
                    hh.b bVar = (hh.b) Class.forName(str).newInstance();
                    e(bVar);
                    f41465c.put(bVar.b(), bVar);
                } catch (Exception unused) {
                    Log.e(f41463a, "Can't init: " + str);
                }
            }
            for (String str2 : ih.a.c(context)) {
                try {
                    d((i) Class.forName(str2).newInstance());
                } catch (Exception unused2) {
                    Log.e(f41463a, "Can't init: " + str2);
                }
            }
            f41464b = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void d(i iVar) {
        f41466d.put(iVar.b(), iVar.getClass());
    }

    private static void e(hh.b bVar) {
        if (bVar.b().length() == 3) {
            return;
        }
        throw new IllegalArgumentException("The mapping prefix of a font must be three characters long.");
    }
}
