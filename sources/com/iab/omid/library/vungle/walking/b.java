package com.iab.omid.library.vungle.walking;

import com.iab.omid.library.vungle.walking.async.b;
import com.iab.omid.library.vungle.walking.async.d;
import com.iab.omid.library.vungle.walking.async.e;
import com.iab.omid.library.vungle.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class b implements b.InterfaceC0399b {

    /* renamed from: a  reason: collision with root package name */
    private JSONObject f21208a;

    /* renamed from: b  reason: collision with root package name */
    private final com.iab.omid.library.vungle.walking.async.c f21209b;

    public b(com.iab.omid.library.vungle.walking.async.c cVar) {
        this.f21209b = cVar;
    }

    @Override // com.iab.omid.library.vungle.walking.async.b.InterfaceC0399b
    public JSONObject a() {
        return this.f21208a;
    }

    public void b() {
        this.f21209b.b(new d(this));
    }

    @Override // com.iab.omid.library.vungle.walking.async.b.InterfaceC0399b
    public void a(JSONObject jSONObject) {
        this.f21208a = jSONObject;
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long j10) {
        this.f21209b.b(new f(this, hashSet, jSONObject, j10));
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long j10) {
        this.f21209b.b(new e(this, hashSet, jSONObject, j10));
    }
}
