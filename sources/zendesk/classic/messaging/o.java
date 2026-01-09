package zendesk.classic.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import java.util.ArrayList;
import java.util.List;
/* compiled from: MessagingConfiguration.java */
/* loaded from: classes5.dex */
public class o implements kp.a {

    /* renamed from: a  reason: collision with root package name */
    private final List<kp.a> f56211a;

    /* renamed from: b  reason: collision with root package name */
    private final String f56212b;

    /* renamed from: c  reason: collision with root package name */
    private final String f56213c;

    /* renamed from: d  reason: collision with root package name */
    private final int f56214d;

    /* renamed from: e  reason: collision with root package name */
    private final String f56215e;

    /* renamed from: f  reason: collision with root package name */
    private final int f56216f;

    /* renamed from: g  reason: collision with root package name */
    private final int f56217g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f56218h;

    /* renamed from: i  reason: collision with root package name */
    private hp.a f56219i;

    /* compiled from: MessagingConfiguration.java */
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: d  reason: collision with root package name */
        private String f56223d;

        /* renamed from: f  reason: collision with root package name */
        private String f56225f;

        /* renamed from: a  reason: collision with root package name */
        private List<kp.a> f56220a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        private List<c> f56221b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        private int f56222c = R$string.zui_toolbar_title;

        /* renamed from: e  reason: collision with root package name */
        private int f56224e = R$string.zui_default_bot_name;

        /* renamed from: g  reason: collision with root package name */
        private boolean f56226g = false;

        /* renamed from: h  reason: collision with root package name */
        private int f56227h = R$drawable.zui_avatar_bot_default;

        public kp.a h(Context context) {
            return new o(this, EngineListRegistry.INSTANCE.register(this.f56221b));
        }

        public Intent i(Context context, List<kp.a> list) {
            this.f56220a = list;
            kp.a h10 = h(context);
            Intent intent = new Intent(context, MessagingActivity.class);
            kp.b.h().c(intent, h10);
            return intent;
        }

        public void j(Context context, List<kp.a> list) {
            context.startActivity(i(context, list));
        }

        public b k(List<c> list) {
            this.f56221b = list;
            return this;
        }
    }

    private String b(Resources resources) {
        if (bj.g.b(this.f56215e)) {
            return this.f56215e;
        }
        return resources.getString(this.f56216f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public hp.a a(Resources resources) {
        if (this.f56219i == null) {
            this.f56219i = new hp.a(b(resources), "ANSWER_BOT", true, Integer.valueOf(this.f56217g));
        }
        return this.f56219i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<c> c() {
        return EngineListRegistry.INSTANCE.retrieveEngineList(this.f56212b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String d(Resources resources) {
        if (bj.g.b(this.f56213c)) {
            return this.f56213c;
        }
        return resources.getString(this.f56214d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e() {
        return this.f56218h;
    }

    @Override // kp.a
    public List<kp.a> getConfigurations() {
        return kp.b.h().a(this.f56211a, this);
    }

    private o(b bVar, String str) {
        this.f56211a = bVar.f56220a;
        this.f56212b = str;
        this.f56213c = bVar.f56223d;
        this.f56214d = bVar.f56222c;
        this.f56215e = bVar.f56225f;
        this.f56216f = bVar.f56224e;
        this.f56217g = bVar.f56227h;
        this.f56218h = bVar.f56226g;
    }
}
