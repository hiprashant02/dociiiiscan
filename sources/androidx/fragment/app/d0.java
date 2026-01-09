package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.g1;
import androidx.fragment.R$id;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.SpecialEffectsController;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FragmentStateManager.java */
/* loaded from: classes.dex */
public class d0 {

    /* renamed from: a  reason: collision with root package name */
    private final q f5462a;

    /* renamed from: b  reason: collision with root package name */
    private final e0 f5463b;

    /* renamed from: c  reason: collision with root package name */
    private final Fragment f5464c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f5465d = false;

    /* renamed from: e  reason: collision with root package name */
    private int f5466e = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentStateManager.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f5469a;

        static {
            int[] iArr = new int[Lifecycle.State.values().length];
            f5469a = iArr;
            try {
                iArr[Lifecycle.State.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5469a[Lifecycle.State.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5469a[Lifecycle.State.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5469a[Lifecycle.State.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d0(q qVar, e0 e0Var, Fragment fragment) {
        this.f5462a = qVar;
        this.f5463b = e0Var;
        this.f5464c = fragment;
    }

    private boolean l(View view) {
        if (view == this.f5464c.mView) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f5464c.mView) {
                return true;
            }
        }
        return false;
    }

    private Bundle q() {
        Bundle bundle = new Bundle();
        this.f5464c.performSaveInstanceState(bundle);
        this.f5462a.j(this.f5464c, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.f5464c.mView != null) {
            t();
        }
        if (this.f5464c.mSavedViewState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.f5464c.mSavedViewState);
        }
        if (this.f5464c.mSavedViewRegistryState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", this.f5464c.mSavedViewRegistryState);
        }
        if (!this.f5464c.mUserVisibleHint) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.f5464c.mUserVisibleHint);
        }
        return bundle;
    }

    void a() {
        if (w.K0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f5464c);
        }
        Fragment fragment = this.f5464c;
        fragment.performActivityCreated(fragment.mSavedFragmentState);
        q qVar = this.f5462a;
        Fragment fragment2 = this.f5464c;
        qVar.a(fragment2, fragment2.mSavedFragmentState, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        int j10 = this.f5463b.j(this.f5464c);
        Fragment fragment = this.f5464c;
        fragment.mContainer.addView(fragment.mView, j10);
    }

    void c() {
        if (w.K0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f5464c);
        }
        Fragment fragment = this.f5464c;
        Fragment fragment2 = fragment.mTarget;
        d0 d0Var = null;
        if (fragment2 != null) {
            d0 n10 = this.f5463b.n(fragment2.mWho);
            if (n10 != null) {
                Fragment fragment3 = this.f5464c;
                fragment3.mTargetWho = fragment3.mTarget.mWho;
                fragment3.mTarget = null;
                d0Var = n10;
            } else {
                throw new IllegalStateException("Fragment " + this.f5464c + " declared target fragment " + this.f5464c.mTarget + " that does not belong to this FragmentManager!");
            }
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (d0Var = this.f5463b.n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f5464c + " declared target fragment " + this.f5464c.mTargetWho + " that does not belong to this FragmentManager!");
            }
        }
        if (d0Var != null) {
            d0Var.m();
        }
        Fragment fragment4 = this.f5464c;
        fragment4.mHost = fragment4.mFragmentManager.x0();
        Fragment fragment5 = this.f5464c;
        fragment5.mParentFragment = fragment5.mFragmentManager.A0();
        this.f5462a.g(this.f5464c, false);
        this.f5464c.performAttach();
        this.f5462a.b(this.f5464c, false);
    }

    int d() {
        SpecialEffectsController.Operation.LifecycleImpact lifecycleImpact;
        Fragment fragment = this.f5464c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int i10 = this.f5466e;
        int i11 = b.f5469a[fragment.mMaxState.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        i10 = Math.min(i10, -1);
                    } else {
                        i10 = Math.min(i10, 0);
                    }
                } else {
                    i10 = Math.min(i10, 1);
                }
            } else {
                i10 = Math.min(i10, 5);
            }
        }
        Fragment fragment2 = this.f5464c;
        if (fragment2.mFromLayout) {
            if (fragment2.mInLayout) {
                i10 = Math.max(this.f5466e, 2);
                View view = this.f5464c.mView;
                if (view != null && view.getParent() == null) {
                    i10 = Math.min(i10, 2);
                }
            } else {
                i10 = this.f5466e < 4 ? Math.min(i10, fragment2.mState) : Math.min(i10, 1);
            }
        }
        if (!this.f5464c.mAdded) {
            i10 = Math.min(i10, 1);
        }
        Fragment fragment3 = this.f5464c;
        ViewGroup viewGroup = fragment3.mContainer;
        if (viewGroup != null) {
            lifecycleImpact = SpecialEffectsController.n(viewGroup, fragment3.getParentFragmentManager()).l(this);
        } else {
            lifecycleImpact = null;
        }
        if (lifecycleImpact == SpecialEffectsController.Operation.LifecycleImpact.ADDING) {
            i10 = Math.min(i10, 6);
        } else if (lifecycleImpact == SpecialEffectsController.Operation.LifecycleImpact.REMOVING) {
            i10 = Math.max(i10, 3);
        } else {
            Fragment fragment4 = this.f5464c;
            if (fragment4.mRemoving) {
                if (fragment4.isInBackStack()) {
                    i10 = Math.min(i10, 1);
                } else {
                    i10 = Math.min(i10, -1);
                }
            }
        }
        Fragment fragment5 = this.f5464c;
        if (fragment5.mDeferStart && fragment5.mState < 5) {
            i10 = Math.min(i10, 4);
        }
        if (w.K0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i10 + " for " + this.f5464c);
        }
        return i10;
    }

    void e() {
        if (w.K0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f5464c);
        }
        Fragment fragment = this.f5464c;
        if (!fragment.mIsCreated) {
            this.f5462a.h(fragment, fragment.mSavedFragmentState, false);
            Fragment fragment2 = this.f5464c;
            fragment2.performCreate(fragment2.mSavedFragmentState);
            q qVar = this.f5462a;
            Fragment fragment3 = this.f5464c;
            qVar.c(fragment3, fragment3.mSavedFragmentState, false);
            return;
        }
        fragment.restoreChildFragmentState(fragment.mSavedFragmentState);
        this.f5464c.mState = 1;
    }

    void f() {
        String str;
        if (this.f5464c.mFromLayout) {
            return;
        }
        if (w.K0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f5464c);
        }
        Fragment fragment = this.f5464c;
        LayoutInflater performGetLayoutInflater = fragment.performGetLayoutInflater(fragment.mSavedFragmentState);
        Fragment fragment2 = this.f5464c;
        ViewGroup viewGroup = fragment2.mContainer;
        if (viewGroup == null) {
            int i10 = fragment2.mContainerId;
            if (i10 != 0) {
                if (i10 != -1) {
                    viewGroup = (ViewGroup) fragment2.mFragmentManager.s0().c(this.f5464c.mContainerId);
                    if (viewGroup == null) {
                        Fragment fragment3 = this.f5464c;
                        if (!fragment3.mRestored) {
                            try {
                                str = fragment3.getResources().getResourceName(this.f5464c.mContainerId);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f5464c.mContainerId) + " (" + str + ") for fragment " + this.f5464c);
                        }
                    } else if (!(viewGroup instanceof FragmentContainerView)) {
                        FragmentStrictMode.n(this.f5464c, viewGroup);
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f5464c + " for a container view with no id");
                }
            } else {
                viewGroup = null;
            }
        }
        Fragment fragment4 = this.f5464c;
        fragment4.mContainer = viewGroup;
        fragment4.performCreateView(performGetLayoutInflater, viewGroup, fragment4.mSavedFragmentState);
        View view = this.f5464c.mView;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            Fragment fragment5 = this.f5464c;
            fragment5.mView.setTag(R$id.fragment_container_view_tag, fragment5);
            if (viewGroup != null) {
                b();
            }
            Fragment fragment6 = this.f5464c;
            if (fragment6.mHidden) {
                fragment6.mView.setVisibility(8);
            }
            if (g1.S(this.f5464c.mView)) {
                g1.m0(this.f5464c.mView);
            } else {
                View view2 = this.f5464c.mView;
                view2.addOnAttachStateChangeListener(new a(view2));
            }
            this.f5464c.performViewCreated();
            q qVar = this.f5462a;
            Fragment fragment7 = this.f5464c;
            qVar.m(fragment7, fragment7.mView, fragment7.mSavedFragmentState, false);
            int visibility = this.f5464c.mView.getVisibility();
            this.f5464c.setPostOnViewCreatedAlpha(this.f5464c.mView.getAlpha());
            Fragment fragment8 = this.f5464c;
            if (fragment8.mContainer != null && visibility == 0) {
                View findFocus = fragment8.mView.findFocus();
                if (findFocus != null) {
                    this.f5464c.setFocusedView(findFocus);
                    if (w.K0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + this.f5464c);
                    }
                }
                this.f5464c.mView.setAlpha(0.0f);
            }
        }
        this.f5464c.mState = 2;
    }

    void g() {
        boolean z10;
        boolean z11;
        Fragment f10;
        if (w.K0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f5464c);
        }
        Fragment fragment = this.f5464c;
        boolean z12 = true;
        if (fragment.mRemoving && !fragment.isInBackStack()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            Fragment fragment2 = this.f5464c;
            if (!fragment2.mBeingSaved) {
                this.f5463b.B(fragment2.mWho, null);
            }
        }
        if (!z10 && !this.f5463b.p().s(this.f5464c)) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            o<?> oVar = this.f5464c.mHost;
            if (oVar instanceof androidx.lifecycle.m0) {
                z12 = this.f5463b.p().p();
            } else if (oVar.f() instanceof Activity) {
                z12 = true ^ ((Activity) oVar.f()).isChangingConfigurations();
            }
            if ((z10 && !this.f5464c.mBeingSaved) || z12) {
                this.f5463b.p().h(this.f5464c);
            }
            this.f5464c.performDestroy();
            this.f5462a.d(this.f5464c, false);
            for (d0 d0Var : this.f5463b.k()) {
                if (d0Var != null) {
                    Fragment k10 = d0Var.k();
                    if (this.f5464c.mWho.equals(k10.mTargetWho)) {
                        k10.mTarget = this.f5464c;
                        k10.mTargetWho = null;
                    }
                }
            }
            Fragment fragment3 = this.f5464c;
            String str = fragment3.mTargetWho;
            if (str != null) {
                fragment3.mTarget = this.f5463b.f(str);
            }
            this.f5463b.s(this);
            return;
        }
        String str2 = this.f5464c.mTargetWho;
        if (str2 != null && (f10 = this.f5463b.f(str2)) != null && f10.mRetainInstance) {
            this.f5464c.mTarget = f10;
        }
        this.f5464c.mState = 0;
    }

    void h() {
        View view;
        if (w.K0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f5464c);
        }
        Fragment fragment = this.f5464c;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        this.f5464c.performDestroyView();
        this.f5462a.n(this.f5464c, false);
        Fragment fragment2 = this.f5464c;
        fragment2.mContainer = null;
        fragment2.mView = null;
        fragment2.mViewLifecycleOwner = null;
        fragment2.mViewLifecycleOwnerLiveData.o(null);
        this.f5464c.mInLayout = false;
    }

    void i() {
        if (w.K0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f5464c);
        }
        this.f5464c.performDetach();
        boolean z10 = false;
        this.f5462a.e(this.f5464c, false);
        Fragment fragment = this.f5464c;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if (fragment.mRemoving && !fragment.isInBackStack()) {
            z10 = true;
        }
        if (z10 || this.f5463b.p().s(this.f5464c)) {
            if (w.K0(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + this.f5464c);
            }
            this.f5464c.initState();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j() {
        Fragment fragment = this.f5464c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (w.K0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f5464c);
            }
            Fragment fragment2 = this.f5464c;
            fragment2.performCreateView(fragment2.performGetLayoutInflater(fragment2.mSavedFragmentState), null, this.f5464c.mSavedFragmentState);
            View view = this.f5464c.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f5464c;
                fragment3.mView.setTag(R$id.fragment_container_view_tag, fragment3);
                Fragment fragment4 = this.f5464c;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                this.f5464c.performViewCreated();
                q qVar = this.f5462a;
                Fragment fragment5 = this.f5464c;
                qVar.m(fragment5, fragment5.mView, fragment5.mSavedFragmentState, false);
                this.f5464c.mState = 2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment k() {
        return this.f5464c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f5465d) {
            if (w.K0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + k());
                return;
            }
            return;
        }
        try {
            this.f5465d = true;
            boolean z10 = false;
            while (true) {
                int d10 = d();
                Fragment fragment = this.f5464c;
                int i10 = fragment.mState;
                if (d10 != i10) {
                    if (d10 > i10) {
                        switch (i10 + 1) {
                            case 0:
                                c();
                                continue;
                            case 1:
                                e();
                                continue;
                            case 2:
                                j();
                                f();
                                continue;
                            case 3:
                                a();
                                continue;
                            case 4:
                                if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                    SpecialEffectsController.n(viewGroup3, fragment.getParentFragmentManager()).b(SpecialEffectsController.Operation.State.from(this.f5464c.mView.getVisibility()), this);
                                }
                                this.f5464c.mState = 4;
                                continue;
                            case 5:
                                v();
                                continue;
                            case 6:
                                fragment.mState = 6;
                                continue;
                            case 7:
                                p();
                                continue;
                            default:
                                continue;
                        }
                    } else {
                        switch (i10 - 1) {
                            case -1:
                                i();
                                continue;
                            case 0:
                                if (fragment.mBeingSaved && this.f5463b.q(fragment.mWho) == null) {
                                    s();
                                }
                                g();
                                continue;
                            case 1:
                                h();
                                this.f5464c.mState = 1;
                                continue;
                            case 2:
                                fragment.mInLayout = false;
                                fragment.mState = 2;
                                continue;
                            case 3:
                                if (w.K0(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f5464c);
                                }
                                Fragment fragment2 = this.f5464c;
                                if (fragment2.mBeingSaved) {
                                    s();
                                } else if (fragment2.mView != null && fragment2.mSavedViewState == null) {
                                    t();
                                }
                                Fragment fragment3 = this.f5464c;
                                if (fragment3.mView != null && (viewGroup2 = fragment3.mContainer) != null) {
                                    SpecialEffectsController.n(viewGroup2, fragment3.getParentFragmentManager()).d(this);
                                }
                                this.f5464c.mState = 3;
                                continue;
                            case 4:
                                w();
                                continue;
                            case 5:
                                fragment.mState = 5;
                                continue;
                            case 6:
                                n();
                                continue;
                            default:
                                continue;
                        }
                    }
                    z10 = true;
                } else {
                    if (!z10 && i10 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !this.f5464c.mBeingSaved) {
                        if (w.K0(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f5464c);
                        }
                        this.f5463b.p().h(this.f5464c);
                        this.f5463b.s(this);
                        if (w.K0(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.f5464c);
                        }
                        this.f5464c.initState();
                    }
                    Fragment fragment4 = this.f5464c;
                    if (fragment4.mHiddenChanged) {
                        if (fragment4.mView != null && (viewGroup = fragment4.mContainer) != null) {
                            SpecialEffectsController n10 = SpecialEffectsController.n(viewGroup, fragment4.getParentFragmentManager());
                            if (this.f5464c.mHidden) {
                                n10.c(this);
                            } else {
                                n10.e(this);
                            }
                        }
                        Fragment fragment5 = this.f5464c;
                        w wVar = fragment5.mFragmentManager;
                        if (wVar != null) {
                            wVar.I0(fragment5);
                        }
                        Fragment fragment6 = this.f5464c;
                        fragment6.mHiddenChanged = false;
                        fragment6.onHiddenChanged(fragment6.mHidden);
                        this.f5464c.mChildFragmentManager.K();
                    }
                    return;
                }
            }
        } finally {
            this.f5465d = false;
        }
    }

    void n() {
        if (w.K0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f5464c);
        }
        this.f5464c.performPause();
        this.f5462a.f(this.f5464c, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(ClassLoader classLoader) {
        Bundle bundle = this.f5464c.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        Fragment fragment = this.f5464c;
        fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("android:view_state");
        Fragment fragment2 = this.f5464c;
        fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle("android:view_registry_state");
        Fragment fragment3 = this.f5464c;
        fragment3.mTargetWho = fragment3.mSavedFragmentState.getString("android:target_state");
        Fragment fragment4 = this.f5464c;
        if (fragment4.mTargetWho != null) {
            fragment4.mTargetRequestCode = fragment4.mSavedFragmentState.getInt("android:target_req_state", 0);
        }
        Fragment fragment5 = this.f5464c;
        Boolean bool = fragment5.mSavedUserVisibleHint;
        if (bool != null) {
            fragment5.mUserVisibleHint = bool.booleanValue();
            this.f5464c.mSavedUserVisibleHint = null;
        } else {
            fragment5.mUserVisibleHint = fragment5.mSavedFragmentState.getBoolean("android:user_visible_hint", true);
        }
        Fragment fragment6 = this.f5464c;
        if (!fragment6.mUserVisibleHint) {
            fragment6.mDeferStart = true;
        }
    }

    void p() {
        String str;
        if (w.K0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f5464c);
        }
        View focusedView = this.f5464c.getFocusedView();
        if (focusedView != null && l(focusedView)) {
            boolean requestFocus = focusedView.requestFocus();
            if (w.K0(2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("requestFocus: Restoring focused view ");
                sb2.append(focusedView);
                sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
                if (requestFocus) {
                    str = TelemetryEventStrings.Value.SUCCEEDED;
                } else {
                    str = "failed";
                }
                sb2.append(str);
                sb2.append(" on Fragment ");
                sb2.append(this.f5464c);
                sb2.append(" resulting in focused view ");
                sb2.append(this.f5464c.mView.findFocus());
                Log.v("FragmentManager", sb2.toString());
            }
        }
        this.f5464c.setFocusedView(null);
        this.f5464c.performResume();
        this.f5462a.i(this.f5464c, false);
        Fragment fragment = this.f5464c;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment.m r() {
        Bundle q10;
        if (this.f5464c.mState <= -1 || (q10 = q()) == null) {
            return null;
        }
        return new Fragment.m(q10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s() {
        c0 c0Var = new c0(this.f5464c);
        Fragment fragment = this.f5464c;
        if (fragment.mState > -1 && c0Var.f5415m == null) {
            Bundle q10 = q();
            c0Var.f5415m = q10;
            if (this.f5464c.mTargetWho != null) {
                if (q10 == null) {
                    c0Var.f5415m = new Bundle();
                }
                c0Var.f5415m.putString("android:target_state", this.f5464c.mTargetWho);
                int i10 = this.f5464c.mTargetRequestCode;
                if (i10 != 0) {
                    c0Var.f5415m.putInt("android:target_req_state", i10);
                }
            }
        } else {
            c0Var.f5415m = fragment.mSavedFragmentState;
        }
        this.f5463b.B(this.f5464c.mWho, c0Var);
    }

    void t() {
        if (this.f5464c.mView == null) {
            return;
        }
        if (w.K0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.f5464c + " with view " + this.f5464c.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f5464c.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f5464c.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f5464c.mViewLifecycleOwner.e(bundle);
        if (!bundle.isEmpty()) {
            this.f5464c.mSavedViewRegistryState = bundle;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(int i10) {
        this.f5466e = i10;
    }

    void v() {
        if (w.K0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f5464c);
        }
        this.f5464c.performStart();
        this.f5462a.k(this.f5464c, false);
    }

    void w() {
        if (w.K0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f5464c);
        }
        this.f5464c.performStop();
        this.f5462a.l(this.f5464c, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d0(q qVar, e0 e0Var, ClassLoader classLoader, n nVar, c0 c0Var) {
        this.f5462a = qVar;
        this.f5463b = e0Var;
        Fragment a10 = c0Var.a(nVar, classLoader);
        this.f5464c = a10;
        if (w.K0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d0(q qVar, e0 e0Var, Fragment fragment, c0 c0Var) {
        this.f5462a = qVar;
        this.f5463b = e0Var;
        this.f5464c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        Bundle bundle = c0Var.f5415m;
        if (bundle != null) {
            fragment.mSavedFragmentState = bundle;
        } else {
            fragment.mSavedFragmentState = new Bundle();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentStateManager.java */
    /* loaded from: classes.dex */
    public class a implements View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f5467a;

        a(View view) {
            this.f5467a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f5467a.removeOnAttachStateChangeListener(this);
            g1.m0(this.f5467a);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
