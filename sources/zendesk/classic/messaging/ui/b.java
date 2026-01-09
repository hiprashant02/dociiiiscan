package zendesk.classic.messaging.ui;
/* compiled from: AvatarStateFactory.java */
/* loaded from: classes5.dex */
class b {
    /* JADX INFO: Access modifiers changed from: package-private */
    public a a(hp.a aVar) {
        String str;
        if (bj.g.b(aVar.b())) {
            str = aVar.b().substring(0, 1);
        } else {
            str = "";
        }
        return new a(aVar.a(), str, aVar.d(), aVar.c());
    }
}
