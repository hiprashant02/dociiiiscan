package sa;

import android.util.SparseArray;
import com.google.android.datatransport.Priority;
import java.util.HashMap;
/* compiled from: PriorityMapping.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static SparseArray<Priority> f52363a = new SparseArray<>();

    /* renamed from: b  reason: collision with root package name */
    private static HashMap<Priority, Integer> f52364b;

    static {
        HashMap<Priority, Integer> hashMap = new HashMap<>();
        f52364b = hashMap;
        hashMap.put(Priority.DEFAULT, 0);
        f52364b.put(Priority.VERY_LOW, 1);
        f52364b.put(Priority.HIGHEST, 2);
        for (Priority priority : f52364b.keySet()) {
            f52363a.append(f52364b.get(priority).intValue(), priority);
        }
    }

    public static int a(Priority priority) {
        Integer num = f52364b.get(priority);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + priority);
    }

    public static Priority b(int i10) {
        Priority priority = f52363a.get(i10);
        if (priority != null) {
            return priority;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i10);
    }
}
