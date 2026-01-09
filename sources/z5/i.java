package z5;

import android.text.TextUtils;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.misc.SType;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.List;
/* compiled from: CloudInitDefaults.java */
/* loaded from: classes2.dex */
public class i {
    private static void a(com.cv.lufick.common.model.i iVar) {
        try {
            iVar.B(q3.e(R.string.drop_box));
            CVDatabaseHandler.c2().r(iVar);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private static void b(com.cv.lufick.common.model.i iVar) {
        try {
            GoogleSignInAccount lastSignedInAccount = GoogleSignIn.getLastSignedInAccount(com.cv.lufick.common.helper.c.d());
            if (lastSignedInAccount != null && TextUtils.equals(iVar.a(), lastSignedInAccount.getEmail())) {
                if (lastSignedInAccount.getPhotoUrl() != null) {
                    iVar.o(lastSignedInAccount.getPhotoUrl().toString());
                }
                iVar.B(lastSignedInAccount.getDisplayName());
                CVDatabaseHandler.c2().r(iVar);
                return;
            }
            iVar.B(q3.e(R.string.google_drive));
            CVDatabaseHandler.c2().r(iVar);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static void c() {
        try {
            if (com.cv.lufick.common.helper.e0.S("OLD_CLOUD_INIT_NAME")) {
                List<com.cv.lufick.common.model.i> a12 = CVDatabaseHandler.c2().a1();
                if (a12.size() == 0) {
                    return;
                }
                for (com.cv.lufick.common.model.i iVar : a12) {
                    if (TextUtils.isEmpty(iVar.m())) {
                        if (iVar.j() == SType.GOOGLE_DRIVE) {
                            b(iVar);
                        } else if (iVar.j() == SType.DROP_BOX) {
                            a(iVar);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }
}
