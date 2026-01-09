package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.C0881f7;
import com.ironsource.b9;
/* renamed from: com.inmobi.media.f7  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0881f7 {

    /* renamed from: a  reason: collision with root package name */
    public final Ya f22449a;

    /* renamed from: b  reason: collision with root package name */
    public final InterfaceC0879f5 f22450b;

    /* renamed from: c  reason: collision with root package name */
    public V6 f22451c;

    /* renamed from: d  reason: collision with root package name */
    public S6 f22452d;

    /* renamed from: e  reason: collision with root package name */
    public S6 f22453e;

    /* renamed from: f  reason: collision with root package name */
    public S6 f22454f;

    public C0881f7(Ya ya2, InterfaceC0879f5 interfaceC0879f5) {
        this.f22449a = ya2;
        this.f22450b = interfaceC0879f5;
    }

    public static final boolean a(View view, MotionEvent motionEvent) {
        return true;
    }

    public static boolean b() {
        AudioManager audioManager;
        Context d10 = Kb.d();
        if (d10 == null) {
            return false;
        }
        Object systemService = d10.getSystemService("audio");
        if (systemService instanceof AudioManager) {
            audioManager = (AudioManager) systemService;
        } else {
            audioManager = null;
        }
        if (audioManager == null || !audioManager.isWiredHeadsetOn()) {
            return false;
        }
        return true;
    }

    public final void a(String url, Activity activity) {
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(activity, "activity");
        InterfaceC0879f5 interfaceC0879f5 = this.f22450b;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("MraidMediaProcessor", "doPlayMedia");
        }
        V6 v62 = new V6(activity, this.f22450b);
        this.f22451c = v62;
        v62.setPlaybackData(url);
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(16908290);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        V6 v63 = this.f22451c;
        if (v63 != null) {
            v63.setLayoutParams(layoutParams);
        }
        W6 w62 = new W6(activity);
        w62.setOnTouchListener(new View.OnTouchListener() { // from class: af.o5
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return C0881f7.a(view, motionEvent);
            }
        });
        w62.setBackgroundColor(-16777216);
        w62.addView(this.f22451c);
        InterfaceC0879f5 interfaceC0879f52 = this.f22450b;
        if (interfaceC0879f52 != null) {
            ((C0894g5) interfaceC0879f52).a("MraidMediaProcessor", "adding media view on top");
        }
        viewGroup.addView(w62, new ViewGroup.LayoutParams(-1, -1));
        V6 v64 = this.f22451c;
        if (v64 != null) {
            v64.setViewContainer(w62);
        }
        V6 v65 = this.f22451c;
        if (v65 != null) {
            v65.requestFocus();
        }
        V6 v66 = this.f22451c;
        if (v66 != null) {
            v66.setOnKeyListener(new View.OnKeyListener() { // from class: af.p5
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
                    return C0881f7.a(C0881f7.this, view, i10, keyEvent);
                }
            });
        }
        V6 v67 = this.f22451c;
        if (v67 != null) {
            v67.setListener(new C0866e7(this));
        }
        V6 v68 = this.f22451c;
        if (v68 != null) {
            v68.a();
        }
    }

    public static final boolean a(C0881f7 this$0, View view, int i10, KeyEvent keyEvent) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        if (4 == i10 && keyEvent.getAction() == 0) {
            V6 v62 = this$0.f22451c;
            if (v62 != null) {
                v62.b();
                return true;
            }
            return true;
        }
        return false;
    }

    public final int a() {
        AdConfig.RenderingConfig renderingConfig;
        InterfaceC0879f5 interfaceC0879f5 = this.f22450b;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("MraidMediaProcessor", b9.i.P);
        }
        Context d10 = Kb.d();
        if (d10 == null) {
            return -1;
        }
        Ya ya2 = this.f22449a;
        if (((ya2 == null || (renderingConfig = ya2.getRenderingConfig()) == null) ? false : renderingConfig.getEnablePubMuteControl()) && Kb.o()) {
            return 0;
        }
        Object systemService = d10.getSystemService("audio");
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager != null) {
            return audioManager.getStreamVolume(3);
        }
        return -1;
    }
}
