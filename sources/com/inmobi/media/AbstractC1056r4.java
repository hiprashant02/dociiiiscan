package com.inmobi.media;

import java.util.BitSet;
/* renamed from: com.inmobi.media.r4  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1056r4 {

    /* renamed from: a  reason: collision with root package name */
    public final Y1 f22885a;

    public AbstractC1056r4(String b64feature) {
        kotlin.jvm.internal.r.g(b64feature, "b64feature");
        Y1 y12 = new Y1();
        this.f22885a = y12;
        y12.a(b64feature);
    }

    public final boolean a(boolean z10) {
        BitSet bitSet = this.f22885a.f22095a;
        if (bitSet != null) {
            return bitSet.get(0);
        }
        return z10;
    }
}
