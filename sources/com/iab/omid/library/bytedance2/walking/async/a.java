package com.iab.omid.library.bytedance2.walking.async;

import com.iab.omid.library.bytedance2.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public abstract class a extends b {

    /* renamed from: c  reason: collision with root package name */
    protected final HashSet<String> f20794c;

    /* renamed from: d  reason: collision with root package name */
    protected final JSONObject f20795d;

    /* renamed from: e  reason: collision with root package name */
    protected final long f20796e;

    public a(b.InterfaceC0387b interfaceC0387b, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0387b);
        this.f20794c = new HashSet<>(hashSet);
        this.f20795d = jSONObject;
        this.f20796e = j10;
    }
}
