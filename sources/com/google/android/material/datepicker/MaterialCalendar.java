package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.accessibility.y;
import androidx.core.view.g1;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$integer;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;
/* loaded from: classes3.dex */
public final class MaterialCalendar<S> extends p<S> {

    /* renamed from: o  reason: collision with root package name */
    static final Object f17140o = "MONTHS_VIEW_GROUP_TAG";

    /* renamed from: p  reason: collision with root package name */
    static final Object f17141p = "NAVIGATION_PREV_TAG";

    /* renamed from: q  reason: collision with root package name */
    static final Object f17142q = "NAVIGATION_NEXT_TAG";

    /* renamed from: r  reason: collision with root package name */
    static final Object f17143r = "SELECTOR_TOGGLE_TAG";

    /* renamed from: b  reason: collision with root package name */
    private int f17144b;

    /* renamed from: c  reason: collision with root package name */
    private com.google.android.material.datepicker.d<S> f17145c;

    /* renamed from: d  reason: collision with root package name */
    private com.google.android.material.datepicker.a f17146d;

    /* renamed from: e  reason: collision with root package name */
    private com.google.android.material.datepicker.g f17147e;

    /* renamed from: f  reason: collision with root package name */
    private com.google.android.material.datepicker.l f17148f;

    /* renamed from: g  reason: collision with root package name */
    private CalendarSelector f17149g;

    /* renamed from: h  reason: collision with root package name */
    private com.google.android.material.datepicker.c f17150h;

    /* renamed from: i  reason: collision with root package name */
    private RecyclerView f17151i;

    /* renamed from: j  reason: collision with root package name */
    private RecyclerView f17152j;

    /* renamed from: k  reason: collision with root package name */
    private View f17153k;

    /* renamed from: l  reason: collision with root package name */
    private View f17154l;

    /* renamed from: m  reason: collision with root package name */
    private View f17155m;

    /* renamed from: n  reason: collision with root package name */
    private View f17156n;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public enum CalendarSelector {
        DAY,
        YEAR
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n f17157a;

        a(n nVar) {
            this.f17157a = nVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int l22 = MaterialCalendar.this.I().l2() - 1;
            if (l22 >= 0) {
                MaterialCalendar.this.L(this.f17157a.k(l22));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f17159a;

        b(int i10) {
            this.f17159a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialCalendar.this.f17152j.C1(this.f17159a);
        }
    }

    /* loaded from: classes3.dex */
    class c extends androidx.core.view.a {
        c() {
        }

        @Override // androidx.core.view.a
        public void g(View view, y yVar) {
            super.g(view, yVar);
            yVar.d0(null);
        }
    }

    /* loaded from: classes3.dex */
    class d extends q {
        final /* synthetic */ int I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, int i10, boolean z10, int i11) {
            super(context, i10, z10);
            this.I = i11;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void V1(RecyclerView.a0 a0Var, int[] iArr) {
            if (this.I == 0) {
                iArr[0] = MaterialCalendar.this.f17152j.getWidth();
                iArr[1] = MaterialCalendar.this.f17152j.getWidth();
                return;
            }
            iArr[0] = MaterialCalendar.this.f17152j.getHeight();
            iArr[1] = MaterialCalendar.this.f17152j.getHeight();
        }
    }

    /* loaded from: classes3.dex */
    class e implements l {
        e() {
        }

        @Override // com.google.android.material.datepicker.MaterialCalendar.l
        public void a(long j10) {
            if (MaterialCalendar.this.f17146d.j().d(j10)) {
                MaterialCalendar.this.f17145c.m1(j10);
                Iterator<o<S>> it2 = MaterialCalendar.this.f17273a.iterator();
                while (it2.hasNext()) {
                    it2.next().a((S) MaterialCalendar.this.f17145c.e1());
                }
                MaterialCalendar.this.f17152j.getAdapter().notifyDataSetChanged();
                if (MaterialCalendar.this.f17151i != null) {
                    MaterialCalendar.this.f17151i.getAdapter().notifyDataSetChanged();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class f extends androidx.core.view.a {
        f() {
        }

        @Override // androidx.core.view.a
        public void g(View view, y yVar) {
            super.g(view, yVar);
            yVar.v0(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class g extends RecyclerView.n {

        /* renamed from: a  reason: collision with root package name */
        private final Calendar f17164a = s.i();

        /* renamed from: b  reason: collision with root package name */
        private final Calendar f17165b = s.i();

        g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            int i10;
            int width;
            if ((recyclerView.getAdapter() instanceof t) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                t tVar = (t) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (androidx.core.util.d<Long, Long> dVar : MaterialCalendar.this.f17145c.q0()) {
                    Long l10 = dVar.f4785a;
                    if (l10 != null && dVar.f4786b != null) {
                        this.f17164a.setTimeInMillis(l10.longValue());
                        this.f17165b.setTimeInMillis(dVar.f4786b.longValue());
                        int l11 = tVar.l(this.f17164a.get(1));
                        int l12 = tVar.l(this.f17165b.get(1));
                        View N = gridLayoutManager.N(l11);
                        View N2 = gridLayoutManager.N(l12);
                        int g32 = l11 / gridLayoutManager.g3();
                        int g33 = l12 / gridLayoutManager.g3();
                        for (int i11 = g32; i11 <= g33; i11++) {
                            View N3 = gridLayoutManager.N(gridLayoutManager.g3() * i11);
                            if (N3 != null) {
                                int top = N3.getTop() + MaterialCalendar.this.f17150h.f17200d.c();
                                int bottom = N3.getBottom() - MaterialCalendar.this.f17150h.f17200d.b();
                                if (i11 == g32 && N != null) {
                                    i10 = N.getLeft() + (N.getWidth() / 2);
                                } else {
                                    i10 = 0;
                                }
                                if (i11 == g33 && N2 != null) {
                                    width = N2.getLeft() + (N2.getWidth() / 2);
                                } else {
                                    width = recyclerView.getWidth();
                                }
                                canvas.drawRect(i10, top, width, bottom, MaterialCalendar.this.f17150h.f17204h);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class h extends androidx.core.view.a {
        h() {
        }

        @Override // androidx.core.view.a
        public void g(View view, y yVar) {
            String string;
            super.g(view, yVar);
            if (MaterialCalendar.this.f17156n.getVisibility() == 0) {
                string = MaterialCalendar.this.getString(R$string.mtrl_picker_toggle_to_year_selection);
            } else {
                string = MaterialCalendar.this.getString(R$string.mtrl_picker_toggle_to_day_selection);
            }
            yVar.m0(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class i extends RecyclerView.t {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n f17168a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MaterialButton f17169b;

        i(n nVar, MaterialButton materialButton) {
            this.f17168a = nVar;
            this.f17169b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void a(RecyclerView recyclerView, int i10) {
            if (i10 == 0) {
                recyclerView.announceForAccessibility(this.f17169b.getText());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i10, int i11) {
            int l22;
            if (i10 < 0) {
                l22 = MaterialCalendar.this.I().i2();
            } else {
                l22 = MaterialCalendar.this.I().l2();
            }
            MaterialCalendar.this.f17148f = this.f17168a.k(l22);
            this.f17169b.setText(this.f17168a.l(l22));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialCalendar.this.O();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class k implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n f17172a;

        k(n nVar) {
            this.f17172a = nVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i22 = MaterialCalendar.this.I().i2() + 1;
            if (i22 < MaterialCalendar.this.f17152j.getAdapter().getItemCount()) {
                MaterialCalendar.this.L(this.f17172a.k(i22));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public interface l {
        void a(long j10);
    }

    private RecyclerView.n B() {
        return new g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int G(Context context) {
        return context.getResources().getDimensionPixelSize(R$dimen.mtrl_calendar_day_height);
    }

    private static int H(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.mtrl_calendar_navigation_height) + resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_navigation_bottom_padding);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.mtrl_calendar_days_of_week_height);
        int i10 = m.f17256g;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(R$dimen.mtrl_calendar_day_height) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_month_vertical_padding)) + resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_bottom_padding);
    }

    public static <T> MaterialCalendar<T> J(com.google.android.material.datepicker.d<T> dVar, int i10, com.google.android.material.datepicker.a aVar, com.google.android.material.datepicker.g gVar) {
        MaterialCalendar<T> materialCalendar = new MaterialCalendar<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("GRID_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", gVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", aVar.o());
        materialCalendar.setArguments(bundle);
        return materialCalendar;
    }

    private void K(int i10) {
        this.f17152j.post(new b(i10));
    }

    private void N() {
        g1.p0(this.f17152j, new f());
    }

    private void z(View view, n nVar) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(R$id.month_navigation_fragment_toggle);
        materialButton.setTag(f17143r);
        g1.p0(materialButton, new h());
        View findViewById = view.findViewById(R$id.month_navigation_previous);
        this.f17153k = findViewById;
        findViewById.setTag(f17141p);
        View findViewById2 = view.findViewById(R$id.month_navigation_next);
        this.f17154l = findViewById2;
        findViewById2.setTag(f17142q);
        this.f17155m = view.findViewById(R$id.mtrl_calendar_year_selector_frame);
        this.f17156n = view.findViewById(R$id.mtrl_calendar_day_selector_frame);
        M(CalendarSelector.DAY);
        materialButton.setText(this.f17148f.l());
        this.f17152j.l(new i(nVar, materialButton));
        materialButton.setOnClickListener(new j());
        this.f17154l.setOnClickListener(new k(nVar));
        this.f17153k.setOnClickListener(new a(nVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.android.material.datepicker.a C() {
        return this.f17146d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.android.material.datepicker.c D() {
        return this.f17150h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.android.material.datepicker.l E() {
        return this.f17148f;
    }

    public com.google.android.material.datepicker.d<S> F() {
        return this.f17145c;
    }

    LinearLayoutManager I() {
        return (LinearLayoutManager) this.f17152j.getLayoutManager();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void L(com.google.android.material.datepicker.l lVar) {
        boolean z10;
        n nVar = (n) this.f17152j.getAdapter();
        int m10 = nVar.m(lVar);
        int m11 = m10 - nVar.m(this.f17148f);
        boolean z11 = true;
        if (Math.abs(m11) > 3) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (m11 <= 0) {
            z11 = false;
        }
        this.f17148f = lVar;
        if (z10 && z11) {
            this.f17152j.t1(m10 - 3);
            K(m10);
        } else if (z10) {
            this.f17152j.t1(m10 + 3);
            K(m10);
        } else {
            K(m10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void M(CalendarSelector calendarSelector) {
        this.f17149g = calendarSelector;
        if (calendarSelector == CalendarSelector.YEAR) {
            this.f17151i.getLayoutManager().G1(((t) this.f17151i.getAdapter()).l(this.f17148f.f17251c));
            this.f17155m.setVisibility(0);
            this.f17156n.setVisibility(8);
            this.f17153k.setVisibility(8);
            this.f17154l.setVisibility(8);
        } else if (calendarSelector == CalendarSelector.DAY) {
            this.f17155m.setVisibility(8);
            this.f17156n.setVisibility(0);
            this.f17153k.setVisibility(0);
            this.f17154l.setVisibility(0);
            L(this.f17148f);
        }
    }

    void O() {
        CalendarSelector calendarSelector = this.f17149g;
        CalendarSelector calendarSelector2 = CalendarSelector.YEAR;
        if (calendarSelector == calendarSelector2) {
            M(CalendarSelector.DAY);
        } else if (calendarSelector == CalendarSelector.DAY) {
            M(calendarSelector2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f17144b = bundle.getInt("THEME_RES_ID_KEY");
        this.f17145c = (com.google.android.material.datepicker.d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f17146d = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f17147e = (com.google.android.material.datepicker.g) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f17148f = (com.google.android.material.datepicker.l) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        int i11;
        com.google.android.material.datepicker.h hVar;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f17144b);
        this.f17150h = new com.google.android.material.datepicker.c(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        com.google.android.material.datepicker.l p10 = this.f17146d.p();
        if (com.google.android.material.datepicker.i.I(contextThemeWrapper)) {
            i10 = R$layout.mtrl_calendar_vertical;
            i11 = 1;
        } else {
            i10 = R$layout.mtrl_calendar_horizontal;
            i11 = 0;
        }
        View inflate = cloneInContext.inflate(i10, viewGroup, false);
        inflate.setMinimumHeight(H(requireContext()));
        GridView gridView = (GridView) inflate.findViewById(R$id.mtrl_calendar_days_of_week);
        g1.p0(gridView, new c());
        int m10 = this.f17146d.m();
        if (m10 > 0) {
            hVar = new com.google.android.material.datepicker.h(m10);
        } else {
            hVar = new com.google.android.material.datepicker.h();
        }
        gridView.setAdapter((ListAdapter) hVar);
        gridView.setNumColumns(p10.f17252d);
        gridView.setEnabled(false);
        this.f17152j = (RecyclerView) inflate.findViewById(R$id.mtrl_calendar_months);
        this.f17152j.setLayoutManager(new d(getContext(), i11, false, i11));
        this.f17152j.setTag(f17140o);
        n nVar = new n(contextThemeWrapper, this.f17145c, this.f17146d, this.f17147e, new e());
        this.f17152j.setAdapter(nVar);
        int integer = contextThemeWrapper.getResources().getInteger(R$integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R$id.mtrl_calendar_year_selector_frame);
        this.f17151i = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f17151i.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f17151i.setAdapter(new t(this));
            this.f17151i.h(B());
        }
        if (inflate.findViewById(R$id.month_navigation_fragment_toggle) != null) {
            z(inflate, nVar);
        }
        if (!com.google.android.material.datepicker.i.I(contextThemeWrapper)) {
            new v().b(this.f17152j);
        }
        this.f17152j.t1(nVar.m(this.f17148f));
        N();
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f17144b);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f17145c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f17146d);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f17147e);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f17148f);
    }

    @Override // com.google.android.material.datepicker.p
    public boolean q(o<S> oVar) {
        return super.q(oVar);
    }
}
