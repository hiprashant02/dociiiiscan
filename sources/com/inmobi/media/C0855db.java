package com.inmobi.media;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import java.util.Map;
/* renamed from: com.inmobi.media.db  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0855db extends WebViewRenderProcessClient {

    /* renamed from: a  reason: collision with root package name */
    public final InterfaceC0879f5 f22410a;

    /* renamed from: b  reason: collision with root package name */
    public final C0885fb f22411b;

    public C0855db(InterfaceC0879f5 interfaceC0879f5, C0885fb c0885fb) {
        this.f22410a = interfaceC0879f5;
        this.f22411b = c0885fb;
    }

    @Override // android.webkit.WebViewRenderProcessClient
    public final void onRenderProcessResponsive(WebView view, WebViewRenderProcess webViewRenderProcess) {
        kotlin.jvm.internal.r.g(view, "view");
        InterfaceC0879f5 interfaceC0879f5 = this.f22410a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("RenderViewRenderProcessClient", "onRenderProcessResponsive " + view + ' ' + webViewRenderProcess);
        }
        C0885fb c0885fb = this.f22411b;
        if (c0885fb != null) {
            Map a10 = c0885fb.a();
            a10.put(ImpressionData.IMPRESSION_DATA_KEY_CREATIVE_ID, c0885fb.f22463a.f22280f);
            int i10 = c0885fb.f22466d + 1;
            c0885fb.f22466d = i10;
            a10.put("count", Integer.valueOf(i10));
            C0931ic c0931ic = C0931ic.f22580a;
            C0931ic.b("RenderProcessResponsive", a10, EnumC0991mc.f22736a);
        }
    }

    @Override // android.webkit.WebViewRenderProcessClient
    public final void onRenderProcessUnresponsive(WebView view, WebViewRenderProcess webViewRenderProcess) {
        kotlin.jvm.internal.r.g(view, "view");
        InterfaceC0879f5 interfaceC0879f5 = this.f22410a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("RenderViewRenderProcessClient", "onRenderProcessUnresponsive " + view + ' ' + webViewRenderProcess);
        }
        C0885fb c0885fb = this.f22411b;
        if (c0885fb != null) {
            Map a10 = c0885fb.a();
            a10.put(ImpressionData.IMPRESSION_DATA_KEY_CREATIVE_ID, c0885fb.f22463a.f22280f);
            int i10 = c0885fb.f22465c + 1;
            c0885fb.f22465c = i10;
            a10.put("count", Integer.valueOf(i10));
            C0931ic c0931ic = C0931ic.f22580a;
            C0931ic.b("RenderProcessUnResponsive", a10, EnumC0991mc.f22736a);
        }
    }
}
