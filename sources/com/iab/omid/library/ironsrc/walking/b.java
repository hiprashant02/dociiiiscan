package com.iab.omid.library.ironsrc.walking;

import com.iab.omid.library.ironsrc.walking.async.b;
import com.iab.omid.library.ironsrc.walking.async.d;
import com.iab.omid.library.ironsrc.walking.async.e;
import com.iab.omid.library.ironsrc.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class b implements b.InterfaceC0395b {

    /* renamed from: a  reason: collision with root package name */
    private JSONObject f21073a;

    /* renamed from: b  reason: collision with root package name */
    private final com.iab.omid.library.ironsrc.walking.async.c f21074b;

    public b(com.iab.omid.library.ironsrc.walking.async.c cVar) {
        this.f21074b = cVar;
    }

    @Override // com.iab.omid.library.ironsrc.walking.async.b.InterfaceC0395b
    public JSONObject a() {
        return this.f21073a;
    }

    public void b() {
        this.f21074b.b(new d(this));
    }

    @Override // com.iab.omid.library.ironsrc.walking.async.b.InterfaceC0395b
    public void a(JSONObject jSONObject) {
        this.f21073a = jSONObject;
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long j10) {
        this.f21074b.b(new f(this, hashSet, jSONObject, j10));
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long j10) {
        this.f21074b.b(new e(this, hashSet, jSONObject, j10));
    }
}
