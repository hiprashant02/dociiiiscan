package c5;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.proApp.InAppActivity;
import java.text.NumberFormat;
/* compiled from: MaterialDialogView.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public Context f7919a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MaterialDialogView.java */
    /* renamed from: c5.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0125a implements MaterialDialog.k {
        C0125a() {
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            materialDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MaterialDialogView.java */
    /* loaded from: classes2.dex */
    public class b implements MaterialDialog.k {
        b() {
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            try {
                a.this.f7919a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(a.this.f7919a.getString(R.string.translate_url))));
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MaterialDialogView.java */
    /* loaded from: classes2.dex */
    public class c implements MaterialDialog.k {
        c() {
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            materialDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MaterialDialogView.java */
    /* loaded from: classes2.dex */
    public class d implements MaterialDialog.k {
        d() {
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            a.this.f7919a.startActivity(new Intent(a.this.f7919a, InAppActivity.class));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MaterialDialogView.java */
    /* loaded from: classes2.dex */
    public class e implements MaterialDialog.k {
        e() {
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            materialDialog.dismiss();
        }
    }

    public a(Context context) {
        this.f7919a = context;
    }

    public void a(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            new MaterialDialog.e(this.f7919a).T(str).m(str2).L(R.string.f11025ok).K(new e()).P();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void b(String str) {
        if (str == null) {
            return;
        }
        try {
            new MaterialDialog.e(this.f7919a).T(NumberFormat.getInstance().format(Integer.parseInt(str)) + "% " + this.f7919a.getString(R.string.offer_title)).m(this.f7919a.getString(R.string.offer_subtitle) + "\n* " + this.f7919a.getString(R.string.dos_scanner_unlimited) + "\n* " + this.f7919a.getString(R.string.upload) + "\n* " + this.f7919a.getString(R.string.dos_scanner_magic)).L(R.string.buy_now).E(R.string.cancel).K(new d()).I(new c()).P();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void c() {
        try {
            new MaterialDialog.e(this.f7919a).S(R.string.translate_title).m(this.f7919a.getString(R.string.translate_subtitle) + "\n" + this.f7919a.getString(R.string.translate_url)).L(R.string.translate_now).E(R.string.cancel).K(new b()).I(new C0125a()).P();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }
}
