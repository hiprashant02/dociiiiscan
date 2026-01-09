package javax.mail;
/* loaded from: classes5.dex */
public interface QuotaAwareStore {
    Quota[] getQuota(String str);

    void setQuota(Quota quota);
}
