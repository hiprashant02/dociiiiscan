package pub.devrel.easypermissions;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.app.c;
import androidx.fragment.app.Fragment;
/* compiled from: AppSettingsDialog.java */
/* loaded from: classes5.dex */
public class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0667a();

    /* renamed from: a  reason: collision with root package name */
    private final int f50606a;

    /* renamed from: b  reason: collision with root package name */
    private final String f50607b;

    /* renamed from: c  reason: collision with root package name */
    private final String f50608c;

    /* renamed from: d  reason: collision with root package name */
    private final String f50609d;

    /* renamed from: e  reason: collision with root package name */
    private final String f50610e;

    /* renamed from: f  reason: collision with root package name */
    private final int f50611f;

    /* renamed from: g  reason: collision with root package name */
    private final int f50612g;

    /* renamed from: h  reason: collision with root package name */
    private Object f50613h;

    /* renamed from: i  reason: collision with root package name */
    private Context f50614i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppSettingsDialog.java */
    /* renamed from: pub.devrel.easypermissions.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0667a implements Parcelable.Creator<a> {
        C0667a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    /* compiled from: AppSettingsDialog.java */
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final Object f50615a;

        /* renamed from: b  reason: collision with root package name */
        private final Context f50616b;

        /* renamed from: d  reason: collision with root package name */
        private String f50618d;

        /* renamed from: e  reason: collision with root package name */
        private String f50619e;

        /* renamed from: f  reason: collision with root package name */
        private String f50620f;

        /* renamed from: g  reason: collision with root package name */
        private String f50621g;

        /* renamed from: c  reason: collision with root package name */
        private int f50617c = -1;

        /* renamed from: h  reason: collision with root package name */
        private int f50622h = -1;

        /* renamed from: i  reason: collision with root package name */
        private boolean f50623i = false;

        public b(Activity activity) {
            this.f50615a = activity;
            this.f50616b = activity;
        }

        public a a() {
            String str;
            String str2;
            String str3;
            String str4;
            int i10;
            if (TextUtils.isEmpty(this.f50618d)) {
                str = this.f50616b.getString(R$string.rationale_ask_again);
            } else {
                str = this.f50618d;
            }
            this.f50618d = str;
            if (TextUtils.isEmpty(this.f50619e)) {
                str2 = this.f50616b.getString(R$string.title_settings_dialog);
            } else {
                str2 = this.f50619e;
            }
            this.f50619e = str2;
            if (TextUtils.isEmpty(this.f50620f)) {
                str3 = this.f50616b.getString(17039370);
            } else {
                str3 = this.f50620f;
            }
            this.f50620f = str3;
            if (TextUtils.isEmpty(this.f50621g)) {
                str4 = this.f50616b.getString(17039360);
            } else {
                str4 = this.f50621g;
            }
            this.f50621g = str4;
            int i11 = this.f50622h;
            if (i11 <= 0) {
                i11 = 16061;
            }
            this.f50622h = i11;
            if (this.f50623i) {
                i10 = 268435456;
            } else {
                i10 = 0;
            }
            return new a(this.f50615a, this.f50617c, this.f50618d, this.f50619e, this.f50620f, this.f50621g, this.f50622h, i10, null);
        }
    }

    /* synthetic */ a(Parcel parcel, C0667a c0667a) {
        this(parcel);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a a(Intent intent, Activity activity) {
        a aVar = (a) intent.getParcelableExtra("extra_app_settings");
        if (aVar == null) {
            Log.e("EasyPermissions", "Intent contains null value for EXTRA_APP_SETTINGS: intent=" + intent + ", extras=" + intent.getExtras());
            aVar = new b(activity).a();
        }
        aVar.f(activity);
        return aVar;
    }

    private void f(Object obj) {
        this.f50613h = obj;
        if (obj instanceof Activity) {
            this.f50614i = (Activity) obj;
        } else if (obj instanceof Fragment) {
            this.f50614i = ((Fragment) obj).getContext();
        } else {
            throw new IllegalStateException("Unknown object: " + obj);
        }
    }

    private void i(Intent intent) {
        Object obj = this.f50613h;
        if (obj instanceof Activity) {
            ((Activity) obj).startActivityForResult(intent, this.f50611f);
        } else if (obj instanceof Fragment) {
            ((Fragment) obj).startActivityForResult(intent, this.f50611f);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.f50612g;
    }

    public void g() {
        i(AppSettingsDialogHolderActivity.L(this.f50614i, this));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c h(DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        c.a aVar;
        int i10 = this.f50606a;
        if (i10 != -1) {
            aVar = new c.a(this.f50614i, i10);
        } else {
            aVar = new c.a(this.f50614i);
        }
        return aVar.d(false).u(this.f50608c).i(this.f50607b).q(this.f50609d, onClickListener).l(this.f50610e, onClickListener2).w();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f50606a);
        parcel.writeString(this.f50607b);
        parcel.writeString(this.f50608c);
        parcel.writeString(this.f50609d);
        parcel.writeString(this.f50610e);
        parcel.writeInt(this.f50611f);
        parcel.writeInt(this.f50612g);
    }

    /* synthetic */ a(Object obj, int i10, String str, String str2, String str3, String str4, int i11, int i12, C0667a c0667a) {
        this(obj, i10, str, str2, str3, str4, i11, i12);
    }

    private a(Parcel parcel) {
        this.f50606a = parcel.readInt();
        this.f50607b = parcel.readString();
        this.f50608c = parcel.readString();
        this.f50609d = parcel.readString();
        this.f50610e = parcel.readString();
        this.f50611f = parcel.readInt();
        this.f50612g = parcel.readInt();
    }

    private a(Object obj, int i10, String str, String str2, String str3, String str4, int i11, int i12) {
        f(obj);
        this.f50606a = i10;
        this.f50607b = str;
        this.f50608c = str2;
        this.f50609d = str3;
        this.f50610e = str4;
        this.f50611f = i11;
        this.f50612g = i12;
    }
}
