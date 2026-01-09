package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Month.java */
/* loaded from: classes3.dex */
public final class l implements Comparable<l>, Parcelable {
    public static final Parcelable.Creator<l> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final Calendar f17249a;

    /* renamed from: b  reason: collision with root package name */
    final int f17250b;

    /* renamed from: c  reason: collision with root package name */
    final int f17251c;

    /* renamed from: d  reason: collision with root package name */
    final int f17252d;

    /* renamed from: e  reason: collision with root package name */
    final int f17253e;

    /* renamed from: f  reason: collision with root package name */
    final long f17254f;

    /* renamed from: g  reason: collision with root package name */
    private String f17255g;

    /* compiled from: Month.java */
    /* loaded from: classes3.dex */
    class a implements Parcelable.Creator<l> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public l createFromParcel(Parcel parcel) {
            return l.e(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public l[] newArray(int i10) {
            return new l[i10];
        }
    }

    private l(Calendar calendar) {
        calendar.set(5, 1);
        Calendar d10 = s.d(calendar);
        this.f17249a = d10;
        this.f17250b = d10.get(2);
        this.f17251c = d10.get(1);
        this.f17252d = d10.getMaximum(7);
        this.f17253e = d10.getActualMaximum(5);
        this.f17254f = d10.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static l e(int i10, int i11) {
        Calendar i12 = s.i();
        i12.set(1, i10);
        i12.set(2, i11);
        return new l(i12);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static l f(long j10) {
        Calendar i10 = s.i();
        i10.setTimeInMillis(j10);
        return new l(i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static l g() {
        return new l(s.g());
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(l lVar) {
        return this.f17249a.compareTo(lVar.f17249a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f17250b == lVar.f17250b && this.f17251c == lVar.f17251c) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int h(int i10) {
        int i11 = this.f17249a.get(7);
        if (i10 <= 0) {
            i10 = this.f17249a.getFirstDayOfWeek();
        }
        int i12 = i11 - i10;
        if (i12 < 0) {
            return i12 + this.f17252d;
        }
        return i12;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f17250b), Integer.valueOf(this.f17251c)});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long i(int i10) {
        Calendar d10 = s.d(this.f17249a);
        d10.set(5, i10);
        return d10.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int j(long j10) {
        Calendar d10 = s.d(this.f17249a);
        d10.setTimeInMillis(j10);
        return d10.get(5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String l() {
        if (this.f17255g == null) {
            this.f17255g = e.f(this.f17249a.getTimeInMillis());
        }
        return this.f17255g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long m() {
        return this.f17249a.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l n(int i10) {
        Calendar d10 = s.d(this.f17249a);
        d10.add(2, i10);
        return new l(d10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int o(l lVar) {
        if (this.f17249a instanceof GregorianCalendar) {
            return ((lVar.f17251c - this.f17251c) * 12) + (lVar.f17250b - this.f17250b);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f17251c);
        parcel.writeInt(this.f17250b);
    }
}
