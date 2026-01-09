package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.C0806a7;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
/* renamed from: com.inmobi.media.a7  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0806a7 {

    /* renamed from: a  reason: collision with root package name */
    public final String f22228a;

    /* renamed from: b  reason: collision with root package name */
    public final int f22229b;

    /* renamed from: c  reason: collision with root package name */
    public final int f22230c;

    /* renamed from: d  reason: collision with root package name */
    public final long f22231d;

    /* renamed from: e  reason: collision with root package name */
    public final InterfaceC0879f5 f22232e;

    /* renamed from: f  reason: collision with root package name */
    public final String f22233f = C0806a7.class.getSimpleName();

    /* renamed from: g  reason: collision with root package name */
    public C0973l9 f22234g;

    public C0806a7(String str, int i10, int i11, long j10, InterfaceC0879f5 interfaceC0879f5) {
        this.f22228a = str;
        this.f22229b = i10;
        this.f22230c = i11;
        this.f22231d = j10;
        this.f22232e = interfaceC0879f5;
    }

    public final void a() {
        String str = this.f22228a;
        if (str == null) {
            InterfaceC0879f5 interfaceC0879f5 = this.f22232e;
            if (interfaceC0879f5 != null) {
                String TAG = this.f22233f;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f5).b(TAG, "MRAID Js Url provided is invalid.");
                return;
            }
            return;
        }
        C0973l9 c0973l9 = new C0973l9(str, this.f22232e);
        c0973l9.f22680t = false;
        c0973l9.f22681u = false;
        c0973l9.f22684x = false;
        this.f22234g = c0973l9;
        ((ScheduledThreadPoolExecutor) AbstractC0983m4.f22706b.getValue()).submit(new Runnable() { // from class: af.u4
            @Override // java.lang.Runnable
            public final void run() {
                C0806a7.a(C0806a7.this);
            }
        });
    }

    public static final void a(C0806a7 this$0) {
        byte[] bArr;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        C0973l9 mRequest = this$0.f22234g;
        Context d10 = Kb.d();
        if (d10 != null) {
            if ((System.currentTimeMillis() / 1000) - new U9(d10, "mraid_js_store").b() <= this$0.f22231d || mRequest == null) {
                return;
            }
            int i10 = 0;
            while (i10 <= this$0.f22229b) {
                InterfaceC0879f5 interfaceC0879f5 = this$0.f22232e;
                if (interfaceC0879f5 != null) {
                    String TAG = this$0.f22233f;
                    kotlin.jvm.internal.r.f(TAG, "TAG");
                    ((C0894g5) interfaceC0879f5).a(TAG, "Attempting to get MRAID Js.");
                }
                kotlin.jvm.internal.r.g(mRequest, "mRequest");
                C0988m9 b10 = mRequest.b();
                Context d11 = Kb.d();
                if (b10.b()) {
                    InterfaceC0879f5 interfaceC0879f52 = this$0.f22232e;
                    if (interfaceC0879f52 != null) {
                        String TAG2 = this$0.f22233f;
                        kotlin.jvm.internal.r.f(TAG2, "TAG");
                        ((C0894g5) interfaceC0879f52).b(TAG2, "Getting MRAID Js from server failed.");
                    }
                    i10++;
                    if (i10 > this$0.f22229b) {
                        return;
                    }
                    try {
                        Thread.sleep(this$0.f22230c * 1000);
                    } catch (InterruptedException e10) {
                        InterfaceC0879f5 interfaceC0879f53 = this$0.f22232e;
                        if (interfaceC0879f53 != null) {
                            String TAG3 = this$0.f22233f;
                            kotlin.jvm.internal.r.f(TAG3, "TAG");
                            ((C0894g5) interfaceC0879f53).a(TAG3, "MRAID Js client interrupted while sleeping.", e10);
                        }
                    }
                } else if (d11 != null) {
                    U9 u92 = new U9(d11, "mraid_js_store");
                    Map map = b10.f22722e;
                    String str = null;
                    List list = map != null ? (List) map.get("Content-Encoding") : null;
                    if (kotlin.jvm.internal.r.b(list != null ? (String) list.get(0) : null, "gzip")) {
                        InterfaceC0879f5 interfaceC0879f54 = this$0.f22232e;
                        if (interfaceC0879f54 != null) {
                            String TAG4 = this$0.f22233f;
                            kotlin.jvm.internal.r.f(TAG4, "TAG");
                            ((C0894g5) interfaceC0879f54).a(TAG4, "Response is GZIP-compressed, uncompressing it");
                        }
                        boolean z10 = C1033p9.f22826a;
                        byte[] bArr2 = b10.f22719b;
                        if (bArr2 == null || bArr2.length == 0) {
                            bArr = new byte[0];
                        } else {
                            kotlin.jvm.internal.r.d(bArr2);
                            bArr = new byte[bArr2.length];
                            byte[] bArr3 = b10.f22719b;
                            kotlin.jvm.internal.r.d(bArr3);
                            System.arraycopy(bArr3, 0, bArr, 0, bArr3.length);
                        }
                        byte[] a10 = C1033p9.a(bArr);
                        if (a10 != null) {
                            try {
                                String str2 = new String(a10, kotlin.text.e.f48076b);
                                InterfaceC0879f5 interfaceC0879f55 = this$0.f22232e;
                                if (interfaceC0879f55 != null) {
                                    String TAG5 = this$0.f22233f;
                                    kotlin.jvm.internal.r.f(TAG5, "TAG");
                                    ((C0894g5) interfaceC0879f55).a(TAG5, "Getting MRAID Js from server succeeded.");
                                }
                                str = str2;
                            } catch (UnsupportedEncodingException e11) {
                                InterfaceC0879f5 interfaceC0879f56 = this$0.f22232e;
                                if (interfaceC0879f56 != null) {
                                    String str3 = this$0.f22233f;
                                    StringBuilder a11 = AbstractC0940j6.a(str3, "TAG", "Failed to get MRAID JS \n");
                                    a11.append(e11.getMessage());
                                    ((C0894g5) interfaceC0879f56).b(str3, a11.toString());
                                }
                            }
                        }
                    } else {
                        InterfaceC0879f5 interfaceC0879f57 = this$0.f22232e;
                        if (interfaceC0879f57 != null) {
                            String TAG6 = this$0.f22233f;
                            kotlin.jvm.internal.r.f(TAG6, "TAG");
                            ((C0894g5) interfaceC0879f57).a(TAG6, "Getting MRAID Js from server succeeded.");
                        }
                        str = b10.a();
                    }
                    if (str != null) {
                        u92.b("mraid_js_string", str);
                        return;
                    }
                    return;
                }
            }
        }
    }
}
