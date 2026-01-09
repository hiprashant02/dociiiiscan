package com.inmobi.media;

import android.view.OrientationEventListener;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.ironsource.b9;
import java.util.HashSet;
/* loaded from: classes4.dex */
public final class R4 extends OrientationEventListener {

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ pk.j[] f21924d = {kotlin.jvm.internal.g0.e(new kotlin.jvm.internal.v(R4.class, "currentOrientation", "getCurrentOrientation()Lcom/inmobi/ads/rendering/orientation/Orientation;", 0))};

    /* renamed from: a  reason: collision with root package name */
    public final InMobiAdActivity f21925a;

    /* renamed from: b  reason: collision with root package name */
    public final HashSet f21926b;

    /* renamed from: c  reason: collision with root package name */
    public final Q4 f21927c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R4(InMobiAdActivity activity) {
        super(activity);
        kotlin.jvm.internal.r.g(activity, "activity");
        this.f21925a = activity;
        this.f21926b = new HashSet();
        kotlin.properties.a aVar = kotlin.properties.a.f48074a;
        this.f21927c = new Q4(J9.a(N3.g()), this);
    }

    public final void a(K9 orientationProperties) {
        kotlin.jvm.internal.r.g(orientationProperties, "orientationProperties");
        try {
            if (!orientationProperties.f21620a) {
                String str = orientationProperties.f21621b;
                if (kotlin.jvm.internal.r.b(str, b9.h.C)) {
                    this.f21925a.setRequestedOrientation(6);
                } else if (kotlin.jvm.internal.r.b(str, b9.h.D)) {
                    this.f21925a.setRequestedOrientation(7);
                } else {
                    this.f21925a.setRequestedOrientation(13);
                }
            } else {
                this.f21925a.setRequestedOrientation(13);
            }
        } catch (IllegalStateException unused) {
        }
    }

    public final void b() {
        int i10 = this.f21925a.getResources().getConfiguration().orientation;
        byte g10 = N3.g();
        int i11 = 1;
        if (g10 != 1 && g10 != 2 && (g10 == 3 || g10 == 4)) {
            i11 = 2;
        }
        if (i10 == i11) {
            this.f21927c.setValue(this, f21924d[0], J9.a(N3.g()));
        }
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i10) {
        b();
    }

    public final void a() {
        if (this.f21926b.isEmpty()) {
            disable();
        } else {
            enable();
        }
    }
}
