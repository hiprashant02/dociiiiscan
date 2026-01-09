package com.google.android.material.search;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.g1;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.internal.c;
import com.google.android.material.internal.f;
import com.google.android.material.internal.t;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kb.h;
/* loaded from: classes3.dex */
public class SearchView extends FrameLayout implements CoordinatorLayout.b {

    /* renamed from: u  reason: collision with root package name */
    private static final int f17626u = R$style.Widget_Material3_SearchView;

    /* renamed from: a  reason: collision with root package name */
    final ClippableRoundedCornerLayout f17627a;

    /* renamed from: b  reason: collision with root package name */
    final View f17628b;

    /* renamed from: c  reason: collision with root package name */
    final View f17629c;

    /* renamed from: d  reason: collision with root package name */
    final FrameLayout f17630d;

    /* renamed from: e  reason: collision with root package name */
    final MaterialToolbar f17631e;

    /* renamed from: f  reason: collision with root package name */
    final TextView f17632f;

    /* renamed from: g  reason: collision with root package name */
    final EditText f17633g;

    /* renamed from: h  reason: collision with root package name */
    final TouchObserverFrameLayout f17634h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f17635i;

    /* renamed from: j  reason: collision with root package name */
    private final db.a f17636j;

    /* renamed from: k  reason: collision with root package name */
    private final Set<b> f17637k;

    /* renamed from: l  reason: collision with root package name */
    private SearchBar f17638l;

    /* renamed from: m  reason: collision with root package name */
    private int f17639m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f17640n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f17641o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f17642p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f17643q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f17644r;

    /* renamed from: s  reason: collision with root package name */
    private TransitionState f17645s;

    /* renamed from: t  reason: collision with root package name */
    private Map<View, Integer> f17646t;

    /* loaded from: classes3.dex */
    public static class Behavior extends CoordinatorLayout.c<SearchView> {
        public Behavior() {
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: a */
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, SearchView searchView, View view) {
            if (!searchView.b() && (view instanceof SearchBar)) {
                searchView.setupWithSearchBar((SearchBar) view);
                return false;
            }
            return false;
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* loaded from: classes3.dex */
    public enum TransitionState {
        HIDING,
        HIDDEN,
        SHOWING,
        SHOWN
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class a extends a1.a {
        public static final Parcelable.Creator<a> CREATOR = new C0337a();

        /* renamed from: c  reason: collision with root package name */
        String f17647c;

        /* renamed from: d  reason: collision with root package name */
        int f17648d;

        /* renamed from: com.google.android.material.search.SearchView$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        class C0337a implements Parcelable.ClassLoaderCreator<a> {
            C0337a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new a(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public a[] newArray(int i10) {
                return new a[i10];
            }
        }

        public a(Parcel parcel) {
            this(parcel, null);
        }

        @Override // a1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f17647c);
            parcel.writeInt(this.f17648d);
        }

        public a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f17647c = parcel.readString();
            this.f17648d = parcel.readInt();
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void a(SearchView searchView, TransitionState transitionState, TransitionState transitionState2);
    }

    private void c(ViewGroup viewGroup, boolean z10) {
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt != this) {
                if (childAt.findViewById(this.f17627a.getId()) != null) {
                    c((ViewGroup) childAt, z10);
                } else if (!z10) {
                    Map<View, Integer> map = this.f17646t;
                    if (map != null && map.containsKey(childAt)) {
                        g1.A0(childAt, this.f17646t.get(childAt).intValue());
                    }
                } else {
                    this.f17646t.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    g1.A0(childAt, 4);
                }
            }
        }
    }

    private void d() {
        int i10;
        ImageButton c10 = t.c(this.f17631e);
        if (c10 == null) {
            return;
        }
        if (this.f17627a.getVisibility() == 0) {
            i10 = 1;
        } else {
            i10 = 0;
        }
        Drawable q10 = androidx.core.graphics.drawable.a.q(c10.getDrawable());
        if (q10 instanceof h.b) {
            ((h.b) q10).e(i10);
        }
        if (q10 instanceof f) {
            ((f) q10).a(i10);
        }
    }

    private Window getActivityWindow() {
        Activity a10 = c.a(getContext());
        if (a10 == null) {
            return null;
        }
        return a10.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.f17638l;
        if (searchBar != null) {
            return searchBar.getCompatElevation();
        }
        return getResources().getDimension(R$dimen.m3_searchview_elevation);
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private void setStatusBarSpacerEnabledInternal(boolean z10) {
        int i10;
        View view = this.f17629c;
        if (z10) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        view.setVisibility(i10);
    }

    private void setUpBackgroundViewElevationOverlay(float f10) {
        db.a aVar = this.f17636j;
        if (aVar != null && this.f17628b != null) {
            this.f17628b.setBackgroundColor(aVar.d(f10));
        }
    }

    private void setUpHeaderLayout(int i10) {
        if (i10 != -1) {
            a(LayoutInflater.from(getContext()).inflate(i10, (ViewGroup) this.f17630d, false));
        }
    }

    private void setUpStatusBarSpacer(int i10) {
        if (this.f17629c.getLayoutParams().height != i10) {
            this.f17629c.getLayoutParams().height = i10;
            this.f17629c.requestLayout();
        }
    }

    public void a(View view) {
        this.f17630d.addView(view);
        this.f17630d.setVisibility(0);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f17635i) {
            this.f17634h.addView(view, i10, layoutParams);
        } else {
            super.addView(view, i10, layoutParams);
        }
    }

    public boolean b() {
        if (this.f17638l != null) {
            return true;
        }
        return false;
    }

    public void e() {
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.f17639m = activityWindow.getAttributes().softInputMode;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<SearchView> getBehavior() {
        return new Behavior();
    }

    public TransitionState getCurrentTransitionState() {
        return this.f17645s;
    }

    public EditText getEditText() {
        return this.f17633g;
    }

    public CharSequence getHint() {
        return this.f17633g.getHint();
    }

    public TextView getSearchPrefix() {
        return this.f17632f;
    }

    public CharSequence getSearchPrefixText() {
        return this.f17632f.getText();
    }

    public int getSoftInputMode() {
        return this.f17639m;
    }

    public Editable getText() {
        return this.f17633g.getText();
    }

    public Toolbar getToolbar() {
        return this.f17631e;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.e(this);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        e();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        boolean z10;
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.a());
        setText(aVar.f17647c);
        if (aVar.f17648d == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        setVisible(z10);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        String charSequence;
        a aVar = new a(super.onSaveInstanceState());
        Editable text = getText();
        if (text == null) {
            charSequence = null;
        } else {
            charSequence = text.toString();
        }
        aVar.f17647c = charSequence;
        aVar.f17648d = this.f17627a.getVisibility();
        return aVar;
    }

    public void setAnimatedNavigationIcon(boolean z10) {
        this.f17640n = z10;
    }

    public void setAutoShowKeyboard(boolean z10) {
        this.f17642p = z10;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        setUpBackgroundViewElevationOverlay(f10);
    }

    public void setHint(CharSequence charSequence) {
        this.f17633g.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z10) {
        this.f17641o = z10;
    }

    public void setModalForAccessibility(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z10) {
            this.f17646t = new HashMap(viewGroup.getChildCount());
        }
        c(viewGroup, z10);
        if (!z10) {
            this.f17646t = null;
        }
    }

    public void setOnMenuItemClickListener(Toolbar.h hVar) {
        this.f17631e.setOnMenuItemClickListener(hVar);
    }

    public void setSearchPrefixText(CharSequence charSequence) {
        int i10;
        this.f17632f.setText(charSequence);
        TextView textView = this.f17632f;
        if (TextUtils.isEmpty(charSequence)) {
            i10 = 8;
        } else {
            i10 = 0;
        }
        textView.setVisibility(i10);
    }

    public void setStatusBarSpacerEnabled(boolean z10) {
        this.f17644r = true;
        setStatusBarSpacerEnabledInternal(z10);
    }

    public void setText(CharSequence charSequence) {
        this.f17633g.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z10) {
        this.f17631e.setTouchscreenBlocksFocus(z10);
    }

    void setTransitionState(TransitionState transitionState) {
        if (this.f17645s.equals(transitionState)) {
            return;
        }
        TransitionState transitionState2 = this.f17645s;
        this.f17645s = transitionState;
        for (b bVar : new LinkedHashSet(this.f17637k)) {
            bVar.a(this, transitionState2, transitionState);
        }
    }

    public void setUseWindowInsetsController(boolean z10) {
        this.f17643q = z10;
    }

    public void setVisible(boolean z10) {
        boolean z11;
        TransitionState transitionState;
        int i10 = 0;
        if (this.f17627a.getVisibility() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.f17627a;
        if (!z10) {
            i10 = 8;
        }
        clippableRoundedCornerLayout.setVisibility(i10);
        d();
        if (z11 != z10) {
            setModalForAccessibility(z10);
        }
        if (z10) {
            transitionState = TransitionState.SHOWN;
        } else {
            transitionState = TransitionState.HIDDEN;
        }
        setTransitionState(transitionState);
    }

    public void setupWithSearchBar(SearchBar searchBar) {
        this.f17638l = searchBar;
        throw null;
    }

    public void setHint(int i10) {
        this.f17633g.setHint(i10);
    }

    public void setText(int i10) {
        this.f17633g.setText(i10);
    }
}
