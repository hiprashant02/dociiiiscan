package zendesk.classic.messaging;

import android.app.Activity;
import android.content.Intent;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
/* compiled from: Update.java */
/* loaded from: classes5.dex */
public abstract class d0 {

    /* renamed from: a  reason: collision with root package name */
    private final String f56192a;

    /* compiled from: Update.java */
    /* loaded from: classes5.dex */
    public static abstract class a extends d0 {

        /* compiled from: Update.java */
        /* renamed from: zendesk.classic.messaging.d0$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static class C0777a extends a {

            /* renamed from: d  reason: collision with root package name */
            private static int f56193d = -1;

            /* renamed from: b  reason: collision with root package name */
            private final int f56194b;

            /* renamed from: c  reason: collision with root package name */
            private final Intent f56195c;

            public void b(Activity activity) {
                int i10 = this.f56194b;
                if (i10 == f56193d) {
                    activity.startActivity(this.f56195c);
                } else {
                    activity.startActivityForResult(this.f56195c, i10);
                }
            }
        }
    }

    /* compiled from: Update.java */
    /* loaded from: classes5.dex */
    public static class b extends e {

        /* renamed from: b  reason: collision with root package name */
        private final List<hp.j> f56196b;

        public b(hp.j... jVarArr) {
            super("apply_menu_items");
            List<hp.j> asList;
            if (jVarArr == null) {
                asList = Collections.emptyList();
            } else {
                asList = Arrays.asList(jVarArr);
            }
            this.f56196b = asList;
        }

        public List<hp.j> b() {
            return this.f56196b;
        }
    }

    /* compiled from: Update.java */
    /* loaded from: classes5.dex */
    public static class c extends e {

        /* renamed from: b  reason: collision with root package name */
        private final Banner f56197b;

        public Banner b() {
            return this.f56197b;
        }
    }

    /* compiled from: Update.java */
    /* loaded from: classes5.dex */
    public static class d extends e {

        /* renamed from: b  reason: collision with root package name */
        private final DialogContent f56198b;

        public DialogContent b() {
            return this.f56198b;
        }
    }

    /* compiled from: Update.java */
    /* loaded from: classes5.dex */
    public static abstract class e extends d0 {

        /* compiled from: Update.java */
        /* loaded from: classes5.dex */
        public static class a extends e {

            /* renamed from: b  reason: collision with root package name */
            private final List<MessagingItem> f56199b;

            public List<MessagingItem> b() {
                return this.f56199b;
            }
        }

        /* compiled from: Update.java */
        /* loaded from: classes5.dex */
        public static class b extends e {

            /* renamed from: b  reason: collision with root package name */
            private final hp.a f56200b;

            public hp.a b() {
                return this.f56200b;
            }
        }

        /* compiled from: Update.java */
        /* loaded from: classes5.dex */
        public static class c extends e {

            /* renamed from: b  reason: collision with root package name */
            private final ConnectionState f56201b;

            public ConnectionState b() {
                return this.f56201b;
            }
        }

        /* compiled from: Update.java */
        /* loaded from: classes5.dex */
        public static class d extends e {

            /* renamed from: b  reason: collision with root package name */
            private final String f56202b;

            /* renamed from: c  reason: collision with root package name */
            private final Boolean f56203c;

            /* renamed from: d  reason: collision with root package name */
            private final hp.c f56204d;

            /* renamed from: e  reason: collision with root package name */
            private final Integer f56205e;

            public d(String str, Boolean bool, hp.c cVar, Integer num) {
                super("update_input_field_state");
                this.f56202b = str;
                this.f56203c = bool;
                this.f56204d = cVar;
                this.f56205e = num;
            }

            public static d f(boolean z10) {
                return new d(null, Boolean.valueOf(z10), null, null);
            }

            public hp.c b() {
                return this.f56204d;
            }

            public String c() {
                return this.f56202b;
            }

            public Integer d() {
                return this.f56205e;
            }

            public Boolean e() {
                return this.f56203c;
            }
        }

        public e(String str) {
            super(str);
        }
    }

    public d0(String str) {
        this.f56192a = str;
    }

    public String a() {
        return this.f56192a;
    }
}
