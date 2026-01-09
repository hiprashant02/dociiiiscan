package androidx.work;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.work.impl.p0;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public abstract class WorkManager {

    /* loaded from: classes.dex */
    public enum UpdateResult {
        NOT_APPLIED,
        APPLIED_IMMEDIATELY,
        APPLIED_FOR_NEXT_RUN
    }

    public static WorkManager h(Context context) {
        return p0.p(context);
    }

    public static void j(Context context, b bVar) {
        p0.j(context, bVar);
    }

    public abstract q a(String str);

    public abstract q b(String str);

    public final q c(w wVar) {
        return d(Collections.singletonList(wVar));
    }

    public abstract q d(List<? extends w> list);

    public abstract q e(String str, ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, r rVar);

    public q f(String str, ExistingWorkPolicy existingWorkPolicy, p pVar) {
        return g(str, existingWorkPolicy, Collections.singletonList(pVar));
    }

    public abstract q g(String str, ExistingWorkPolicy existingWorkPolicy, List<p> list);

    public abstract LiveData<List<WorkInfo>> i(String str);
}
