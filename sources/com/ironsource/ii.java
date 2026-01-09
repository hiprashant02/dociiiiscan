package com.ironsource;

import android.graphics.drawable.Drawable;
import android.webkit.URLUtil;
import java.io.File;
import java.io.InputStream;
import xj.p;
/* loaded from: classes4.dex */
public final class ii implements ji {

    /* renamed from: a  reason: collision with root package name */
    private final u8 f24802a;

    public ii() {
        this(null, 1, null);
    }

    private final Object b(String str) {
        Exception exc;
        File file = new File(str);
        if (!file.exists()) {
            p.a aVar = xj.p.f54856b;
            exc = new Exception("file does not exists");
        } else {
            Drawable createFromPath = Drawable.createFromPath(file.getPath());
            if (createFromPath == null) {
                p.a aVar2 = xj.p.f54856b;
                exc = new Exception("failed to create a drawable");
            } else {
                return xj.p.b(createFromPath);
            }
        }
        return xj.p.b(xj.q.a(exc));
    }

    private final Object c(String str) {
        InputStream a10 = this.f24802a.a(str);
        try {
            Object createFromStream = Drawable.createFromStream(a10, new File(str).getName());
            hk.b.a(a10, null);
            if (createFromStream == null) {
                p.a aVar = xj.p.f54856b;
                createFromStream = xj.q.a(new Exception("failed to create a drawable"));
            }
            return xj.p.b(createFromStream);
        } finally {
        }
    }

    private final boolean d(String str) {
        return URLUtil.isHttpsUrl(str);
    }

    @Override // com.ironsource.ji
    public Object a(String url) {
        kotlin.jvm.internal.r.g(url, "url");
        try {
            if (d(url)) {
                return c(url);
            }
            return b(url);
        } catch (Exception e10) {
            o9.d().a(e10);
            p.a aVar = xj.p.f54856b;
            return xj.p.b(xj.q.a(e10));
        }
    }

    public ii(u8 connectionFactory) {
        kotlin.jvm.internal.r.g(connectionFactory, "connectionFactory");
        this.f24802a = connectionFactory;
    }

    public /* synthetic */ ii(u8 u8Var, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? ia.f24789a : u8Var);
    }
}
