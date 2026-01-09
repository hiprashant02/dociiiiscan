package g5;

import android.util.Log;
import com.google.android.gms.tasks.Task;
import jd.i;
/* compiled from: FRemoteConfigLoader.java */
/* loaded from: classes2.dex */
public class j5 {

    /* compiled from: FRemoteConfigLoader.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a();
    }

    public static /* synthetic */ void b(a aVar, Task task) {
        if (task.isSuccessful()) {
            boolean booleanValue = ((Boolean) task.getResult()).booleanValue();
            if (booleanValue) {
                aVar.a();
                com.cv.lufick.common.helper.c.d().f().k("FRCONFIG_INITIAL_DATA_FETCHED", true);
            }
            Log.d("DOC_SCANNER", "FIREBASE CONFIG : Config params updated: " + booleanValue);
        }
    }

    public static void c(int i10, a aVar) {
        try {
            com.google.firebase.remoteconfig.a j10 = com.google.firebase.remoteconfig.a.j();
            if (com.cv.lufick.common.helper.c.d().f().d("LOAD_ALWAYS_FIREBASE_CONFIG", false)) {
                j10.s(new i.b().d(0L).c());
            } else if (i10 > 0) {
                j10.s(new i.b().d(i10).c());
            }
            j10.h().addOnCompleteListener(new i5(aVar));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }
}
