package com.apm.insight.runtime;

import android.content.Context;
import android.text.TextUtils;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: RuntimeContext.java */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    private static q f9260a;

    /* renamed from: b  reason: collision with root package name */
    private File f9261b;

    /* renamed from: c  reason: collision with root package name */
    private File f9262c;

    /* renamed from: d  reason: collision with root package name */
    private File f9263d;

    /* renamed from: e  reason: collision with root package name */
    private Context f9264e;

    /* renamed from: f  reason: collision with root package name */
    private a f9265f = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RuntimeContext.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private long f9268a;

        /* renamed from: b  reason: collision with root package name */
        private long f9269b;

        /* renamed from: c  reason: collision with root package name */
        private File f9270c;

        /* renamed from: d  reason: collision with root package name */
        private JSONObject f9271d;

        /* synthetic */ a(File file, byte b10) {
            this(file);
        }

        static /* synthetic */ void d(a aVar) {
            aVar.f9270c.delete();
        }

        private a(File file) {
            this.f9271d = null;
            this.f9270c = file;
            String[] split = file.getName().split("-|\\.");
            if (split.length >= 2) {
                this.f9268a = Long.parseLong(split[0]);
                this.f9269b = Long.parseLong(split[1]);
                return;
            }
            String name = file.getName();
            if (TextUtils.isEmpty(name) || name.length() < 13) {
                return;
            }
            String substring = name.substring(0, 13);
            if (TextUtils.isDigitsOnly(substring)) {
                long parseLong = Long.parseLong(substring);
                this.f9268a = parseLong;
                this.f9269b = parseLong;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public JSONObject a() {
            if (this.f9271d == null) {
                try {
                    this.f9271d = new JSONObject(com.apm.insight.l.f.a(this.f9270c.getAbsolutePath(), "\n"));
                } catch (Throwable unused) {
                }
                if (this.f9271d == null) {
                    this.f9271d = new JSONObject();
                }
            }
            return this.f9271d;
        }

        static /* synthetic */ boolean a(a aVar, long j10) {
            long j11 = aVar.f9268a;
            if (j11 <= j10 || j11 - j10 <= 604800000) {
                long j12 = aVar.f9269b;
                if (j12 >= j10 || j10 - j12 <= 604800000) {
                    return aVar.f9270c.lastModified() < j10 && j10 - aVar.f9270c.lastModified() > 604800000;
                }
                return true;
            }
            return true;
        }
    }

    private q(Context context) {
        File c10 = com.apm.insight.l.j.c(context);
        if (!c10.exists() || (!c10.isDirectory() && c10.delete())) {
            c10.mkdirs();
            com.apm.insight.runtime.a.b.a();
        }
        this.f9261b = c10;
        this.f9262c = new File(c10, "did");
        this.f9263d = new File(c10, "device_uuid");
        this.f9264e = context;
    }

    public static q a() {
        if (f9260a == null) {
            f9260a = new q(com.apm.insight.e.g());
        }
        return f9260a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final String b() {
        try {
            return com.apm.insight.l.f.a(this.f9262c.getAbsolutePath(), "\n");
        } catch (Throwable unused) {
            return "0";
        }
    }

    public final String c() {
        try {
            return com.apm.insight.l.f.a(this.f9263d.getAbsolutePath(), "\n");
        } catch (Throwable unused) {
            return null;
        }
    }

    private ArrayList<a> c(final String str) {
        File[] listFiles = this.f9261b.listFiles(new FilenameFilter() { // from class: com.apm.insight.runtime.q.1
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                if (str2.endsWith(str) && Pattern.compile("^\\d{1,13}-\\d{1,13}.*").matcher(str2).matches()) {
                    return true;
                }
                return false;
            }
        });
        ArrayList<a> arrayList = new ArrayList<>();
        if (listFiles == null) {
            return arrayList;
        }
        com.apm.insight.a.a((Object) ("foundRuntimeContextFiles " + listFiles.length));
        a aVar = null;
        for (File file : listFiles) {
            try {
                a aVar2 = new a(file, (byte) 0);
                arrayList.add(aVar2);
                if (this.f9265f == null && ".ctx".equals(str) && (aVar == null || aVar2.f9269b >= aVar.f9269b)) {
                    aVar = aVar2;
                }
            } catch (Throwable th2) {
                com.apm.insight.c.a();
                k.a(th2, "NPTH_CATCH");
            }
        }
        if (this.f9265f == null && aVar != null) {
            this.f9265f = aVar;
        }
        return arrayList;
    }

    public final void b(String str) {
        try {
            com.apm.insight.l.f.a(this.f9263d, str, false);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008b A[Catch: all -> 0x00a6, TryCatch #0 {all -> 0x00a6, blocks: (B:28:0x007d, B:31:0x008b, B:32:0x008f, B:34:0x0095, B:36:0x00a1), top: B:42:0x007d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.util.Map<java.lang.String, java.lang.Object> r11, org.json.JSONArray r12) {
        /*
            r10 = this;
            android.content.Context r0 = r10.f9264e
            com.apm.insight.entity.Header r0 = com.apm.insight.entity.Header.a(r0)
            org.json.JSONObject r6 = r0.a(r11)
            boolean r11 = com.apm.insight.entity.Header.c(r6)
            if (r11 == 0) goto L11
            return
        L11:
            long r8 = java.lang.System.currentTimeMillis()
            com.apm.insight.runtime.q$a r11 = r10.f9265f
            if (r11 != 0) goto L1e
            java.lang.String r11 = ".ctx"
            r10.c(r11)
        L1e:
            com.apm.insight.runtime.q$a r11 = r10.f9265f
            if (r11 != 0) goto L2a
            r1 = r10
            r2 = r8
            r4 = r8
            r7 = r12
            r1.a(r2, r4, r6, r7)
            return
        L2a:
            org.json.JSONObject r0 = com.apm.insight.runtime.q.a.a(r11)
            boolean r1 = com.apm.insight.entity.Header.c(r0)
            r2 = 1
            r3 = 2
            if (r1 != 0) goto L5e
            boolean r1 = com.apm.insight.entity.Header.c(r6)
            if (r1 == 0) goto L3e
            r0 = 0
            goto L5f
        L3e:
            java.lang.String r1 = "update_version_code"
            java.lang.Object r4 = r6.opt(r1)
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.Object r1 = r0.opt(r1)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L5e
            boolean r0 = com.apm.insight.entity.Header.d(r0)
            if (r0 == 0) goto L5e
            r0 = r2
            goto L5f
        L5e:
            r0 = r3
        L5f:
            if (r0 == r2) goto L6c
            if (r0 == r3) goto L64
            goto L7d
        L64:
            r1 = r10
            r2 = r8
            r4 = r8
            r7 = r12
            r1.a(r2, r4, r6, r7)
            goto L7d
        L6c:
            long r2 = com.apm.insight.runtime.q.a.b(r11)
            r1 = r10
            r4 = r8
            r7 = r12
            r1.a(r2, r4, r6, r7)
            java.io.File r11 = com.apm.insight.runtime.q.a.c(r11)
            com.apm.insight.l.f.a(r11)
        L7d:
            java.lang.String r11 = ""
            java.util.ArrayList r11 = r10.c(r11)     // Catch: java.lang.Throwable -> La6
            int r12 = r11.size()     // Catch: java.lang.Throwable -> La6
            r0 = 6
            if (r12 > r0) goto L8b
            return
        L8b:
            java.util.Iterator r11 = r11.iterator()     // Catch: java.lang.Throwable -> La6
        L8f:
            boolean r12 = r11.hasNext()     // Catch: java.lang.Throwable -> La6
            if (r12 == 0) goto La5
            java.lang.Object r12 = r11.next()     // Catch: java.lang.Throwable -> La6
            com.apm.insight.runtime.q$a r12 = (com.apm.insight.runtime.q.a) r12     // Catch: java.lang.Throwable -> La6
            boolean r0 = com.apm.insight.runtime.q.a.a(r12, r8)     // Catch: java.lang.Throwable -> La6
            if (r0 == 0) goto L8f
            com.apm.insight.runtime.q.a.d(r12)     // Catch: java.lang.Throwable -> La6
            goto L8f
        La5:
            return
        La6:
            r11 = move-exception
            com.apm.insight.c.a()
            java.lang.String r12 = "NPTH_CATCH"
            com.apm.insight.runtime.k.a(r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.runtime.q.a(java.util.Map, org.json.JSONArray):void");
    }

    public final JSONArray b(long j10) {
        File file;
        String str;
        Iterator<a> it2 = c(".allData").iterator();
        while (true) {
            if (!it2.hasNext()) {
                file = null;
                break;
            }
            a next = it2.next();
            if (j10 >= next.f9268a && j10 <= next.f9269b) {
                file = next.f9270c;
                break;
            }
        }
        if (file == null) {
            Iterator<a> it3 = c(".allData").iterator();
            a aVar = null;
            while (it3.hasNext()) {
                a next2 = it3.next();
                if (aVar == null || Math.abs(aVar.f9269b - j10) > Math.abs(next2.f9269b - j10)) {
                    aVar = next2;
                }
            }
            file = aVar == null ? null : aVar.f9270c;
        }
        if (file == null) {
            return null;
        }
        try {
            str = com.apm.insight.l.f.a(file.getAbsolutePath(), "\n");
            try {
                return new JSONArray(str);
            } catch (Throwable th2) {
                th = th2;
                com.apm.insight.c.a();
                k.a(new IOException("content :".concat(String.valueOf(str)), th), "NPTH_CATCH");
                return null;
            }
        } catch (Throwable th3) {
            th = th3;
            str = null;
        }
    }

    private void a(long j10, long j11, JSONObject jSONObject, JSONArray jSONArray) {
        File file = this.f9261b;
        File file2 = new File(file, j10 + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + j11 + ".ctx");
        File file3 = this.f9261b;
        File file4 = new File(file3, j10 + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + j11 + ".allData");
        try {
            com.apm.insight.l.f.a(file2, jSONObject);
            com.apm.insight.l.f.a(file4, jSONArray);
            this.f9265f = new a(file2, (byte) 0);
        } catch (IOException e10) {
            com.apm.insight.c.a();
            k.a(e10, "NPTH_CATCH");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(String str) {
        try {
            com.apm.insight.l.f.a(this.f9262c, str, false);
        } catch (Throwable unused) {
        }
    }

    public final JSONObject a(long j10) {
        JSONObject jSONObject;
        File file;
        boolean z10;
        String str;
        Iterator<a> it2 = c(".ctx").iterator();
        while (true) {
            jSONObject = null;
            if (!it2.hasNext()) {
                file = null;
                break;
            }
            a next = it2.next();
            if (j10 >= next.f9268a && j10 <= next.f9269b) {
                file = next.f9270c;
                break;
            }
        }
        if (file == null) {
            Iterator<a> it3 = c(".ctx").iterator();
            a aVar = null;
            while (it3.hasNext()) {
                a next2 = it3.next();
                if (aVar == null || Math.abs(aVar.f9269b - j10) > Math.abs(next2.f9269b - j10)) {
                    aVar = next2;
                }
            }
            file = aVar == null ? null : aVar.f9270c;
            z10 = true;
        } else {
            z10 = false;
        }
        if (file != null) {
            try {
                str = com.apm.insight.l.f.a(file.getAbsolutePath(), "\n");
                try {
                    jSONObject = new JSONObject(str);
                } catch (Throwable th2) {
                    th = th2;
                    com.apm.insight.c.a();
                    k.a(new IOException("content :".concat(String.valueOf(str)), th), "NPTH_CATCH");
                    if (jSONObject != null) {
                        try {
                            jSONObject.put("unauthentic_version", 1);
                        } catch (JSONException e10) {
                            com.apm.insight.c.a();
                            k.a(e10, "NPTH_CATCH");
                        }
                    }
                    return jSONObject;
                }
            } catch (Throwable th3) {
                th = th3;
                str = null;
            }
        }
        if (jSONObject != null && z10) {
            jSONObject.put("unauthentic_version", 1);
        }
        return jSONObject;
    }
}
