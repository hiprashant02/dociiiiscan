package zendesk.belvedere;

import android.app.Activity;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import zendesk.belvedere.v;
/* compiled from: BelvedereUi.java */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static final Long f55908a = Long.valueOf((long) TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL);

    /* compiled from: BelvedereUi.java */
    /* renamed from: zendesk.belvedere.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0768b {

        /* renamed from: a  reason: collision with root package name */
        private final Context f55909a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f55910b;

        /* renamed from: c  reason: collision with root package name */
        private final List<s> f55911c;

        /* renamed from: d  reason: collision with root package name */
        private List<t> f55912d;

        /* renamed from: e  reason: collision with root package name */
        private List<t> f55913e;

        /* renamed from: f  reason: collision with root package name */
        private List<Integer> f55914f;

        /* renamed from: g  reason: collision with root package name */
        private long f55915g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f55916h;

        /* compiled from: BelvedereUi.java */
        /* renamed from: zendesk.belvedere.b$b$a */
        /* loaded from: classes5.dex */
        class a implements v.d {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ e f55917a;

            /* compiled from: BelvedereUi.java */
            /* renamed from: zendesk.belvedere.b$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes5.dex */
            class RunnableC0769a implements Runnable {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ List f55919a;

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ Activity f55920b;

                /* renamed from: c  reason: collision with root package name */
                final /* synthetic */ ViewGroup f55921c;

                RunnableC0769a(List list, Activity activity, ViewGroup viewGroup) {
                    this.f55919a = list;
                    this.f55920b = activity;
                    this.f55921c = viewGroup;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c cVar = new c(this.f55919a, C0768b.this.f55912d, C0768b.this.f55913e, true, C0768b.this.f55914f, C0768b.this.f55915g, C0768b.this.f55916h);
                    a.this.f55917a.E(o.v(this.f55920b, this.f55921c, a.this.f55917a, cVar), cVar);
                }
            }

            /* compiled from: BelvedereUi.java */
            /* renamed from: zendesk.belvedere.b$b$a$b  reason: collision with other inner class name */
            /* loaded from: classes5.dex */
            class View$OnClickListenerC0770b implements View.OnClickListener {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ Activity f55923a;

                View$OnClickListenerC0770b(Activity activity) {
                    this.f55923a = activity;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    z.d(new WeakReference(this.f55923a));
                }
            }

            a(e eVar) {
                this.f55917a = eVar;
            }

            @Override // zendesk.belvedere.v.d
            public void a(List<s> list) {
                androidx.fragment.app.j activity = this.f55917a.getActivity();
                if (activity != null && !activity.isChangingConfigurations()) {
                    ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
                    viewGroup.post(new RunnableC0769a(list, activity, viewGroup));
                }
            }

            @Override // zendesk.belvedere.v.d
            public void b() {
                androidx.fragment.app.j activity = this.f55917a.getActivity();
                if (activity != null) {
                    z.f((ViewGroup) activity.findViewById(16908290), activity.getString(zendesk.belvedere.ui.R$string.belvedere_permissions_rationale), b.f55908a.longValue(), activity.getString(zendesk.belvedere.ui.R$string.belvedere_navigate_to_settings), new View$OnClickListenerC0770b(activity));
                }
            }
        }

        public void f(androidx.appcompat.app.d dVar) {
            e b10 = b.b(dVar);
            b10.u(this.f55911c, new a(b10));
        }

        public C0768b g() {
            this.f55911c.add(zendesk.belvedere.a.c(this.f55909a).a().a());
            return this;
        }

        public C0768b h(String str, boolean z10) {
            this.f55911c.add(zendesk.belvedere.a.c(this.f55909a).b().a(z10).c(str).b());
            return this;
        }

        public C0768b i(List<t> list) {
            this.f55913e = new ArrayList(list);
            return this;
        }

        public C0768b j(boolean z10) {
            this.f55916h = z10;
            return this;
        }

        public C0768b k(long j10) {
            this.f55915g = j10;
            return this;
        }

        public C0768b l(List<t> list) {
            this.f55912d = new ArrayList(list);
            return this;
        }

        public C0768b m(int... iArr) {
            ArrayList arrayList = new ArrayList(iArr.length);
            for (int i10 : iArr) {
                arrayList.add(Integer.valueOf(i10));
            }
            this.f55914f = arrayList;
            return this;
        }

        private C0768b(Context context) {
            this.f55910b = true;
            this.f55911c = new ArrayList();
            this.f55912d = new ArrayList();
            this.f55913e = new ArrayList();
            this.f55914f = new ArrayList();
            this.f55915g = -1L;
            this.f55916h = false;
            this.f55909a = context;
        }
    }

    public static C0768b a(Context context) {
        return new C0768b(context);
    }

    public static e b(androidx.appcompat.app.d dVar) {
        e eVar;
        androidx.fragment.app.w supportFragmentManager = dVar.getSupportFragmentManager();
        Fragment k02 = supportFragmentManager.k0("belvedere_image_stream");
        if (k02 instanceof e) {
            eVar = (e) k02;
        } else {
            eVar = new e();
            supportFragmentManager.q().e(eVar, "belvedere_image_stream").k();
        }
        eVar.F(q.l(dVar));
        return eVar;
    }

    /* compiled from: BelvedereUi.java */
    /* loaded from: classes5.dex */
    public static class c implements Parcelable {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        private final List<s> f55925a;

        /* renamed from: b  reason: collision with root package name */
        private final List<t> f55926b;

        /* renamed from: c  reason: collision with root package name */
        private final List<t> f55927c;

        /* renamed from: d  reason: collision with root package name */
        private final List<Integer> f55928d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean f55929e;

        /* renamed from: f  reason: collision with root package name */
        private final long f55930f;

        /* renamed from: g  reason: collision with root package name */
        private final boolean f55931g;

        /* compiled from: BelvedereUi.java */
        /* loaded from: classes5.dex */
        static class a implements Parcelable.Creator<c> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public c createFromParcel(Parcel parcel) {
                return new c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public c[] newArray(int i10) {
                return new c[i10];
            }
        }

        c(List<s> list, List<t> list2, List<t> list3, boolean z10, List<Integer> list4, long j10, boolean z11) {
            this.f55925a = list;
            this.f55926b = list2;
            this.f55927c = list3;
            this.f55929e = z10;
            this.f55928d = list4;
            this.f55930f = j10;
            this.f55931g = z11;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public List<t> a() {
            return this.f55927c;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public List<s> e() {
            return this.f55925a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public long f() {
            return this.f55930f;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public List<t> g() {
            return this.f55926b;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public List<Integer> h() {
            return this.f55928d;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean i() {
            return this.f55931g;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeTypedList(this.f55925a);
            parcel.writeTypedList(this.f55926b);
            parcel.writeTypedList(this.f55927c);
            parcel.writeList(this.f55928d);
            parcel.writeInt(this.f55929e ? 1 : 0);
            parcel.writeLong(this.f55930f);
            parcel.writeInt(this.f55931g ? 1 : 0);
        }

        c(Parcel parcel) {
            this.f55925a = parcel.createTypedArrayList(s.CREATOR);
            Parcelable.Creator<t> creator = t.CREATOR;
            this.f55926b = parcel.createTypedArrayList(creator);
            this.f55927c = parcel.createTypedArrayList(creator);
            ArrayList arrayList = new ArrayList();
            this.f55928d = arrayList;
            parcel.readList(arrayList, Integer.class.getClassLoader());
            this.f55929e = parcel.readInt() == 1;
            this.f55930f = parcel.readLong();
            this.f55931g = parcel.readInt() == 1;
        }
    }
}
