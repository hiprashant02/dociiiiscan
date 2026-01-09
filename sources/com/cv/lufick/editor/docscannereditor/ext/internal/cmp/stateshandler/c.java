package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler;
/* compiled from: StateHelper.java */
/* loaded from: classes2.dex */
public class c {
    private to.c eventBus;
    boolean isConfigObject = false;
    private b stateHandler;

    public to.c getEventBus() {
        to.c cVar = this.eventBus;
        if (cVar != null) {
            return cVar;
        }
        b bVar = this.stateHandler;
        if (bVar != null) {
            return bVar.c();
        }
        throw new RuntimeException("This Setting should be bind before to get event bus");
    }

    public <StateClass extends c> StateClass getStateModel(Class<StateClass> cls) {
        b bVar = this.stateHandler;
        if (bVar != null) {
            return (StateClass) bVar.g(cls);
        }
        throw new RuntimeException("State first bind");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onBind(b bVar) {
        this.stateHandler = bVar;
        bVar.j(this);
    }

    public void setEventBus(to.c cVar) {
        this.eventBus = cVar;
    }
}
