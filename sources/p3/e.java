package p3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* compiled from: ResourceDecoderRegistry.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f50012a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, List<a<?, ?>>> f50013b = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ResourceDecoderRegistry.java */
    /* loaded from: classes.dex */
    public static class a<T, R> {

        /* renamed from: a  reason: collision with root package name */
        private final Class<T> f50014a;

        /* renamed from: b  reason: collision with root package name */
        final Class<R> f50015b;

        /* renamed from: c  reason: collision with root package name */
        final b3.e<T, R> f50016c;

        public a(Class<T> cls, Class<R> cls2, b3.e<T, R> eVar) {
            this.f50014a = cls;
            this.f50015b = cls2;
            this.f50016c = eVar;
        }

        public boolean a(Class<?> cls, Class<?> cls2) {
            if (this.f50014a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f50015b)) {
                return true;
            }
            return false;
        }
    }

    private synchronized List<a<?, ?>> c(String str) {
        List<a<?, ?>> list;
        if (!this.f50012a.contains(str)) {
            this.f50012a.add(str);
        }
        list = this.f50013b.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f50013b.put(str, list);
        }
        return list;
    }

    public synchronized <T, R> void a(String str, b3.e<T, R> eVar, Class<T> cls, Class<R> cls2) {
        c(str).add(new a<>(cls, cls2, eVar));
    }

    public synchronized <T, R> List<b3.e<T, R>> b(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f50012a) {
            List<a<?, ?>> list = this.f50013b.get(str);
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2)) {
                        arrayList.add(aVar.f50016c);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized <T, R> List<Class<R>> d(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f50012a) {
            List<a<?, ?>> list = this.f50013b.get(str);
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f50015b)) {
                        arrayList.add(aVar.f50015b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized void e(List<String> list) {
        ArrayList<String> arrayList = new ArrayList(this.f50012a);
        this.f50012a.clear();
        for (String str : list) {
            this.f50012a.add(str);
        }
        for (String str2 : arrayList) {
            if (!list.contains(str2)) {
                this.f50012a.add(str2);
            }
        }
    }
}
