package com.inmobi.media;

import android.os.Message;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.media.I2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public final class I2 {
    public static void a() {
        if (K2.f21606c.getAndSet(true)) {
            return;
        }
        kotlin.jvm.internal.r.f(K2.f(), "access$getTAG$cp(...)");
        b();
        a("root", Kb.b(), null);
    }

    public static void b() {
        xj.j jVar;
        List<Config> H;
        final ArrayList arrayList = new ArrayList();
        jVar = K2.f21609f;
        M2 m22 = (M2) jVar.getValue();
        m22.getClass();
        H = yj.z.H(R1.a(m22, null, null, null, null, null, null, 63));
        for (Config config : H) {
            ConcurrentHashMap concurrentHashMap = K2.f21608e;
            kotlin.jvm.internal.r.g(config, "<this>");
            HashMap hashMap = AbstractC1153y3.f23119a;
            Config config2 = (Config) concurrentHashMap.put(AbstractC1153y3.b(config.getAccountId$media_release(), config.getType()), config);
            if (config2 == null || config2.getLastUpdateTimeStamp() != config.getLastUpdateTimeStamp()) {
                kotlin.jvm.internal.r.g(config, "<this>");
                arrayList.add(AbstractC1153y3.b(config.getAccountId$media_release(), config.getType()));
            }
        }
        ((E2) K2.f21605b.getValue()).post(new Runnable() { // from class: af.l0
            @Override // java.lang.Runnable
            public final void run() {
                I2.a(arrayList);
            }
        });
    }

    public static final void a(List changedConfigKeys) {
        kotlin.jvm.internal.r.g(changedConfigKeys, "$changedConfigKeys");
        try {
            kotlin.jvm.internal.r.f(K2.f(), "access$getTAG$cp(...)");
            Iterator it2 = changedConfigKeys.iterator();
            while (it2.hasNext()) {
                Config config = (Config) K2.f21608e.get((String) it2.next());
                if (config != null) {
                    b(config);
                }
            }
        } catch (Exception unused) {
            kotlin.jvm.internal.r.f(K2.f(), "access$getTAG$cp(...)");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.inmobi.commons.core.configs.Config a(java.lang.String r3, java.lang.String r4, com.inmobi.media.J2 r5) {
        /*
            java.lang.String r0 = "type"
            kotlin.jvm.internal.r.g(r3, r0)
            java.lang.String r0 = com.inmobi.media.K2.f()
            java.lang.String r1 = "access$getTAG$cp(...)"
            kotlin.jvm.internal.r.f(r0, r1)
            java.util.Objects.toString(r5)
            com.inmobi.commons.core.configs.Config r3 = com.inmobi.media.AbstractC1153y3.a(r4, r3)
            if (r4 != 0) goto L20
            java.lang.String r4 = com.inmobi.media.K2.f()
            kotlin.jvm.internal.r.f(r4, r1)
            return r3
        L20:
            xj.j r4 = com.inmobi.media.K2.d()
            java.lang.Object r4 = r4.getValue()
            com.inmobi.media.E2 r4 = (com.inmobi.media.E2) r4
            android.os.Message r4 = r4.obtainMessage()
            java.lang.String r0 = "obtainMessage(...)"
            kotlin.jvm.internal.r.f(r4, r0)
            r0 = 0
            r4.what = r0
            com.inmobi.media.O2 r0 = new com.inmobi.media.O2
            r0.<init>(r3, r5)
            r4.obj = r0
            xj.j r5 = com.inmobi.media.K2.d()
            java.lang.Object r5 = r5.getValue()
            com.inmobi.media.E2 r5 = (com.inmobi.media.E2) r5
            r5.sendMessage(r4)
            java.lang.String r4 = com.inmobi.media.K2.f()
            kotlin.jvm.internal.r.f(r4, r1)
            java.util.Objects.toString(r3)
            java.lang.String r4 = r3.getAccountId$media_release()
            if (r4 == 0) goto L83
            java.lang.String r5 = r3.getType()
            java.lang.String r0 = com.inmobi.media.K2.f()
            kotlin.jvm.internal.r.f(r0, r1)
            java.util.concurrent.ConcurrentHashMap r0 = com.inmobi.media.K2.f21608e
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.r.g(r5, r2)
            java.lang.String r4 = com.inmobi.media.AbstractC1153y3.b(r4, r5)
            java.lang.Object r4 = r0.get(r4)
            com.inmobi.commons.core.configs.Config r4 = (com.inmobi.commons.core.configs.Config) r4
            if (r4 == 0) goto L83
            java.lang.String r5 = com.inmobi.media.K2.f()
            kotlin.jvm.internal.r.f(r5, r1)
            r4.getLastUpdateTimeStamp()
            goto L84
        L83:
            r4 = 0
        L84:
            if (r4 != 0) goto L87
            goto L88
        L87:
            r3 = r4
        L88:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.I2.a(java.lang.String, java.lang.String, com.inmobi.media.J2):com.inmobi.commons.core.configs.Config");
    }

    public static void b(Config config) {
        Map map;
        Map map2;
        kotlin.jvm.internal.r.f(K2.f(), "access$getTAG$cp(...)");
        map = K2.f21604a;
        ArrayList arrayList = (ArrayList) map.get(config);
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            kotlin.jvm.internal.r.f(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                kotlin.jvm.internal.r.f(next, "next(...)");
                if (((WeakReference) next).get() == null) {
                    it2.remove();
                }
            }
        }
        map2 = K2.f21604a;
        ArrayList<WeakReference> arrayList2 = (ArrayList) map2.get(config);
        if (arrayList2 != null) {
            for (WeakReference weakReference : arrayList2) {
                J2 j22 = (J2) weakReference.get();
                if (j22 != null) {
                    kotlin.jvm.internal.r.f(K2.f(), "access$getTAG$cp(...)");
                    j22.getClass().toString();
                    j22.a(config);
                }
            }
        }
    }

    public static Config a(String accountId, String type) {
        xj.j jVar;
        kotlin.jvm.internal.r.g(accountId, "accountId");
        kotlin.jvm.internal.r.g(type, "type");
        kotlin.jvm.internal.r.f(K2.f(), "access$getTAG$cp(...)");
        ConcurrentHashMap concurrentHashMap = K2.f21608e;
        kotlin.jvm.internal.r.g(type, "<this>");
        Config config = (Config) concurrentHashMap.get(AbstractC1153y3.b(accountId, type));
        Config config2 = null;
        if (config != null) {
            kotlin.jvm.internal.r.f(K2.f(), "access$getTAG$cp(...)");
            config.getLastUpdateTimeStamp();
        } else {
            config = null;
        }
        if (config == null) {
            jVar = K2.f21609f;
            M2 m22 = (M2) jVar.getValue();
            m22.getClass();
            kotlin.jvm.internal.r.g(type, "type");
            Config config3 = (Config) m22.b("account_id=? AND config_type=?", new String[]{accountId, type});
            if (config3 != null) {
                kotlin.jvm.internal.r.f(K2.f(), "access$getTAG$cp(...)");
                config3.toString();
                if (AbstractC1152y2.a(config3.getAccountId$media_release()) && config3.getType().length() > 0) {
                    kotlin.jvm.internal.r.f(K2.f(), "access$getTAG$cp(...)");
                    kotlin.jvm.internal.r.g(config3, "<this>");
                    concurrentHashMap.put(AbstractC1153y3.b(config3.getAccountId$media_release(), config3.getType()), config3);
                    b(config3);
                }
                config2 = config3;
            }
            kotlin.jvm.internal.r.f(K2.f(), "access$getTAG$cp(...)");
            if (config2 != null) {
                config2.getLastUpdateTimeStamp();
            }
            return config2;
        }
        return config;
    }

    public static Config a(String accountId) {
        kotlin.jvm.internal.r.g(accountId, "accountId");
        kotlin.jvm.internal.r.g("root", "type");
        kotlin.jvm.internal.r.f(K2.f(), "access$getTAG$cp(...)");
        Config a10 = a(accountId, "root");
        return a10 == null ? AbstractC1153y3.a(accountId, "root") : a10;
    }

    public static void a(Config config) {
        kotlin.jvm.internal.r.f(K2.f(), "access$getTAG$cp(...)");
        Message obtainMessage = ((E2) K2.f21605b.getValue()).obtainMessage();
        kotlin.jvm.internal.r.f(obtainMessage, "obtainMessage(...)");
        obtainMessage.what = 1;
        obtainMessage.obj = config;
        ((E2) K2.f21605b.getValue()).sendMessage(obtainMessage);
    }
}
