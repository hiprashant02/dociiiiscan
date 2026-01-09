package kl;

import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.internal.Util;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class b implements EventListener.Factory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EventListener f47867a;

    public /* synthetic */ b(EventListener eventListener) {
        this.f47867a = eventListener;
    }

    @Override // okhttp3.EventListener.Factory
    public final EventListener create(Call call) {
        EventListener asFactory$lambda$8;
        asFactory$lambda$8 = Util.asFactory$lambda$8(this.f47867a, call);
        return asFactory$lambda$8;
    }
}
