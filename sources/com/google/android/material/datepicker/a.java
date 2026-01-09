package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
/* compiled from: CalendarConstraints.java */
/* loaded from: classes3.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0330a();

    /* renamed from: a  reason: collision with root package name */
    private final l f17177a;

    /* renamed from: b  reason: collision with root package name */
    private final l f17178b;

    /* renamed from: c  reason: collision with root package name */
    private final c f17179c;

    /* renamed from: d  reason: collision with root package name */
    private l f17180d;

    /* renamed from: e  reason: collision with root package name */
    private final int f17181e;

    /* renamed from: f  reason: collision with root package name */
    private final int f17182f;

    /* renamed from: g  reason: collision with root package name */
    private final int f17183g;

    /* compiled from: CalendarConstraints.java */
    /* renamed from: com.google.android.material.datepicker.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    class C0330a implements Parcelable.Creator<a> {
        C0330a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public a createFromParcel(Parcel parcel) {
            return new a((l) parcel.readParcelable(l.class.getClassLoader()), (l) parcel.readParcelable(l.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (l) parcel.readParcelable(l.class.getClassLoader()), parcel.readInt(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    /* compiled from: CalendarConstraints.java */
    /* loaded from: classes3.dex */
    public static final class b {

        /* renamed from: f  reason: collision with root package name */
        static final long f17184f = s.a(l.e(1900, 0).f17254f);

        /* renamed from: g  reason: collision with root package name */
        static final long f17185g = s.a(l.e(2100, 11).f17254f);

        /* renamed from: a  reason: collision with root package name */
        private long f17186a;

        /* renamed from: b  reason: collision with root package name */
        private long f17187b;

        /* renamed from: c  reason: collision with root package name */
        private Long f17188c;

        /* renamed from: d  reason: collision with root package name */
        private int f17189d;

        /* renamed from: e  reason: collision with root package name */
        private c f17190e;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(a aVar) {
            this.f17186a = f17184f;
            this.f17187b = f17185g;
            this.f17190e = f.a(Long.MIN_VALUE);
            this.f17186a = aVar.f17177a.f17254f;
            this.f17187b = aVar.f17178b.f17254f;
            this.f17188c = Long.valueOf(aVar.f17180d.f17254f);
            this.f17189d = aVar.f17181e;
            this.f17190e = aVar.f17179c;
        }

        public a a() {
            l f10;
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f17190e);
            l f11 = l.f(this.f17186a);
            l f12 = l.f(this.f17187b);
            c cVar = (c) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l10 = this.f17188c;
            if (l10 == null) {
                f10 = null;
            } else {
                f10 = l.f(l10.longValue());
            }
            return new a(f11, f12, cVar, f10, this.f17189d, null);
        }

        public b b(long j10) {
            this.f17188c = Long.valueOf(j10);
            return this;
        }
    }

    /* compiled from: CalendarConstraints.java */
    /* loaded from: classes3.dex */
    public interface c extends Parcelable {
        boolean d(long j10);
    }

    /* synthetic */ a(l lVar, l lVar2, c cVar, l lVar3, int i10, C0330a c0330a) {
        this(lVar, lVar2, cVar, lVar3, i10);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f17177a.equals(aVar.f17177a) && this.f17178b.equals(aVar.f17178b) && androidx.core.util.c.a(this.f17180d, aVar.f17180d) && this.f17181e == aVar.f17181e && this.f17179c.equals(aVar.f17179c)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f17177a, this.f17178b, this.f17180d, Integer.valueOf(this.f17181e), this.f17179c});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l i(l lVar) {
        if (lVar.compareTo(this.f17177a) < 0) {
            return this.f17177a;
        }
        if (lVar.compareTo(this.f17178b) > 0) {
            return this.f17178b;
        }
        return lVar;
    }

    public c j() {
        return this.f17179c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l l() {
        return this.f17178b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int m() {
        return this.f17181e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int n() {
        return this.f17183g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l o() {
        return this.f17180d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l p() {
        return this.f17177a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f17177a, 0);
        parcel.writeParcelable(this.f17178b, 0);
        parcel.writeParcelable(this.f17180d, 0);
        parcel.writeParcelable(this.f17179c, 0);
        parcel.writeInt(this.f17181e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int z() {
        return this.f17182f;
    }

    private a(l lVar, l lVar2, c cVar, l lVar3, int i10) {
        Objects.requireNonNull(lVar, "start cannot be null");
        Objects.requireNonNull(lVar2, "end cannot be null");
        Objects.requireNonNull(cVar, "validator cannot be null");
        this.f17177a = lVar;
        this.f17178b = lVar2;
        this.f17180d = lVar3;
        this.f17181e = i10;
        this.f17179c = cVar;
        if (lVar3 != null && lVar.compareTo(lVar3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (lVar3 != null && lVar3.compareTo(lVar2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i10 >= 0 && i10 <= s.i().getMaximum(7)) {
            this.f17183g = lVar.o(lVar2) + 1;
            this.f17182f = (lVar2.f17251c - lVar.f17251c) + 1;
            return;
        }
        throw new IllegalArgumentException("firstDayOfWeek is not valid");
    }
}
