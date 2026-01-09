package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.f0;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BackStackRecordState.java */
/* loaded from: classes.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    final int[] f5382a;

    /* renamed from: b  reason: collision with root package name */
    final ArrayList<String> f5383b;

    /* renamed from: c  reason: collision with root package name */
    final int[] f5384c;

    /* renamed from: d  reason: collision with root package name */
    final int[] f5385d;

    /* renamed from: e  reason: collision with root package name */
    final int f5386e;

    /* renamed from: f  reason: collision with root package name */
    final String f5387f;

    /* renamed from: g  reason: collision with root package name */
    final int f5388g;

    /* renamed from: h  reason: collision with root package name */
    final int f5389h;

    /* renamed from: i  reason: collision with root package name */
    final CharSequence f5390i;

    /* renamed from: j  reason: collision with root package name */
    final int f5391j;

    /* renamed from: k  reason: collision with root package name */
    final CharSequence f5392k;

    /* renamed from: l  reason: collision with root package name */
    final ArrayList<String> f5393l;

    /* renamed from: m  reason: collision with root package name */
    final ArrayList<String> f5394m;

    /* renamed from: n  reason: collision with root package name */
    final boolean f5395n;

    /* compiled from: BackStackRecordState.java */
    /* loaded from: classes.dex */
    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(androidx.fragment.app.a aVar) {
        int size = aVar.f5483c.size();
        this.f5382a = new int[size * 6];
        if (aVar.f5489i) {
            this.f5383b = new ArrayList<>(size);
            this.f5384c = new int[size];
            this.f5385d = new int[size];
            int i10 = 0;
            int i11 = 0;
            while (i10 < size) {
                f0.a aVar2 = aVar.f5483c.get(i10);
                int i12 = i11 + 1;
                this.f5382a[i11] = aVar2.f5500a;
                ArrayList<String> arrayList = this.f5383b;
                Fragment fragment = aVar2.f5501b;
                arrayList.add(fragment != null ? fragment.mWho : null);
                int[] iArr = this.f5382a;
                int i13 = i12 + 1;
                iArr[i12] = aVar2.f5502c ? 1 : 0;
                int i14 = i13 + 1;
                iArr[i13] = aVar2.f5503d;
                int i15 = i14 + 1;
                iArr[i14] = aVar2.f5504e;
                int i16 = i15 + 1;
                iArr[i15] = aVar2.f5505f;
                iArr[i16] = aVar2.f5506g;
                this.f5384c[i10] = aVar2.f5507h.ordinal();
                this.f5385d[i10] = aVar2.f5508i.ordinal();
                i10++;
                i11 = i16 + 1;
            }
            this.f5386e = aVar.f5488h;
            this.f5387f = aVar.f5491k;
            this.f5388g = aVar.f5380v;
            this.f5389h = aVar.f5492l;
            this.f5390i = aVar.f5493m;
            this.f5391j = aVar.f5494n;
            this.f5392k = aVar.f5495o;
            this.f5393l = aVar.f5496p;
            this.f5394m = aVar.f5497q;
            this.f5395n = aVar.f5498r;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    private void a(androidx.fragment.app.a aVar) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 < this.f5382a.length) {
                f0.a aVar2 = new f0.a();
                int i12 = i10 + 1;
                aVar2.f5500a = this.f5382a[i10];
                if (w.K0(2)) {
                    Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i11 + " base fragment #" + this.f5382a[i12]);
                }
                aVar2.f5507h = Lifecycle.State.values()[this.f5384c[i11]];
                aVar2.f5508i = Lifecycle.State.values()[this.f5385d[i11]];
                int[] iArr = this.f5382a;
                int i13 = i12 + 1;
                if (iArr[i12] == 0) {
                    z10 = false;
                }
                aVar2.f5502c = z10;
                int i14 = i13 + 1;
                int i15 = iArr[i13];
                aVar2.f5503d = i15;
                int i16 = i14 + 1;
                int i17 = iArr[i14];
                aVar2.f5504e = i17;
                int i18 = i16 + 1;
                int i19 = iArr[i16];
                aVar2.f5505f = i19;
                int i20 = iArr[i18];
                aVar2.f5506g = i20;
                aVar.f5484d = i15;
                aVar.f5485e = i17;
                aVar.f5486f = i19;
                aVar.f5487g = i20;
                aVar.f(aVar2);
                i11++;
                i10 = i18 + 1;
            } else {
                aVar.f5488h = this.f5386e;
                aVar.f5491k = this.f5387f;
                aVar.f5489i = true;
                aVar.f5492l = this.f5389h;
                aVar.f5493m = this.f5390i;
                aVar.f5494n = this.f5391j;
                aVar.f5495o = this.f5392k;
                aVar.f5496p = this.f5393l;
                aVar.f5497q = this.f5394m;
                aVar.f5498r = this.f5395n;
                return;
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public androidx.fragment.app.a e(w wVar) {
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(wVar);
        a(aVar);
        aVar.f5380v = this.f5388g;
        for (int i10 = 0; i10 < this.f5383b.size(); i10++) {
            String str = this.f5383b.get(i10);
            if (str != null) {
                aVar.f5483c.get(i10).f5501b = wVar.h0(str);
            }
        }
        aVar.z(1);
        return aVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f5382a);
        parcel.writeStringList(this.f5383b);
        parcel.writeIntArray(this.f5384c);
        parcel.writeIntArray(this.f5385d);
        parcel.writeInt(this.f5386e);
        parcel.writeString(this.f5387f);
        parcel.writeInt(this.f5388g);
        parcel.writeInt(this.f5389h);
        TextUtils.writeToParcel(this.f5390i, parcel, 0);
        parcel.writeInt(this.f5391j);
        TextUtils.writeToParcel(this.f5392k, parcel, 0);
        parcel.writeStringList(this.f5393l);
        parcel.writeStringList(this.f5394m);
        parcel.writeInt(this.f5395n ? 1 : 0);
    }

    b(Parcel parcel) {
        this.f5382a = parcel.createIntArray();
        this.f5383b = parcel.createStringArrayList();
        this.f5384c = parcel.createIntArray();
        this.f5385d = parcel.createIntArray();
        this.f5386e = parcel.readInt();
        this.f5387f = parcel.readString();
        this.f5388g = parcel.readInt();
        this.f5389h = parcel.readInt();
        this.f5390i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f5391j = parcel.readInt();
        this.f5392k = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f5393l = parcel.createStringArrayList();
        this.f5394m = parcel.createStringArrayList();
        this.f5395n = parcel.readInt() != 0;
    }
}
