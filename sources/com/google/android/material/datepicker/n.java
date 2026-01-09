package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.view.g1;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.datepicker.MaterialCalendar;
/* compiled from: MonthsPagerAdapter.java */
/* loaded from: classes3.dex */
class n extends RecyclerView.Adapter<b> {

    /* renamed from: d  reason: collision with root package name */
    private final com.google.android.material.datepicker.a f17264d;

    /* renamed from: e  reason: collision with root package name */
    private final d<?> f17265e;

    /* renamed from: f  reason: collision with root package name */
    private final g f17266f;

    /* renamed from: g  reason: collision with root package name */
    private final MaterialCalendar.l f17267g;

    /* renamed from: h  reason: collision with root package name */
    private final int f17268h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MonthsPagerAdapter.java */
    /* loaded from: classes3.dex */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MaterialCalendarGridView f17269a;

        a(MaterialCalendarGridView materialCalendarGridView) {
            this.f17269a = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            if (this.f17269a.getAdapter2().r(i10)) {
                n.this.f17267g.a(this.f17269a.getAdapter2().getItem(i10).longValue());
            }
        }
    }

    /* compiled from: MonthsPagerAdapter.java */
    /* loaded from: classes3.dex */
    public static class b extends RecyclerView.e0 {

        /* renamed from: b  reason: collision with root package name */
        final TextView f17271b;

        /* renamed from: c  reason: collision with root package name */
        final MaterialCalendarGridView f17272c;

        b(LinearLayout linearLayout, boolean z10) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(R$id.month_title);
            this.f17271b = textView;
            g1.q0(textView, true);
            this.f17272c = (MaterialCalendarGridView) linearLayout.findViewById(R$id.month_grid);
            if (!z10) {
                textView.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(Context context, d<?> dVar, com.google.android.material.datepicker.a aVar, g gVar, MaterialCalendar.l lVar) {
        int i10;
        l p10 = aVar.p();
        l l10 = aVar.l();
        l o10 = aVar.o();
        if (p10.compareTo(o10) <= 0) {
            if (o10.compareTo(l10) <= 0) {
                int G = m.f17256g * MaterialCalendar.G(context);
                if (i.I(context)) {
                    i10 = MaterialCalendar.G(context);
                } else {
                    i10 = 0;
                }
                this.f17268h = G + i10;
                this.f17264d = aVar;
                this.f17265e = dVar;
                this.f17266f = gVar;
                this.f17267g = lVar;
                setHasStableIds(true);
                return;
            }
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        throw new IllegalArgumentException("firstPage cannot be after currentPage");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f17264d.n();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i10) {
        return this.f17264d.p().n(i10).m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l k(int i10) {
        return this.f17264d.p().n(i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence l(int i10) {
        return k(i10).l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int m(l lVar) {
        return this.f17264d.p().o(lVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: n */
    public void onBindViewHolder(b bVar, int i10) {
        l n10 = this.f17264d.p().n(i10);
        bVar.f17271b.setText(n10.l());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f17272c.findViewById(R$id.month_grid);
        if (materialCalendarGridView.getAdapter2() != null && n10.equals(materialCalendarGridView.getAdapter2().f17258a)) {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter2().q(materialCalendarGridView);
        } else {
            m mVar = new m(n10, this.f17265e, this.f17264d, this.f17266f);
            materialCalendarGridView.setNumColumns(n10.f17252d);
            materialCalendarGridView.setAdapter((ListAdapter) mVar);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: o */
    public b onCreateViewHolder(ViewGroup viewGroup, int i10) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (i.I(viewGroup.getContext())) {
            linearLayout.setLayoutParams(new RecyclerView.p(-1, this.f17268h));
            return new b(linearLayout, true);
        }
        return new b(linearLayout, false);
    }
}
