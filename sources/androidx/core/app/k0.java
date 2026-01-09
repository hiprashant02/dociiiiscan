package androidx.core.app;

import android.app.Person;
import android.graphics.drawable.Icon;
import android.os.PersistableBundle;
import androidx.core.graphics.drawable.IconCompat;
import com.ironsource.b9;
/* compiled from: Person.java */
/* loaded from: classes.dex */
public class k0 {

    /* renamed from: a  reason: collision with root package name */
    CharSequence f4481a;

    /* renamed from: b  reason: collision with root package name */
    IconCompat f4482b;

    /* renamed from: c  reason: collision with root package name */
    String f4483c;

    /* renamed from: d  reason: collision with root package name */
    String f4484d;

    /* renamed from: e  reason: collision with root package name */
    boolean f4485e;

    /* renamed from: f  reason: collision with root package name */
    boolean f4486f;

    /* compiled from: Person.java */
    /* loaded from: classes.dex */
    static class a {
        static k0 a(PersistableBundle persistableBundle) {
            return new c().f(persistableBundle.getString("name")).g(persistableBundle.getString("uri")).e(persistableBundle.getString(b9.h.W)).b(persistableBundle.getBoolean("isBot")).d(persistableBundle.getBoolean("isImportant")).a();
        }

        static PersistableBundle b(k0 k0Var) {
            String str;
            PersistableBundle persistableBundle = new PersistableBundle();
            CharSequence charSequence = k0Var.f4481a;
            if (charSequence != null) {
                str = charSequence.toString();
            } else {
                str = null;
            }
            persistableBundle.putString("name", str);
            persistableBundle.putString("uri", k0Var.f4483c);
            persistableBundle.putString(b9.h.W, k0Var.f4484d);
            persistableBundle.putBoolean("isBot", k0Var.f4485e);
            persistableBundle.putBoolean("isImportant", k0Var.f4486f);
            return persistableBundle;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Person.java */
    /* loaded from: classes.dex */
    public static class b {
        static k0 a(Person person) {
            CharSequence name;
            Icon icon;
            IconCompat iconCompat;
            String uri;
            String key;
            boolean isBot;
            boolean isImportant;
            Icon icon2;
            c cVar = new c();
            name = person.getName();
            c f10 = cVar.f(name);
            icon = person.getIcon();
            if (icon != null) {
                icon2 = person.getIcon();
                iconCompat = IconCompat.c(icon2);
            } else {
                iconCompat = null;
            }
            c c10 = f10.c(iconCompat);
            uri = person.getUri();
            c g10 = c10.g(uri);
            key = person.getKey();
            c e10 = g10.e(key);
            isBot = person.isBot();
            c b10 = e10.b(isBot);
            isImportant = person.isImportant();
            return b10.d(isImportant).a();
        }

        static Person b(k0 k0Var) {
            Person.Builder name;
            Icon icon;
            Person.Builder icon2;
            Person.Builder uri;
            Person.Builder key;
            Person.Builder bot;
            Person.Builder important;
            Person build;
            r0.a();
            name = l0.a().setName(k0Var.c());
            if (k0Var.a() != null) {
                icon = k0Var.a().t();
            } else {
                icon = null;
            }
            icon2 = name.setIcon(icon);
            uri = icon2.setUri(k0Var.d());
            key = uri.setKey(k0Var.b());
            bot = key.setBot(k0Var.e());
            important = bot.setImportant(k0Var.f());
            build = important.build();
            return build;
        }
    }

    /* compiled from: Person.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        CharSequence f4487a;

        /* renamed from: b  reason: collision with root package name */
        IconCompat f4488b;

        /* renamed from: c  reason: collision with root package name */
        String f4489c;

        /* renamed from: d  reason: collision with root package name */
        String f4490d;

        /* renamed from: e  reason: collision with root package name */
        boolean f4491e;

        /* renamed from: f  reason: collision with root package name */
        boolean f4492f;

        public k0 a() {
            return new k0(this);
        }

        public c b(boolean z10) {
            this.f4491e = z10;
            return this;
        }

        public c c(IconCompat iconCompat) {
            this.f4488b = iconCompat;
            return this;
        }

        public c d(boolean z10) {
            this.f4492f = z10;
            return this;
        }

        public c e(String str) {
            this.f4490d = str;
            return this;
        }

        public c f(CharSequence charSequence) {
            this.f4487a = charSequence;
            return this;
        }

        public c g(String str) {
            this.f4489c = str;
            return this;
        }
    }

    k0(c cVar) {
        this.f4481a = cVar.f4487a;
        this.f4482b = cVar.f4488b;
        this.f4483c = cVar.f4489c;
        this.f4484d = cVar.f4490d;
        this.f4485e = cVar.f4491e;
        this.f4486f = cVar.f4492f;
    }

    public IconCompat a() {
        return this.f4482b;
    }

    public String b() {
        return this.f4484d;
    }

    public CharSequence c() {
        return this.f4481a;
    }

    public String d() {
        return this.f4483c;
    }

    public boolean e() {
        return this.f4485e;
    }

    public boolean f() {
        return this.f4486f;
    }

    public String g() {
        String str = this.f4483c;
        if (str != null) {
            return str;
        }
        if (this.f4481a != null) {
            return "name:" + ((Object) this.f4481a);
        }
        return "";
    }

    public Person h() {
        return b.b(this);
    }

    public PersistableBundle i() {
        return a.b(this);
    }
}
