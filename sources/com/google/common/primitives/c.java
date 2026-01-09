package com.google.common.primitives;

import com.inmobi.commons.core.configs.AdConfig;
/* compiled from: UnsignedBytes.java */
/* loaded from: classes3.dex */
public final class c {
    public static int a(byte b10, byte b11) {
        return b(b10) - b(b11);
    }

    public static int b(byte b10) {
        return b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }
}
