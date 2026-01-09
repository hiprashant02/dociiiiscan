package com.google.ads.mediation.inmobi;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;
import com.google.ads.mediation.inmobi.b;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.ironsource.b9;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: InMobiUnifiedNativeAdMapper.java */
/* loaded from: classes2.dex */
public class q extends UnifiedNativeAdMapper {

    /* renamed from: a  reason: collision with root package name */
    private final o f16375a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f16376b;

    /* renamed from: c  reason: collision with root package name */
    private final MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> f16377c;

    /* renamed from: d  reason: collision with root package name */
    private final x9.c f16378d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InMobiUnifiedNativeAdMapper.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f16379a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ RelativeLayout f16380b;

        a(Context context, RelativeLayout relativeLayout) {
            this.f16379a = context;
            this.f16380b = relativeLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            o oVar = q.this.f16375a;
            Context context = this.f16379a;
            RelativeLayout relativeLayout = this.f16380b;
            View g10 = oVar.g(context, null, relativeLayout, Integer.valueOf(relativeLayout.getWidth()));
            if (g10 == null) {
                return;
            }
            this.f16380b.addView(g10);
            int i10 = g10.getLayoutParams().height;
            if (i10 > 0) {
                q.this.setMediaContentAspectRatio(g10.getLayoutParams().width / i10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InMobiUnifiedNativeAdMapper.java */
    /* loaded from: classes2.dex */
    public class b implements b.InterfaceC0317b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Uri f16382a;

        b(Uri uri) {
            this.f16382a = uri;
        }

        @Override // com.google.ads.mediation.inmobi.b.InterfaceC0317b
        public void a(HashMap<String, Drawable> hashMap) {
            Drawable drawable = hashMap.get("icon_key");
            q.this.setIcon(new n(drawable, this.f16382a, 1.0d));
            ArrayList arrayList = new ArrayList();
            arrayList.add(new n(new ColorDrawable(0), null, 1.0d));
            q.this.setImages(arrayList);
            if (drawable != null && q.this.f16377c != null) {
                q.this.f16378d.f54679d = (MediationNativeAdCallback) q.this.f16377c.onSuccess(q.this);
                return;
            }
            AdError a10 = h.a(109, "InMobi SDK failed to download native ad image assets.");
            Log.w(InMobiMediationAdapter.TAG, a10.toString());
            q.this.f16377c.onFailure(a10);
        }

        @Override // com.google.ads.mediation.inmobi.b.InterfaceC0317b
        public void b() {
            AdError a10 = h.a(109, "InMobi SDK failed to download native ad image assets.");
            Log.w(InMobiMediationAdapter.TAG, a10.toString());
            q.this.f16377c.onFailure(a10);
        }
    }

    public q(o oVar, Boolean bool, MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback, x9.c cVar) {
        this.f16375a = oVar;
        this.f16376b = bool.booleanValue();
        this.f16377c = mediationAdLoadCallback;
        this.f16378d = cVar;
        setOverrideImpressionRecording(true);
    }

    public void d(Context context) {
        boolean booleanValue;
        if (!e.h(this.f16375a)) {
            AdError a10 = h.a(107, "InMobi native ad returned with a missing asset.");
            Log.w(InMobiMediationAdapter.TAG, a10.toString());
            this.f16377c.onFailure(a10);
            return;
        }
        setHeadline(this.f16375a.e());
        setBody(this.f16375a.b());
        setCallToAction(this.f16375a.a());
        try {
            URL url = new URL(this.f16375a.c());
            Uri parse = Uri.parse(url.toURI().toString());
            HashMap hashMap = new HashMap();
            String d10 = this.f16375a.d();
            Bundle bundle = new Bundle();
            bundle.putString("landingURL", d10);
            setExtras(bundle);
            if (!this.f16376b) {
                hashMap.put("icon_key", url);
            } else {
                setIcon(new n(null, parse, 1.0d));
                List<NativeAd.Image> arrayList = new ArrayList<>();
                arrayList.add(new n(new ColorDrawable(0), null, 1.0d));
                setImages(arrayList);
            }
            if (this.f16375a.f() != null) {
                JSONObject f10 = this.f16375a.f();
                try {
                    if (f10.has("rating")) {
                        setStarRating(Double.valueOf(Double.parseDouble(f10.getString("rating"))));
                    }
                    if (f10.has("price")) {
                        setPrice(f10.getString("price"));
                    }
                } catch (JSONException unused) {
                    Log.w(InMobiMediationAdapter.TAG, "InMobi custom native ad content payload could not be parsed. The returned native ad will not have star rating or price values.");
                }
                if (f10.has(b9.h.V)) {
                    setStore("Google Play");
                } else {
                    setStore("Others");
                }
            }
            com.google.ads.mediation.inmobi.a aVar = new com.google.ads.mediation.inmobi.a(context);
            aVar.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            aVar.setGravity(17);
            aVar.post(new a(context, aVar));
            setMediaView(aVar);
            if (this.f16375a.h() == null) {
                booleanValue = false;
            } else {
                booleanValue = this.f16375a.h().booleanValue();
            }
            setHasVideoContent(booleanValue);
            if (!this.f16376b) {
                new com.google.ads.mediation.inmobi.b(new b(parse)).execute(hashMap);
                return;
            }
            MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback = this.f16377c;
            if (mediationAdLoadCallback != null) {
                this.f16378d.f54679d = mediationAdLoadCallback.onSuccess(this);
            }
        } catch (MalformedURLException | URISyntaxException e10) {
            AdError a11 = h.a(108, e10.getLocalizedMessage());
            Log.w(InMobiMediationAdapter.TAG, a11.toString());
            this.f16377c.onFailure(a11);
        }
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public void handleClick(View view) {
        this.f16375a.l();
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public void trackViews(View view, Map<String, View> map, Map<String, View> map2) {
        this.f16375a.m();
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public void untrackView(View view) {
        this.f16375a.k();
    }
}
