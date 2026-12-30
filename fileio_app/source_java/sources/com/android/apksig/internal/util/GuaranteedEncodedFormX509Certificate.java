package com.android.apksig.internal.util;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class GuaranteedEncodedFormX509Certificate extends com.android.apksig.internal.util.DelegatingX509Certificate {
    private static final long serialVersionUID = 1;
    private final byte[] mEncodedForm;
    private int mHash;

    public GuaranteedEncodedFormX509Certificate(java.security.cert.X509Certificate r2, byte[] r3) {
            r1 = this;
            r1.<init>(r2)
            r0 = -1
            r1.mHash = r0
            if (r3 == 0) goto Lf
            java.lang.Object r0 = r3.clone()
            byte[] r0 = (byte[]) r0
            goto L10
        Lf:
            r0 = 0
        L10:
            r1.mEncodedForm = r0
            return
    }

    @Override // java.security.cert.Certificate
    public boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r3 != r4) goto L4
            r0 = 1
            return r0
        L4:
            boolean r0 = r4 instanceof java.security.cert.X509Certificate
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            byte[] r0 = r3.getEncoded()     // Catch: java.security.cert.CertificateEncodingException -> L1a
            r2 = r4
            java.security.cert.X509Certificate r2 = (java.security.cert.X509Certificate) r2     // Catch: java.security.cert.CertificateEncodingException -> L1a
            byte[] r2 = r2.getEncoded()     // Catch: java.security.cert.CertificateEncodingException -> L1a
            boolean r1 = java.util.Arrays.equals(r0, r2)     // Catch: java.security.cert.CertificateEncodingException -> L1a
            return r1
        L1a:
            r0 = move-exception
            return r1
    }

    @Override // com.android.apksig.internal.util.DelegatingX509Certificate, java.security.cert.Certificate
    public byte[] getEncoded() throws java.security.cert.CertificateEncodingException {
            r1 = this;
            byte[] r0 = r1.mEncodedForm
            if (r0 == 0) goto Ld
            byte[] r0 = r1.mEncodedForm
            java.lang.Object r0 = r0.clone()
            byte[] r0 = (byte[]) r0
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
    }

    @Override // java.security.cert.Certificate
    public int hashCode() {
            r2 = this;
            int r0 = r2.mHash
            r1 = -1
            if (r0 != r1) goto L14
            byte[] r0 = r2.getEncoded()     // Catch: java.security.cert.CertificateEncodingException -> L10
            int r0 = java.util.Arrays.hashCode(r0)     // Catch: java.security.cert.CertificateEncodingException -> L10
            r2.mHash = r0     // Catch: java.security.cert.CertificateEncodingException -> L10
            goto L14
        L10:
            r0 = move-exception
            r1 = 0
            r2.mHash = r1
        L14:
            int r0 = r2.mHash
            return r0
    }
}
