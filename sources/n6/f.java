package n6;

import android.content.Context;
import com.cv.lufick.common.db.AbstractSyncDatabase;
/* compiled from: SnapshotDatabase.java */
/* loaded from: classes2.dex */
public class f extends AbstractSyncDatabase {
    public f(Context context) {
        super(context, "SnapshotDB");
    }

    public static boolean q() {
        return com.cv.lufick.common.helper.c.d().getDatabasePath("SnapshotDB").exists();
    }
}
