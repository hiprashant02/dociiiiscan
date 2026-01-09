package com.inmobi.media;

import com.box.androidsdk.content.models.BoxEvent;
/* loaded from: classes4.dex */
public final class H0 extends E1 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Q0 f21528d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f21529e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ InterfaceC0801a2 f21530f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f21531g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f21532h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H0(Q0 q02, String str, InterfaceC0801a2 interfaceC0801a2, String str2, String str3) {
        super(q02);
        this.f21528d = q02;
        this.f21529e = str;
        this.f21530f = interfaceC0801a2;
        this.f21531g = str2;
        this.f21532h = str3;
    }

    @Override // com.inmobi.media.E1
    public final void a() {
        Q0 q02 = (Q0) this.f21422b.get();
        if (q02 != null) {
            try {
                C0903h m10 = q02.m();
                if (m10 != null && kotlin.jvm.internal.r.b(m10.s(), this.f21529e)) {
                    String blob = m10.F();
                    InterfaceC0801a2 interfaceC0801a2 = this.f21530f;
                    String jsCallbackNamespace = this.f21531g;
                    String callback = this.f21532h;
                    Ya ya2 = (Ya) interfaceC0801a2;
                    ya2.getClass();
                    kotlin.jvm.internal.r.g(jsCallbackNamespace, "jsCallbackNamespace");
                    kotlin.jvm.internal.r.g(callback, "callback");
                    kotlin.jvm.internal.r.g(blob, "blob");
                    InterfaceC0879f5 interfaceC0879f5 = ya2.f22137i;
                    if (interfaceC0879f5 != null) {
                        String TAG = Ya.P0;
                        kotlin.jvm.internal.r.f(TAG, "TAG");
                        ((C0894g5) interfaceC0879f5).a(TAG, "retrievedBlob");
                    }
                    ya2.a(jsCallbackNamespace, callback + '(' + blob + ");");
                    InterfaceC0879f5 interfaceC0879f52 = this.f21528d.f21876j;
                    if (interfaceC0879f52 != null) {
                        String e10 = Q0.e();
                        kotlin.jvm.internal.r.f(e10, "<get-TAG>(...)");
                        ((C0894g5) interfaceC0879f52).c(e10, "Returning blob " + blob);
                        return;
                    }
                    return;
                }
                InterfaceC0879f5 interfaceC0879f53 = this.f21528d.f21876j;
                if (interfaceC0879f53 != null) {
                    String e11 = Q0.e();
                    kotlin.jvm.internal.r.f(e11, "<get-TAG>(...)");
                    ((C0894g5) interfaceC0879f53).c(e11, "Returning blob as empty string");
                }
                InterfaceC0801a2 interfaceC0801a22 = this.f21530f;
                String jsCallbackNamespace2 = this.f21531g;
                String callback2 = this.f21532h;
                Ya ya3 = (Ya) interfaceC0801a22;
                ya3.getClass();
                kotlin.jvm.internal.r.g(jsCallbackNamespace2, "jsCallbackNamespace");
                kotlin.jvm.internal.r.g(callback2, "callback");
                kotlin.jvm.internal.r.g("", "blob");
                InterfaceC0879f5 interfaceC0879f54 = ya3.f22137i;
                if (interfaceC0879f54 != null) {
                    String TAG2 = Ya.P0;
                    kotlin.jvm.internal.r.f(TAG2, "TAG");
                    ((C0894g5) interfaceC0879f54).a(TAG2, "retrievedBlob");
                }
                ya3.a(jsCallbackNamespace2, callback2 + "();");
            } catch (Exception e12) {
                InterfaceC0879f5 interfaceC0879f55 = this.f21528d.f21876j;
                if (interfaceC0879f55 != null) {
                    String e13 = Q0.e();
                    kotlin.jvm.internal.r.f(e13, "<get-TAG>(...)");
                    ((C0894g5) interfaceC0879f55).a(e13, "Exception while getBlob", e12);
                }
                C1127w5 c1127w5 = C1127w5.f23075a;
                C1127w5.f23078d.a(AbstractC0834c5.a(e12, BoxEvent.TYPE));
            }
        }
    }
}
