package v1;

import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper;
import kotlin.jvm.internal.r;
import u1.j;
/* compiled from: FrameworkSQLiteOpenHelperFactory.kt */
/* loaded from: classes.dex */
public final class d implements j.c {
    @Override // u1.j.c
    public j a(j.b configuration) {
        r.g(configuration, "configuration");
        return new FrameworkSQLiteOpenHelper(configuration.f53270a, configuration.f53271b, configuration.f53272c, configuration.f53273d, configuration.f53274e);
    }
}
