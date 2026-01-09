package androidx.preference;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import androidx.preference.DialogPreference;
import androidx.preference.PreferenceGroup;
import androidx.preference.k;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
/* compiled from: PreferenceFragmentCompat.java */
/* loaded from: classes.dex */
public abstract class h extends Fragment implements k.c, k.a, k.b, DialogPreference.a {

    /* renamed from: b  reason: collision with root package name */
    private k f5920b;

    /* renamed from: c  reason: collision with root package name */
    RecyclerView f5921c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f5922d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f5923e;

    /* renamed from: g  reason: collision with root package name */
    private Runnable f5925g;

    /* renamed from: a  reason: collision with root package name */
    private final d f5919a = new d();

    /* renamed from: f  reason: collision with root package name */
    private int f5924f = R$layout.preference_list_fragment;

    /* renamed from: h  reason: collision with root package name */
    private final Handler f5926h = new a(Looper.getMainLooper());

    /* renamed from: i  reason: collision with root package name */
    private final Runnable f5927i = new b();

    /* compiled from: PreferenceFragmentCompat.java */
    /* loaded from: classes.dex */
    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                h.this.r();
            }
        }
    }

    /* compiled from: PreferenceFragmentCompat.java */
    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = h.this.f5921c;
            recyclerView.focusableViewAvailable(recyclerView);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreferenceFragmentCompat.java */
    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Preference f5930a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5931b;

        c(Preference preference, String str) {
            this.f5930a = preference;
            this.f5931b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int h10;
            RecyclerView.Adapter adapter = h.this.f5921c.getAdapter();
            if (!(adapter instanceof PreferenceGroup.c)) {
                if (adapter == null) {
                    return;
                }
                throw new IllegalStateException("Adapter must implement PreferencePositionCallback");
            }
            Preference preference = this.f5930a;
            if (preference != null) {
                h10 = ((PreferenceGroup.c) adapter).b(preference);
            } else {
                h10 = ((PreferenceGroup.c) adapter).h(this.f5931b);
            }
            if (h10 != -1) {
                h.this.f5921c.t1(h10);
            } else {
                adapter.registerAdapterDataObserver(new C0088h(adapter, h.this.f5921c, this.f5930a, this.f5931b));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PreferenceFragmentCompat.java */
    /* loaded from: classes.dex */
    public class d extends RecyclerView.n {

        /* renamed from: a  reason: collision with root package name */
        private Drawable f5933a;

        /* renamed from: b  reason: collision with root package name */
        private int f5934b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f5935c = true;

        d() {
        }

        private boolean i(View view, RecyclerView recyclerView) {
            boolean z10;
            RecyclerView.e0 k02 = recyclerView.k0(view);
            boolean z11 = false;
            if ((k02 instanceof m) && ((m) k02).e()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                return false;
            }
            boolean z12 = this.f5935c;
            int indexOfChild = recyclerView.indexOfChild(view);
            if (indexOfChild < recyclerView.getChildCount() - 1) {
                RecyclerView.e0 k03 = recyclerView.k0(recyclerView.getChildAt(indexOfChild + 1));
                if ((k03 instanceof m) && ((m) k03).d()) {
                    z11 = true;
                }
                return z11;
            }
            return z12;
        }

        public void f(boolean z10) {
            this.f5935c = z10;
        }

        public void g(Drawable drawable) {
            if (drawable != null) {
                this.f5934b = drawable.getIntrinsicHeight();
            } else {
                this.f5934b = 0;
            }
            this.f5933a = drawable;
            h.this.f5921c.A0();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            if (i(view, recyclerView)) {
                rect.bottom = this.f5934b;
            }
        }

        public void h(int i10) {
            this.f5934b = i10;
            h.this.f5921c.A0();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            if (this.f5933a == null) {
                return;
            }
            int childCount = recyclerView.getChildCount();
            int width = recyclerView.getWidth();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = recyclerView.getChildAt(i10);
                if (i(childAt, recyclerView)) {
                    int y10 = ((int) childAt.getY()) + childAt.getHeight();
                    this.f5933a.setBounds(0, y10, width, this.f5934b + y10);
                    this.f5933a.draw(canvas);
                }
            }
        }
    }

    /* compiled from: PreferenceFragmentCompat.java */
    /* loaded from: classes.dex */
    public interface e {
        boolean a(h hVar, Preference preference);
    }

    /* compiled from: PreferenceFragmentCompat.java */
    /* loaded from: classes.dex */
    public interface f {
        boolean a(h hVar, Preference preference);
    }

    /* compiled from: PreferenceFragmentCompat.java */
    /* loaded from: classes.dex */
    public interface g {
        boolean a(h hVar, PreferenceScreen preferenceScreen);
    }

    /* compiled from: PreferenceFragmentCompat.java */
    /* renamed from: androidx.preference.h$h  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0088h extends RecyclerView.i {

        /* renamed from: a  reason: collision with root package name */
        private final RecyclerView.Adapter<?> f5937a;

        /* renamed from: b  reason: collision with root package name */
        private final RecyclerView f5938b;

        /* renamed from: c  reason: collision with root package name */
        private final Preference f5939c;

        /* renamed from: d  reason: collision with root package name */
        private final String f5940d;

        C0088h(RecyclerView.Adapter<?> adapter, RecyclerView recyclerView, Preference preference, String str) {
            this.f5937a = adapter;
            this.f5938b = recyclerView;
            this.f5939c = preference;
            this.f5940d = str;
        }

        private void h() {
            int h10;
            this.f5937a.unregisterAdapterDataObserver(this);
            Preference preference = this.f5939c;
            if (preference != null) {
                h10 = ((PreferenceGroup.c) this.f5937a).b(preference);
            } else {
                h10 = ((PreferenceGroup.c) this.f5937a).h(this.f5940d);
            }
            if (h10 != -1) {
                this.f5938b.t1(h10);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            h();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void b(int i10, int i11) {
            h();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void c(int i10, int i11, Object obj) {
            h();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void d(int i10, int i11) {
            h();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void e(int i10, int i11, int i12) {
            h();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void f(int i10, int i11) {
            h();
        }
    }

    private void C() {
        if (this.f5926h.hasMessages(1)) {
            return;
        }
        this.f5926h.obtainMessage(1).sendToTarget();
    }

    private void D() {
        if (this.f5920b != null) {
            return;
        }
        throw new RuntimeException("This should be called after super.onCreate.");
    }

    private void F(Preference preference, String str) {
        c cVar = new c(preference, str);
        if (this.f5921c == null) {
            this.f5925g = cVar;
        } else {
            cVar.run();
        }
    }

    private void K() {
        t().setAdapter(null);
        PreferenceScreen u10 = u();
        if (u10 != null) {
            u10.V();
        }
        B();
    }

    public void E(String str) {
        F(null, str);
    }

    public void G(Drawable drawable) {
        this.f5919a.g(drawable);
    }

    public void H(int i10) {
        this.f5919a.h(i10);
    }

    public void I(PreferenceScreen preferenceScreen) {
        if (this.f5920b.p(preferenceScreen) && preferenceScreen != null) {
            B();
            this.f5922d = true;
            if (this.f5923e) {
                C();
            }
        }
    }

    public void J(int i10, String str) {
        D();
        PreferenceScreen k10 = this.f5920b.k(requireContext(), i10, null);
        Object obj = k10;
        if (str != null) {
            Object M0 = k10.M0(str);
            boolean z10 = M0 instanceof PreferenceScreen;
            obj = M0;
            if (!z10) {
                throw new IllegalArgumentException("Preference object with key " + str + " is not a PreferenceScreen");
            }
        }
        I((PreferenceScreen) obj);
    }

    @Override // androidx.preference.k.b
    public void e(PreferenceScreen preferenceScreen) {
        boolean z10;
        if (s() instanceof g) {
            z10 = ((g) s()).a(this, preferenceScreen);
        } else {
            z10 = false;
        }
        for (Fragment fragment = this; !z10 && fragment != null; fragment = fragment.getParentFragment()) {
            if (fragment instanceof g) {
                z10 = ((g) fragment).a(this, preferenceScreen);
            }
        }
        if (!z10 && (getContext() instanceof g)) {
            z10 = ((g) getContext()).a(this, preferenceScreen);
        }
        if (!z10 && (getActivity() instanceof g)) {
            ((g) getActivity()).a(this, preferenceScreen);
        }
    }

    @Override // androidx.preference.DialogPreference.a
    public <T extends Preference> T i(CharSequence charSequence) {
        k kVar = this.f5920b;
        if (kVar == null) {
            return null;
        }
        return (T) kVar.a(charSequence);
    }

    @Override // androidx.preference.k.a
    public void n(Preference preference) {
        boolean z10;
        androidx.fragment.app.e z11;
        if (s() instanceof e) {
            z10 = ((e) s()).a(this, preference);
        } else {
            z10 = false;
        }
        for (Fragment fragment = this; !z10 && fragment != null; fragment = fragment.getParentFragment()) {
            if (fragment instanceof e) {
                z10 = ((e) fragment).a(this, preference);
            }
        }
        if (!z10 && (getContext() instanceof e)) {
            z10 = ((e) getContext()).a(this, preference);
        }
        if (!z10 && (getActivity() instanceof e)) {
            z10 = ((e) getActivity()).a(this, preference);
        }
        if (z10 || getParentFragmentManager().k0("androidx.preference.PreferenceFragment.DIALOG") != null) {
            return;
        }
        if (preference instanceof EditTextPreference) {
            z11 = androidx.preference.a.B(preference.q());
        } else if (preference instanceof ListPreference) {
            z11 = androidx.preference.c.z(preference.q());
        } else if (preference instanceof MultiSelectListPreference) {
            z11 = androidx.preference.d.z(preference.q());
        } else {
            throw new IllegalArgumentException("Cannot display dialog for an unknown Preference type: " + preference.getClass().getSimpleName() + ". Make sure to implement onPreferenceDisplayDialog() to handle displaying a custom dialog for this Preference.");
        }
        z11.setTargetFragment(this, 0);
        z11.show(getParentFragmentManager(), "androidx.preference.PreferenceFragment.DIALOG");
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        TypedValue typedValue = new TypedValue();
        requireContext().getTheme().resolveAttribute(R$attr.preferenceTheme, typedValue, true);
        int i10 = typedValue.resourceId;
        if (i10 == 0) {
            i10 = R$style.PreferenceThemeOverlay;
        }
        requireContext().getTheme().applyStyle(i10, false);
        k kVar = new k(requireContext());
        this.f5920b = kVar;
        kVar.n(this);
        if (getArguments() != null) {
            str = getArguments().getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT");
        } else {
            str = null;
        }
        y(bundle, str);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        TypedArray obtainStyledAttributes = requireContext().obtainStyledAttributes(null, R$styleable.PreferenceFragmentCompat, R$attr.preferenceFragmentCompatStyle, 0);
        this.f5924f = obtainStyledAttributes.getResourceId(R$styleable.PreferenceFragmentCompat_android_layout, this.f5924f);
        Drawable drawable = obtainStyledAttributes.getDrawable(R$styleable.PreferenceFragmentCompat_android_divider);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.PreferenceFragmentCompat_android_dividerHeight, -1);
        boolean z10 = obtainStyledAttributes.getBoolean(R$styleable.PreferenceFragmentCompat_allowDividerAfterLastItem, true);
        obtainStyledAttributes.recycle();
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(requireContext());
        View inflate = cloneInContext.inflate(this.f5924f, viewGroup, false);
        View findViewById = inflate.findViewById(16908351);
        if (findViewById instanceof ViewGroup) {
            ViewGroup viewGroup2 = (ViewGroup) findViewById;
            RecyclerView z11 = z(cloneInContext, viewGroup2, bundle);
            if (z11 != null) {
                this.f5921c = z11;
                z11.h(this.f5919a);
                G(drawable);
                if (dimensionPixelSize != -1) {
                    H(dimensionPixelSize);
                }
                this.f5919a.f(z10);
                if (this.f5921c.getParent() == null) {
                    viewGroup2.addView(this.f5921c);
                }
                this.f5926h.post(this.f5927i);
                return inflate;
            }
            throw new RuntimeException("Could not create RecyclerView");
        }
        throw new IllegalStateException("Content has view with id attribute 'android.R.id.list_container' that is not a ViewGroup class");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f5926h.removeCallbacks(this.f5927i);
        this.f5926h.removeMessages(1);
        if (this.f5922d) {
            K();
        }
        this.f5921c = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        PreferenceScreen u10 = u();
        if (u10 != null) {
            Bundle bundle2 = new Bundle();
            u10.m0(bundle2);
            bundle.putBundle("android:preferences", bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f5920b.o(this);
        this.f5920b.m(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f5920b.o(null);
        this.f5920b.m(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Bundle bundle2;
        PreferenceScreen u10;
        super.onViewCreated(view, bundle);
        if (bundle != null && (bundle2 = bundle.getBundle("android:preferences")) != null && (u10 = u()) != null) {
            u10.l0(bundle2);
        }
        if (this.f5922d) {
            r();
            Runnable runnable = this.f5925g;
            if (runnable != null) {
                runnable.run();
                this.f5925g = null;
            }
        }
        this.f5923e = true;
    }

    @Override // androidx.preference.k.c
    public boolean p(Preference preference) {
        boolean z10;
        if (preference.n() == null) {
            return false;
        }
        if (s() instanceof f) {
            z10 = ((f) s()).a(this, preference);
        } else {
            z10 = false;
        }
        for (Fragment fragment = this; !z10 && fragment != null; fragment = fragment.getParentFragment()) {
            if (fragment instanceof f) {
                z10 = ((f) fragment).a(this, preference);
            }
        }
        if (!z10 && (getContext() instanceof f)) {
            z10 = ((f) getContext()).a(this, preference);
        }
        if (!z10 && (getActivity() instanceof f)) {
            z10 = ((f) getActivity()).a(this, preference);
        }
        if (!z10) {
            Log.w("PreferenceFragment", "onPreferenceStartFragment is not implemented in the parent activity - attempting to use a fallback implementation. You should implement this method so that you can configure the new fragment that will be displayed, and set a transition between the fragments.");
            w parentFragmentManager = getParentFragmentManager();
            Bundle l10 = preference.l();
            Fragment a10 = parentFragmentManager.v0().a(requireActivity().getClassLoader(), preference.n());
            a10.setArguments(l10);
            a10.setTargetFragment(this, 0);
            parentFragmentManager.q().s(((View) requireView().getParent()).getId(), a10).g(null).i();
            return true;
        }
        return true;
    }

    public void q(int i10) {
        D();
        I(this.f5920b.k(requireContext(), i10, u()));
    }

    void r() {
        PreferenceScreen u10 = u();
        if (u10 != null) {
            t().setAdapter(w(u10));
            u10.P();
        }
        v();
    }

    public Fragment s() {
        return null;
    }

    public final RecyclerView t() {
        return this.f5921c;
    }

    public PreferenceScreen u() {
        return this.f5920b.i();
    }

    protected RecyclerView.Adapter w(PreferenceScreen preferenceScreen) {
        return new i(preferenceScreen);
    }

    public RecyclerView.o x() {
        return new LinearLayoutManager(requireContext());
    }

    public abstract void y(Bundle bundle, String str);

    public RecyclerView z(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerView;
        if (requireContext().getPackageManager().hasSystemFeature("android.hardware.type.automotive") && (recyclerView = (RecyclerView) viewGroup.findViewById(R$id.recycler_view)) != null) {
            return recyclerView;
        }
        RecyclerView recyclerView2 = (RecyclerView) layoutInflater.inflate(R$layout.preference_recyclerview, viewGroup, false);
        recyclerView2.setLayoutManager(x());
        recyclerView2.setAccessibilityDelegateCompat(new l(recyclerView2));
        return recyclerView2;
    }

    protected void B() {
    }

    protected void v() {
    }
}
