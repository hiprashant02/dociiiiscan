package zendesk.classic.messaging.ui;

import java.util.List;
import zendesk.classic.messaging.ConnectionState;
import zendesk.classic.messaging.MessagingItem;
/* compiled from: MessagingState.java */
/* loaded from: classes5.dex */
public class w {

    /* renamed from: a  reason: collision with root package name */
    final List<MessagingItem> f56573a;

    /* renamed from: b  reason: collision with root package name */
    final boolean f56574b;

    /* renamed from: c  reason: collision with root package name */
    final boolean f56575c;

    /* renamed from: d  reason: collision with root package name */
    final c f56576d;

    /* renamed from: e  reason: collision with root package name */
    final ConnectionState f56577e;

    /* renamed from: f  reason: collision with root package name */
    final String f56578f;

    /* renamed from: g  reason: collision with root package name */
    final hp.c f56579g;

    /* renamed from: h  reason: collision with root package name */
    final int f56580h;

    /* compiled from: MessagingState.java */
    /* loaded from: classes5.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private final boolean f56589a;

        /* renamed from: b  reason: collision with root package name */
        private final hp.a f56590b;

        public c(boolean z10) {
            this(z10, null);
        }

        public hp.a a() {
            return this.f56590b;
        }

        public boolean b() {
            return this.f56589a;
        }

        public c(boolean z10, hp.a aVar) {
            this.f56589a = z10;
            this.f56590b = aVar;
        }
    }

    public b a() {
        return new b(this);
    }

    private w(List<MessagingItem> list, boolean z10, boolean z11, c cVar, ConnectionState connectionState, String str, hp.c cVar2, int i10) {
        this.f56573a = list;
        this.f56574b = z10;
        this.f56575c = z11;
        this.f56576d = cVar;
        this.f56577e = connectionState;
        this.f56578f = str;
        this.f56579g = cVar2;
        this.f56580h = i10;
    }

    /* compiled from: MessagingState.java */
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private List<MessagingItem> f56581a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f56582b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f56583c;

        /* renamed from: d  reason: collision with root package name */
        private c f56584d;

        /* renamed from: e  reason: collision with root package name */
        private ConnectionState f56585e;

        /* renamed from: f  reason: collision with root package name */
        private String f56586f;

        /* renamed from: g  reason: collision with root package name */
        private hp.c f56587g;

        /* renamed from: h  reason: collision with root package name */
        private int f56588h;

        public b() {
            this.f56584d = new c(false);
            this.f56585e = ConnectionState.DISCONNECTED;
            this.f56588h = 131073;
        }

        public w a() {
            return new w(bj.a.e(this.f56581a), this.f56582b, this.f56583c, this.f56584d, this.f56585e, this.f56586f, this.f56587g, this.f56588h);
        }

        public b b(hp.c cVar) {
            this.f56587g = cVar;
            return this;
        }

        public b c(String str) {
            this.f56586f = str;
            return this;
        }

        public b d(ConnectionState connectionState) {
            this.f56585e = connectionState;
            return this;
        }

        public b e(boolean z10) {
            this.f56583c = z10;
            return this;
        }

        public b f(int i10) {
            this.f56588h = i10;
            return this;
        }

        public b g(List<MessagingItem> list) {
            this.f56581a = list;
            return this;
        }

        public b h(c cVar) {
            this.f56584d = cVar;
            return this;
        }

        public b(w wVar) {
            this.f56584d = new c(false);
            this.f56585e = ConnectionState.DISCONNECTED;
            this.f56588h = 131073;
            this.f56581a = wVar.f56573a;
            this.f56583c = wVar.f56575c;
            this.f56584d = wVar.f56576d;
            this.f56585e = wVar.f56577e;
            this.f56586f = wVar.f56578f;
            this.f56587g = wVar.f56579g;
            this.f56588h = wVar.f56580h;
        }
    }
}
