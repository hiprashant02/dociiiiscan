package com.microsoft.identity.client;

import android.app.Activity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class SignInParameters {
    @NonNull
    private Activity activity;
    @NonNull
    private AuthenticationCallback callback;
    private String loginHint;
    private Prompt prompt;
    @NonNull
    private List<String> scopes;

    /* loaded from: classes4.dex */
    public static class SignInParametersBuilder {
        private Activity activity;
        private AuthenticationCallback callback;
        private String loginHint;
        private Prompt prompt;
        private ArrayList<String> scopes;

        SignInParametersBuilder() {
        }

        public SignInParameters build() {
            int size;
            List emptyList;
            ArrayList<String> arrayList = this.scopes;
            if (arrayList == null) {
                size = 0;
            } else {
                size = arrayList.size();
            }
            if (size != 0) {
                if (size != 1) {
                    emptyList = Collections.unmodifiableList(new ArrayList(this.scopes));
                } else {
                    emptyList = Collections.singletonList(this.scopes.get(0));
                }
            } else {
                emptyList = Collections.emptyList();
            }
            return new SignInParameters(this.activity, this.loginHint, emptyList, this.prompt, this.callback);
        }

        public SignInParametersBuilder clearScopes() {
            ArrayList<String> arrayList = this.scopes;
            if (arrayList != null) {
                arrayList.clear();
            }
            return this;
        }

        public String toString() {
            return "SignInParameters.SignInParametersBuilder(activity=" + this.activity + ", loginHint=" + this.loginHint + ", scopes=" + this.scopes + ", prompt=" + this.prompt + ", callback=" + this.callback + ")";
        }

        public SignInParametersBuilder withActivity(@NonNull Activity activity) {
            if (activity != null) {
                this.activity = activity;
                return this;
            }
            throw new NullPointerException("activity is marked non-null but is null");
        }

        public SignInParametersBuilder withCallback(@NonNull AuthenticationCallback authenticationCallback) {
            if (authenticationCallback != null) {
                this.callback = authenticationCallback;
                return this;
            }
            throw new NullPointerException("callback is marked non-null but is null");
        }

        public SignInParametersBuilder withLoginHint(String str) {
            this.loginHint = str;
            return this;
        }

        public SignInParametersBuilder withPrompt(Prompt prompt) {
            this.prompt = prompt;
            return this;
        }

        public SignInParametersBuilder withScope(String str) {
            if (this.scopes == null) {
                this.scopes = new ArrayList<>();
            }
            this.scopes.add(str);
            return this;
        }

        public SignInParametersBuilder withScopes(Collection<? extends String> collection) {
            if (collection != null) {
                if (this.scopes == null) {
                    this.scopes = new ArrayList<>();
                }
                this.scopes.addAll(collection);
                return this;
            }
            throw new NullPointerException("scopes cannot be null");
        }
    }

    SignInParameters(@NonNull Activity activity, String str, @NonNull List<String> list, Prompt prompt, @NonNull AuthenticationCallback authenticationCallback) {
        if (activity != null) {
            if (list != null) {
                if (authenticationCallback != null) {
                    this.activity = activity;
                    this.loginHint = str;
                    this.scopes = list;
                    this.prompt = prompt;
                    this.callback = authenticationCallback;
                    return;
                }
                throw new NullPointerException("callback is marked non-null but is null");
            }
            throw new NullPointerException("scopes is marked non-null but is null");
        }
        throw new NullPointerException("activity is marked non-null but is null");
    }

    public static SignInParametersBuilder builder() {
        return new SignInParametersBuilder();
    }

    protected boolean canEqual(Object obj) {
        return obj instanceof SignInParameters;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SignInParameters)) {
            return false;
        }
        SignInParameters signInParameters = (SignInParameters) obj;
        if (!signInParameters.canEqual(this)) {
            return false;
        }
        Activity activity = getActivity();
        Activity activity2 = signInParameters.getActivity();
        if (activity != null ? !activity.equals(activity2) : activity2 != null) {
            return false;
        }
        String loginHint = getLoginHint();
        String loginHint2 = signInParameters.getLoginHint();
        if (loginHint != null ? !loginHint.equals(loginHint2) : loginHint2 != null) {
            return false;
        }
        List<String> scopes = getScopes();
        List<String> scopes2 = signInParameters.getScopes();
        if (scopes != null ? !scopes.equals(scopes2) : scopes2 != null) {
            return false;
        }
        Prompt prompt = getPrompt();
        Prompt prompt2 = signInParameters.getPrompt();
        if (prompt != null ? !prompt.equals(prompt2) : prompt2 != null) {
            return false;
        }
        AuthenticationCallback callback = getCallback();
        AuthenticationCallback callback2 = signInParameters.getCallback();
        if (callback != null ? callback.equals(callback2) : callback2 == null) {
            return true;
        }
        return false;
    }

    @NonNull
    public Activity getActivity() {
        return this.activity;
    }

    @NonNull
    public AuthenticationCallback getCallback() {
        return this.callback;
    }

    public String getLoginHint() {
        return this.loginHint;
    }

    public Prompt getPrompt() {
        return this.prompt;
    }

    @NonNull
    public List<String> getScopes() {
        return this.scopes;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        Activity activity = getActivity();
        int i10 = 43;
        if (activity == null) {
            hashCode = 43;
        } else {
            hashCode = activity.hashCode();
        }
        String loginHint = getLoginHint();
        int i11 = (hashCode + 59) * 59;
        if (loginHint == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = loginHint.hashCode();
        }
        int i12 = i11 + hashCode2;
        List<String> scopes = getScopes();
        int i13 = i12 * 59;
        if (scopes == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = scopes.hashCode();
        }
        int i14 = i13 + hashCode3;
        Prompt prompt = getPrompt();
        int i15 = i14 * 59;
        if (prompt == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = prompt.hashCode();
        }
        int i16 = i15 + hashCode4;
        AuthenticationCallback callback = getCallback();
        int i17 = i16 * 59;
        if (callback != null) {
            i10 = callback.hashCode();
        }
        return i17 + i10;
    }

    public void setActivity(@NonNull Activity activity) {
        if (activity != null) {
            this.activity = activity;
            return;
        }
        throw new NullPointerException("activity is marked non-null but is null");
    }

    public void setCallback(@NonNull AuthenticationCallback authenticationCallback) {
        if (authenticationCallback != null) {
            this.callback = authenticationCallback;
            return;
        }
        throw new NullPointerException("callback is marked non-null but is null");
    }

    public void setLoginHint(String str) {
        this.loginHint = str;
    }

    public void setPrompt(Prompt prompt) {
        this.prompt = prompt;
    }

    public void setScopes(@NonNull List<String> list) {
        if (list != null) {
            this.scopes = list;
            return;
        }
        throw new NullPointerException("scopes is marked non-null but is null");
    }

    public String toString() {
        return "SignInParameters(activity=" + getActivity() + ", loginHint=" + getLoginHint() + ", scopes=" + getScopes() + ", prompt=" + getPrompt() + ", callback=" + getCallback() + ")";
    }
}
