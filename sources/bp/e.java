package bp;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.c;
/* compiled from: RationaleDialogConfig.java */
/* loaded from: classes5.dex */
class e {

    /* renamed from: a  reason: collision with root package name */
    String f7805a;

    /* renamed from: b  reason: collision with root package name */
    String f7806b;

    /* renamed from: c  reason: collision with root package name */
    int f7807c;

    /* renamed from: d  reason: collision with root package name */
    int f7808d;

    /* renamed from: e  reason: collision with root package name */
    String f7809e;

    /* renamed from: f  reason: collision with root package name */
    String[] f7810f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(String str, String str2, String str3, int i10, int i11, String[] strArr) {
        this.f7805a = str;
        this.f7806b = str2;
        this.f7809e = str3;
        this.f7807c = i10;
        this.f7808d = i11;
        this.f7810f = strArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AlertDialog a(Context context, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder;
        if (this.f7807c > 0) {
            builder = new AlertDialog.Builder(context, this.f7807c);
        } else {
            builder = new AlertDialog.Builder(context);
        }
        return builder.setCancelable(false).setPositiveButton(this.f7805a, onClickListener).setNegativeButton(this.f7806b, onClickListener).setMessage(this.f7809e).create();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.appcompat.app.c b(Context context, DialogInterface.OnClickListener onClickListener) {
        c.a aVar;
        int i10 = this.f7807c;
        if (i10 > 0) {
            aVar = new c.a(context, i10);
        } else {
            aVar = new c.a(context);
        }
        return aVar.d(false).q(this.f7805a, onClickListener).l(this.f7806b, onClickListener).i(this.f7809e).a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putString("positiveButton", this.f7805a);
        bundle.putString("negativeButton", this.f7806b);
        bundle.putString("rationaleMsg", this.f7809e);
        bundle.putInt("theme", this.f7807c);
        bundle.putInt("requestCode", this.f7808d);
        bundle.putStringArray("permissions", this.f7810f);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(Bundle bundle) {
        this.f7805a = bundle.getString("positiveButton");
        this.f7806b = bundle.getString("negativeButton");
        this.f7809e = bundle.getString("rationaleMsg");
        this.f7807c = bundle.getInt("theme");
        this.f7808d = bundle.getInt("requestCode");
        this.f7810f = bundle.getStringArray("permissions");
    }
}
