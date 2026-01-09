package zendesk.classic.messaging.ui;

import android.view.View;
import zendesk.classic.messaging.R$id;
/* compiled from: InputBoxAttachmentClickListener.java */
/* loaded from: classes5.dex */
class k implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private final androidx.appcompat.app.d f56494a;

    /* renamed from: b  reason: collision with root package name */
    private final zendesk.belvedere.e f56495b;

    /* renamed from: c  reason: collision with root package name */
    private final hp.d f56496c;

    public k(androidx.appcompat.app.d dVar, zendesk.belvedere.e eVar, hp.d dVar2) {
        this.f56494a = dVar;
        this.f56495b = eVar;
        this.f56496c = dVar2;
    }

    void a() {
        zendesk.belvedere.b.a(this.f56494a).g().h("*/*", true).l(this.f56496c.c()).m(R$id.input_box_attachments_indicator, R$id.input_box_send_btn).j(true).f(this.f56494a);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!this.f56495b.v()) {
            a();
        } else {
            this.f56495b.dismiss();
        }
    }
}
