package com.android.apksig.internal.apk.v1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public abstract class V1SchemeSigner {
    private static final java.util.jar.Attributes.Name ATTRIBUTE_NAME_CREATED_BY = null;
    private static final java.lang.String ATTRIBUTE_VALUE_MANIFEST_VERSION = "1.0";
    private static final java.lang.String ATTRIBUTE_VALUE_SIGNATURE_VERSION = "1.0";
    public static final java.lang.String MANIFEST_ENTRY_NAME = "META-INF/MANIFEST.MF";
    private static final java.util.jar.Attributes.Name SF_ATTRIBUTE_NAME_ANDROID_APK_SIGNED_NAME = null;

    /* renamed from: com.android.apksig.internal.apk.v1.V1SchemeSigner$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$android$apksig$internal$apk$v1$DigestAlgorithm = null;

        static {
                com.android.apksig.internal.apk.v1.DigestAlgorithm[] r0 = com.android.apksig.internal.apk.v1.DigestAlgorithm.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.android.apksig.internal.apk.v1.V1SchemeSigner.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$v1$DigestAlgorithm = r0
                int[] r0 = com.android.apksig.internal.apk.v1.V1SchemeSigner.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$v1$DigestAlgorithm     // Catch: java.lang.NoSuchFieldError -> L15
                com.android.apksig.internal.apk.v1.DigestAlgorithm r1 = com.android.apksig.internal.apk.v1.DigestAlgorithm.SHA1     // Catch: java.lang.NoSuchFieldError -> L15
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L15
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L15
                goto L16
            L15:
                r0 = move-exception
            L16:
                int[] r0 = com.android.apksig.internal.apk.v1.V1SchemeSigner.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$v1$DigestAlgorithm     // Catch: java.lang.NoSuchFieldError -> L22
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

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class OutputManifestFile {
        public byte[] contents;
        public java.util.SortedMap<java.lang.String, byte[]> individualSectionsContents;
        public java.util.jar.Attributes mainSectionAttributes;

        public OutputManifestFile() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class SignerConfig {
        public java.util.List<java.security.cert.X509Certificate> certificates;
        public boolean deterministicDsaSigning;
        public java.lang.String name;
        public java.security.PrivateKey privateKey;
        public com.android.apksig.internal.apk.v1.DigestAlgorithm signatureDigestAlgorithm;

        public SignerConfig() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            java.util.jar.Attributes$Name r0 = new java.util.jar.Attributes$Name
            java.lang.String r1 = "Created-By"
            r0.<init>(r1)
            com.android.apksig.internal.apk.v1.V1SchemeSigner.ATTRIBUTE_NAME_CREATED_BY = r0
            java.util.jar.Attributes$Name r0 = new java.util.jar.Attributes$Name
            java.lang.String r1 = "X-Android-APK-Signed"
            r0.<init>(r1)
            com.android.apksig.internal.apk.v1.V1SchemeSigner.SF_ATTRIBUTE_NAME_ANDROID_APK_SIGNED_NAME = r0
            return
    }

    private V1SchemeSigner() {
            r0 = this;
            r0.<init>()
            return
    }

    private static void checkEntryNameValid(java.lang.String r5) throws com.android.apksig.apk.ApkFormatException {
            char[] r0 = r5.toCharArray()
            int r1 = r0.length
            r2 = 0
        L6:
            if (r2 >= r1) goto L2b
            char r3 = r0[r2]
            r4 = 13
            if (r3 == r4) goto L17
            r4 = 10
            if (r3 == r4) goto L17
            if (r3 == 0) goto L17
            int r2 = r2 + 1
            goto L6
        L17:
            com.android.apksig.apk.ApkFormatException r0 = new com.android.apksig.apk.ApkFormatException
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r5}
            java.lang.String r2 = "Unsupported character 0x%1$02x in ZIP entry name \"%2$s\""
            java.lang.String r1 = java.lang.String.format(r2, r1)
            r0.<init>(r1)
            throw r0
        L2b:
            return
    }

    public static com.android.apksig.internal.apk.v1.V1SchemeSigner.OutputManifestFile generateManifestFile(com.android.apksig.internal.apk.v1.DigestAlgorithm r13, java.util.Map<java.lang.String, byte[]> r14, byte[] r15) throws com.android.apksig.apk.ApkFormatException {
            java.lang.String r0 = "Failed to write in-memory MANIFEST.MF"
            r1 = 0
            if (r15 == 0) goto L1a
            java.util.jar.Manifest r2 = new java.util.jar.Manifest     // Catch: java.io.IOException -> L11
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream     // Catch: java.io.IOException -> L11
            r3.<init>(r15)     // Catch: java.io.IOException -> L11
            r2.<init>(r3)     // Catch: java.io.IOException -> L11
            r1 = r2
            goto L1a
        L11:
            r0 = move-exception
            com.android.apksig.apk.ApkFormatException r2 = new com.android.apksig.apk.ApkFormatException
            java.lang.String r3 = "Malformed source META-INF/MANIFEST.MF"
            r2.<init>(r3, r0)
            throw r2
        L1a:
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream
            r2.<init>()
            java.util.jar.Attributes r3 = new java.util.jar.Attributes
            r3.<init>()
            if (r1 == 0) goto L2e
            java.util.jar.Attributes r4 = r1.getMainAttributes()
            r3.putAll(r4)
            goto L35
        L2e:
            java.util.jar.Attributes$Name r4 = java.util.jar.Attributes.Name.MANIFEST_VERSION
            java.lang.String r5 = "1.0"
            r3.put(r4, r5)
        L35:
            com.android.apksig.internal.jar.ManifestWriter.writeMainSection(r2, r3)     // Catch: java.io.IOException -> La3
            java.util.ArrayList r4 = new java.util.ArrayList
            java.util.Set r5 = r14.keySet()
            r4.<init>(r5)
            java.util.Collections.sort(r4)
            java.util.TreeMap r5 = new java.util.TreeMap
            r5.<init>()
            java.lang.String r6 = getEntryDigestAttributeName(r13)
            java.util.Iterator r7 = r4.iterator()
        L52:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L93
            java.lang.Object r8 = r7.next()
            java.lang.String r8 = (java.lang.String) r8
            checkEntryNameValid(r8)
            java.lang.Object r9 = r14.get(r8)
            byte[] r9 = (byte[]) r9
            java.util.jar.Attributes r10 = new java.util.jar.Attributes
            r10.<init>()
            java.util.Base64$Encoder r11 = java.util.Base64.getEncoder()
            java.lang.String r11 = r11.encodeToString(r9)
            r10.putValue(r6, r11)
            java.io.ByteArrayOutputStream r11 = new java.io.ByteArrayOutputStream
            r11.<init>()
            com.android.apksig.internal.jar.ManifestWriter.writeIndividualSection(r11, r8, r10)     // Catch: java.io.IOException -> L8c
            byte[] r12 = r11.toByteArray()     // Catch: java.io.IOException -> L8c
            r2.write(r12)     // Catch: java.io.IOException -> L8c
            r5.put(r8, r12)
            goto L52
        L8c:
            r7 = move-exception
            java.lang.RuntimeException r12 = new java.lang.RuntimeException
            r12.<init>(r0, r7)
            throw r12
        L93:
            com.android.apksig.internal.apk.v1.V1SchemeSigner$OutputManifestFile r0 = new com.android.apksig.internal.apk.v1.V1SchemeSigner$OutputManifestFile
            r0.<init>()
            byte[] r7 = r2.toByteArray()
            r0.contents = r7
            r0.mainSectionAttributes = r3
            r0.individualSectionsContents = r5
            return r0
        La3:
            r4 = move-exception
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            r5.<init>(r0, r4)
            throw r5
    }

    private static byte[] generateSignatureBlock(com.android.apksig.internal.apk.v1.V1SchemeSigner.SignerConfig r12, byte[] r13) throws java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.cert.CertificateException, java.security.SignatureException {
            java.lang.String r0 = " signature using public key from certificate"
            java.lang.String r1 = "Failed to verify generated "
            java.lang.String r2 = "Failed to sign using "
            java.util.List<java.security.cert.X509Certificate> r3 = r12.certificates
            r4 = 0
            java.lang.Object r4 = r3.get(r4)
            java.security.cert.X509Certificate r4 = (java.security.cert.X509Certificate) r4
            java.security.PublicKey r5 = r4.getPublicKey()
            com.android.apksig.internal.apk.v1.DigestAlgorithm r6 = r12.signatureDigestAlgorithm
            boolean r7 = r12.deterministicDsaSigning
            com.android.apksig.internal.util.Pair r7 = com.android.apksig.internal.pkcs7.AlgorithmIdentifier.getSignerInfoSignatureAlgorithm(r5, r6, r7)
            java.lang.Object r8 = r7.getFirst()
            java.lang.String r8 = (java.lang.String) r8
            java.security.Signature r9 = java.security.Signature.getInstance(r8)     // Catch: java.security.SignatureException -> L9f java.security.InvalidKeyException -> Lb7
            java.security.PrivateKey r10 = r12.privateKey     // Catch: java.security.SignatureException -> L9f java.security.InvalidKeyException -> Lb7
            r9.initSign(r10)     // Catch: java.security.SignatureException -> L9f java.security.InvalidKeyException -> Lb7
            r9.update(r13)     // Catch: java.security.SignatureException -> L9f java.security.InvalidKeyException -> Lb7
            byte[] r2 = r9.sign()     // Catch: java.security.SignatureException -> L9f java.security.InvalidKeyException -> Lb7
            java.security.Signature r9 = java.security.Signature.getInstance(r8)     // Catch: java.security.SignatureException -> L67 java.security.InvalidKeyException -> L83
            r9.initVerify(r5)     // Catch: java.security.SignatureException -> L67 java.security.InvalidKeyException -> L83
            r9.update(r13)     // Catch: java.security.SignatureException -> L67 java.security.InvalidKeyException -> L83
            boolean r10 = r9.verify(r2)     // Catch: java.security.SignatureException -> L67 java.security.InvalidKeyException -> L83
            if (r10 == 0) goto L5f
        L44:
            com.android.apksig.internal.pkcs7.AlgorithmIdentifier r0 = com.android.apksig.internal.pkcs7.AlgorithmIdentifier.getSignerInfoDigestAlgorithmOid(r6)
            java.lang.Object r1 = r7.getSecond()
            com.android.apksig.internal.pkcs7.AlgorithmIdentifier r1 = (com.android.apksig.internal.pkcs7.AlgorithmIdentifier) r1
            r9 = 0
            byte[] r9 = com.android.apksig.internal.apk.ApkSigningBlockUtils.generatePkcs7DerEncodedMessage(r2, r9, r3, r0, r1)     // Catch: java.security.cert.CertificateEncodingException -> L54 com.android.apksig.internal.asn1.Asn1EncodingException -> L56
            return r9
        L54:
            r9 = move-exception
            goto L57
        L56:
            r9 = move-exception
        L57:
            java.security.SignatureException r10 = new java.security.SignatureException
            java.lang.String r11 = "Failed to encode signature block"
            r10.<init>(r11)
            throw r10
        L5f:
            java.security.SignatureException r10 = new java.security.SignatureException     // Catch: java.security.SignatureException -> L67 java.security.InvalidKeyException -> L83
            java.lang.String r11 = "Signature did not verify"
            r10.<init>(r11)     // Catch: java.security.SignatureException -> L67 java.security.InvalidKeyException -> L83
            throw r10     // Catch: java.security.SignatureException -> L67 java.security.InvalidKeyException -> L83
        L67:
            r9 = move-exception
            java.security.SignatureException r10 = new java.security.SignatureException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.StringBuilder r1 = r11.append(r1)
            java.lang.StringBuilder r1 = r1.append(r8)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            r10.<init>(r0, r9)
            throw r10
        L83:
            r9 = move-exception
            java.security.InvalidKeyException r10 = new java.security.InvalidKeyException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.StringBuilder r1 = r11.append(r1)
            java.lang.StringBuilder r1 = r1.append(r8)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            r10.<init>(r0, r9)
            throw r10
        L9f:
            r0 = move-exception
            java.security.SignatureException r1 = new java.security.SignatureException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.StringBuilder r2 = r9.append(r2)
            java.lang.StringBuilder r2 = r2.append(r8)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2, r0)
            throw r1
        Lb7:
            r0 = move-exception
            java.security.InvalidKeyException r1 = new java.security.InvalidKeyException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.StringBuilder r2 = r9.append(r2)
            java.lang.StringBuilder r2 = r2.append(r8)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2, r0)
            throw r1
    }

    private static byte[] generateSignatureFile(java.util.List<java.lang.Integer> r15, com.android.apksig.internal.apk.v1.DigestAlgorithm r16, java.lang.String r17, com.android.apksig.internal.apk.v1.V1SchemeSigner.OutputManifestFile r18) throws java.security.NoSuchAlgorithmException {
            r1 = r18
            java.lang.String r2 = "Failed to write in-memory .SF file"
            java.util.jar.Manifest r0 = new java.util.jar.Manifest
            r0.<init>()
            r3 = r0
            java.util.jar.Attributes r4 = r3.getMainAttributes()
            java.util.jar.Attributes$Name r0 = java.util.jar.Attributes.Name.SIGNATURE_VERSION
            java.lang.String r5 = "1.0"
            r4.put(r0, r5)
            java.util.jar.Attributes$Name r0 = com.android.apksig.internal.apk.v1.V1SchemeSigner.ATTRIBUTE_NAME_CREATED_BY
            r5 = r17
            r4.put(r0, r5)
            boolean r0 = r15.isEmpty()
            if (r0 != 0) goto L57
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.Iterator r6 = r15.iterator()
        L2b:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L4e
            java.lang.Object r7 = r6.next()
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            int r8 = r0.length()
            if (r8 <= 0) goto L46
            java.lang.String r8 = ", "
            r0.append(r8)
        L46:
            java.lang.String r8 = java.lang.String.valueOf(r7)
            r0.append(r8)
            goto L2b
        L4e:
            java.util.jar.Attributes$Name r6 = com.android.apksig.internal.apk.v1.V1SchemeSigner.SF_ATTRIBUTE_NAME_ANDROID_APK_SIGNED_NAME
            java.lang.String r7 = r0.toString()
            r4.put(r6, r7)
        L57:
            java.security.MessageDigest r6 = getMessageDigestInstance(r16)
            java.lang.String r0 = getManifestDigestAttributeName(r16)
            java.util.Base64$Encoder r7 = java.util.Base64.getEncoder()
            byte[] r8 = r1.contents
            byte[] r8 = r6.digest(r8)
            java.lang.String r7 = r7.encodeToString(r8)
            r4.putValue(r0, r7)
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            r7 = r0
            com.android.apksig.internal.jar.SignatureFileWriter.writeMainSection(r7, r4)     // Catch: java.io.IOException -> Le6
            java.lang.String r8 = getEntryDigestAttributeName(r16)
            java.util.SortedMap<java.lang.String, byte[]> r0 = r1.individualSectionsContents
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L89:
            boolean r9 = r0.hasNext()
            if (r9 == 0) goto Lc4
            java.lang.Object r9 = r0.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            java.lang.Object r10 = r9.getKey()
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r11 = r9.getValue()
            byte[] r11 = (byte[]) r11
            byte[] r12 = r6.digest(r11)
            java.util.jar.Attributes r13 = new java.util.jar.Attributes
            r13.<init>()
            java.util.Base64$Encoder r14 = java.util.Base64.getEncoder()
            java.lang.String r14 = r14.encodeToString(r12)
            r13.putValue(r8, r14)
            com.android.apksig.internal.jar.SignatureFileWriter.writeIndividualSection(r7, r10, r13)     // Catch: java.io.IOException -> Lbb
            goto L89
        Lbb:
            r0 = move-exception
            r14 = r0
            r0 = r14
            java.lang.RuntimeException r14 = new java.lang.RuntimeException
            r14.<init>(r2, r0)
            throw r14
        Lc4:
            int r0 = r7.size()
            if (r0 <= 0) goto Le1
            int r0 = r7.size()
            int r0 = r0 % 1024
            if (r0 != 0) goto Le1
            com.android.apksig.internal.jar.SignatureFileWriter.writeSectionDelimiter(r7)     // Catch: java.io.IOException -> Ld6
            goto Le1
        Ld6:
            r0 = move-exception
            r2 = r0
            r0 = r2
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r9 = "Failed to write to ByteArrayOutputStream"
            r2.<init>(r9, r0)
            throw r2
        Le1:
            byte[] r0 = r7.toByteArray()
            return r0
        Le6:
            r0 = move-exception
            r8 = r0
            r0 = r8
            java.lang.RuntimeException r8 = new java.lang.RuntimeException
            r8.<init>(r2, r0)
            throw r8
    }

    private static java.lang.String getEntryDigestAttributeName(com.android.apksig.internal.apk.v1.DigestAlgorithm r3) {
            int[] r0 = com.android.apksig.internal.apk.v1.V1SchemeSigner.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$v1$DigestAlgorithm
            int r1 = r3.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L27;
                case 2: goto L24;
                default: goto Lb;
            }
        Lb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unexpected content digest algorithm: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L24:
            java.lang.String r0 = "SHA-256-Digest"
            return r0
        L27:
            java.lang.String r0 = "SHA1-Digest"
            return r0
    }

    public static java.lang.String getJcaMessageDigestAlgorithm(com.android.apksig.internal.apk.v1.DigestAlgorithm r1) {
            java.lang.String r0 = r1.getJcaMessageDigestAlgorithm()
            return r0
    }

    private static java.lang.String getManifestDigestAttributeName(com.android.apksig.internal.apk.v1.DigestAlgorithm r3) {
            int[] r0 = com.android.apksig.internal.apk.v1.V1SchemeSigner.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$v1$DigestAlgorithm
            int r1 = r3.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L27;
                case 2: goto L24;
                default: goto Lb;
            }
        Lb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unexpected content digest algorithm: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L24:
            java.lang.String r0 = "SHA-256-Digest-Manifest"
            return r0
        L27:
            java.lang.String r0 = "SHA1-Digest-Manifest"
            return r0
    }

    private static java.security.MessageDigest getMessageDigestInstance(com.android.apksig.internal.apk.v1.DigestAlgorithm r2) throws java.security.NoSuchAlgorithmException {
            java.lang.String r0 = r2.getJcaMessageDigestAlgorithm()
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r0)
            return r1
    }

    public static java.util.Set<java.lang.String> getOutputEntryNames(java.util.List<com.android.apksig.internal.apk.v1.V1SchemeSigner.SignerConfig> r8) {
            java.util.HashSet r0 = new java.util.HashSet
            int r1 = r8.size()
            int r1 = r1 * 2
            int r1 = r1 + 1
            r0.<init>(r1)
            java.util.Iterator r1 = r8.iterator()
        L11:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L71
            java.lang.Object r2 = r1.next()
            com.android.apksig.internal.apk.v1.V1SchemeSigner$SignerConfig r2 = (com.android.apksig.internal.apk.v1.V1SchemeSigner.SignerConfig) r2
            java.lang.String r3 = r2.name
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "META-INF/"
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r3)
            java.lang.String r6 = ".SF"
            java.lang.StringBuilder r4 = r4.append(r6)
            java.lang.String r4 = r4.toString()
            r0.add(r4)
            java.util.List<java.security.cert.X509Certificate> r4 = r2.certificates
            r6 = 0
            java.lang.Object r4 = r4.get(r6)
            java.security.cert.X509Certificate r4 = (java.security.cert.X509Certificate) r4
            java.security.PublicKey r4 = r4.getPublicKey()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r5 = r6.append(r5)
            java.lang.StringBuilder r5 = r5.append(r3)
            java.lang.String r6 = "."
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r6 = r4.getAlgorithm()
            java.util.Locale r7 = java.util.Locale.US
            java.lang.String r6 = r6.toUpperCase(r7)
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            r0.add(r5)
            goto L11
        L71:
            java.lang.String r1 = "META-INF/MANIFEST.MF"
            r0.add(r1)
            return r0
    }

    public static java.lang.String getSafeSignerName(java.lang.String r5) {
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L49
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.Locale r1 = java.util.Locale.US
            java.lang.String r1 = r5.toUpperCase(r1)
            char[] r1 = r1.toCharArray()
            r2 = 0
        L16:
            int r3 = r1.length
            r4 = 8
            int r3 = java.lang.Math.min(r3, r4)
            if (r2 >= r3) goto L44
            char r3 = r1[r2]
            r4 = 65
            if (r3 < r4) goto L29
            r4 = 90
            if (r3 <= r4) goto L3e
        L29:
            r4 = 48
            if (r3 < r4) goto L31
            r4 = 57
            if (r3 <= r4) goto L3e
        L31:
            r4 = 45
            if (r3 == r4) goto L3e
            r4 = 95
            if (r3 != r4) goto L3a
            goto L3e
        L3a:
            r0.append(r4)
            goto L41
        L3e:
            r0.append(r3)
        L41:
            int r2 = r2 + 1
            goto L16
        L44:
            java.lang.String r2 = r0.toString()
            return r2
        L49:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Empty name"
            r0.<init>(r1)
            throw r0
    }

    public static com.android.apksig.internal.apk.v1.DigestAlgorithm getSuggestedSignatureDigestAlgorithm(java.security.PublicKey r4, int r5) throws java.security.InvalidKeyException {
            java.lang.String r0 = r4.getAlgorithm()
            java.lang.String r1 = "RSA"
            boolean r1 = r1.equalsIgnoreCase(r0)
            r2 = 18
            if (r1 != 0) goto L57
            java.lang.String r1 = "1.2.840.113549.1.1.1"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L17
            goto L57
        L17:
            java.lang.String r1 = "DSA"
            boolean r1 = r1.equalsIgnoreCase(r0)
            if (r1 == 0) goto L29
            r1 = 21
            if (r5 >= r1) goto L26
            com.android.apksig.internal.apk.v1.DigestAlgorithm r1 = com.android.apksig.internal.apk.v1.DigestAlgorithm.SHA1
            return r1
        L26:
            com.android.apksig.internal.apk.v1.DigestAlgorithm r1 = com.android.apksig.internal.apk.v1.DigestAlgorithm.SHA256
            return r1
        L29:
            java.lang.String r1 = "EC"
            boolean r1 = r1.equalsIgnoreCase(r0)
            if (r1 == 0) goto L3e
            if (r5 < r2) goto L36
            com.android.apksig.internal.apk.v1.DigestAlgorithm r1 = com.android.apksig.internal.apk.v1.DigestAlgorithm.SHA256
            return r1
        L36:
            java.security.InvalidKeyException r1 = new java.security.InvalidKeyException
            java.lang.String r2 = "ECDSA signatures only supported for minSdkVersion 18 and higher"
            r1.<init>(r2)
            throw r1
        L3e:
            java.security.InvalidKeyException r1 = new java.security.InvalidKeyException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Unsupported key algorithm: "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L57:
            if (r5 >= r2) goto L5c
            com.android.apksig.internal.apk.v1.DigestAlgorithm r1 = com.android.apksig.internal.apk.v1.DigestAlgorithm.SHA1
            return r1
        L5c:
            com.android.apksig.internal.apk.v1.DigestAlgorithm r1 = com.android.apksig.internal.apk.v1.DigestAlgorithm.SHA256
            return r1
    }

    public static boolean isJarEntryDigestNeededInManifest(java.lang.String r5) {
            java.lang.String r0 = "/"
            boolean r0 = r5.endsWith(r0)
            r1 = 0
            if (r0 == 0) goto La
            return r1
        La:
            java.lang.String r0 = "META-INF/"
            boolean r2 = r5.startsWith(r0)
            r3 = 1
            if (r2 != 0) goto L14
            return r3
        L14:
            r2 = 47
            int r4 = r0.length()
            int r2 = r5.indexOf(r2, r4)
            r4 = -1
            if (r2 == r4) goto L22
            return r3
        L22:
            int r0 = r0.length()
            java.lang.String r0 = r5.substring(r0)
            java.util.Locale r2 = java.util.Locale.US
            java.lang.String r0 = r0.toLowerCase(r2)
            java.lang.String r2 = "manifest.mf"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L63
            java.lang.String r2 = ".sf"
            boolean r2 = r0.endsWith(r2)
            if (r2 != 0) goto L63
            java.lang.String r2 = ".rsa"
            boolean r2 = r0.endsWith(r2)
            if (r2 != 0) goto L63
            java.lang.String r2 = ".dsa"
            boolean r2 = r0.endsWith(r2)
            if (r2 != 0) goto L63
            java.lang.String r2 = ".ec"
            boolean r2 = r0.endsWith(r2)
            if (r2 != 0) goto L63
            java.lang.String r2 = "sig-"
            boolean r2 = r0.startsWith(r2)
            if (r2 == 0) goto L62
            goto L63
        L62:
            return r3
        L63:
            return r1
    }

    public static java.util.List<com.android.apksig.internal.util.Pair<java.lang.String, byte[]>> sign(java.util.List<com.android.apksig.internal.apk.v1.V1SchemeSigner.SignerConfig> r2, com.android.apksig.internal.apk.v1.DigestAlgorithm r3, java.util.Map<java.lang.String, byte[]> r4, java.util.List<java.lang.Integer> r5, byte[] r6, java.lang.String r7) throws java.security.NoSuchAlgorithmException, com.android.apksig.apk.ApkFormatException, java.security.InvalidKeyException, java.security.cert.CertificateException, java.security.SignatureException {
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L10
        L7:
            com.android.apksig.internal.apk.v1.V1SchemeSigner$OutputManifestFile r0 = generateManifestFile(r3, r4, r6)
            java.util.List r1 = signManifest(r2, r3, r5, r7, r0)
            return r1
        L10:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "At least one signer config must be provided"
            r0.<init>(r1)
            throw r0
    }

    public static java.util.List<com.android.apksig.internal.util.Pair<java.lang.String, byte[]>> signManifest(java.util.List<com.android.apksig.internal.apk.v1.V1SchemeSigner.SignerConfig> r16, com.android.apksig.internal.apk.v1.DigestAlgorithm r17, java.util.List<java.lang.Integer> r18, java.lang.String r19, com.android.apksig.internal.apk.v1.V1SchemeSigner.OutputManifestFile r20) throws java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.cert.CertificateException, java.security.SignatureException {
            r1 = r20
            java.lang.String r2 = "\""
            java.lang.String r3 = "Failed to sign using signer \""
            boolean r0 = r16.isEmpty()
            if (r0 != 0) goto Lfd
            java.util.ArrayList r0 = new java.util.ArrayList
            int r4 = r16.size()
            int r4 = r4 * 2
            int r4 = r4 + 1
            r0.<init>(r4)
            r4 = r0
            r5 = r17
            r6 = r18
            r7 = r19
            byte[] r8 = generateSignatureFile(r6, r5, r7, r1)
            java.util.Iterator r0 = r16.iterator()
        L29:
            boolean r9 = r0.hasNext()
            if (r9 == 0) goto Lf1
            java.lang.Object r9 = r0.next()
            com.android.apksig.internal.apk.v1.V1SchemeSigner$SignerConfig r9 = (com.android.apksig.internal.apk.v1.V1SchemeSigner.SignerConfig) r9
            java.lang.String r10 = r9.name
            byte[] r11 = generateSignatureBlock(r9, r8)     // Catch: java.security.SignatureException -> L97 java.security.cert.CertificateException -> Lb5 java.security.InvalidKeyException -> Ld3
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = "META-INF/"
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.StringBuilder r12 = r12.append(r10)
            java.lang.String r14 = ".SF"
            java.lang.StringBuilder r12 = r12.append(r14)
            java.lang.String r12 = r12.toString()
            com.android.apksig.internal.util.Pair r12 = com.android.apksig.internal.util.Pair.of(r12, r8)
            r4.add(r12)
            java.util.List<java.security.cert.X509Certificate> r12 = r9.certificates
            r14 = 0
            java.lang.Object r12 = r12.get(r14)
            java.security.cert.X509Certificate r12 = (java.security.cert.X509Certificate) r12
            java.security.PublicKey r12 = r12.getPublicKey()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.StringBuilder r13 = r14.append(r13)
            java.lang.StringBuilder r13 = r13.append(r10)
            java.lang.String r14 = "."
            java.lang.StringBuilder r13 = r13.append(r14)
            java.lang.String r14 = r12.getAlgorithm()
            java.util.Locale r15 = java.util.Locale.US
            java.lang.String r14 = r14.toUpperCase(r15)
            java.lang.StringBuilder r13 = r13.append(r14)
            java.lang.String r13 = r13.toString()
            com.android.apksig.internal.util.Pair r14 = com.android.apksig.internal.util.Pair.of(r13, r11)
            r4.add(r14)
            goto L29
        L97:
            r0 = move-exception
            r11 = r0
            r0 = r11
            java.security.SignatureException r11 = new java.security.SignatureException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.StringBuilder r3 = r12.append(r3)
            java.lang.StringBuilder r3 = r3.append(r10)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r2 = r2.toString()
            r11.<init>(r2, r0)
            throw r11
        Lb5:
            r0 = move-exception
            r11 = r0
            r0 = r11
            java.security.cert.CertificateException r11 = new java.security.cert.CertificateException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.StringBuilder r3 = r12.append(r3)
            java.lang.StringBuilder r3 = r3.append(r10)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r2 = r2.toString()
            r11.<init>(r2, r0)
            throw r11
        Ld3:
            r0 = move-exception
            r11 = r0
            r0 = r11
            java.security.InvalidKeyException r11 = new java.security.InvalidKeyException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.StringBuilder r3 = r12.append(r3)
            java.lang.StringBuilder r3 = r3.append(r10)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r2 = r2.toString()
            r11.<init>(r2, r0)
            throw r11
        Lf1:
            java.lang.String r0 = "META-INF/MANIFEST.MF"
            byte[] r2 = r1.contents
            com.android.apksig.internal.util.Pair r0 = com.android.apksig.internal.util.Pair.of(r0, r2)
            r4.add(r0)
            return r4
        Lfd:
            r5 = r17
            r6 = r18
            r7 = r19
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "At least one signer config must be provided"
            r0.<init>(r2)
            throw r0
    }
}
