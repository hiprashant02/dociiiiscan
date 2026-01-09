package to;

import java.util.ArrayList;
import java.util.List;
/* compiled from: PendingPost.java */
/* loaded from: classes5.dex */
final class i {

    /* renamed from: d  reason: collision with root package name */
    private static final List<i> f53221d = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    Object f53222a;

    /* renamed from: b  reason: collision with root package name */
    p f53223b;

    /* renamed from: c  reason: collision with root package name */
    i f53224c;

    private i(Object obj, p pVar) {
        this.f53222a = obj;
        this.f53223b = pVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static i a(p pVar, Object obj) {
        List<i> list = f53221d;
        synchronized (list) {
            int size = list.size();
            if (size > 0) {
                i remove = list.remove(size - 1);
                remove.f53222a = obj;
                remove.f53223b = pVar;
                remove.f53224c = null;
                return remove;
            }
            return new i(obj, pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(i iVar) {
        iVar.f53222a = null;
        iVar.f53223b = null;
        iVar.f53224c = null;
        List<i> list = f53221d;
        synchronized (list) {
            if (list.size() < 10000) {
                list.add(iVar);
            }
        }
    }
}
