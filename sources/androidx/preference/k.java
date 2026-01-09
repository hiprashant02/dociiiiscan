package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
/* compiled from: PreferenceManager.java */
/* loaded from: classes.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    private final Context f5961a;

    /* renamed from: c  reason: collision with root package name */
    private SharedPreferences f5963c;

    /* renamed from: d  reason: collision with root package name */
    private SharedPreferences.Editor f5964d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f5965e;

    /* renamed from: f  reason: collision with root package name */
    private String f5966f;

    /* renamed from: g  reason: collision with root package name */
    private int f5967g;

    /* renamed from: i  reason: collision with root package name */
    private PreferenceScreen f5969i;

    /* renamed from: j  reason: collision with root package name */
    private c f5970j;

    /* renamed from: k  reason: collision with root package name */
    private a f5971k;

    /* renamed from: l  reason: collision with root package name */
    private b f5972l;

    /* renamed from: b  reason: collision with root package name */
    private long f5962b = 0;

    /* renamed from: h  reason: collision with root package name */
    private int f5968h = 0;

    /* compiled from: PreferenceManager.java */
    /* loaded from: classes.dex */
    public interface a {
        void n(Preference preference);
    }

    /* compiled from: PreferenceManager.java */
    /* loaded from: classes.dex */
    public interface b {
        void e(PreferenceScreen preferenceScreen);
    }

    /* compiled from: PreferenceManager.java */
    /* loaded from: classes.dex */
    public interface c {
        boolean p(Preference preference);
    }

    /* compiled from: PreferenceManager.java */
    /* loaded from: classes.dex */
    public static abstract class d {
    }

    public k(Context context) {
        this.f5961a = context;
        q(b(context));
    }

    private static String b(Context context) {
        return context.getPackageName() + "_preferences";
    }

    private void l(boolean z10) {
        SharedPreferences.Editor editor;
        if (!z10 && (editor = this.f5964d) != null) {
            editor.apply();
        }
        this.f5965e = z10;
    }

    public <T extends Preference> T a(CharSequence charSequence) {
        PreferenceScreen preferenceScreen = this.f5969i;
        if (preferenceScreen == null) {
            return null;
        }
        return (T) preferenceScreen.M0(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SharedPreferences.Editor c() {
        if (this.f5965e) {
            if (this.f5964d == null) {
                this.f5964d = j().edit();
            }
            return this.f5964d;
        }
        return j().edit();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long d() {
        long j10;
        synchronized (this) {
            j10 = this.f5962b;
            this.f5962b = 1 + j10;
        }
        return j10;
    }

    public b e() {
        return this.f5972l;
    }

    public c f() {
        return this.f5970j;
    }

    public d g() {
        return null;
    }

    public e h() {
        return null;
    }

    public PreferenceScreen i() {
        return this.f5969i;
    }

    public SharedPreferences j() {
        Context createDeviceProtectedStorageContext;
        h();
        if (this.f5963c == null) {
            if (this.f5968h != 1) {
                createDeviceProtectedStorageContext = this.f5961a;
            } else {
                createDeviceProtectedStorageContext = androidx.core.content.b.createDeviceProtectedStorageContext(this.f5961a);
            }
            this.f5963c = createDeviceProtectedStorageContext.getSharedPreferences(this.f5966f, this.f5967g);
        }
        return this.f5963c;
    }

    public PreferenceScreen k(Context context, int i10, PreferenceScreen preferenceScreen) {
        l(true);
        PreferenceScreen preferenceScreen2 = (PreferenceScreen) new j(context, this).d(i10, preferenceScreen);
        preferenceScreen2.Q(this);
        l(false);
        return preferenceScreen2;
    }

    public void m(a aVar) {
        this.f5971k = aVar;
    }

    public void n(b bVar) {
        this.f5972l = bVar;
    }

    public void o(c cVar) {
        this.f5970j = cVar;
    }

    public boolean p(PreferenceScreen preferenceScreen) {
        PreferenceScreen preferenceScreen2 = this.f5969i;
        if (preferenceScreen != preferenceScreen2) {
            if (preferenceScreen2 != null) {
                preferenceScreen2.V();
            }
            this.f5969i = preferenceScreen;
            return true;
        }
        return false;
    }

    public void q(String str) {
        this.f5966f = str;
        this.f5963c = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean r() {
        return !this.f5965e;
    }

    public void s(Preference preference) {
        a aVar = this.f5971k;
        if (aVar != null) {
            aVar.n(preference);
        }
    }
}
