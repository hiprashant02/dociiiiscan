package h4;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import z3.a;
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static final ConcurrentHashMap<String, b> f44165a = new ConcurrentHashMap<>();

    public static synchronized void a(Context context, c4.c cVar, a.InterfaceC0763a interfaceC0763a) {
        synchronized (c.class) {
            if (cVar == null) {
                return;
            }
            ConcurrentHashMap<String, b> concurrentHashMap = f44165a;
            b bVar = concurrentHashMap.get(cVar.fzd());
            if (bVar == null) {
                bVar = new b(context, cVar);
                concurrentHashMap.put(cVar.fzd(), bVar);
                cVar.zJ();
                cVar.fzd();
            }
            bVar.m(interfaceC0763a);
            cVar.zJ();
            cVar.fzd();
        }
    }

    public static synchronized void b(c4.c cVar) {
        synchronized (c.class) {
            b remove = f44165a.remove(cVar.fzd());
            if (remove != null) {
                remove.n(true);
            }
            cVar.zJ();
            cVar.fzd();
        }
    }
}
