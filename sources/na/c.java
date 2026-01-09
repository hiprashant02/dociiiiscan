package na;

import ia.o;
import ia.t;
import ja.k;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import oa.u;
/* compiled from: DefaultScheduler.java */
/* loaded from: classes2.dex */
public class c implements e {

    /* renamed from: f */
    private static final Logger f49223f = Logger.getLogger(t.class.getName());

    /* renamed from: a */
    private final u f49224a;

    /* renamed from: b */
    private final Executor f49225b;

    /* renamed from: c */
    private final ja.d f49226c;

    /* renamed from: d */
    private final pa.d f49227d;

    /* renamed from: e */
    private final qa.a f49228e;

    public c(Executor executor, ja.d dVar, u uVar, pa.d dVar2, qa.a aVar) {
        this.f49225b = executor;
        this.f49226c = dVar;
        this.f49224a = uVar;
        this.f49227d = dVar2;
        this.f49228e = aVar;
    }

    public /* synthetic */ Object d(o oVar, ia.i iVar) {
        this.f49227d.K(oVar, iVar);
        this.f49224a.a(oVar, 1);
        return null;
    }

    public /* synthetic */ void e(o oVar, ga.g gVar, ia.i iVar) {
        try {
            k kVar = this.f49226c.get(oVar.b());
            if (kVar == null) {
                String format = String.format("Transport backend '%s' is not registered", oVar.b());
                f49223f.warning(format);
                gVar.a(new IllegalArgumentException(format));
                return;
            }
            this.f49228e.c(new b(this, oVar, kVar.a(iVar)));
            gVar.a(null);
        } catch (Exception e10) {
            Logger logger = f49223f;
            logger.warning("Error scheduling event " + e10.getMessage());
            gVar.a(e10);
        }
    }

    @Override // na.e
    public void a(o oVar, ia.i iVar, ga.g gVar) {
        this.f49225b.execute(new a(this, oVar, gVar, iVar));
    }
}
