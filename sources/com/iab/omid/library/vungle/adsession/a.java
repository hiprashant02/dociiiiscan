package com.iab.omid.library.vungle.adsession;

import android.view.View;
import com.iab.omid.library.vungle.internal.c;
import com.iab.omid.library.vungle.internal.e;
import com.iab.omid.library.vungle.internal.f;
import com.iab.omid.library.vungle.internal.i;
import com.iab.omid.library.vungle.publisher.AdSessionStatePublisher;
import com.iab.omid.library.vungle.publisher.b;
import com.iab.omid.library.vungle.utils.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class a extends AdSession {

    /* renamed from: a  reason: collision with root package name */
    private final AdSessionContext f21080a;

    /* renamed from: b  reason: collision with root package name */
    private final AdSessionConfiguration f21081b;

    /* renamed from: c  reason: collision with root package name */
    private final f f21082c;

    /* renamed from: d  reason: collision with root package name */
    private com.iab.omid.library.vungle.weakreference.a f21083d;

    /* renamed from: e  reason: collision with root package name */
    private AdSessionStatePublisher f21084e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f21085f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f21086g;

    /* renamed from: h  reason: collision with root package name */
    private final String f21087h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f21088i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f21089j;

    /* renamed from: k  reason: collision with root package name */
    private PossibleObstructionListener f21090k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this(adSessionConfiguration, adSessionContext, UUID.randomUUID().toString());
    }

    private void a() {
        if (this.f21088i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    private void b() {
        if (this.f21089j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        if (this.f21086g) {
            return;
        }
        this.f21082c.a(view, friendlyObstructionPurpose, str);
    }

    public String c() {
        return this.f21087h;
    }

    public AdSessionStatePublisher d() {
        return this.f21084e;
    }

    public View e() {
        return this.f21083d.get();
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (!this.f21086g) {
            g.a(errorType, "Error type is null");
            g.a(str, "Message is null");
            d().a(errorType, str);
            return;
        }
        throw new IllegalStateException("AdSession is finished");
    }

    public List<e> f() {
        return this.f21082c.a();
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void finish() {
        if (this.f21086g) {
            return;
        }
        this.f21083d.clear();
        removeAllFriendlyObstructions();
        this.f21086g = true;
        d().f();
        c.c().b(this);
        d().b();
        this.f21084e = null;
        this.f21090k = null;
    }

    public boolean g() {
        if (this.f21090k != null) {
            return true;
        }
        return false;
    }

    public boolean h() {
        if (this.f21085f && !this.f21086g) {
            return true;
        }
        return false;
    }

    public boolean i() {
        return this.f21086g;
    }

    public boolean j() {
        return this.f21081b.isNativeImpressionOwner();
    }

    public boolean k() {
        return this.f21081b.isNativeMediaEventsOwner();
    }

    public boolean l() {
        return this.f21085f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m() {
        a();
        d().g();
        this.f21088i = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n() {
        b();
        d().h();
        this.f21089j = true;
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f21086g || e() == view) {
            return;
        }
        b(view);
        d().a();
        a(view);
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f21086g) {
            return;
        }
        this.f21082c.b();
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f21086g) {
            return;
        }
        this.f21082c.c(view);
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener possibleObstructionListener) {
        this.f21090k = possibleObstructionListener;
    }

    @Override // com.iab.omid.library.vungle.adsession.AdSession
    public void start() {
        if (!this.f21085f && this.f21084e != null) {
            this.f21085f = true;
            c.c().c(this);
            this.f21084e.a(i.c().b());
            this.f21084e.a(com.iab.omid.library.vungle.internal.a.a().b());
            this.f21084e.a(this, this.f21080a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext, String str) {
        this.f21082c = new f();
        this.f21085f = false;
        this.f21086g = false;
        this.f21081b = adSessionConfiguration;
        this.f21080a = adSessionContext;
        this.f21087h = str;
        b(null);
        this.f21084e = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new com.iab.omid.library.vungle.publisher.a(str, adSessionContext.getWebView()) : new b(str, adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f21084e.i();
        c.c().a(this);
        this.f21084e.a(adSessionConfiguration);
    }

    private void a(View view) {
        Collection<a> b10 = c.c().b();
        if (b10 == null || b10.isEmpty()) {
            return;
        }
        for (a aVar : b10) {
            if (aVar != this && aVar.e() == view) {
                aVar.f21083d.clear();
            }
        }
    }

    private void b(View view) {
        this.f21083d = new com.iab.omid.library.vungle.weakreference.a(view);
    }

    public void a(List<com.iab.omid.library.vungle.weakreference.a> list) {
        if (g()) {
            ArrayList arrayList = new ArrayList();
            for (com.iab.omid.library.vungle.weakreference.a aVar : list) {
                View view = aVar.get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            this.f21090k.onPossibleObstructionsDetected(this.f21087h, arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(JSONObject jSONObject) {
        b();
        d().a(jSONObject);
        this.f21089j = true;
    }
}
