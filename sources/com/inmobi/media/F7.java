package com.inmobi.media;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.inmobi.media.F7;
/* loaded from: classes4.dex */
public final class F7 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f21488a;

    /* renamed from: b  reason: collision with root package name */
    public final L8 f21489b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f21490c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f21491d;

    /* renamed from: e  reason: collision with root package name */
    public final AudioAttributes f21492e;

    /* renamed from: f  reason: collision with root package name */
    public AudioFocusRequest f21493f;

    /* renamed from: g  reason: collision with root package name */
    public AudioManager.OnAudioFocusChangeListener f21494g;

    public F7(Context context, L8 audioFocusListener) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(audioFocusListener, "audioFocusListener");
        this.f21488a = context;
        this.f21489b = audioFocusListener;
        this.f21491d = new Object();
        AudioAttributes build = new AudioAttributes.Builder().setUsage(1).setContentType(2).setLegacyStreamType(3).build();
        kotlin.jvm.internal.r.f(build, "build(...)");
        this.f21492e = build;
    }

    public final void a() {
        synchronized (this.f21491d) {
            Object systemService = this.f21488a.getSystemService("audio");
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager != null) {
                if (Build.VERSION.SDK_INT >= 26) {
                    AudioFocusRequest audioFocusRequest = this.f21493f;
                    if (audioFocusRequest != null) {
                        audioManager.abandonAudioFocusRequest(audioFocusRequest);
                    }
                } else {
                    AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.f21494g;
                    if (onAudioFocusChangeListener != null) {
                        audioManager.abandonAudioFocus(onAudioFocusChangeListener);
                    }
                }
            }
            xj.e0 e0Var = xj.e0.f54843a;
        }
    }

    public final AudioManager.OnAudioFocusChangeListener b() {
        return new AudioManager.OnAudioFocusChangeListener() { // from class: af.a0
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i10) {
                F7.a(F7.this, i10);
            }
        };
    }

    public final void c() {
        AudioManager audioManager;
        int i10;
        AudioFocusRequest.Builder audioAttributes;
        AudioFocusRequest.Builder onAudioFocusChangeListener;
        AudioFocusRequest build;
        synchronized (this.f21491d) {
            Object systemService = this.f21488a.getSystemService("audio");
            if (systemService instanceof AudioManager) {
                audioManager = (AudioManager) systemService;
            } else {
                audioManager = null;
            }
            if (audioManager != null) {
                if (this.f21494g == null) {
                    this.f21494g = b();
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    if (this.f21493f == null) {
                        com.google.android.gms.internal.ads.t.a();
                        audioAttributes = com.google.android.gms.internal.ads.s.a(2).setAudioAttributes(this.f21492e);
                        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener2 = this.f21494g;
                        kotlin.jvm.internal.r.d(onAudioFocusChangeListener2);
                        onAudioFocusChangeListener = audioAttributes.setOnAudioFocusChangeListener(onAudioFocusChangeListener2, new Handler(Looper.getMainLooper()));
                        build = onAudioFocusChangeListener.build();
                        kotlin.jvm.internal.r.f(build, "build(...)");
                        this.f21493f = build;
                    }
                    AudioFocusRequest audioFocusRequest = this.f21493f;
                    kotlin.jvm.internal.r.d(audioFocusRequest);
                    i10 = audioManager.requestAudioFocus(audioFocusRequest);
                } else {
                    i10 = audioManager.requestAudioFocus(this.f21494g, 3, 2);
                }
            } else {
                i10 = 0;
            }
            xj.e0 e0Var = xj.e0.f54843a;
        }
        if (i10 == 1) {
            L8 l82 = this.f21489b;
            l82.i();
            E8 e82 = l82.f21674n;
            if (e82 != null && e82.f21454d != null) {
                e82.f21460j = false;
                e82.f21459i.removeView(e82.f21457g);
                e82.f21459i.removeView(e82.f21456f);
                e82.a();
                return;
            }
            return;
        }
        L8 l83 = this.f21489b;
        l83.h();
        E8 e83 = l83.f21674n;
        if (e83 != null && e83.f21454d != null) {
            e83.f21460j = true;
            e83.f21459i.removeView(e83.f21456f);
            e83.f21459i.removeView(e83.f21457g);
            e83.b();
        }
    }

    public static final void a(F7 this$0, int i10) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        if (i10 == -2) {
            synchronized (this$0.f21491d) {
                this$0.f21490c = true;
                xj.e0 e0Var = xj.e0.f54843a;
            }
            L8 l82 = this$0.f21489b;
            l82.h();
            E8 e82 = l82.f21674n;
            if (e82 == null || e82.f21454d == null) {
                return;
            }
            e82.f21460j = true;
            e82.f21459i.removeView(e82.f21456f);
            e82.f21459i.removeView(e82.f21457g);
            e82.b();
        } else if (i10 == -1) {
            synchronized (this$0.f21491d) {
                this$0.f21490c = false;
                xj.e0 e0Var2 = xj.e0.f54843a;
            }
            L8 l83 = this$0.f21489b;
            l83.h();
            E8 e83 = l83.f21674n;
            if (e83 == null || e83.f21454d == null) {
                return;
            }
            e83.f21460j = true;
            e83.f21459i.removeView(e83.f21456f);
            e83.f21459i.removeView(e83.f21457g);
            e83.b();
        } else if (i10 != 1) {
        } else {
            synchronized (this$0.f21491d) {
                if (this$0.f21490c) {
                    L8 l84 = this$0.f21489b;
                    if (l84.isPlaying()) {
                        l84.i();
                        E8 e84 = l84.f21674n;
                        if (e84 != null && e84.f21454d != null) {
                            e84.f21460j = false;
                            e84.f21459i.removeView(e84.f21457g);
                            e84.f21459i.removeView(e84.f21456f);
                            e84.a();
                        }
                    }
                }
                this$0.f21490c = false;
                xj.e0 e0Var3 = xj.e0.f54843a;
            }
        }
    }
}
