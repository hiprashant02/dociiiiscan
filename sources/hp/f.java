package hp;

import com.zendesk.logger.Logger;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import zendesk.belvedere.t;
/* compiled from: BelvedereMediaResolverCallback.java */
/* loaded from: classes5.dex */
public class f extends zendesk.belvedere.d<List<t>> {

    /* renamed from: a  reason: collision with root package name */
    private final i f44697a;

    /* renamed from: b  reason: collision with root package name */
    private final zendesk.classic.messaging.e f44698b;

    public f(i iVar, zendesk.classic.messaging.e eVar) {
        this.f44697a = iVar;
        this.f44698b = eVar;
    }

    @Override // zendesk.belvedere.d
    public void success(List<t> list) {
        Logger.b("BelvedereMediaResolverCallback", "Uris have been resolved, collecting files to send the event", new Object[0]);
        ArrayList arrayList = new ArrayList();
        for (t tVar : list) {
            File f10 = tVar.f();
            if (f10 == null) {
                Logger.k("BelvedereMediaResolverCallback", "Unable to get file, skipping Uri: %s", tVar.m().toString());
            } else {
                arrayList.add(f10);
            }
        }
        if (arrayList.isEmpty()) {
            Logger.k("BelvedereMediaResolverCallback", "No files resolved. No event will be sent", new Object[0]);
            return;
        }
        Logger.b("BelvedereMediaResolverCallback", "Sending attachment event", new Object[0]);
        this.f44697a.a(this.f44698b.k(arrayList));
    }
}
