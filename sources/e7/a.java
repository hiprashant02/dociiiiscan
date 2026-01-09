package e7;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import l7.d;
import l7.e;
/* compiled from: DrawPathPoints.java */
/* loaded from: classes2.dex */
public class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0515a();

    /* renamed from: f  reason: collision with root package name */
    private static long f41909f;

    /* renamed from: a  reason: collision with root package name */
    public final d f41910a;

    /* renamed from: b  reason: collision with root package name */
    public final e7.c f41911b;

    /* renamed from: c  reason: collision with root package name */
    private final long f41912c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f41913d;

    /* renamed from: e  reason: collision with root package name */
    private c f41914e;

    /* compiled from: DrawPathPoints.java */
    /* renamed from: e7.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0515a implements Parcelable.Creator<a> {
        C0515a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    /* compiled from: DrawPathPoints.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(a aVar);

        void b(a aVar);
    }

    /* compiled from: DrawPathPoints.java */
    /* loaded from: classes2.dex */
    private static final class c extends e<b> {
        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(a aVar) {
            Iterator<b> it2 = iterator();
            while (it2.hasNext()) {
                it2.next().b(aVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k(a aVar) {
            Iterator<b> it2 = iterator();
            while (it2.hasNext()) {
                it2.next().a(aVar);
            }
        }

        /* synthetic */ c(C0515a c0515a) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(e7.c cVar) {
        long j10 = f41909f;
        f41909f = 1 + j10;
        this.f41912c = j10;
        this.f41911b = cVar;
        this.f41910a = new d();
        this.f41914e = new c(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(float f10, float f11) {
        this.f41910a.a(f10, f11);
        this.f41914e.j(this);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e() {
        if (!this.f41913d) {
            this.f41914e.k(this);
            this.f41913d = true;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        d dVar = this.f41910a;
        if (dVar != null) {
            return dVar.equals(aVar.f41910a);
        }
        if (aVar.f41910a == null) {
            e7.c cVar = this.f41911b;
            e7.c cVar2 = aVar.f41911b;
            if (cVar == null) {
                if (cVar2 == null) {
                    return true;
                }
            } else if (cVar.equals(cVar2)) {
                return true;
            }
        }
        return false;
    }

    protected void finalize() {
        c cVar = this.f41914e;
        if (cVar != null) {
            cVar.clear();
        }
    }

    public int hashCode() {
        int i10;
        d dVar = this.f41910a;
        int i11 = 0;
        if (dVar != null) {
            i10 = dVar.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = i10 * 31;
        e7.c cVar = this.f41911b;
        if (cVar != null) {
            i11 = cVar.hashCode();
        }
        return i12 + i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloatArray(this.f41910a.d());
        parcel.writeParcelable(this.f41911b, i10);
        parcel.writeByte(this.f41913d ? (byte) 1 : (byte) 0);
    }

    protected a(Parcel parcel) {
        long j10 = f41909f;
        f41909f = 1 + j10;
        this.f41912c = j10;
        this.f41910a = new d(parcel.createFloatArray());
        this.f41911b = (e7.c) parcel.readParcelable(e7.c.class.getClassLoader());
        this.f41913d = parcel.readByte() != 0;
        this.f41914e = new c(null);
    }
}
