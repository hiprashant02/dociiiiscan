package v1;

import android.database.sqlite.SQLiteStatement;
import kotlin.jvm.internal.r;
import u1.m;
/* compiled from: FrameworkSQLiteStatement.kt */
/* loaded from: classes.dex */
public final class f extends e implements m {

    /* renamed from: b  reason: collision with root package name */
    private final SQLiteStatement f53860b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(SQLiteStatement delegate) {
        super(delegate);
        r.g(delegate, "delegate");
        this.f53860b = delegate;
    }

    @Override // u1.m
    public int I() {
        return this.f53860b.executeUpdateDelete();
    }

    @Override // u1.m
    public long h0() {
        return this.f53860b.executeInsert();
    }
}
