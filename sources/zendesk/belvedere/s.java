package zendesk.belvedere;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;
/* compiled from: MediaIntent.java */
/* loaded from: classes5.dex */
public class s implements Parcelable {
    public static final Parcelable.Creator<s> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final boolean f56025a;

    /* renamed from: b  reason: collision with root package name */
    private final int f56026b;

    /* renamed from: c  reason: collision with root package name */
    private final Intent f56027c;

    /* renamed from: d  reason: collision with root package name */
    private final String f56028d;

    /* renamed from: e  reason: collision with root package name */
    private final int f56029e;

    /* compiled from: MediaIntent.java */
    /* loaded from: classes5.dex */
    static class a implements Parcelable.Creator<s> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public s createFromParcel(Parcel parcel) {
            return new s(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public s[] newArray(int i10) {
            return new s[i10];
        }
    }

    /* compiled from: MediaIntent.java */
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final u f56030a;

        /* renamed from: b  reason: collision with root package name */
        private final p f56031b;

        /* renamed from: c  reason: collision with root package name */
        private final int f56032c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f56033d = false;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(int i10, u uVar, p pVar) {
            this.f56032c = i10;
            this.f56030a = uVar;
            this.f56031b = pVar;
        }

        public s a() {
            androidx.core.util.d<s, t> c10 = this.f56030a.c(this.f56032c);
            s sVar = c10.f4785a;
            t tVar = c10.f4786b;
            if (sVar.g()) {
                this.f56031b.e(this.f56032c, tVar);
            }
            return sVar;
        }
    }

    /* compiled from: MediaIntent.java */
    /* loaded from: classes5.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private final u f56034a;

        /* renamed from: b  reason: collision with root package name */
        private final int f56035b;

        /* renamed from: c  reason: collision with root package name */
        String f56036c = "*/*";

        /* renamed from: d  reason: collision with root package name */
        List<String> f56037d = new ArrayList();

        /* renamed from: e  reason: collision with root package name */
        boolean f56038e = false;

        /* JADX INFO: Access modifiers changed from: package-private */
        public c(int i10, u uVar) {
            this.f56034a = uVar;
            this.f56035b = i10;
        }

        public c a(boolean z10) {
            this.f56038e = z10;
            return this;
        }

        public s b() {
            return this.f56034a.f(this.f56035b, this.f56036c, this.f56038e, this.f56037d);
        }

        public c c(String str) {
            this.f56036c = str;
            this.f56037d = new ArrayList();
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(int i10, Intent intent, String str, boolean z10, int i11) {
        this.f56026b = i10;
        this.f56027c = intent;
        this.f56028d = str;
        this.f56025a = z10;
        this.f56029e = i11;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static s h() {
        return new s(-1, null, null, false, -1);
    }

    public Intent a() {
        return this.f56027c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f56028d;
    }

    public int f() {
        return this.f56029e;
    }

    public boolean g() {
        return this.f56025a;
    }

    public void i(Fragment fragment) {
        fragment.startActivityForResult(this.f56027c, this.f56026b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f56026b);
        parcel.writeParcelable(this.f56027c, i10);
        parcel.writeString(this.f56028d);
        parcel.writeBooleanArray(new boolean[]{this.f56025a});
        parcel.writeInt(this.f56029e);
    }

    s(Parcel parcel) {
        this.f56026b = parcel.readInt();
        this.f56027c = (Intent) parcel.readParcelable(s.class.getClassLoader());
        this.f56028d = parcel.readString();
        boolean[] zArr = new boolean[1];
        parcel.readBooleanArray(zArr);
        this.f56025a = zArr[0];
        this.f56029e = parcel.readInt();
    }
}
