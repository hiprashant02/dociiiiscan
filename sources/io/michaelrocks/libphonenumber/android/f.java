package io.michaelrocks.libphonenumber.android;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: MetadataManager.java */
/* loaded from: classes5.dex */
final class f {

    /* renamed from: f  reason: collision with root package name */
    private static final Logger f46686f = Logger.getLogger(f.class.getName());

    /* renamed from: a  reason: collision with root package name */
    private final e f46687a;

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentHashMap<Integer, k> f46688b = new ConcurrentHashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private final ConcurrentHashMap<String, k> f46689c = new ConcurrentHashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private final Set<Integer> f46690d = a.a();

    /* renamed from: e  reason: collision with root package name */
    private final Set<String> f46691e = n.a();

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(e eVar) {
        this.f46687a = eVar;
    }

    private static List<k> b(String str, e eVar) {
        InputStream a10 = eVar.a(str);
        if (a10 != null) {
            List<k> b10 = c(a10).b();
            if (b10.size() != 0) {
                return b10;
            }
            throw new IllegalStateException("empty metadata: " + str);
        }
        throw new IllegalStateException("missing metadata: " + str);
    }

    private static l c(InputStream inputStream) {
        ObjectInputStream objectInputStream = null;
        try {
            try {
                ObjectInputStream objectInputStream2 = new ObjectInputStream(inputStream);
                try {
                    l lVar = new l();
                    try {
                        lVar.readExternal(objectInputStream2);
                        try {
                            objectInputStream2.close();
                        } catch (IOException e10) {
                            f46686f.log(Level.WARNING, "error closing input stream (ignored)", (Throwable) e10);
                        }
                        return lVar;
                    } catch (IOException e11) {
                        throw new RuntimeException("cannot load/parse metadata", e11);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    objectInputStream = objectInputStream2;
                    try {
                        if (objectInputStream != null) {
                            objectInputStream.close();
                        } else {
                            inputStream.close();
                        }
                    } catch (IOException e12) {
                        f46686f.log(Level.WARNING, "error closing input stream (ignored)", (Throwable) e12);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e13) {
            throw new RuntimeException("cannot load/parse metadata", e13);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T> k a(T t10, ConcurrentHashMap<T, k> concurrentHashMap, String str) {
        k kVar = concurrentHashMap.get(t10);
        if (kVar != null) {
            return kVar;
        }
        String str2 = str + "_" + t10;
        List<k> b10 = b(str2, this.f46687a);
        if (b10.size() > 1) {
            f46686f.log(Level.WARNING, "more than one metadata in file " + str2);
        }
        k kVar2 = b10.get(0);
        k putIfAbsent = concurrentHashMap.putIfAbsent(t10, kVar2);
        if (putIfAbsent != null) {
            return putIfAbsent;
        }
        return kVar2;
    }
}
