package com.iab.omid.library.bytedance2.walking;

import com.iab.omid.library.bytedance2.walking.async.b;
import com.iab.omid.library.bytedance2.walking.async.d;
import com.iab.omid.library.bytedance2.walking.async.e;
import com.iab.omid.library.bytedance2.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class b implements b.InterfaceC0387b {

    /* renamed from: a  reason: collision with root package name */
    private JSONObject f20803a;

    /* renamed from: b  reason: collision with root package name */
    private final com.iab.omid.library.bytedance2.walking.async.c f20804b;

    public b(com.iab.omid.library.bytedance2.walking.async.c cVar) {
        this.f20804b = cVar;
    }

    @Override // com.iab.omid.library.bytedance2.walking.async.b.InterfaceC0387b
    public JSONObject a() {
        return this.f20803a;
    }

    public void b() {
        this.f20804b.b(new d(this));
    }

    @Override // com.iab.omid.library.bytedance2.walking.async.b.InterfaceC0387b
    public void a(JSONObject jSONObject) {
        this.f20803a = jSONObject;
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long j10) {
        this.f20804b.b(new f(this, hashSet, jSONObject, j10));
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long j10) {
        this.f20804b.b(new e(this, hashSet, jSONObject, j10));
    }
}
