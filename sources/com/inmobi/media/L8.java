package com.inmobi.media;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.ProgressBar;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.media.L8;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
/* loaded from: classes4.dex */
public final class L8 extends TextureView implements MediaController.MediaPlayerControl {
    public static final String C = "L8";
    public final MediaPlayer.OnErrorListener A;
    public final K8 B;

    /* renamed from: a  reason: collision with root package name */
    public Uri f21661a;

    /* renamed from: b  reason: collision with root package name */
    public Surface f21662b;

    /* renamed from: c  reason: collision with root package name */
    public C0897g8 f21663c;

    /* renamed from: d  reason: collision with root package name */
    public int f21664d;

    /* renamed from: e  reason: collision with root package name */
    public int f21665e;

    /* renamed from: f  reason: collision with root package name */
    public int f21666f;

    /* renamed from: g  reason: collision with root package name */
    public int f21667g;

    /* renamed from: h  reason: collision with root package name */
    public int f21668h;

    /* renamed from: i  reason: collision with root package name */
    public H8 f21669i;

    /* renamed from: j  reason: collision with root package name */
    public G8 f21670j;

    /* renamed from: k  reason: collision with root package name */
    public F8 f21671k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f21672l;

    /* renamed from: m  reason: collision with root package name */
    public I8 f21673m;

    /* renamed from: n  reason: collision with root package name */
    public E8 f21674n;

    /* renamed from: o  reason: collision with root package name */
    public int f21675o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f21676p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f21677q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f21678r;

    /* renamed from: s  reason: collision with root package name */
    public Handler f21679s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f21680t;

    /* renamed from: u  reason: collision with root package name */
    public final F7 f21681u;

    /* renamed from: v  reason: collision with root package name */
    public MediaPlayer.OnVideoSizeChangedListener f21682v;

    /* renamed from: w  reason: collision with root package name */
    public final J8 f21683w;

    /* renamed from: x  reason: collision with root package name */
    public final MediaPlayer.OnCompletionListener f21684x;

    /* renamed from: y  reason: collision with root package name */
    public final MediaPlayer.OnInfoListener f21685y;

    /* renamed from: z  reason: collision with root package name */
    public final MediaPlayer.OnBufferingUpdateListener f21686z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L8(Context context) {
        super(context);
        kotlin.jvm.internal.r.g(context, "context");
        this.f21668h = Integer.MIN_VALUE;
        Context context2 = getContext();
        kotlin.jvm.internal.r.f(context2, "getContext(...)");
        this.f21681u = new F7(context2, this);
        requestLayout();
        invalidate();
        this.f21682v = new MediaPlayer.OnVideoSizeChangedListener() { // from class: af.z0
            @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
            public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i10, int i11) {
                L8.c(L8.this, mediaPlayer, i10, i11);
            }
        };
        this.f21683w = new J8(this);
        this.f21684x = new MediaPlayer.OnCompletionListener() { // from class: af.a1
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                L8.a(L8.this, mediaPlayer);
            }
        };
        this.f21685y = new MediaPlayer.OnInfoListener() { // from class: af.b1
            @Override // android.media.MediaPlayer.OnInfoListener
            public final boolean onInfo(MediaPlayer mediaPlayer, int i10, int i11) {
                return L8.b(L8.this, mediaPlayer, i10, i11);
            }
        };
        this.f21686z = new MediaPlayer.OnBufferingUpdateListener() { // from class: af.c1
            @Override // android.media.MediaPlayer.OnBufferingUpdateListener
            public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i10) {
                L8.a(L8.this, mediaPlayer, i10);
            }
        };
        this.A = new MediaPlayer.OnErrorListener() { // from class: af.d1
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
                return L8.a(L8.this, mediaPlayer, i10, i11);
            }
        };
        this.B = new K8(this);
    }

    public static final void a(L8 this$0, MediaPlayer mediaPlayer) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        try {
            this$0.d();
        } catch (Exception e10) {
            String TAG = C;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }

    public static final boolean b(L8 this$0, MediaPlayer mediaPlayer, int i10, int i11) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        if (3 == i10) {
            this$0.a(8, 8);
            return true;
        }
        return true;
    }

    public static final void c(L8 this$0, MediaPlayer mediaPlayer, int i10, int i11) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f21665e = mediaPlayer.getVideoWidth();
        int videoHeight = mediaPlayer.getVideoHeight();
        this$0.f21666f = videoHeight;
        if (this$0.f21665e == 0 || videoHeight == 0) {
            return;
        }
        this$0.requestLayout();
    }

    private final void setVideoPath(String str) {
        setVideoURI(Uri.parse(str));
    }

    private final void setVideoURI(Uri uri) {
        this.f21661a = uri;
        e();
        requestLayout();
        invalidate();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean canPause() {
        return this.f21676p;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean canSeekBackward() {
        return this.f21677q;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean canSeekForward() {
        return this.f21678r;
    }

    public final void d() {
        C0897g8 c0897g8 = this.f21663c;
        if (c0897g8 != null) {
            c0897g8.f22494a = 5;
        }
        if (c0897g8 != null) {
            c0897g8.f22495b = 5;
        }
        E8 e82 = this.f21674n;
        if (e82 != null) {
            e82.c();
        }
        I8 i82 = this.f21673m;
        if (i82 != null) {
            i82.removeMessages(1);
        }
        Object tag = getTag();
        if (tag instanceof C8) {
            C8 c82 = (C8) tag;
            Object obj = c82.f21404t.get("didCompleteQ4");
            kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
            if (!((Boolean) obj).booleanValue()) {
                c82.f21404t.put("didCompleteQ4", Boolean.TRUE);
                H8 h82 = this.f21669i;
                if (h82 != null) {
                    ((Z7) h82).a((byte) 3);
                }
            }
            c82.f21404t.put("didSignalVideoCompleted", Boolean.TRUE);
            HashMap hashMap = c82.f21404t;
            if (hashMap != null) {
                Boolean bool = Boolean.FALSE;
                hashMap.put("didCompleteQ1", bool);
                hashMap.put("didCompleteQ2", bool);
                hashMap.put("didCompleteQ3", bool);
                hashMap.put("didPause", bool);
                hashMap.put("didStartPlaying", bool);
                hashMap.put("didQ4Fire", bool);
            }
            if (c82.B) {
                start();
                return;
            }
            this.f21681u.a();
            Object obj2 = c82.f21404t.get("isFullScreen");
            kotlin.jvm.internal.r.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) obj2).booleanValue()) {
                a(8, 0);
            }
        }
    }

    public final void e() {
        C0897g8 c0897g8;
        E8 mediaController;
        C8 c82;
        byte b10;
        C0897g8 a10;
        if (this.f21661a != null && this.f21662b != null) {
            if (this.f21663c == null) {
                Object tag = getTag();
                if (tag instanceof C8) {
                    c82 = (C8) tag;
                } else {
                    c82 = null;
                }
                if (c82 != null) {
                    Object obj = c82.f21404t.get("placementType");
                    kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlin.Byte");
                    b10 = ((Byte) obj).byteValue();
                } else {
                    b10 = 1;
                }
                if (1 == b10) {
                    a10 = new C0897g8();
                } else {
                    Object obj2 = C0897g8.f22491d;
                    a10 = AbstractC0882f8.a();
                }
                this.f21663c = a10;
                int i10 = this.f21664d;
                if (i10 != 0) {
                    a10.setAudioSessionId(i10);
                } else {
                    this.f21664d = a10.getAudioSessionId();
                }
                try {
                    C0897g8 c0897g82 = this.f21663c;
                    if (c0897g82 != null) {
                        Context applicationContext = getContext().getApplicationContext();
                        Uri uri = this.f21661a;
                        kotlin.jvm.internal.r.d(uri);
                        c0897g82.setDataSource(applicationContext, uri, (Map<String, String>) null);
                    }
                } catch (IOException unused) {
                    C0897g8 c0897g83 = this.f21663c;
                    if (c0897g83 != null) {
                        c0897g83.f22494a = -1;
                    }
                    if (c0897g83 != null) {
                        c0897g83.f22495b = -1;
                        return;
                    }
                    return;
                }
            }
            try {
                C0897g8 c0897g84 = this.f21663c;
                if (c0897g84 != null) {
                    c0897g84.setOnPreparedListener(this.f21683w);
                    c0897g84.setOnVideoSizeChangedListener(this.f21682v);
                    c0897g84.setOnCompletionListener(this.f21684x);
                    c0897g84.setOnErrorListener(this.A);
                    c0897g84.setOnInfoListener(this.f21685y);
                    c0897g84.setOnBufferingUpdateListener(this.f21686z);
                    c0897g84.setSurface(this.f21662b);
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    C0897g8 c0897g85 = this.f21663c;
                    if (c0897g85 != null) {
                        c0897g85.setAudioAttributes(this.f21681u.f21492e);
                    }
                } else {
                    C0897g8 c0897g86 = this.f21663c;
                    if (c0897g86 != null) {
                        c0897g86.setAudioStreamType(3);
                    }
                }
                C0897g8 c0897g87 = this.f21663c;
                if (c0897g87 != null) {
                    c0897g87.prepareAsync();
                }
                this.f21675o = 0;
                C0897g8 c0897g88 = this.f21663c;
                if (c0897g88 != null) {
                    c0897g88.f22494a = 1;
                }
                if (c0897g88 != null && (mediaController = getMediaController()) != null) {
                    mediaController.setMediaPlayer(this);
                    mediaController.setEnabled(a());
                    mediaController.d();
                }
                Object tag2 = getTag();
                if (tag2 instanceof C8) {
                    Object obj3 = ((C8) tag2).f21404t.get("shouldAutoPlay");
                    kotlin.jvm.internal.r.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                    if (((Boolean) obj3).booleanValue() && (c0897g8 = this.f21663c) != null) {
                        c0897g8.f22495b = 3;
                    }
                    Object obj4 = ((C8) tag2).f21404t.get("didCompleteQ4");
                    kotlin.jvm.internal.r.e(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                    if (((Boolean) obj4).booleanValue()) {
                        a(8, 0);
                        return;
                    }
                }
                a(0, 0);
            } catch (Exception e10) {
                C0897g8 c0897g89 = this.f21663c;
                if (c0897g89 != null) {
                    c0897g89.f22494a = -1;
                }
                if (c0897g89 != null) {
                    c0897g89.f22495b = -1;
                }
                this.A.onError(c0897g89, 1, 0);
                C1127w5 c1127w5 = C1127w5.f23075a;
                C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            }
        }
    }

    public final void f() {
        Surface surface = this.f21662b;
        if (surface != null) {
            surface.release();
        }
        this.f21662b = null;
        g();
    }

    public final void g() {
        C0897g8 c0897g8;
        I8 i82 = this.f21673m;
        if (i82 != null) {
            i82.removeMessages(1);
        }
        F7 f72 = this.f21681u;
        f72.a();
        if (Build.VERSION.SDK_INT >= 26) {
            f72.f21493f = null;
        }
        f72.f21494g = null;
        Object tag = getTag();
        boolean z10 = tag instanceof C8;
        if (z10) {
            ((C8) tag).f21404t.put("seekPosition", Integer.valueOf(getCurrentPosition()));
        }
        C0897g8 c0897g82 = this.f21663c;
        if (c0897g82 != null) {
            c0897g82.f22494a = 0;
        }
        if (c0897g82 != null) {
            c0897g82.f22495b = 0;
        }
        if (c0897g82 != null) {
            try {
                c0897g82.reset();
            } catch (Exception e10) {
                C1127w5 c1127w5 = C1127w5.f23075a;
                C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            }
        }
        C0897g8 c0897g83 = this.f21663c;
        if (c0897g83 != null) {
            c0897g83.setOnPreparedListener(null);
            c0897g83.setOnVideoSizeChangedListener(null);
            c0897g83.setOnCompletionListener(null);
            c0897g83.setOnErrorListener(null);
            c0897g83.setOnInfoListener(null);
            c0897g83.setOnBufferingUpdateListener(null);
        }
        if (z10) {
            Object obj = ((C8) tag).f21404t.get("placementType");
            kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlin.Byte");
            if (((Byte) obj).byteValue() == 0 && (c0897g8 = this.f21663c) != null) {
                c0897g8.a();
            }
        } else {
            C0897g8 c0897g84 = this.f21663c;
            if (c0897g84 != null) {
                c0897g84.a();
            }
        }
        String TAG = C;
        kotlin.jvm.internal.r.f(TAG, "TAG");
        this.f21663c = null;
    }

    public final F7 getAudioFocusManager$media_release() {
        return this.f21681u;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        if (this.f21664d == 0) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.f21664d = mediaPlayer.getAudioSessionId();
            mediaPlayer.release();
        }
        return this.f21664d;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        if (this.f21663c != null) {
            return this.f21675o;
        }
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        C0897g8 c0897g8 = this.f21663c;
        if (c0897g8 != null && a()) {
            return c0897g8.getCurrentPosition();
        }
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        C0897g8 c0897g8 = this.f21663c;
        if (c0897g8 != null && a()) {
            return c0897g8.getDuration();
        }
        return -1;
    }

    public final int getLastVolume() {
        return this.f21668h;
    }

    public final MediaPlayer.OnVideoSizeChangedListener getMSizeChangedListener() {
        return this.f21682v;
    }

    public final E8 getMediaController() {
        return this.f21674n;
    }

    public final C0897g8 getMediaPlayer() {
        return this.f21663c;
    }

    public final boolean getPauseScheduled() {
        return this.f21680t;
    }

    public final G8 getPlaybackEventListener() {
        return this.f21670j;
    }

    public final H8 getQuartileCompletedListener() {
        return this.f21669i;
    }

    public final int getState() {
        C0897g8 c0897g8 = this.f21663c;
        if (c0897g8 != null) {
            return c0897g8.f22494a;
        }
        return 0;
    }

    public final int getVideoVolume() {
        if (isPlaying()) {
            return this.f21667g;
        }
        return -1;
    }

    public final int getVolume() {
        if (a()) {
            return this.f21667g;
        }
        return -1;
    }

    public final void h() {
        C0897g8 c0897g8 = this.f21663c;
        if (c0897g8 != null) {
            this.f21667g = 0;
            c0897g8.setVolume(0.0f, 0.0f);
            Object tag = getTag();
            if (tag instanceof C8) {
                ((C8) tag).f21404t.put("currentMediaVolume", 0);
            }
        }
    }

    public final void i() {
        C0897g8 c0897g8 = this.f21663c;
        if (c0897g8 != null) {
            this.f21667g = 1;
            c0897g8.setVolume(1.0f, 1.0f);
            Object tag = getTag();
            if (tag instanceof C8) {
                ((C8) tag).f21404t.put("currentMediaVolume", 15);
            }
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean isPlaying() {
        C0897g8 c0897g8;
        if (a() && (c0897g8 = this.f21663c) != null && c0897g8.isPlaying()) {
            return true;
        }
        return false;
    }

    public final void j() {
        C0897g8 c0897g8;
        if (a() && (c0897g8 = this.f21663c) != null && c0897g8.isPlaying()) {
            C0897g8 c0897g82 = this.f21663c;
            if (c0897g82 != null) {
                c0897g82.pause();
            }
            C0897g8 c0897g83 = this.f21663c;
            if (c0897g83 != null) {
                c0897g83.seekTo(0);
            }
            this.f21681u.a();
            Object tag = getTag();
            if (tag instanceof C8) {
                C8 c82 = (C8) tag;
                HashMap hashMap = c82.f21404t;
                Boolean bool = Boolean.TRUE;
                hashMap.put("didPause", bool);
                c82.f21404t.put("seekPosition", 0);
                c82.f21404t.put("didCompleteQ4", bool);
            }
            C0897g8 c0897g84 = this.f21663c;
            if (c0897g84 != null) {
                c0897g84.f22494a = 4;
            }
            G8 g82 = this.f21670j;
            if (g82 != null) {
                ((C0807a8) g82).a((byte) 4);
            }
        }
        C0897g8 c0897g85 = this.f21663c;
        if (c0897g85 != null) {
            c0897g85.f22495b = 4;
        }
    }

    public final void k() {
        if (this.f21663c != null) {
            if (isPlaying()) {
                this.f21681u.c();
            } else {
                i();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
        if (r1 > r6) goto L17;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r6, int r7) {
        /*
            r5 = this;
            int r0 = r5.f21665e     // Catch: java.lang.Exception -> L79
            int r0 = android.view.View.getDefaultSize(r0, r6)     // Catch: java.lang.Exception -> L79
            int r1 = r5.f21666f     // Catch: java.lang.Exception -> L79
            int r1 = android.view.View.getDefaultSize(r1, r7)     // Catch: java.lang.Exception -> L79
            int r2 = r5.f21665e     // Catch: java.lang.Exception -> L79
            if (r2 <= 0) goto L75
            int r2 = r5.f21666f     // Catch: java.lang.Exception -> L79
            if (r2 <= 0) goto L75
            int r0 = android.view.View.MeasureSpec.getMode(r6)     // Catch: java.lang.Exception -> L79
            int r6 = android.view.View.MeasureSpec.getSize(r6)     // Catch: java.lang.Exception -> L79
            int r1 = android.view.View.MeasureSpec.getMode(r7)     // Catch: java.lang.Exception -> L79
            int r7 = android.view.View.MeasureSpec.getSize(r7)     // Catch: java.lang.Exception -> L79
            r2 = 1073741824(0x40000000, float:2.0)
            if (r0 != r2) goto L3b
            if (r1 != r2) goto L3b
            int r0 = r5.f21665e     // Catch: java.lang.Exception -> L79
            int r1 = r0 * r7
            int r2 = r5.f21666f     // Catch: java.lang.Exception -> L79
            int r3 = r6 * r2
            if (r1 >= r3) goto L36
            int r3 = r3 / r0
            goto L73
        L36:
            if (r1 <= r3) goto L59
            int r0 = r1 / r2
            goto L5c
        L3b:
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != r2) goto L4d
            int r0 = r5.f21666f     // Catch: java.lang.Exception -> L79
            int r0 = r0 * r6
            int r2 = r5.f21665e     // Catch: java.lang.Exception -> L79
            int r0 = r0 / r2
            if (r1 != r3) goto L4a
            if (r0 <= r7) goto L4a
            goto L59
        L4a:
            r1 = r0
        L4b:
            r0 = r6
            goto L75
        L4d:
            if (r1 != r2) goto L5e
            int r1 = r5.f21665e     // Catch: java.lang.Exception -> L79
            int r1 = r1 * r7
            int r2 = r5.f21666f     // Catch: java.lang.Exception -> L79
            int r1 = r1 / r2
            if (r0 != r3) goto L5b
            if (r1 <= r6) goto L5b
        L59:
            r1 = r7
            goto L4b
        L5b:
            r0 = r1
        L5c:
            r1 = r7
            goto L75
        L5e:
            int r2 = r5.f21665e     // Catch: java.lang.Exception -> L79
            int r4 = r5.f21666f     // Catch: java.lang.Exception -> L79
            if (r1 != r3) goto L6a
            if (r4 <= r7) goto L6a
            int r1 = r7 * r2
            int r1 = r1 / r4
            goto L6c
        L6a:
            r1 = r2
            r7 = r4
        L6c:
            if (r0 != r3) goto L5b
            if (r1 <= r6) goto L5b
            int r4 = r4 * r6
            int r3 = r4 / r2
        L73:
            r1 = r3
            goto L4b
        L75:
            r5.setMeasuredDimension(r0, r1)     // Catch: java.lang.Exception -> L79
            goto L80
        L79:
            java.lang.String r6 = com.inmobi.media.L8.C
            java.lang.String r7 = "TAG"
            kotlin.jvm.internal.r.f(r6, r7)
        L80:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.L8.onMeasure(int, int):void");
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final void pause() {
        C0897g8 c0897g8;
        if (a() && (c0897g8 = this.f21663c) != null && c0897g8.isPlaying()) {
            C0897g8 c0897g82 = this.f21663c;
            if (c0897g82 != null) {
                c0897g82.pause();
            }
            C0897g8 c0897g83 = this.f21663c;
            if (c0897g83 != null) {
                c0897g83.f22494a = 4;
            }
            this.f21681u.a();
            Object tag = getTag();
            if (tag instanceof C8) {
                C8 c82 = (C8) tag;
                c82.f21404t.put("didPause", Boolean.TRUE);
                c82.f21404t.put("seekPosition", Integer.valueOf(getCurrentPosition()));
            }
            G8 g82 = this.f21670j;
            if (g82 != null) {
                ((C0807a8) g82).a((byte) 2);
            }
        }
        C0897g8 c0897g84 = this.f21663c;
        if (c0897g84 != null) {
            c0897g84.f22495b = 4;
        }
        this.f21680t = false;
    }

    public final void setIsLockScreen(boolean z10) {
        this.f21672l = z10;
    }

    public final void setLastVolume(int i10) {
        this.f21668h = i10;
    }

    public final void setMSizeChangedListener(MediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener) {
        kotlin.jvm.internal.r.g(onVideoSizeChangedListener, "<set-?>");
        this.f21682v = onVideoSizeChangedListener;
    }

    public final void setMediaController(E8 e82) {
        E8 mediaController;
        if (e82 != null) {
            this.f21674n = e82;
            if (this.f21663c != null && (mediaController = getMediaController()) != null) {
                mediaController.setMediaPlayer(this);
                mediaController.setEnabled(a());
                mediaController.d();
            }
        }
    }

    public final void setMediaErrorListener(F8 f82) {
        this.f21671k = f82;
    }

    public final void setPlaybackEventListener(G8 g82) {
        this.f21670j = g82;
    }

    public final void setQuartileCompletedListener(H8 h82) {
        this.f21669i = h82;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.MediaController.MediaPlayerControl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void start() {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.L8.start():void");
    }

    public final void b() {
        try {
            if (this.f21661a != null) {
                Kb.a(new Runnable() { // from class: af.y0
                    @Override // java.lang.Runnable
                    public final void run() {
                        L8.a(L8.this);
                    }
                });
            }
        } catch (Exception unused) {
            String TAG = C;
            kotlin.jvm.internal.r.f(TAG, "TAG");
        }
    }

    public static final void b(L8 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.pause();
    }

    public final void c() {
        if (this.f21663c != null) {
            this.f21681u.a();
            h();
        }
    }

    public static final void a(L8 this$0, MediaPlayer mediaPlayer, int i10) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f21675o = i10;
    }

    public static final boolean a(L8 this$0, MediaPlayer mediaPlayer, int i10, int i11) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        String TAG = C;
        kotlin.jvm.internal.r.f(TAG, "TAG");
        F8 f82 = this$0.f21671k;
        if (f82 != null) {
            C0822b8 c0822b8 = (C0822b8) f82;
            C1087t7 c1087t7 = c0822b8.f22273a.f22388b;
            if (!c1087t7.f22960t && (c1087t7 instanceof A8)) {
                try {
                    ((A8) c1087t7).a(c0822b8.f22274b, i10);
                } catch (Exception e10) {
                    C0852d8 c0852d8 = c0822b8.f22273a;
                    InterfaceC0879f5 interfaceC0879f5 = c0852d8.f22392f;
                    if (interfaceC0879f5 != null) {
                        String str = c0852d8.f22393g;
                        ((C0894g5) interfaceC0879f5).b(str, Ed.a(e10, AbstractC0940j6.a(str, "access$getTAG$p(...)", "SDK encountered unexpected error in handling the onVideoError event; ")));
                    }
                }
            }
        }
        C0897g8 c0897g8 = this$0.f21663c;
        if (c0897g8 != null) {
            c0897g8.f22494a = -1;
        }
        if (c0897g8 != null) {
            c0897g8.f22495b = -1;
        }
        E8 e82 = this$0.f21674n;
        if (e82 != null) {
            e82.c();
        }
        this$0.b();
        return true;
    }

    public static final void a(L8 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        String diskUrl = String.valueOf(this$0.f21661a);
        C0950k1 a10 = Db.a();
        a10.getClass();
        kotlin.jvm.internal.r.g(diskUrl, "diskUrl");
        ArrayList a11 = R1.a(a10, "disk_uri=? ", new String[]{diskUrl}, null, null, "created_ts DESC ", 1, 12);
        C0933j c0933j = a11.isEmpty() ? null : (C0933j) a11.get(0);
        int nextInt = Integer.MAX_VALUE & new Random().nextInt();
        long currentTimeMillis = System.currentTimeMillis();
        long currentTimeMillis2 = System.currentTimeMillis();
        if (c0933j != null) {
            String url = c0933j.f22591b;
            kotlin.jvm.internal.r.g(url, "url");
            long currentTimeMillis3 = System.currentTimeMillis();
            if (url == null) {
                url = "";
            }
            Db.a().a(new C0933j(nextInt, url, null, 0, currentTimeMillis, currentTimeMillis2, currentTimeMillis3, 0L));
        }
    }

    public final boolean a() {
        C0897g8 c0897g8 = this.f21663c;
        if (c0897g8 != null) {
            int i10 = c0897g8.f22494a;
            return (i10 == -1 || i10 == 0 || i10 == 1) ? false : true;
        }
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final void seekTo(int i10) {
    }

    public final void a(int i10) {
        if (this.f21680t || 4 == getState()) {
            return;
        }
        if (this.f21679s == null) {
            this.f21679s = new Handler(Looper.getMainLooper());
        }
        if (i10 > 0) {
            this.f21680t = true;
            c();
            Handler handler = this.f21679s;
            if (handler != null) {
                handler.postDelayed(new Runnable() { // from class: af.e1
                    @Override // java.lang.Runnable
                    public final void run() {
                        L8.b(L8.this);
                    }
                }, i10 * 1000);
                return;
            }
            return;
        }
        pause();
    }

    public final void a(int i10, int i11) {
        if (this.f21663c != null) {
            ViewParent parent = getParent();
            M8 m82 = parent instanceof M8 ? (M8) parent : null;
            ProgressBar progressBar = m82 != null ? m82.getProgressBar() : null;
            if (progressBar != null) {
                progressBar.setVisibility(i10);
            }
            ViewParent parent2 = getParent();
            M8 m83 = parent2 instanceof M8 ? (M8) parent2 : null;
            ImageView posterImage = m83 != null ? m83.getPosterImage() : null;
            if (posterImage == null) {
                return;
            }
            posterImage.setVisibility(i11);
        }
    }
}
