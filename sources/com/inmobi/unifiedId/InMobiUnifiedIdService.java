package com.inmobi.unifiedId;

import android.content.Context;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.commons.core.configs.SignalsConfig;
import com.inmobi.media.AbstractC0839ca;
import com.inmobi.media.AbstractC0850d6;
import com.inmobi.media.AbstractC1099u5;
import com.inmobi.media.C0865e6;
import com.inmobi.media.C0931ic;
import com.inmobi.media.C1154y4;
import com.inmobi.media.EnumC0991mc;
import com.inmobi.media.Jc;
import com.inmobi.media.K2;
import com.inmobi.media.Kb;
import com.inmobi.media.Nc;
import com.inmobi.media.Pc;
import com.inmobi.media.V4;
import com.inmobi.unifiedId.InMobiUnifiedIdInterface;
import com.inmobi.unifiedId.InMobiUnifiedIdService;
import com.inmobi.unifiedId.InMobiUserDataModel;
import com.ironsource.b9;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.r;
import xj.e0;
/* loaded from: classes4.dex */
public final class InMobiUnifiedIdService {
    public static final InMobiUnifiedIdService INSTANCE = new InMobiUnifiedIdService();

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicBoolean f23185a = new AtomicBoolean();

    /* JADX WARN: Code restructure failed: missing block: B:47:0x008e, code lost:
        if (r4.length() != 0) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(com.inmobi.unifiedId.InMobiUnifiedIdInterface r14) {
        /*
            java.lang.String r0 = "InMobiUnifiedIdService"
            java.lang.String r1 = "TAG"
            kotlin.jvm.internal.r.f(r0, r1)
            org.json.JSONObject r0 = com.inmobi.media.AbstractC1099u5.b()
            r1 = 0
            r2 = 1
            r3 = 0
            java.lang.String r4 = "ufids"
            if (r0 != 0) goto L15
            goto L77
        L15:
            boolean r5 = r0.has(r4)     // Catch: org.json.JSONException -> L77
            if (r5 == 0) goto L20
            org.json.JSONArray r5 = r0.getJSONArray(r4)     // Catch: org.json.JSONException -> L77
            goto L21
        L20:
            r5 = r3
        L21:
            if (r5 == 0) goto L77
            int r5 = r5.length()
            if (r5 != 0) goto L2a
            goto L77
        L2a:
            kotlin.jvm.internal.r.g(r0, r4)
            boolean r5 = r0.has(r4)     // Catch: org.json.JSONException -> L5a
            if (r5 == 0) goto L58
            org.json.JSONArray r5 = r0.getJSONArray(r4)     // Catch: org.json.JSONException -> L5a
            int r6 = r5.length()     // Catch: org.json.JSONException -> L5a
            r7 = r1
            r8 = r2
        L3d:
            if (r7 >= r6) goto L5e
            org.json.JSONObject r9 = r5.getJSONObject(r7)     // Catch: org.json.JSONException -> L5b
            long r10 = java.lang.System.currentTimeMillis()     // Catch: org.json.JSONException -> L5b
            java.lang.String r12 = "expiry"
            long r12 = r9.getLong(r12)     // Catch: org.json.JSONException -> L5b
            int r9 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r9 > 0) goto L53
            r9 = r2
            goto L54
        L53:
            r9 = r1
        L54:
            r8 = r8 & r9
            int r7 = r7 + 1
            goto L3d
        L58:
            r8 = r2
            goto L5e
        L5a:
            r8 = r2
        L5b:
            java.util.Objects.toString(r0)
        L5e:
            if (r8 != 0) goto L77
            org.json.JSONObject r0 = com.inmobi.media.Nc.f21770a
            if (r14 == 0) goto L69
            java.util.LinkedHashSet r0 = com.inmobi.media.Nc.f21771b
            r0.add(r14)
        L69:
            boolean r0 = com.inmobi.media.Nc.b()
            if (r0 == 0) goto L73
            java.util.Objects.toString(r14)
            goto Lbc
        L73:
            com.inmobi.media.Nc.d()
            goto Lbc
        L77:
            if (r14 == 0) goto Lbc
            if (r0 != 0) goto L7c
            goto L90
        L7c:
            boolean r5 = r0.has(r4)     // Catch: org.json.JSONException -> L90
            if (r5 == 0) goto L87
            org.json.JSONArray r4 = r0.getJSONArray(r4)     // Catch: org.json.JSONException -> L90
            goto L88
        L87:
            r4 = r3
        L88:
            if (r4 == 0) goto L90
            int r4 = r4.length()
            if (r4 != 0) goto L91
        L90:
            r1 = r2
        L91:
            if (r1 == 0) goto Lb9
            java.util.concurrent.atomic.AtomicBoolean r0 = com.inmobi.unifiedId.InMobiUnifiedIdService.f23185a
            boolean r0 = r0.get()
            if (r0 == 0) goto Lae
            java.util.LinkedHashSet r0 = com.inmobi.media.Nc.f21771b
            r0.add(r14)
            boolean r0 = com.inmobi.media.Nc.b()
            if (r0 == 0) goto Laa
            java.util.Objects.toString(r14)
            goto Lbc
        Laa:
            com.inmobi.media.Nc.d()
            goto Lbc
        Lae:
            java.lang.Error r0 = new java.lang.Error
            java.lang.String r1 = "Push api needs to called prior to fetch"
            r0.<init>(r1)
            com.inmobi.media.Pc.a(r14, r3, r0)
            goto Lbc
        Lb9:
            com.inmobi.media.Pc.a(r14, r0, r3)
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.unifiedId.InMobiUnifiedIdService.a(com.inmobi.unifiedId.InMobiUnifiedIdInterface):void");
    }

    public static final void b(InMobiUnifiedIdInterface inMobiUnifiedIdInterface) {
        fetchUnifiedIdsInternal$media_release(inMobiUnifiedIdInterface);
    }

    public static final void fetchUnifiedIds(final InMobiUnifiedIdInterface inMobiUnifiedIdInterface) {
        r.f("InMobiUnifiedIdService", "TAG");
        if (Kb.q()) {
            Kb.a(new Runnable() { // from class: cf.c
                @Override // java.lang.Runnable
                public final void run() {
                    InMobiUnifiedIdService.b(InMobiUnifiedIdInterface.this);
                }
            });
        } else {
            r.f("InMobiUnifiedIdService", "TAG");
            throw new SdkNotInitializedException("InMobiUnifiedIdService");
        }
    }

    public static final void fetchUnifiedIdsInternal$media_release(InMobiUnifiedIdInterface inMobiUnifiedIdInterface) {
        boolean z10;
        boolean z11;
        r.f("InMobiUnifiedIdService", "TAG");
        HashMap hashMap = new HashMap();
        C0931ic c0931ic = C0931ic.f22580a;
        C0931ic.b("FetchApiInvoked", hashMap, EnumC0991mc.f22736a);
        LinkedHashMap linkedHashMap = K2.f21604a;
        boolean isEnabled = ((SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", null)).getUnifiedIdServiceConfig().isEnabled();
        if (!isEnabled) {
            reset();
        }
        if (!isEnabled) {
            r.f("InMobiUnifiedIdService", "TAG");
            Pc.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.UNIFIED_SERVICE_IS_NOT_ENABLED));
            return;
        }
        Boolean c10 = Jc.f21599a.c();
        if (c10 != null) {
            z10 = c10.booleanValue();
        } else {
            z10 = true;
        }
        if (z10) {
            reset();
        }
        if (z10) {
            r.f("InMobiUnifiedIdService", "TAG");
            Pc.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.USER_HAS_OPTED_OUT));
            return;
        }
        Boolean bool = AbstractC0839ca.f22338b;
        if (bool != null) {
            z11 = bool.booleanValue();
        } else {
            Context d10 = Kb.d();
            if (d10 != null) {
                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                C0865e6 a10 = AbstractC0850d6.a(d10, "user_info_store");
                r.g("user_age_restricted", b9.h.W);
                AbstractC0839ca.f22338b = Boolean.valueOf(a10.f22432a.getBoolean("user_age_restricted", false));
            }
            Boolean bool2 = AbstractC0839ca.f22338b;
            if (bool2 != null) {
                z11 = bool2.booleanValue();
            } else {
                z11 = false;
            }
        }
        if (z11) {
            r.f("InMobiUnifiedIdService", "TAG");
            Pc.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.USER_HAS_AGE_RESTRICTION));
            return;
        }
        synchronized (Nc.class) {
            if (Nc.b()) {
                if (inMobiUnifiedIdInterface != null) {
                    Nc.f21771b.add(inMobiUnifiedIdInterface);
                }
                if (Nc.b()) {
                    Objects.toString(inMobiUnifiedIdInterface);
                } else {
                    Nc.d();
                }
            } else {
                a(inMobiUnifiedIdInterface);
            }
            e0 e0Var = e0.f54843a;
        }
    }

    public static final void push(final InMobiUserDataModel inMobiUserDataModel) {
        r.f("InMobiUnifiedIdService", "TAG");
        Objects.toString(inMobiUserDataModel);
        if (Kb.q()) {
            Kb.a(new Runnable() { // from class: cf.b
                @Override // java.lang.Runnable
                public final void run() {
                    InMobiUnifiedIdService.a(InMobiUserDataModel.this);
                }
            });
        } else {
            r.f("InMobiUnifiedIdService", "TAG");
            throw new SdkNotInitializedException("InMobiUnifiedIdService");
        }
    }

    public static final void reset() {
        r.f("InMobiUnifiedIdService", "TAG");
        if (Kb.q()) {
            Kb.a(new Runnable() { // from class: cf.a
                @Override // java.lang.Runnable
                public final void run() {
                    InMobiUnifiedIdService.a();
                }
            });
        } else {
            r.f("InMobiUnifiedIdService", "TAG");
            throw new SdkNotInitializedException("InMobiUnifiedIdService");
        }
    }

    public final AtomicBoolean isPushCalled() {
        return f23185a;
    }

    public static /* synthetic */ void isPushCalled$annotations() {
    }

    public static final void a(InMobiUserDataModel inMobiUserDataModel) {
        boolean booleanValue;
        InMobiUserDataModel inMobiUserDataModel2;
        r.f("InMobiUnifiedIdService", "TAG");
        Objects.toString(inMobiUserDataModel);
        LinkedHashMap linkedHashMap = K2.f21604a;
        boolean isEnabled = ((SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", null)).getUnifiedIdServiceConfig().isEnabled();
        if (!isEnabled) {
            reset();
        }
        if (!isEnabled) {
            r.f("InMobiUnifiedIdService", "TAG");
            return;
        }
        Boolean c10 = Jc.f21599a.c();
        boolean booleanValue2 = c10 != null ? c10.booleanValue() : true;
        if (booleanValue2) {
            reset();
        }
        if (booleanValue2) {
            r.f("InMobiUnifiedIdService", "TAG");
            return;
        }
        Boolean bool = AbstractC0839ca.f22338b;
        boolean z10 = false;
        if (bool != null) {
            booleanValue = bool.booleanValue();
        } else {
            Context d10 = Kb.d();
            if (d10 != null) {
                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                C0865e6 a10 = AbstractC0850d6.a(d10, "user_info_store");
                r.g("user_age_restricted", b9.h.W);
                AbstractC0839ca.f22338b = Boolean.valueOf(a10.f22432a.getBoolean("user_age_restricted", false));
            }
            Boolean bool2 = AbstractC0839ca.f22338b;
            booleanValue = bool2 != null ? bool2.booleanValue() : false;
        }
        if (booleanValue) {
            r.f("InMobiUnifiedIdService", "TAG");
            return;
        }
        InMobiUserDataModel inMobiUserDataModel3 = C1154y4.f23120a;
        if (inMobiUserDataModel == null && C1154y4.f23120a == null) {
            z10 = true;
        } else if (inMobiUserDataModel != null && (inMobiUserDataModel2 = C1154y4.f23120a) != null) {
            z10 = r.b(inMobiUserDataModel, inMobiUserDataModel2);
        }
        if (z10 && f23185a.get()) {
            r.f("InMobiUnifiedIdService", "TAG");
            r.f("InMobiUnifiedIdService", "TAG");
            return;
        }
        synchronized (C1154y4.class) {
            Objects.toString(C1154y4.f23120a);
            Objects.toString(inMobiUserDataModel);
            C1154y4.f23120a = inMobiUserDataModel;
        }
        f23185a.set(true);
        Nc.c();
    }

    public static final void a() {
        r.f("InMobiUnifiedIdService", "TAG");
        f23185a.set(false);
        synchronized (C1154y4.class) {
            Objects.toString(C1154y4.f23120a);
            C1154y4.f23120a = null;
        }
        Nc.e();
        AbstractC1099u5.b(null);
        AbstractC1099u5.a(null);
        AbstractC1099u5.f23014d = false;
        AbstractC1099u5.f23013c = false;
    }
}
