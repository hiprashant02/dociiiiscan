package androidx.core.content.pm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ShortcutManager;
import android.os.Build;
/* compiled from: ShortcutManagerCompat.java */
/* loaded from: classes.dex */
public class z {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ShortcutManagerCompat.java */
    /* loaded from: classes.dex */
    public class a extends BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IntentSender f4572a;

        a(IntentSender intentSender) {
            this.f4572a = intentSender;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                this.f4572a.sendIntent(context, 0, null, null, null);
            } catch (IntentSender.SendIntentException unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(android.content.Context r4) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto L15
            java.lang.Class<android.content.pm.ShortcutManager> r0 = android.content.pm.ShortcutManager.class
            java.lang.Object r4 = r4.getSystemService(r0)
            android.content.pm.ShortcutManager r4 = androidx.core.content.pm.w.a(r4)
            boolean r4 = androidx.core.content.pm.y.a(r4)
            return r4
        L15:
            java.lang.String r0 = "com.android.launcher.permission.INSTALL_SHORTCUT"
            int r1 = androidx.core.content.b.checkSelfPermission(r4, r0)
            r2 = 0
            if (r1 == 0) goto L1f
            return r2
        L1f:
            android.content.pm.PackageManager r4 = r4.getPackageManager()
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r3 = "com.android.launcher.action.INSTALL_SHORTCUT"
            r1.<init>(r3)
            java.util.List r4 = r4.queryBroadcastReceivers(r1, r2)
            java.util.Iterator r4 = r4.iterator()
        L32:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L50
            java.lang.Object r1 = r4.next()
            android.content.pm.ResolveInfo r1 = (android.content.pm.ResolveInfo) r1
            android.content.pm.ActivityInfo r1 = r1.activityInfo
            java.lang.String r1 = r1.permission
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 != 0) goto L4e
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L32
        L4e:
            r4 = 1
            return r4
        L50:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.pm.z.a(android.content.Context):boolean");
    }

    public static boolean b(Context context, v vVar, IntentSender intentSender) {
        boolean requestPinShortcut;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 <= 31 && vVar.c(1)) {
            return false;
        }
        if (i10 >= 26) {
            requestPinShortcut = w.a(context.getSystemService(ShortcutManager.class)).requestPinShortcut(vVar.d(), intentSender);
            return requestPinShortcut;
        } else if (!a(context)) {
            return false;
        } else {
            Intent a10 = vVar.a(new Intent("com.android.launcher.action.INSTALL_SHORTCUT"));
            if (intentSender == null) {
                context.sendBroadcast(a10);
                return true;
            }
            context.sendOrderedBroadcast(a10, null, new a(intentSender), null, -1, null, null);
            return true;
        }
    }
}
