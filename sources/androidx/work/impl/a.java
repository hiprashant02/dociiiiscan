package androidx.work.impl;

import android.content.Context;
import java.io.File;
/* compiled from: WorkDatabasePathHelper.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f7041a = new a();

    private a() {
    }

    public final File a(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        File noBackupFilesDir = context.getNoBackupFilesDir();
        kotlin.jvm.internal.r.f(noBackupFilesDir, "context.noBackupFilesDir");
        return noBackupFilesDir;
    }
}
