package com.google.firebase.remoteconfig;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.abt.AbtException;
import com.google.firebase.concurrent.FirebaseExecutors;
import com.google.firebase.e;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.google.firebase.remoteconfig.internal.f;
import com.google.firebase.remoteconfig.internal.g;
import com.google.firebase.remoteconfig.internal.n;
import com.google.firebase.remoteconfig.internal.o;
import com.google.firebase.remoteconfig.internal.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import jd.d;
import jd.h;
import jd.i;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: FirebaseRemoteConfig.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: m */
    public static final byte[] f19674m = new byte[0];

    /* renamed from: a */
    private final Context f19675a;

    /* renamed from: b */
    private final e f19676b;

    /* renamed from: c */
    private final zb.b f19677c;

    /* renamed from: d */
    private final Executor f19678d;

    /* renamed from: e */
    private final f f19679e;

    /* renamed from: f */
    private final f f19680f;

    /* renamed from: g */
    private final f f19681g;

    /* renamed from: h */
    private final ConfigFetchHandler f19682h;

    /* renamed from: i */
    private final n f19683i;

    /* renamed from: j */
    private final o f19684j;

    /* renamed from: k */
    private final bd.e f19685k;

    /* renamed from: l */
    private final p f19686l;

    public a(Context context, e eVar, bd.e eVar2, zb.b bVar, Executor executor, f fVar, f fVar2, f fVar3, ConfigFetchHandler configFetchHandler, n nVar, o oVar, p pVar) {
        this.f19675a = context;
        this.f19676b = eVar;
        this.f19685k = eVar2;
        this.f19677c = bVar;
        this.f19678d = executor;
        this.f19679e = fVar;
        this.f19680f = fVar2;
        this.f19681g = fVar3;
        this.f19682h = configFetchHandler;
        this.f19683i = nVar;
        this.f19684j = oVar;
        this.f19686l = pVar;
    }

    public static a j() {
        return k(e.l());
    }

    public static a k(e eVar) {
        return ((c) eVar.j(c.class)).f();
    }

    private static boolean m(g gVar, g gVar2) {
        if (gVar2 != null && gVar.g().equals(gVar2.g())) {
            return false;
        }
        return true;
    }

    public /* synthetic */ Task n(Task task, Task task2, Task task3) {
        if (task.isSuccessful() && task.getResult() != null) {
            g gVar = (g) task.getResult();
            if (task2.isSuccessful() && !m(gVar, (g) task2.getResult())) {
                return Tasks.forResult(Boolean.FALSE);
            }
            return this.f19680f.k(gVar).continueWith(this.f19678d, new h(this));
        }
        return Tasks.forResult(Boolean.FALSE);
    }

    public static /* synthetic */ Task o(ConfigFetchHandler.a aVar) {
        return Tasks.forResult(null);
    }

    public /* synthetic */ Task p(Void r12) {
        return f();
    }

    public /* synthetic */ Void q(i iVar) {
        this.f19684j.k(iVar);
        return null;
    }

    public boolean r(Task<g> task) {
        if (task.isSuccessful()) {
            this.f19679e.d();
            if (task.getResult() != null) {
                w(task.getResult().d());
                return true;
            }
            Log.e("FirebaseRemoteConfig", "Activated configs written to disk are null.");
            return true;
        }
        return false;
    }

    static List<Map<String, String>> v(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            HashMap hashMap = new HashMap();
            JSONObject jSONObject = jSONArray.getJSONObject(i10);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, jSONObject.getString(next));
            }
            arrayList.add(hashMap);
        }
        return arrayList;
    }

    public Task<Boolean> f() {
        Task<g> e10 = this.f19679e.e();
        Task<g> e11 = this.f19680f.e();
        return Tasks.whenAllComplete(e10, e11).continueWithTask(this.f19678d, new jd.g(this, e10, e11));
    }

    public Task<Void> g() {
        return this.f19682h.i().onSuccessTask(FirebaseExecutors.a(), new jd.f());
    }

    public Task<Boolean> h() {
        return g().onSuccessTask(this.f19678d, new jd.e(this));
    }

    public boolean i(String str) {
        return this.f19683i.d(str);
    }

    public String l(String str) {
        return this.f19683i.f(str);
    }

    public Task<Void> s(i iVar) {
        return Tasks.call(this.f19678d, new d(this, iVar));
    }

    public void t(boolean z10) {
        this.f19686l.b(z10);
    }

    public void u() {
        this.f19680f.e();
        this.f19681g.e();
        this.f19679e.e();
    }

    void w(JSONArray jSONArray) {
        if (this.f19677c == null) {
            return;
        }
        try {
            this.f19677c.m(v(jSONArray));
        } catch (AbtException e10) {
            Log.w("FirebaseRemoteConfig", "Could not update ABT experiments.", e10);
        } catch (JSONException e11) {
            Log.e("FirebaseRemoteConfig", "Could not parse ABT experiments from the JSON response.", e11);
        }
    }
}
