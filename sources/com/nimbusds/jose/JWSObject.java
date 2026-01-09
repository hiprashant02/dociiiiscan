package com.nimbusds.jose;

import com.nimbusds.jose.util.Base64URL;
import com.nimbusds.jose.util.StandardCharset;
import java.text.ParseException;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes2.dex */
public class JWSObject extends JOSEObject {
    private static final long serialVersionUID = 1;
    private final JWSHeader header;
    private Base64URL signature;
    private final String signingInputString;
    private final AtomicReference<State> state;

    /* renamed from: com.nimbusds.jose.JWSObject$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass1 implements CompletableJWSObjectSigning {
        final /* synthetic */ ActionRequiredForJWSCompletionException val$e;

        AnonymousClass1(ActionRequiredForJWSCompletionException actionRequiredForJWSCompletionException) {
            this.val$e = actionRequiredForJWSCompletionException;
        }

        @Override // com.nimbusds.jose.CompletableJWSObjectSigning
        public Base64URL complete() {
            JWSObject.this.signature = this.val$e.getCompletableJWSObjectSigning().complete();
            JWSObject.this.state.set(State.SIGNED);
            return JWSObject.this.signature;
        }
    }

    /* loaded from: classes2.dex */
    public enum State {
        UNSIGNED,
        SIGNED,
        VERIFIED
    }

    public JWSObject(JWSHeader jWSHeader, Payload payload) {
        AtomicReference<State> atomicReference = new AtomicReference<>();
        this.state = atomicReference;
        if (jWSHeader != null) {
            this.header = jWSHeader;
            if (payload != null) {
                setPayload(payload);
                this.signingInputString = composeSigningInput();
                this.signature = null;
                atomicReference.set(State.UNSIGNED);
                return;
            }
            throw new IllegalArgumentException("The payload must not be null");
        }
        throw new IllegalArgumentException("The JWS header must not be null");
    }

    private String composeSigningInput() {
        if (this.header.isBase64URLEncodePayload()) {
            return getHeader().toBase64URL().toString() + '.' + getPayload().toBase64URL().toString();
        }
        return getHeader().toBase64URL().toString() + '.' + getPayload().toString();
    }

    private void ensureJWSSignerSupport(JWSSigner jWSSigner) {
        if (jWSSigner.supportedJWSAlgorithms().contains(getHeader().getAlgorithm())) {
            return;
        }
        throw new JOSEException("The \"" + getHeader().getAlgorithm() + "\" algorithm is not allowed or supported by the JWS signer: Supported algorithms: " + jWSSigner.supportedJWSAlgorithms());
    }

    private void ensureSignedOrVerifiedState() {
        if (this.state.get() != State.SIGNED && this.state.get() != State.VERIFIED) {
            throw new IllegalStateException("The JWS object must be in a signed or verified state");
        }
    }

    private void ensureUnsignedState() {
        if (this.state.get() == State.UNSIGNED) {
            return;
        }
        throw new IllegalStateException("The JWS object must be in an unsigned state");
    }

    public static JWSObject parse(String str) {
        Base64URL[] split = JOSEObject.split(str);
        if (split.length == 3) {
            return new JWSObject(split[0], split[1], split[2]);
        }
        throw new ParseException("Unexpected number of Base64URL parts, must be three", 0);
    }

    public Base64URL getSignature() {
        return this.signature;
    }

    public byte[] getSigningInput() {
        return this.signingInputString.getBytes(StandardCharset.UTF_8);
    }

    public State getState() {
        return this.state.get();
    }

    @Override // com.nimbusds.jose.JOSEObject
    public String serialize() {
        return serialize(false);
    }

    public synchronized void sign(JWSSigner jWSSigner) {
        ensureUnsignedState();
        ensureJWSSignerSupport(jWSSigner);
        try {
            this.signature = jWSSigner.sign(getHeader(), getSigningInput());
            this.state.set(State.SIGNED);
        } catch (ActionRequiredForJWSCompletionException e10) {
            throw new ActionRequiredForJWSCompletionException(e10.getMessage(), e10.getTriggeringOption(), new AnonymousClass1(e10));
        } catch (JOSEException e11) {
            throw e11;
        } catch (Exception e12) {
            throw new JOSEException(e12.getMessage(), e12);
        }
    }

    public synchronized boolean verify(JWSVerifier jWSVerifier) {
        boolean verify;
        ensureSignedOrVerifiedState();
        try {
            verify = jWSVerifier.verify(getHeader(), getSigningInput(), getSignature());
            if (verify) {
                this.state.set(State.VERIFIED);
            }
        } catch (JOSEException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new JOSEException(e11.getMessage(), e11);
        }
        return verify;
    }

    @Override // com.nimbusds.jose.JOSEObject
    public JWSHeader getHeader() {
        return this.header;
    }

    public String serialize(boolean z10) {
        ensureSignedOrVerifiedState();
        if (z10) {
            return this.header.toBase64URL().toString() + ".." + this.signature.toString();
        }
        return this.signingInputString + '.' + this.signature.toString();
    }

    public static JWSObject parse(String str, Payload payload) {
        Base64URL[] split = JOSEObject.split(str);
        if (split.length == 3) {
            if (split[1].toString().isEmpty()) {
                return new JWSObject(split[0], payload, split[2]);
            }
            throw new ParseException("The payload Base64URL part must be empty", 0);
        }
        throw new ParseException("Unexpected number of Base64URL parts, must be three", 0);
    }

    public JWSObject(Base64URL base64URL, Base64URL base64URL2, Base64URL base64URL3) {
        this(base64URL, new Payload(base64URL2), base64URL3);
    }

    public JWSObject(Base64URL base64URL, Payload payload, Base64URL base64URL2) {
        AtomicReference<State> atomicReference = new AtomicReference<>();
        this.state = atomicReference;
        if (base64URL != null) {
            try {
                this.header = JWSHeader.parse(base64URL);
                if (payload != null) {
                    setPayload(payload);
                    this.signingInputString = composeSigningInput();
                    if (base64URL2 != null) {
                        this.signature = base64URL2;
                        atomicReference.set(State.SIGNED);
                        if (getHeader().isBase64URLEncodePayload()) {
                            setParsedParts(base64URL, payload.toBase64URL(), base64URL2);
                            return;
                        } else {
                            setParsedParts(base64URL, new Base64URL(""), base64URL2);
                            return;
                        }
                    }
                    throw new IllegalArgumentException("The third part must not be null");
                }
                throw new IllegalArgumentException("The payload (second part) must not be null");
            } catch (ParseException e10) {
                throw new ParseException("Invalid JWS header: " + e10.getMessage(), 0);
            }
        }
        throw new IllegalArgumentException("The first part must not be null");
    }
}
