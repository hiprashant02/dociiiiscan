package com.iab.omid.library.inmobi.adsession;

import android.view.View;
import com.iab.omid.library.inmobi.internal.c;
import com.iab.omid.library.inmobi.internal.e;
import com.iab.omid.library.inmobi.internal.f;
import com.iab.omid.library.inmobi.internal.i;
import com.iab.omid.library.inmobi.publisher.AdSessionStatePublisher;
import com.iab.omid.library.inmobi.publisher.b;
import com.iab.omid.library.inmobi.utils.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class a extends AdSession {

    /* renamed from: a  reason: collision with root package name */
    private final AdSessionContext f20810a;

    /* renamed from: b  reason: collision with root package name */
    private final AdSessionConfiguration f20811b;

    /* renamed from: c  reason: collision with root package name */
    private final f f20812c;

    /* renamed from: d  reason: collision with root package name */
    private com.iab.omid.library.inmobi.weakreference.a f20813d;

    /* renamed from: e  reason: collision with root package name */
    private AdSessionStatePublisher f20814e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f20815f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f20816g;

    /* renamed from: h  reason: collision with root package name */
    private final String f20817h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f20818i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f20819j;

    /* renamed from: k  reason: collision with root package name */
    private PossibleObstructionListener f20820k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this(adSessionConfiguration, adSessionContext, UUID.randomUUID().toString());
    }

    private void a() {
        if (this.f20818i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    private void b() {
        if (this.f20819j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    @Override // com.iab.omid.library.inmobi.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        if (this.f20816g) {
            return;
        }
        this.f20812c.a(view, friendlyObstructionPurpose, str);
    }

    public View c() {
        return this.f20813d.get();
    }

    public List<e> d() {
        return this.f20812c.a();
    }

    public boolean e() {
        if (this.f20820k != null) {
            return true;
        }
        return false;
    }

    @Override // com.iab.omid.library.inmobi.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (!this.f20816g) {
            g.a(errorType, "Error type is null");
            g.a(str, "Message is null");
            getAdSessionStatePublisher().a(errorType, str);
            return;
        }
        throw new IllegalStateException("AdSession is finished");
    }

    public boolean f() {
        if (this.f20815f && !this.f20816g) {
            return true;
        }
        return false;
    }

    @Override // com.iab.omid.library.inmobi.adsession.AdSession
    public void finish() {
        if (this.f20816g) {
            return;
        }
        this.f20813d.clear();
        removeAllFriendlyObstructions();
        this.f20816g = true;
        getAdSessionStatePublisher().f();
        c.c().b(this);
        getAdSessionStatePublisher().b();
        this.f20814e = null;
        this.f20820k = null;
    }

    public boolean g() {
        return this.f20816g;
    }

    @Override // com.iab.omid.library.inmobi.adsession.AdSession
    public String getAdSessionId() {
        return this.f20817h;
    }

    @Override // com.iab.omid.library.inmobi.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f20814e;
    }

    public boolean h() {
        return this.f20811b.isNativeImpressionOwner();
    }

    public boolean i() {
        return this.f20811b.isNativeMediaEventsOwner();
    }

    public boolean j() {
        return this.f20815f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k() {
        a();
        getAdSessionStatePublisher().g();
        this.f20818i = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l() {
        b();
        getAdSessionStatePublisher().h();
        this.f20819j = true;
    }

    @Override // com.iab.omid.library.inmobi.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f20816g || c() == view) {
            return;
        }
        b(view);
        getAdSessionStatePublisher().a();
        a(view);
    }

    @Override // com.iab.omid.library.inmobi.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f20816g) {
            return;
        }
        this.f20812c.b();
    }

    @Override // com.iab.omid.library.inmobi.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f20816g) {
            return;
        }
        this.f20812c.c(view);
    }

    @Override // com.iab.omid.library.inmobi.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f20820k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.inmobi.adsession.AdSession
    public void start() {
        if (!this.f20815f && this.f20814e != null) {
            this.f20815f = true;
            c.c().c(this);
            this.f20814e.a(i.c().b());
            this.f20814e.a(com.iab.omid.library.inmobi.internal.a.a().b());
            this.f20814e.a(this, this.f20810a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext, String str) {
        this.f20812c = new f();
        this.f20815f = false;
        this.f20816g = false;
        this.f20811b = adSessionConfiguration;
        this.f20810a = adSessionContext;
        this.f20817h = str;
        b(null);
        this.f20814e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new com.iab.omid.library.inmobi.publisher.a(str, adSessionContext.getWebView()) : new b(str, adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f20814e.i();
        c.c().a(this);
        this.f20814e.a(adSessionConfiguration);
    }

    private void a(View view) {
        Collection<a> b10 = c.c().b();
        if (b10 == null || b10.isEmpty()) {
            return;
        }
        for (a aVar : b10) {
            if (aVar != this && aVar.c() == view) {
                aVar.f20813d.clear();
            }
        }
    }

    private void b(View view) {
        this.f20813d = new com.iab.omid.library.inmobi.weakreference.a(view);
    }

    public void a(List<com.iab.omid.library.inmobi.weakreference.a> list) {
        if (e()) {
            ArrayList arrayList = new ArrayList();
            for (com.iab.omid.library.inmobi.weakreference.a aVar : list) {
                View view = aVar.get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f20820k.onPossibleObstructionsDetected(this.f20817h, arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(JSONObject jSONObject) {
        b();
        getAdSessionStatePublisher().a(jSONObject);
        this.f20819j = true;
    }
}
