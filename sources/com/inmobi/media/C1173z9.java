package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.AdEvents;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.AdSessionConfiguration;
import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.CreativeType;
import com.iab.omid.library.inmobi.adsession.ErrorType;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.inmobi.adsession.ImpressionType;
import com.iab.omid.library.inmobi.adsession.Owner;
import com.iab.omid.library.inmobi.adsession.media.InteractionType;
import com.iab.omid.library.inmobi.adsession.media.MediaEvents;
import com.iab.omid.library.inmobi.adsession.media.PlayerState;
import com.iab.omid.library.inmobi.adsession.media.VastProperties;
import java.util.Map;
/* renamed from: com.inmobi.media.z9  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1173z9 {

    /* renamed from: a  reason: collision with root package name */
    public final String f23172a;

    /* renamed from: b  reason: collision with root package name */
    public final ImpressionType f23173b;

    /* renamed from: c  reason: collision with root package name */
    public AdSessionContext f23174c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f23175d;

    /* renamed from: e  reason: collision with root package name */
    public byte f23176e;

    /* renamed from: f  reason: collision with root package name */
    public AdSession f23177f;

    /* renamed from: g  reason: collision with root package name */
    public C1149y f23178g;

    public C1173z9(String mAdSessionType, ImpressionType impressionType, AdSessionContext adSessionContext, boolean z10) {
        kotlin.jvm.internal.r.g(mAdSessionType, "mAdSessionType");
        kotlin.jvm.internal.r.g(impressionType, "impressionType");
        this.f23172a = mAdSessionType;
        this.f23173b = impressionType;
        this.f23174c = adSessionContext;
        this.f23175d = z10;
    }

    public static boolean a(byte b10, byte b11) {
        if (b10 == b11) {
            return true;
        }
        C1127w5 c1127w5 = C1127w5.f23075a;
        C0846d2 event = new C0846d2(new Exception("Omid AdSession State Error currentState :: " + ((int) b10) + ", expectedState :: " + ((int) b11)));
        kotlin.jvm.internal.r.g(event, "event");
        C1127w5.f23078d.a(event);
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void a(View view, Map map, View view2) {
        AdSession adSession;
        CreativeType creativeType;
        Owner owner;
        CreativeType creativeType2;
        kotlin.jvm.internal.r.g(view, "trackingView");
        if (this.f23177f == null) {
            boolean z10 = this.f23175d;
            Owner owner2 = Owner.JAVASCRIPT;
            CreativeType creativeType3 = CreativeType.DEFINED_BY_JAVASCRIPT;
            String str = this.f23172a;
            switch (str.hashCode()) {
                case -2139264536:
                    if (str.equals("native_display_ad")) {
                        owner2 = Owner.NATIVE;
                        owner = Owner.NONE;
                        creativeType = CreativeType.NATIVE_DISPLAY;
                        break;
                    }
                    creativeType = creativeType3;
                    owner = null;
                    break;
                case -1329992236:
                    if (str.equals("html_display_ad")) {
                        owner = Owner.NONE;
                        creativeType = CreativeType.HTML_DISPLAY;
                        break;
                    }
                    creativeType = creativeType3;
                    owner = null;
                    break;
                case -1191784049:
                    if (str.equals("native_video_ad")) {
                        owner2 = Owner.NATIVE;
                        creativeType2 = CreativeType.VIDEO;
                        creativeType = creativeType2;
                        owner = owner2;
                        break;
                    }
                    creativeType = creativeType3;
                    owner = null;
                    break;
                case 363190080:
                    if (str.equals("html_audio_ad")) {
                        creativeType2 = CreativeType.AUDIO;
                        creativeType = creativeType2;
                        owner = owner2;
                        break;
                    }
                    creativeType = creativeType3;
                    owner = null;
                    break;
                case 538665083:
                    if (str.equals("html_video_ad")) {
                        creativeType2 = CreativeType.VIDEO;
                        creativeType = creativeType2;
                        owner = owner2;
                        break;
                    }
                    creativeType = creativeType3;
                    owner = null;
                    break;
                default:
                    creativeType = creativeType3;
                    owner = null;
                    break;
            }
            AdSession createAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(creativeType, this.f23173b, owner2, owner, z10), this.f23174c);
            kotlin.jvm.internal.r.f(createAdSession, "createAdSession(...)");
            this.f23177f = createAdSession;
            if (createAdSession != null) {
                this.f23178g = new C1149y(createAdSession, this.f23172a);
                this.f23176e = (byte) 1;
            }
        }
        kotlin.jvm.internal.r.g(view, "view");
        if (a(this.f23176e, (byte) 1) && (adSession = this.f23177f) != null) {
            adSession.registerAdView(view);
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                a((View) entry.getKey(), (FriendlyObstructionPurpose) entry.getValue());
            }
        }
        if (view2 != null && (view2 instanceof ViewGroup)) {
            a(view, map, (ViewGroup) view2);
        }
        if (a(this.f23176e, (byte) 1)) {
            AdSession adSession2 = this.f23177f;
            if (adSession2 != null) {
                adSession2.start();
            }
            this.f23176e = (byte) 2;
        }
        AdSession adSession3 = this.f23177f;
        kotlin.jvm.internal.r.d(adSession3);
        adSession3.getAdSessionId();
    }

    public final void a(int i10, int i11, float f10, VastProperties vastProps) {
        C1149y c1149y;
        AdEvents adEvents;
        AdSession adSession;
        kotlin.jvm.internal.r.g(vastProps, "vastProperties");
        if (a(this.f23176e, (byte) 2)) {
            byte b10 = (byte) i10;
            if (b10 == 17) {
                ErrorType errorType = ErrorType.VIDEO;
                kotlin.jvm.internal.r.g(errorType, "errorType");
                kotlin.jvm.internal.r.g("Unknown Player error", "errorMsg");
                if (a(this.f23176e, (byte) 2) && (adSession = this.f23177f) != null) {
                    adSession.error(errorType, "Unknown Player error");
                }
            } else if (b10 == 0 && (c1149y = this.f23178g) != null && (adEvents = c1149y.f23115a) != null) {
                adEvents.impressionOccurred();
            }
            C1149y c1149y2 = this.f23178g;
            if (c1149y2 != null) {
                kotlin.jvm.internal.r.g(vastProps, "vastProps");
                MediaEvents mediaEvents = c1149y2.f23116b;
                if (mediaEvents == null) {
                    return;
                }
                if (b10 == 7) {
                    mediaEvents.pause();
                } else if (b10 == 5) {
                    AdEvents adEvents2 = c1149y2.f23115a;
                    if (adEvents2 != null) {
                        adEvents2.loaded(vastProps);
                    }
                } else if (b10 == 6) {
                    mediaEvents.start(i11, f10);
                } else if (b10 == 8 || b10 == 16) {
                    mediaEvents.resume();
                } else if (b10 == 15) {
                    mediaEvents.skipped();
                } else if (b10 == 9) {
                    mediaEvents.firstQuartile();
                } else if (b10 == 10) {
                    mediaEvents.midpoint();
                } else if (b10 == 11) {
                    mediaEvents.thirdQuartile();
                } else if (b10 == 12) {
                    mediaEvents.complete();
                } else if (b10 == 13) {
                    mediaEvents.volumeChange(0.0f);
                } else if (b10 == 14) {
                    mediaEvents.volumeChange(f10);
                } else if (b10 == 1) {
                    mediaEvents.playerStateChange(PlayerState.FULLSCREEN);
                } else if (b10 == 2) {
                    mediaEvents.playerStateChange(PlayerState.NORMAL);
                } else if (b10 == 4) {
                    mediaEvents.adUserInteraction(InteractionType.CLICK);
                } else if (b10 == 18) {
                    mediaEvents.adUserInteraction(InteractionType.INVITATION_ACCEPTED);
                }
            }
        }
    }

    public final void a(View childView, FriendlyObstructionPurpose obstructionCode) {
        kotlin.jvm.internal.r.g(childView, "childView");
        kotlin.jvm.internal.r.g(obstructionCode, "obstructionCode");
        byte b10 = this.f23176e;
        if (b10 > 0) {
            AdSession adSession = this.f23177f;
            if (adSession != null) {
                adSession.addFriendlyObstruction(childView, obstructionCode, null);
                return;
            }
            return;
        }
        C1127w5 c1127w5 = C1127w5.f23075a;
        C0846d2 event = new C0846d2(new Exception("Omid AdSession State Error currentState :: " + ((int) b10) + ", expectedState :: 1"));
        kotlin.jvm.internal.r.g(event, "event");
        C1127w5.f23078d.a(event);
    }

    public final void a() {
        AdSession adSession = this.f23177f;
        if (adSession != null) {
            adSession.getAdSessionId();
        }
        if (a(this.f23176e, (byte) 2)) {
            AdSession adSession2 = this.f23177f;
            if (adSession2 != null) {
                adSession2.finish();
            }
            this.f23177f = null;
            this.f23176e = (byte) 3;
        }
    }

    public final void a(View view, Map map, ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (!kotlin.jvm.internal.r.b(childAt, view)) {
                if (map == null || !map.containsKey(childAt)) {
                    kotlin.jvm.internal.r.d(childAt);
                    a(childAt, FriendlyObstructionPurpose.OTHER);
                }
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup2 = (ViewGroup) childAt;
                    if (viewGroup2.getChildCount() > 0) {
                        a(view, map, viewGroup2);
                    }
                }
            }
        }
    }
}
