package androidx.camera.core.impl;

import android.util.ArrayMap;
import androidx.camera.core.impl.Config;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
/* compiled from: MutableOptionsBundle.java */
/* loaded from: classes.dex */
public final class h1 extends m1 implements g1 {
    private static final Config.OptionPriority L = Config.OptionPriority.OPTIONAL;

    private h1(TreeMap<Config.a<?>, Map<Config.OptionPriority, Object>> treeMap) {
        super(treeMap);
    }

    public static h1 c0() {
        return new h1(new TreeMap(m1.J));
    }

    public static h1 d0(Config config) {
        TreeMap treeMap = new TreeMap(m1.J);
        for (Config.a<?> aVar : config.e()) {
            Set<Config.OptionPriority> f10 = config.f(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (Config.OptionPriority optionPriority : f10) {
                arrayMap.put(optionPriority, config.d(aVar, optionPriority));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new h1(treeMap);
    }

    public <ValueT> ValueT e0(Config.a<ValueT> aVar) {
        return (ValueT) this.I.remove(aVar);
    }

    @Override // androidx.camera.core.impl.g1
    public <ValueT> void p(Config.a<ValueT> aVar, Config.OptionPriority optionPriority, ValueT valuet) {
        Map<Config.OptionPriority, Object> map = this.I.get(aVar);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            this.I.put(aVar, arrayMap);
            arrayMap.put(optionPriority, valuet);
            return;
        }
        Config.OptionPriority optionPriority2 = (Config.OptionPriority) Collections.min(map.keySet());
        if (!Objects.equals(map.get(optionPriority2), valuet) && Config.A(optionPriority2, optionPriority)) {
            throw new IllegalArgumentException("Option values conflicts: " + aVar.c() + ", existing value (" + optionPriority2 + ")=" + map.get(optionPriority2) + ", conflicting (" + optionPriority + ")=" + valuet);
        }
        map.put(optionPriority, valuet);
    }

    @Override // androidx.camera.core.impl.g1
    public <ValueT> void r(Config.a<ValueT> aVar, ValueT valuet) {
        p(aVar, L, valuet);
    }
}
