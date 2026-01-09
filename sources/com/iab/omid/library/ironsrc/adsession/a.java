package com.iab.omid.library.ironsrc.adsession;

import android.view.View;
import com.iab.omid.library.ironsrc.internal.c;
import com.iab.omid.library.ironsrc.internal.e;
import com.iab.omid.library.ironsrc.internal.f;
import com.iab.omid.library.ironsrc.internal.i;
import com.iab.omid.library.ironsrc.publisher.AdSessionStatePublisher;
import com.iab.omid.library.ironsrc.publisher.b;
import com.iab.omid.library.ironsrc.utils.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class a extends AdSession {

    /* renamed from: a  reason: collision with root package name */
    private final AdSessionContext f20945a;

    /* renamed from: b  reason: collision with root package name */
    private final AdSessionConfiguration f20946b;

    /* renamed from: c  reason: collision with root package name */
    private final f f20947c;

    /* renamed from: d  reason: collision with root package name */
    private com.iab.omid.library.ironsrc.weakreference.a f20948d;

    /* renamed from: e  reason: collision with root package name */
    private AdSessionStatePublisher f20949e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f20950f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f20951g;

    /* renamed from: h  reason: collision with root package name */
    private final String f20952h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f20953i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f20954j;

    /* renamed from: k  reason: collision with root package name */
    private PossibleObstructionListener f20955k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this(adSessionConfiguration, adSessionContext, UUID.randomUUID().toString());
    }

    private void a() {
        if (this.f20953i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    private void b() {
        if (this.f20954j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        if (this.f20951g) {
            return;
        }
        this.f20947c.a(view, friendlyObstructionPurpose, str);
    }

    public View c() {
        return this.f20948d.get();
    }

    public List<e> d() {
        return this.f20947c.a();
    }

    public boolean e() {
        if (this.f20955k != null) {
            return true;
        }
        return false;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (!this.f20951g) {
            g.a(errorType, "Error type is null");
            g.a(str, "Message is null");
            getAdSessionStatePublisher().a(errorType, str);
            return;
        }
        throw new IllegalStateException("AdSession is finished");
    }

    public boolean f() {
        if (this.f20950f && !this.f20951g) {
            return true;
        }
        return false;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void finish() {
        if (this.f20951g) {
            return;
        }
        this.f20948d.clear();
        removeAllFriendlyObstructions();
        this.f20951g = true;
        getAdSessionStatePublisher().f();
        c.c().b(this);
        getAdSessionStatePublisher().b();
        this.f20949e = null;
        this.f20955k = null;
    }

    public boolean g() {
        return this.f20951g;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public String getAdSessionId() {
        return this.f20952h;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f20949e;
    }

    public boolean h() {
        return this.f20946b.isNativeImpressionOwner();
    }

    public boolean i() {
        return this.f20946b.isNativeMediaEventsOwner();
    }

    public boolean j() {
        return this.f20950f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k() {
        a();
        getAdSessionStatePublisher().g();
        this.f20953i = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l() {
        b();
        getAdSessionStatePublisher().h();
        this.f20954j = true;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f20951g || c() == view) {
            return;
        }
        b(view);
        getAdSessionStatePublisher().a();
        a(view);
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f20951g) {
            return;
        }
        this.f20947c.b();
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f20951g) {
            return;
        }
        this.f20947c.c(view);
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f20955k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.ironsrc.adsession.AdSession
    public void start() {
        if (!this.f20950f && this.f20949e != null) {
            this.f20950f = true;
            c.c().c(this);
            this.f20949e.a(i.c().b());
            this.f20949e.a(com.iab.omid.library.ironsrc.internal.a.a().b());
            this.f20949e.a(this, this.f20945a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext, String str) {
        this.f20947c = new f();
        this.f20950f = false;
        this.f20951g = false;
        this.f20946b = adSessionConfiguration;
        this.f20945a = adSessionContext;
        this.f20952h = str;
        b(null);
        this.f20949e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new com.iab.omid.library.ironsrc.publisher.a(str, adSessionContext.getWebView()) : new b(str, adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f20949e.i();
        c.c().a(this);
        this.f20949e.a(adSessionConfiguration);
    }

    private void a(View view) {
        Collection<a> b10 = c.c().b();
        if (b10 == null || b10.isEmpty()) {
            return;
        }
        for (a aVar : b10) {
            if (aVar != this && aVar.c() == view) {
                aVar.f20948d.clear();
            }
        }
    }

    private void b(View view) {
        this.f20948d = new com.iab.omid.library.ironsrc.weakreference.a(view);
    }

    public void a(List<com.iab.omid.library.ironsrc.weakreference.a> list) {
        if (e()) {
            ArrayList arrayList = new ArrayList();
            for (com.iab.omid.library.ironsrc.weakreference.a aVar : list) {
                View view = aVar.get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f20955k.onPossibleObstructionsDetected(this.f20952h, arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(JSONObject jSONObject) {
        b();
        getAdSessionStatePublisher().a(jSONObject);
        this.f20954j = true;
    }
}
