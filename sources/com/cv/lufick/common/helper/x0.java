package com.cv.lufick.common.helper;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.x0;
import java.util.ArrayList;
import q2.b;
/* compiled from: DialogHelper.java */
/* loaded from: classes2.dex */
public class x0 {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f13649a = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DialogHelper.java */
    /* loaded from: classes2.dex */
    public class a implements MaterialDialog.k {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f13650a;

        a(c cVar) {
            this.f13650a = cVar;
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            c cVar = this.f13650a;
            if (cVar != null) {
                cVar.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DialogHelper.java */
    /* loaded from: classes2.dex */
    public class b implements MaterialDialog.k {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Activity f13651a;

        b(Activity activity) {
            this.f13651a = activity;
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            if (com.cv.lufick.common.helper.c.f13331h != null) {
                this.f13651a.startActivity(new Intent(this.f13651a, com.cv.lufick.common.helper.c.f13331h));
            }
        }
    }

    /* compiled from: DialogHelper.java */
    /* loaded from: classes2.dex */
    public interface c {
        void a();
    }

    /* compiled from: DialogHelper.java */
    /* loaded from: classes2.dex */
    public interface d {
        void a();
    }

    /* compiled from: DialogHelper.java */
    /* loaded from: classes2.dex */
    public interface e {
        void a(int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(d dVar, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        if (dVar != null) {
            dVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i(e eVar, DialogInterface dialogInterface, int i10) {
        if (eVar != null) {
            dialogInterface.dismiss();
            eVar.a(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j(Activity activity, MaterialDialog materialDialog, DialogAction dialogAction) {
        materialDialog.dismiss();
        activity.startActivity(new Intent(activity, com.cv.lufick.common.helper.c.f13331h));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(d dVar, MaterialDialog materialDialog, DialogAction dialogAction) {
        materialDialog.dismiss();
        if (dVar != null) {
            dVar.a();
        }
    }

    public static void m(Activity activity, String str, String str2, int i10, String str3, final d dVar) {
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            bb.b d10 = new bb.b(activity).i(str2).p(i10, new DialogInterface.OnClickListener() { // from class: com.cv.lufick.common.helper.v0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    x0.g(x0.d.this, dialogInterface, i11);
                }
            }).d(false);
            if (!TextUtils.isEmpty(str)) {
                d10.u(str);
            }
            if (!TextUtils.isEmpty(str3)) {
                d10.l(str3, new DialogInterface.OnClickListener() { // from class: com.cv.lufick.common.helper.w0
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        dialogInterface.dismiss();
                    }
                });
            }
            d10.w();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static androidx.appcompat.app.c n(Activity activity, String str, ArrayList<String> arrayList, final e eVar) {
        try {
            bb.b E = new bb.b(activity).d(true).E((CharSequence[]) arrayList.toArray(new String[0]), new DialogInterface.OnClickListener() { // from class: com.cv.lufick.common.helper.u0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    x0.i(x0.e.this, dialogInterface, i10);
                }
            });
            if (!TextUtils.isEmpty(str)) {
                E.u(str);
            }
            return E.w();
        } catch (Exception unused) {
            return null;
        }
    }

    public static void o(final Activity activity, String str) {
        View inflate = activity.getLayoutInflater().inflate(R.layout.premium_purchase_dialog, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.pro_subtitle_msg);
        if (!TextUtils.isEmpty(str)) {
            textView.setText(str);
        }
        new MaterialDialog.e(activity).o(inflate, false).f(false).c(false).M(q3.e(R.string.buy_now)).K(new MaterialDialog.k() { // from class: com.cv.lufick.common.helper.r0
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                x0.j(activity, materialDialog, dialogAction);
            }
        }).F(q3.e(R.string.close)).I(new MaterialDialog.k() { // from class: com.cv.lufick.common.helper.s0
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                materialDialog.dismiss();
            }
        }).P();
    }

    public static void p(Context context, String str, int i10, int i11, String str2, final d dVar) {
        Activity activity;
        try {
            if (!e0.S(str2)) {
                return;
            }
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            if (activity == null) {
                return;
            }
            View inflate = activity.getLayoutInflater().inflate(R.layout.text_image_info_layout, (ViewGroup) null);
            TextView textView = (TextView) inflate.findViewById(R.id.info_text_view);
            ImageView imageView = (ImageView) inflate.findViewById(R.id.main_info_image_view);
            imageView.setImageDrawable(androidx.core.content.b.getDrawable(activity, i10));
            if (i11 > 0) {
                int c10 = q3.c(i11);
                imageView.setPadding(c10, c10, c10, c10);
            }
            textView.setText(str);
            new MaterialDialog.e(activity).o(inflate, false).f(false).M(q3.e(R.string.close)).K(new MaterialDialog.k() { // from class: com.cv.lufick.common.helper.t0
                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    x0.l(x0.d.this, materialDialog, dialogAction);
                }
            }).P();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static void q(Activity activity, c cVar) {
        if (!f13649a) {
            if (cVar != null) {
                cVar.a();
                return;
            }
            return;
        }
        q2.a aVar = new q2.a(null);
        aVar.k(new b.C0674b(activity).c(R.string.dos_scanner_unlimited_free_sub_title).e(androidx.core.content.b.getDrawable(activity, R.drawable.ic_smartphone_scan_svg)).a(-1).b());
        aVar.k(new b.C0674b(activity).c(R.string.collage_unlock_info).e(androidx.core.content.b.getDrawable(activity, R.drawable.ic_collage_svg)).a(-1).b());
        aVar.k(new b.C0674b(activity).c(R.string.ocr_info_text).e(androidx.core.content.b.getDrawable(activity, R.drawable.ic_ocr_svg)).a(-1).b());
        new MaterialDialog.e(activity).S(R.string.buy_now_pro).a(aVar, null).L(R.string.buy_now).K(new b(activity)).E(R.string.skip_button).I(new a(cVar)).P();
        f13649a = false;
    }
}
