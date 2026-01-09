package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import java.util.Map;
/* renamed from: com.inmobi.media.p2  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1026p2 {

    /* renamed from: a  reason: collision with root package name */
    public final InterfaceC1041q2 f22814a;

    /* renamed from: b  reason: collision with root package name */
    public final InterfaceC0879f5 f22815b;

    public C1026p2(InterfaceC1041q2 mEventHandler, InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(mEventHandler, "mEventHandler");
        this.f22814a = mEventHandler;
        this.f22815b = interfaceC0879f5;
    }

    public final void a(C0921i2 click) {
        AdConfig.ImaiConfig imaiConfig;
        EnumC0833c4 enumC0833c4;
        HashMap hashMap;
        kotlin.jvm.internal.r.g(click, "click");
        try {
            InterfaceC0879f5 interfaceC0879f5 = this.f22815b;
            if (interfaceC0879f5 != null) {
                String f10 = C1096u2.f();
                kotlin.jvm.internal.r.f(f10, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f5).c(f10, "ping - " + click.f22555a);
            }
            C0973l9 mRequest = new C0973l9(click.f22556b, this.f22815b);
            HashMap a10 = C1096u2.a(C1096u2.f22993a, click);
            if (!a10.isEmpty()) {
                mRequest.f22669i.putAll(a10);
            }
            boolean z10 = false;
            mRequest.f22684x = false;
            mRequest.f22680t = false;
            mRequest.f22681u = false;
            Map map = click.f22557c;
            if (map != null && (hashMap = mRequest.f22670j) != null) {
                hashMap.putAll(map);
            }
            mRequest.f22678r = click.f22558d;
            imaiConfig = C1096u2.f22999g;
            if (imaiConfig != null) {
                mRequest.f22676p = imaiConfig.getPingTimeout() * 1000;
                mRequest.f22677q = imaiConfig.getPingTimeout() * 1000;
            }
            kotlin.jvm.internal.r.g(mRequest, "mRequest");
            C0988m9 b10 = mRequest.b();
            if (b10.b()) {
                C0928i9 c0928i9 = b10.f22720c;
                if (c0928i9 != null) {
                    enumC0833c4 = c0928i9.f22567a;
                } else {
                    enumC0833c4 = EnumC0833c4.f22309e;
                }
                if (EnumC0833c4.f22315k == enumC0833c4) {
                    this.f22814a.a(click);
                    return;
                } else if (!click.f22558d && (EnumC0833c4.f22325u == enumC0833c4 || EnumC0833c4.f22327w == enumC0833c4)) {
                    this.f22814a.a(click);
                    return;
                } else {
                    if (C1033p9.f22826a && (enumC0833c4 == EnumC0833c4.f22321q || enumC0833c4 == EnumC0833c4.f22320p || enumC0833c4 == EnumC0833c4.f22319o || enumC0833c4 == EnumC0833c4.f22318n || enumC0833c4 == EnumC0833c4.f22322r)) {
                        z10 = true;
                    }
                    if (!z10) {
                        this.f22814a.a(click, enumC0833c4);
                        return;
                    }
                    return;
                }
            }
            this.f22814a.a(click);
        } catch (Exception unused) {
            kotlin.jvm.internal.r.f(C1096u2.f(), "access$getTAG$p(...)");
            InterfaceC1041q2 interfaceC1041q2 = this.f22814a;
            EnumC0833c4 errorCode = EnumC0833c4.f22309e;
            kotlin.jvm.internal.r.g(errorCode, "errorCode");
            interfaceC1041q2.a(click, errorCode);
        }
    }
}
