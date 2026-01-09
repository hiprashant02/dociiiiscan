package com.inmobi.media;

import android.os.Message;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
public final class P2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final E2 f21810a;

    /* renamed from: b  reason: collision with root package name */
    public final Q2 f21811b;

    /* renamed from: c  reason: collision with root package name */
    public final Q2 f21812c;

    public P2(E2 callback, Q2 request, Q2 q22) {
        kotlin.jvm.internal.r.g(callback, "callback");
        kotlin.jvm.internal.r.g(request, "request");
        this.f21810a = callback;
        this.f21811b = request;
        this.f21812c = q22;
    }

    public final boolean a(Q2 q22, int i10, LinkedHashMap linkedHashMap) {
        if (i10 > q22.f21896z) {
            for (Map.Entry entry : q22.f21895y.entrySet()) {
                S2 response = (S2) linkedHashMap.get((String) entry.getKey());
                if (response != null) {
                    E2 e22 = this.f21810a;
                    kotlin.jvm.internal.r.g(response, "response");
                    Message obtain = Message.obtain();
                    obtain.what = 6;
                    obtain.obj = response;
                    e22.sendMessage(obtain);
                }
            }
            return true;
        }
        Thread.sleep(q22.A * 1000);
        return false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (InterruptedException unused) {
            kotlin.jvm.internal.r.f("P2", "TAG");
        }
    }

    public final void a() {
        LinkedHashMap linkedHashMap;
        Object ipAddress;
        List list;
        Object L;
        Q2 mRequest;
        int i10 = 0;
        int i11 = 0;
        do {
            Q2 mRequest2 = this.f21811b;
            if (i11 > mRequest2.f21896z) {
                break;
            }
            kotlin.jvm.internal.r.g(mRequest2, "mRequest");
            W2 w22 = new W2(mRequest2, mRequest2.b());
            linkedHashMap = w22.f22051c;
            if (w22.a() && (mRequest = this.f21812c) != null) {
                while (i10 <= mRequest.f21896z) {
                    kotlin.jvm.internal.r.g(mRequest, "mRequest");
                    W2 w23 = new W2(mRequest, mRequest.b());
                    LinkedHashMap linkedHashMap2 = w23.f22051c;
                    if (!w23.a()) {
                        a(mRequest, linkedHashMap2);
                        if (!mRequest.f21895y.isEmpty()) {
                            i10++;
                            if (a(mRequest, i10, linkedHashMap2)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                E2 e22 = this.f21810a;
                String accountId = mRequest.B;
                kotlin.jvm.internal.r.g(accountId, "accountId");
                Message obtain = Message.obtain();
                obtain.what = 4;
                obtain.obj = accountId;
                e22.sendMessage(obtain);
                return;
            }
            if (this.f21811b.C) {
                E2 e23 = this.f21810a;
                Map map = w22.f22049a.f22722e;
                if (map != null && (list = (List) map.get("cip")) != null) {
                    L = yj.z.L(list);
                    String str = (String) L;
                    if (str != null) {
                        ipAddress = new U2(str);
                        kotlin.jvm.internal.r.g(ipAddress, "ipAddress");
                        Message obtain2 = Message.obtain();
                        obtain2.what = 7;
                        obtain2.obj = ipAddress;
                        e23.sendMessage(obtain2);
                    }
                }
                ipAddress = T2.f21975a;
                kotlin.jvm.internal.r.g(ipAddress, "ipAddress");
                Message obtain22 = Message.obtain();
                obtain22.what = 7;
                obtain22.obj = ipAddress;
                e23.sendMessage(obtain22);
            }
            a(this.f21811b, linkedHashMap);
            if (this.f21811b.f21895y.isEmpty()) {
                break;
            }
            i11++;
        } while (!a(this.f21811b, i11, linkedHashMap));
        E2 e24 = this.f21810a;
        String accountId2 = this.f21811b.B;
        kotlin.jvm.internal.r.g(accountId2, "accountId");
        Message obtain3 = Message.obtain();
        obtain3.what = 4;
        obtain3.obj = accountId2;
        e24.sendMessage(obtain3);
    }

    public final void a(Q2 q22, LinkedHashMap linkedHashMap) {
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            S2 response = (S2) entry.getValue();
            String configType = (String) entry.getKey();
            if (response.f21959c == null) {
                E2 e22 = this.f21810a;
                kotlin.jvm.internal.r.g(response, "response");
                Message obtain = Message.obtain();
                obtain.what = 6;
                obtain.obj = response;
                e22.sendMessage(obtain);
                q22.getClass();
                kotlin.jvm.internal.r.g(configType, "configType");
                q22.f21895y.remove(configType);
            }
        }
    }
}
