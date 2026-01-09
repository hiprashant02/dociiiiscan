package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import com.google.android.gms.common.util.BiConsumer;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONException;
/* compiled from: ConfigGetParameterHandler.java */
/* loaded from: classes2.dex */
public class n {

    /* renamed from: e */
    public static final Charset f19779e = Charset.forName("UTF-8");

    /* renamed from: f */
    static final Pattern f19780f = Pattern.compile("^(1|true|t|yes|y|on)$", 2);

    /* renamed from: g */
    static final Pattern f19781g = Pattern.compile("^(0|false|f|no|n|off|)$", 2);

    /* renamed from: a */
    private final Set<BiConsumer<String, g>> f19782a = new HashSet();

    /* renamed from: b */
    private final Executor f19783b;

    /* renamed from: c */
    private final f f19784c;

    /* renamed from: d */
    private final f f19785d;

    public n(Executor executor, f fVar, f fVar2) {
        this.f19783b = executor;
        this.f19784c = fVar;
        this.f19785d = fVar2;
    }

    private void c(String str, g gVar) {
        if (gVar == null) {
            return;
        }
        synchronized (this.f19782a) {
            for (BiConsumer<String, g> biConsumer : this.f19782a) {
                this.f19783b.execute(new m(biConsumer, str, gVar));
            }
        }
    }

    private static g e(f fVar) {
        return fVar.f();
    }

    private static String g(f fVar, String str) {
        g e10 = e(fVar);
        if (e10 == null) {
            return null;
        }
        try {
            return e10.f().getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    private static void i(String str, String str2) {
        Log.w("FirebaseRemoteConfig", String.format("No value of type '%s' exists for parameter key '%s'.", str2, str));
    }

    public void b(BiConsumer<String, g> biConsumer) {
        synchronized (this.f19782a) {
            this.f19782a.add(biConsumer);
        }
    }

    public boolean d(String str) {
        String g10 = g(this.f19784c, str);
        if (g10 != null) {
            if (f19780f.matcher(g10).matches()) {
                c(str, e(this.f19784c));
                return true;
            } else if (f19781g.matcher(g10).matches()) {
                c(str, e(this.f19784c));
                return false;
            }
        }
        String g11 = g(this.f19785d, str);
        if (g11 != null) {
            if (f19780f.matcher(g11).matches()) {
                return true;
            }
            if (f19781g.matcher(g11).matches()) {
                return false;
            }
        }
        i(str, "Boolean");
        return false;
    }

    public String f(String str) {
        String g10 = g(this.f19784c, str);
        if (g10 != null) {
            c(str, e(this.f19784c));
            return g10;
        }
        String g11 = g(this.f19785d, str);
        if (g11 != null) {
            return g11;
        }
        i(str, "String");
        return "";
    }
}
