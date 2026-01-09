package v1;

import android.database.sqlite.SQLiteProgram;
import kotlin.jvm.internal.r;
import u1.k;
/* compiled from: FrameworkSQLiteProgram.kt */
/* loaded from: classes.dex */
public class e implements k {

    /* renamed from: a  reason: collision with root package name */
    private final SQLiteProgram f53859a;

    public e(SQLiteProgram delegate) {
        r.g(delegate, "delegate");
        this.f53859a = delegate;
    }

    @Override // u1.k
    public void F0(int i10, byte[] value) {
        r.g(value, "value");
        this.f53859a.bindBlob(i10, value);
    }

    @Override // u1.k
    public void S0(int i10) {
        this.f53859a.bindNull(i10);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f53859a.close();
    }

    @Override // u1.k
    public void i(int i10, double d10) {
        this.f53859a.bindDouble(i10, d10);
    }

    @Override // u1.k
    public void m0(int i10, String value) {
        r.g(value, "value");
        this.f53859a.bindString(i10, value);
    }

    @Override // u1.k
    public void z0(int i10, long j10) {
        this.f53859a.bindLong(i10, j10);
    }
}
