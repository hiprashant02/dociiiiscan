package com.inmobi.media;

import android.os.Handler;
import com.inmobi.media.O0;
import com.inmobi.media.Q0;
import java.lang.ref.WeakReference;
import java.util.HashMap;
/* loaded from: classes4.dex */
public final class O0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Q0 f21777a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WeakReference f21778b;

    public O0(Q0 q02, WeakReference weakReference) {
        this.f21777a = q02;
        this.f21778b = weakReference;
    }

    public static final void b(Q0 this$0, WeakReference listenerWeakReference) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(listenerWeakReference, "$listenerWeakReference");
        InterfaceC0879f5 interfaceC0879f5 = this$0.f21876j;
        if (interfaceC0879f5 != null) {
            String e10 = Q0.e();
            kotlin.jvm.internal.r.f(e10, "<get-TAG>(...)");
            ((C0894g5) interfaceC0879f5).a(e10, "callback- onAdDisplayed");
        }
        this$0.b((E0) listenerWeakReference.get());
    }

    public final void a() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21777a.f21876j;
        if (interfaceC0879f5 != null) {
            String e10 = Q0.e();
            StringBuilder a10 = AbstractC0940j6.a(e10, "<get-TAG>(...)", "Ad interaction for placement id: ");
            a10.append(this.f21777a.I());
            ((C0894g5) interfaceC0879f5).a(e10, a10.toString());
        }
        if (this.f21777a.Z()) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21777a.f21876j;
            if (interfaceC0879f52 != null) {
                String e11 = Q0.e();
                kotlin.jvm.internal.r.f(e11, "<get-TAG>(...)");
                ((C0894g5) interfaceC0879f52).b(e11, "ad unit is destroyed");
                return;
            }
            return;
        }
        E0 e02 = (E0) this.f21778b.get();
        if (e02 != null) {
            InterfaceC0879f5 interfaceC0879f53 = this.f21777a.f21876j;
            if (interfaceC0879f53 != null) {
                String e12 = Q0.e();
                kotlin.jvm.internal.r.f(e12, "<get-TAG>(...)");
                ((C0894g5) interfaceC0879f53).a(e12, "callback - onAdInteraction");
            }
            e02.a(new HashMap());
            return;
        }
        InterfaceC0879f5 interfaceC0879f54 = this.f21777a.f21876j;
        if (interfaceC0879f54 != null) {
            String e13 = Q0.e();
            kotlin.jvm.internal.r.f(e13, "<get-TAG>(...)");
            ((C0894g5) interfaceC0879f54).b(e13, "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void c() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21777a.f21876j;
        if (interfaceC0879f5 != null) {
            String e10 = Q0.e();
            kotlin.jvm.internal.r.f(e10, "<get-TAG>(...)");
            ((C0894g5) interfaceC0879f5).a(e10, "onAdDisplayFailed native interaction callback");
        }
        if (this.f21777a.Z()) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21777a.f21876j;
            if (interfaceC0879f52 != null) {
                String e11 = Q0.e();
                kotlin.jvm.internal.r.f(e11, "<get-TAG>(...)");
                ((C0894g5) interfaceC0879f52).b(e11, "callback onAdDisplayFailed failed. already destroyed.");
                return;
            }
            return;
        }
        E0 e02 = (E0) this.f21778b.get();
        if (e02 != null) {
            InterfaceC0879f5 interfaceC0879f53 = this.f21777a.f21876j;
            if (interfaceC0879f53 != null) {
                String e12 = Q0.e();
                kotlin.jvm.internal.r.f(e12, "<get-TAG>(...)");
                ((C0894g5) interfaceC0879f53).a(e12, "callback - onAdShowFailed");
            }
            this.f21777a.a(e02, (short) 91);
            return;
        }
        InterfaceC0879f5 interfaceC0879f54 = this.f21777a.f21876j;
        if (interfaceC0879f54 != null) {
            String e13 = Q0.e();
            kotlin.jvm.internal.r.f(e13, "<get-TAG>(...)");
            ((C0894g5) interfaceC0879f54).b(e13, "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void d() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21777a.f21876j;
        if (interfaceC0879f5 != null) {
            String e10 = Q0.e();
            kotlin.jvm.internal.r.f(e10, "<get-TAG>(...)");
            ((C0894g5) interfaceC0879f5).c(e10, "onAdDisplay ");
        }
        this.f21777a.b((byte) 4);
        if (this.f21777a.Z()) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21777a.f21876j;
            if (interfaceC0879f52 != null) {
                String e11 = Q0.e();
                kotlin.jvm.internal.r.f(e11, "<get-TAG>(...)");
                ((C0894g5) interfaceC0879f52).b(e11, "onAdDisplay callback failed. adunit destroyed.");
                return;
            }
            return;
        }
        Handler D = this.f21777a.D();
        if (D != null) {
            final Q0 q02 = this.f21777a;
            final WeakReference weakReference = this.f21778b;
            D.post(new Runnable() { // from class: af.y1
                @Override // java.lang.Runnable
                public final void run() {
                    O0.b(Q0.this, weakReference);
                }
            });
        }
    }

    public final void e() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21777a.f21876j;
        if (interfaceC0879f5 != null) {
            String e10 = Q0.e();
            kotlin.jvm.internal.r.f(e10, "<get-TAG>(...)");
            ((C0894g5) interfaceC0879f5).c(e10, "onAdFullScreenWillDisplay");
        }
        if (this.f21777a.Z()) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21777a.f21876j;
            if (interfaceC0879f52 != null) {
                String e11 = Q0.e();
                kotlin.jvm.internal.r.f(e11, "<get-TAG>(...)");
                ((C0894g5) interfaceC0879f52).a(e11, "onAdFullScreenWillDisplay callback failed. adunit destroyed");
                return;
            }
            return;
        }
        E0 e02 = (E0) this.f21778b.get();
        if (e02 != null) {
            InterfaceC0879f5 interfaceC0879f53 = this.f21777a.f21876j;
            if (interfaceC0879f53 != null) {
                String e12 = Q0.e();
                kotlin.jvm.internal.r.f(e12, "<get-TAG>(...)");
                ((C0894g5) interfaceC0879f53).a(e12, "callback - onAdScreenWillDisplay");
            }
            e02.e();
            return;
        }
        InterfaceC0879f5 interfaceC0879f54 = this.f21777a.f21876j;
        if (interfaceC0879f54 != null) {
            String e13 = Q0.e();
            kotlin.jvm.internal.r.f(e13, "<get-TAG>(...)");
            ((C0894g5) interfaceC0879f54).b(e13, "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void f() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21777a.f21876j;
        if (interfaceC0879f5 != null) {
            String e10 = Q0.e();
            StringBuilder a10 = AbstractC0940j6.a(e10, "<get-TAG>(...)", "Successfully impressed ad for placement id: ");
            a10.append(this.f21777a.I());
            ((C0894g5) interfaceC0879f5).a(e10, a10.toString());
        }
        if (this.f21777a.Z()) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21777a.f21876j;
            if (interfaceC0879f52 != null) {
                String e11 = Q0.e();
                kotlin.jvm.internal.r.f(e11, "<get-TAG>(...)");
                ((C0894g5) interfaceC0879f52).b(e11, "ad unit is destroyed");
                return;
            }
            return;
        }
        E0 e02 = (E0) this.f21778b.get();
        if (e02 != null) {
            InterfaceC0879f5 interfaceC0879f53 = this.f21777a.f21876j;
            if (interfaceC0879f53 != null) {
                String e12 = Q0.e();
                kotlin.jvm.internal.r.f(e12, "<get-TAG>(...)");
                ((C0894g5) interfaceC0879f53).a(e12, "callback - onAdImpressed");
            }
            e02.c();
            return;
        }
        InterfaceC0879f5 interfaceC0879f54 = this.f21777a.f21876j;
        if (interfaceC0879f54 != null) {
            String e13 = Q0.e();
            kotlin.jvm.internal.r.f(e13, "<get-TAG>(...)");
            ((C0894g5) interfaceC0879f54).b(e13, "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void g() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21777a.f21876j;
        if (interfaceC0879f5 != null) {
            String e10 = Q0.e();
            kotlin.jvm.internal.r.f(e10, "<get-TAG>(...)");
            ((C0894g5) interfaceC0879f5).a(e10, "onUserLeftApplication");
        }
        if (this.f21777a.Z()) {
            return;
        }
        E0 e02 = (E0) this.f21778b.get();
        if (e02 != null) {
            e02.h();
            return;
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21777a.f21876j;
        if (interfaceC0879f52 != null) {
            ((C0894g5) interfaceC0879f52).b("InMobi", "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void h() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21777a.f21876j;
        if (interfaceC0879f5 != null) {
            String e10 = Q0.e();
            kotlin.jvm.internal.r.f(e10, "<get-TAG>(...)");
            ((C0894g5) interfaceC0879f5).a(e10, "onUserSkippedMedia");
        }
        if (this.f21777a.Z()) {
            return;
        }
        E0 e02 = (E0) this.f21778b.get();
        if (e02 != null) {
            e02.i();
            return;
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21777a.f21876j;
        if (interfaceC0879f52 != null) {
            ((C0894g5) interfaceC0879f52).b("InMobi", "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void b() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21777a.f21876j;
        if (interfaceC0879f5 != null) {
            String e10 = Q0.e();
            kotlin.jvm.internal.r.f(e10, "<get-TAG>(...)");
            ((C0894g5) interfaceC0879f5).a(e10, "onAdDismissed");
        }
        if (this.f21777a.Z()) {
            return;
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21777a.f21876j;
        if (interfaceC0879f52 != null) {
            ((C0894g5) interfaceC0879f52).a("InMobi", "Ad dismissed for placement id: " + this.f21777a.I());
        }
        Handler D = this.f21777a.D();
        if (D != null) {
            final Q0 q02 = this.f21777a;
            final WeakReference weakReference = this.f21778b;
            D.post(new Runnable() { // from class: af.x1
                @Override // java.lang.Runnable
                public final void run() {
                    O0.a(Q0.this, weakReference);
                }
            });
        }
    }

    public static final void a(Q0 this$0, WeakReference listenerWeakReference) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(listenerWeakReference, "$listenerWeakReference");
        this$0.a((E0) listenerWeakReference.get());
    }
}
