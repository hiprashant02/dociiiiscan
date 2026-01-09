package com.iab.omid.library.bytedance2.adsession;

import android.view.View;
import com.iab.omid.library.bytedance2.internal.c;
import com.iab.omid.library.bytedance2.internal.e;
import com.iab.omid.library.bytedance2.internal.f;
import com.iab.omid.library.bytedance2.internal.i;
import com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher;
import com.iab.omid.library.bytedance2.publisher.b;
import com.iab.omid.library.bytedance2.utils.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class a extends AdSession {

    /* renamed from: a  reason: collision with root package name */
    private final AdSessionContext f20681a;

    /* renamed from: b  reason: collision with root package name */
    private final AdSessionConfiguration f20682b;

    /* renamed from: c  reason: collision with root package name */
    private final f f20683c;

    /* renamed from: d  reason: collision with root package name */
    private com.iab.omid.library.bytedance2.weakreference.a f20684d;

    /* renamed from: e  reason: collision with root package name */
    private AdSessionStatePublisher f20685e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f20686f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f20687g;

    /* renamed from: h  reason: collision with root package name */
    private final String f20688h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f20689i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f20690j;

    /* renamed from: k  reason: collision with root package name */
    private PossibleObstructionListener f20691k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this(adSessionConfiguration, adSessionContext, UUID.randomUUID().toString());
    }

    private void a() {
        if (this.f20689i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    private void b() {
        if (this.f20690j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        if (this.f20687g) {
            return;
        }
        this.f20683c.a(view, friendlyObstructionPurpose, str);
    }

    public View c() {
        return this.f20684d.get();
    }

    public List<e> d() {
        return this.f20683c.a();
    }

    public boolean e() {
        if (this.f20691k != null) {
            return true;
        }
        return false;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (!this.f20687g) {
            g.a(errorType, "Error type is null");
            g.a(str, "Message is null");
            getAdSessionStatePublisher().a(errorType, str);
            return;
        }
        throw new IllegalStateException("AdSession is finished");
    }

    public boolean f() {
        if (this.f20686f && !this.f20687g) {
            return true;
        }
        return false;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void finish() {
        if (this.f20687g) {
            return;
        }
        this.f20684d.clear();
        removeAllFriendlyObstructions();
        this.f20687g = true;
        getAdSessionStatePublisher().f();
        c.c().b(this);
        getAdSessionStatePublisher().b();
        this.f20685e = null;
        this.f20691k = null;
    }

    public boolean g() {
        return this.f20687g;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public String getAdSessionId() {
        return this.f20688h;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f20685e;
    }

    public boolean h() {
        return this.f20682b.isNativeImpressionOwner();
    }

    public boolean i() {
        return this.f20682b.isNativeMediaEventsOwner();
    }

    public boolean j() {
        return this.f20686f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k() {
        a();
        getAdSessionStatePublisher().g();
        this.f20689i = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l() {
        b();
        getAdSessionStatePublisher().h();
        this.f20690j = true;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f20687g) {
            return;
        }
        g.a(view, "AdView is null");
        if (c() == view) {
            return;
        }
        b(view);
        getAdSessionStatePublisher().a();
        a(view);
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f20687g) {
            return;
        }
        this.f20683c.b();
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f20687g) {
            return;
        }
        this.f20683c.c(view);
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f20691k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.bytedance2.adsession.AdSession
    public void start() {
        if (this.f20686f) {
            return;
        }
        this.f20686f = true;
        c.c().c(this);
        this.f20685e.a(i.c().b());
        this.f20685e.a(com.iab.omid.library.bytedance2.internal.a.a().b());
        this.f20685e.a(this, this.f20681a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext, String str) {
        this.f20683c = new f();
        this.f20686f = false;
        this.f20687g = false;
        this.f20682b = adSessionConfiguration;
        this.f20681a = adSessionContext;
        this.f20688h = str;
        b(null);
        this.f20685e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new com.iab.omid.library.bytedance2.publisher.a(str, adSessionContext.getWebView()) : new b(str, adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f20685e.i();
        c.c().a(this);
        this.f20685e.a(adSessionConfiguration);
    }

    private void a(View view) {
        Collection<a> b10 = c.c().b();
        if (b10 == null || b10.isEmpty()) {
            return;
        }
        for (a aVar : b10) {
            if (aVar != this && aVar.c() == view) {
                aVar.f20684d.clear();
            }
        }
    }

    private void b(View view) {
        this.f20684d = new com.iab.omid.library.bytedance2.weakreference.a(view);
    }

    public void a(List<com.iab.omid.library.bytedance2.weakreference.a> list) {
        if (e()) {
            ArrayList arrayList = new ArrayList();
            for (com.iab.omid.library.bytedance2.weakreference.a aVar : list) {
                View view = aVar.get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f20691k.onPossibleObstructionsDetected(this.f20688h, arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(JSONObject jSONObject) {
        b();
        getAdSessionStatePublisher().a(jSONObject);
        this.f20690j = true;
    }
}
