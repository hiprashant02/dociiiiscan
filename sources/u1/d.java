package u1;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.r;
/* compiled from: SupportSQLiteCompat.kt */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final d f53264a = new d();

    private d() {
    }

    public static final File a(Context context) {
        r.g(context, "context");
        File noBackupFilesDir = context.getNoBackupFilesDir();
        r.f(noBackupFilesDir, "context.noBackupFilesDir");
        return noBackupFilesDir;
    }
}
