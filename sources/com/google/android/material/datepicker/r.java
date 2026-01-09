package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;
/* compiled from: TimeSource.java */
/* loaded from: classes3.dex */
class r {

    /* renamed from: c  reason: collision with root package name */
    private static final r f17275c = new r(null, null);

    /* renamed from: a  reason: collision with root package name */
    private final Long f17276a;

    /* renamed from: b  reason: collision with root package name */
    private final TimeZone f17277b;

    private r(Long l10, TimeZone timeZone) {
        this.f17276a = l10;
        this.f17277b = timeZone;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static r c() {
        return f17275c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Calendar a() {
        return b(this.f17277b);
    }

    Calendar b(TimeZone timeZone) {
        Calendar calendar;
        if (timeZone == null) {
            calendar = Calendar.getInstance();
        } else {
            calendar = Calendar.getInstance(timeZone);
        }
        Long l10 = this.f17276a;
        if (l10 != null) {
            calendar.setTimeInMillis(l10.longValue());
        }
        return calendar;
    }
}
