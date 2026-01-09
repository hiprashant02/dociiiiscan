package dagger.internal;
/* loaded from: classes5.dex */
enum MembersInjectors$NoOpMembersInjector implements jj.a<Object> {
    INSTANCE;

    public void injectMembers(Object obj) {
        d.c(obj, "Cannot inject members into a null reference");
    }
}
