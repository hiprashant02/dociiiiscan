package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
/* renamed from: com.inmobi.media.m2  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class HandlerC0981m2 extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public InterfaceC0879f5 f22698a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC0981m2(Looper looper) {
        super(looper);
        kotlin.jvm.internal.r.g(looper, "looper");
    }

    public final void a(C0921i2 click) {
        List list;
        InterfaceC0879f5 interfaceC0879f5 = this.f22698a;
        if (interfaceC0879f5 != null) {
            String f10 = C1096u2.f();
            StringBuilder a10 = AbstractC0940j6.a(f10, "access$getTAG$p(...)", "Retry attemps exhausted for click (");
            a10.append(click.f22556b);
            a10.append(')');
            ((C0894g5) interfaceC0879f5).a(f10, a10.toString());
        }
        b(click);
        C1096u2.f22993a.a(click, "RETRY_EXHAUSTED");
        C0936j2 b10 = Db.b();
        b10.getClass();
        kotlin.jvm.internal.r.g(click, "click");
        b10.a("id = ?", new String[]{String.valueOf(click.f22555a)});
        list = C1096u2.f22997e;
        list.remove(click);
    }

    public final void b(C0921i2 c0921i2) {
        List list;
        int O;
        List list2;
        int i10;
        List list3;
        int i11;
        AdConfig.ImaiConfig imaiConfig;
        list = C1096u2.f22997e;
        O = yj.z.O(list, c0921i2);
        if (-1 != O) {
            list2 = C1096u2.f22997e;
            int i12 = 0;
            if (O == list2.size() - 1) {
                i10 = 0;
            } else {
                i10 = O + 1;
            }
            list3 = C1096u2.f22997e;
            C0921i2 c0921i22 = (C0921i2) list3.get(i10);
            Message obtain = Message.obtain();
            if (c0921i22.f22559e) {
                i11 = 3;
            } else {
                i11 = 2;
            }
            obtain.what = i11;
            obtain.obj = c0921i22;
            imaiConfig = C1096u2.f22999g;
            if (imaiConfig != null) {
                i12 = imaiConfig.getPingInterval();
            }
            long j10 = i12 * 1000;
            if (System.currentTimeMillis() - c0921i22.f22561g < j10) {
                sendMessageDelayed(obtain, j10);
            } else {
                sendMessage(obtain);
            }
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        AtomicBoolean atomicBoolean;
        AdConfig.ImaiConfig imaiConfig;
        List list;
        List<C0921i2> list2;
        List list3;
        boolean z10;
        AtomicBoolean atomicBoolean2;
        AdConfig.ImaiConfig imaiConfig2;
        boolean z11;
        AtomicBoolean atomicBoolean3;
        AdConfig.ImaiConfig imaiConfig3;
        boolean z12;
        AtomicBoolean atomicBoolean4;
        List list4;
        List list5;
        List list6;
        boolean z13;
        AtomicBoolean atomicBoolean5;
        kotlin.jvm.internal.r.g(msg, "msg");
        atomicBoolean = C1096u2.f23000h;
        if (!atomicBoolean.get()) {
            return;
        }
        try {
            int i10 = msg.what;
            int i11 = 3;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            InterfaceC0879f5 interfaceC0879f5 = this.f22698a;
                            if (interfaceC0879f5 != null) {
                                String f10 = C1096u2.f();
                                kotlin.jvm.internal.r.f(f10, "access$getTAG$p(...)");
                                ((C0894g5) interfaceC0879f5).b(f10, "Unhandled message ( " + msg.what + " ) in pingHandler");
                                return;
                            }
                            return;
                        }
                        Object obj = msg.obj;
                        kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type com.inmobi.ads.core.Click");
                        C0921i2 click = (C0921i2) obj;
                        InterfaceC0879f5 interfaceC0879f52 = this.f22698a;
                        if (interfaceC0879f52 != null) {
                            String f11 = C1096u2.f();
                            kotlin.jvm.internal.r.f(f11, "access$getTAG$p(...)");
                            ((C0894g5) interfaceC0879f52).a(f11, "Processing click (" + click.f22556b + ") completed");
                        }
                        C1096u2.b(C1096u2.f22993a, click);
                        C0936j2 b10 = Db.b();
                        b10.getClass();
                        kotlin.jvm.internal.r.g(click, "click");
                        b10.a("id = ?", new String[]{String.valueOf(click.f22555a)});
                        list4 = C1096u2.f22997e;
                        list4.remove(click);
                        list5 = C1096u2.f22997e;
                        if (!list5.isEmpty()) {
                            list6 = C1096u2.f22997e;
                            C0921i2 c0921i2 = (C0921i2) list6.get(0);
                            Message obtain = Message.obtain();
                            if (c0921i2 == null || !c0921i2.f22559e) {
                                i11 = 2;
                            }
                            obtain.what = i11;
                            obtain.obj = c0921i2;
                            sendMessage(obtain);
                            return;
                        }
                        C0936j2 b11 = Db.b();
                        b11.getClass();
                        if (R1.a((R1) b11) == 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            InterfaceC0879f5 interfaceC0879f53 = this.f22698a;
                            if (interfaceC0879f53 != null) {
                                String f12 = C1096u2.f();
                                kotlin.jvm.internal.r.f(f12, "access$getTAG$p(...)");
                                ((C0894g5) interfaceC0879f53).a(f12, "Done processing all clicks!");
                            }
                            atomicBoolean5 = C1096u2.f22998f;
                            atomicBoolean5.set(false);
                            return;
                        }
                        Message obtain2 = Message.obtain();
                        obtain2.what = 1;
                        sendMessage(obtain2);
                    } else if (C1033p9.a(false) != null) {
                        atomicBoolean4 = C1096u2.f22998f;
                        atomicBoolean4.set(false);
                        C1096u2.a(C1096u2.f22993a);
                    } else {
                        Object obj2 = msg.obj;
                        imaiConfig3 = C1096u2.f22999g;
                        if ((obj2 instanceof C0921i2) && imaiConfig3 != null) {
                            if (((C0921i2) obj2).f22560f != 0) {
                                C0921i2 c0921i22 = (C0921i2) obj2;
                                long pingCacheExpiry = imaiConfig3.getPingCacheExpiry();
                                c0921i22.getClass();
                                if (System.currentTimeMillis() - c0921i22.f22562h > pingCacheExpiry * 1000) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (!z12) {
                                    int maxRetries = (imaiConfig3.getMaxRetries() - ((C0921i2) obj2).f22560f) + 1;
                                    if (maxRetries == 0) {
                                        InterfaceC0879f5 interfaceC0879f54 = this.f22698a;
                                        if (interfaceC0879f54 != null) {
                                            String f13 = C1096u2.f();
                                            kotlin.jvm.internal.r.f(f13, "access$getTAG$p(...)");
                                            ((C0894g5) interfaceC0879f54).a(f13, "Pinging click (" + ((C0921i2) obj2).f22556b + ") in WebView");
                                        }
                                    } else {
                                        InterfaceC0879f5 interfaceC0879f55 = this.f22698a;
                                        if (interfaceC0879f55 != null) {
                                            String f14 = C1096u2.f();
                                            kotlin.jvm.internal.r.f(f14, "access$getTAG$p(...)");
                                            ((C0894g5) interfaceC0879f55).b(f14, "Retry attempt #" + maxRetries + " for click (" + ((C0921i2) obj2).f22556b + ") using WebView");
                                        }
                                    }
                                    new C1011o2(new C0966l2(this), this.f22698a).a((C0921i2) obj2);
                                    return;
                                }
                            }
                            a((C0921i2) obj2);
                            return;
                        }
                        InterfaceC0879f5 interfaceC0879f56 = this.f22698a;
                        if (interfaceC0879f56 != null) {
                            String f15 = C1096u2.f();
                            kotlin.jvm.internal.r.f(f15, "access$getTAG$p(...)");
                            ((C0894g5) interfaceC0879f56).b(f15, "Unhandled message due to ImaiConfig Null");
                        }
                    }
                } else if (C1033p9.a(false) != null) {
                    atomicBoolean3 = C1096u2.f22998f;
                    atomicBoolean3.set(false);
                    C1096u2.a(C1096u2.f22993a);
                } else {
                    Object obj3 = msg.obj;
                    imaiConfig2 = C1096u2.f22999g;
                    if ((obj3 instanceof C0921i2) && imaiConfig2 != null) {
                        if (((C0921i2) obj3).f22560f != 0) {
                            C0921i2 c0921i23 = (C0921i2) obj3;
                            long pingCacheExpiry2 = imaiConfig2.getPingCacheExpiry();
                            c0921i23.getClass();
                            if (System.currentTimeMillis() - c0921i23.f22562h > pingCacheExpiry2 * 1000) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (!z11) {
                                int maxRetries2 = (imaiConfig2.getMaxRetries() - ((C0921i2) obj3).f22560f) + 1;
                                if (maxRetries2 == 0) {
                                    InterfaceC0879f5 interfaceC0879f57 = this.f22698a;
                                    if (interfaceC0879f57 != null) {
                                        String f16 = C1096u2.f();
                                        kotlin.jvm.internal.r.f(f16, "access$getTAG$p(...)");
                                        ((C0894g5) interfaceC0879f57).a(f16, "Pinging click (" + ((C0921i2) obj3).f22556b + ") over HTTP");
                                    }
                                } else {
                                    InterfaceC0879f5 interfaceC0879f58 = this.f22698a;
                                    if (interfaceC0879f58 != null) {
                                        String f17 = C1096u2.f();
                                        kotlin.jvm.internal.r.f(f17, "access$getTAG$p(...)");
                                        ((C0894g5) interfaceC0879f58).a(f17, "Retry attempt #" + maxRetries2 + " for click (" + ((C0921i2) obj3).f22556b + ") over HTTP");
                                    }
                                }
                                new C1026p2(new C0951k2(this), this.f22698a).a((C0921i2) obj3);
                                return;
                            }
                        }
                        a((C0921i2) obj3);
                        return;
                    }
                    InterfaceC0879f5 interfaceC0879f59 = this.f22698a;
                    if (interfaceC0879f59 != null) {
                        String f18 = C1096u2.f();
                        kotlin.jvm.internal.r.f(f18, "access$getTAG$p(...)");
                        ((C0894g5) interfaceC0879f59).b(f18, "Unhandled message due to ImaiConfig Null");
                    }
                }
            } else if (C1096u2.f22993a.g()) {
                imaiConfig = C1096u2.f22999g;
                C0936j2 b12 = Db.b();
                if (imaiConfig != null) {
                    C1096u2.f22997e = b12.a(imaiConfig.getMaxEventBatch(), imaiConfig.getPingInterval());
                    list = C1096u2.f22997e;
                    if (list.isEmpty()) {
                        if (R1.a((R1) b12) == 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            atomicBoolean2 = C1096u2.f22998f;
                            atomicBoolean2.set(false);
                            return;
                        }
                        Message obtain3 = Message.obtain();
                        obtain3.what = 1;
                        sendMessageDelayed(obtain3, imaiConfig.getPingInterval() * 1000);
                        return;
                    }
                    InterfaceC0879f5 interfaceC0879f510 = this.f22698a;
                    if (interfaceC0879f510 != null) {
                        String f19 = C1096u2.f();
                        kotlin.jvm.internal.r.f(f19, "access$getTAG$p(...)");
                        ((C0894g5) interfaceC0879f510).a(f19, "Processing following click batch");
                    }
                    list2 = C1096u2.f22997e;
                    for (C0921i2 c0921i24 : list2) {
                        kotlin.jvm.internal.r.f(C1096u2.f(), "access$getTAG$p(...)");
                        String str = c0921i24.f22556b;
                    }
                    list3 = C1096u2.f22997e;
                    C0921i2 c0921i25 = (C0921i2) list3.get(0);
                    Message obtain4 = Message.obtain();
                    if (!c0921i25.f22559e) {
                        i11 = 2;
                    }
                    obtain4.what = i11;
                    obtain4.obj = c0921i25;
                    long currentTimeMillis = System.currentTimeMillis() - c0921i25.f22561g;
                    if (currentTimeMillis < imaiConfig.getPingInterval() * 1000) {
                        sendMessageDelayed(obtain4, (imaiConfig.getPingInterval() * 1000) - currentTimeMillis);
                        return;
                    } else {
                        sendMessage(obtain4);
                        return;
                    }
                }
                InterfaceC0879f5 interfaceC0879f511 = this.f22698a;
                if (interfaceC0879f511 != null) {
                    String f20 = C1096u2.f();
                    kotlin.jvm.internal.r.f(f20, "access$getTAG$p(...)");
                    ((C0894g5) interfaceC0879f511).b(f20, "Unhandled message due to ImaiConfig Null");
                }
            }
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f512 = this.f22698a;
            if (interfaceC0879f512 != null) {
                String f21 = C1096u2.f();
                ((C0894g5) interfaceC0879f512).b(f21, Ed.a(e10, AbstractC0940j6.a(f21, "access$getTAG$p(...)", "SDK encountered unexpected error in processing ping; ")));
            }
        }
    }
}
