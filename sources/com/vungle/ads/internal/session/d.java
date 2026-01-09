package com.vungle.ads.internal.session;

import android.content.Context;
import cl.k;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.model.l;
import com.vungle.ads.internal.util.g;
import com.vungle.ads.internal.util.o;
import com.vungle.ads.internal.util.p;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.g0;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import kotlinx.serialization.json.o;
import xj.e0;
import xj.p;
import xj.q;
/* compiled from: UnclosedAdDetector.kt */
/* loaded from: classes5.dex */
public final class d {
    private static final String FILENAME = "unclosed_ad";
    private final Context context;
    private final com.vungle.ads.internal.executor.a executors;
    private File file;
    private final p pathProvider;
    private boolean ready;
    private final String sessionId;
    private final CopyOnWriteArrayList<l> unclosedAdList;
    public static final b Companion = new b(null);
    private static final kotlinx.serialization.json.a json = o.b(null, a.INSTANCE, 1, null);

    /* compiled from: UnclosedAdDetector.kt */
    /* loaded from: classes5.dex */
    static final class a extends s implements jk.l<kotlinx.serialization.json.d, e0> {
        public static final a INSTANCE = new a();

        a() {
            super(1);
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ e0 invoke(kotlinx.serialization.json.d dVar) {
            invoke2(dVar);
            return e0.f54843a;
        }

        /* renamed from: invoke */
        public final void invoke2(kotlinx.serialization.json.d Json) {
            r.g(Json, "$this$Json");
            Json.f(true);
            Json.d(true);
            Json.e(false);
            Json.c(true);
        }
    }

    /* compiled from: UnclosedAdDetector.kt */
    /* loaded from: classes5.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(j jVar) {
            this();
        }
    }

    public d(Context context, String sessionId, com.vungle.ads.internal.executor.a executors, p pathProvider) {
        Object b10;
        boolean h10;
        r.g(context, "context");
        r.g(sessionId, "sessionId");
        r.g(executors, "executors");
        r.g(pathProvider, "pathProvider");
        this.context = context;
        this.sessionId = sessionId;
        this.executors = executors;
        this.pathProvider = pathProvider;
        this.file = pathProvider.getUnclosedAdFile(FILENAME);
        this.unclosedAdList = new CopyOnWriteArrayList<>();
        if (!this.file.exists()) {
            try {
                p.a aVar = xj.p.f54856b;
                b10 = xj.p.b(Boolean.valueOf(this.file.createNewFile()));
            } catch (Throwable th2) {
                p.a aVar2 = xj.p.f54856b;
                b10 = xj.p.b(q.a(th2));
            }
            Throwable e10 = xj.p.e(b10);
            if (e10 != null) {
                o.a aVar3 = com.vungle.ads.internal.util.o.Companion;
                aVar3.e("UnclosedAdDetector", "Fail to create unclosed ad file: " + e10.getMessage());
            }
            h10 = xj.p.h(b10);
        } else {
            h10 = true;
        }
        this.ready = h10;
    }

    private final /* synthetic */ <T> T decodeJson(String str) {
        kotlinx.serialization.json.a aVar = json;
        il.c a10 = aVar.a();
        r.m(6, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
        cl.c<Object> b10 = k.b(a10, null);
        r.e(b10, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        return (T) aVar.b(b10, str);
    }

    private final List<l> readUnclosedAdFromFile() {
        List<l> j10;
        if (!this.ready) {
            j10 = yj.r.j();
            return j10;
        }
        return (List) new com.vungle.ads.internal.executor.b(this.executors.getIoExecutor().submit(new c(this))).get(1000L, TimeUnit.MILLISECONDS);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x001b A[Catch: Exception -> 0x0049, TryCatch #0 {Exception -> 0x0049, blocks: (B:23:0x0005, B:25:0x000f, B:31:0x001b, B:32:0x0043), top: B:37:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0043 A[Catch: Exception -> 0x0049, TRY_LEAVE, TryCatch #0 {Exception -> 0x0049, blocks: (B:23:0x0005, B:25:0x000f, B:31:0x001b, B:32:0x0043), top: B:37:0x0005 }] */
    /* renamed from: readUnclosedAdFromFile$lambda-4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List m81readUnclosedAdFromFile$lambda4(com.vungle.ads.internal.session.d r5) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.r.g(r5, r0)
            com.vungle.ads.internal.util.g r0 = com.vungle.ads.internal.util.g.INSTANCE     // Catch: java.lang.Exception -> L49
            java.io.File r5 = r5.file     // Catch: java.lang.Exception -> L49
            java.lang.String r5 = r0.readString(r5)     // Catch: java.lang.Exception -> L49
            if (r5 == 0) goto L18
            int r0 = r5.length()     // Catch: java.lang.Exception -> L49
            if (r0 != 0) goto L16
            goto L18
        L16:
            r0 = 0
            goto L19
        L18:
            r0 = 1
        L19:
            if (r0 != 0) goto L43
            kotlinx.serialization.json.a r0 = com.vungle.ads.internal.session.d.json     // Catch: java.lang.Exception -> L49
            il.c r1 = r0.a()     // Catch: java.lang.Exception -> L49
            java.lang.Class<java.util.List> r2 = java.util.List.class
            pk.l$a r3 = pk.l.f50342c     // Catch: java.lang.Exception -> L49
            java.lang.Class<com.vungle.ads.internal.model.l> r4 = com.vungle.ads.internal.model.l.class
            pk.k r4 = kotlin.jvm.internal.g0.j(r4)     // Catch: java.lang.Exception -> L49
            pk.l r3 = r3.a(r4)     // Catch: java.lang.Exception -> L49
            pk.k r2 = kotlin.jvm.internal.g0.k(r2, r3)     // Catch: java.lang.Exception -> L49
            cl.c r1 = cl.k.b(r1, r2)     // Catch: java.lang.Exception -> L49
            java.lang.String r2 = "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>"
            kotlin.jvm.internal.r.e(r1, r2)     // Catch: java.lang.Exception -> L49
            java.lang.Object r5 = r0.b(r1, r5)     // Catch: java.lang.Exception -> L49
            java.util.List r5 = (java.util.List) r5     // Catch: java.lang.Exception -> L49
            goto L6b
        L43:
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Exception -> L49
            r5.<init>()     // Catch: java.lang.Exception -> L49
            goto L6b
        L49:
            r5 = move-exception
            com.vungle.ads.internal.util.o$a r0 = com.vungle.ads.internal.util.o.Companion
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Fail to read unclosed ad file "
            r1.append(r2)
            java.lang.String r5 = r5.getMessage()
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            java.lang.String r1 = "UnclosedAdDetector"
            r0.e(r1, r5)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
        L6b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.session.d.m81readUnclosedAdFromFile$lambda4(com.vungle.ads.internal.session.d):java.util.List");
    }

    /* renamed from: retrieveUnclosedAd$lambda-3 */
    public static final void m82retrieveUnclosedAd$lambda3(d this$0) {
        r.g(this$0, "this$0");
        try {
            g.deleteAndLogIfFailed(this$0.file);
        } catch (Exception e10) {
            o.a aVar = com.vungle.ads.internal.util.o.Companion;
            aVar.e("UnclosedAdDetector", "Fail to delete file " + e10.getMessage());
        }
    }

    private final void writeUnclosedAdToFile(List<l> list) {
        if (!this.ready) {
            return;
        }
        try {
            kotlinx.serialization.json.a aVar = json;
            cl.c<Object> b10 = k.b(aVar.a(), g0.k(List.class, pk.l.f50342c.a(g0.j(l.class))));
            r.e(b10, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            this.executors.getIoExecutor().execute(new com.vungle.ads.internal.session.b(this, aVar.c(b10, list)));
        } catch (Throwable th2) {
            o.a aVar2 = com.vungle.ads.internal.util.o.Companion;
            aVar2.e("UnclosedAdDetector", "Fail to write unclosed ad file " + th2.getMessage());
        }
    }

    /* renamed from: writeUnclosedAdToFile$lambda-5 */
    public static final void m83writeUnclosedAdToFile$lambda5(d this$0, String jsonContent) {
        r.g(this$0, "this$0");
        r.g(jsonContent, "$jsonContent");
        g.INSTANCE.writeString(this$0.file, jsonContent);
    }

    public final void addUnclosedAd(l ad2) {
        r.g(ad2, "ad");
        if (!this.ready) {
            return;
        }
        ad2.setSessionId(this.sessionId);
        this.unclosedAdList.add(ad2);
        writeUnclosedAdToFile(this.unclosedAdList);
    }

    public final Context getContext() {
        return this.context;
    }

    public final com.vungle.ads.internal.executor.a getExecutors() {
        return this.executors;
    }

    public final com.vungle.ads.internal.util.p getPathProvider() {
        return this.pathProvider;
    }

    public final void removeUnclosedAd(l ad2) {
        r.g(ad2, "ad");
        if (this.ready && this.unclosedAdList.contains(ad2)) {
            this.unclosedAdList.remove(ad2);
            writeUnclosedAdToFile(this.unclosedAdList);
        }
    }

    public final List<l> retrieveUnclosedAd() {
        ArrayList arrayList = new ArrayList();
        if (!this.ready) {
            return arrayList;
        }
        List<l> readUnclosedAdFromFile = readUnclosedAdFromFile();
        if (readUnclosedAdFromFile != null) {
            arrayList.addAll(readUnclosedAdFromFile);
        }
        this.executors.getIoExecutor().execute(new com.vungle.ads.internal.session.a(this));
        return arrayList;
    }
}
