package yh;

import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants$PlayerState;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f55241a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PlayerConstants$PlayerState f55242b;

    public /* synthetic */ l(m mVar, PlayerConstants$PlayerState playerConstants$PlayerState) {
        this.f55241a = mVar;
        this.f55242b = playerConstants$PlayerState;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m.u(this.f55241a, this.f55242b);
    }
}
