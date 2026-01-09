package s1;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.RoomDatabase;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import kotlin.jvm.internal.r;
import kotlin.text.u;
import u1.i;
import u1.l;
import xj.e0;
import yj.q;
/* compiled from: DBUtil.kt */
/* loaded from: classes.dex */
public final class b {
    public static final void a(i db2) {
        List c10;
        List<String> a10;
        boolean K;
        r.g(db2, "db");
        c10 = q.c();
        Cursor J0 = db2.J0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        try {
            Cursor cursor = J0;
            while (cursor.moveToNext()) {
                c10.add(cursor.getString(0));
            }
            e0 e0Var = e0.f54843a;
            hk.b.a(J0, null);
            a10 = q.a(c10);
            for (String triggerName : a10) {
                r.f(triggerName, "triggerName");
                K = u.K(triggerName, "room_fts_content_sync_", false, 2, null);
                if (K) {
                    db2.G("DROP TRIGGER IF EXISTS " + triggerName);
                }
            }
        } finally {
        }
    }

    public static final Cursor b(RoomDatabase db2, l sqLiteQuery, boolean z10, CancellationSignal cancellationSignal) {
        int i10;
        r.g(db2, "db");
        r.g(sqLiteQuery, "sqLiteQuery");
        Cursor y10 = db2.y(sqLiteQuery, cancellationSignal);
        if (z10 && (y10 instanceof AbstractWindowedCursor)) {
            AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) y10;
            int count = abstractWindowedCursor.getCount();
            if (abstractWindowedCursor.hasWindow()) {
                i10 = abstractWindowedCursor.getWindow().getNumRows();
            } else {
                i10 = count;
            }
            if (i10 < count) {
                return a.a(y10);
            }
            return y10;
        }
        return y10;
    }

    public static final int c(File databaseFile) {
        r.g(databaseFile, "databaseFile");
        FileChannel channel = new FileInputStream(databaseFile).getChannel();
        try {
            ByteBuffer allocate = ByteBuffer.allocate(4);
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(allocate) == 4) {
                allocate.rewind();
                int i10 = allocate.getInt();
                hk.b.a(channel, null);
                return i10;
            }
            throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                hk.b.a(channel, th2);
                throw th3;
            }
        }
    }
}
