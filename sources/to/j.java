package to;
/* compiled from: PendingPostQueue.java */
/* loaded from: classes5.dex */
final class j {

    /* renamed from: a  reason: collision with root package name */
    private i f53225a;

    /* renamed from: b  reason: collision with root package name */
    private i f53226b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(i iVar) {
        try {
            if (iVar != null) {
                i iVar2 = this.f53226b;
                if (iVar2 != null) {
                    iVar2.f53224c = iVar;
                    this.f53226b = iVar;
                } else if (this.f53225a == null) {
                    this.f53226b = iVar;
                    this.f53225a = iVar;
                } else {
                    throw new IllegalStateException("Head present, but no tail");
                }
                notifyAll();
            } else {
                throw new NullPointerException("null cannot be enqueued");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized i b() {
        i iVar;
        iVar = this.f53225a;
        if (iVar != null) {
            i iVar2 = iVar.f53224c;
            this.f53225a = iVar2;
            if (iVar2 == null) {
                this.f53226b = null;
            }
        }
        return iVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized i c(int i10) {
        if (this.f53225a == null) {
            wait(i10);
        }
        return b();
    }
}
