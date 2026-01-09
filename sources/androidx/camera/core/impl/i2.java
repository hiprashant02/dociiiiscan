package androidx.camera.core.impl;

import android.util.ArrayMap;
import android.util.Pair;
import java.util.Map;
import java.util.Set;
/* compiled from: TagBundle.java */
/* loaded from: classes.dex */
public class i2 {

    /* renamed from: b  reason: collision with root package name */
    private static final i2 f2974b = new i2(new ArrayMap());

    /* renamed from: a  reason: collision with root package name */
    protected final Map<String, Object> f2975a;

    /* JADX INFO: Access modifiers changed from: protected */
    public i2(Map<String, Object> map) {
        this.f2975a = map;
    }

    public static i2 a(Pair<String, Object> pair) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put((String) pair.first, pair.second);
        return new i2(arrayMap);
    }

    public static i2 b() {
        return f2974b;
    }

    public static i2 c(i2 i2Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : i2Var.e()) {
            arrayMap.put(str, i2Var.d(str));
        }
        return new i2(arrayMap);
    }

    public Object d(String str) {
        return this.f2975a.get(str);
    }

    public Set<String> e() {
        return this.f2975a.keySet();
    }

    public final String toString() {
        return "android.hardware.camera2.CaptureRequest.setTag.CX";
    }
}
