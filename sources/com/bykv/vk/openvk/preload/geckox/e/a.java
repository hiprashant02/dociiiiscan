package com.bykv.vk.openvk.preload.geckox.e;

import com.bykv.vk.openvk.preload.geckox.e.a.c;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.utils.g;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: ChannelVerLoader.java */
/* loaded from: classes.dex */
final class a {

    /* renamed from: a  reason: collision with root package name */
    private String f10486a;

    /* renamed from: b  reason: collision with root package name */
    private String f10487b;

    /* renamed from: c  reason: collision with root package name */
    private volatile File f10488c;

    /* renamed from: d  reason: collision with root package name */
    private volatile Long f10489d;

    /* renamed from: e  reason: collision with root package name */
    private volatile com.bykv.vk.openvk.preload.geckox.e.a.a f10490e;

    /* renamed from: f  reason: collision with root package name */
    private AtomicBoolean f10491f = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(String str, String str2) {
        this.f10486a = str;
        this.f10487b = str2;
    }

    private synchronized com.bykv.vk.openvk.preload.geckox.e.a.a d(String str) {
        if (this.f10490e != null) {
            return this.f10490e;
        }
        File e10 = e(str);
        if (e10 != null) {
            File file = new File(e10, "res.macv");
            File file2 = new File(e10, "res");
            if (file2.exists() && file2.isDirectory()) {
                this.f10490e = new c(e10);
            } else if (file.exists() && file.isFile()) {
                this.f10490e = new com.bykv.vk.openvk.preload.geckox.e.a.b(e10);
            } else {
                throw new RuntimeException("can not find res, dir:" + e10.getAbsolutePath());
            }
            return this.f10490e;
        }
        throw new FileNotFoundException("channel no exist，channel:".concat(String.valueOf(str)));
    }

    private synchronized File e(String str) {
        if (this.f10488c != null) {
            return this.f10488c;
        } else if (this.f10489d != null && this.f10489d.longValue() == -1) {
            return null;
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f10486a);
            String str2 = File.separator;
            sb2.append(str2);
            sb2.append(str);
            sb2.append(str2);
            sb2.append("select.lock");
            com.bykv.vk.openvk.preload.geckox.f.b a10 = com.bykv.vk.openvk.preload.geckox.f.b.a(sb2.toString());
            if (this.f10489d == null) {
                this.f10489d = g.a(new File(this.f10486a, str));
            }
            if (this.f10489d == null) {
                this.f10489d = -1L;
                a10.a();
                return null;
            }
            String str3 = this.f10486a;
            File file = new File(str3, str2 + str + str2 + this.f10489d + str2 + "using.lock");
            this.f10488c = file.getParentFile();
            com.bykv.vk.openvk.preload.geckox.f.c.a(file.getAbsolutePath());
            File file2 = this.f10488c;
            a10.a();
            return file2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final InputStream a(String str) {
        return d(this.f10487b).a(a(this.f10487b, str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean b(String str) {
        return d(this.f10487b).b(a(this.f10487b, str));
    }

    public final int c(String str) {
        try {
            File file = new File(e(str), "res");
            if (file.exists() && file.isDirectory()) {
                int length = file.listFiles().length;
                if (length > 0) {
                    return length - 1;
                }
                return 0;
            }
            return 0;
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0;
        }
    }

    private static String a(String str, String str2) {
        return str2.substring(str.length() + 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String b() {
        return this.f10487b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Long a() {
        return this.f10489d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c() {
        if (this.f10491f.getAndSet(true)) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f10486a);
        String str = File.separator;
        sb2.append(str);
        sb2.append(this.f10487b);
        sb2.append(str);
        sb2.append("select.lock");
        com.bykv.vk.openvk.preload.geckox.f.b a10 = com.bykv.vk.openvk.preload.geckox.f.b.a(sb2.toString());
        GeckoLogger.d("gecko-file-lock", "channel version loader clean");
        try {
            if (this.f10488c == null) {
                return;
            }
            com.bykv.vk.openvk.preload.geckox.f.c.b(this.f10488c.getAbsolutePath() + str + "using.lock");
            a10.a();
            com.bykv.vk.openvk.preload.geckox.a.c.a(this.f10486a + str + this.f10487b);
        } finally {
            a10.a();
        }
    }
}
