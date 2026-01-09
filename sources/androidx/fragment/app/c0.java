package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.Lifecycle;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FragmentState.java */
/* loaded from: classes.dex */
public final class c0 implements Parcelable {
    public static final Parcelable.Creator<c0> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    final String f5403a;

    /* renamed from: b  reason: collision with root package name */
    final String f5404b;

    /* renamed from: c  reason: collision with root package name */
    final boolean f5405c;

    /* renamed from: d  reason: collision with root package name */
    final int f5406d;

    /* renamed from: e  reason: collision with root package name */
    final int f5407e;

    /* renamed from: f  reason: collision with root package name */
    final String f5408f;

    /* renamed from: g  reason: collision with root package name */
    final boolean f5409g;

    /* renamed from: h  reason: collision with root package name */
    final boolean f5410h;

    /* renamed from: i  reason: collision with root package name */
    final boolean f5411i;

    /* renamed from: j  reason: collision with root package name */
    final Bundle f5412j;

    /* renamed from: k  reason: collision with root package name */
    final boolean f5413k;

    /* renamed from: l  reason: collision with root package name */
    final int f5414l;

    /* renamed from: m  reason: collision with root package name */
    Bundle f5415m;

    /* compiled from: FragmentState.java */
    /* loaded from: classes.dex */
    class a implements Parcelable.Creator<c0> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public c0 createFromParcel(Parcel parcel) {
            return new c0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public c0[] newArray(int i10) {
            return new c0[i10];
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c0(Fragment fragment) {
        this.f5403a = fragment.getClass().getName();
        this.f5404b = fragment.mWho;
        this.f5405c = fragment.mFromLayout;
        this.f5406d = fragment.mFragmentId;
        this.f5407e = fragment.mContainerId;
        this.f5408f = fragment.mTag;
        this.f5409g = fragment.mRetainInstance;
        this.f5410h = fragment.mRemoving;
        this.f5411i = fragment.mDetached;
        this.f5412j = fragment.mArguments;
        this.f5413k = fragment.mHidden;
        this.f5414l = fragment.mMaxState.ordinal();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment a(n nVar, ClassLoader classLoader) {
        Fragment a10 = nVar.a(classLoader, this.f5403a);
        Bundle bundle = this.f5412j;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        a10.setArguments(this.f5412j);
        a10.mWho = this.f5404b;
        a10.mFromLayout = this.f5405c;
        a10.mRestored = true;
        a10.mFragmentId = this.f5406d;
        a10.mContainerId = this.f5407e;
        a10.mTag = this.f5408f;
        a10.mRetainInstance = this.f5409g;
        a10.mRemoving = this.f5410h;
        a10.mDetached = this.f5411i;
        a10.mHidden = this.f5413k;
        a10.mMaxState = Lifecycle.State.values()[this.f5414l];
        Bundle bundle2 = this.f5415m;
        if (bundle2 != null) {
            a10.mSavedFragmentState = bundle2;
        } else {
            a10.mSavedFragmentState = new Bundle();
        }
        return a10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.f5403a);
        sb2.append(" (");
        sb2.append(this.f5404b);
        sb2.append(")}:");
        if (this.f5405c) {
            sb2.append(" fromLayout");
        }
        if (this.f5407e != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.f5407e));
        }
        String str = this.f5408f;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(this.f5408f);
        }
        if (this.f5409g) {
            sb2.append(" retainInstance");
        }
        if (this.f5410h) {
            sb2.append(" removing");
        }
        if (this.f5411i) {
            sb2.append(" detached");
        }
        if (this.f5413k) {
            sb2.append(" hidden");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f5403a);
        parcel.writeString(this.f5404b);
        parcel.writeInt(this.f5405c ? 1 : 0);
        parcel.writeInt(this.f5406d);
        parcel.writeInt(this.f5407e);
        parcel.writeString(this.f5408f);
        parcel.writeInt(this.f5409g ? 1 : 0);
        parcel.writeInt(this.f5410h ? 1 : 0);
        parcel.writeInt(this.f5411i ? 1 : 0);
        parcel.writeBundle(this.f5412j);
        parcel.writeInt(this.f5413k ? 1 : 0);
        parcel.writeBundle(this.f5415m);
        parcel.writeInt(this.f5414l);
    }

    c0(Parcel parcel) {
        this.f5403a = parcel.readString();
        this.f5404b = parcel.readString();
        this.f5405c = parcel.readInt() != 0;
        this.f5406d = parcel.readInt();
        this.f5407e = parcel.readInt();
        this.f5408f = parcel.readString();
        this.f5409g = parcel.readInt() != 0;
        this.f5410h = parcel.readInt() != 0;
        this.f5411i = parcel.readInt() != 0;
        this.f5412j = parcel.readBundle();
        this.f5413k = parcel.readInt() != 0;
        this.f5415m = parcel.readBundle();
        this.f5414l = parcel.readInt();
    }
}
