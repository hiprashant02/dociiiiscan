package com.google.android.material.datepicker;

import android.content.Context;
import com.google.android.material.R$string;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
/* compiled from: DateStrings.java */
/* loaded from: classes3.dex */
class e {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Context context, long j10, boolean z10, boolean z11, boolean z12) {
        String d10 = d(j10);
        if (z10) {
            d10 = String.format(context.getString(R$string.mtrl_picker_today_description), d10);
        }
        if (z11) {
            return String.format(context.getString(R$string.mtrl_picker_start_date_description), d10);
        }
        if (z12) {
            return String.format(context.getString(R$string.mtrl_picker_end_date_description), d10);
        }
        return d10;
    }

    static String b(long j10) {
        return c(j10, Locale.getDefault());
    }

    static String c(long j10, Locale locale) {
        return s.b(locale).format(new Date(j10));
    }

    static String d(long j10) {
        if (i(j10)) {
            return b(j10);
        }
        return g(j10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String e(Context context, int i10) {
        if (s.g().get(1) == i10) {
            return String.format(context.getString(R$string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i10));
        }
        return String.format(context.getString(R$string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String f(long j10) {
        return s.l(Locale.getDefault()).format(new Date(j10));
    }

    static String g(long j10) {
        return h(j10, Locale.getDefault());
    }

    static String h(long j10, Locale locale) {
        return s.k(locale).format(new Date(j10));
    }

    private static boolean i(long j10) {
        Calendar g10 = s.g();
        Calendar i10 = s.i();
        i10.setTimeInMillis(j10);
        if (g10.get(1) == i10.get(1)) {
            return true;
        }
        return false;
    }
}
