package com.cv.lufick.cloudsystem.sync;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.cameraX.i2;
import com.cv.lufick.cloudsystem.CloudFileSystem;
import com.cv.lufick.cloudsystem.CloudSyncSetting;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.SType;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
/* compiled from: SyncErrorHandler.java */
/* loaded from: classes2.dex */
public class l0 {

    /* renamed from: a  reason: collision with root package name */
    static boolean f13137a = false;

    /* renamed from: b  reason: collision with root package name */
    static boolean f13138b = false;

    private static void i(Context context) {
        try {
            ((NotificationManager) context.getSystemService("notification")).cancel(12321);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static void j(final Context context) {
        if (r0.B() && !f13138b && r0.m() == CONFLICT_MODE.UNDEFINED) {
            new MaterialDialog.e(context).S(R.string.conflict_resolution_needed_title_new).g(false).m(q3.e(R.string.conflict_resolution_needed_info_new)).L(R.string.keep_local_version).K(new MaterialDialog.k() { // from class: com.cv.lufick.cloudsystem.sync.e0
                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    l0.m(context, materialDialog, dialogAction);
                }
            }).E(R.string.keep_cloud_version).I(new MaterialDialog.k() { // from class: com.cv.lufick.cloudsystem.sync.f0
                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    l0.n(context, materialDialog, dialogAction);
                }
            }).e(new DialogInterface.OnCancelListener() { // from class: com.cv.lufick.cloudsystem.sync.g0
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    l0.f13138b = false;
                }
            }).P();
            f13138b = true;
        }
    }

    public static void k(Activity activity) {
        if (r0.E() && r0.y()) {
            new bb.b(activity).h(R.string.old_app_incompatible_sync_warning_msg).p(R.string.f11025ok, new DialogInterface.OnClickListener() { // from class: com.cv.lufick.cloudsystem.sync.d0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    l0.p(dialogInterface, i10);
                }
            }).d(false).w();
        }
    }

    public static void l(Throwable th2, Activity activity, SType sType) {
        DSException dSException;
        DSException dSException2;
        DSException dSException3;
        i(activity);
        if (th2 != null && activity != null) {
            if (th2 instanceof DSException.AuthException) {
                v(activity, th2.getMessage());
            } else if (th2 instanceof DSException.SyncConflictResolutionNeeded) {
                j(activity);
            } else {
                String e10 = q3.e(R.string.sync_error);
                if (w4.s(o6.a.d(th2), "The user has exceeded their Drive storage quota")) {
                    String e11 = q3.e(R.string.cloud_storage_quota_limit_exceeded);
                    if (sType != null) {
                        e11 = e11 + "\nSERVER: " + sType.getDisplayName();
                    }
                    if (th2 instanceof DSException) {
                        if (!TextUtils.isEmpty(((DSException) th2).f13257b)) {
                            e11 = e11 + "\n" + dSException3.f13257b;
                        }
                    }
                    u(th2, activity, e11, e10);
                } else if (w4.s(o6.a.d(th2), "Quota exceeded for quota metric 'Queries' and limit")) {
                    String e12 = q3.e(R.string.query_limit_exceeded_msg);
                    if (sType != null) {
                        e12 = e12 + "\nSERVER: " + sType.getDisplayName();
                    }
                    if (th2 instanceof DSException) {
                        if (!TextUtils.isEmpty(((DSException) th2).f13257b)) {
                            e12 = e12 + "\n" + dSException2.f13257b;
                        }
                    }
                    u(th2, activity, e12, e10);
                } else {
                    String message = th2.getMessage();
                    if (sType != null) {
                        message = message + "\nSERVER: " + sType.getDisplayName();
                    }
                    if (th2 instanceof DSException) {
                        if (!TextUtils.isEmpty(((DSException) th2).f13257b)) {
                            message = message + "\n" + dSException.f13257b;
                        }
                    }
                    u(th2, activity, message, e10);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m(Context context, MaterialDialog materialDialog, DialogAction dialogAction) {
        f13138b = false;
        com.cv.lufick.common.helper.c.d().f().o("CURRENT_SYNC_CONFLICT_MODE", CONFLICT_MODE.KEEP_LOCAL.name());
        a.d(context, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(Context context, MaterialDialog materialDialog, DialogAction dialogAction) {
        f13138b = false;
        com.cv.lufick.common.helper.c.d().f().o("CURRENT_SYNC_CONFLICT_MODE", CONFLICT_MODE.KEEP_REMOTE.name());
        a.d(context, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void p(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        r0.L(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void q(String str, Throwable th2, Activity activity, DialogInterface dialogInterface, int i10) {
        w(activity, o6.a.e(str + "\n", th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void r(Activity activity, MaterialDialog materialDialog, DialogAction dialogAction) {
        f13137a = false;
        for (com.cv.lufick.common.model.i iVar : CVDatabaseHandler.c2().a1()) {
            if (com.cv.lufick.common.helper.c.d().f().j("DEFAULT_ACCOUNT", "").equals(iVar.e())) {
                com.cv.lufick.common.helper.c.d().f().o("DEFAULT_ACCOUNT", "");
                CVDatabaseHandler.c2().a0(iVar);
                LocalDatabase.I0().n();
                CloudFileSystem.e(iVar.f13873a);
                Intent intent = new Intent(activity, CloudSyncSetting.class);
                intent.putExtra("START_SIGN_IN", true);
                activity.startActivity(intent);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t(Activity activity, SpannableStringBuilder spannableStringBuilder, DialogInterface dialogInterface, int i10) {
        i2.x(activity, spannableStringBuilder.toString());
        w4.D1(q3.e(R.string.copied_to_clipboard));
    }

    private static void u(final Throwable th2, final Activity activity, final String str, String str2) {
        new bb.b(activity).u(str2).i(str).p(R.string.close, null).k(R.string.more_details, new DialogInterface.OnClickListener() { // from class: com.cv.lufick.cloudsystem.sync.h0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                l0.q(str, th2, activity, dialogInterface, i10);
            }
        }).w();
    }

    public static void v(final Activity activity, String str) {
        if (str == null) {
            return;
        }
        try {
            if (f13137a) {
                return;
            }
            f13137a = true;
            MaterialDialog.e S = new MaterialDialog.e(activity).S(R.string.login_again);
            S.m(q3.e(R.string.sync) + TokenAuthenticationScheme.SCHEME_DELIMITER + str).M(activity.getString(R.string.login_again)).K(new MaterialDialog.k() { // from class: com.cv.lufick.cloudsystem.sync.i0
                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    l0.r(activity, materialDialog, dialogAction);
                }
            }).e(new DialogInterface.OnCancelListener() { // from class: com.cv.lufick.cloudsystem.sync.j0
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    l0.f13137a = false;
                }
            }).E(R.string.f11025ok).P();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private static void w(final Activity activity, final SpannableStringBuilder spannableStringBuilder) {
        new bb.b(activity).i(spannableStringBuilder).p(R.string.close, null).k(R.string.copy_text, new DialogInterface.OnClickListener() { // from class: com.cv.lufick.cloudsystem.sync.k0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                l0.t(activity, spannableStringBuilder, dialogInterface, i10);
            }
        }).w();
    }
}
