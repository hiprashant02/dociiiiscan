package com.inmobi.media;

import com.inmobi.commons.core.configs.RootConfig;
import java.util.LinkedHashMap;
/* renamed from: com.inmobi.media.s2  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1068s2 extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public static final C1068s2 f22911a = new C1068s2();

    public C1068s2() {
        super(0);
    }

    @Override // jk.a
    public final Object invoke() {
        LinkedHashMap linkedHashMap = K2.f21604a;
        return Boolean.valueOf(!((RootConfig) V4.a("root", "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig", null)).isMonetizationDisabled());
    }
}
