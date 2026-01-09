package com.google.firebase.heartbeatinfo;

import android.content.Context;
import android.util.Base64OutputStream;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import hc.a0;
import hc.c;
import hc.q;
import id.i;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import yc.d;
import yc.e;
import yc.f;
import yc.h;
import yc.o;
/* compiled from: DefaultHeartBeatController.java */
/* loaded from: classes2.dex */
public class a implements h, HeartBeatInfo {

    /* renamed from: a */
    private final ad.b<b> f19328a;

    /* renamed from: b */
    private final Context f19329b;

    /* renamed from: c */
    private final ad.b<i> f19330c;

    /* renamed from: d */
    private final Set<f> f19331d;

    /* renamed from: e */
    private final Executor f19332e;

    private a(Context context, String str, Set<f> set, ad.b<i> bVar, Executor executor) {
        this(new e(context, str), set, executor, bVar, context);
    }

    public static c<a> g() {
        a0 a10 = a0.a(cc.a.class, Executor.class);
        return c.f(a.class, h.class, HeartBeatInfo.class).b(q.k(Context.class)).b(q.k(com.google.firebase.e.class)).b(q.m(f.class)).b(q.l(i.class)).b(q.j(a10)).f(new d(a10)).d();
    }

    public static /* synthetic */ a h(a0 a0Var, hc.d dVar) {
        return new a((Context) dVar.a(Context.class), ((com.google.firebase.e) dVar.a(com.google.firebase.e.class)).o(), dVar.d(f.class), dVar.f(i.class), (Executor) dVar.h(a0Var));
    }

    public /* synthetic */ String i() {
        String byteArrayOutputStream;
        synchronized (this) {
            b bVar = this.f19328a.get();
            List<o> c10 = bVar.c();
            bVar.b();
            JSONArray jSONArray = new JSONArray();
            for (int i10 = 0; i10 < c10.size(); i10++) {
                o oVar = c10.get(i10);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("agent", oVar.c());
                jSONObject.put("dates", new JSONArray((Collection) oVar.b()));
                jSONArray.put(jSONObject);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("heartbeats", jSONArray);
            jSONObject2.put("version", "2");
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream2, 11);
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
            try {
                gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                gZIPOutputStream.close();
                base64OutputStream.close();
                byteArrayOutputStream = byteArrayOutputStream2.toString("UTF-8");
            } catch (Throwable th2) {
                try {
                    gZIPOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        return byteArrayOutputStream;
    }

    public static /* synthetic */ b j(Context context, String str) {
        return new b(context, str);
    }

    public /* synthetic */ Void k() {
        synchronized (this) {
            this.f19328a.get().k(System.currentTimeMillis(), this.f19330c.get().getUserAgent());
        }
        return null;
    }

    @Override // yc.h
    public Task<String> a() {
        if (!androidx.core.os.q.a(this.f19329b)) {
            return Tasks.forResult("");
        }
        return Tasks.call(this.f19332e, new yc.c(this));
    }

    @Override // com.google.firebase.heartbeatinfo.HeartBeatInfo
    public synchronized HeartBeatInfo.HeartBeat b(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        b bVar = this.f19328a.get();
        if (bVar.i(currentTimeMillis)) {
            bVar.g();
            return HeartBeatInfo.HeartBeat.GLOBAL;
        }
        return HeartBeatInfo.HeartBeat.NONE;
    }

    public Task<Void> l() {
        if (this.f19331d.size() <= 0) {
            return Tasks.forResult(null);
        }
        if (!androidx.core.os.q.a(this.f19329b)) {
            return Tasks.forResult(null);
        }
        return Tasks.call(this.f19332e, new yc.b(this));
    }

    a(ad.b<b> bVar, Set<f> set, Executor executor, ad.b<i> bVar2, Context context) {
        this.f19328a = bVar;
        this.f19331d = set;
        this.f19332e = executor;
        this.f19330c = bVar2;
        this.f19329b = context;
    }
}
