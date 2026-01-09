package yh;

import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants$PlaybackQuality;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f55228a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PlayerConstants$PlaybackQuality f55229b;

    public /* synthetic */ d(m mVar, PlayerConstants$PlaybackQuality playerConstants$PlaybackQuality) {
        this.f55228a = mVar;
        this.f55229b = playerConstants$PlaybackQuality;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m.r(this.f55228a, this.f55229b);
    }
}
