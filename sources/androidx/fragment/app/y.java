package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.w;
import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FragmentManagerState.java */
/* loaded from: classes.dex */
public final class y implements Parcelable {
    public static final Parcelable.Creator<y> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    ArrayList<String> f5625a;

    /* renamed from: b  reason: collision with root package name */
    ArrayList<String> f5626b;

    /* renamed from: c  reason: collision with root package name */
    b[] f5627c;

    /* renamed from: d  reason: collision with root package name */
    int f5628d;

    /* renamed from: e  reason: collision with root package name */
    String f5629e;

    /* renamed from: f  reason: collision with root package name */
    ArrayList<String> f5630f;

    /* renamed from: g  reason: collision with root package name */
    ArrayList<c> f5631g;

    /* renamed from: h  reason: collision with root package name */
    ArrayList<w.l> f5632h;

    /* compiled from: FragmentManagerState.java */
    /* loaded from: classes.dex */
    class a implements Parcelable.Creator<y> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public y createFromParcel(Parcel parcel) {
            return new y(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public y[] newArray(int i10) {
            return new y[i10];
        }
    }

    public y() {
        this.f5629e = null;
        this.f5630f = new ArrayList<>();
        this.f5631g = new ArrayList<>();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f5625a);
        parcel.writeStringList(this.f5626b);
        parcel.writeTypedArray(this.f5627c, i10);
        parcel.writeInt(this.f5628d);
        parcel.writeString(this.f5629e);
        parcel.writeStringList(this.f5630f);
        parcel.writeTypedList(this.f5631g);
        parcel.writeTypedList(this.f5632h);
    }

    public y(Parcel parcel) {
        this.f5629e = null;
        this.f5630f = new ArrayList<>();
        this.f5631g = new ArrayList<>();
        this.f5625a = parcel.createStringArrayList();
        this.f5626b = parcel.createStringArrayList();
        this.f5627c = (b[]) parcel.createTypedArray(b.CREATOR);
        this.f5628d = parcel.readInt();
        this.f5629e = parcel.readString();
        this.f5630f = parcel.createStringArrayList();
        this.f5631g = parcel.createTypedArrayList(c.CREATOR);
        this.f5632h = parcel.createTypedArrayList(w.l.CREATOR);
    }
}
