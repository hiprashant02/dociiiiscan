package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.R$styleable;
import androidx.fragment.app.strictmode.FragmentStrictMode;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FragmentLayoutInflaterFactory.java */
/* loaded from: classes.dex */
public class p implements LayoutInflater.Factory2 {

    /* renamed from: a  reason: collision with root package name */
    final w f5558a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(w wVar) {
        this.f5558a = wVar;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        d0 x10;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f5558a);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Fragment);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(R$styleable.Fragment_android_name);
            }
            int resourceId = obtainStyledAttributes.getResourceId(R$styleable.Fragment_android_id, -1);
            String string = obtainStyledAttributes.getString(R$styleable.Fragment_android_tag);
            obtainStyledAttributes.recycle();
            if (attributeValue == null || !n.b(context.getClassLoader(), attributeValue)) {
                return null;
            }
            int id2 = view != null ? view.getId() : 0;
            if (id2 == -1 && resourceId == -1 && string == null) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
            }
            Fragment j02 = resourceId != -1 ? this.f5558a.j0(resourceId) : null;
            if (j02 == null && string != null) {
                j02 = this.f5558a.k0(string);
            }
            if (j02 == null && id2 != -1) {
                j02 = this.f5558a.j0(id2);
            }
            if (j02 == null) {
                j02 = this.f5558a.v0().a(context.getClassLoader(), attributeValue);
                j02.mFromLayout = true;
                j02.mFragmentId = resourceId != 0 ? resourceId : id2;
                j02.mContainerId = id2;
                j02.mTag = string;
                j02.mInLayout = true;
                w wVar = this.f5558a;
                j02.mFragmentManager = wVar;
                j02.mHost = wVar.x0();
                j02.onInflate(this.f5558a.x0().f(), attributeSet, j02.mSavedFragmentState);
                x10 = this.f5558a.j(j02);
                if (w.K0(2)) {
                    Log.v("FragmentManager", "Fragment " + j02 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                }
            } else if (!j02.mInLayout) {
                j02.mInLayout = true;
                w wVar2 = this.f5558a;
                j02.mFragmentManager = wVar2;
                j02.mHost = wVar2.x0();
                j02.onInflate(this.f5558a.x0().f(), attributeSet, j02.mSavedFragmentState);
                x10 = this.f5558a.x(j02);
                if (w.K0(2)) {
                    Log.v("FragmentManager", "Retained Fragment " + j02 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                }
            } else {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + attributeValue);
            }
            ViewGroup viewGroup = (ViewGroup) view;
            FragmentStrictMode.g(j02, viewGroup);
            j02.mContainer = viewGroup;
            x10.m();
            x10.j();
            View view2 = j02.mView;
            if (view2 != null) {
                if (resourceId != 0) {
                    view2.setId(resourceId);
                }
                if (j02.mView.getTag() == null) {
                    j02.mView.setTag(string);
                }
                j02.mView.addOnAttachStateChangeListener(new a(x10));
                return j02.mView;
            }
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentLayoutInflaterFactory.java */
    /* loaded from: classes.dex */
    public class a implements View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d0 f5559a;

        a(d0 d0Var) {
            this.f5559a = d0Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment k10 = this.f5559a.k();
            this.f5559a.m();
            SpecialEffectsController.n((ViewGroup) k10.mView.getParent(), p.this.f5558a).j();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
