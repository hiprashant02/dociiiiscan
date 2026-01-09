package wf;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import com.google.android.material.snackbar.Snackbar;
import com.lufick.globalappsmodule.R$string;
import com.lufick.globalappsmodule.exception.GlobalException;
/* compiled from: BillingUI.java */
/* loaded from: classes4.dex */
public class b0 {
    public static /* synthetic */ void j(Context context, DialogInterface dialogInterface, int i10) {
        ((Activity) context).recreate();
    }

    public static void s(Context context) {
        if (!(context instanceof Activity)) {
            return;
        }
        try {
            new bb.b(context).h(R$string.activation_restart_info).d(false).p(17039379, new u(context)).k(17039360, null).w();
        } catch (Exception e10) {
            vf.b.a(e10);
        }
    }

    public static void t(Context context, Exception exc) {
        try {
            if ((context instanceof Activity) && exc != null) {
                if (exc instanceof GlobalException.PendingPurchaseException) {
                    x(context);
                } else {
                    new bb.b(context).i(exc.getMessage()).d(false).p(17039370, new t()).w();
                }
            }
        } catch (Exception e10) {
            vf.b.a(e10);
        }
    }

    public static void u(Context context, String str) {
        w(context, null, str, new v());
    }

    public static void v(Context context, String str, String str2) {
        if (!(context instanceof Activity)) {
            return;
        }
        new bb.b(context).u(str).i(str2).d(false).p(17039370, new s()).w();
    }

    public static void w(Context context, String str, String str2, DialogInterface.OnClickListener onClickListener) {
        if (!(context instanceof Activity)) {
            return;
        }
        if (onClickListener == null) {
            onClickListener = new y();
        }
        bb.b p10 = new bb.b(context).i(str2).d(false).p(17039370, onClickListener);
        if (!TextUtils.isEmpty(str)) {
            p10.u(str);
        }
        p10.w();
    }

    public static void x(Context context) {
        if (!(context instanceof Activity)) {
            return;
        }
        v(context, context.getString(R$string.pending_transaction), context.getString(R$string.your_purchase_is_in_pending_state));
    }

    public static void y(Context context, String str, String str2, yf.h hVar) {
        if (!(context instanceof Activity)) {
            return;
        }
        new bb.b(context).u(str).i(str2).d(false).p(R$string.retry, new z(hVar)).k(17039360, new a0()).w();
    }

    public static void z(View view, String str, View.OnClickListener onClickListener) {
        try {
            Snackbar.o0(view, str, -2).q0(R$string.retry, onClickListener).Y();
        } catch (Exception e10) {
            vf.b.a(e10);
            new bb.b(view.getContext()).i(str).d(false).p(R$string.retry, new w(onClickListener)).k(17039360, new x()).w();
        }
    }
}
