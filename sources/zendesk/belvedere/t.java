package zendesk.belvedere;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.File;
/* compiled from: MediaResult.java */
/* loaded from: classes5.dex */
public class t implements Parcelable, Comparable<t> {
    public static final Parcelable.Creator<t> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final File f56039a;

    /* renamed from: b  reason: collision with root package name */
    private final Uri f56040b;

    /* renamed from: c  reason: collision with root package name */
    private final Uri f56041c;

    /* renamed from: d  reason: collision with root package name */
    private final String f56042d;

    /* renamed from: e  reason: collision with root package name */
    private final String f56043e;

    /* renamed from: f  reason: collision with root package name */
    private final long f56044f;

    /* renamed from: g  reason: collision with root package name */
    private final long f56045g;

    /* renamed from: h  reason: collision with root package name */
    private final long f56046h;

    /* compiled from: MediaResult.java */
    /* loaded from: classes5.dex */
    static class a implements Parcelable.Creator<t> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public t createFromParcel(Parcel parcel) {
            return new t(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public t[] newArray(int i10) {
            return new t[i10];
        }
    }

    /* synthetic */ t(Parcel parcel, a aVar) {
        this(parcel);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t e() {
        return new t(null, null, null, null, null, -1L, -1L, -1L);
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(t tVar) {
        return this.f56041c.compareTo(tVar.j());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            t tVar = (t) obj;
            if (this.f56044f == tVar.f56044f && this.f56045g == tVar.f56045g && this.f56046h == tVar.f56046h) {
                File file = this.f56039a;
                if (file == null ? tVar.f56039a != null : !file.equals(tVar.f56039a)) {
                    return false;
                }
                Uri uri = this.f56040b;
                if (uri == null ? tVar.f56040b != null : !uri.equals(tVar.f56040b)) {
                    return false;
                }
                Uri uri2 = this.f56041c;
                if (uri2 == null ? tVar.f56041c != null : !uri2.equals(tVar.f56041c)) {
                    return false;
                }
                String str = this.f56042d;
                if (str == null ? tVar.f56042d != null : !str.equals(tVar.f56042d)) {
                    return false;
                }
                String str2 = this.f56043e;
                String str3 = tVar.f56043e;
                if (str2 != null) {
                    return str2.equals(str3);
                }
                if (str3 == null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public File f() {
        return this.f56039a;
    }

    public long g() {
        return this.f56046h;
    }

    public String h() {
        return this.f56043e;
    }

    public int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13;
        File file = this.f56039a;
        int i14 = 0;
        if (file != null) {
            i10 = file.hashCode();
        } else {
            i10 = 0;
        }
        int i15 = i10 * 31;
        Uri uri = this.f56040b;
        if (uri != null) {
            i11 = uri.hashCode();
        } else {
            i11 = 0;
        }
        int i16 = (i15 + i11) * 31;
        Uri uri2 = this.f56041c;
        if (uri2 != null) {
            i12 = uri2.hashCode();
        } else {
            i12 = 0;
        }
        int i17 = (i16 + i12) * 31;
        String str = this.f56042d;
        if (str != null) {
            i13 = str.hashCode();
        } else {
            i13 = 0;
        }
        int i18 = (i17 + i13) * 31;
        String str2 = this.f56043e;
        if (str2 != null) {
            i14 = str2.hashCode();
        }
        long j10 = this.f56044f;
        long j11 = this.f56045g;
        long j12 = this.f56046h;
        return ((((((i18 + i14) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31) + ((int) (j12 ^ (j12 >>> 32)));
    }

    public String i() {
        return this.f56042d;
    }

    public Uri j() {
        return this.f56041c;
    }

    public long l() {
        return this.f56044f;
    }

    public Uri m() {
        return this.f56040b;
    }

    public long n() {
        return this.f56045g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeSerializable(this.f56039a);
        parcel.writeParcelable(this.f56040b, i10);
        parcel.writeString(this.f56042d);
        parcel.writeString(this.f56043e);
        parcel.writeParcelable(this.f56041c, i10);
        parcel.writeLong(this.f56044f);
        parcel.writeLong(this.f56045g);
        parcel.writeLong(this.f56046h);
    }

    public t(File file, Uri uri, Uri uri2, String str, String str2, long j10, long j11, long j12) {
        this.f56039a = file;
        this.f56040b = uri;
        this.f56041c = uri2;
        this.f56043e = str2;
        this.f56042d = str;
        this.f56044f = j10;
        this.f56045g = j11;
        this.f56046h = j12;
    }

    private t(Parcel parcel) {
        this.f56039a = (File) parcel.readSerializable();
        this.f56040b = (Uri) parcel.readParcelable(t.class.getClassLoader());
        this.f56042d = parcel.readString();
        this.f56043e = parcel.readString();
        this.f56041c = (Uri) parcel.readParcelable(t.class.getClassLoader());
        this.f56044f = parcel.readLong();
        this.f56045g = parcel.readLong();
        this.f56046h = parcel.readLong();
    }
}
