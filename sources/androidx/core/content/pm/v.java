package androidx.core.content.pm;

import android.app.Person;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.core.app.k0;
import androidx.core.graphics.drawable.IconCompat;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: ShortcutInfoCompat.java */
/* loaded from: classes.dex */
public class v {

    /* renamed from: a  reason: collision with root package name */
    Context f4550a;

    /* renamed from: b  reason: collision with root package name */
    String f4551b;

    /* renamed from: c  reason: collision with root package name */
    Intent[] f4552c;

    /* renamed from: d  reason: collision with root package name */
    ComponentName f4553d;

    /* renamed from: e  reason: collision with root package name */
    CharSequence f4554e;

    /* renamed from: f  reason: collision with root package name */
    CharSequence f4555f;

    /* renamed from: g  reason: collision with root package name */
    CharSequence f4556g;

    /* renamed from: h  reason: collision with root package name */
    IconCompat f4557h;

    /* renamed from: i  reason: collision with root package name */
    boolean f4558i;

    /* renamed from: j  reason: collision with root package name */
    k0[] f4559j;

    /* renamed from: k  reason: collision with root package name */
    Set<String> f4560k;

    /* renamed from: l  reason: collision with root package name */
    androidx.core.content.h f4561l;

    /* renamed from: m  reason: collision with root package name */
    boolean f4562m;

    /* renamed from: n  reason: collision with root package name */
    int f4563n;

    /* renamed from: o  reason: collision with root package name */
    PersistableBundle f4564o;

    /* renamed from: p  reason: collision with root package name */
    boolean f4565p = true;

    /* renamed from: q  reason: collision with root package name */
    int f4566q;

    /* compiled from: ShortcutInfoCompat.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final v f4567a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f4568b;

        /* renamed from: c  reason: collision with root package name */
        private Set<String> f4569c;

        /* renamed from: d  reason: collision with root package name */
        private Map<String, Map<String, List<String>>> f4570d;

        /* renamed from: e  reason: collision with root package name */
        private Uri f4571e;

        public a(Context context, String str) {
            v vVar = new v();
            this.f4567a = vVar;
            vVar.f4550a = context;
            vVar.f4551b = str;
        }

        public v a() {
            String[] strArr;
            if (!TextUtils.isEmpty(this.f4567a.f4554e)) {
                v vVar = this.f4567a;
                Intent[] intentArr = vVar.f4552c;
                if (intentArr != null && intentArr.length != 0) {
                    if (this.f4568b) {
                        if (vVar.f4561l == null) {
                            vVar.f4561l = new androidx.core.content.h(vVar.f4551b);
                        }
                        this.f4567a.f4562m = true;
                    }
                    if (this.f4569c != null) {
                        v vVar2 = this.f4567a;
                        if (vVar2.f4560k == null) {
                            vVar2.f4560k = new HashSet();
                        }
                        this.f4567a.f4560k.addAll(this.f4569c);
                    }
                    if (this.f4570d != null) {
                        v vVar3 = this.f4567a;
                        if (vVar3.f4564o == null) {
                            vVar3.f4564o = new PersistableBundle();
                        }
                        for (String str : this.f4570d.keySet()) {
                            Map<String, List<String>> map = this.f4570d.get(str);
                            this.f4567a.f4564o.putStringArray(str, (String[]) map.keySet().toArray(new String[0]));
                            for (String str2 : map.keySet()) {
                                List<String> list = map.get(str2);
                                PersistableBundle persistableBundle = this.f4567a.f4564o;
                                String str3 = str + "/" + str2;
                                if (list == null) {
                                    strArr = new String[0];
                                } else {
                                    strArr = (String[]) list.toArray(new String[0]);
                                }
                                persistableBundle.putStringArray(str3, strArr);
                            }
                        }
                    }
                    if (this.f4571e != null) {
                        v vVar4 = this.f4567a;
                        if (vVar4.f4564o == null) {
                            vVar4.f4564o = new PersistableBundle();
                        }
                        this.f4567a.f4564o.putString("extraSliceUri", androidx.core.net.b.a(this.f4571e));
                    }
                    return this.f4567a;
                }
                throw new IllegalArgumentException("Shortcut must have an intent");
            }
            throw new IllegalArgumentException("Shortcut must have a non-empty label");
        }

        public a b(IconCompat iconCompat) {
            this.f4567a.f4557h = iconCompat;
            return this;
        }

        public a c(Intent intent) {
            return d(new Intent[]{intent});
        }

        public a d(Intent[] intentArr) {
            this.f4567a.f4552c = intentArr;
            return this;
        }

        public a e(CharSequence charSequence) {
            this.f4567a.f4554e = charSequence;
            return this;
        }
    }

    v() {
    }

    private PersistableBundle b() {
        if (this.f4564o == null) {
            this.f4564o = new PersistableBundle();
        }
        k0[] k0VarArr = this.f4559j;
        if (k0VarArr != null && k0VarArr.length > 0) {
            this.f4564o.putInt("extraPersonCount", k0VarArr.length);
            int i10 = 0;
            while (i10 < this.f4559j.length) {
                PersistableBundle persistableBundle = this.f4564o;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("extraPerson_");
                int i11 = i10 + 1;
                sb2.append(i11);
                persistableBundle.putPersistableBundle(sb2.toString(), this.f4559j[i10].i());
                i10 = i11;
            }
        }
        androidx.core.content.h hVar = this.f4561l;
        if (hVar != null) {
            this.f4564o.putString("extraLocusId", hVar.a());
        }
        this.f4564o.putBoolean("extraLongLived", this.f4562m);
        return this.f4564o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Intent a(Intent intent) {
        Intent[] intentArr = this.f4552c;
        intent.putExtra("android.intent.extra.shortcut.INTENT", intentArr[intentArr.length - 1]).putExtra("android.intent.extra.shortcut.NAME", this.f4554e.toString());
        if (this.f4557h != null) {
            Drawable drawable = null;
            if (this.f4558i) {
                PackageManager packageManager = this.f4550a.getPackageManager();
                ComponentName componentName = this.f4553d;
                if (componentName != null) {
                    try {
                        drawable = packageManager.getActivityIcon(componentName);
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                if (drawable == null) {
                    drawable = this.f4550a.getApplicationInfo().loadIcon(packageManager);
                }
            }
            this.f4557h.a(intent, drawable, this.f4550a);
        }
        return intent;
    }

    public boolean c(int i10) {
        if ((i10 & this.f4566q) != 0) {
            return true;
        }
        return false;
    }

    public ShortcutInfo d() {
        ShortcutInfo.Builder shortLabel;
        ShortcutInfo.Builder intents;
        ShortcutInfo build;
        m.a();
        shortLabel = g.a(this.f4550a, this.f4551b).setShortLabel(this.f4554e);
        intents = shortLabel.setIntents(this.f4552c);
        IconCompat iconCompat = this.f4557h;
        if (iconCompat != null) {
            intents.setIcon(iconCompat.u(this.f4550a));
        }
        if (!TextUtils.isEmpty(this.f4555f)) {
            intents.setLongLabel(this.f4555f);
        }
        if (!TextUtils.isEmpty(this.f4556g)) {
            intents.setDisabledMessage(this.f4556g);
        }
        ComponentName componentName = this.f4553d;
        if (componentName != null) {
            intents.setActivity(componentName);
        }
        Set<String> set = this.f4560k;
        if (set != null) {
            intents.setCategories(set);
        }
        intents.setRank(this.f4563n);
        PersistableBundle persistableBundle = this.f4564o;
        if (persistableBundle != null) {
            intents.setExtras(persistableBundle);
        }
        if (Build.VERSION.SDK_INT < 29) {
            intents.setExtras(b());
        } else {
            k0[] k0VarArr = this.f4559j;
            if (k0VarArr != null && k0VarArr.length > 0) {
                int length = k0VarArr.length;
                Person[] personArr = new Person[length];
                for (int i10 = 0; i10 < length; i10++) {
                    personArr[i10] = this.f4559j[i10].h();
                }
                intents.setPersons(personArr);
            }
            androidx.core.content.h hVar = this.f4561l;
            if (hVar != null) {
                intents.setLocusId(hVar.c());
            }
            intents.setLongLived(this.f4562m);
        }
        build = intents.build();
        return build;
    }
}
