package g5;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.CVDatabaseHandler;
import java.util.concurrent.TimeUnit;
/* compiled from: CloudSyncWarningHelper.java */
/* loaded from: classes2.dex */
public class u2 {
    public static long d() {
        return com.cv.lufick.common.helper.c.d().f().h("CLOUD_SYNC_WARNING_LAST_TIME_SHOW_KEY", 0L);
    }

    public static boolean e() {
        return com.cv.lufick.common.helper.c.d().f().d("CLOUD_SYNC_WARNING_NEVER_REMIND_ME_KEY", false);
    }

    public static long f() {
        return TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - d());
    }

    public static /* synthetic */ void g(CompoundButton compoundButton, boolean z10) {
        com.cv.lufick.common.helper.c.d().f().k("CLOUD_SYNC_WARNING_NEVER_REMIND_ME_KEY", z10);
    }

    public static void j(Activity activity) {
        try {
            if (!com.cv.lufick.cloudsystem.sync.r0.E() && !e() && f() >= 7 && CVDatabaseHandler.c2().J1() >= 5) {
                k(activity);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static void k(Activity activity) {
        try {
            View inflate = activity.getLayoutInflater().inflate(R.layout.inflate_cloud_sync_wanring_layout, (ViewGroup) null);
            ((TextView) inflate.findViewById(R.id.message_txt)).setText(com.cv.lufick.common.helper.q3.e(R.string.backup_your_document_to_the_cloud_so_that_your_document_remains_safe));
            ((CheckBox) inflate.findViewById(R.id.never_remind_me_checkbox)).setOnCheckedChangeListener(new r2());
            new bb.b(activity).v(inflate).d(false).p(R.string.add_backup, new s2(activity)).k(R.string.close, new t2()).w();
            com.cv.lufick.common.helper.c.d().f().n("CLOUD_SYNC_WARNING_LAST_TIME_SHOW_KEY", System.currentTimeMillis());
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }
}
