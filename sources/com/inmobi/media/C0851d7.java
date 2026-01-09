package com.inmobi.media;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
import com.inmobi.media.C0851d7;
import java.util.concurrent.ScheduledThreadPoolExecutor;
/* renamed from: com.inmobi.media.d7  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0851d7 extends ContentObserver implements R6 {

    /* renamed from: a  reason: collision with root package name */
    public final String f22383a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f22384b;

    /* renamed from: c  reason: collision with root package name */
    public int f22385c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0881f7 f22386d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0851d7(C0881f7 c0881f7, String mJsCallbackNamespace, Context context, Handler handler) {
        super(handler);
        kotlin.jvm.internal.r.g(mJsCallbackNamespace, "mJsCallbackNamespace");
        this.f22386d = c0881f7;
        this.f22383a = mJsCallbackNamespace;
        this.f22384b = context;
        this.f22385c = -1;
    }

    public static final void a(C0851d7 this$0, C0881f7 this$1, boolean z10) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(this$1, "this$1");
        Context context = this$0.f22384b;
        if (context != null) {
            Object systemService = context.getSystemService("audio");
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager != null) {
                try {
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume != this$0.f22385c) {
                        this$0.f22385c = streamVolume;
                        InterfaceC0879f5 interfaceC0879f5 = this$1.f22450b;
                        if (interfaceC0879f5 != null) {
                            ((C0894g5) interfaceC0879f5).a("MraidMediaProcessor", "volume change detected - " + z10);
                        }
                        String str = this$0.f22383a;
                        InterfaceC0879f5 interfaceC0879f52 = this$1.f22450b;
                        if (interfaceC0879f52 != null) {
                            ((C0894g5) interfaceC0879f52).c("MraidMediaProcessor", "fireDeviceVolumeChangeEvent");
                        }
                        Ya ya2 = this$1.f22449a;
                        if (ya2 != null) {
                            ya2.a(str, "fireDeviceVolumeChangeEvent(" + streamVolume + ");");
                        }
                    }
                } catch (Exception e10) {
                    InterfaceC0879f5 interfaceC0879f53 = this$1.f22450b;
                    if (interfaceC0879f53 != null) {
                        ((C0894g5) interfaceC0879f53).a("MraidMediaProcessor", "Unexpected error in volume listener", e10);
                    }
                }
            }
        }
    }

    @Override // com.inmobi.media.R6
    public final void b() {
        Context d10 = Kb.d();
        if (d10 == null) {
            return;
        }
        d10.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    @Override // android.database.ContentObserver
    public final void onChange(final boolean z10) {
        super.onChange(z10);
        final C0881f7 c0881f7 = this.f22386d;
        ((ScheduledThreadPoolExecutor) AbstractC0983m4.f22706b.getValue()).execute(new Runnable() { // from class: af.d5
            @Override // java.lang.Runnable
            public final void run() {
                C0851d7.a(C0851d7.this, c0881f7, z10);
            }
        });
    }

    @Override // com.inmobi.media.R6
    public final void a() {
        Context d10 = Kb.d();
        if (d10 == null) {
            return;
        }
        d10.getContentResolver().unregisterContentObserver(this);
    }
}
