package com.inmobi.media;

import org.json.JSONObject;
/* renamed from: com.inmobi.media.l5  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0969l5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final Oc f22658a;

    /* renamed from: b  reason: collision with root package name */
    public final Rc f22659b;

    public RunnableC0969l5(Oc oc2, Rc request) {
        kotlin.jvm.internal.r.g(request, "request");
        this.f22658a = oc2;
        this.f22659b = request;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = 0;
        while (true) {
            Rc rc2 = this.f22659b;
            if (i10 <= rc2.f22896y) {
                C0988m9 b10 = rc2.b();
                if (this.f22659b.A.get()) {
                    return;
                }
                if (b10.b()) {
                    kotlin.jvm.internal.r.f("l5", "TAG");
                    C0928i9 c0928i9 = b10.f22720c;
                    if (i10 == this.f22659b.f22896y) {
                        this.f22658a.a(c0928i9);
                        return;
                    }
                } else {
                    try {
                        JSONObject jSONObject = new JSONObject(b10.a());
                        if (kotlin.jvm.internal.r.b(JSONObject.class, JSONObject.class)) {
                            this.f22658a.a(jSONObject);
                            return;
                        }
                        this.f22658a.a(new U5().a(jSONObject, JSONObject.class));
                        return;
                    } catch (Exception e10) {
                        kotlin.jvm.internal.r.f("l5", "TAG");
                        if (i10 == this.f22659b.f22896y) {
                            Oc oc2 = this.f22658a;
                            EnumC0833c4 enumC0833c4 = EnumC0833c4.f22316l;
                            String message = e10.getMessage();
                            if (message == null) {
                                message = "Exception while parsing the response";
                            }
                            oc2.a(new C0928i9(enumC0833c4, message));
                            return;
                        }
                    }
                }
                try {
                    Thread.sleep(this.f22659b.f22897z * 1000);
                } catch (InterruptedException unused) {
                    kotlin.jvm.internal.r.f("l5", "TAG");
                }
                if (this.f22659b.A.get()) {
                    return;
                }
                i10++;
            } else {
                return;
            }
        }
    }
}
