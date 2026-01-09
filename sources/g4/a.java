package g4;

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/* loaded from: classes.dex */
public class a implements a4.b {

    /* renamed from: a  reason: collision with root package name */
    private String f42849a = "video_reward_full";

    /* renamed from: b  reason: collision with root package name */
    private String f42850b = "video_brand";

    /* renamed from: c  reason: collision with root package name */
    private String f42851c = "video_splash";

    /* renamed from: d  reason: collision with root package name */
    private String f42852d = "video_default";

    /* renamed from: e  reason: collision with root package name */
    private String f42853e = null;

    /* renamed from: f  reason: collision with root package name */
    private String f42854f = null;

    /* renamed from: g  reason: collision with root package name */
    private String f42855g = null;

    /* renamed from: h  reason: collision with root package name */
    private String f42856h = null;

    /* renamed from: i  reason: collision with root package name */
    private String f42857i = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0545a implements Comparator<File> {
        C0545a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(File file, File file2) {
            int i10 = ((file2.lastModified() - file.lastModified()) > 0L ? 1 : ((file2.lastModified() - file.lastModified()) == 0L ? 0 : -1));
            if (i10 == 0) {
                return 0;
            }
            if (i10 < 0) {
                return -1;
            }
            return 1;
        }
    }

    private Set<String> a() {
        HashSet hashSet = new HashSet();
        for (f4.a aVar : f4.a.f42525e.values()) {
            if (aVar != null && aVar.b() != null) {
                c4.c b10 = aVar.b();
                hashSet.add(e4.b.c(b10.tU(), b10.fzd()).getAbsolutePath());
                hashSet.add(e4.b.d(b10.tU(), b10.fzd()).getAbsolutePath());
            }
        }
        for (h4.b bVar : h4.c.f44165a.values()) {
            if (bVar != null && bVar.e() != null) {
                c4.c e10 = bVar.e();
                hashSet.add(e4.b.c(e10.tU(), e10.fzd()).getAbsolutePath());
                hashSet.add(e4.b.d(e10.tU(), e10.fzd()).getAbsolutePath());
            }
        }
        return hashSet;
    }

    private List<a4.a> b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a4.a(new File(Ry()).listFiles(), d4.a.g()));
        arrayList.add(new a4.a(new File(tU()).listFiles(), d4.a.f()));
        arrayList.add(new a4.a(new File(c()).listFiles(), d4.a.a()));
        arrayList.add(new a4.a(new File(zJ()).listFiles(), d4.a.b()));
        return arrayList;
    }

    private static void d(File[] fileArr, int i10, Set<String> set) {
        if (i10 >= 0 && fileArr != null) {
            try {
                if (fileArr.length > i10) {
                    List asList = Arrays.asList(fileArr);
                    Collections.sort(asList, new C0545a());
                    while (i10 < asList.size()) {
                        File file = (File) asList.get(i10);
                        if (set != null && !set.contains(file.getAbsolutePath())) {
                            ((File) asList.get(i10)).delete();
                        }
                        i10++;
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // a4.b
    public synchronized void LbE() {
        Set<String> set = null;
        for (a4.a aVar : b()) {
            File[] a10 = aVar.a();
            if (a10 != null && a10.length >= aVar.b()) {
                if (set == null) {
                    set = a();
                }
                int b10 = aVar.b() - 2;
                if (b10 < 0) {
                    b10 = 0;
                }
                d(aVar.a(), b10, set);
            }
        }
    }

    @Override // a4.b
    public void Ry(String str) {
        this.f42853e = str;
    }

    public String c() {
        if (this.f42855g == null) {
            this.f42855g = this.f42853e + File.separator + this.f42850b;
            File file = new File(this.f42855g);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f42855g;
    }

    @Override // a4.b
    public String tU() {
        if (this.f42856h == null) {
            this.f42856h = this.f42853e + File.separator + this.f42851c;
            File file = new File(this.f42856h);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f42856h;
    }

    @Override // a4.b
    public String zJ() {
        if (this.f42857i == null) {
            this.f42857i = this.f42853e + File.separator + this.f42852d;
            File file = new File(this.f42857i);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f42857i;
    }

    @Override // a4.b
    public String Ry() {
        if (this.f42854f == null) {
            this.f42854f = this.f42853e + File.separator + this.f42849a;
            File file = new File(this.f42854f);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f42854f;
    }

    @Override // a4.b
    public long tU(c4.c cVar) {
        if (TextUtils.isEmpty(cVar.tU()) || TextUtils.isEmpty(cVar.fzd())) {
            return 0L;
        }
        return e4.b.a(cVar.tU(), cVar.fzd());
    }

    @Override // a4.b
    public boolean Ry(c4.c cVar) {
        if (TextUtils.isEmpty(cVar.tU()) || TextUtils.isEmpty(cVar.fzd())) {
            return false;
        }
        return new File(cVar.tU(), cVar.fzd()).exists();
    }
}
