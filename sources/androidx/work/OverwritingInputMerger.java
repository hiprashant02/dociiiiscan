package androidx.work;

import androidx.work.f;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/* compiled from: OverwritingInputMerger.kt */
/* loaded from: classes.dex */
public final class OverwritingInputMerger extends i {
    @Override // androidx.work.i
    public f a(List<f> inputs) {
        kotlin.jvm.internal.r.g(inputs, "inputs");
        f.a aVar = new f.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (f fVar : inputs) {
            Map<String, Object> i10 = fVar.i();
            kotlin.jvm.internal.r.f(i10, "input.keyValueMap");
            linkedHashMap.putAll(i10);
        }
        aVar.d(linkedHashMap);
        f a10 = aVar.a();
        kotlin.jvm.internal.r.f(a10, "output.build()");
        return a10;
    }
}
