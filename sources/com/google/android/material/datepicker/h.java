package com.google.android.material.datepicker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import java.util.Calendar;
import java.util.Locale;
/* compiled from: DaysOfWeekAdapter.java */
/* loaded from: classes3.dex */
class h extends BaseAdapter {

    /* renamed from: d  reason: collision with root package name */
    private static final int f17206d;

    /* renamed from: a  reason: collision with root package name */
    private final Calendar f17207a;

    /* renamed from: b  reason: collision with root package name */
    private final int f17208b;

    /* renamed from: c  reason: collision with root package name */
    private final int f17209c;

    static {
        int i10;
        if (Build.VERSION.SDK_INT >= 26) {
            i10 = 4;
        } else {
            i10 = 1;
        }
        f17206d = i10;
    }

    public h() {
        Calendar i10 = s.i();
        this.f17207a = i10;
        this.f17208b = i10.getMaximum(7);
        this.f17209c = i10.getFirstDayOfWeek();
    }

    private int b(int i10) {
        int i11 = i10 + this.f17209c;
        int i12 = this.f17208b;
        if (i11 > i12) {
            return i11 - i12;
        }
        return i11;
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public Integer getItem(int i10) {
        if (i10 >= this.f17208b) {
            return null;
        }
        return Integer.valueOf(b(i10));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f17208b;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        this.f17207a.set(7, b(i10));
        textView.setText(this.f17207a.getDisplayName(7, f17206d, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R$string.mtrl_picker_day_of_week_column_header), this.f17207a.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public h(int i10) {
        Calendar i11 = s.i();
        this.f17207a = i11;
        this.f17208b = i11.getMaximum(7);
        this.f17209c = i10;
    }
}
