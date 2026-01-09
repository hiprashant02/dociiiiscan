package q1;

import androidx.lifecycle.LiveData;
import androidx.room.RoomDatabase;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.Callable;
/* compiled from: InvalidationLiveDataContainer.kt */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f50795a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<LiveData<?>> f50796b;

    public l(RoomDatabase database) {
        kotlin.jvm.internal.r.g(database, "database");
        this.f50795a = database;
        Set<LiveData<?>> newSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        kotlin.jvm.internal.r.f(newSetFromMap, "newSetFromMap(IdentityHashMap())");
        this.f50796b = newSetFromMap;
    }

    public final <T> LiveData<T> a(String[] tableNames, boolean z10, Callable<T> computeFunction) {
        kotlin.jvm.internal.r.g(tableNames, "tableNames");
        kotlin.jvm.internal.r.g(computeFunction, "computeFunction");
        return new y(this.f50795a, this, z10, computeFunction, tableNames);
    }

    public final void b(LiveData<?> liveData) {
        kotlin.jvm.internal.r.g(liveData, "liveData");
        this.f50796b.add(liveData);
    }

    public final void c(LiveData<?> liveData) {
        kotlin.jvm.internal.r.g(liveData, "liveData");
        this.f50796b.remove(liveData);
    }
}
