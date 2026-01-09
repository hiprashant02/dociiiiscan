package zendesk.belvedere;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PermissionManager.java */
/* loaded from: classes5.dex */
public class v {

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f56051b = {"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};

    /* renamed from: a  reason: collision with root package name */
    private c f56052a = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PermissionManager.java */
    /* loaded from: classes5.dex */
    public class a implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f56053a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f56054b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ d f56055c;

        a(Context context, List list, d dVar) {
            this.f56053a = context;
            this.f56054b = list;
            this.f56055c = dVar;
        }

        @Override // zendesk.belvedere.v.c
        public void a(Map<String, Boolean> map) {
            List<s> f10 = v.this.f(this.f56053a, this.f56054b);
            if (v.this.e(this.f56053a)) {
                this.f56055c.a(f10);
            } else {
                this.f56055c.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PermissionManager.java */
    /* loaded from: classes5.dex */
    public class b implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f56057a;

        b(c cVar) {
            this.f56057a = cVar;
        }

        @Override // zendesk.belvedere.v.c
        public void a(Map<String, Boolean> map) {
            this.f56057a.a(map);
            v.this.k(null);
        }
    }

    /* compiled from: PermissionManager.java */
    /* loaded from: classes5.dex */
    public interface c {
        void a(Map<String, Boolean> map);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PermissionManager.java */
    /* loaded from: classes5.dex */
    public interface d {
        void a(List<s> list);

        void b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(Context context) {
        boolean b10;
        if (Build.VERSION.SDK_INT >= 33) {
            b10 = w.c(context, f56051b);
        } else {
            b10 = w.b(context, "android.permission.READ_EXTERNAL_STORAGE");
        }
        if (b10) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<s> f(Context context, List<s> list) {
        ArrayList arrayList = new ArrayList();
        for (s sVar : list) {
            if (sVar.g()) {
                if (TextUtils.isEmpty(sVar.e())) {
                    arrayList.add(sVar);
                } else if (w.b(context, sVar.e())) {
                    arrayList.add(sVar);
                }
            }
        }
        return arrayList;
    }

    private List<String> g(Context context) {
        ArrayList arrayList = new ArrayList();
        if (!e(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                Collections.addAll(arrayList, f56051b);
            } else {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
            }
        }
        return arrayList;
    }

    private List<String> h(List<s> list) {
        ArrayList arrayList = new ArrayList();
        for (s sVar : list) {
            if (!TextUtils.isEmpty(sVar.e()) && sVar.g()) {
                arrayList.add(sVar.e());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(c cVar) {
        this.f56052a = cVar;
    }

    public void d(Fragment fragment, List<String> list, c cVar) {
        k(new b(cVar));
        fragment.requestPermissions((String[]) list.toArray(new String[list.size()]), 9842);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(Fragment fragment, List<s> list, d dVar) {
        Context context = fragment.getContext();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(g(context));
        arrayList.addAll(h(list));
        if (e(context) && arrayList.isEmpty()) {
            dVar.a(f(context, list));
        } else if (!e(context) && arrayList.isEmpty()) {
            dVar.b();
        } else {
            d(fragment, arrayList, new a(context, list, dVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean j(int i10, String[] strArr, int[] iArr) {
        if (i10 != 9842) {
            return false;
        }
        HashMap hashMap = new HashMap();
        int length = strArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = iArr[i11];
            if (i12 == 0) {
                hashMap.put(strArr[i11], Boolean.TRUE);
            } else if (i12 == -1) {
                hashMap.put(strArr[i11], Boolean.FALSE);
            }
        }
        c cVar = this.f56052a;
        if (cVar != null) {
            cVar.a(hashMap);
            return true;
        }
        return true;
    }
}
