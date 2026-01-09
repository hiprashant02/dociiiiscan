package androidx.work;

import android.net.Network;
import android.net.Uri;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class WorkerParameters {

    /* renamed from: a  reason: collision with root package name */
    private UUID f6957a;

    /* renamed from: b  reason: collision with root package name */
    private f f6958b;

    /* renamed from: c  reason: collision with root package name */
    private Set<String> f6959c;

    /* renamed from: d  reason: collision with root package name */
    private a f6960d;

    /* renamed from: e  reason: collision with root package name */
    private int f6961e;

    /* renamed from: f  reason: collision with root package name */
    private Executor f6962f;

    /* renamed from: g  reason: collision with root package name */
    private k2.b f6963g;

    /* renamed from: h  reason: collision with root package name */
    private x f6964h;

    /* renamed from: i  reason: collision with root package name */
    private s f6965i;

    /* renamed from: j  reason: collision with root package name */
    private h f6966j;

    /* renamed from: k  reason: collision with root package name */
    private int f6967k;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public List<String> f6968a = Collections.emptyList();

        /* renamed from: b  reason: collision with root package name */
        public List<Uri> f6969b = Collections.emptyList();

        /* renamed from: c  reason: collision with root package name */
        public Network f6970c;
    }

    public WorkerParameters(UUID uuid, f fVar, Collection<String> collection, a aVar, int i10, int i11, Executor executor, k2.b bVar, x xVar, s sVar, h hVar) {
        this.f6957a = uuid;
        this.f6958b = fVar;
        this.f6959c = new HashSet(collection);
        this.f6960d = aVar;
        this.f6961e = i10;
        this.f6967k = i11;
        this.f6962f = executor;
        this.f6963g = bVar;
        this.f6964h = xVar;
        this.f6965i = sVar;
        this.f6966j = hVar;
    }

    public Executor a() {
        return this.f6962f;
    }

    public h b() {
        return this.f6966j;
    }

    public UUID c() {
        return this.f6957a;
    }

    public f d() {
        return this.f6958b;
    }

    public Network e() {
        return this.f6960d.f6970c;
    }

    public s f() {
        return this.f6965i;
    }

    public int g() {
        return this.f6961e;
    }

    public Set<String> h() {
        return this.f6959c;
    }

    public k2.b i() {
        return this.f6963g;
    }

    public List<String> j() {
        return this.f6960d.f6968a;
    }

    public List<Uri> k() {
        return this.f6960d.f6969b;
    }

    public x l() {
        return this.f6964h;
    }
}
