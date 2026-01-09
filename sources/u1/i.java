package u1;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.util.Pair;
import java.io.Closeable;
import java.util.List;
/* compiled from: SupportSQLiteDatabase.kt */
/* loaded from: classes.dex */
public interface i extends Closeable {
    int A0(String str, int i10, ContentValues contentValues, String str2, Object[] objArr);

    void B();

    List<Pair<String, String>> E();

    void G(String str);

    Cursor J0(String str);

    void N();

    void O(String str, Object[] objArr);

    void P();

    void R();

    boolean U0();

    Cursor d1(l lVar, CancellationSignal cancellationSignal);

    String getPath();

    boolean h1();

    boolean isOpen();

    m r0(String str);

    Cursor y0(l lVar);
}
