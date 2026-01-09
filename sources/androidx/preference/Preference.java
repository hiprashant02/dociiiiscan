package androidx.preference;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.core.view.accessibility.y;
import androidx.preference.k;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
/* loaded from: classes.dex */
public class Preference implements Comparable<Preference> {
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private int F;
    private int G;
    private c H;
    private List<Preference> I;
    private PreferenceGroup J;
    private boolean K;
    private boolean L;
    private f M;
    private g N;
    private final View.OnClickListener O;

    /* renamed from: a  reason: collision with root package name */
    private final Context f5858a;

    /* renamed from: b  reason: collision with root package name */
    private k f5859b;

    /* renamed from: c  reason: collision with root package name */
    private long f5860c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f5861d;

    /* renamed from: e  reason: collision with root package name */
    private d f5862e;

    /* renamed from: f  reason: collision with root package name */
    private e f5863f;

    /* renamed from: g  reason: collision with root package name */
    private int f5864g;

    /* renamed from: h  reason: collision with root package name */
    private int f5865h;

    /* renamed from: i  reason: collision with root package name */
    private CharSequence f5866i;

    /* renamed from: j  reason: collision with root package name */
    private CharSequence f5867j;

    /* renamed from: k  reason: collision with root package name */
    private int f5868k;

    /* renamed from: l  reason: collision with root package name */
    private Drawable f5869l;

    /* renamed from: m  reason: collision with root package name */
    private String f5870m;

    /* renamed from: n  reason: collision with root package name */
    private Intent f5871n;

    /* renamed from: o  reason: collision with root package name */
    private String f5872o;

    /* renamed from: p  reason: collision with root package name */
    private Bundle f5873p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f5874q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f5875r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f5876s;

    /* renamed from: t  reason: collision with root package name */
    private String f5877t;

    /* renamed from: u  reason: collision with root package name */
    private Object f5878u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f5879v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f5880w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f5881x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f5882y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f5883z;

    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Preference.this.e0(view);
        }
    }

    /* loaded from: classes.dex */
    public static class b extends AbsSavedState {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* loaded from: classes.dex */
        class a implements Parcelable.Creator<b> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(Parcel parcel) {
            super(parcel);
        }

        public b(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface c {
        void a(Preference preference);

        void c(Preference preference);

        void f(Preference preference);
    }

    /* loaded from: classes.dex */
    public interface d {
        boolean a(Preference preference, Object obj);
    }

    /* loaded from: classes.dex */
    public interface e {
        boolean a(Preference preference);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class f implements View.OnCreateContextMenuListener, MenuItem.OnMenuItemClickListener {

        /* renamed from: a  reason: collision with root package name */
        private final Preference f5885a;

        f(Preference preference) {
            this.f5885a = preference;
        }

        @Override // android.view.View.OnCreateContextMenuListener
        public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            CharSequence C = this.f5885a.C();
            if (this.f5885a.H() && !TextUtils.isEmpty(C)) {
                contextMenu.setHeaderTitle(C);
                contextMenu.add(0, 0, 0, R$string.copy).setOnMenuItemClickListener(this);
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            CharSequence C = this.f5885a.C();
            ((ClipboardManager) this.f5885a.k().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Preference", C));
            Toast.makeText(this.f5885a.k(), this.f5885a.k().getString(R$string.preference_copied, C), 0).show();
            return true;
        }
    }

    /* loaded from: classes.dex */
    public interface g<T extends Preference> {
        CharSequence a(T t10);
    }

    public Preference(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f5864g = Integer.MAX_VALUE;
        this.f5865h = 0;
        this.f5874q = true;
        this.f5875r = true;
        this.f5876s = true;
        this.f5879v = true;
        this.f5880w = true;
        this.f5881x = true;
        this.f5882y = true;
        this.f5883z = true;
        this.B = true;
        this.E = true;
        int i12 = R$layout.preference;
        this.F = i12;
        this.O = new a();
        this.f5858a = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Preference, i10, i11);
        this.f5868k = androidx.core.content.res.l.l(obtainStyledAttributes, R$styleable.Preference_icon, R$styleable.Preference_android_icon, 0);
        this.f5870m = androidx.core.content.res.l.m(obtainStyledAttributes, R$styleable.Preference_key, R$styleable.Preference_android_key);
        this.f5866i = androidx.core.content.res.l.n(obtainStyledAttributes, R$styleable.Preference_title, R$styleable.Preference_android_title);
        this.f5867j = androidx.core.content.res.l.n(obtainStyledAttributes, R$styleable.Preference_summary, R$styleable.Preference_android_summary);
        this.f5864g = androidx.core.content.res.l.d(obtainStyledAttributes, R$styleable.Preference_order, R$styleable.Preference_android_order, Integer.MAX_VALUE);
        this.f5872o = androidx.core.content.res.l.m(obtainStyledAttributes, R$styleable.Preference_fragment, R$styleable.Preference_android_fragment);
        this.F = androidx.core.content.res.l.l(obtainStyledAttributes, R$styleable.Preference_layout, R$styleable.Preference_android_layout, i12);
        this.G = androidx.core.content.res.l.l(obtainStyledAttributes, R$styleable.Preference_widgetLayout, R$styleable.Preference_android_widgetLayout, 0);
        this.f5874q = androidx.core.content.res.l.b(obtainStyledAttributes, R$styleable.Preference_enabled, R$styleable.Preference_android_enabled, true);
        this.f5875r = androidx.core.content.res.l.b(obtainStyledAttributes, R$styleable.Preference_selectable, R$styleable.Preference_android_selectable, true);
        this.f5876s = androidx.core.content.res.l.b(obtainStyledAttributes, R$styleable.Preference_persistent, R$styleable.Preference_android_persistent, true);
        this.f5877t = androidx.core.content.res.l.m(obtainStyledAttributes, R$styleable.Preference_dependency, R$styleable.Preference_android_dependency);
        int i13 = R$styleable.Preference_allowDividerAbove;
        this.f5882y = androidx.core.content.res.l.b(obtainStyledAttributes, i13, i13, this.f5875r);
        int i14 = R$styleable.Preference_allowDividerBelow;
        this.f5883z = androidx.core.content.res.l.b(obtainStyledAttributes, i14, i14, this.f5875r);
        int i15 = R$styleable.Preference_defaultValue;
        if (obtainStyledAttributes.hasValue(i15)) {
            this.f5878u = W(obtainStyledAttributes, i15);
        } else {
            int i16 = R$styleable.Preference_android_defaultValue;
            if (obtainStyledAttributes.hasValue(i16)) {
                this.f5878u = W(obtainStyledAttributes, i16);
            }
        }
        this.E = androidx.core.content.res.l.b(obtainStyledAttributes, R$styleable.Preference_shouldDisableView, R$styleable.Preference_android_shouldDisableView, true);
        int i17 = R$styleable.Preference_singleLineTitle;
        boolean hasValue = obtainStyledAttributes.hasValue(i17);
        this.A = hasValue;
        if (hasValue) {
            this.B = androidx.core.content.res.l.b(obtainStyledAttributes, i17, R$styleable.Preference_android_singleLineTitle, true);
        }
        this.C = androidx.core.content.res.l.b(obtainStyledAttributes, R$styleable.Preference_iconSpaceReserved, R$styleable.Preference_android_iconSpaceReserved, false);
        int i18 = R$styleable.Preference_isPreferenceVisible;
        this.f5881x = androidx.core.content.res.l.b(obtainStyledAttributes, i18, i18, true);
        int i19 = R$styleable.Preference_enableCopying;
        this.D = androidx.core.content.res.l.b(obtainStyledAttributes, i19, i19, false);
        obtainStyledAttributes.recycle();
    }

    private void H0(SharedPreferences.Editor editor) {
        if (this.f5859b.r()) {
            editor.apply();
        }
    }

    private void I0() {
        Preference j10;
        String str = this.f5877t;
        if (str != null && (j10 = j(str)) != null) {
            j10.J0(this);
        }
    }

    private void J0(Preference preference) {
        List<Preference> list = this.I;
        if (list != null) {
            list.remove(preference);
        }
    }

    private void i() {
        z();
        if (G0() && B().contains(this.f5870m)) {
            c0(true, null);
            return;
        }
        Object obj = this.f5878u;
        if (obj != null) {
            c0(false, obj);
        }
    }

    private void j0() {
        if (TextUtils.isEmpty(this.f5877t)) {
            return;
        }
        Preference j10 = j(this.f5877t);
        if (j10 != null) {
            j10.k0(this);
            return;
        }
        throw new IllegalStateException("Dependency \"" + this.f5877t + "\" not found for preference \"" + this.f5870m + "\" (title: \"" + ((Object) this.f5866i) + "\"");
    }

    private void k0(Preference preference) {
        if (this.I == null) {
            this.I = new ArrayList();
        }
        this.I.add(preference);
        preference.U(this, F0());
    }

    private void o0(View view, boolean z10) {
        view.setEnabled(z10);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                o0(viewGroup.getChildAt(childCount), z10);
            }
        }
    }

    public k A() {
        return this.f5859b;
    }

    public final void A0(g gVar) {
        this.N = gVar;
        M();
    }

    public SharedPreferences B() {
        if (this.f5859b != null) {
            z();
            return this.f5859b.j();
        }
        return null;
    }

    public void B0(int i10) {
        C0(this.f5858a.getString(i10));
    }

    public CharSequence C() {
        if (D() != null) {
            return D().a(this);
        }
        return this.f5867j;
    }

    public void C0(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.f5866i)) {
            this.f5866i = charSequence;
            M();
        }
    }

    public final g D() {
        return this.N;
    }

    public final void D0(boolean z10) {
        if (this.f5881x != z10) {
            this.f5881x = z10;
            c cVar = this.H;
            if (cVar != null) {
                cVar.a(this);
            }
        }
    }

    public CharSequence E() {
        return this.f5866i;
    }

    public void E0(int i10) {
        this.G = i10;
    }

    public final int F() {
        return this.G;
    }

    public boolean F0() {
        return !I();
    }

    public boolean G() {
        return !TextUtils.isEmpty(this.f5870m);
    }

    protected boolean G0() {
        if (this.f5859b != null && J() && G()) {
            return true;
        }
        return false;
    }

    public boolean H() {
        return this.D;
    }

    public boolean I() {
        if (this.f5874q && this.f5879v && this.f5880w) {
            return true;
        }
        return false;
    }

    public boolean J() {
        return this.f5876s;
    }

    public boolean K() {
        return this.f5875r;
    }

    public final boolean L() {
        return this.f5881x;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void M() {
        c cVar = this.H;
        if (cVar != null) {
            cVar.c(this);
        }
    }

    public void N(boolean z10) {
        List<Preference> list = this.I;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            list.get(i10).U(this, z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void O() {
        c cVar = this.H;
        if (cVar != null) {
            cVar.f(this);
        }
    }

    public void P() {
        j0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Q(k kVar) {
        this.f5859b = kVar;
        if (!this.f5861d) {
            this.f5860c = kVar.d();
        }
        i();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void R(k kVar, long j10) {
        this.f5860c = j10;
        this.f5861d = true;
        try {
            Q(kVar);
        } finally {
            this.f5861d = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void S(androidx.preference.m r9) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.preference.Preference.S(androidx.preference.m):void");
    }

    public void U(Preference preference, boolean z10) {
        if (this.f5879v == z10) {
            this.f5879v = !z10;
            N(F0());
            M();
        }
    }

    public void V() {
        I0();
        this.K = true;
    }

    protected Object W(TypedArray typedArray, int i10) {
        return null;
    }

    public void Y(Preference preference, boolean z10) {
        if (this.f5880w == z10) {
            this.f5880w = !z10;
            N(F0());
            M();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Z(Parcelable parcelable) {
        this.L = true;
        if (parcelable != AbsSavedState.EMPTY_STATE && parcelable != null) {
            throw new IllegalArgumentException("Wrong state class -- expecting Preference State");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Parcelable a0() {
        this.L = true;
        return AbsSavedState.EMPTY_STATE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(PreferenceGroup preferenceGroup) {
        if (preferenceGroup != null && this.J != null) {
            throw new IllegalStateException("This preference already has a parent. You must remove the existing parent before assigning a new one.");
        }
        this.J = preferenceGroup;
    }

    @Deprecated
    protected void c0(boolean z10, Object obj) {
        b0(obj);
    }

    public boolean d(Object obj) {
        d dVar = this.f5862e;
        if (dVar != null && !dVar.a(this, obj)) {
            return false;
        }
        return true;
    }

    public void d0() {
        k.c f10;
        if (I() && K()) {
            T();
            e eVar = this.f5863f;
            if (eVar != null && eVar.a(this)) {
                return;
            }
            k A = A();
            if ((A == null || (f10 = A.f()) == null || !f10.p(this)) && this.f5871n != null) {
                k().startActivity(this.f5871n);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void e() {
        this.K = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e0(View view) {
        d0();
    }

    @Override // java.lang.Comparable
    /* renamed from: f */
    public int compareTo(Preference preference) {
        int i10 = this.f5864g;
        int i11 = preference.f5864g;
        if (i10 != i11) {
            return i10 - i11;
        }
        CharSequence charSequence = this.f5866i;
        CharSequence charSequence2 = preference.f5866i;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference.f5866i.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean f0(boolean z10) {
        if (!G0()) {
            return false;
        }
        if (z10 == v(!z10)) {
            return true;
        }
        z();
        SharedPreferences.Editor c10 = this.f5859b.c();
        c10.putBoolean(this.f5870m, z10);
        H0(c10);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(Bundle bundle) {
        Parcelable parcelable;
        if (G() && (parcelable = bundle.getParcelable(this.f5870m)) != null) {
            this.L = false;
            Z(parcelable);
            if (!this.L) {
                throw new IllegalStateException("Derived class did not call super.onRestoreInstanceState()");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean g0(int i10) {
        if (!G0()) {
            return false;
        }
        if (i10 == w(~i10)) {
            return true;
        }
        z();
        SharedPreferences.Editor c10 = this.f5859b.c();
        c10.putInt(this.f5870m, i10);
        H0(c10);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(Bundle bundle) {
        if (G()) {
            this.L = false;
            Parcelable a02 = a0();
            if (this.L) {
                if (a02 != null) {
                    bundle.putParcelable(this.f5870m, a02);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Derived class did not call super.onSaveInstanceState()");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean h0(String str) {
        if (!G0()) {
            return false;
        }
        if (TextUtils.equals(str, x(null))) {
            return true;
        }
        z();
        SharedPreferences.Editor c10 = this.f5859b.c();
        c10.putString(this.f5870m, str);
        H0(c10);
        return true;
    }

    public boolean i0(Set<String> set) {
        if (!G0()) {
            return false;
        }
        if (set.equals(y(null))) {
            return true;
        }
        z();
        SharedPreferences.Editor c10 = this.f5859b.c();
        c10.putStringSet(this.f5870m, set);
        H0(c10);
        return true;
    }

    protected <T extends Preference> T j(String str) {
        k kVar = this.f5859b;
        if (kVar == null) {
            return null;
        }
        return (T) kVar.a(str);
    }

    public Context k() {
        return this.f5858a;
    }

    public Bundle l() {
        if (this.f5873p == null) {
            this.f5873p = new Bundle();
        }
        return this.f5873p;
    }

    public void l0(Bundle bundle) {
        g(bundle);
    }

    StringBuilder m() {
        StringBuilder sb2 = new StringBuilder();
        CharSequence E = E();
        if (!TextUtils.isEmpty(E)) {
            sb2.append(E);
            sb2.append(' ');
        }
        CharSequence C = C();
        if (!TextUtils.isEmpty(C)) {
            sb2.append(C);
            sb2.append(' ');
        }
        if (sb2.length() > 0) {
            sb2.setLength(sb2.length() - 1);
        }
        return sb2;
    }

    public void m0(Bundle bundle) {
        h(bundle);
    }

    public String n() {
        return this.f5872o;
    }

    public void n0(boolean z10) {
        if (this.f5874q != z10) {
            this.f5874q = z10;
            N(F0());
            M();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long o() {
        return this.f5860c;
    }

    public Intent p() {
        return this.f5871n;
    }

    public void p0(int i10) {
        q0(g.a.b(this.f5858a, i10));
        this.f5868k = i10;
    }

    public String q() {
        return this.f5870m;
    }

    public void q0(Drawable drawable) {
        if (this.f5869l != drawable) {
            this.f5869l = drawable;
            this.f5868k = 0;
            M();
        }
    }

    public final int r() {
        return this.F;
    }

    public void r0(Intent intent) {
        this.f5871n = intent;
    }

    public d s() {
        return this.f5862e;
    }

    public void s0(int i10) {
        this.F = i10;
    }

    public int t() {
        return this.f5864g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void t0(c cVar) {
        this.H = cVar;
    }

    public String toString() {
        return m().toString();
    }

    public PreferenceGroup u() {
        return this.J;
    }

    public void u0(d dVar) {
        this.f5862e = dVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean v(boolean z10) {
        if (!G0()) {
            return z10;
        }
        z();
        return this.f5859b.j().getBoolean(this.f5870m, z10);
    }

    public void v0(e eVar) {
        this.f5863f = eVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int w(int i10) {
        if (!G0()) {
            return i10;
        }
        z();
        return this.f5859b.j().getInt(this.f5870m, i10);
    }

    public void w0(int i10) {
        if (i10 != this.f5864g) {
            this.f5864g = i10;
            O();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String x(String str) {
        if (!G0()) {
            return str;
        }
        z();
        return this.f5859b.j().getString(this.f5870m, str);
    }

    public void x0(boolean z10) {
        this.f5876s = z10;
    }

    public Set<String> y(Set<String> set) {
        if (!G0()) {
            return set;
        }
        z();
        return this.f5859b.j().getStringSet(this.f5870m, set);
    }

    public void y0(int i10) {
        z0(this.f5858a.getString(i10));
    }

    public androidx.preference.e z() {
        k kVar = this.f5859b;
        if (kVar != null) {
            kVar.h();
        }
        return null;
    }

    public void z0(CharSequence charSequence) {
        if (D() == null) {
            if (!TextUtils.equals(this.f5867j, charSequence)) {
                this.f5867j = charSequence;
                M();
                return;
            }
            return;
        }
        throw new IllegalStateException("Preference already has a SummaryProvider set.");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void T() {
    }

    @Deprecated
    public void X(y yVar) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b0(Object obj) {
    }

    public Preference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.core.content.res.l.a(context, R$attr.preferenceStyle, 16842894));
    }

    public Preference(Context context) {
        this(context, null);
    }
}
