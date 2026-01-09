package g6;

import android.app.Activity;
import com.microsoft.identity.client.IAccount;
import com.microsoft.identity.client.ISingleAccountPublicClientApplication;
import g6.l;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class n implements l.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f43697a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f43698b;

    public /* synthetic */ n(p pVar, Activity activity) {
        this.f43697a = pVar;
        this.f43698b = activity;
    }

    @Override // g6.l.c
    public final void a(IAccount iAccount, ISingleAccountPublicClientApplication iSingleAccountPublicClientApplication) {
        this.f43697a.h(this.f43698b, iAccount, iSingleAccountPublicClientApplication);
    }
}
