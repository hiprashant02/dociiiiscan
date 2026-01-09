package androidx.camera.core.impl;

import android.util.ArrayMap;
import java.util.Map;
/* compiled from: MutableTagBundle.java */
/* loaded from: classes.dex */
public class j1 extends i2 {
    private j1(Map<String, Object> map) {
        super(map);
    }

    public static j1 g() {
        return new j1(new ArrayMap());
    }

    public static j1 h(i2 i2Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : i2Var.e()) {
            arrayMap.put(str, i2Var.d(str));
        }
        return new j1(arrayMap);
    }

    public void f(i2 i2Var) {
        Map<String, Object> map;
        Map<String, Object> map2 = this.f2975a;
        if (map2 != null && (map = i2Var.f2975a) != null) {
            map2.putAll(map);
        }
    }

    public void i(String str, Object obj) {
        this.f2975a.put(str, obj);
    }
}
