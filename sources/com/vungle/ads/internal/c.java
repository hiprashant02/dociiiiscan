package com.vungle.ads.internal;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.WindowManager;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.TpatError;
import com.vungle.ads.internal.network.f;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.util.y;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
/* compiled from: ClickCoordinateTracker.kt */
/* loaded from: classes5.dex */
public final class c {
    private static final String TAG = "ClickCoordinateTracker";
    private final com.vungle.ads.internal.model.a advertisement;
    private final Context context;
    private final a currentClick;
    public static final b Companion = new b(null);
    private static final String MACRO_REQ_WIDTH = Pattern.quote("{{{req_width}}}");
    private static final String MACRO_REQ_HEIGHT = Pattern.quote("{{{req_height}}}");
    private static final String MACRO_WIDTH = Pattern.quote("{{{width}}}");
    private static final String MACRO_HEIGHT = Pattern.quote("{{{height}}}");
    private static final String MACRO_DOWN_X = Pattern.quote("{{{down_x}}}");
    private static final String MACRO_DOWN_Y = Pattern.quote("{{{down_y}}}");
    private static final String MACRO_UP_X = Pattern.quote("{{{up_x}}}");
    private static final String MACRO_UP_Y = Pattern.quote("{{{up_y}}}");

    /* compiled from: ClickCoordinateTracker.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private C0460c downCoordinate;
        private C0460c upCoordinate;

        public a(C0460c downCoordinate, C0460c upCoordinate) {
            r.g(downCoordinate, "downCoordinate");
            r.g(upCoordinate, "upCoordinate");
            this.downCoordinate = downCoordinate;
            this.upCoordinate = upCoordinate;
        }

        public static /* synthetic */ a copy$default(a aVar, C0460c c0460c, C0460c c0460c2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                c0460c = aVar.downCoordinate;
            }
            if ((i10 & 2) != 0) {
                c0460c2 = aVar.upCoordinate;
            }
            return aVar.copy(c0460c, c0460c2);
        }

        public final C0460c component1() {
            return this.downCoordinate;
        }

        public final C0460c component2() {
            return this.upCoordinate;
        }

        public final a copy(C0460c downCoordinate, C0460c upCoordinate) {
            r.g(downCoordinate, "downCoordinate");
            r.g(upCoordinate, "upCoordinate");
            return new a(downCoordinate, upCoordinate);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (r.b(this.downCoordinate, aVar.downCoordinate) && r.b(this.upCoordinate, aVar.upCoordinate)) {
                return true;
            }
            return false;
        }

        public final C0460c getDownCoordinate() {
            return this.downCoordinate;
        }

        public final C0460c getUpCoordinate() {
            return this.upCoordinate;
        }

        public int hashCode() {
            return (this.downCoordinate.hashCode() * 31) + this.upCoordinate.hashCode();
        }

        public final boolean ready() {
            if (this.downCoordinate.getX() != Integer.MIN_VALUE && this.downCoordinate.getY() != Integer.MIN_VALUE && this.upCoordinate.getX() != Integer.MIN_VALUE && this.upCoordinate.getY() != Integer.MIN_VALUE) {
                return true;
            }
            return false;
        }

        public final void setDownCoordinate(C0460c c0460c) {
            r.g(c0460c, "<set-?>");
            this.downCoordinate = c0460c;
        }

        public final void setUpCoordinate(C0460c c0460c) {
            r.g(c0460c, "<set-?>");
            this.upCoordinate = c0460c;
        }

        public String toString() {
            return "ClickCoordinate(downCoordinate=" + this.downCoordinate + ", upCoordinate=" + this.upCoordinate + ')';
        }
    }

    /* compiled from: ClickCoordinateTracker.kt */
    /* loaded from: classes5.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* compiled from: ClickCoordinateTracker.kt */
    /* renamed from: com.vungle.ads.internal.c$c  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C0460c {

        /* renamed from: x  reason: collision with root package name */
        private final int f40999x;

        /* renamed from: y  reason: collision with root package name */
        private final int f41000y;

        public C0460c(int i10, int i11) {
            this.f40999x = i10;
            this.f41000y = i11;
        }

        public static /* synthetic */ C0460c copy$default(C0460c c0460c, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = c0460c.f40999x;
            }
            if ((i12 & 2) != 0) {
                i11 = c0460c.f41000y;
            }
            return c0460c.copy(i10, i11);
        }

        public final int component1() {
            return this.f40999x;
        }

        public final int component2() {
            return this.f41000y;
        }

        public final C0460c copy(int i10, int i11) {
            return new C0460c(i10, i11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0460c)) {
                return false;
            }
            C0460c c0460c = (C0460c) obj;
            if (this.f40999x == c0460c.f40999x && this.f41000y == c0460c.f41000y) {
                return true;
            }
            return false;
        }

        public final int getX() {
            return this.f40999x;
        }

        public final int getY() {
            return this.f41000y;
        }

        public int hashCode() {
            return (Integer.hashCode(this.f40999x) * 31) + Integer.hashCode(this.f41000y);
        }

        public String toString() {
            return "Coordinate(x=" + this.f40999x + ", y=" + this.f41000y + ')';
        }
    }

    /* compiled from: ClickCoordinateTracker.kt */
    /* loaded from: classes5.dex */
    public static final class d {
        private final Context context;

        /* renamed from: dm  reason: collision with root package name */
        private final DisplayMetrics f41001dm;

        public d(Context context) {
            r.g(context, "context");
            this.context = context;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            this.f41001dm = displayMetrics;
            Object systemService = context.getSystemService("window");
            r.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        }

        public static /* synthetic */ d copy$default(d dVar, Context context, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                context = dVar.context;
            }
            return dVar.copy(context);
        }

        public final Context component1() {
            return this.context;
        }

        public final d copy(Context context) {
            r.g(context, "context");
            return new d(context);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof d) && r.b(this.context, ((d) obj).context)) {
                return true;
            }
            return false;
        }

        public final Context getContext() {
            return this.context;
        }

        public final int getDeviceHeight() {
            return this.f41001dm.heightPixels;
        }

        public final int getDeviceWidth() {
            return this.f41001dm.widthPixels;
        }

        public int hashCode() {
            return this.context.hashCode();
        }

        public String toString() {
            return "DeviceScreenInfo(context=" + this.context + ')';
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class e extends s implements jk.a<com.vungle.ads.internal.network.h> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.network.h, java.lang.Object] */
        @Override // jk.a
        public final com.vungle.ads.internal.network.h invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.network.h.class);
        }
    }

    public c(Context context, com.vungle.ads.internal.model.a advertisement) {
        r.g(context, "context");
        r.g(advertisement, "advertisement");
        this.context = context;
        this.advertisement = advertisement;
        this.currentClick = new a(new C0460c(Integer.MIN_VALUE, Integer.MIN_VALUE), new C0460c(Integer.MIN_VALUE, Integer.MIN_VALUE));
    }

    private final int getDeviceHeight() {
        return new d(this.context).getDeviceHeight();
    }

    private final int getDeviceWidth() {
        return new d(this.context).getDeviceWidth();
    }

    private final int getRequestedHeight() {
        int adHeight = this.advertisement.adHeight();
        if (adHeight == 0) {
            return getDeviceHeight();
        }
        return y.INSTANCE.dpToPixels(this.context, adHeight);
    }

    private final int getRequestedWidth() {
        int adWidth = this.advertisement.adWidth();
        if (adWidth == 0) {
            return getDeviceWidth();
        }
        return y.INSTANCE.dpToPixels(this.context, adWidth);
    }

    private final void sendClickCoordinates() {
        boolean z10;
        xj.j b10;
        List<String> tpatUrls$default = com.vungle.ads.internal.model.a.getTpatUrls$default(this.advertisement, com.vungle.ads.internal.model.a.TPAT_CLICK_COORDINATES_URLS, null, null, 6, null);
        List list = tpatUrls$default;
        if (list != null && !list.isEmpty()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            new TpatError(Sdk$SDKError.Reason.EMPTY_TPAT_ERROR, "Empty urls for tpat: video.clickCoordinates").setLogEntry$vungle_ads_release(this.advertisement.getLogEntry$vungle_ads_release()).logErrorNoReturnValue$vungle_ads_release();
            return;
        }
        int requestedWidth = getRequestedWidth();
        int requestedHeight = getRequestedHeight();
        int requestedWidth2 = getRequestedWidth();
        int requestedHeight2 = getRequestedHeight();
        ServiceLocator.Companion companion = ServiceLocator.Companion;
        b10 = xj.l.b(LazyThreadSafetyMode.SYNCHRONIZED, new e(this.context));
        for (String str : tpatUrls$default) {
            String MACRO_REQ_WIDTH2 = MACRO_REQ_WIDTH;
            r.f(MACRO_REQ_WIDTH2, "MACRO_REQ_WIDTH");
            String c10 = new kotlin.text.h(MACRO_REQ_WIDTH2).c(str, String.valueOf(requestedWidth));
            String MACRO_REQ_HEIGHT2 = MACRO_REQ_HEIGHT;
            r.f(MACRO_REQ_HEIGHT2, "MACRO_REQ_HEIGHT");
            String c11 = new kotlin.text.h(MACRO_REQ_HEIGHT2).c(c10, String.valueOf(requestedHeight));
            String MACRO_WIDTH2 = MACRO_WIDTH;
            r.f(MACRO_WIDTH2, "MACRO_WIDTH");
            String c12 = new kotlin.text.h(MACRO_WIDTH2).c(c11, String.valueOf(requestedWidth2));
            String MACRO_HEIGHT2 = MACRO_HEIGHT;
            r.f(MACRO_HEIGHT2, "MACRO_HEIGHT");
            String c13 = new kotlin.text.h(MACRO_HEIGHT2).c(c12, String.valueOf(requestedHeight2));
            String MACRO_DOWN_X2 = MACRO_DOWN_X;
            r.f(MACRO_DOWN_X2, "MACRO_DOWN_X");
            String c14 = new kotlin.text.h(MACRO_DOWN_X2).c(c13, String.valueOf(this.currentClick.getDownCoordinate().getX()));
            String MACRO_DOWN_Y2 = MACRO_DOWN_Y;
            r.f(MACRO_DOWN_Y2, "MACRO_DOWN_Y");
            String c15 = new kotlin.text.h(MACRO_DOWN_Y2).c(c14, String.valueOf(this.currentClick.getDownCoordinate().getY()));
            String MACRO_UP_X2 = MACRO_UP_X;
            r.f(MACRO_UP_X2, "MACRO_UP_X");
            String c16 = new kotlin.text.h(MACRO_UP_X2).c(c15, String.valueOf(this.currentClick.getUpCoordinate().getX()));
            String MACRO_UP_Y2 = MACRO_UP_Y;
            r.f(MACRO_UP_Y2, "MACRO_UP_Y");
            com.vungle.ads.internal.network.h.sendTpat$default(m26sendClickCoordinates$lambda0(b10), new f.a(new kotlin.text.h(MACRO_UP_Y2).c(c16, String.valueOf(this.currentClick.getUpCoordinate().getY()))).tpatKey(com.vungle.ads.internal.e.COORDINATE).build(), false, 2, null);
        }
    }

    /* renamed from: sendClickCoordinates$lambda-0  reason: not valid java name */
    private static final com.vungle.ads.internal.network.h m26sendClickCoordinates$lambda0(xj.j<com.vungle.ads.internal.network.h> jVar) {
        return jVar.getValue();
    }

    public final a getCurrentClick$vungle_ads_release() {
        return this.currentClick;
    }

    public final void trackCoordinate(MotionEvent event) {
        r.g(event, "event");
        if (!this.advertisement.isClickCoordinatesTrackingEnabled()) {
            return;
        }
        int action = event.getAction();
        if (action != 0) {
            if (action == 1) {
                this.currentClick.setUpCoordinate(new C0460c((int) event.getX(), (int) event.getY()));
                if (this.currentClick.ready()) {
                    sendClickCoordinates();
                    return;
                }
                return;
            }
            return;
        }
        this.currentClick.setDownCoordinate(new C0460c((int) event.getX(), (int) event.getY()));
    }

    public static /* synthetic */ void getCurrentClick$vungle_ads_release$annotations() {
    }
}
