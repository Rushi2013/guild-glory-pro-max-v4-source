package com.android.apksig.internal.pkcs7;
@com.android.apksig.internal.asn1.Asn1Class(type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class AlgorithmIdentifier {
    @com.android.apksig.internal.asn1.Asn1Field(index = 0, type = com.android.apksig.internal.asn1.Asn1Type.OBJECT_IDENTIFIER)
    public java.lang.String algorithm;
    @com.android.apksig.internal.asn1.Asn1Field(index = 1, optional = true, type = com.android.apksig.internal.asn1.Asn1Type.ANY)
    public com.android.apksig.internal.asn1.Asn1OpaqueObject parameters;

    /* renamed from: com.android.apksig.internal.pkcs7.AlgorithmIdentifier$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$android$apksig$internal$apk$v1$DigestAlgorithm = null;

        static {
                com.android.apksig.internal.apk.v1.DigestAlgorithm[] r0 = com.android.apksig.internal.apk.v1.DigestAlgorithm.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.android.apksig.internal.pkcs7.AlgorithmIdentifier.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$v1$DigestAlgorithm = r0
                int[] r0 = com.android.apksig.internal.pkcs7.AlgorithmIdentifier.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$v1$DigestAlgorithm     // Catch: java.lang.NoSuchFieldError -> L15
                com.android.apksig.internal.apk.v1.DigestAlgorithm r1 = com.android.apksig.internal.apk.v1.DigestAlgorithm.SHA1     // Catch: java.lang.NoSuchFieldError -> L15
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L15
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L15
                goto L16
            L15:
                r0 = move-exception
            L16:
                int[] r0 = com.android.apksig.internal.pkcs7.AlgorithmIdentifier.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$v1$DigestAlgorithm     // Catch: java.lang.NoSuchFieldError -> L22
                com.android.apksig.internal.apk.v1.DigestAlgorithm r1 = com.android.apksig.internal.apk.v1.DigestAlgorithm.SHA256     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                goto L23
            L22:
                r0 = move-exception
            L23:
                return
        }
    }

    public AlgorithmIdentifier() {
            r0 = this;
            r0.<init>()
            return
    }

    public AlgorithmIdentifier(java.lang.String r1, com.android.apksig.internal.asn1.Asn1OpaqueObject r2) {
            r0 = this;
            r0.<init>()
            r0.algorithm = r1
            r0.parameters = r2
            return
    }

    public static java.lang.String getJcaDigestAlgorithm(java.lang.String r4) throws java.security.SignatureException {
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_DIGEST_ALG
            java.lang.Object r0 = r0.get(r4)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto Lb
            return r0
        Lb:
            java.security.SignatureException r1 = new java.security.SignatureException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Unsupported digest algorithm: "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    public static java.lang.String getJcaSignatureAlgorithm(java.lang.String r6, java.lang.String r7) throws java.security.SignatureException {
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_SIGNATURE_ALG
            java.lang.Object r0 = r0.get(r7)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto Lb
            return r0
        Lb:
            java.lang.String r1 = "1.2.840.113549.1.1.1"
            boolean r1 = r1.equals(r7)
            if (r1 == 0) goto L16
            java.lang.String r1 = "RSA"
            goto L2b
        L16:
            java.lang.String r1 = "1.2.840.10040.4.1"
            boolean r1 = r1.equals(r7)
            if (r1 == 0) goto L21
            java.lang.String r1 = "DSA"
            goto L2b
        L21:
            java.lang.String r1 = "1.2.840.10045.2.1"
            boolean r1 = r1.equals(r7)
            if (r1 == 0) goto L6a
            java.lang.String r1 = "ECDSA"
        L2b:
            java.lang.String r2 = getJcaDigestAlgorithm(r6)
            java.lang.String r3 = "SHA-"
            boolean r4 = r2.startsWith(r3)
            if (r4 == 0) goto L52
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "SHA"
            java.lang.StringBuilder r4 = r4.append(r5)
            int r3 = r3.length()
            java.lang.String r3 = r2.substring(r3)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r2 = r3.toString()
        L52:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.StringBuilder r3 = r3.append(r2)
            java.lang.String r4 = "with"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r3 = r3.toString()
            return r3
        L6a:
            java.security.SignatureException r1 = new java.security.SignatureException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Unsupported JCA Signature algorithm . Digest algorithm: "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r6)
            java.lang.String r3 = ", signature algorithm: "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r7)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    public static com.android.apksig.internal.pkcs7.AlgorithmIdentifier getSignerInfoDigestAlgorithmOid(com.android.apksig.internal.apk.v1.DigestAlgorithm r3) {
            int[] r0 = com.android.apksig.internal.pkcs7.AlgorithmIdentifier.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$v1$DigestAlgorithm
            int r1 = r3.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L2e;
                case 2: goto L24;
                default: goto Lb;
            }
        Lb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unsupported digest algorithm: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L24:
            com.android.apksig.internal.pkcs7.AlgorithmIdentifier r0 = new com.android.apksig.internal.pkcs7.AlgorithmIdentifier
            java.lang.String r1 = "2.16.840.1.101.3.4.2.1"
            com.android.apksig.internal.asn1.Asn1OpaqueObject r2 = com.android.apksig.internal.asn1.Asn1DerEncoder.ASN1_DER_NULL
            r0.<init>(r1, r2)
            return r0
        L2e:
            com.android.apksig.internal.pkcs7.AlgorithmIdentifier r0 = new com.android.apksig.internal.pkcs7.AlgorithmIdentifier
            java.lang.String r1 = "1.3.14.3.2.26"
            com.android.apksig.internal.asn1.Asn1OpaqueObject r2 = com.android.apksig.internal.asn1.Asn1DerEncoder.ASN1_DER_NULL
            r0.<init>(r1, r2)
            return r0
    }

    public static com.android.apksig.internal.util.Pair<java.lang.String, com.android.apksig.internal.pkcs7.AlgorithmIdentifier> getSignerInfoSignatureAlgorithm(java.security.PublicKey r6, com.android.apksig.internal.apk.v1.DigestAlgorithm r7, boolean r8) throws java.security.InvalidKeyException {
            java.lang.String r0 = r6.getAlgorithm()
            int[] r1 = com.android.apksig.internal.pkcs7.AlgorithmIdentifier.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$v1$DigestAlgorithm
            int r2 = r7.ordinal()
            r1 = r1[r2]
            java.lang.String r2 = "Unexpected digest algorithm: "
            switch(r1) {
                case 1: goto L2b;
                case 2: goto L28;
                default: goto L11;
            }
        L11:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.StringBuilder r2 = r2.append(r7)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L28:
            java.lang.String r1 = "SHA256"
            goto L2e
        L2b:
            java.lang.String r1 = "SHA1"
        L2e:
            java.lang.String r3 = "RSA"
            boolean r3 = r3.equalsIgnoreCase(r0)
            java.lang.String r4 = "1.2.840.113549.1.1.1"
            if (r3 != 0) goto Ldd
            boolean r3 = r4.equals(r0)
            if (r3 == 0) goto L40
            goto Ldd
        L40:
            java.lang.String r3 = "DSA"
            boolean r3 = r3.equalsIgnoreCase(r0)
            if (r3 == 0) goto L9b
            int[] r3 = com.android.apksig.internal.pkcs7.AlgorithmIdentifier.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$v1$DigestAlgorithm
            int r4 = r7.ordinal()
            r3 = r3[r4]
            switch(r3) {
                case 1: goto L74;
                case 2: goto L6a;
                default: goto L53;
            }
        L53:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.StringBuilder r2 = r4.append(r2)
            java.lang.StringBuilder r2 = r2.append(r7)
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        L6a:
            com.android.apksig.internal.pkcs7.AlgorithmIdentifier r2 = new com.android.apksig.internal.pkcs7.AlgorithmIdentifier
            java.lang.String r3 = "2.16.840.1.101.3.4.3.2"
            com.android.apksig.internal.asn1.Asn1OpaqueObject r4 = com.android.apksig.internal.asn1.Asn1DerEncoder.ASN1_DER_NULL
            r2.<init>(r3, r4)
            goto L7e
        L74:
            com.android.apksig.internal.pkcs7.AlgorithmIdentifier r2 = new com.android.apksig.internal.pkcs7.AlgorithmIdentifier
            java.lang.String r3 = "1.2.840.10040.4.1"
            com.android.apksig.internal.asn1.Asn1OpaqueObject r4 = com.android.apksig.internal.asn1.Asn1DerEncoder.ASN1_DER_NULL
            r2.<init>(r3, r4)
        L7e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.StringBuilder r3 = r3.append(r1)
            if (r8 == 0) goto L8c
            java.lang.String r4 = "withDetDSA"
            goto L8e
        L8c:
            java.lang.String r4 = "withDSA"
        L8e:
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.android.apksig.internal.util.Pair r4 = com.android.apksig.internal.util.Pair.of(r3, r2)
            return r4
        L9b:
            java.lang.String r2 = "EC"
            boolean r2 = r2.equalsIgnoreCase(r0)
            if (r2 == 0) goto Lc4
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r2 = r2.append(r1)
            java.lang.String r3 = "withECDSA"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.android.apksig.internal.pkcs7.AlgorithmIdentifier r3 = new com.android.apksig.internal.pkcs7.AlgorithmIdentifier
            java.lang.String r4 = "1.2.840.10045.2.1"
            com.android.apksig.internal.asn1.Asn1OpaqueObject r5 = com.android.apksig.internal.asn1.Asn1DerEncoder.ASN1_DER_NULL
            r3.<init>(r4, r5)
            com.android.apksig.internal.util.Pair r2 = com.android.apksig.internal.util.Pair.of(r2, r3)
            return r2
        Lc4:
            java.security.InvalidKeyException r2 = new java.security.InvalidKeyException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Unsupported key algorithm: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        Ldd:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r2 = r2.append(r1)
            java.lang.String r3 = "withRSA"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.android.apksig.internal.pkcs7.AlgorithmIdentifier r3 = new com.android.apksig.internal.pkcs7.AlgorithmIdentifier
            com.android.apksig.internal.asn1.Asn1OpaqueObject r5 = com.android.apksig.internal.asn1.Asn1DerEncoder.ASN1_DER_NULL
            r3.<init>(r4, r5)
            com.android.apksig.internal.util.Pair r2 = com.android.apksig.internal.util.Pair.of(r2, r3)
            return r2
    }
}
