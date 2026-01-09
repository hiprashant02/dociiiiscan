package u1;

import android.database.Cursor;
import android.os.Bundle;
import kotlin.jvm.internal.r;
/* compiled from: SupportSQLiteCompat.kt */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final e f53265a = new e();

    private e() {
    }

    public static final void a(Cursor cursor, Bundle extras) {
        r.g(cursor, "cursor");
        r.g(extras, "extras");
        cursor.setExtras(extras);
    }
}
