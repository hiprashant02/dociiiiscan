package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
/* renamed from: com.inmobi.media.k  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0948k {

    /* renamed from: a  reason: collision with root package name */
    public int f22630a;

    /* renamed from: b  reason: collision with root package name */
    public int f22631b;

    /* renamed from: c  reason: collision with root package name */
    public String f22632c;

    /* renamed from: d  reason: collision with root package name */
    public final WeakReference f22633d;

    /* renamed from: e  reason: collision with root package name */
    public final HashSet f22634e;

    /* renamed from: f  reason: collision with root package name */
    public final String f22635f;

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f22636g;

    /* renamed from: h  reason: collision with root package name */
    public final Set f22637h;

    public C0948k(String batchId, Set rawAssets, InterfaceC1067s1 listener, String str, int i10) {
        str = (i10 & 16) != 0 ? null : str;
        kotlin.jvm.internal.r.g(batchId, "batchId");
        kotlin.jvm.internal.r.g(rawAssets, "rawAssets");
        kotlin.jvm.internal.r.g(listener, "listener");
        this.f22633d = new WeakReference(listener);
        this.f22636g = new ArrayList();
        this.f22634e = new HashSet();
        this.f22637h = rawAssets;
        this.f22635f = str;
    }

    public final String toString() {
        return "AdAssetBatch{rawAssets=" + this.f22637h + ", batchDownloadSuccessCount=" + this.f22630a + ", batchDownloadFailureCount=" + this.f22631b + '}';
    }
}
