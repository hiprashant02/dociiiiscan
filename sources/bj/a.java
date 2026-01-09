package bj;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
/* compiled from: CollectionUtils.java */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    static final long[] f7711a = new long[0];

    /* renamed from: b  reason: collision with root package name */
    private static final zi.a f7712b = new C0118a();

    /* JADX WARN: Multi-variable type inference failed */
    public static <TypeT> List<TypeT> a(Collection<TypeT> collection, TypeT typet, zi.b<TypeT, TypeT, Boolean> bVar) {
        if (collection == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(collection);
        boolean z10 = false;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (((Boolean) bVar.apply(arrayList.get(i10), typet)).booleanValue()) {
                arrayList.set(i10, typet);
                z10 = true;
            }
        }
        if (!z10) {
            arrayList.add(typet);
        }
        return arrayList;
    }

    @SafeVarargs
    public static <TypeT> List<TypeT> b(List<TypeT>... listArr) {
        if (listArr != null && listArr.length != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = new CopyOnWriteArrayList(listArr).iterator();
            while (it2.hasNext()) {
                List list = (List) it2.next();
                if (i(list)) {
                    Iterator it3 = new CopyOnWriteArrayList(list).iterator();
                    while (it3.hasNext()) {
                        arrayList.add(it3.next());
                    }
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public static <TypeT> List<TypeT> c(List<TypeT> list) {
        if (list == null) {
            return new ArrayList();
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(list);
        ArrayList arrayList = new ArrayList(copyOnWriteArrayList.size());
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next());
        }
        return arrayList;
    }

    public static <KeyT, ValueT> Map<KeyT, ValueT> d(Map<KeyT, ValueT> map) {
        if (map == null) {
            return new HashMap();
        }
        Map synchronizedMap = Collections.synchronizedMap(map);
        HashMap hashMap = new HashMap();
        hashMap.putAll(synchronizedMap);
        return hashMap;
    }

    public static <TypeT> List<TypeT> e(List<TypeT> list) {
        if (g(list)) {
            return new ArrayList();
        }
        return list;
    }

    public static <TypeT> List<TypeT> f(Collection<TypeT> collection, zi.a<TypeT, Boolean> aVar) {
        if (collection == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(collection.size());
        for (TypeT typet : collection) {
            if (aVar.apply(typet).booleanValue()) {
                arrayList.add(typet);
            }
        }
        return arrayList;
    }

    public static <TypeT> boolean g(Collection<TypeT> collection) {
        if (collection != null && !collection.isEmpty()) {
            return false;
        }
        return true;
    }

    public static <TypeT> boolean h(TypeT[] typetArr) {
        if (typetArr != null && typetArr.length != 0) {
            return false;
        }
        return true;
    }

    public static <TypeT> boolean i(Collection<TypeT> collection) {
        return !g(collection);
    }

    public static <TypeT> boolean j(TypeT[] typetArr) {
        return !h(typetArr);
    }

    public static <TypeT, ReturnT> List<ReturnT> k(Collection<TypeT> collection, zi.a<TypeT, ReturnT> aVar) {
        if (collection == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(collection.size());
        for (TypeT typet : collection) {
            arrayList.add(aVar.apply(typet));
        }
        return arrayList;
    }

    public static <TypeT> List<TypeT> l(List<TypeT> list) {
        return Collections.unmodifiableList(e(list));
    }

    /* compiled from: CollectionUtils.java */
    /* renamed from: bj.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    static class C0118a implements zi.a {
        C0118a() {
        }

        @Override // zi.a
        public Object apply(Object obj) {
            return obj;
        }
    }
}
