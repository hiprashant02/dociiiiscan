package g5;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.core.content.pm.v;
import androidx.core.graphics.drawable.IconCompat;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.docscanner.trash.TrashActivity;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.util.Collections;
import java.util.List;
/* compiled from: DesktopShortcutHelper.java */
/* loaded from: classes2.dex */
public class v3 {
    public static void B(Intent intent, View view, AppMainActivity appMainActivity) {
        try {
            long o10 = o(intent);
            long n10 = n(intent);
            if (o10 != 0) {
                com.cv.lufick.common.model.q S1 = CVDatabaseHandler.c2().S1(o10);
                if (S1 != null && S1.A() != 0) {
                    view.postDelayed(new p3(S1, appMainActivity), 500L);
                } else {
                    Toast.makeText(appMainActivity, (int) R.string.document_has_been_deleted, 1).show();
                }
            } else if (n10 != 0) {
                com.cv.lufick.common.model.e F1 = CVDatabaseHandler.c2().F1(n10);
                if (F1 != null && F1.i() != 0) {
                    view.postDelayed(new q3(F1, appMainActivity), 500L);
                } else {
                    Toast.makeText(appMainActivity, (int) R.string.folder_has_been_deleted, 1).show();
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static void C(String str) {
        com.cv.lufick.common.helper.c.d().f().o(String.valueOf(str), str);
    }

    public static boolean D(Context context, String str) {
        List<Object> pinnedShortcuts;
        String id2;
        try {
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        if (Build.VERSION.SDK_INT >= 25) {
            ShortcutManager a10 = androidx.core.content.pm.w.a(context.getSystemService(ShortcutManager.class));
            if (a10 != null) {
                pinnedShortcuts = a10.getPinnedShortcuts();
                for (Object obj : pinnedShortcuts) {
                    id2 = j3.a(obj).getId();
                    if (id2.equals(str)) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        return r(str);
    }

    public static void E(Context context, com.cv.lufick.common.model.q qVar, com.cv.lufick.common.model.e eVar, String str) {
        bb.b bVar = new bb.b(context);
        bVar.i(com.cv.lufick.common.helper.q3.e(R.string.are_you_want_to_create_shortcut) + " \"" + str + "\" " + com.cv.lufick.common.helper.q3.e(R.string.on_your_phone_screen) + "\n\n\n\n** " + com.cv.lufick.common.helper.q3.e(R.string.shortcut_extra_permission_warning)).d(false).p(R.string.yes, new n3(qVar, context, eVar)).l(com.cv.lufick.common.helper.q3.e(R.string.close), new o3()).w();
    }

    public static void F(Context context) {
        new bb.b(context).i(com.cv.lufick.common.helper.q3.e(R.string.shortcut_already_exists)).p(R.string.f11025ok, new m3()).w();
    }

    public static void G(Activity activity, String str, long j10) {
        ShortcutManager a10;
        List<Object> pinnedShortcuts;
        String id2;
        String id3;
        ShortcutInfo.Builder shortLabel;
        ShortcutInfo build;
        try {
            if (Build.VERSION.SDK_INT >= 25 && (a10 = androidx.core.content.pm.w.a(activity.getSystemService(ShortcutManager.class))) != null) {
                pinnedShortcuts = a10.getPinnedShortcuts();
                for (Object obj : pinnedShortcuts) {
                    ShortcutInfo a11 = j3.a(obj);
                    id2 = a11.getId();
                    if (id2.equals(String.valueOf(j10))) {
                        androidx.core.content.pm.m.a();
                        id3 = a11.getId();
                        shortLabel = androidx.core.content.pm.g.a(activity, id3).setShortLabel(str);
                        build = shortLabel.build();
                        a10.updateShortcuts(Collections.singletonList(build));
                        return;
                    }
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static Bitmap j(dh.c cVar) {
        Bitmap createBitmap = Bitmap.createBitmap(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        cVar.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        cVar.draw(canvas);
        return createBitmap;
    }

    public static void k(Context context, com.cv.lufick.common.model.e eVar) {
        if (androidx.core.content.pm.z.a(context.getApplicationContext())) {
            try {
                String valueOf = String.valueOf(eVar.i());
                if (!D(context, valueOf)) {
                    androidx.core.content.pm.z.b(context, new v.a(context, valueOf).c(new Intent(context, AppMainActivity.class).putExtra("bucketShortcutKey", eVar.i()).putExtra("isShortcut", true).setAction("android.intent.action.MAIN")).e(eVar.n()).b(IconCompat.g(m(context, eVar))).a(), null);
                    Toast.makeText(context, com.cv.lufick.common.helper.q3.e(R.string.shortcut_created), 0).show();
                } else {
                    F(context);
                }
                return;
            } catch (Exception e10) {
                Toast.makeText(context, o6.a.h(e10), 1).show();
                return;
            }
        }
        Toast.makeText(context, (int) R.string.does_not_support_shortcut_icon, 1).show();
    }

    public static void l(Context context, com.cv.lufick.common.model.q qVar) {
        if (androidx.core.content.pm.z.a(context.getApplicationContext())) {
            try {
                String valueOf = String.valueOf(qVar.A());
                if (!D(context, valueOf)) {
                    androidx.core.content.pm.z.b(context.getApplicationContext(), new v.a(context, valueOf).c(new Intent(context.getApplicationContext(), AppMainActivity.class).putExtra("bucketShortcutKey", qVar.g()).putExtra("folderShortcutKey", qVar.A()).putExtra("isShortcut", true).setAction("android.intent.action.MAIN")).e(qVar.D()).b(p(context, qVar)).a(), null);
                    Toast.makeText(context, com.cv.lufick.common.helper.q3.e(R.string.shortcut_created), 0).show();
                    C(valueOf);
                } else {
                    F(context);
                }
                return;
            } catch (Exception e10) {
                Toast.makeText(context, o6.a.h(e10), 0).show();
                return;
            }
        }
        Toast.makeText(context, com.cv.lufick.common.helper.q3.e(R.string.does_not_support_shortcut_icon), 1).show();
    }

    public static Bitmap m(Context context, com.cv.lufick.common.model.e eVar) {
        return j(new dh.c(context, CommunityMaterial.Icon2.cmd_folder).k(h6.k.b(eVar)));
    }

    public static long n(Intent intent) {
        try {
            Bundle extras = intent.getExtras();
            if (extras == null) {
                return 0L;
            }
            return extras.getLong("bucketShortcutKey");
        } catch (Throwable th2) {
            vf.b.a(th2);
            return 0L;
        }
    }

    public static long o(Intent intent) {
        try {
            Bundle extras = intent.getExtras();
            if (extras == null) {
                return 0L;
            }
            return extras.getLong("folderShortcutKey");
        } catch (Throwable th2) {
            vf.b.a(th2);
            return 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static androidx.core.graphics.drawable.IconCompat p(android.content.Context r5, com.cv.lufick.common.model.q r6) {
        /*
            java.util.List r0 = r6.G()
            r1 = 1
            if (r0 == 0) goto L36
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L36
            r2 = 0
            java.lang.Object r3 = r0.get(r2)
            if (r3 == 0) goto L36
            java.io.File r3 = new java.io.File
            java.lang.Object r4 = r0.get(r2)
            java.lang.String r4 = (java.lang.String) r4
            r3.<init>(r4)
            boolean r3 = r3.exists()
            if (r3 == 0) goto L36
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L32
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L32
            r3 = 150(0x96, float:2.1E-43)
            android.graphics.Bitmap r0 = com.cv.lufick.common.helper.q1.c(r0, r3, r2, r1)     // Catch: java.lang.Throwable -> L32
            goto L37
        L32:
            r0 = move-exception
            o6.a.h(r0)
        L36:
            r0 = 0
        L37:
            if (r0 != 0) goto L5b
            boolean r0 = com.cv.lufick.common.helper.y0.f(r6)
            if (r0 == 0) goto L48
            dh.c r5 = h6.k.c(r6, r1)
            android.graphics.Bitmap r0 = j(r5)
            goto L5b
        L48:
            dh.c r6 = new dh.c
            com.mikepenz.community_material_typeface_library.CommunityMaterial$Icon2 r0 = com.mikepenz.community_material_typeface_library.CommunityMaterial.Icon2.cmd_file_document
            r6.<init>(r5, r0)
            int r5 = com.lufick.globalappsmodule.theme.b.f()
            dh.c r5 = r6.k(r5)
            android.graphics.Bitmap r0 = j(r5)
        L5b:
            androidx.core.graphics.drawable.IconCompat r5 = androidx.core.graphics.drawable.IconCompat.g(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: g5.v3.p(android.content.Context, com.cv.lufick.common.model.q):androidx.core.graphics.drawable.IconCompat");
    }

    public static boolean q(Intent intent) {
        if (intent == null || intent.getExtras() == null || !intent.getExtras().getBoolean("isShortcut", false)) {
            return false;
        }
        return true;
    }

    public static boolean r(String str) {
        if (com.cv.lufick.common.helper.c.d().f().j(str, null) != null) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ void s(AppMainActivity appMainActivity, com.cv.lufick.common.model.q qVar, boolean z10) {
        to.c.d().p(new com.cv.lufick.common.misc.r0());
        appMainActivity.j0(qVar, -1);
    }

    public static /* synthetic */ void t(AppMainActivity appMainActivity, com.cv.lufick.common.model.q qVar, boolean z10) {
        to.c.d().p(new com.cv.lufick.common.misc.r0());
        appMainActivity.j0(qVar, -1);
    }

    public static /* synthetic */ void u(com.cv.lufick.common.model.q qVar, AppMainActivity appMainActivity) {
        try {
            if (qVar.B() == 0) {
                if (com.cv.lufick.common.helper.m3.i(qVar)) {
                    n5.p.E(appMainActivity, qVar, new r3(appMainActivity, qVar));
                } else {
                    com.cv.lufick.common.model.e b10 = com.cv.lufick.common.helper.m3.b(appMainActivity.W(qVar));
                    if (b10 != null) {
                        n5.p.E(appMainActivity, b10, new s3(appMainActivity, qVar));
                    } else {
                        appMainActivity.j0(qVar, -1);
                    }
                }
            } else {
                appMainActivity.startActivity(new Intent(appMainActivity, TrashActivity.class));
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static /* synthetic */ void v(AppMainActivity appMainActivity, com.cv.lufick.common.model.e eVar, boolean z10) {
        to.c.d().p(new com.cv.lufick.common.misc.r0());
        appMainActivity.j0(eVar, -1);
    }

    public static /* synthetic */ void w(AppMainActivity appMainActivity, com.cv.lufick.common.model.e eVar, boolean z10) {
        to.c.d().p(new com.cv.lufick.common.misc.r0());
        appMainActivity.j0(eVar, -1);
    }

    public static /* synthetic */ void x(com.cv.lufick.common.model.e eVar, AppMainActivity appMainActivity) {
        try {
            if (eVar.l() == 0) {
                if (com.cv.lufick.common.helper.m3.i(eVar)) {
                    n5.p.E(appMainActivity, eVar, new t3(appMainActivity, eVar));
                } else {
                    com.cv.lufick.common.model.e b10 = com.cv.lufick.common.helper.m3.b(appMainActivity.W(eVar));
                    if (b10 != null) {
                        n5.p.E(appMainActivity, b10, new u3(appMainActivity, b10));
                    } else {
                        appMainActivity.j0(eVar, -1);
                    }
                }
            } else {
                appMainActivity.startActivity(new Intent(appMainActivity, TrashActivity.class));
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static /* synthetic */ void y(com.cv.lufick.common.model.q qVar, Context context, com.cv.lufick.common.model.e eVar, DialogInterface dialogInterface, int i10) {
        if (qVar != null) {
            l(context, qVar);
        } else {
            k(context, eVar);
        }
        dialogInterface.dismiss();
    }
}
