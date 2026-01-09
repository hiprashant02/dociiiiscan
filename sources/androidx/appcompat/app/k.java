package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$color;
import androidx.appcompat.R$id;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$style;
import androidx.appcompat.R$styleable;
import androidx.appcompat.app.b;
import androidx.appcompat.view.b;
import androidx.appcompat.view.f;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.a2;
import androidx.appcompat.widget.b2;
import androidx.appcompat.widget.k0;
import androidx.appcompat.widget.p1;
import androidx.core.content.res.h;
import androidx.core.view.a1;
import androidx.core.view.b3;
import androidx.core.view.g1;
import androidx.core.view.t3;
import androidx.core.view.y;
import androidx.core.view.z2;
import androidx.lifecycle.Lifecycle;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AppCompatDelegateImpl.java */
/* loaded from: classes.dex */
public class k extends androidx.appcompat.app.g implements g.a, LayoutInflater.Factory2 {

    /* renamed from: j0  reason: collision with root package name */
    private static final androidx.collection.h<String, Integer> f856j0 = new androidx.collection.h<>();

    /* renamed from: k0  reason: collision with root package name */
    private static final boolean f857k0 = false;

    /* renamed from: l0  reason: collision with root package name */
    private static final int[] f858l0 = {16842836};

    /* renamed from: m0  reason: collision with root package name */
    private static final boolean f859m0 = !"robolectric".equals(Build.FINGERPRINT);

    /* renamed from: n0  reason: collision with root package name */
    private static final boolean f860n0 = true;
    private boolean A;
    ViewGroup B;
    private TextView C;
    private View D;
    private boolean E;
    private boolean F;
    boolean G;
    boolean H;
    boolean I;
    boolean J;
    boolean K;
    private boolean L;
    private u[] M;
    private u N;
    private boolean O;
    private boolean P;
    private boolean Q;
    boolean R;
    private Configuration S;
    private int T;
    private int U;
    private int V;
    private boolean W;
    private q X;
    private q Y;
    boolean Z;

    /* renamed from: a0  reason: collision with root package name */
    int f861a0;

    /* renamed from: b0  reason: collision with root package name */
    private final Runnable f862b0;

    /* renamed from: c0  reason: collision with root package name */
    private boolean f863c0;

    /* renamed from: d0  reason: collision with root package name */
    private Rect f864d0;

    /* renamed from: e0  reason: collision with root package name */
    private Rect f865e0;

    /* renamed from: f0  reason: collision with root package name */
    private androidx.appcompat.app.r f866f0;

    /* renamed from: g0  reason: collision with root package name */
    private androidx.appcompat.app.v f867g0;

    /* renamed from: h0  reason: collision with root package name */
    private OnBackInvokedDispatcher f868h0;

    /* renamed from: i0  reason: collision with root package name */
    private OnBackInvokedCallback f869i0;

    /* renamed from: j  reason: collision with root package name */
    final Object f870j;

    /* renamed from: k  reason: collision with root package name */
    final Context f871k;

    /* renamed from: l  reason: collision with root package name */
    Window f872l;

    /* renamed from: m  reason: collision with root package name */
    private o f873m;

    /* renamed from: n  reason: collision with root package name */
    final androidx.appcompat.app.e f874n;

    /* renamed from: o  reason: collision with root package name */
    androidx.appcompat.app.a f875o;

    /* renamed from: p  reason: collision with root package name */
    MenuInflater f876p;

    /* renamed from: q  reason: collision with root package name */
    private CharSequence f877q;

    /* renamed from: r  reason: collision with root package name */
    private k0 f878r;

    /* renamed from: s  reason: collision with root package name */
    private h f879s;

    /* renamed from: t  reason: collision with root package name */
    private v f880t;

    /* renamed from: u  reason: collision with root package name */
    androidx.appcompat.view.b f881u;

    /* renamed from: v  reason: collision with root package name */
    ActionBarContextView f882v;

    /* renamed from: w  reason: collision with root package name */
    PopupWindow f883w;

    /* renamed from: x  reason: collision with root package name */
    Runnable f884x;

    /* renamed from: y  reason: collision with root package name */
    z2 f885y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f886z;

    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k kVar = k.this;
            if ((kVar.f861a0 & 1) != 0) {
                kVar.j0(0);
            }
            k kVar2 = k.this;
            if ((kVar2.f861a0 & 4096) != 0) {
                kVar2.j0(108);
            }
            k kVar3 = k.this;
            kVar3.Z = false;
            kVar3.f861a0 = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public class b implements a1 {
        b() {
        }

        @Override // androidx.core.view.a1
        public t3 a(View view, t3 t3Var) {
            int l10 = t3Var.l();
            int f12 = k.this.f1(t3Var, null);
            if (l10 != f12) {
                t3Var = t3Var.q(t3Var.j(), f12, t3Var.k(), t3Var.i());
            }
            return g1.b0(view, t3Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public class d implements Runnable {

        /* compiled from: AppCompatDelegateImpl.java */
        /* loaded from: classes.dex */
        class a extends b3 {
            a() {
            }

            @Override // androidx.core.view.a3
            public void b(View view) {
                k.this.f882v.setAlpha(1.0f);
                k.this.f885y.i(null);
                k.this.f885y = null;
            }

            @Override // androidx.core.view.b3, androidx.core.view.a3
            public void c(View view) {
                k.this.f882v.setVisibility(0);
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k kVar = k.this;
            kVar.f883w.showAtLocation(kVar.f882v, 55, 0, 0);
            k.this.k0();
            if (k.this.V0()) {
                k.this.f882v.setAlpha(0.0f);
                k kVar2 = k.this;
                kVar2.f885y = g1.e(kVar2.f882v).b(1.0f);
                k.this.f885y.i(new a());
                return;
            }
            k.this.f882v.setAlpha(1.0f);
            k.this.f882v.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public class e extends b3 {
        e() {
        }

        @Override // androidx.core.view.a3
        public void b(View view) {
            k.this.f882v.setAlpha(1.0f);
            k.this.f885y.i(null);
            k.this.f885y = null;
        }

        @Override // androidx.core.view.b3, androidx.core.view.a3
        public void c(View view) {
            k.this.f882v.setVisibility(0);
            if (k.this.f882v.getParent() instanceof View) {
                g1.m0((View) k.this.f882v.getParent());
            }
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    private class f implements b.InterfaceC0017b {
        f() {
        }

        @Override // androidx.appcompat.app.b.InterfaceC0017b
        public Context a() {
            return k.this.p0();
        }

        @Override // androidx.appcompat.app.b.InterfaceC0017b
        public boolean b() {
            androidx.appcompat.app.a s10 = k.this.s();
            if (s10 != null && (s10.i() & 4) != 0) {
                return true;
            }
            return false;
        }

        @Override // androidx.appcompat.app.b.InterfaceC0017b
        public void c(Drawable drawable, int i10) {
            androidx.appcompat.app.a s10 = k.this.s();
            if (s10 != null) {
                s10.v(drawable);
                s10.u(i10);
            }
        }

        @Override // androidx.appcompat.app.b.InterfaceC0017b
        public Drawable d() {
            p1 u10 = p1.u(a(), null, new int[]{R$attr.homeAsUpIndicator});
            Drawable g10 = u10.g(0);
            u10.w();
            return g10;
        }

        @Override // androidx.appcompat.app.b.InterfaceC0017b
        public void e(int i10) {
            androidx.appcompat.app.a s10 = k.this.s();
            if (s10 != null) {
                s10.u(i10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public interface g {
        boolean a(int i10);

        View onCreatePanelView(int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public final class h implements m.a {
        h() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void c(androidx.appcompat.view.menu.g gVar, boolean z10) {
            k.this.a0(gVar);
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean d(androidx.appcompat.view.menu.g gVar) {
            Window.Callback w02 = k.this.w0();
            if (w02 != null) {
                w02.onMenuOpened(108, gVar);
                return true;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public class i implements b.a {

        /* renamed from: a  reason: collision with root package name */
        private b.a f895a;

        /* compiled from: AppCompatDelegateImpl.java */
        /* loaded from: classes.dex */
        class a extends b3 {
            a() {
            }

            @Override // androidx.core.view.a3
            public void b(View view) {
                k.this.f882v.setVisibility(8);
                k kVar = k.this;
                PopupWindow popupWindow = kVar.f883w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (kVar.f882v.getParent() instanceof View) {
                    g1.m0((View) k.this.f882v.getParent());
                }
                k.this.f882v.k();
                k.this.f885y.i(null);
                k kVar2 = k.this;
                kVar2.f885y = null;
                g1.m0(kVar2.B);
            }
        }

        public i(b.a aVar) {
            this.f895a = aVar;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean onActionItemClicked(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            return this.f895a.onActionItemClicked(bVar, menuItem);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean onCreateActionMode(androidx.appcompat.view.b bVar, Menu menu) {
            return this.f895a.onCreateActionMode(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public void onDestroyActionMode(androidx.appcompat.view.b bVar) {
            this.f895a.onDestroyActionMode(bVar);
            k kVar = k.this;
            if (kVar.f883w != null) {
                kVar.f872l.getDecorView().removeCallbacks(k.this.f884x);
            }
            k kVar2 = k.this;
            if (kVar2.f882v != null) {
                kVar2.k0();
                k kVar3 = k.this;
                kVar3.f885y = g1.e(kVar3.f882v).b(0.0f);
                k.this.f885y.i(new a());
            }
            k kVar4 = k.this;
            androidx.appcompat.app.e eVar = kVar4.f874n;
            if (eVar != null) {
                eVar.onSupportActionModeFinished(kVar4.f881u);
            }
            k kVar5 = k.this;
            kVar5.f881u = null;
            g1.m0(kVar5.B);
            k.this.d1();
        }

        @Override // androidx.appcompat.view.b.a
        public boolean onPrepareActionMode(androidx.appcompat.view.b bVar, Menu menu) {
            g1.m0(k.this.B);
            return this.f895a.onPrepareActionMode(bVar, menu);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public static class j {
        static Context a(Context context, Configuration configuration) {
            return context.createConfigurationContext(configuration);
        }

        static void b(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i10 = configuration.densityDpi;
            int i11 = configuration2.densityDpi;
            if (i10 != i11) {
                configuration3.densityDpi = i11;
            }
        }

        static void c(Configuration configuration, Locale locale) {
            configuration.setLayoutDirection(locale);
        }

        static void d(Configuration configuration, Locale locale) {
            configuration.setLocale(locale);
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* renamed from: androidx.appcompat.app.k$k  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0018k {
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public static class l {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (!locales.equals(locales2)) {
                configuration3.setLocales(locales2);
                configuration3.locale = configuration2.locale;
            }
        }

        static androidx.core.os.k b(Configuration configuration) {
            return androidx.core.os.k.b(configuration.getLocales().toLanguageTags());
        }

        public static void c(androidx.core.os.k kVar) {
            LocaleList.setDefault(LocaleList.forLanguageTags(kVar.g()));
        }

        static void d(Configuration configuration, androidx.core.os.k kVar) {
            configuration.setLocales(LocaleList.forLanguageTags(kVar.g()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public static class m {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i10;
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            int i16;
            int i17;
            i10 = configuration.colorMode;
            int i18 = i10 & 3;
            i11 = configuration2.colorMode;
            if (i18 != (i11 & 3)) {
                i16 = configuration3.colorMode;
                i17 = configuration2.colorMode;
                configuration3.colorMode = i16 | (i17 & 3);
            }
            i12 = configuration.colorMode;
            int i19 = i12 & 12;
            i13 = configuration2.colorMode;
            if (i19 != (i13 & 12)) {
                i14 = configuration3.colorMode;
                i15 = configuration2.colorMode;
                configuration3.colorMode = i14 | (i15 & 12);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public static class n {
        static OnBackInvokedDispatcher a(Activity activity) {
            OnBackInvokedDispatcher onBackInvokedDispatcher;
            onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
            return onBackInvokedDispatcher;
        }

        static OnBackInvokedCallback b(Object obj, final k kVar) {
            Objects.requireNonNull(kVar);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.n
                public final void onBackInvoked() {
                    k.this.E0();
                }
            };
            androidx.activity.k.a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        static void c(Object obj, Object obj2) {
            androidx.activity.k.a(obj).unregisterOnBackInvokedCallback(androidx.activity.l.a(obj2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public class o extends androidx.appcompat.view.i {

        /* renamed from: b  reason: collision with root package name */
        private g f898b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f899c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f900d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f901e;

        o(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f900d = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f900d = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.f899c = true;
                callback.onContentChanged();
            } finally {
                this.f899c = false;
            }
        }

        public void d(Window.Callback callback, int i10, Menu menu) {
            try {
                this.f901e = true;
                callback.onPanelClosed(i10, menu);
            } finally {
                this.f901e = false;
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.f900d) {
                return a().dispatchKeyEvent(keyEvent);
            }
            if (!k.this.i0(keyEvent) && !super.dispatchKeyEvent(keyEvent)) {
                return false;
            }
            return true;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            if (!super.dispatchKeyShortcutEvent(keyEvent) && !k.this.H0(keyEvent.getKeyCode(), keyEvent)) {
                return false;
            }
            return true;
        }

        void e(g gVar) {
            this.f898b = gVar;
        }

        final ActionMode f(ActionMode.Callback callback) {
            f.a aVar = new f.a(k.this.f871k, callback);
            androidx.appcompat.view.b Q = k.this.Q(aVar);
            if (Q != null) {
                return aVar.a(Q);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.f899c) {
                a().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i10, Menu menu) {
            if (i10 == 0 && !(menu instanceof androidx.appcompat.view.menu.g)) {
                return false;
            }
            return super.onCreatePanelMenu(i10, menu);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public View onCreatePanelView(int i10) {
            View onCreatePanelView;
            g gVar = this.f898b;
            if (gVar != null && (onCreatePanelView = gVar.onCreatePanelView(i10)) != null) {
                return onCreatePanelView;
            }
            return super.onCreatePanelView(i10);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onMenuOpened(int i10, Menu menu) {
            super.onMenuOpened(i10, menu);
            k.this.K0(i10);
            return true;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onPanelClosed(int i10, Menu menu) {
            if (this.f901e) {
                a().onPanelClosed(i10, menu);
                return;
            }
            super.onPanelClosed(i10, menu);
            k.this.L0(i10);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onPreparePanel(int i10, View view, Menu menu) {
            androidx.appcompat.view.menu.g gVar;
            if (menu instanceof androidx.appcompat.view.menu.g) {
                gVar = (androidx.appcompat.view.menu.g) menu;
            } else {
                gVar = null;
            }
            if (i10 == 0 && gVar == null) {
                return false;
            }
            boolean z10 = true;
            if (gVar != null) {
                gVar.e0(true);
            }
            g gVar2 = this.f898b;
            if (gVar2 == null || !gVar2.a(i10)) {
                z10 = false;
            }
            if (!z10) {
                z10 = super.onPreparePanel(i10, view, menu);
            }
            if (gVar != null) {
                gVar.e0(false);
            }
            return z10;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i10) {
            androidx.appcompat.view.menu.g gVar;
            u u02 = k.this.u0(0, true);
            if (u02 != null && (gVar = u02.f920j) != null) {
                super.onProvideKeyboardShortcuts(list, gVar, i10);
            } else {
                super.onProvideKeyboardShortcuts(list, menu, i10);
            }
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
            if (k.this.C0() && i10 == 0) {
                return f(callback);
            }
            return super.onWindowStartingActionMode(callback, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public class p extends q {

        /* renamed from: c  reason: collision with root package name */
        private final PowerManager f903c;

        p(Context context) {
            super();
            this.f903c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.k.q
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.k.q
        public int c() {
            if (C0018k.a(this.f903c)) {
                return 2;
            }
            return 1;
        }

        @Override // androidx.appcompat.app.k.q
        public void d() {
            k.this.U();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public abstract class q {

        /* renamed from: a  reason: collision with root package name */
        private BroadcastReceiver f905a;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: AppCompatDelegateImpl.java */
        /* loaded from: classes.dex */
        public class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                q.this.d();
            }
        }

        q() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.f905a;
            if (broadcastReceiver != null) {
                try {
                    k.this.f871k.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f905a = null;
            }
        }

        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        void e() {
            a();
            IntentFilter b10 = b();
            if (b10 != null && b10.countActions() != 0) {
                if (this.f905a == null) {
                    this.f905a = new a();
                }
                k.this.f871k.registerReceiver(this.f905a, b10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public class r extends q {

        /* renamed from: c  reason: collision with root package name */
        private final a0 f908c;

        r(a0 a0Var) {
            super();
            this.f908c = a0Var;
        }

        @Override // androidx.appcompat.app.k.q
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.k.q
        public int c() {
            if (this.f908c.d()) {
                return 2;
            }
            return 1;
        }

        @Override // androidx.appcompat.app.k.q
        public void d() {
            k.this.U();
        }
    }

    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    private static class s {
        static void a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public class t extends ContentFrameLayout {
        public t(Context context) {
            super(context);
        }

        private boolean b(int i10, int i11) {
            if (i10 >= -5 && i11 >= -5 && i10 <= getWidth() + 5 && i11 <= getHeight() + 5) {
                return false;
            }
            return true;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (!k.this.i0(keyEvent) && !super.dispatchKeyEvent(keyEvent)) {
                return false;
            }
            return true;
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0 && b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                k.this.c0(0);
                return true;
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public void setBackgroundResource(int i10) {
            setBackgroundDrawable(g.a.b(getContext(), i10));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public static final class u {

        /* renamed from: a  reason: collision with root package name */
        int f911a;

        /* renamed from: b  reason: collision with root package name */
        int f912b;

        /* renamed from: c  reason: collision with root package name */
        int f913c;

        /* renamed from: d  reason: collision with root package name */
        int f914d;

        /* renamed from: e  reason: collision with root package name */
        int f915e;

        /* renamed from: f  reason: collision with root package name */
        int f916f;

        /* renamed from: g  reason: collision with root package name */
        ViewGroup f917g;

        /* renamed from: h  reason: collision with root package name */
        View f918h;

        /* renamed from: i  reason: collision with root package name */
        View f919i;

        /* renamed from: j  reason: collision with root package name */
        androidx.appcompat.view.menu.g f920j;

        /* renamed from: k  reason: collision with root package name */
        androidx.appcompat.view.menu.e f921k;

        /* renamed from: l  reason: collision with root package name */
        Context f922l;

        /* renamed from: m  reason: collision with root package name */
        boolean f923m;

        /* renamed from: n  reason: collision with root package name */
        boolean f924n;

        /* renamed from: o  reason: collision with root package name */
        boolean f925o;

        /* renamed from: p  reason: collision with root package name */
        public boolean f926p;

        /* renamed from: q  reason: collision with root package name */
        boolean f927q = false;

        /* renamed from: r  reason: collision with root package name */
        boolean f928r;

        /* renamed from: s  reason: collision with root package name */
        Bundle f929s;

        u(int i10) {
            this.f911a = i10;
        }

        androidx.appcompat.view.menu.n a(m.a aVar) {
            if (this.f920j == null) {
                return null;
            }
            if (this.f921k == null) {
                androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(this.f922l, R$layout.abc_list_menu_item_layout);
                this.f921k = eVar;
                eVar.e(aVar);
                this.f920j.b(this.f921k);
            }
            return this.f921k.b(this.f917g);
        }

        public boolean b() {
            if (this.f918h == null) {
                return false;
            }
            if (this.f919i == null && this.f921k.a().getCount() <= 0) {
                return false;
            }
            return true;
        }

        void c(androidx.appcompat.view.menu.g gVar) {
            androidx.appcompat.view.menu.e eVar;
            androidx.appcompat.view.menu.g gVar2 = this.f920j;
            if (gVar == gVar2) {
                return;
            }
            if (gVar2 != null) {
                gVar2.Q(this.f921k);
            }
            this.f920j = gVar;
            if (gVar != null && (eVar = this.f921k) != null) {
                gVar.b(eVar);
            }
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = context.getResources().newTheme();
            newTheme.setTo(context.getTheme());
            newTheme.resolveAttribute(R$attr.actionBarPopupTheme, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                newTheme.applyStyle(i10, true);
            }
            newTheme.resolveAttribute(R$attr.panelMenuListTheme, typedValue, true);
            int i11 = typedValue.resourceId;
            if (i11 != 0) {
                newTheme.applyStyle(i11, true);
            } else {
                newTheme.applyStyle(R$style.Theme_AppCompat_CompactMenu, true);
            }
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
            dVar.getTheme().setTo(newTheme);
            this.f922l = dVar;
            TypedArray obtainStyledAttributes = dVar.obtainStyledAttributes(R$styleable.AppCompatTheme);
            this.f912b = obtainStyledAttributes.getResourceId(R$styleable.AppCompatTheme_panelBackground, 0);
            this.f916f = obtainStyledAttributes.getResourceId(R$styleable.AppCompatTheme_android_windowAnimationStyle, 0);
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public final class v implements m.a {
        v() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void c(androidx.appcompat.view.menu.g gVar, boolean z10) {
            boolean z11;
            androidx.appcompat.view.menu.g F = gVar.F();
            if (F != gVar) {
                z11 = true;
            } else {
                z11 = false;
            }
            k kVar = k.this;
            if (z11) {
                gVar = F;
            }
            u n02 = kVar.n0(gVar);
            if (n02 != null) {
                if (z11) {
                    k.this.Z(n02.f911a, n02, F);
                    k.this.d0(n02, true);
                    return;
                }
                k.this.d0(n02, z10);
            }
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean d(androidx.appcompat.view.menu.g gVar) {
            Window.Callback w02;
            if (gVar == gVar.F()) {
                k kVar = k.this;
                if (kVar.G && (w02 = kVar.w0()) != null && !k.this.R) {
                    w02.onMenuOpened(108, gVar);
                    return true;
                }
                return true;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(Activity activity, androidx.appcompat.app.e eVar) {
        this(activity, null, eVar, activity);
    }

    private boolean A0(u uVar) {
        Resources.Theme theme;
        Context context = this.f871k;
        int i10 = uVar.f911a;
        if ((i10 == 0 || i10 == 108) && this.f878r != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme2 = context.getTheme();
            theme2.resolveAttribute(R$attr.actionBarTheme, typedValue, true);
            if (typedValue.resourceId != 0) {
                theme = context.getResources().newTheme();
                theme.setTo(theme2);
                theme.applyStyle(typedValue.resourceId, true);
                theme.resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
            } else {
                theme2.resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
                theme = null;
            }
            if (typedValue.resourceId != 0) {
                if (theme == null) {
                    theme = context.getResources().newTheme();
                    theme.setTo(theme2);
                }
                theme.applyStyle(typedValue.resourceId, true);
            }
            if (theme != null) {
                androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
                dVar.getTheme().setTo(theme);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.g gVar = new androidx.appcompat.view.menu.g(context);
        gVar.V(this);
        uVar.c(gVar);
        return true;
    }

    private void B0(int i10) {
        this.f861a0 = (1 << i10) | this.f861a0;
        if (!this.Z) {
            g1.h0(this.f872l.getDecorView(), this.f862b0);
            this.Z = true;
        }
    }

    private boolean G0(int i10, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() == 0) {
            u u02 = u0(i10, true);
            if (!u02.f925o) {
                return Q0(u02, keyEvent);
            }
            return false;
        }
        return false;
    }

    private boolean J0(int i10, KeyEvent keyEvent) {
        boolean z10;
        k0 k0Var;
        if (this.f881u != null) {
            return false;
        }
        boolean z11 = true;
        u u02 = u0(i10, true);
        if (i10 == 0 && (k0Var = this.f878r) != null && k0Var.a() && !ViewConfiguration.get(this.f871k).hasPermanentMenuKey()) {
            if (!this.f878r.e()) {
                if (!this.R && Q0(u02, keyEvent)) {
                    z11 = this.f878r.c();
                }
                z11 = false;
            } else {
                z11 = this.f878r.b();
            }
        } else {
            boolean z12 = u02.f925o;
            if (!z12 && !u02.f924n) {
                if (u02.f923m) {
                    if (u02.f928r) {
                        u02.f923m = false;
                        z10 = Q0(u02, keyEvent);
                    } else {
                        z10 = true;
                    }
                    if (z10) {
                        N0(u02, keyEvent);
                    }
                }
                z11 = false;
            } else {
                d0(u02, true);
                z11 = z12;
            }
        }
        if (z11) {
            AudioManager audioManager = (AudioManager) this.f871k.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
            } else {
                Log.w("AppCompatDelegate", "Couldn't get audio manager");
            }
        }
        return z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void N0(androidx.appcompat.app.k.u r13, android.view.KeyEvent r14) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.k.N0(androidx.appcompat.app.k$u, android.view.KeyEvent):void");
    }

    private boolean P0(u uVar, int i10, KeyEvent keyEvent, int i11) {
        androidx.appcompat.view.menu.g gVar;
        boolean z10 = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((uVar.f923m || Q0(uVar, keyEvent)) && (gVar = uVar.f920j) != null) {
            z10 = gVar.performShortcut(i10, keyEvent, i11);
        }
        if (z10 && (i11 & 1) == 0 && this.f878r == null) {
            d0(uVar, true);
        }
        return z10;
    }

    private boolean Q0(u uVar, KeyEvent keyEvent) {
        boolean z10;
        k0 k0Var;
        int i10;
        boolean z11;
        k0 k0Var2;
        k0 k0Var3;
        if (this.R) {
            return false;
        }
        if (uVar.f923m) {
            return true;
        }
        u uVar2 = this.N;
        if (uVar2 != null && uVar2 != uVar) {
            d0(uVar2, false);
        }
        Window.Callback w02 = w0();
        if (w02 != null) {
            uVar.f919i = w02.onCreatePanelView(uVar.f911a);
        }
        int i11 = uVar.f911a;
        if (i11 != 0 && i11 != 108) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10 && (k0Var3 = this.f878r) != null) {
            k0Var3.f();
        }
        if (uVar.f919i == null && (!z10 || !(O0() instanceof y))) {
            androidx.appcompat.view.menu.g gVar = uVar.f920j;
            if (gVar == null || uVar.f928r) {
                if (gVar == null && (!A0(uVar) || uVar.f920j == null)) {
                    return false;
                }
                if (z10 && this.f878r != null) {
                    if (this.f879s == null) {
                        this.f879s = new h();
                    }
                    this.f878r.d(uVar.f920j, this.f879s);
                }
                uVar.f920j.h0();
                if (!w02.onCreatePanelMenu(uVar.f911a, uVar.f920j)) {
                    uVar.c(null);
                    if (z10 && (k0Var = this.f878r) != null) {
                        k0Var.d(null, this.f879s);
                    }
                    return false;
                }
                uVar.f928r = false;
            }
            uVar.f920j.h0();
            Bundle bundle = uVar.f929s;
            if (bundle != null) {
                uVar.f920j.R(bundle);
                uVar.f929s = null;
            }
            if (!w02.onPreparePanel(0, uVar.f919i, uVar.f920j)) {
                if (z10 && (k0Var2 = this.f878r) != null) {
                    k0Var2.d(null, this.f879s);
                }
                uVar.f920j.g0();
                return false;
            }
            if (keyEvent != null) {
                i10 = keyEvent.getDeviceId();
            } else {
                i10 = -1;
            }
            if (KeyCharacterMap.load(i10).getKeyboardType() != 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            uVar.f926p = z11;
            uVar.f920j.setQwertyMode(z11);
            uVar.f920j.g0();
        }
        uVar.f923m = true;
        uVar.f924n = false;
        this.N = uVar;
        return true;
    }

    private void R0(boolean z10) {
        k0 k0Var = this.f878r;
        if (k0Var != null && k0Var.a() && (!ViewConfiguration.get(this.f871k).hasPermanentMenuKey() || this.f878r.g())) {
            Window.Callback w02 = w0();
            if (this.f878r.e() && z10) {
                this.f878r.b();
                if (!this.R) {
                    w02.onPanelClosed(108, u0(0, true).f920j);
                    return;
                }
                return;
            } else if (w02 != null && !this.R) {
                if (this.Z && (this.f861a0 & 1) != 0) {
                    this.f872l.getDecorView().removeCallbacks(this.f862b0);
                    this.f862b0.run();
                }
                u u02 = u0(0, true);
                androidx.appcompat.view.menu.g gVar = u02.f920j;
                if (gVar != null && !u02.f928r && w02.onPreparePanel(0, u02.f919i, gVar)) {
                    w02.onMenuOpened(108, u02.f920j);
                    this.f878r.c();
                    return;
                }
                return;
            } else {
                return;
            }
        }
        u u03 = u0(0, true);
        u03.f927q = true;
        d0(u03, false);
        N0(u03, null);
    }

    private boolean S(boolean z10) {
        return T(z10, true);
    }

    private int S0(int i10) {
        if (i10 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        } else if (i10 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            return 109;
        } else {
            return i10;
        }
    }

    private boolean T(boolean z10, boolean z11) {
        androidx.core.os.k kVar;
        if (this.R) {
            return false;
        }
        int Y = Y();
        int D0 = D0(this.f871k, Y);
        if (Build.VERSION.SDK_INT < 33) {
            kVar = X(this.f871k);
        } else {
            kVar = null;
        }
        if (!z11 && kVar != null) {
            kVar = t0(this.f871k.getResources().getConfiguration());
        }
        boolean c12 = c1(D0, kVar, z10);
        if (Y == 0) {
            s0(this.f871k).e();
        } else {
            q qVar = this.X;
            if (qVar != null) {
                qVar.a();
            }
        }
        if (Y == 3) {
            r0(this.f871k).e();
        } else {
            q qVar2 = this.Y;
            if (qVar2 != null) {
                qVar2.a();
            }
        }
        return c12;
    }

    private void V() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.B.findViewById(16908290);
        View decorView = this.f872l.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray obtainStyledAttributes = this.f871k.obtainStyledAttributes(R$styleable.AppCompatTheme);
        obtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowMinWidthMajor, contentFrameLayout.getMinWidthMajor());
        obtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowMinWidthMinor, contentFrameLayout.getMinWidthMinor());
        int i10 = R$styleable.AppCompatTheme_windowFixedWidthMajor;
        if (obtainStyledAttributes.hasValue(i10)) {
            obtainStyledAttributes.getValue(i10, contentFrameLayout.getFixedWidthMajor());
        }
        int i11 = R$styleable.AppCompatTheme_windowFixedWidthMinor;
        if (obtainStyledAttributes.hasValue(i11)) {
            obtainStyledAttributes.getValue(i11, contentFrameLayout.getFixedWidthMinor());
        }
        int i12 = R$styleable.AppCompatTheme_windowFixedHeightMajor;
        if (obtainStyledAttributes.hasValue(i12)) {
            obtainStyledAttributes.getValue(i12, contentFrameLayout.getFixedHeightMajor());
        }
        int i13 = R$styleable.AppCompatTheme_windowFixedHeightMinor;
        if (obtainStyledAttributes.hasValue(i13)) {
            obtainStyledAttributes.getValue(i13, contentFrameLayout.getFixedHeightMinor());
        }
        obtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void W(Window window) {
        if (this.f872l == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof o)) {
                o oVar = new o(callback);
                this.f873m = oVar;
                window.setCallback(oVar);
                p1 u10 = p1.u(this.f871k, null, f858l0);
                Drawable h10 = u10.h(0);
                if (h10 != null) {
                    window.setBackgroundDrawable(h10);
                }
                u10.w();
                this.f872l = window;
                if (Build.VERSION.SDK_INT >= 33 && this.f868h0 == null) {
                    M(null);
                    return;
                }
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    private boolean W0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f872l.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || g1.S((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private int Y() {
        int i10 = this.T;
        if (i10 == -100) {
            return androidx.appcompat.app.g.m();
        }
        return i10;
    }

    private void Z0() {
        if (!this.A) {
            return;
        }
        throw new AndroidRuntimeException("Window feature must be requested before adding content");
    }

    private androidx.appcompat.app.d a1() {
        for (Context context = this.f871k; context != null; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof androidx.appcompat.app.d) {
                return (androidx.appcompat.app.d) context;
            }
            if (!(context instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    private void b0() {
        q qVar = this.X;
        if (qVar != null) {
            qVar.a();
        }
        q qVar2 = this.Y;
        if (qVar2 != null) {
            qVar2.a();
        }
    }

    private void b1(Configuration configuration) {
        Activity activity = (Activity) this.f870j;
        if (activity instanceof androidx.lifecycle.l) {
            if (((androidx.lifecycle.l) activity).getLifecycle().b().isAtLeast(Lifecycle.State.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else if (this.Q && !this.R) {
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean c1(int r9, androidx.core.os.k r10, boolean r11) {
        /*
            r8 = this;
            android.content.Context r1 = r8.f871k
            r4 = 0
            r5 = 0
            r0 = r8
            r2 = r9
            r3 = r10
            android.content.res.Configuration r0 = r0.e0(r1, r2, r3, r4, r5)
            android.content.Context r1 = r8.f871k
            int r1 = r8.q0(r1)
            android.content.res.Configuration r2 = r8.S
            if (r2 != 0) goto L1f
            android.content.Context r2 = r8.f871k
            android.content.res.Resources r2 = r2.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
        L1f:
            int r3 = r2.uiMode
            r3 = r3 & 48
            int r4 = r0.uiMode
            r4 = r4 & 48
            androidx.core.os.k r2 = r8.t0(r2)
            r5 = 0
            if (r10 != 0) goto L30
            r0 = r5
            goto L34
        L30:
            androidx.core.os.k r0 = r8.t0(r0)
        L34:
            r6 = 0
            if (r3 == r4) goto L3a
            r3 = 512(0x200, float:7.175E-43)
            goto L3b
        L3a:
            r3 = r6
        L3b:
            if (r0 == 0) goto L47
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L47
            r2 = r3 | 4
            r3 = r2 | 8192(0x2000, float:1.14794E-41)
        L47:
            int r2 = ~r1
            r2 = r2 & r3
            r7 = 1
            if (r2 == 0) goto L71
            if (r11 == 0) goto L71
            boolean r11 = r8.P
            if (r11 == 0) goto L71
            boolean r11 = androidx.appcompat.app.k.f859m0
            if (r11 != 0) goto L5a
            boolean r11 = r8.Q
            if (r11 == 0) goto L71
        L5a:
            java.lang.Object r11 = r8.f870j
            boolean r2 = r11 instanceof android.app.Activity
            if (r2 == 0) goto L71
            android.app.Activity r11 = (android.app.Activity) r11
            boolean r11 = r11.isChild()
            if (r11 != 0) goto L71
            java.lang.Object r11 = r8.f870j
            android.app.Activity r11 = (android.app.Activity) r11
            androidx.core.app.b.f(r11)
            r11 = r7
            goto L72
        L71:
            r11 = r6
        L72:
            if (r11 != 0) goto L7f
            if (r3 == 0) goto L7f
            r11 = r3 & r1
            if (r11 != r3) goto L7b
            r6 = r7
        L7b:
            r8.e1(r4, r0, r6, r5)
            goto L80
        L7f:
            r7 = r11
        L80:
            if (r7 == 0) goto L9c
            java.lang.Object r11 = r8.f870j
            boolean r1 = r11 instanceof androidx.appcompat.app.d
            if (r1 == 0) goto L9c
            r1 = r3 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L91
            androidx.appcompat.app.d r11 = (androidx.appcompat.app.d) r11
            r11.onNightModeChanged(r9)
        L91:
            r9 = r3 & 4
            if (r9 == 0) goto L9c
            java.lang.Object r9 = r8.f870j
            androidx.appcompat.app.d r9 = (androidx.appcompat.app.d) r9
            r9.onLocalesChanged(r10)
        L9c:
            if (r7 == 0) goto Lb1
            if (r0 == 0) goto Lb1
            android.content.Context r9 = r8.f871k
            android.content.res.Resources r9 = r9.getResources()
            android.content.res.Configuration r9 = r9.getConfiguration()
            androidx.core.os.k r9 = r8.t0(r9)
            r8.U0(r9)
        Lb1:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.k.c1(int, androidx.core.os.k, boolean):boolean");
    }

    private Configuration e0(Context context, int i10, androidx.core.os.k kVar, Configuration configuration, boolean z10) {
        int i11;
        if (i10 != 1) {
            if (i10 != 2) {
                if (z10) {
                    i11 = 0;
                } else {
                    i11 = context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
                }
            } else {
                i11 = 32;
            }
        } else {
            i11 = 16;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i11 | (configuration2.uiMode & (-49));
        if (kVar != null) {
            T0(configuration2, kVar);
        }
        return configuration2;
    }

    private void e1(int i10, androidx.core.os.k kVar, boolean z10, Configuration configuration) {
        Resources resources = this.f871k.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i10 | (resources.getConfiguration().uiMode & (-49));
        if (kVar != null) {
            T0(configuration2, kVar);
        }
        resources.updateConfiguration(configuration2, null);
        if (Build.VERSION.SDK_INT < 26) {
            x.a(resources);
        }
        int i11 = this.U;
        if (i11 != 0) {
            this.f871k.setTheme(i11);
            this.f871k.getTheme().applyStyle(this.U, true);
        }
        if (z10 && (this.f870j instanceof Activity)) {
            b1(configuration2);
        }
    }

    private ViewGroup f0() {
        ViewGroup viewGroup;
        Context context;
        TypedArray obtainStyledAttributes = this.f871k.obtainStyledAttributes(R$styleable.AppCompatTheme);
        int i10 = R$styleable.AppCompatTheme_windowActionBar;
        if (obtainStyledAttributes.hasValue(i10)) {
            if (obtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowNoTitle, false)) {
                H(1);
            } else if (obtainStyledAttributes.getBoolean(i10, false)) {
                H(108);
            }
            if (obtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowActionBarOverlay, false)) {
                H(109);
            }
            if (obtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowActionModeOverlay, false)) {
                H(10);
            }
            this.J = obtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_android_windowIsFloating, false);
            obtainStyledAttributes.recycle();
            m0();
            this.f872l.getDecorView();
            LayoutInflater from = LayoutInflater.from(this.f871k);
            if (!this.K) {
                if (this.J) {
                    viewGroup = (ViewGroup) from.inflate(R$layout.abc_dialog_title_material, (ViewGroup) null);
                    this.H = false;
                    this.G = false;
                } else if (this.G) {
                    TypedValue typedValue = new TypedValue();
                    this.f871k.getTheme().resolveAttribute(R$attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        context = new androidx.appcompat.view.d(this.f871k, typedValue.resourceId);
                    } else {
                        context = this.f871k;
                    }
                    viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R$layout.abc_screen_toolbar, (ViewGroup) null);
                    k0 k0Var = (k0) viewGroup.findViewById(R$id.decor_content_parent);
                    this.f878r = k0Var;
                    k0Var.setWindowCallback(w0());
                    if (this.H) {
                        this.f878r.h(109);
                    }
                    if (this.E) {
                        this.f878r.h(2);
                    }
                    if (this.F) {
                        this.f878r.h(5);
                    }
                } else {
                    viewGroup = null;
                }
            } else {
                viewGroup = this.I ? (ViewGroup) from.inflate(R$layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(R$layout.abc_screen_simple, (ViewGroup) null);
            }
            if (viewGroup != null) {
                g1.D0(viewGroup, new b());
                if (this.f878r == null) {
                    this.C = (TextView) viewGroup.findViewById(R$id.title);
                }
                b2.c(viewGroup);
                ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(R$id.action_bar_activity_content);
                ViewGroup viewGroup2 = (ViewGroup) this.f872l.findViewById(16908290);
                if (viewGroup2 != null) {
                    while (viewGroup2.getChildCount() > 0) {
                        View childAt = viewGroup2.getChildAt(0);
                        viewGroup2.removeViewAt(0);
                        contentFrameLayout.addView(childAt);
                    }
                    viewGroup2.setId(-1);
                    contentFrameLayout.setId(16908290);
                    if (viewGroup2 instanceof FrameLayout) {
                        ((FrameLayout) viewGroup2).setForeground(null);
                    }
                }
                this.f872l.setContentView(viewGroup);
                contentFrameLayout.setAttachListener(new c());
                return viewGroup;
            }
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.G + ", windowActionBarOverlay: " + this.H + ", android:windowIsFloating: " + this.J + ", windowActionModeOverlay: " + this.I + ", windowNoTitle: " + this.K + " }");
        }
        obtainStyledAttributes.recycle();
        throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
    }

    private void g1(View view) {
        boolean z10;
        int color;
        if ((g1.L(view) & UserMetadata.MAX_INTERNAL_KEY_SIZE) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            color = androidx.core.content.b.getColor(this.f871k, R$color.abc_decor_view_status_guard_light);
        } else {
            color = androidx.core.content.b.getColor(this.f871k, R$color.abc_decor_view_status_guard);
        }
        view.setBackgroundColor(color);
    }

    private void l0() {
        if (!this.A) {
            this.B = f0();
            CharSequence v02 = v0();
            if (!TextUtils.isEmpty(v02)) {
                k0 k0Var = this.f878r;
                if (k0Var != null) {
                    k0Var.setWindowTitle(v02);
                } else if (O0() != null) {
                    O0().A(v02);
                } else {
                    TextView textView = this.C;
                    if (textView != null) {
                        textView.setText(v02);
                    }
                }
            }
            V();
            M0(this.B);
            this.A = true;
            u u02 = u0(0, false);
            if (!this.R) {
                if (u02 == null || u02.f920j == null) {
                    B0(108);
                }
            }
        }
    }

    private void m0() {
        if (this.f872l == null) {
            Object obj = this.f870j;
            if (obj instanceof Activity) {
                W(((Activity) obj).getWindow());
            }
        }
        if (this.f872l != null) {
            return;
        }
        throw new IllegalStateException("We have not been given a Window");
    }

    private static Configuration o0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f10 = configuration.fontScale;
            float f11 = configuration2.fontScale;
            if (f10 != f11) {
                configuration3.fontScale = f11;
            }
            int i10 = configuration.mcc;
            int i11 = configuration2.mcc;
            if (i10 != i11) {
                configuration3.mcc = i11;
            }
            int i12 = configuration.mnc;
            int i13 = configuration2.mnc;
            if (i12 != i13) {
                configuration3.mnc = i13;
            }
            int i14 = Build.VERSION.SDK_INT;
            l.a(configuration, configuration2, configuration3);
            int i15 = configuration.touchscreen;
            int i16 = configuration2.touchscreen;
            if (i15 != i16) {
                configuration3.touchscreen = i16;
            }
            int i17 = configuration.keyboard;
            int i18 = configuration2.keyboard;
            if (i17 != i18) {
                configuration3.keyboard = i18;
            }
            int i19 = configuration.keyboardHidden;
            int i20 = configuration2.keyboardHidden;
            if (i19 != i20) {
                configuration3.keyboardHidden = i20;
            }
            int i21 = configuration.navigation;
            int i22 = configuration2.navigation;
            if (i21 != i22) {
                configuration3.navigation = i22;
            }
            int i23 = configuration.navigationHidden;
            int i24 = configuration2.navigationHidden;
            if (i23 != i24) {
                configuration3.navigationHidden = i24;
            }
            int i25 = configuration.orientation;
            int i26 = configuration2.orientation;
            if (i25 != i26) {
                configuration3.orientation = i26;
            }
            int i27 = configuration.screenLayout & 15;
            int i28 = configuration2.screenLayout;
            if (i27 != (i28 & 15)) {
                configuration3.screenLayout |= i28 & 15;
            }
            int i29 = configuration.screenLayout & 192;
            int i30 = configuration2.screenLayout;
            if (i29 != (i30 & 192)) {
                configuration3.screenLayout |= i30 & 192;
            }
            int i31 = configuration.screenLayout & 48;
            int i32 = configuration2.screenLayout;
            if (i31 != (i32 & 48)) {
                configuration3.screenLayout |= i32 & 48;
            }
            int i33 = configuration.screenLayout & 768;
            int i34 = configuration2.screenLayout;
            if (i33 != (i34 & 768)) {
                configuration3.screenLayout |= i34 & 768;
            }
            if (i14 >= 26) {
                m.a(configuration, configuration2, configuration3);
            }
            int i35 = configuration.uiMode & 15;
            int i36 = configuration2.uiMode;
            if (i35 != (i36 & 15)) {
                configuration3.uiMode |= i36 & 15;
            }
            int i37 = configuration.uiMode & 48;
            int i38 = configuration2.uiMode;
            if (i37 != (i38 & 48)) {
                configuration3.uiMode |= i38 & 48;
            }
            int i39 = configuration.screenWidthDp;
            int i40 = configuration2.screenWidthDp;
            if (i39 != i40) {
                configuration3.screenWidthDp = i40;
            }
            int i41 = configuration.screenHeightDp;
            int i42 = configuration2.screenHeightDp;
            if (i41 != i42) {
                configuration3.screenHeightDp = i42;
            }
            int i43 = configuration.smallestScreenWidthDp;
            int i44 = configuration2.smallestScreenWidthDp;
            if (i43 != i44) {
                configuration3.smallestScreenWidthDp = i44;
            }
            j.b(configuration, configuration2, configuration3);
        }
        return configuration3;
    }

    private int q0(Context context) {
        int i10;
        if (!this.W && (this.f870j instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    i10 = 269221888;
                } else {
                    i10 = 786432;
                }
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f870j.getClass()), i10);
                if (activityInfo != null) {
                    this.V = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e10) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e10);
                this.V = 0;
            }
        }
        this.W = true;
        return this.V;
    }

    private q r0(Context context) {
        if (this.Y == null) {
            this.Y = new p(context);
        }
        return this.Y;
    }

    private q s0(Context context) {
        if (this.X == null) {
            this.X = new r(a0.a(context));
        }
        return this.X;
    }

    private void x0() {
        l0();
        if (this.G && this.f875o == null) {
            Object obj = this.f870j;
            if (obj instanceof Activity) {
                this.f875o = new b0((Activity) this.f870j, this.H);
            } else if (obj instanceof Dialog) {
                this.f875o = new b0((Dialog) this.f870j);
            }
            androidx.appcompat.app.a aVar = this.f875o;
            if (aVar != null) {
                aVar.r(this.f863c0);
            }
        }
    }

    private boolean y0(u uVar) {
        View view = uVar.f919i;
        if (view != null) {
            uVar.f918h = view;
            return true;
        } else if (uVar.f920j == null) {
            return false;
        } else {
            if (this.f880t == null) {
                this.f880t = new v();
            }
            View view2 = (View) uVar.a(this.f880t);
            uVar.f918h = view2;
            if (view2 != null) {
                return true;
            }
            return false;
        }
    }

    private boolean z0(u uVar) {
        uVar.d(p0());
        uVar.f917g = new t(uVar.f922l);
        uVar.f913c = 81;
        return true;
    }

    @Override // androidx.appcompat.app.g
    public void A(Bundle bundle) {
        l0();
    }

    @Override // androidx.appcompat.app.g
    public void B() {
        androidx.appcompat.app.a s10 = s();
        if (s10 != null) {
            s10.x(true);
        }
    }

    public boolean C0() {
        return this.f886z;
    }

    @Override // androidx.appcompat.app.g
    public void D() {
        T(true, false);
    }

    int D0(Context context, int i10) {
        if (i10 == -100) {
            return -1;
        }
        if (i10 != -1) {
            if (i10 != 0) {
                if (i10 != 1 && i10 != 2) {
                    if (i10 == 3) {
                        return r0(context).c();
                    }
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
            } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                return -1;
            } else {
                return s0(context).c();
            }
        }
        return i10;
    }

    @Override // androidx.appcompat.app.g
    public void E() {
        androidx.appcompat.app.a s10 = s();
        if (s10 != null) {
            s10.x(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean E0() {
        boolean z10 = this.O;
        this.O = false;
        u u02 = u0(0, false);
        if (u02 != null && u02.f925o) {
            if (!z10) {
                d0(u02, true);
            }
            return true;
        }
        androidx.appcompat.view.b bVar = this.f881u;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        androidx.appcompat.app.a s10 = s();
        if (s10 == null || !s10.g()) {
            return false;
        }
        return true;
    }

    boolean F0(int i10, KeyEvent keyEvent) {
        boolean z10 = true;
        if (i10 != 4) {
            if (i10 == 82) {
                G0(0, keyEvent);
                return true;
            }
        } else {
            if ((keyEvent.getFlags() & 128) == 0) {
                z10 = false;
            }
            this.O = z10;
        }
        return false;
    }

    @Override // androidx.appcompat.app.g
    public boolean H(int i10) {
        int S0 = S0(i10);
        if (this.K && S0 == 108) {
            return false;
        }
        if (this.G && S0 == 1) {
            this.G = false;
        }
        if (S0 != 1) {
            if (S0 != 2) {
                if (S0 != 5) {
                    if (S0 != 10) {
                        if (S0 != 108) {
                            if (S0 != 109) {
                                return this.f872l.requestFeature(S0);
                            }
                            Z0();
                            this.H = true;
                            return true;
                        }
                        Z0();
                        this.G = true;
                        return true;
                    }
                    Z0();
                    this.I = true;
                    return true;
                }
                Z0();
                this.F = true;
                return true;
            }
            Z0();
            this.E = true;
            return true;
        }
        Z0();
        this.K = true;
        return true;
    }

    boolean H0(int i10, KeyEvent keyEvent) {
        androidx.appcompat.app.a s10 = s();
        if (s10 != null && s10.o(i10, keyEvent)) {
            return true;
        }
        u uVar = this.N;
        if (uVar != null && P0(uVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            u uVar2 = this.N;
            if (uVar2 != null) {
                uVar2.f924n = true;
            }
            return true;
        }
        if (this.N == null) {
            u u02 = u0(0, true);
            Q0(u02, keyEvent);
            boolean P0 = P0(u02, keyEvent.getKeyCode(), keyEvent, 1);
            u02.f923m = false;
            if (P0) {
                return true;
            }
        }
        return false;
    }

    boolean I0(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            if (i10 == 82) {
                J0(0, keyEvent);
                return true;
            }
        } else if (E0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.g
    public void J(int i10) {
        l0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f871k).inflate(i10, viewGroup);
        this.f873m.c(this.f872l.getCallback());
    }

    @Override // androidx.appcompat.app.g
    public void K(View view) {
        l0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f873m.c(this.f872l.getCallback());
    }

    void K0(int i10) {
        androidx.appcompat.app.a s10;
        if (i10 == 108 && (s10 = s()) != null) {
            s10.h(true);
        }
    }

    @Override // androidx.appcompat.app.g
    public void L(View view, ViewGroup.LayoutParams layoutParams) {
        l0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f873m.c(this.f872l.getCallback());
    }

    void L0(int i10) {
        if (i10 == 108) {
            androidx.appcompat.app.a s10 = s();
            if (s10 != null) {
                s10.h(false);
            }
        } else if (i10 == 0) {
            u u02 = u0(i10, true);
            if (u02.f925o) {
                d0(u02, false);
            }
        }
    }

    @Override // androidx.appcompat.app.g
    public void M(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.M(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f868h0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.f869i0) != null) {
            n.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f869i0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f870j;
            if ((obj instanceof Activity) && ((Activity) obj).getWindow() != null) {
                this.f868h0 = n.a((Activity) this.f870j);
                d1();
            }
        }
        this.f868h0 = onBackInvokedDispatcher;
        d1();
    }

    @Override // androidx.appcompat.app.g
    public void N(Toolbar toolbar) {
        if (!(this.f870j instanceof Activity)) {
            return;
        }
        androidx.appcompat.app.a s10 = s();
        if (!(s10 instanceof b0)) {
            this.f876p = null;
            if (s10 != null) {
                s10.n();
            }
            this.f875o = null;
            if (toolbar != null) {
                y yVar = new y(toolbar, v0(), this.f873m);
                this.f875o = yVar;
                this.f873m.e(yVar.f962c);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.f873m.e(null);
            }
            u();
            return;
        }
        throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
    }

    @Override // androidx.appcompat.app.g
    public void O(int i10) {
        this.U = i10;
    }

    final androidx.appcompat.app.a O0() {
        return this.f875o;
    }

    @Override // androidx.appcompat.app.g
    public final void P(CharSequence charSequence) {
        this.f877q = charSequence;
        k0 k0Var = this.f878r;
        if (k0Var != null) {
            k0Var.setWindowTitle(charSequence);
        } else if (O0() != null) {
            O0().A(charSequence);
        } else {
            TextView textView = this.C;
            if (textView != null) {
                textView.setText(charSequence);
            }
        }
    }

    @Override // androidx.appcompat.app.g
    public androidx.appcompat.view.b Q(b.a aVar) {
        androidx.appcompat.app.e eVar;
        if (aVar != null) {
            androidx.appcompat.view.b bVar = this.f881u;
            if (bVar != null) {
                bVar.c();
            }
            i iVar = new i(aVar);
            androidx.appcompat.app.a s10 = s();
            if (s10 != null) {
                androidx.appcompat.view.b C = s10.C(iVar);
                this.f881u = C;
                if (C != null && (eVar = this.f874n) != null) {
                    eVar.onSupportActionModeStarted(C);
                }
            }
            if (this.f881u == null) {
                this.f881u = Y0(iVar);
            }
            d1();
            return this.f881u;
        }
        throw new IllegalArgumentException("ActionMode callback can not be null.");
    }

    void T0(Configuration configuration, androidx.core.os.k kVar) {
        l.d(configuration, kVar);
    }

    public boolean U() {
        return S(true);
    }

    void U0(androidx.core.os.k kVar) {
        l.c(kVar);
    }

    final boolean V0() {
        ViewGroup viewGroup;
        if (this.A && (viewGroup = this.B) != null && g1.T(viewGroup)) {
            return true;
        }
        return false;
    }

    androidx.core.os.k X(Context context) {
        androidx.core.os.k r10;
        if (Build.VERSION.SDK_INT >= 33 || (r10 = androidx.appcompat.app.g.r()) == null) {
            return null;
        }
        androidx.core.os.k t02 = t0(context.getApplicationContext().getResources().getConfiguration());
        androidx.core.os.k b10 = w.b(r10, t02);
        if (!b10.e()) {
            return b10;
        }
        return t02;
    }

    boolean X0() {
        if (this.f868h0 == null) {
            return false;
        }
        u u02 = u0(0, false);
        if ((u02 == null || !u02.f925o) && this.f881u == null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    androidx.appcompat.view.b Y0(androidx.appcompat.view.b.a r8) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.k.Y0(androidx.appcompat.view.b$a):androidx.appcompat.view.b");
    }

    void Z(int i10, u uVar, Menu menu) {
        if (menu == null) {
            if (uVar == null && i10 >= 0) {
                u[] uVarArr = this.M;
                if (i10 < uVarArr.length) {
                    uVar = uVarArr[i10];
                }
            }
            if (uVar != null) {
                menu = uVar.f920j;
            }
        }
        if ((uVar == null || uVar.f925o) && !this.R) {
            this.f873m.d(this.f872l.getCallback(), i10, menu);
        }
    }

    @Override // androidx.appcompat.view.menu.g.a
    public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
        u n02;
        Window.Callback w02 = w0();
        if (w02 != null && !this.R && (n02 = n0(gVar.F())) != null) {
            return w02.onMenuItemSelected(n02.f911a, menuItem);
        }
        return false;
    }

    void a0(androidx.appcompat.view.menu.g gVar) {
        if (this.L) {
            return;
        }
        this.L = true;
        this.f878r.l();
        Window.Callback w02 = w0();
        if (w02 != null && !this.R) {
            w02.onPanelClosed(108, gVar);
        }
        this.L = false;
    }

    @Override // androidx.appcompat.view.menu.g.a
    public void b(androidx.appcompat.view.menu.g gVar) {
        R0(true);
    }

    void c0(int i10) {
        d0(u0(i10, true), true);
    }

    void d0(u uVar, boolean z10) {
        ViewGroup viewGroup;
        k0 k0Var;
        if (z10 && uVar.f911a == 0 && (k0Var = this.f878r) != null && k0Var.e()) {
            a0(uVar.f920j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f871k.getSystemService("window");
        if (windowManager != null && uVar.f925o && (viewGroup = uVar.f917g) != null) {
            windowManager.removeView(viewGroup);
            if (z10) {
                Z(uVar.f911a, uVar, null);
            }
        }
        uVar.f923m = false;
        uVar.f924n = false;
        uVar.f925o = false;
        uVar.f918h = null;
        uVar.f927q = true;
        if (this.N == uVar) {
            this.N = null;
        }
        if (uVar.f911a == 0) {
            d1();
        }
    }

    void d1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean X0 = X0();
            if (X0 && this.f869i0 == null) {
                this.f869i0 = n.b(this.f868h0, this);
            } else if (!X0 && (onBackInvokedCallback = this.f869i0) != null) {
                n.c(this.f868h0, onBackInvokedCallback);
            }
        }
    }

    @Override // androidx.appcompat.app.g
    public void e(View view, ViewGroup.LayoutParams layoutParams) {
        l0();
        ((ViewGroup) this.B.findViewById(16908290)).addView(view, layoutParams);
        this.f873m.c(this.f872l.getCallback());
    }

    final int f1(t3 t3Var, Rect rect) {
        int i10;
        boolean z10;
        int j10;
        int k10;
        boolean z11;
        int i11 = 0;
        if (t3Var != null) {
            i10 = t3Var.l();
        } else if (rect != null) {
            i10 = rect.top;
        } else {
            i10 = 0;
        }
        ActionBarContextView actionBarContextView = this.f882v;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f882v.getLayoutParams();
            boolean z12 = true;
            if (this.f882v.isShown()) {
                if (this.f864d0 == null) {
                    this.f864d0 = new Rect();
                    this.f865e0 = new Rect();
                }
                Rect rect2 = this.f864d0;
                Rect rect3 = this.f865e0;
                if (t3Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(t3Var.j(), t3Var.l(), t3Var.k(), t3Var.i());
                }
                b2.a(this.B, rect2, rect3);
                int i12 = rect2.top;
                int i13 = rect2.left;
                int i14 = rect2.right;
                t3 I = g1.I(this.B);
                if (I == null) {
                    j10 = 0;
                } else {
                    j10 = I.j();
                }
                if (I == null) {
                    k10 = 0;
                } else {
                    k10 = I.k();
                }
                if (marginLayoutParams.topMargin == i12 && marginLayoutParams.leftMargin == i13 && marginLayoutParams.rightMargin == i14) {
                    z11 = false;
                } else {
                    marginLayoutParams.topMargin = i12;
                    marginLayoutParams.leftMargin = i13;
                    marginLayoutParams.rightMargin = i14;
                    z11 = true;
                }
                if (i12 > 0 && this.D == null) {
                    View view = new View(this.f871k);
                    this.D = view;
                    view.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = j10;
                    layoutParams.rightMargin = k10;
                    this.B.addView(this.D, -1, layoutParams);
                } else {
                    View view2 = this.D;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i15 = marginLayoutParams2.height;
                        int i16 = marginLayoutParams.topMargin;
                        if (i15 != i16 || marginLayoutParams2.leftMargin != j10 || marginLayoutParams2.rightMargin != k10) {
                            marginLayoutParams2.height = i16;
                            marginLayoutParams2.leftMargin = j10;
                            marginLayoutParams2.rightMargin = k10;
                            this.D.setLayoutParams(marginLayoutParams2);
                        }
                    }
                }
                View view3 = this.D;
                if (view3 == null) {
                    z12 = false;
                }
                if (z12 && view3.getVisibility() != 0) {
                    g1(this.D);
                }
                if (!this.I && z12) {
                    i10 = 0;
                }
                z10 = z12;
                z12 = z11;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z10 = false;
            } else {
                z10 = false;
                z12 = false;
            }
            if (z12) {
                this.f882v.setLayoutParams(marginLayoutParams);
            }
        } else {
            z10 = false;
        }
        View view4 = this.D;
        if (view4 != null) {
            if (!z10) {
                i11 = 8;
            }
            view4.setVisibility(i11);
        }
        return i10;
    }

    @Override // androidx.appcompat.app.g
    public Context g(Context context) {
        Configuration configuration;
        boolean z10 = true;
        this.P = true;
        int D0 = D0(context, Y());
        if (androidx.appcompat.app.g.v(context)) {
            androidx.appcompat.app.g.R(context);
        }
        androidx.core.os.k X = X(context);
        if (f860n0 && (context instanceof ContextThemeWrapper)) {
            try {
                s.a((ContextThemeWrapper) context, e0(context, D0, X, null, false));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof androidx.appcompat.view.d) {
            try {
                ((androidx.appcompat.view.d) context).a(e0(context, D0, X, null, false));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f859m0) {
            return super.g(context);
        }
        Configuration configuration2 = new Configuration();
        configuration2.uiMode = -1;
        configuration2.fontScale = 0.0f;
        Configuration configuration3 = j.a(context, configuration2).getResources().getConfiguration();
        Configuration configuration4 = context.getResources().getConfiguration();
        configuration3.uiMode = configuration4.uiMode;
        if (!configuration3.equals(configuration4)) {
            configuration = o0(configuration3, configuration4);
        } else {
            configuration = null;
        }
        Configuration e02 = e0(context, D0, X, configuration, true);
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, R$style.Theme_AppCompat_Empty);
        dVar.a(e02);
        boolean z11 = false;
        try {
            if (context.getTheme() == null) {
                z10 = false;
            }
            z11 = z10;
        } catch (NullPointerException unused3) {
        }
        if (z11) {
            h.f.a(dVar.getTheme());
        }
        return super.g(dVar);
    }

    public View g0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z10;
        boolean z11 = false;
        if (this.f866f0 == null) {
            String string = this.f871k.obtainStyledAttributes(R$styleable.AppCompatTheme).getString(R$styleable.AppCompatTheme_viewInflaterClass);
            if (string == null) {
                this.f866f0 = new androidx.appcompat.app.r();
            } else {
                try {
                    this.f866f0 = (androidx.appcompat.app.r) this.f871k.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th2) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th2);
                    this.f866f0 = new androidx.appcompat.app.r();
                }
            }
        }
        boolean z12 = f857k0;
        if (z12) {
            if (this.f867g0 == null) {
                this.f867g0 = new androidx.appcompat.app.v();
            }
            if (this.f867g0.a(attributeSet)) {
                z10 = true;
                return this.f866f0.r(view, str, context, attributeSet, z10, z12, true, a2.d());
            } else if (attributeSet instanceof XmlPullParser) {
                if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    z11 = true;
                }
            } else {
                z11 = W0((ViewParent) view);
            }
        }
        z10 = z11;
        return this.f866f0.r(view, str, context, attributeSet, z10, z12, true, a2.d());
    }

    void h0() {
        androidx.appcompat.view.menu.g gVar;
        k0 k0Var = this.f878r;
        if (k0Var != null) {
            k0Var.l();
        }
        if (this.f883w != null) {
            this.f872l.getDecorView().removeCallbacks(this.f884x);
            if (this.f883w.isShowing()) {
                try {
                    this.f883w.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f883w = null;
        }
        k0();
        u u02 = u0(0, false);
        if (u02 != null && (gVar = u02.f920j) != null) {
            gVar.close();
        }
    }

    boolean i0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f870j;
        boolean z10 = true;
        if (((obj instanceof y.a) || (obj instanceof androidx.appcompat.app.p)) && (decorView = this.f872l.getDecorView()) != null && androidx.core.view.y.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f873m.b(this.f872l.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() != 0) {
            z10 = false;
        }
        if (z10) {
            return F0(keyCode, keyEvent);
        }
        return I0(keyCode, keyEvent);
    }

    @Override // androidx.appcompat.app.g
    public <T extends View> T j(int i10) {
        l0();
        return (T) this.f872l.findViewById(i10);
    }

    void j0(int i10) {
        u u02;
        u u03 = u0(i10, true);
        if (u03.f920j != null) {
            Bundle bundle = new Bundle();
            u03.f920j.T(bundle);
            if (bundle.size() > 0) {
                u03.f929s = bundle;
            }
            u03.f920j.h0();
            u03.f920j.clear();
        }
        u03.f928r = true;
        u03.f927q = true;
        if ((i10 == 108 || i10 == 0) && this.f878r != null && (u02 = u0(0, false)) != null) {
            u02.f923m = false;
            Q0(u02, null);
        }
    }

    void k0() {
        z2 z2Var = this.f885y;
        if (z2Var != null) {
            z2Var.c();
        }
    }

    @Override // androidx.appcompat.app.g
    public Context l() {
        return this.f871k;
    }

    @Override // androidx.appcompat.app.g
    public final b.InterfaceC0017b n() {
        return new f();
    }

    u n0(Menu menu) {
        int i10;
        u[] uVarArr = this.M;
        if (uVarArr != null) {
            i10 = uVarArr.length;
        } else {
            i10 = 0;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            u uVar = uVarArr[i11];
            if (uVar != null && uVar.f920j == menu) {
                return uVar;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.g
    public int o() {
        return this.T;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return g0(view, str, context, attributeSet);
    }

    final Context p0() {
        Context context;
        androidx.appcompat.app.a s10 = s();
        if (s10 != null) {
            context = s10.j();
        } else {
            context = null;
        }
        if (context == null) {
            return this.f871k;
        }
        return context;
    }

    @Override // androidx.appcompat.app.g
    public MenuInflater q() {
        Context context;
        if (this.f876p == null) {
            x0();
            androidx.appcompat.app.a aVar = this.f875o;
            if (aVar != null) {
                context = aVar.j();
            } else {
                context = this.f871k;
            }
            this.f876p = new androidx.appcompat.view.g(context);
        }
        return this.f876p;
    }

    @Override // androidx.appcompat.app.g
    public androidx.appcompat.app.a s() {
        x0();
        return this.f875o;
    }

    @Override // androidx.appcompat.app.g
    public void t() {
        LayoutInflater from = LayoutInflater.from(this.f871k);
        if (from.getFactory() == null) {
            androidx.core.view.z.a(from, this);
        } else if (!(from.getFactory2() instanceof k)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    androidx.core.os.k t0(Configuration configuration) {
        return l.b(configuration);
    }

    @Override // androidx.appcompat.app.g
    public void u() {
        if (O0() != null && !s().l()) {
            B0(0);
        }
    }

    protected u u0(int i10, boolean z10) {
        u[] uVarArr = this.M;
        if (uVarArr == null || uVarArr.length <= i10) {
            u[] uVarArr2 = new u[i10 + 1];
            if (uVarArr != null) {
                System.arraycopy(uVarArr, 0, uVarArr2, 0, uVarArr.length);
            }
            this.M = uVarArr2;
            uVarArr = uVarArr2;
        }
        u uVar = uVarArr[i10];
        if (uVar == null) {
            u uVar2 = new u(i10);
            uVarArr[i10] = uVar2;
            return uVar2;
        }
        return uVar;
    }

    final CharSequence v0() {
        Object obj = this.f870j;
        if (obj instanceof Activity) {
            return ((Activity) obj).getTitle();
        }
        return this.f877q;
    }

    final Window.Callback w0() {
        return this.f872l.getCallback();
    }

    @Override // androidx.appcompat.app.g
    public void x(Configuration configuration) {
        androidx.appcompat.app.a s10;
        if (this.G && this.A && (s10 = s()) != null) {
            s10.m(configuration);
        }
        androidx.appcompat.widget.j.b().g(this.f871k);
        this.S = new Configuration(this.f871k.getResources().getConfiguration());
        T(false, false);
    }

    @Override // androidx.appcompat.app.g
    public void y(Bundle bundle) {
        String str;
        this.P = true;
        S(false);
        m0();
        Object obj = this.f870j;
        if (obj instanceof Activity) {
            try {
                str = androidx.core.app.j.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                androidx.appcompat.app.a O0 = O0();
                if (O0 == null) {
                    this.f863c0 = true;
                } else {
                    O0.r(true);
                }
            }
            androidx.appcompat.app.g.d(this);
        }
        this.S = new Configuration(this.f871k.getResources().getConfiguration());
        this.Q = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    @Override // androidx.appcompat.app.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void z() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f870j
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L9
            androidx.appcompat.app.g.F(r3)
        L9:
            boolean r0 = r3.Z
            if (r0 == 0) goto L18
            android.view.Window r0 = r3.f872l
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.f862b0
            r0.removeCallbacks(r1)
        L18:
            r0 = 1
            r3.R = r0
            int r0 = r3.T
            r1 = -100
            if (r0 == r1) goto L45
            java.lang.Object r0 = r3.f870j
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L45
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L45
            androidx.collection.h<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.k.f856j0
            java.lang.Object r1 = r3.f870j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.T
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L54
        L45:
            androidx.collection.h<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.k.f856j0
            java.lang.Object r1 = r3.f870j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L54:
            androidx.appcompat.app.a r0 = r3.f875o
            if (r0 == 0) goto L5b
            r0.n()
        L5b:
            r3.b0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.k.z():void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(Dialog dialog, androidx.appcompat.app.e eVar) {
        this(dialog.getContext(), dialog.getWindow(), eVar, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private k(Context context, Window window, androidx.appcompat.app.e eVar, Object obj) {
        androidx.collection.h<String, Integer> hVar;
        Integer num;
        androidx.appcompat.app.d a12;
        this.f885y = null;
        this.f886z = true;
        this.T = -100;
        this.f862b0 = new a();
        this.f871k = context;
        this.f874n = eVar;
        this.f870j = obj;
        if (this.T == -100 && (obj instanceof Dialog) && (a12 = a1()) != null) {
            this.T = a12.getDelegate().o();
        }
        if (this.T == -100 && (num = (hVar = f856j0).get(obj.getClass().getName())) != null) {
            this.T = num.intValue();
            hVar.remove(obj.getClass().getName());
        }
        if (window != null) {
            W(window);
        }
        androidx.appcompat.widget.j.h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppCompatDelegateImpl.java */
    /* loaded from: classes.dex */
    public class c implements ContentFrameLayout.a {
        c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            k.this.h0();
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }
    }

    @Override // androidx.appcompat.app.g
    public void C(Bundle bundle) {
    }

    void M0(ViewGroup viewGroup) {
    }
}
