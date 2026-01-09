package com.google.firebase;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Date;
import okhttp3.internal.http2.Http2Connection;
import xc.n;
/* compiled from: Timestamp.java */
/* loaded from: classes2.dex */
public final class m implements Comparable<m>, Parcelable {
    public static final Parcelable.Creator<m> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final long f19417a;

    /* renamed from: b  reason: collision with root package name */
    private final int f19418b;

    /* compiled from: Timestamp.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<m> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public m createFromParcel(Parcel parcel) {
            return new m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public m[] newArray(int i10) {
            return new m[i10];
        }
    }

    public m(long j10, int i10) {
        h(j10, i10);
        this.f19417a = j10;
        this.f19418b = i10;
    }

    public static m g() {
        return new m(new Date());
    }

    private static void h(long j10, int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        n.a(z10, "Timestamp nanoseconds out of range: %s", Integer.valueOf(i10));
        if (i10 < 1.0E9d) {
            z11 = true;
        } else {
            z11 = false;
        }
        n.a(z11, "Timestamp nanoseconds out of range: %s", Integer.valueOf(i10));
        if (j10 >= -62135596800L) {
            z12 = true;
        } else {
            z12 = false;
        }
        n.a(z12, "Timestamp seconds out of range: %s", Long.valueOf(j10));
        if (j10 < 253402300800L) {
            z13 = true;
        } else {
            z13 = false;
        }
        n.a(z13, "Timestamp seconds out of range: %s", Long.valueOf(j10));
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(m mVar) {
        long j10 = this.f19417a;
        long j11 = mVar.f19417a;
        if (j10 == j11) {
            return Integer.signum(this.f19418b - mVar.f19418b);
        }
        return Long.signum(j10 - j11);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int e() {
        return this.f19418b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof m) && compareTo((m) obj) == 0) {
            return true;
        }
        return false;
    }

    public long f() {
        return this.f19417a;
    }

    public int hashCode() {
        long j10 = this.f19417a;
        return (((((int) j10) * 37 * 37) + ((int) (j10 >> 32))) * 37) + this.f19418b;
    }

    public String toString() {
        return "Timestamp(seconds=" + this.f19417a + ", nanoseconds=" + this.f19418b + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f19417a);
        parcel.writeInt(this.f19418b);
    }

    protected m(Parcel parcel) {
        this.f19417a = parcel.readLong();
        this.f19418b = parcel.readInt();
    }

    public m(Date date) {
        long time = date.getTime();
        long j10 = time / 1000;
        int i10 = ((int) (time % 1000)) * 1000000;
        if (i10 < 0) {
            j10--;
            i10 += Http2Connection.DEGRADED_PONG_TIMEOUT_NS;
        }
        h(j10, i10);
        this.f19417a = j10;
        this.f19418b = i10;
    }
}
