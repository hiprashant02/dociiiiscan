package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
/* loaded from: classes4.dex */
public final class c2 extends fc {

    /* renamed from: a  reason: collision with root package name */
    private final o1 f23782a;

    /* renamed from: b  reason: collision with root package name */
    private final f1 f23783b;

    /* renamed from: c  reason: collision with root package name */
    private final String f23784c;

    public c2(o1 adTools, f1 adProperties, String str) {
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(adProperties, "adProperties");
        this.f23782a = adTools;
        this.f23783b = adProperties;
        this.f23784c = str;
    }

    @Override // com.ironsource.d2
    public Map<String, Object> a(b2 b2Var) {
        Map<String, Object> a10 = a(this.f23783b);
        a10.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
        a10.put("sessionDepth", Integer.valueOf(this.f23782a.f()));
        String str = this.f23784c;
        if (str != null) {
            a10.put(IronSourceConstants.EVENTS_MEDIATION_LOAD_STRATEGY, str);
        }
        return a10;
    }

    public /* synthetic */ c2(o1 o1Var, f1 f1Var, String str, int i10, kotlin.jvm.internal.j jVar) {
        this(o1Var, f1Var, (i10 & 4) != 0 ? null : str);
    }
}
