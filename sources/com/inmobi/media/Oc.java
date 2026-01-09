package com.inmobi.media;

import com.inmobi.unifiedId.InMobiUnifiedIdInterface;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class Oc {

    /* renamed from: a  reason: collision with root package name */
    public final Rc f21794a;

    /* renamed from: b  reason: collision with root package name */
    public final LinkedHashSet f21795b;

    public Oc(Rc networkRequest, LinkedHashSet inMobiUnifiedIdInterfaceSet) {
        kotlin.jvm.internal.r.g(networkRequest, "networkRequest");
        kotlin.jvm.internal.r.g(inMobiUnifiedIdInterfaceSet, "inMobiUnifiedIdInterfaceSet");
        this.f21794a = networkRequest;
        this.f21795b = inMobiUnifiedIdInterfaceSet;
    }

    public final void a(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        synchronized (Nc.class) {
            if (this.f21794a.A.get()) {
                return;
            }
            Nc.a();
            AbstractC1099u5.b(Pc.a(jSONObject, AbstractC1099u5.b()));
            JSONObject a10 = Pc.a(AbstractC1099u5.b());
            for (InMobiUnifiedIdInterface inMobiUnifiedIdInterface : this.f21795b) {
                if (a10 == null) {
                    Pc.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.NO_LOCAL_DATA_PRESENT));
                } else {
                    Pc.a(inMobiUnifiedIdInterface, a10, null);
                }
            }
            this.f21795b.clear();
            xj.e0 e0Var = xj.e0.f54843a;
        }
    }

    public final void a(C0928i9 c0928i9) {
        EnumC0833c4 enumC0833c4;
        synchronized (Nc.class) {
            if (c0928i9 != null) {
                try {
                    enumC0833c4 = c0928i9.f22567a;
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                enumC0833c4 = null;
            }
            Objects.toString(enumC0833c4);
            Objects.toString(c0928i9 != null ? c0928i9.f22567a : null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (c0928i9 != null) {
                linkedHashMap.put("errorCode", c0928i9.f22567a);
            }
            C0931ic c0931ic = C0931ic.f22580a;
            C0931ic.b("UnifiedIdNetworkResponseFailure", linkedHashMap, EnumC0991mc.f22736a);
            if (this.f21794a.A.get()) {
                return;
            }
            Nc.a();
            a();
            xj.e0 e0Var = xj.e0.f54843a;
        }
    }

    public final void a() {
        JSONObject a10 = Pc.a(AbstractC1099u5.b());
        try {
            if (a10 != null) {
                try {
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
                if (a10.has("ufids") && a10.getJSONArray("ufids").length() > 0) {
                    for (InMobiUnifiedIdInterface inMobiUnifiedIdInterface : this.f21795b) {
                        Pc.a(inMobiUnifiedIdInterface, a10, null);
                    }
                }
            }
            for (InMobiUnifiedIdInterface inMobiUnifiedIdInterface2 : this.f21795b) {
                Pc.a(inMobiUnifiedIdInterface2, null, new Error(InMobiUnifiedIdInterface.NETWORK_FAILURE_AND_NO_LOCAL_DATA_PRESENT));
            }
        } finally {
            this.f21795b.clear();
        }
    }
}
