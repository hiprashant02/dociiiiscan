package com.microsoft.identity.common.internal.broker;

import com.microsoft.identity.common.java.util.ported.LocalBroadcaster;
import com.microsoft.identity.common.java.util.ported.PropertyBag;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class b implements LocalBroadcaster.IReceiverCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f40150a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f40151b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ IInstallCertCallback f40152c;

    public /* synthetic */ b(String str, String str2, IInstallCertCallback iInstallCertCallback) {
        this.f40150a = str;
        this.f40151b = str2;
        this.f40152c = iInstallCertCallback;
    }

    @Override // com.microsoft.identity.common.java.util.ported.LocalBroadcaster.IReceiverCallback
    public final void onReceive(PropertyBag propertyBag) {
        InstallCertActivityLauncher.lambda$registerCallbackAndParseResult$1(this.f40150a, this.f40151b, this.f40152c, propertyBag);
    }
}
