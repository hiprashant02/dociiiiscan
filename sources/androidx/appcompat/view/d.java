package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import androidx.appcompat.R$style;
/* compiled from: ContextThemeWrapper.java */
/* loaded from: classes.dex */
public class d extends ContextWrapper {

    /* renamed from: f  reason: collision with root package name */
    private static Configuration f982f;

    /* renamed from: a  reason: collision with root package name */
    private int f983a;

    /* renamed from: b  reason: collision with root package name */
    private Resources.Theme f984b;

    /* renamed from: c  reason: collision with root package name */
    private LayoutInflater f985c;

    /* renamed from: d  reason: collision with root package name */
    private Configuration f986d;

    /* renamed from: e  reason: collision with root package name */
    private Resources f987e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ContextThemeWrapper.java */
    /* loaded from: classes.dex */
    public static class a {
        static Context a(d dVar, Configuration configuration) {
            return dVar.createConfigurationContext(configuration);
        }
    }

    public d() {
        super(null);
    }

    private Resources b() {
        if (this.f987e == null) {
            Configuration configuration = this.f986d;
            if (configuration != null && (Build.VERSION.SDK_INT < 26 || !e(configuration))) {
                this.f987e = a.a(this, this.f986d).getResources();
            } else {
                this.f987e = super.getResources();
            }
        }
        return this.f987e;
    }

    private void d() {
        boolean z10;
        if (this.f984b == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f984b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f984b.setTo(theme);
            }
        }
        f(this.f984b, this.f983a, z10);
    }

    private static boolean e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f982f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f982f = configuration2;
        }
        return configuration.equals(f982f);
    }

    public void a(Configuration configuration) {
        if (this.f987e == null) {
            if (this.f986d == null) {
                this.f986d = new Configuration(configuration);
                return;
            }
            throw new IllegalStateException("Override configuration has already been set");
        }
        throw new IllegalStateException("getResources() or getAssets() has already been called");
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f983a;
    }

    protected void f(Resources.Theme theme, int i10, boolean z10) {
        theme.applyStyle(i10, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if ("layout_inflater".equals(str)) {
            if (this.f985c == null) {
                this.f985c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
            }
            return this.f985c;
        }
        return getBaseContext().getSystemService(str);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f984b;
        if (theme != null) {
            return theme;
        }
        if (this.f983a == 0) {
            this.f983a = R$style.Theme_AppCompat_Light;
        }
        d();
        return this.f984b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        if (this.f983a != i10) {
            this.f983a = i10;
            d();
        }
    }

    public d(Context context, int i10) {
        super(context);
        this.f983a = i10;
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f984b = theme;
    }
}
