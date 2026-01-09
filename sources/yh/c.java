package yh;

import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants$PlayerError;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f55226a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PlayerConstants$PlayerError f55227b;

    public /* synthetic */ c(m mVar, PlayerConstants$PlayerError playerConstants$PlayerError) {
        this.f55226a = mVar;
        this.f55227b = playerConstants$PlayerError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m.q(this.f55226a, this.f55227b);
    }
}
