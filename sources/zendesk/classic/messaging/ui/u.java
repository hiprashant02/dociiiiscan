package zendesk.classic.messaging.ui;

import android.text.Editable;
import java.util.List;
import zendesk.belvedere.e;
import zendesk.classic.messaging.R$string;
/* compiled from: MessagingComposer.java */
/* loaded from: classes5.dex */
public class u {

    /* renamed from: i  reason: collision with root package name */
    static final int f56551i = R$string.zui_hint_type_message;

    /* renamed from: a  reason: collision with root package name */
    private final androidx.appcompat.app.d f56552a;

    /* renamed from: b  reason: collision with root package name */
    private final zendesk.classic.messaging.x f56553b;

    /* renamed from: c  reason: collision with root package name */
    private final zendesk.belvedere.e f56554c;

    /* renamed from: d  reason: collision with root package name */
    private final hp.d f56555d;

    /* renamed from: e  reason: collision with root package name */
    private final m f56556e;

    /* renamed from: f  reason: collision with root package name */
    private final k f56557f;

    /* renamed from: g  reason: collision with root package name */
    private final hp.q f56558g;

    /* renamed from: h  reason: collision with root package name */
    private c f56559h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessagingComposer.java */
    /* loaded from: classes5.dex */
    public class a extends jp.c {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            u.this.f56558g.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessagingComposer.java */
    /* loaded from: classes5.dex */
    public class b implements androidx.lifecycle.u<w> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InputBox f56561a;

        b(InputBox inputBox) {
            this.f56561a = inputBox;
        }

        @Override // androidx.lifecycle.u
        /* renamed from: b */
        public void a(w wVar) {
            u.this.c(wVar, this.f56561a);
        }
    }

    public u(androidx.appcompat.app.d dVar, zendesk.classic.messaging.x xVar, zendesk.belvedere.e eVar, hp.d dVar2, m mVar, k kVar, hp.q qVar) {
        this.f56552a = dVar;
        this.f56553b = xVar;
        this.f56554c = eVar;
        this.f56555d = dVar2;
        this.f56556e = mVar;
        this.f56557f = kVar;
        this.f56558g = qVar;
    }

    public void b(InputBox inputBox) {
        inputBox.setInputTextConsumer(this.f56556e);
        inputBox.setInputTextWatcher(new a());
        c cVar = new c(this.f56555d, inputBox, this.f56554c);
        this.f56559h = cVar;
        this.f56554c.r(cVar);
        this.f56553b.l().i(this.f56552a, new b(inputBox));
    }

    void c(w wVar, InputBox inputBox) {
        String string;
        if (wVar != null) {
            if (bj.g.b(wVar.f56578f)) {
                string = wVar.f56578f;
            } else {
                string = this.f56552a.getString(f56551i);
            }
            inputBox.setHint(string);
            inputBox.setEnabled(wVar.f56575c);
            inputBox.setInputType(Integer.valueOf(wVar.f56580h));
            hp.c cVar = wVar.f56579g;
            if (cVar != null && cVar.b()) {
                inputBox.setAttachmentsIndicatorClickListener(this.f56557f);
                inputBox.setAttachmentsCount(this.f56555d.d());
                return;
            }
            inputBox.setAttachmentsIndicatorClickListener(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessagingComposer.java */
    /* loaded from: classes5.dex */
    public static final class c implements e.b {

        /* renamed from: a  reason: collision with root package name */
        private final hp.d f56563a;

        /* renamed from: b  reason: collision with root package name */
        private final InputBox f56564b;

        /* renamed from: c  reason: collision with root package name */
        private final zendesk.belvedere.e f56565c;

        c(hp.d dVar, InputBox inputBox, zendesk.belvedere.e eVar) {
            this.f56563a = dVar;
            this.f56564b = inputBox;
            this.f56565c = eVar;
        }

        @Override // zendesk.belvedere.e.b
        public void onDismissed() {
            if (this.f56565c.t().getInputTrap().hasFocus()) {
                this.f56564b.requestFocus();
            }
        }

        @Override // zendesk.belvedere.e.b
        public void onMediaDeselected(List<zendesk.belvedere.t> list) {
            this.f56563a.e(list);
            this.f56564b.setAttachmentsCount(this.f56563a.d());
        }

        @Override // zendesk.belvedere.e.b
        public void onMediaSelected(List<zendesk.belvedere.t> list) {
            this.f56563a.a(list);
            this.f56564b.setAttachmentsCount(this.f56563a.d());
        }

        @Override // zendesk.belvedere.e.b
        public void onVisible() {
        }
    }
}
