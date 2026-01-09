package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.VideoView;
import com.inmobi.media.V6;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
/* loaded from: classes4.dex */
public final class V6 extends VideoView implements MediaPlayer.OnCompletionListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener, Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    public final InterfaceC0879f5 f22011a;

    /* renamed from: b  reason: collision with root package name */
    public T6 f22012b;

    /* renamed from: c  reason: collision with root package name */
    public ViewGroup f22013c;

    /* renamed from: d  reason: collision with root package name */
    public U6 f22014d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f22015e;

    /* renamed from: f  reason: collision with root package name */
    public final WeakReference f22016f;

    /* renamed from: g  reason: collision with root package name */
    public int f22017g;

    /* renamed from: h  reason: collision with root package name */
    public String f22018h;

    /* renamed from: i  reason: collision with root package name */
    public String f22019i;

    /* renamed from: j  reason: collision with root package name */
    public int f22020j;

    /* renamed from: k  reason: collision with root package name */
    public int f22021k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V6(Activity activity, InterfaceC0879f5 interfaceC0879f5) {
        super(activity);
        kotlin.jvm.internal.r.g(activity, "activity");
        this.f22011a = interfaceC0879f5;
        setZOrderOnTop(true);
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT < 28) {
            setDrawingCacheEnabled(true);
        }
        this.f22017g = 100;
        this.f22020j = -1;
        this.f22021k = 0;
        this.f22016f = new WeakReference(activity);
        Kb.a(activity, this);
    }

    public static final void a(V6 this$0, MediaPlayer mediaPlayer, int i10, int i11) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        InterfaceC0879f5 interfaceC0879f5 = this$0.f22011a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("MediaRenderView", ">>> onVideoSizeChanged");
        }
        if (this$0.f22012b == null) {
            T6 t62 = new T6(this$0.getContext());
            this$0.f22012b = t62;
            t62.setAnchorView(this$0);
            this$0.setMediaController(this$0.f22012b);
            this$0.requestLayout();
            this$0.requestFocus();
        }
    }

    public final void b() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        InterfaceC0879f5 interfaceC0879f5 = this.f22011a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("MediaRenderView", "Release the media render view");
        }
        stopPlayback();
        ViewGroup viewGroup4 = this.f22013c;
        if (viewGroup4 != null) {
            ViewParent parent = viewGroup4.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) parent;
            } else {
                viewGroup2 = null;
            }
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.f22013c);
            }
            ViewParent parent2 = getParent();
            if (parent2 instanceof ViewGroup) {
                viewGroup3 = (ViewGroup) parent2;
            } else {
                viewGroup3 = null;
            }
            if (viewGroup3 != null) {
                viewGroup3.removeView(this);
            }
            setBackgroundColor(0);
            this.f22013c = null;
        }
        setMediaController(null);
        this.f22012b = null;
        U6 u62 = this.f22014d;
        if (u62 != null) {
            kotlin.jvm.internal.r.g(this, "mp");
            InterfaceC0879f5 interfaceC0879f52 = ((C0866e7) u62).f22433a.f22450b;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).a("MraidMediaProcessor", ">>> onPlayerCompleted");
            }
            ViewGroup viewContainer = getViewContainer();
            if (viewContainer != null) {
                ViewParent parent3 = viewContainer.getParent();
                if (parent3 instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent3;
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    viewGroup.removeView(viewContainer);
                }
            }
            setViewContainer(null);
        }
    }

    public final int getCurrentAudioVolume() {
        return this.f22017g;
    }

    @Override // android.view.View
    public final String getId() {
        return this.f22018h;
    }

    public final U6 getListener() {
        return this.f22014d;
    }

    public final int getMCurrentPosition() {
        return this.f22021k;
    }

    public final String getPlaybackUrl() {
        return this.f22019i;
    }

    public final int getPreviousPosition() {
        return this.f22020j;
    }

    public final ViewGroup getViewContainer() {
        return this.f22013c;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        activity.getApplication().unregisterActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.r.g(activity, "activity");
        kotlin.jvm.internal.r.g(bundle, "bundle");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        if (this.f22016f.get() != null && kotlin.jvm.internal.r.b(this.f22016f.get(), activity)) {
            this.f22015e = false;
            start();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        Activity activity2 = (Activity) this.f22016f.get();
        if (activity2 != null && kotlin.jvm.internal.r.b(activity2, activity)) {
            this.f22015e = true;
            if (getCurrentPosition() != 0) {
                this.f22021k = getCurrentPosition();
            }
            pause();
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mp) {
        kotlin.jvm.internal.r.g(mp, "mp");
        InterfaceC0879f5 interfaceC0879f5 = this.f22011a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("MediaRenderView", ">>> onCompletion");
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mp, int i10, int i11) {
        kotlin.jvm.internal.r.g(mp, "mp");
        InterfaceC0879f5 interfaceC0879f5 = this.f22011a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).b("MediaRenderView", ">>> onError (" + i10 + ", " + i11 + ')');
        }
        b();
        return false;
    }

    @Override // android.widget.VideoView, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        getHolder().setSizeFromLayout();
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mp) {
        kotlin.jvm.internal.r.g(mp, "mp");
        InterfaceC0879f5 interfaceC0879f5 = this.f22011a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("MediaRenderView", ">>> onPrepared");
        }
        mp.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() { // from class: af.t3
            @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
            public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i10, int i11) {
                V6.a(V6.this, mediaPlayer, i10, i11);
            }
        });
        int i10 = this.f22021k;
        if (i10 < getDuration()) {
            this.f22021k = i10;
            seekTo(i10);
        }
        U6 u62 = this.f22014d;
        if (u62 != null) {
            kotlin.jvm.internal.r.g(this, "mp");
            InterfaceC0879f5 interfaceC0879f52 = ((C0866e7) u62).f22433a.f22450b;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).a("MraidMediaProcessor", ">>> onPlayerPrepared");
            }
        }
        start();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i10) {
        Context d10;
        kotlin.jvm.internal.r.g(view, "view");
        super.onVisibilityChanged(view, i10);
        InterfaceC0879f5 interfaceC0879f5 = this.f22011a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("MediaRenderView", ">>> onVisibilityChanged (" + i10 + ')');
        }
        if (i10 == 0 && (d10 = Kb.d()) != null) {
            setBackground(new BitmapDrawable(d10.getResources(), (Bitmap) null));
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        InterfaceC0879f5 interfaceC0879f5 = this.f22011a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("MediaRenderView", ">>> onWindowVisibilityChanged (" + i10 + ')');
        }
    }

    @Override // android.widget.VideoView, android.widget.MediaController.MediaPlayerControl
    public final void pause() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22011a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("MediaRenderView", "Pause media playback");
        }
        super.pause();
    }

    public final void setCurrentAudioVolume(int i10) {
        this.f22017g = i10;
    }

    public final void setId(String str) {
        this.f22018h = str;
    }

    public final void setListener(U6 u62) {
        this.f22014d = u62;
    }

    public final void setMCurrentPosition(int i10) {
        this.f22021k = i10;
    }

    public final void setPlaybackData(String url) {
        String str;
        kotlin.jvm.internal.r.g(url, "url");
        byte[] bytes = url.getBytes(kotlin.text.e.f48076b);
        kotlin.jvm.internal.r.f(bytes, "this as java.lang.String).getBytes(charset)");
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bytes) {
            if (((byte) (b10 & Byte.MIN_VALUE)) > 0) {
                sb2.append("%");
                char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
                sb2.append(new String(new char[]{cArr[(b10 >> 4) & 15], cArr[(byte) (b10 & 15)]}));
            } else {
                sb2.append((char) b10);
            }
        }
        try {
            String sb3 = sb2.toString();
            kotlin.jvm.internal.r.f(sb3, "toString(...)");
            byte[] bytes2 = sb3.getBytes(kotlin.text.e.f48076b);
            kotlin.jvm.internal.r.f(bytes2, "this as java.lang.String).getBytes(charset)");
            str = new String(bytes2, kotlin.text.e.f48081g);
        } catch (UnsupportedEncodingException unused) {
            str = "";
        }
        this.f22019i = str;
        this.f22018h = "anonymous";
    }

    public final void setPlaybackUrl(String str) {
        this.f22019i = str;
    }

    public final void setPreviousPosition(int i10) {
        this.f22020j = i10;
    }

    public final void setViewContainer(ViewGroup viewGroup) {
        this.f22013c = viewGroup;
    }

    @Override // android.widget.VideoView, android.widget.MediaController.MediaPlayerControl
    public final void start() {
        if (this.f22015e) {
            return;
        }
        InterfaceC0879f5 interfaceC0879f5 = this.f22011a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("MediaRenderView", "Start media playback");
        }
        super.start();
    }

    public final void a() {
        setVideoPath(this.f22019i);
        setOnCompletionListener(this);
        setOnPreparedListener(this);
        setOnErrorListener(this);
        if (this.f22012b == null) {
            T6 t62 = new T6(getContext());
            this.f22012b = t62;
            t62.setAnchorView(this);
            setMediaController(this.f22012b);
        }
    }

    public final void setAudioMuted(boolean z10) {
    }

    public final void setPlayerPrepared(boolean z10) {
    }
}
