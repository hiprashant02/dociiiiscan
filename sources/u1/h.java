package u1;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.util.List;
import kotlin.jvm.internal.r;
/* compiled from: SupportSQLiteCompat.kt */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public static final h f53266a = new h();

    private h() {
    }

    public static final List<Uri> a(Cursor cursor) {
        List<Uri> notificationUris;
        r.g(cursor, "cursor");
        notificationUris = cursor.getNotificationUris();
        r.d(notificationUris);
        return notificationUris;
    }

    public static final void b(Cursor cursor, ContentResolver cr, List<? extends Uri> uris) {
        r.g(cursor, "cursor");
        r.g(cr, "cr");
        r.g(uris, "uris");
        cursor.setNotificationUris(cr, uris);
    }
}
