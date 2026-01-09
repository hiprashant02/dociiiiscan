package zendesk.core;

import bj.g;
import com.google.gson.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import zi.a;
/* loaded from: classes5.dex */
class ZendeskActionHandlerRegistry implements ActionHandlerRegistry {
    private static final Comparator<ActionHandler> PRIORITY_ACTION_HANDLER_COMPARATOR = new AnonymousClass2();
    private List<ActionHandler> registry = new ArrayList();

    /* renamed from: zendesk.core.ZendeskActionHandlerRegistry$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 implements a<ActionHandler, Boolean> {
        final /* synthetic */ String val$actionName;

        AnonymousClass1(String str) {
            this.val$actionName = str;
        }

        @Override // zi.a
        public Boolean apply(ActionHandler actionHandler) {
            return Boolean.valueOf(actionHandler.canHandle(this.val$actionName));
        }
    }

    /* renamed from: zendesk.core.ZendeskActionHandlerRegistry$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass2 implements Comparator<ActionHandler> {
        AnonymousClass2() {
        }

        @Override // java.util.Comparator
        public int compare(ActionHandler actionHandler, ActionHandler actionHandler2) {
            return actionHandler2.getPriority() - actionHandler.getPriority();
        }
    }

    @Override // zendesk.core.ActionHandlerRegistry
    public void add(ActionHandler actionHandler) {
        if (actionHandler == null) {
            return;
        }
        this.registry.add(actionHandler);
    }

    @Override // zendesk.core.ActionHandlerRegistry
    public void clear() {
        this.registry.clear();
    }

    @Override // zendesk.core.ActionHandlerRegistry
    public ActionHandler handlerByAction(String str) {
        if (g.d(str)) {
            return null;
        }
        ArrayList<ActionHandler> arrayList = new ArrayList(this.registry);
        Collections.sort(arrayList, PRIORITY_ACTION_HANDLER_COMPARATOR);
        for (ActionHandler actionHandler : arrayList) {
            if (actionHandler.canHandle(str)) {
                return actionHandler;
            }
        }
        return null;
    }

    @Override // zendesk.core.ActionHandlerRegistry
    public List<ActionHandler> handlersByAction(String str) {
        if (g.d(str)) {
            return Collections.emptyList();
        }
        List<ActionHandler> f10 = bj.a.f(this.registry, new AnonymousClass1(str));
        Collections.sort(f10, PRIORITY_ACTION_HANDLER_COMPARATOR);
        return f10;
    }

    @Override // zendesk.core.ActionHandlerRegistry
    public void remove(ActionHandler actionHandler) {
        if (actionHandler == null) {
            return;
        }
        this.registry.remove(actionHandler);
    }

    @Override // zendesk.core.ActionHandlerRegistry
    public void updateSettings(Map<String, i> map) {
        for (ActionHandler actionHandler : this.registry) {
            if (actionHandler != null) {
                actionHandler.updateSettings(map);
            }
        }
    }
}
