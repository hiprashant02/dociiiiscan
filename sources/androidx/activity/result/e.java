package androidx.activity.result;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: IntentSenderRequest.java */
/* loaded from: classes.dex */
public final class e implements Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final IntentSender f708a;

    /* renamed from: b  reason: collision with root package name */
    private final Intent f709b;

    /* renamed from: c  reason: collision with root package name */
    private final int f710c;

    /* renamed from: d  reason: collision with root package name */
    private final int f711d;

    /* compiled from: IntentSenderRequest.java */
    /* loaded from: classes.dex */
    class a implements Parcelable.Creator<e> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public e[] newArray(int i10) {
            return new e[i10];
        }
    }

    e(IntentSender intentSender, Intent intent, int i10, int i11) {
        this.f708a = intentSender;
        this.f709b = intent;
        this.f710c = i10;
        this.f711d = i11;
    }

    public Intent a() {
        return this.f709b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int e() {
        return this.f710c;
    }

    public int f() {
        return this.f711d;
    }

    public IntentSender g() {
        return this.f708a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f708a, i10);
        parcel.writeParcelable(this.f709b, i10);
        parcel.writeInt(this.f710c);
        parcel.writeInt(this.f711d);
    }

    /* compiled from: IntentSenderRequest.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private IntentSender f712a;

        /* renamed from: b  reason: collision with root package name */
        private Intent f713b;

        /* renamed from: c  reason: collision with root package name */
        private int f714c;

        /* renamed from: d  reason: collision with root package name */
        private int f715d;

        public b(IntentSender intentSender) {
            this.f712a = intentSender;
        }

        public e a() {
            return new e(this.f712a, this.f713b, this.f714c, this.f715d);
        }

        public b b(Intent intent) {
            this.f713b = intent;
            return this;
        }

        public b c(int i10, int i11) {
            this.f715d = i10;
            this.f714c = i11;
            return this;
        }

        public b(PendingIntent pendingIntent) {
            this(pendingIntent.getIntentSender());
        }
    }

    e(Parcel parcel) {
        this.f708a = (IntentSender) parcel.readParcelable(IntentSender.class.getClassLoader());
        this.f709b = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.f710c = parcel.readInt();
        this.f711d = parcel.readInt();
    }
}
