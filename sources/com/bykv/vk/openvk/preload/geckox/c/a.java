package com.bykv.vk.openvk.preload.geckox.c;

import com.bykv.vk.openvk.preload.a.d.c;
import com.bykv.vk.openvk.preload.a.l;
import com.bykv.vk.openvk.preload.a.q;
/* compiled from: BooleanTypeAdapter.java */
/* loaded from: classes.dex */
public final class a extends q<Boolean> {

    /* compiled from: BooleanTypeAdapter.java */
    /* renamed from: com.bykv.vk.openvk.preload.geckox.c.a$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10457a;

        static {
            int[] iArr = new int[com.bykv.vk.openvk.preload.a.d.b.values().length];
            f10457a = iArr;
            try {
                iArr[com.bykv.vk.openvk.preload.a.d.b.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10457a[com.bykv.vk.openvk.preload.a.d.b.NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10457a[com.bykv.vk.openvk.preload.a.d.b.NUMBER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.bykv.vk.openvk.preload.a.q
    public final /* synthetic */ void a(c cVar, Boolean bool) {
        Boolean bool2 = bool;
        if (bool2 == null) {
            cVar.h();
        } else {
            cVar.a(bool2);
        }
    }

    @Override // com.bykv.vk.openvk.preload.a.q
    public final /* synthetic */ Boolean a(com.bykv.vk.openvk.preload.a.d.a aVar) {
        com.bykv.vk.openvk.preload.a.d.b f10 = aVar.f();
        int i10 = AnonymousClass1.f10457a[f10.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                aVar.j();
                return null;
            } else if (i10 == 3) {
                return Boolean.valueOf(aVar.m() != 0);
            } else {
                throw new l("Expected BOOLEAN or NUMBER but was ".concat(String.valueOf(f10)));
            }
        }
        return Boolean.valueOf(aVar.i());
    }
}
