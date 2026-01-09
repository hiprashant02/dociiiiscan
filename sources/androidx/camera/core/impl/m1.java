package androidx.camera.core.impl;

import android.util.ArrayMap;
import androidx.camera.core.impl.Config;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
/* compiled from: OptionsBundle.java */
/* loaded from: classes.dex */
public class m1 implements Config {
    protected static final Comparator<Config.a<?>> J;
    private static final m1 K;
    protected final TreeMap<Config.a<?>, Map<Config.OptionPriority, Object>> I;

    static {
        Comparator<Config.a<?>> comparator = new Comparator() { // from class: androidx.camera.core.impl.l1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int b02;
                b02 = m1.b0((Config.a) obj, (Config.a) obj2);
                return b02;
            }
        };
        J = comparator;
        K = new m1(new TreeMap(comparator));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m1(TreeMap<Config.a<?>, Map<Config.OptionPriority, Object>> treeMap) {
        this.I = treeMap;
    }

    public static m1 Z() {
        return K;
    }

    public static m1 a0(Config config) {
        if (m1.class.equals(config.getClass())) {
            return (m1) config;
        }
        TreeMap treeMap = new TreeMap(J);
        for (Config.a<?> aVar : config.e()) {
            Set<Config.OptionPriority> f10 = config.f(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (Config.OptionPriority optionPriority : f10) {
                arrayMap.put(optionPriority, config.d(aVar, optionPriority));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new m1(treeMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int b0(Config.a aVar, Config.a aVar2) {
        return aVar.c().compareTo(aVar2.c());
    }

    @Override // androidx.camera.core.impl.Config
    public <ValueT> ValueT a(Config.a<ValueT> aVar) {
        Map<Config.OptionPriority, Object> map = this.I.get(aVar);
        if (map != null) {
            return (ValueT) map.get((Config.OptionPriority) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }

    @Override // androidx.camera.core.impl.Config
    public boolean b(Config.a<?> aVar) {
        return this.I.containsKey(aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x001a  */
    @Override // androidx.camera.core.impl.Config
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(java.lang.String r4, androidx.camera.core.impl.Config.b r5) {
        /*
            r3 = this;
            java.lang.Class<java.lang.Void> r0 = java.lang.Void.class
            androidx.camera.core.impl.Config$a r0 = androidx.camera.core.impl.Config.a.a(r4, r0)
            java.util.TreeMap<androidx.camera.core.impl.Config$a<?>, java.util.Map<androidx.camera.core.impl.Config$OptionPriority, java.lang.Object>> r1 = r3.I
            java.util.SortedMap r0 = r1.tailMap(r0)
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L14:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3d
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            androidx.camera.core.impl.Config$a r2 = (androidx.camera.core.impl.Config.a) r2
            java.lang.String r2 = r2.c()
            boolean r2 = r2.startsWith(r4)
            if (r2 != 0) goto L31
            goto L3d
        L31:
            java.lang.Object r1 = r1.getKey()
            androidx.camera.core.impl.Config$a r1 = (androidx.camera.core.impl.Config.a) r1
            boolean r1 = r5.a(r1)
            if (r1 != 0) goto L14
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.m1.c(java.lang.String, androidx.camera.core.impl.Config$b):void");
    }

    @Override // androidx.camera.core.impl.Config
    public <ValueT> ValueT d(Config.a<ValueT> aVar, Config.OptionPriority optionPriority) {
        Map<Config.OptionPriority, Object> map = this.I.get(aVar);
        if (map != null) {
            if (map.containsKey(optionPriority)) {
                return (ValueT) map.get(optionPriority);
            }
            throw new IllegalArgumentException("Option does not exist: " + aVar + " with priority=" + optionPriority);
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }

    @Override // androidx.camera.core.impl.Config
    public Set<Config.a<?>> e() {
        return Collections.unmodifiableSet(this.I.keySet());
    }

    @Override // androidx.camera.core.impl.Config
    public Set<Config.OptionPriority> f(Config.a<?> aVar) {
        Map<Config.OptionPriority, Object> map = this.I.get(aVar);
        if (map == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(map.keySet());
    }

    @Override // androidx.camera.core.impl.Config
    public <ValueT> ValueT g(Config.a<ValueT> aVar, ValueT valuet) {
        try {
            return (ValueT) a(aVar);
        } catch (IllegalArgumentException unused) {
            return valuet;
        }
    }

    @Override // androidx.camera.core.impl.Config
    public Config.OptionPriority h(Config.a<?> aVar) {
        Map<Config.OptionPriority, Object> map = this.I.get(aVar);
        if (map != null) {
            return (Config.OptionPriority) Collections.min(map.keySet());
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }
}
