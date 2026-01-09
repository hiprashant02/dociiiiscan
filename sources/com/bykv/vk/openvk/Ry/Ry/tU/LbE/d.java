package com.bykv.vk.openvk.Ry.Ry.tU.LbE;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
/* loaded from: classes.dex */
public class d extends b {

    /* renamed from: i  reason: collision with root package name */
    private final MediaPlayer f10052i;

    /* renamed from: j  reason: collision with root package name */
    private final a f10053j;

    /* renamed from: k  reason: collision with root package name */
    private f4.a f10054k;

    /* renamed from: l  reason: collision with root package name */
    private Surface f10055l;

    /* renamed from: m  reason: collision with root package name */
    private final Object f10056m;

    /* renamed from: n  reason: collision with root package name */
    private volatile boolean f10057n;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<d> f10058a;

        public a(d dVar) {
            this.f10058a = new WeakReference<>(dVar);
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i10) {
            try {
                d dVar = this.f10058a.get();
                if (dVar != null) {
                    dVar.m(i10);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            try {
                d dVar = this.f10058a.get();
                if (dVar != null) {
                    dVar.r();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
            try {
                d dVar = this.f10058a.get();
                if (dVar == null) {
                    return false;
                }
                if (!dVar.o(i10, i11)) {
                    return false;
                }
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i10, int i11) {
            try {
                d dVar = this.f10058a.get();
                if (dVar == null) {
                    return false;
                }
                if (!dVar.q(i10, i11)) {
                    return false;
                }
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            try {
                d dVar = this.f10058a.get();
                if (dVar != null) {
                    dVar.p();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            try {
                d dVar = this.f10058a.get();
                if (dVar != null) {
                    dVar.k();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i10, int i11) {
            try {
                d dVar = this.f10058a.get();
                if (dVar != null) {
                    dVar.n(i10, i11, 1, 1);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public d() {
        MediaPlayer mediaPlayer;
        Object obj = new Object();
        this.f10056m = obj;
        synchronized (obj) {
            mediaPlayer = new MediaPlayer();
            this.f10052i = mediaPlayer;
        }
        t(mediaPlayer);
        try {
            mediaPlayer.setAudioStreamType(3);
        } catch (Throwable unused) {
        }
        this.f10053j = new a(this);
        v();
    }

    private void s() {
        try {
            Surface surface = this.f10055l;
            if (surface != null) {
                surface.release();
                this.f10055l = null;
            }
        } catch (Throwable unused) {
        }
    }

    private void t(MediaPlayer mediaPlayer) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        try {
            Class<?> cls = Class.forName("android.media.MediaTimeProvider");
            Class<?> cls2 = Class.forName("android.media.SubtitleController");
            Class<?> cls3 = Class.forName("android.media.SubtitleController$Anchor");
            Object newInstance = cls2.getConstructor(Context.class, cls, Class.forName("android.media.SubtitleController$Listener")).newInstance(v3.c.d(), null, null);
            Field declaredField = cls2.getDeclaredField("mHandler");
            declaredField.setAccessible(true);
            declaredField.set(newInstance, new Handler());
            declaredField.setAccessible(false);
            mediaPlayer.getClass().getMethod("setSubtitleAnchor", cls2, cls3).invoke(mediaPlayer, newInstance, null);
        } catch (Throwable unused) {
        }
    }

    private void u() {
        f4.a aVar = this.f10054k;
        if (aVar != null) {
            try {
                aVar.close();
            } catch (Throwable unused) {
            }
            this.f10054k = null;
        }
    }

    private void v() {
        this.f10052i.setOnPreparedListener(this.f10053j);
        this.f10052i.setOnBufferingUpdateListener(this.f10053j);
        this.f10052i.setOnCompletionListener(this.f10053j);
        this.f10052i.setOnSeekCompleteListener(this.f10053j);
        this.f10052i.setOnVideoSizeChangedListener(this.f10053j);
        this.f10052i.setOnErrorListener(this.f10053j);
        this.f10052i.setOnInfoListener(this.f10053j);
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public void AC() {
        try {
            this.f10052i.reset();
        } catch (Throwable unused) {
        }
        u();
        l();
        v();
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public long BOt() {
        try {
            return this.f10052i.getDuration();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public void ISU() {
        this.f10052i.pause();
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public void KN() {
        this.f10052i.stop();
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public void LbE(boolean z10) {
        MediaPlayer mediaPlayer = this.f10052i;
        if (mediaPlayer == null) {
            return;
        }
        if (z10) {
            mediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            mediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public long QM() {
        try {
            return this.f10052i.getCurrentPosition();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public void QlQ() {
        this.f10052i.start();
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public void Ry(SurfaceHolder surfaceHolder) {
        synchronized (this.f10056m) {
            try {
                if (!this.f10057n && surfaceHolder != null && surfaceHolder.getSurface() != null && this.f10051h) {
                    this.f10052i.setDisplay(surfaceHolder);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public void b(v3.b bVar) {
        this.f10052i.setPlaybackParams(this.f10052i.getPlaybackParams().setSpeed(bVar.a()));
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public void d(FileDescriptor fileDescriptor) {
        this.f10052i.setDataSource(fileDescriptor);
    }

    protected void finalize() {
        super.finalize();
        s();
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public int fzd() {
        MediaPlayer mediaPlayer = this.f10052i;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public void j(Surface surface) {
        s();
        this.f10055l = surface;
        this.f10052i.setSurface(surface);
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public void jC() {
        MediaPlayer mediaPlayer = this.f10052i;
        if (mediaPlayer != null) {
            mediaPlayer.prepareAsync();
        }
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public void jOT() {
        synchronized (this.f10056m) {
            if (!this.f10057n) {
                this.f10052i.release();
                this.f10057n = true;
                s();
                u();
                l();
                v();
            }
        }
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public void tU(boolean z10) {
        this.f10052i.setScreenOnWhilePlaying(z10);
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public int yN() {
        MediaPlayer mediaPlayer = this.f10052i;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public void zJ(boolean z10) {
        this.f10052i.setLooping(z10);
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public void Ry(String str) {
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        if (!TextUtils.isEmpty(scheme) && scheme.equalsIgnoreCase("file")) {
            this.f10052i.setDataSource(parse.getPath());
        } else {
            this.f10052i.setDataSource(str);
        }
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public synchronized void Ry(c4.c cVar) {
        this.f10054k = f4.a.c(v3.c.d(), cVar);
        h4.c.b(cVar);
        this.f10052i.setDataSource(this.f10054k);
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.e
    public void Ry(long j10, int i10) {
        if (Build.VERSION.SDK_INT < 26) {
            this.f10052i.seekTo((int) j10);
        } else if (i10 == 0) {
            this.f10052i.seekTo((int) j10, 0);
        } else if (i10 == 1) {
            this.f10052i.seekTo((int) j10, 1);
        } else if (i10 == 2) {
            this.f10052i.seekTo((int) j10, 2);
        } else if (i10 == 3) {
            this.f10052i.seekTo((int) j10, 3);
        } else {
            this.f10052i.seekTo((int) j10);
        }
    }
}
