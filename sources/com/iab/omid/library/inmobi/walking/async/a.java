package com.iab.omid.library.inmobi.walking.async;

import com.iab.omid.library.inmobi.walking.async.b;
import java.util.HashSet;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public abstract class a extends b {

    /* renamed from: c  reason: collision with root package name */
    protected final HashSet<String> f20929c;

    /* renamed from: d  reason: collision with root package name */
    protected final JSONObject f20930d;

    /* renamed from: e  reason: collision with root package name */
    protected final long f20931e;

    public a(b.InterfaceC0391b interfaceC0391b, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0391b);
        this.f20929c = new HashSet<>(hashSet);
        this.f20930d = jSONObject;
        this.f20931e = j10;
    }
}
