package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MonthAdapter.java */
/* loaded from: classes3.dex */
public class m extends BaseAdapter {

    /* renamed from: g  reason: collision with root package name */
    static final int f17256g = s.i().getMaximum(4);

    /* renamed from: h  reason: collision with root package name */
    private static final int f17257h = (s.i().getMaximum(5) + s.i().getMaximum(7)) - 1;

    /* renamed from: a  reason: collision with root package name */
    final l f17258a;

    /* renamed from: b  reason: collision with root package name */
    final d<?> f17259b;

    /* renamed from: c  reason: collision with root package name */
    private Collection<Long> f17260c;

    /* renamed from: d  reason: collision with root package name */
    c f17261d;

    /* renamed from: e  reason: collision with root package name */
    final a f17262e;

    /* renamed from: f  reason: collision with root package name */
    final g f17263f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(l lVar, d<?> dVar, a aVar, g gVar) {
        this.f17258a = lVar;
        this.f17259b = dVar;
        this.f17262e = aVar;
        this.f17263f = gVar;
        this.f17260c = dVar.a1();
    }

    private String c(Context context, long j10) {
        return e.a(context, j10, l(j10), k(j10), g(j10));
    }

    private void f(Context context) {
        if (this.f17261d == null) {
            this.f17261d = new c(context);
        }
    }

    private boolean j(long j10) {
        Iterator<Long> it2 = this.f17259b.a1().iterator();
        while (it2.hasNext()) {
            if (s.a(j10) == s.a(it2.next().longValue())) {
                return true;
            }
        }
        return false;
    }

    private boolean l(long j10) {
        if (s.g().getTimeInMillis() == j10) {
            return true;
        }
        return false;
    }

    private void o(TextView textView, long j10, int i10) {
        boolean z10;
        b bVar;
        b bVar2;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        String c10 = c(context, j10);
        textView.setContentDescription(c10);
        boolean d10 = this.f17262e.j().d(j10);
        if (d10) {
            textView.setEnabled(true);
            boolean j11 = j(j10);
            textView.setSelected(j11);
            if (j11) {
                bVar2 = this.f17261d.f17198b;
            } else if (l(j10)) {
                bVar2 = this.f17261d.f17199c;
            } else {
                bVar2 = this.f17261d.f17197a;
            }
            bVar = bVar2;
            z10 = j11;
        } else {
            textView.setEnabled(false);
            z10 = false;
            bVar = this.f17261d.f17203g;
        }
        g gVar = this.f17263f;
        if (gVar != null && i10 != -1) {
            l lVar = this.f17258a;
            int i11 = lVar.f17251c;
            int i12 = lVar.f17250b;
            boolean z11 = z10;
            bVar.e(textView, gVar.a(context, i11, i12, i10, d10, z11));
            Drawable f10 = this.f17263f.f(context, i11, i12, i10, d10, z11);
            Drawable h10 = this.f17263f.h(context, i11, i12, i10, d10, z11);
            Drawable g10 = this.f17263f.g(context, i11, i12, i10, d10, z10);
            boolean z12 = z10;
            textView.setCompoundDrawables(f10, h10, g10, this.f17263f.e(context, i11, i12, i10, d10, z12));
            textView.setContentDescription(this.f17263f.i(context, i11, i12, i10, d10, z12, c10));
            return;
        }
        bVar.d(textView);
    }

    private void p(MaterialCalendarGridView materialCalendarGridView, long j10) {
        if (l.f(j10).equals(this.f17258a)) {
            int j11 = this.f17258a.j(j10);
            o((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter2().a(j11) - materialCalendarGridView.getFirstVisiblePosition()), j10, j11);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(int i10) {
        return b() + (i10 - 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f17258a.h(this.f17262e.m());
    }

    @Override // android.widget.Adapter
    /* renamed from: d */
    public Long getItem(int i10) {
        if (i10 >= b() && i10 <= m()) {
            return Long.valueOf(this.f17258a.i(n(i10)));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0064  */
    @Override // android.widget.Adapter
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.widget.TextView getView(int r6, android.view.View r7, android.view.ViewGroup r8) {
        /*
            r5 = this;
            android.content.Context r0 = r8.getContext()
            r5.f(r0)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            if (r7 != 0) goto L1e
            android.content.Context r7 = r8.getContext()
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            int r0 = com.google.android.material.R$layout.mtrl_calendar_day
            android.view.View r7 = r7.inflate(r0, r8, r1)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
        L1e:
            int r7 = r5.b()
            int r7 = r6 - r7
            if (r7 < 0) goto L54
            com.google.android.material.datepicker.l r8 = r5.f17258a
            int r2 = r8.f17253e
            if (r7 < r2) goto L2d
            goto L54
        L2d:
            r2 = 1
            int r7 = r7 + r2
            r0.setTag(r8)
            android.content.res.Resources r8 = r0.getResources()
            android.content.res.Configuration r8 = r8.getConfiguration()
            java.util.Locale r8 = r8.locale
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r7)
            r3[r1] = r4
            java.lang.String r4 = "%d"
            java.lang.String r8 = java.lang.String.format(r8, r4, r3)
            r0.setText(r8)
            r0.setVisibility(r1)
            r0.setEnabled(r2)
            goto L5d
        L54:
            r7 = 8
            r0.setVisibility(r7)
            r0.setEnabled(r1)
            r7 = -1
        L5d:
            java.lang.Long r6 = r5.getItem(r6)
            if (r6 != 0) goto L64
            return r0
        L64:
            long r1 = r6.longValue()
            r5.o(r0, r1, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.m.getView(int, android.view.View, android.view.ViewGroup):android.widget.TextView");
    }

    boolean g(long j10) {
        for (androidx.core.util.d<Long, Long> dVar : this.f17259b.q0()) {
            Long l10 = dVar.f4786b;
            if (l10 != null && l10.longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return f17257h;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10 / this.f17258a.f17252d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean h(int i10) {
        if (i10 % this.f17258a.f17252d == 0) {
            return true;
        }
        return false;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean i(int i10) {
        if ((i10 + 1) % this.f17258a.f17252d == 0) {
            return true;
        }
        return false;
    }

    boolean k(long j10) {
        for (androidx.core.util.d<Long, Long> dVar : this.f17259b.q0()) {
            Long l10 = dVar.f4785a;
            if (l10 != null && l10.longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int m() {
        return (b() + this.f17258a.f17253e) - 1;
    }

    int n(int i10) {
        return (i10 - b()) + 1;
    }

    public void q(MaterialCalendarGridView materialCalendarGridView) {
        for (Long l10 : this.f17260c) {
            p(materialCalendarGridView, l10.longValue());
        }
        d<?> dVar = this.f17259b;
        if (dVar != null) {
            for (Long l11 : dVar.a1()) {
                p(materialCalendarGridView, l11.longValue());
            }
            this.f17260c = this.f17259b.a1();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean r(int i10) {
        if (i10 >= b() && i10 <= m()) {
            return true;
        }
        return false;
    }
}
