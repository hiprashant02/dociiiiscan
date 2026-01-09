package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R$layout;
import com.google.android.material.datepicker.MaterialCalendar;
import java.util.Calendar;
import java.util.Locale;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: YearGridAdapter.java */
/* loaded from: classes3.dex */
public class t extends RecyclerView.Adapter<b> {

    /* renamed from: d  reason: collision with root package name */
    private final MaterialCalendar<?> f17279d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: YearGridAdapter.java */
    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f17280a;

        a(int i10) {
            this.f17280a = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            t.this.f17279d.L(t.this.f17279d.C().i(l.e(this.f17280a, t.this.f17279d.E().f17250b)));
            t.this.f17279d.M(MaterialCalendar.CalendarSelector.DAY);
        }
    }

    /* compiled from: YearGridAdapter.java */
    /* loaded from: classes3.dex */
    public static class b extends RecyclerView.e0 {

        /* renamed from: b  reason: collision with root package name */
        final TextView f17282b;

        b(TextView textView) {
            super(textView);
            this.f17282b = textView;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t(MaterialCalendar<?> materialCalendar) {
        this.f17279d = materialCalendar;
    }

    private View.OnClickListener k(int i10) {
        return new a(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f17279d.C().z();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int l(int i10) {
        return i10 - this.f17279d.C().p().f17251c;
    }

    int m(int i10) {
        return this.f17279d.C().p().f17251c + i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: n */
    public void onBindViewHolder(b bVar, int i10) {
        com.google.android.material.datepicker.b bVar2;
        int m10 = m(i10);
        bVar.f17282b.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(m10)));
        TextView textView = bVar.f17282b;
        textView.setContentDescription(e.e(textView.getContext(), m10));
        c D = this.f17279d.D();
        Calendar g10 = s.g();
        if (g10.get(1) == m10) {
            bVar2 = D.f17202f;
        } else {
            bVar2 = D.f17200d;
        }
        for (Long l10 : this.f17279d.F().a1()) {
            g10.setTimeInMillis(l10.longValue());
            if (g10.get(1) == m10) {
                bVar2 = D.f17201e;
            }
        }
        bVar2.d(bVar.f17282b);
        bVar.f17282b.setOnClickListener(k(m10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: o */
    public b onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_year, viewGroup, false));
    }
}
