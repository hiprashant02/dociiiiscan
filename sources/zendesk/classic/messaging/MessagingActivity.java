package zendesk.classic.messaging;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.snackbar.Snackbar;
import com.squareup.picasso.Picasso;
import com.zendesk.logger.Logger;
import java.util.List;
import zendesk.classic.messaging.Banner;
import zendesk.classic.messaging.d0;
import zendesk.classic.messaging.o;
import zendesk.classic.messaging.ui.InputBox;
import zendesk.classic.messaging.ui.MessagingView;
/* loaded from: classes5.dex */
public class MessagingActivity extends androidx.appcompat.app.d {

    /* renamed from: a  reason: collision with root package name */
    x f56079a;

    /* renamed from: b  reason: collision with root package name */
    zendesk.classic.messaging.ui.q f56080b;

    /* renamed from: c  reason: collision with root package name */
    Picasso f56081c;

    /* renamed from: d  reason: collision with root package name */
    zendesk.classic.messaging.e f56082d;

    /* renamed from: e  reason: collision with root package name */
    zendesk.classic.messaging.ui.u f56083e;

    /* renamed from: f  reason: collision with root package name */
    r f56084f;

    /* renamed from: g  reason: collision with root package name */
    private MessagingView f56085g;

    /* loaded from: classes5.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MessagingActivity.this.finish();
        }
    }

    /* loaded from: classes5.dex */
    class b implements androidx.lifecycle.u<zendesk.classic.messaging.ui.w> {
        b() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: b */
        public void a(zendesk.classic.messaging.ui.w wVar) {
            MessagingView messagingView = MessagingActivity.this.f56085g;
            MessagingActivity messagingActivity = MessagingActivity.this;
            messagingView.Y(wVar, messagingActivity.f56080b, messagingActivity.f56081c, messagingActivity.f56079a, messagingActivity.f56082d);
        }
    }

    /* loaded from: classes5.dex */
    class c implements androidx.lifecycle.u<d0.a.C0777a> {
        c() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: b */
        public void a(d0.a.C0777a c0777a) {
            if (c0777a != null) {
                c0777a.b(MessagingActivity.this);
            }
        }
    }

    /* loaded from: classes5.dex */
    class d implements androidx.lifecycle.u<Banner> {
        d() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: b */
        public void a(Banner banner) {
            if (banner != null && banner.b() == Banner.Position.BOTTOM) {
                Snackbar.o0(MessagingActivity.this.findViewById(R$id.zui_recycler_view), banner.a(), 0).Y();
            }
        }
    }

    /* loaded from: classes5.dex */
    class e implements androidx.lifecycle.u<List<hp.j>> {
        e() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: b */
        public void a(List<hp.j> list) {
            MessagingActivity.this.invalidateOptionsMenu();
        }
    }

    public static o.b M() {
        return new o.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        x xVar = this.f56079a;
        if (xVar != null) {
            xVar.a(this.f56082d.g(i10, i11, intent));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getTheme().applyStyle(R$style.ZendeskActivityDefaultTheme, true);
        o oVar = (o) new kp.b().f(getIntent().getExtras(), o.class);
        if (oVar == null) {
            Logger.e("MessagingActivity", "No configuration found. Please use MessagingActivity.builder()", new Object[0]);
            finish();
            return;
        }
        jp.a q10 = jp.a.q(this);
        n nVar = (n) q10.r("messaging_component");
        if (nVar == null) {
            List<zendesk.classic.messaging.c> c10 = oVar.c();
            if (bj.a.g(c10)) {
                Logger.e("MessagingActivity", "No Engines found in MessagingConfiguration. Please use MessagingActivity.builder()", new Object[0]);
                finish();
                return;
            }
            nVar = zendesk.classic.messaging.b.a().c(getApplicationContext()).a(c10).b(oVar).build();
            nVar.b().n();
            q10.s("messaging_component", nVar);
        }
        zendesk.classic.messaging.a.a().b(nVar).a(this).build().a(this);
        setContentView(R$layout.zui_activity_messaging);
        this.f56085g = (MessagingView) findViewById(R$id.zui_view_messaging);
        Toolbar toolbar = (Toolbar) findViewById(R$id.zui_toolbar);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(new a());
        toolbar.setTitle(oVar.d(getResources()));
        this.f56083e.b((InputBox) findViewById(R$id.zui_input_box));
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        if (this.f56079a == null) {
            return false;
        }
        menu.clear();
        List<hp.j> f10 = this.f56079a.k().f();
        if (bj.a.g(f10)) {
            Logger.b("MessagingActivity", "Menu: no items, hiding...", new Object[0]);
            return false;
        }
        for (hp.j jVar : f10) {
            menu.add(0, jVar.a(), 0, jVar.b());
        }
        Logger.b("MessagingActivity", "Menu: items updated.", new Object[0]);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (!isChangingConfigurations() && this.f56079a != null) {
            Logger.b("MessagingActivity", "onDestroy() called, clearing...", new Object[0]);
            this.f56079a.e();
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        super.onOptionsItemSelected(menuItem);
        this.f56079a.a(this.f56082d.f(menuItem.getItemId()));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStart() {
        super.onStart();
        x xVar = this.f56079a;
        if (xVar != null) {
            xVar.l().i(this, new b());
            this.f56079a.m().i(this, new c());
            this.f56079a.j().i(this, new d());
            this.f56079a.k().i(this, new e());
            this.f56079a.i().i(this, this.f56084f);
        }
    }
}
