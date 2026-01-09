package zendesk.support.suas;
/* loaded from: classes5.dex */
public interface Middleware {
    void onAction(Action<?> action, GetState getState, Dispatcher dispatcher, Continuation continuation);
}
