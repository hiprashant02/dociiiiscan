package zendesk.classic.messaging.ui;

import com.squareup.picasso.Picasso;
import zendesk.classic.messaging.R$drawable;
/* compiled from: AvatarStateRenderer.java */
/* loaded from: classes5.dex */
class d {

    /* renamed from: b  reason: collision with root package name */
    private static final int f56458b = R$drawable.zui_ic_default_avatar_16;

    /* renamed from: a  reason: collision with root package name */
    private final Picasso f56459a;

    public d(Picasso picasso) {
        this.f56459a = picasso;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(a aVar, AvatarView avatarView) {
        if (bj.g.b(aVar.c())) {
            avatarView.d(this.f56459a, aVar.c());
        } else if (aVar.b() != null) {
            avatarView.c(aVar.b().intValue());
        } else if (bj.g.b(aVar.a()) && aVar.a().matches("[a-zA-Z]")) {
            avatarView.e(aVar.a(), aVar.d());
        } else {
            avatarView.b(f56458b, aVar.d());
        }
    }
}
