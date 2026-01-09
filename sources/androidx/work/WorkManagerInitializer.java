package androidx.work;

import android.content.Context;
import androidx.work.b;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class WorkManagerInitializer implements x1.a<WorkManager> {

    /* renamed from: a  reason: collision with root package name */
    private static final String f6953a = n.i("WrkMgrInitializer");

    @Override // x1.a
    public List<Class<? extends x1.a<?>>> a() {
        return Collections.emptyList();
    }

    @Override // x1.a
    /* renamed from: c */
    public WorkManager b(Context context) {
        n.e().a(f6953a, "Initializing WorkManager with default configuration.");
        WorkManager.j(context, new b.a().a());
        return WorkManager.h(context);
    }
}
