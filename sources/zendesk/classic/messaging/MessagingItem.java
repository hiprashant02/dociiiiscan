package zendesk.classic.messaging;

import java.util.Date;
import java.util.List;
import zendesk.classic.messaging.c;
/* loaded from: classes5.dex */
public abstract class MessagingItem implements hp.k {

    /* renamed from: a  reason: collision with root package name */
    private final Date f56091a;

    /* renamed from: b  reason: collision with root package name */
    private final String f56092b;

    /* loaded from: classes5.dex */
    public static class FileQuery extends Query {

        /* renamed from: d  reason: collision with root package name */
        private final FailureReason f56093d;

        /* loaded from: classes5.dex */
        public enum FailureReason {
            FILE_SIZE_TOO_LARGE,
            FILE_SENDING_DISABLED,
            UNSUPPORTED_FILE_TYPE
        }

        public hp.b d() {
            return null;
        }

        public FailureReason e() {
            return this.f56093d;
        }
    }

    /* loaded from: classes5.dex */
    public static abstract class Query extends MessagingItem {

        /* renamed from: c  reason: collision with root package name */
        private final Status f56094c;

        /* loaded from: classes5.dex */
        public enum Status {
            PENDING,
            DELIVERED,
            FAILED,
            FAILED_NO_RETRY
        }

        public Status c() {
            return this.f56094c;
        }
    }

    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f56095a;

        public String a() {
            return this.f56095a;
        }
    }

    /* loaded from: classes5.dex */
    public static class b extends i {

        /* renamed from: d  reason: collision with root package name */
        private final String f56096d;

        /* renamed from: e  reason: collision with root package name */
        private List<a> f56097e;

        public List<a> d() {
            return this.f56097e;
        }

        public String e() {
            return this.f56096d;
        }
    }

    /* loaded from: classes5.dex */
    public static class c extends i {

        /* renamed from: d  reason: collision with root package name */
        private final List<a> f56098d;

        /* loaded from: classes5.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            private final String f56099a;

            /* renamed from: b  reason: collision with root package name */
            private final String f56100b;

            public String a() {
                return this.f56100b;
            }

            public String b() {
                return this.f56099a;
            }
        }

        public List<a> d() {
            return this.f56098d;
        }
    }

    /* loaded from: classes5.dex */
    public static class d extends i {
        public hp.b d() {
            return null;
        }
    }

    /* loaded from: classes5.dex */
    public static class e extends FileQuery {
    }

    /* loaded from: classes5.dex */
    public static class f extends d {
    }

    /* loaded from: classes5.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        private final String f56101a;

        /* renamed from: b  reason: collision with root package name */
        private final String f56102b;

        public String a() {
            return this.f56102b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            g gVar = (g) obj;
            if (!this.f56101a.equals(gVar.f56101a)) {
                return false;
            }
            return this.f56102b.equals(gVar.f56102b);
        }

        public int hashCode() {
            return (this.f56101a.hashCode() * 31) + this.f56102b.hashCode();
        }
    }

    /* loaded from: classes5.dex */
    public static class h extends MessagingItem {

        /* renamed from: c  reason: collision with root package name */
        private final List<g> f56103c;

        public List<g> c() {
            return this.f56103c;
        }
    }

    /* loaded from: classes5.dex */
    public static abstract class i extends MessagingItem {

        /* renamed from: c  reason: collision with root package name */
        private final hp.a f56104c;

        public i(Date date, String str, hp.a aVar) {
            super(date, str);
            this.f56104c = aVar;
        }

        public hp.a c() {
            return this.f56104c;
        }
    }

    /* loaded from: classes5.dex */
    public static class j extends MessagingItem {

        /* renamed from: c  reason: collision with root package name */
        private final String f56105c;

        public String c() {
            return this.f56105c;
        }
    }

    /* loaded from: classes5.dex */
    public static class k extends Query {

        /* renamed from: d  reason: collision with root package name */
        private final String f56106d;

        public String d() {
            return this.f56106d;
        }
    }

    /* loaded from: classes5.dex */
    public static class l extends i {

        /* renamed from: d  reason: collision with root package name */
        private final String f56107d;

        public String d() {
            return this.f56107d;
        }
    }

    /* loaded from: classes5.dex */
    public static class m extends i {

        /* renamed from: d  reason: collision with root package name */
        private final String f56108d;

        /* renamed from: e  reason: collision with root package name */
        private final List<c.b> f56109e;

        /* renamed from: f  reason: collision with root package name */
        private final boolean f56110f;

        public m(Date date, String str, hp.a aVar, String str2, List<c.b> list, boolean z10) {
            super(date, str, aVar);
            this.f56108d = str2;
            this.f56109e = list;
            this.f56110f = z10;
        }

        public List<c.b> d() {
            return this.f56109e;
        }

        public String e() {
            return this.f56108d;
        }

        public boolean f() {
            return this.f56110f;
        }
    }

    MessagingItem(Date date, String str) {
        this.f56091a = date;
        this.f56092b = str;
    }

    @Override // hp.k
    public Date a() {
        return this.f56091a;
    }

    public String b() {
        return this.f56092b;
    }
}
