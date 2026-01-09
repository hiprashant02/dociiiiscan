package com.inmobi.media;

import android.os.Bundle;
/* renamed from: com.inmobi.media.p3  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1027p3 extends androidx.browser.customtabs.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1042q3 f22816a;

    public C1027p3(C1042q3 c1042q3) {
        this.f22816a = c1042q3;
    }

    @Override // androidx.browser.customtabs.b
    public final void onActivityLayout(int i10, int i11, int i12, int i13, int i14, Bundle extras) {
        InterfaceC0831c2 interfaceC0831c2;
        kotlin.jvm.internal.r.g(extras, "extras");
        super.onActivityLayout(i10, i11, i12, i13, i14, extras);
        kotlin.jvm.internal.r.f("q3", "access$getLOG_TAG$cp(...)");
        C0906h2 c0906h2 = this.f22816a.f22837c;
        if (c0906h2 != null && (interfaceC0831c2 = c0906h2.f22512c) != null) {
            interfaceC0831c2.a(i10, i11, i12, i13, i14);
        }
    }

    @Override // androidx.browser.customtabs.b
    public final void onNavigationEvent(int i10, Bundle bundle) {
        InterfaceC0831c2 interfaceC0831c2;
        super.onNavigationEvent(i10, bundle);
        kotlin.jvm.internal.r.f("q3", "access$getLOG_TAG$cp(...)");
        C0906h2 c0906h2 = this.f22816a.f22837c;
        if (c0906h2 != null) {
            C1055r3 c1055r3 = c0906h2.f22518i;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 6 && c1055r3.f22883d == null) {
                            if (c1055r3.f22884e == 4) {
                                c1055r3.f22883d = Boolean.TRUE;
                            } else {
                                c1055r3.f22883d = Boolean.FALSE;
                            }
                            if (kotlin.jvm.internal.r.b(c1055r3.f22883d, Boolean.TRUE)) {
                                InterfaceC0831c2 interfaceC0831c22 = c1055r3.f22880a;
                                if (interfaceC0831c22 != null) {
                                    interfaceC0831c22.a(EnumC0910h6.f22527i, c1055r3.f22881b, (Integer) 8003);
                                }
                                InterfaceC0831c2 interfaceC0831c23 = c1055r3.f22880a;
                                if (interfaceC0831c23 != null) {
                                    interfaceC0831c23.c();
                                }
                            } else {
                                InterfaceC0831c2 interfaceC0831c24 = c1055r3.f22880a;
                                if (interfaceC0831c24 != null) {
                                    interfaceC0831c24.a(EnumC0910h6.f22528j, c1055r3.f22881b, (Integer) 8005);
                                }
                            }
                        }
                    } else if (c1055r3.f22883d == null) {
                        c1055r3.f22883d = Boolean.FALSE;
                        InterfaceC0831c2 interfaceC0831c25 = c1055r3.f22880a;
                        if (interfaceC0831c25 != null) {
                            interfaceC0831c25.a(EnumC0910h6.f22528j, c1055r3.f22881b, (Integer) 8004);
                        }
                    }
                } else if (c1055r3.f22883d == null) {
                    c1055r3.f22883d = Boolean.TRUE;
                    InterfaceC0831c2 interfaceC0831c26 = c1055r3.f22880a;
                    if (interfaceC0831c26 != null) {
                        interfaceC0831c26.a(EnumC0910h6.f22527i, c1055r3.f22881b, (Integer) null);
                    }
                    InterfaceC0831c2 interfaceC0831c27 = c1055r3.f22880a;
                    if (interfaceC0831c27 != null) {
                        interfaceC0831c27.c();
                    }
                }
            } else if (!c1055r3.f22882c) {
                c1055r3.f22882c = true;
                InterfaceC0831c2 interfaceC0831c28 = c1055r3.f22880a;
                if (interfaceC0831c28 != null) {
                    interfaceC0831c28.a(EnumC0910h6.f22526h, c1055r3.f22881b, (Integer) null);
                }
            }
            c1055r3.f22884e = i10;
            if (i10 != 5) {
                if (i10 == 6 && (interfaceC0831c2 = c0906h2.f22512c) != null) {
                    interfaceC0831c2.a();
                    return;
                }
                return;
            }
            InterfaceC0831c2 interfaceC0831c29 = c0906h2.f22512c;
            if (interfaceC0831c29 != null) {
                interfaceC0831c29.b();
            }
        }
    }
}
