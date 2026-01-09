package com.vungle.ads.internal.persistence;

import com.vungle.ads.internal.util.g;
import com.vungle.ads.internal.util.p;
import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* compiled from: FilePreferences.kt */
/* loaded from: classes5.dex */
public final class b {
    public static final String FILENAME = "settings_vungle";
    public static final String TPAT_FAILED_FILENAME = "vngFailedTpats";
    private final File file;
    private final Executor ioExecutor;
    private final ConcurrentHashMap<String, Object> values;
    public static final a Companion = new a(null);
    private static final ConcurrentHashMap<String, b> filePreferenceMap = new ConcurrentHashMap<>();

    public /* synthetic */ b(Executor executor, p pVar, String str, j jVar) {
        this(executor, pVar, str);
    }

    /* renamed from: apply$lambda-0 */
    public static final void m63apply$lambda0(b this$0, Serializable serializable) {
        r.g(this$0, "this$0");
        r.g(serializable, "$serializable");
        g.writeSerializable(this$0.file, serializable);
    }

    public static final synchronized b get(Executor executor, p pVar, String str) {
        b bVar;
        synchronized (b.class) {
            bVar = Companion.get(executor, pVar, str);
        }
        return bVar;
    }

    public final void apply() {
        this.ioExecutor.execute(new com.vungle.ads.internal.persistence.a(this, new HashMap(this.values)));
    }

    public final boolean getBoolean(String key, boolean z10) {
        r.g(key, "key");
        Object obj = this.values.get(key);
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : z10;
    }

    public final int getInt(String key, int i10) {
        r.g(key, "key");
        Object obj = this.values.get(key);
        if (obj instanceof Integer) {
            return ((Number) obj).intValue();
        }
        return i10;
    }

    public final long getLong(String key, long j10) {
        r.g(key, "key");
        Object obj = this.values.get(key);
        if (obj instanceof Long) {
            return ((Number) obj).longValue();
        }
        return j10;
    }

    public final String getString(String key, String defaultValue) {
        r.g(key, "key");
        r.g(defaultValue, "defaultValue");
        Object obj = this.values.get(key);
        return obj instanceof String ? (String) obj : defaultValue;
    }

    public final HashSet<String> getStringSet(String key, HashSet<String> defaultValue) {
        r.g(key, "key");
        r.g(defaultValue, "defaultValue");
        Object obj = this.values.get(key);
        if (obj instanceof HashSet) {
            return com.vungle.ads.internal.util.b.getNewHashSet((HashSet) obj);
        }
        return defaultValue;
    }

    public final b put(String key, boolean z10) {
        r.g(key, "key");
        this.values.put(key, Boolean.valueOf(z10));
        return this;
    }

    public final b remove(String key) {
        r.g(key, "key");
        if (this.values.containsKey(key)) {
            this.values.remove(key);
        }
        return this;
    }

    private b(Executor executor, p pVar, String str) {
        this.ioExecutor = executor;
        File file = new File(pVar.getSharedPrefsDir(), str);
        this.file = file;
        ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
        this.values = concurrentHashMap;
        Object readSerializable = g.readSerializable(file);
        if (readSerializable instanceof HashMap) {
            concurrentHashMap.putAll((HashMap) readSerializable);
        }
    }

    public final b put(String key, String value) {
        r.g(key, "key");
        r.g(value, "value");
        this.values.put(key, value);
        return this;
    }

    public final Boolean getBoolean(String key) {
        r.g(key, "key");
        Object obj = this.values.get(key);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        return null;
    }

    public final String getString(String key) {
        r.g(key, "key");
        Object obj = this.values.get(key);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final b put(String key, int i10) {
        r.g(key, "key");
        this.values.put(key, Integer.valueOf(i10));
        return this;
    }

    public final b put(String key, HashSet<String> hashSet) {
        r.g(key, "key");
        this.values.put(key, com.vungle.ads.internal.util.b.getNewHashSet(hashSet));
        return this;
    }

    public final b put(String key, long j10) {
        r.g(key, "key");
        this.values.put(key, Long.valueOf(j10));
        return this;
    }

    /* synthetic */ b(Executor executor, p pVar, String str, int i10, j jVar) {
        this(executor, pVar, (i10 & 4) != 0 ? FILENAME : str);
    }

    /* compiled from: FilePreferences.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }

        public static /* synthetic */ b get$default(a aVar, Executor executor, p pVar, String str, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                str = b.FILENAME;
            }
            return aVar.get(executor, pVar, str);
        }

        public final synchronized b get(Executor ioExecutor, p pathProvider, String filename) {
            Object obj;
            Object putIfAbsent;
            r.g(ioExecutor, "ioExecutor");
            r.g(pathProvider, "pathProvider");
            r.g(filename, "filename");
            ConcurrentHashMap concurrentHashMap = b.filePreferenceMap;
            obj = concurrentHashMap.get(filename);
            if (obj == null && (putIfAbsent = concurrentHashMap.putIfAbsent(filename, (obj = new b(ioExecutor, pathProvider, filename, null)))) != null) {
                obj = putIfAbsent;
            }
            r.f(obj, "filePreferenceMap.getOrP…, filename)\n            }");
            return (b) obj;
        }

        public static /* synthetic */ void getFILENAME$annotations() {
        }
    }
}
