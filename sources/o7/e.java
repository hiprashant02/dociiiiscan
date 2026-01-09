package o7;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.b0;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.g1;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.f0;
import androidx.fragment.app.j;
import androidx.fragment.app.w;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.k2;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
/* compiled from: FullScreenDialogFragment.java */
/* loaded from: classes2.dex */
public class e extends androidx.fragment.app.e {

    /* renamed from: a  reason: collision with root package name */
    Activity f49402a;

    /* renamed from: b  reason: collision with root package name */
    private String f49403b;

    /* renamed from: c  reason: collision with root package name */
    private String f49404c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f49405d;

    /* renamed from: e  reason: collision with root package name */
    private Fragment f49406e;

    /* renamed from: f  reason: collision with root package name */
    private int f49407f;

    /* renamed from: g  reason: collision with root package name */
    private MenuItem f49408g;

    /* renamed from: h  reason: collision with root package name */
    private g f49409h;

    /* renamed from: i  reason: collision with root package name */
    private i f49410i;

    /* renamed from: j  reason: collision with root package name */
    private o7.d f49411j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f49412k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f49413l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f49414m;

    /* compiled from: FullScreenDialogFragment.java */
    /* loaded from: classes2.dex */
    class a implements o7.d {
        a() {
        }

        @Override // o7.d
        public void a(boolean z10) {
            e.this.f49408g.setEnabled(z10);
        }

        @Override // o7.d
        public void b(int i10, Bundle bundle) {
            e.this.B(i10, bundle);
        }

        @Override // o7.d
        public void c(Bundle bundle) {
            e.this.y(bundle);
        }

        @Override // o7.d
        public void d() {
            e.this.z();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FullScreenDialogFragment.java */
    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.this.K();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FullScreenDialogFragment.java */
    /* loaded from: classes2.dex */
    public class c implements MenuItem.OnMenuItemClickListener {
        c() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (menuItem.getItemId() == 1) {
                e.this.J();
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FullScreenDialogFragment.java */
    /* loaded from: classes2.dex */
    public class d implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MenuItem f49418a;

        d(MenuItem menuItem) {
            this.f49418a = menuItem;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (menuItem.getItemId() == this.f49418a.getItemId()) {
                e.this.L(menuItem);
                return true;
            }
            return false;
        }
    }

    /* compiled from: FullScreenDialogFragment.java */
    /* renamed from: o7.e$e  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class DialogC0649e extends Dialog {
        DialogC0649e(Context context, int i10) {
            super(context, i10);
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            e.this.K();
        }
    }

    /* compiled from: FullScreenDialogFragment.java */
    /* loaded from: classes2.dex */
    public interface g {
        void C(Bundle bundle);
    }

    /* compiled from: FullScreenDialogFragment.java */
    /* loaded from: classes2.dex */
    public interface h {
    }

    /* compiled from: FullScreenDialogFragment.java */
    /* loaded from: classes2.dex */
    public interface i {
        void E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(int i10, Bundle bundle) {
        dismiss();
    }

    private void D(boolean z10) {
        j activity = getActivity();
        if (activity instanceof androidx.appcompat.app.d) {
            androidx.appcompat.app.a supportActionBar = ((androidx.appcompat.app.d) activity).getSupportActionBar();
            if (supportActionBar != null && (supportActionBar instanceof b0)) {
                supportActionBar.k();
                return;
            }
            return;
        }
        ActionBar actionBar = activity.getActionBar();
        if (actionBar != null) {
            actionBar.hide();
        }
    }

    private void E() {
        Bundle arguments = getArguments();
        this.f49403b = arguments.getString("BUILDER_TITLE");
        this.f49404c = arguments.getString("BUILDER_POSITIVE_BUTTON");
        this.f49405d = arguments.getBoolean("BUILDER_FULL_SCREEN", true);
        this.f49407f = arguments.getInt("BUILDER_EXTRA_ITEMS", 0);
        this.f49412k = arguments.getBoolean("BUILDER_EXTRA_ANIMATION", false);
        this.f49414m = arguments.getBoolean("BUILDER_EXTRA_HIDE_TOOLBAR", false);
        this.f49413l = arguments.getBoolean("BUILDER_EXTRA_TRANSPARENT_BACKGROUND", false);
    }

    private void F(View view) {
        Toolbar toolbar = (Toolbar) view.findViewById(R.id.toolbar);
        if (this.f49414m) {
            toolbar.setVisibility(8);
            return;
        }
        toolbar.setNavigationIcon(k2.h(CommunityMaterial.Icon.cmd_arrow_left).D(8).k(com.lufick.globalappsmodule.theme.b.f30222f));
        toolbar.setNavigationOnClickListener(new b());
        toolbar.setTitle(this.f49403b);
        MenuItem add = toolbar.getMenu().add(0, 1, 0, this.f49404c);
        this.f49408g = add;
        add.setShowAsAction(2);
        this.f49408g.setOnMenuItemClickListener(new c());
        int i10 = this.f49407f;
        if (i10 != 0) {
            toolbar.x(i10);
            for (int i11 = 0; i11 < toolbar.getMenu().size(); i11++) {
                MenuItem item = toolbar.getMenu().getItem(i11);
                if (item.getItemId() != 1 && item.getItemId() != 16908332) {
                    item.setShowAsAction(8);
                    item.setOnMenuItemClickListener(new d(item));
                }
            }
        }
    }

    private static Bundle G(f fVar) {
        Bundle bundle = new Bundle();
        bundle.putString("BUILDER_TITLE", fVar.f49422b);
        bundle.putString("BUILDER_POSITIVE_BUTTON", fVar.f49423c);
        bundle.putBoolean("BUILDER_FULL_SCREEN", fVar.f49425e);
        bundle.putInt("BUILDER_EXTRA_ITEMS", fVar.f49424d);
        bundle.putBoolean("BUILDER_EXTRA_ANIMATION", fVar.f49431k);
        bundle.putBoolean("BUILDER_EXTRA_HIDE_TOOLBAR", fVar.f49432l);
        bundle.putBoolean("BUILDER_EXTRA_TRANSPARENT_BACKGROUND", fVar.f49426f);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static e H(f fVar) {
        e eVar = new e();
        eVar.setArguments(G(fVar));
        eVar.M(Fragment.instantiate(fVar.f49421a, fVar.f49427g.getName(), fVar.f49428h));
        eVar.N(fVar.f49429i);
        eVar.P(fVar.f49430j);
        f.j(fVar);
        eVar.O(null);
        eVar.f49402a = fVar.f49433m;
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        if (!((o7.c) this.f49406e).o(this.f49411j)) {
            this.f49411j.c(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        if (!((o7.c) this.f49406e).b(this.f49411j)) {
            this.f49411j.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(MenuItem menuItem) {
        if (!((o7.c) this.f49406e).h(menuItem, this.f49411j)) {
            this.f49411j.b(menuItem.getItemId(), null);
        }
    }

    private void M(Fragment fragment) {
        this.f49406e = fragment;
    }

    private void Q(View view) {
        TypedValue typedValue = new TypedValue();
        getActivity().getTheme().resolveAttribute(16842836, typedValue, true);
        if (this.f49413l) {
            try {
                view.setBackgroundColor(androidx.core.content.b.getColor(getContext(), R.color.transparent));
                return;
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
        int i10 = typedValue.type;
        if (i10 >= 28 && i10 <= 31) {
            view.setBackgroundColor(typedValue.data);
            return;
        }
        try {
            g1.t0(view, androidx.core.content.res.h.f(getActivity().getResources(), typedValue.resourceId, getActivity().getTheme()));
        } catch (Exception e11) {
            o6.a.h(e11);
        }
    }

    private void R() {
        j activity = getActivity();
        if (activity instanceof androidx.appcompat.app.d) {
            androidx.appcompat.app.a supportActionBar = ((androidx.appcompat.app.d) activity).getSupportActionBar();
            if (supportActionBar != null && (supportActionBar instanceof b0)) {
                supportActionBar.B();
                return;
            }
            return;
        }
        ActionBar actionBar = activity.getActionBar();
        if (actionBar != null) {
            actionBar.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(Bundle bundle) {
        g gVar = this.f49409h;
        if (gVar != null) {
            gVar.C(bundle);
        }
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        i iVar = this.f49410i;
        if (iVar != null) {
            iVar.E();
        }
        dismiss();
    }

    public Fragment C() {
        return this.f49406e;
    }

    public void I() {
        if (isAdded()) {
            K();
        }
    }

    public void N(g gVar) {
        this.f49409h = gVar;
    }

    public void P(i iVar) {
        this.f49410i = iVar;
    }

    @Override // androidx.fragment.app.e
    public void dismiss() {
        if (this.f49405d) {
            try {
                if (getFragmentManager() != null) {
                    getFragmentManager().f1();
                    return;
                }
                return;
            } catch (Exception e10) {
                o6.a.h(e10);
                return;
            }
        }
        super.dismiss();
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (bundle == null) {
            getChildFragmentManager().q().u(R.anim.none, 0, 0, R.anim.none).b(R.id.content, this.f49406e).k();
        }
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f49406e = getChildFragmentManager().j0(R.id.content);
        }
        this.f49411j = new a();
    }

    @Override // androidx.fragment.app.e
    public Dialog onCreateDialog(Bundle bundle) {
        E();
        DialogC0649e dialogC0649e = new DialogC0649e(getActivity(), getTheme());
        if (!this.f49405d) {
            dialogC0649e.requestWindowFeature(1);
        }
        return dialogC0649e;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z10;
        E();
        if (this.f49405d) {
            if (bundle == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            D(z10);
        }
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(R.layout.pes_full_screen_dialog, viewGroup, false);
        F(viewGroup2);
        if (this.f49405d) {
            Q(viewGroup2);
        }
        viewGroup2.setFocusableInTouchMode(true);
        viewGroup2.requestFocus();
        return viewGroup2;
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (this.f49405d) {
            R();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ((o7.c) C()).d(this.f49411j);
    }

    @Override // androidx.fragment.app.e
    public void show(w wVar, String str) {
        show(wVar.q(), str);
    }

    @Override // androidx.fragment.app.e
    public int show(f0 f0Var, String str) {
        E();
        Activity activity = this.f49402a;
        if (activity == null || !(activity.isFinishing() || this.f49402a.isDestroyed())) {
            if (this.f49405d) {
                if (this.f49412k) {
                    f0Var.u(R.anim.fragment_slide_in_left, 0, 0, R.anim.fragment_slide_out_right);
                } else {
                    f0Var.u(0, 0, 0, 0);
                }
                return f0Var.c(16908290, this, str).g(null).j();
            }
            return super.show(f0Var, str);
        }
        return -1;
    }

    /* compiled from: FullScreenDialogFragment.java */
    /* loaded from: classes2.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        private Context f49421a;

        /* renamed from: b  reason: collision with root package name */
        private String f49422b;

        /* renamed from: c  reason: collision with root package name */
        private String f49423c;

        /* renamed from: d  reason: collision with root package name */
        private int f49424d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f49425e = true;

        /* renamed from: f  reason: collision with root package name */
        private boolean f49426f;

        /* renamed from: g  reason: collision with root package name */
        private Class<? extends Fragment> f49427g;

        /* renamed from: h  reason: collision with root package name */
        private Bundle f49428h;

        /* renamed from: i  reason: collision with root package name */
        private g f49429i;

        /* renamed from: j  reason: collision with root package name */
        private i f49430j;

        /* renamed from: k  reason: collision with root package name */
        private boolean f49431k;

        /* renamed from: l  reason: collision with root package name */
        private boolean f49432l;

        /* renamed from: m  reason: collision with root package name */
        private Activity f49433m;

        public f(Activity activity) {
            this.f49421a = activity;
            this.f49433m = activity;
        }

        static /* synthetic */ h j(f fVar) {
            fVar.getClass();
            return null;
        }

        public e o() {
            return e.H(this);
        }

        public f p(boolean z10) {
            this.f49431k = z10;
            return this;
        }

        public f q(boolean z10) {
            this.f49426f = z10;
            return this;
        }

        public f r(int i10) {
            return s(this.f49421a.getString(i10));
        }

        public f s(String str) {
            this.f49423c = str;
            return this;
        }

        public f t(Class<? extends Fragment> cls, Bundle bundle) {
            if (o7.c.class.isAssignableFrom(cls)) {
                this.f49427g = cls;
                this.f49428h = bundle;
                return this;
            }
            throw new IllegalArgumentException("must implement FullScreenDC");
        }

        public f u(boolean z10) {
            this.f49425e = z10;
            return this;
        }

        public f v(g gVar) {
            this.f49429i = gVar;
            return this;
        }

        public f w(i iVar) {
            this.f49430j = iVar;
            return this;
        }

        public f x(int i10) {
            this.f49422b = this.f49421a.getString(i10);
            return this;
        }

        public f y(boolean z10) {
            this.f49432l = z10;
            return this;
        }

        public f(Context context) {
            this.f49421a = context;
            this.f49433m = e0.k(context);
        }
    }

    public void O(h hVar) {
    }
}
