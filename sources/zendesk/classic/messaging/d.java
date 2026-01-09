package zendesk.classic.messaging;

import android.content.Intent;
import java.io.File;
import java.util.Date;
import java.util.List;
import zendesk.classic.messaging.DialogContent;
import zendesk.classic.messaging.MessagingItem;
import zendesk.classic.messaging.c;
/* compiled from: Event.java */
/* loaded from: classes5.dex */
public abstract class d implements hp.k {

    /* renamed from: a  reason: collision with root package name */
    private final String f56166a;

    /* renamed from: b  reason: collision with root package name */
    private final Date f56167b;

    /* compiled from: Event.java */
    /* loaded from: classes5.dex */
    public static class b extends d {

        /* renamed from: c  reason: collision with root package name */
        private final MessagingItem.a f56168c;

        public b(MessagingItem.a aVar, Date date) {
            super("action_option_clicked", date);
            this.f56168c = aVar;
        }
    }

    /* compiled from: Event.java */
    /* loaded from: classes5.dex */
    public static class c extends d {

        /* renamed from: c  reason: collision with root package name */
        private final int f56169c;

        /* renamed from: d  reason: collision with root package name */
        private final int f56170d;

        /* renamed from: e  reason: collision with root package name */
        private final Intent f56171e;

        public c(int i10, int i11, Intent intent, Date date) {
            super("activity_result_received", date);
            this.f56169c = i10;
            this.f56170d = i11;
            this.f56171e = intent;
        }
    }

    /* compiled from: Event.java */
    /* renamed from: zendesk.classic.messaging.d$d  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0776d extends d {

        /* renamed from: c  reason: collision with root package name */
        private final MessagingItem.c.a f56172c;

        public C0776d(MessagingItem.c.a aVar, Date date) {
            super("article_suggestion_clicked", date);
            this.f56172c = aVar;
        }
    }

    /* compiled from: Event.java */
    /* loaded from: classes5.dex */
    public static class e extends d {

        /* renamed from: c  reason: collision with root package name */
        private final MessagingItem.Query f56173c;

        public e(MessagingItem.Query query, Date date) {
            super("message_copied", date);
            this.f56173c = query;
        }
    }

    /* compiled from: Event.java */
    /* loaded from: classes5.dex */
    public static class f extends d {

        /* renamed from: c  reason: collision with root package name */
        private final DialogContent.Config f56174c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f56175d;

        /* renamed from: e  reason: collision with root package name */
        private final String f56176e;

        /* renamed from: f  reason: collision with root package name */
        private final DialogContent.Config f56177f;

        /* compiled from: Event.java */
        /* loaded from: classes5.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            private final Date f56178a;

            /* renamed from: b  reason: collision with root package name */
            private final DialogContent.Config f56179b;

            /* renamed from: c  reason: collision with root package name */
            private final boolean f56180c;

            /* renamed from: d  reason: collision with root package name */
            private String f56181d = null;

            /* renamed from: e  reason: collision with root package name */
            private DialogContent.Config f56182e = null;

            public a(Date date, DialogContent.Config config, boolean z10) {
                this.f56178a = date;
                this.f56179b = config;
                this.f56180c = z10;
            }

            public f a() {
                return new f(this.f56178a, this.f56179b, this.f56180c, this.f56181d, this.f56182e);
            }

            public a b(String str) {
                this.f56181d = str;
                return this;
            }

            public a c(DialogContent.Config config) {
                this.f56182e = config;
                return this;
            }
        }

        private f(Date date, DialogContent.Config config, boolean z10, String str, DialogContent.Config config2) {
            super("dialog_item_clicked", date);
            this.f56174c = config;
            this.f56175d = z10;
            this.f56176e = str;
            this.f56177f = config2;
        }
    }

    /* compiled from: Event.java */
    /* loaded from: classes5.dex */
    public static class g extends d {

        /* renamed from: c  reason: collision with root package name */
        private final c.b f56183c;

        public g(c.b bVar, Date date) {
            super("transfer_option_clicked", date);
            this.f56183c = bVar;
        }

        public c.b c() {
            return this.f56183c;
        }
    }

    /* compiled from: Event.java */
    /* loaded from: classes5.dex */
    public static class h extends d {

        /* renamed from: c  reason: collision with root package name */
        private final List<File> f56184c;

        public h(List<File> list, Date date) {
            super("file_selected", date);
            this.f56184c = list;
        }
    }

    /* compiled from: Event.java */
    /* loaded from: classes5.dex */
    public static class i extends d {

        /* renamed from: c  reason: collision with root package name */
        private final int f56185c;

        public i(Date date, int i10) {
            super("menu_item_clicked", date);
            this.f56185c = i10;
        }
    }

    /* compiled from: Event.java */
    /* loaded from: classes5.dex */
    public static class j extends d {

        /* renamed from: c  reason: collision with root package name */
        private final MessagingItem.Query f56186c;

        public j(MessagingItem.Query query, Date date) {
            super("message_deleted", date);
            this.f56186c = query;
        }
    }

    /* compiled from: Event.java */
    /* loaded from: classes5.dex */
    public static class k extends d {

        /* renamed from: c  reason: collision with root package name */
        private final MessagingItem.Query f56187c;

        public k(MessagingItem.Query query, Date date) {
            super("message_resent", date);
            this.f56187c = query;
        }
    }

    /* compiled from: Event.java */
    /* loaded from: classes5.dex */
    public static class l extends d {

        /* renamed from: c  reason: collision with root package name */
        private final String f56188c;

        public l(String str, Date date) {
            super("message_submitted", date);
            this.f56188c = str;
        }
    }

    /* compiled from: Event.java */
    /* loaded from: classes5.dex */
    public static class m extends d {
        public m(Date date) {
            super("reconnect_button_clicked", date);
        }
    }

    /* compiled from: Event.java */
    /* loaded from: classes5.dex */
    public static class n extends d {

        /* renamed from: c  reason: collision with root package name */
        private final MessagingItem.h f56189c;

        /* renamed from: d  reason: collision with root package name */
        private final MessagingItem.g f56190d;

        public n(MessagingItem.h hVar, MessagingItem.g gVar, Date date) {
            super("response_option_clicked", date);
            this.f56189c = hVar;
            this.f56190d = gVar;
        }
    }

    /* compiled from: Event.java */
    /* loaded from: classes5.dex */
    public static class o extends d {

        /* renamed from: c  reason: collision with root package name */
        private final MessagingItem.FileQuery f56191c;

        public o(MessagingItem.FileQuery fileQuery, Date date) {
            super("retry_send_attachment_clicked", date);
            this.f56191c = fileQuery;
        }
    }

    /* compiled from: Event.java */
    /* loaded from: classes5.dex */
    public static class p extends d {
        public p(Date date) {
            super("typing_started", date);
        }
    }

    /* compiled from: Event.java */
    /* loaded from: classes5.dex */
    public static class q extends d {
        public q(Date date) {
            super("typing_stopped", date);
        }
    }

    public d(String str, Date date) {
        this.f56166a = str;
        this.f56167b = date;
    }

    @Override // hp.k
    public Date a() {
        return this.f56167b;
    }

    public String b() {
        return this.f56166a;
    }
}
