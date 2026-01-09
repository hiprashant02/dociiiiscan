package q1;

import androidx.room.RoomDatabase;
/* compiled from: EntityDeletionOrUpdateAdapter.kt */
/* loaded from: classes.dex */
public abstract class h<T> extends b0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(RoomDatabase database) {
        super(database);
        kotlin.jvm.internal.r.g(database, "database");
    }

    protected abstract void i(u1.m mVar, T t10);

    public final int j(T t10) {
        u1.m b10 = b();
        try {
            i(b10, t10);
            return b10.I();
        } finally {
            h(b10);
        }
    }
}
