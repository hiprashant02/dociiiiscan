package yh;

import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants$PlaybackRate;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f55237a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PlayerConstants$PlaybackRate f55238b;

    public /* synthetic */ j(m mVar, PlayerConstants$PlaybackRate playerConstants$PlaybackRate) {
        this.f55237a = mVar;
        this.f55238b = playerConstants$PlaybackRate;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m.s(this.f55237a, this.f55238b);
    }
}
