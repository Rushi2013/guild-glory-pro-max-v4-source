package com.android.apksig.internal.apk.v1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public abstract class V1SchemeVerifier {
    private static final java.lang.String[] JB_MR2_AND_NEWER_DIGEST_ALGS = null;
    private static final java.util.Map<java.lang.String, java.lang.Integer> MIN_SDK_VESION_FROM_WHICH_DIGEST_SUPPORTED_IN_MANIFEST = null;
    private static final java.util.Map<java.lang.String, java.lang.String> UPPER_CASE_JCA_DIGEST_ALG_TO_CANONICAL = null;

    /* renamed from: com.android.apksig.internal.apk.v1.V1SchemeVerifier$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class NamedDigest {
        public final byte[] digest;
        public final java.lang.String jcaDigestAlgorithm;

        private NamedDigest(java.lang.String r1, byte[] r2) {
                r0 = this;
                r0.<init>()
                r0.jcaDigestAlgorithm = r1
                r0.digest = r2
                return
        }

        /* synthetic */ NamedDigest(java.lang.String r1, byte[] r2, com.android.apksig.internal.apk.v1.V1SchemeVerifier.AnonymousClass1 r3) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }
    }

    @com.android.apksig.internal.asn1.Asn1Class(type = com.android.apksig.internal.asn1.Asn1Type.CHOICE)
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class ObjectIdentifierChoice {
        @com.android.apksig.internal.asn1.Asn1Field(type = com.android.apksig.internal.asn1.Asn1Type.OBJECT_IDENTIFIER)
        public java.lang.String value;

        public ObjectIdentifierChoice() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    @com.android.apksig.internal.asn1.Asn1Class(type = com.android.apksig.internal.asn1.Asn1Type.CHOICE)
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class OctetStringChoice {
        @com.android.apksig.internal.asn1.Asn1Field(type = com.android.apksig.internal.asn1.Asn1Type.OCTET_STRING)
        public byte[] value;

        public OctetStringChoice() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class Result {
        public final java.util.List<com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo> ignoredSigners;
        private final java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> mErrors;
        private final java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> mWarnings;
        public final java.util.List<com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo> signers;
        public boolean verified;

        /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
        public static class SignerInfo {
            public final java.util.List<java.security.cert.X509Certificate> certChain;
            private final java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> mErrors;
            private final java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> mWarnings;
            public final java.lang.String name;
            public final java.lang.String signatureBlockFileName;
            public final java.lang.String signatureFileName;

            private SignerInfo(java.lang.String r2, java.lang.String r3, java.lang.String r4) {
                    r1 = this;
                    r1.<init>()
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    r1.certChain = r0
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    r1.mWarnings = r0
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    r1.mErrors = r0
                    r1.name = r2
                    r1.signatureBlockFileName = r3
                    r1.signatureFileName = r4
                    return
            }

            /* synthetic */ SignerInfo(java.lang.String r1, java.lang.String r2, java.lang.String r3, com.android.apksig.internal.apk.v1.V1SchemeVerifier.AnonymousClass1 r4) {
                    r0 = this;
                    r0.<init>(r1, r2, r3)
                    return
            }

            static /* synthetic */ boolean access$600(com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo r1) {
                    boolean r0 = r1.containsErrors()
                    return r0
            }

            static /* synthetic */ void access$800(com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo r0, com.android.apksig.ApkVerifier.Issue r1, java.lang.Object[] r2) {
                    r0.addError(r1, r2)
                    return
            }

            static /* synthetic */ void access$900(com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo r0, com.android.apksig.ApkVerifier.Issue r1, java.lang.Object[] r2) {
                    r0.addWarning(r1, r2)
                    return
            }

            private void addError(com.android.apksig.ApkVerifier.Issue r3, java.lang.Object... r4) {
                    r2 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r2.mErrors
                    com.android.apksig.ApkVerifier$IssueWithParams r1 = new com.android.apksig.ApkVerifier$IssueWithParams
                    r1.<init>(r3, r4)
                    r0.add(r1)
                    return
            }

            private void addWarning(com.android.apksig.ApkVerifier.Issue r3, java.lang.Object... r4) {
                    r2 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r2.mWarnings
                    com.android.apksig.ApkVerifier$IssueWithParams r1 = new com.android.apksig.ApkVerifier$IssueWithParams
                    r1.<init>(r3, r4)
                    r0.add(r1)
                    return
            }

            private boolean containsErrors() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mErrors
                    boolean r0 = r0.isEmpty()
                    r0 = r0 ^ 1
                    return r0
            }

            public java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getErrors() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mErrors
                    return r0
            }

            public java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getWarnings() {
                    r1 = this;
                    java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mWarnings
                    return r0
            }
        }

        public Result() {
                r1 = this;
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.signers = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.ignoredSigners = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.mWarnings = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.mErrors = r0
                return
        }

        static /* synthetic */ boolean access$000(com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result r1) {
                boolean r0 = r1.containsErrors()
                return r0
        }

        static /* synthetic */ void access$200(com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result r0, com.android.apksig.ApkVerifier.Issue r1, java.lang.Object[] r2) {
                r0.addError(r1, r2)
                return
        }

        static /* synthetic */ void access$300(com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result r0, com.android.apksig.ApkVerifier.Issue r1, java.lang.Object[] r2) {
                r0.addWarning(r1, r2)
                return
        }

        private void addError(com.android.apksig.ApkVerifier.Issue r3, java.lang.Object... r4) {
                r2 = this;
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r2.mErrors
                com.android.apksig.ApkVerifier$IssueWithParams r1 = new com.android.apksig.ApkVerifier$IssueWithParams
                r1.<init>(r3, r4)
                r0.add(r1)
                return
        }

        private void addWarning(com.android.apksig.ApkVerifier.Issue r3, java.lang.Object... r4) {
                r2 = this;
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r2.mWarnings
                com.android.apksig.ApkVerifier$IssueWithParams r1 = new com.android.apksig.ApkVerifier$IssueWithParams
                r1.<init>(r3, r4)
                r0.add(r1)
                return
        }

        private boolean containsErrors() {
                r4 = this;
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r4.mErrors
                boolean r0 = r0.isEmpty()
                r1 = 1
                if (r0 != 0) goto La
                return r1
            La:
                java.util.List<com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo> r0 = r4.signers
                java.util.Iterator r0 = r0.iterator()
            L10:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L24
                java.lang.Object r2 = r0.next()
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r2 = (com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo) r2
                boolean r3 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$600(r2)
                if (r3 == 0) goto L23
                return r1
            L23:
                goto L10
            L24:
                r0 = 0
                return r0
        }

        public java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getErrors() {
                r1 = this;
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mErrors
                return r0
        }

        public java.util.List<com.android.apksig.ApkVerifier.IssueWithParams> getWarnings() {
                r1 = this;
                java.util.List<com.android.apksig.ApkVerifier$IssueWithParams> r0 = r1.mWarnings
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class SignedAttributes {
        private java.util.Map<java.lang.String, java.util.List<com.android.apksig.internal.asn1.Asn1OpaqueObject>> mAttrs;

        public SignedAttributes(java.util.Collection<com.android.apksig.internal.pkcs7.Attribute> r6) throws com.android.apksig.internal.pkcs7.Pkcs7DecodingException {
                r5 = this;
                r5.<init>()
                java.util.HashMap r0 = new java.util.HashMap
                int r1 = r6.size()
                r0.<init>(r1)
                java.util.Iterator r1 = r6.iterator()
            L10:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L42
                java.lang.Object r2 = r1.next()
                com.android.apksig.internal.pkcs7.Attribute r2 = (com.android.apksig.internal.pkcs7.Attribute) r2
                java.lang.String r3 = r2.attrType
                java.util.List<com.android.apksig.internal.asn1.Asn1OpaqueObject> r4 = r2.attrValues
                java.lang.Object r3 = r0.put(r3, r4)
                if (r3 != 0) goto L27
                goto L10
            L27:
                com.android.apksig.internal.pkcs7.Pkcs7DecodingException r1 = new com.android.apksig.internal.pkcs7.Pkcs7DecodingException
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r4 = "Duplicate signed attribute: "
                java.lang.StringBuilder r3 = r3.append(r4)
                java.lang.String r4 = r2.attrType
                java.lang.StringBuilder r3 = r3.append(r4)
                java.lang.String r3 = r3.toString()
                r1.<init>(r3)
                throw r1
            L42:
                r5.mAttrs = r0
                return
        }

        private com.android.apksig.internal.asn1.Asn1OpaqueObject getSingleValue(java.lang.String r5) throws com.android.apksig.internal.pkcs7.Pkcs7DecodingException {
                r4 = this;
                java.util.Map<java.lang.String, java.util.List<com.android.apksig.internal.asn1.Asn1OpaqueObject>> r0 = r4.mAttrs
                java.lang.Object r0 = r0.get(r5)
                java.util.List r0 = (java.util.List) r0
                if (r0 == 0) goto L3f
                boolean r1 = r0.isEmpty()
                if (r1 == 0) goto L11
                goto L3f
            L11:
                int r1 = r0.size()
                r2 = 1
                if (r1 > r2) goto L20
                r1 = 0
                java.lang.Object r1 = r0.get(r1)
                com.android.apksig.internal.asn1.Asn1OpaqueObject r1 = (com.android.apksig.internal.asn1.Asn1OpaqueObject) r1
                return r1
            L20:
                com.android.apksig.internal.pkcs7.Pkcs7DecodingException r1 = new com.android.apksig.internal.pkcs7.Pkcs7DecodingException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = "Attribute "
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.StringBuilder r2 = r2.append(r5)
                java.lang.String r3 = " has multiple values"
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.String r2 = r2.toString()
                r1.<init>(r2)
                throw r1
            L3f:
                r1 = 0
                return r1
        }

        public java.lang.String getSingleObjectIdentifierValue(java.lang.String r5) throws com.android.apksig.internal.pkcs7.Pkcs7DecodingException {
                r4 = this;
                com.android.apksig.internal.asn1.Asn1OpaqueObject r0 = r4.getSingleValue(r5)
                if (r0 != 0) goto L8
                r1 = 0
                return r1
            L8:
                java.nio.ByteBuffer r1 = r0.getEncoded()     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L17
                java.lang.Class<com.android.apksig.internal.apk.v1.V1SchemeVerifier$ObjectIdentifierChoice> r2 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.ObjectIdentifierChoice.class
                java.lang.Object r1 = com.android.apksig.internal.asn1.Asn1BerParser.parse(r1, r2)     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L17
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$ObjectIdentifierChoice r1 = (com.android.apksig.internal.apk.v1.V1SchemeVerifier.ObjectIdentifierChoice) r1     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L17
                java.lang.String r1 = r1.value     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L17
                return r1
            L17:
                r1 = move-exception
                com.android.apksig.internal.pkcs7.Pkcs7DecodingException r2 = new com.android.apksig.internal.pkcs7.Pkcs7DecodingException
                java.lang.String r3 = "Failed to decode OBJECT IDENTIFIER"
                r2.<init>(r3, r1)
                throw r2
        }

        public byte[] getSingleOctetStringValue(java.lang.String r5) throws com.android.apksig.internal.pkcs7.Pkcs7DecodingException {
                r4 = this;
                com.android.apksig.internal.asn1.Asn1OpaqueObject r0 = r4.getSingleValue(r5)
                if (r0 != 0) goto L8
                r1 = 0
                return r1
            L8:
                java.nio.ByteBuffer r1 = r0.getEncoded()     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L17
                java.lang.Class<com.android.apksig.internal.apk.v1.V1SchemeVerifier$OctetStringChoice> r2 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.OctetStringChoice.class
                java.lang.Object r1 = com.android.apksig.internal.asn1.Asn1BerParser.parse(r1, r2)     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L17
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$OctetStringChoice r1 = (com.android.apksig.internal.apk.v1.V1SchemeVerifier.OctetStringChoice) r1     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L17
                byte[] r1 = r1.value     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L17
                return r1
            L17:
                r1 = move-exception
                com.android.apksig.internal.pkcs7.Pkcs7DecodingException r2 = new com.android.apksig.internal.pkcs7.Pkcs7DecodingException
                java.lang.String r3 = "Failed to decode OBJECT IDENTIFIER"
                r2.<init>(r3, r1)
                throw r2
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static class Signer {
        private boolean mIgnored;
        private final java.lang.String mName;
        private final com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo mResult;
        private byte[] mSigFileBytes;
        private java.util.Set<java.lang.String> mSigFileEntryNames;
        private final com.android.apksig.internal.zip.CentralDirectoryRecord mSignatureBlockEntry;
        private final com.android.apksig.internal.zip.CentralDirectoryRecord mSignatureFileEntry;

        private Signer(java.lang.String r1, com.android.apksig.internal.zip.CentralDirectoryRecord r2, com.android.apksig.internal.zip.CentralDirectoryRecord r3, com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo r4) {
                r0 = this;
                r0.<init>()
                r0.mName = r1
                r0.mResult = r4
                r0.mSignatureBlockEntry = r2
                r0.mSignatureFileEntry = r3
                return
        }

        /* synthetic */ Signer(java.lang.String r1, com.android.apksig.internal.zip.CentralDirectoryRecord r2, com.android.apksig.internal.zip.CentralDirectoryRecord r3, com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo r4, com.android.apksig.internal.apk.v1.V1SchemeVerifier.AnonymousClass1 r5) {
                r0 = this;
                r0.<init>(r1, r2, r3, r4)
                return
        }

        private void checkForStrippedApkSignatures(com.android.apksig.internal.jar.ManifestParser.Section r12, java.util.Map<java.lang.Integer, java.lang.String> r13, java.util.Set<java.lang.Integer> r14) {
                r11 = this;
                java.lang.String r0 = "X-Android-APK-Signed"
                java.lang.String r0 = r12.getAttributeValue(r0)
                if (r0 != 0) goto L21
                boolean r1 = r14.isEmpty()
                if (r1 != 0) goto L20
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r1 = r11.mResult
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_APK_SIG_STRIP_PROTECTION
                com.android.apksig.internal.zip.CentralDirectoryRecord r3 = r11.mSignatureFileEntry
                java.lang.String r3 = r3.getName()
                java.lang.Object[] r3 = new java.lang.Object[]{r3}
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$900(r1, r2, r3)
            L20:
                return
            L21:
                boolean r1 = r13.isEmpty()
                if (r1 == 0) goto L28
                return
            L28:
                java.util.Set r1 = r13.keySet()
                java.util.HashSet r2 = new java.util.HashSet
                r3 = 1
                r2.<init>(r3)
                java.util.StringTokenizer r3 = new java.util.StringTokenizer
                java.lang.String r4 = ","
                r3.<init>(r0, r4)
            L39:
                boolean r4 = r3.hasMoreTokens()
                if (r4 == 0) goto L7d
                java.lang.String r4 = r3.nextToken()
                java.lang.String r4 = r4.trim()
                boolean r5 = r4.isEmpty()
                if (r5 == 0) goto L4e
                goto L39
            L4e:
                int r5 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.Exception -> L7b
                java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
                boolean r6 = r1.contains(r6)
                if (r6 == 0) goto L65
                java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
                r2.add(r6)
                goto L7a
            L65:
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r6 = r11.mResult
                com.android.apksig.ApkVerifier$Issue r7 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_UNKNOWN_APK_SIG_SCHEME_ID
                com.android.apksig.internal.zip.CentralDirectoryRecord r8 = r11.mSignatureFileEntry
                java.lang.String r8 = r8.getName()
                java.lang.Integer r9 = java.lang.Integer.valueOf(r5)
                java.lang.Object[] r8 = new java.lang.Object[]{r8, r9}
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$900(r6, r7, r8)
            L7a:
                goto L39
            L7b:
                r5 = move-exception
                goto L39
            L7d:
                java.util.Iterator r4 = r2.iterator()
            L81:
                boolean r5 = r4.hasNext()
                if (r5 == 0) goto Lbb
                java.lang.Object r5 = r4.next()
                java.lang.Integer r5 = (java.lang.Integer) r5
                int r5 = r5.intValue()
                java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
                boolean r6 = r14.contains(r6)
                if (r6 != 0) goto Lba
                java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
                java.lang.Object r6 = r13.get(r6)
                java.lang.String r6 = (java.lang.String) r6
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r7 = r11.mResult
                com.android.apksig.ApkVerifier$Issue r8 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_MISSING_APK_SIG_REFERENCED
                com.android.apksig.internal.zip.CentralDirectoryRecord r9 = r11.mSignatureFileEntry
                java.lang.String r9 = r9.getName()
                java.lang.Integer r10 = java.lang.Integer.valueOf(r5)
                java.lang.Object[] r9 = new java.lang.Object[]{r9, r10, r6}
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$800(r7, r8, r9)
            Lba:
                goto L81
            Lbb:
                return
        }

        public static java.util.List<java.security.cert.X509Certificate> getCertificateChain(java.util.List<java.security.cert.X509Certificate> r8, java.security.cert.X509Certificate r9) {
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>(r8)
                java.util.ArrayList r1 = new java.util.ArrayList
                r2 = 1
                r1.<init>(r2)
                r1.add(r9)
                r0.remove(r9)
                r2 = r9
            L12:
                java.security.Principal r3 = r2.getSubjectDN()
                java.security.Principal r4 = r2.getIssuerDN()
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L4c
                java.security.Principal r3 = r2.getIssuerDN()
                r4 = 0
                r5 = 0
            L26:
                int r6 = r0.size()
                if (r5 >= r6) goto L48
                java.lang.Object r6 = r0.get(r5)
                java.security.cert.X509Certificate r6 = (java.security.cert.X509Certificate) r6
                java.security.Principal r7 = r6.getSubjectDN()
                boolean r7 = r3.equals(r7)
                if (r7 == 0) goto L45
                r4 = 1
                r0.remove(r5)
                r1.add(r6)
                r2 = r6
                goto L48
            L45:
                int r5 = r5 + 1
                goto L26
            L48:
                if (r4 != 0) goto L4b
                goto L4c
            L4b:
                goto L12
            L4c:
                return r1
        }

        private boolean verifyManifestDigest(com.android.apksig.internal.jar.ManifestParser.Section r18, boolean r19, byte[] r20, int r21, int r22) throws java.security.NoSuchAlgorithmException {
                r17 = this;
                r0 = r17
                if (r19 == 0) goto L7
                java.lang.String r1 = "-Digest"
                goto L9
            L7:
                java.lang.String r1 = "-Digest-Manifest"
            L9:
                r2 = r18
                r3 = r21
                r4 = r22
                java.util.Collection r1 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.getDigestsToVerify(r2, r1, r3, r4)
                boolean r5 = r1.isEmpty()
                r5 = r5 ^ 1
                if (r5 != 0) goto L2e
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r6 = r0.mResult
                com.android.apksig.ApkVerifier$Issue r7 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_MANIFEST_DIGEST_IN_SIG_FILE
                com.android.apksig.internal.zip.CentralDirectoryRecord r8 = r0.mSignatureFileEntry
                java.lang.String r8 = r8.getName()
                java.lang.Object[] r8 = new java.lang.Object[]{r8}
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$900(r6, r7, r8)
                r6 = 0
                return r6
            L2e:
                r6 = 1
                java.util.Iterator r7 = r1.iterator()
            L33:
                boolean r8 = r7.hasNext()
                if (r8 == 0) goto L80
                java.lang.Object r8 = r7.next()
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$NamedDigest r8 = (com.android.apksig.internal.apk.v1.V1SchemeVerifier.NamedDigest) r8
                java.lang.String r9 = r8.jcaDigestAlgorithm
                r10 = r20
                byte[] r11 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.access$1000(r9, r10)
                byte[] r12 = r8.digest
                boolean r13 = java.util.Arrays.equals(r12, r11)
                if (r13 != 0) goto L77
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r13 = r0.mResult
                com.android.apksig.ApkVerifier$Issue r14 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_ZIP_ENTRY_DIGEST_DID_NOT_VERIFY
                com.android.apksig.internal.zip.CentralDirectoryRecord r15 = r0.mSignatureFileEntry
                java.lang.String r15 = r15.getName()
                java.util.Base64$Encoder r0 = java.util.Base64.getEncoder()
                java.lang.String r0 = r0.encodeToString(r11)
                r16 = r1
                java.util.Base64$Encoder r1 = java.util.Base64.getEncoder()
                java.lang.String r1 = r1.encodeToString(r12)
                java.lang.String r2 = "META-INF/MANIFEST.MF"
                java.lang.Object[] r0 = new java.lang.Object[]{r2, r9, r15, r0, r1}
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$900(r13, r14, r0)
                r0 = 0
                r6 = r0
                goto L79
            L77:
                r16 = r1
            L79:
                r0 = r17
                r2 = r18
                r1 = r16
                goto L33
            L80:
                return r6
        }

        private void verifyManifestIndividualSectionDigest(com.android.apksig.internal.jar.ManifestParser.Section r18, boolean r19, com.android.apksig.internal.jar.ManifestParser.Section r20, byte[] r21, int r22, int r23) throws java.security.NoSuchAlgorithmException {
                r17 = this;
                r0 = r17
                r1 = r21
                java.lang.String r2 = r18.getName()
                java.lang.String r3 = "-Digest"
                r4 = r18
                r5 = r22
                r6 = r23
                java.util.Collection r3 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.getDigestsToVerify(r4, r3, r5, r6)
                boolean r7 = r3.isEmpty()
                if (r7 == 0) goto L2d
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r7 = r0.mResult
                com.android.apksig.ApkVerifier$Issue r8 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_ZIP_ENTRY_DIGEST_IN_SIG_FILE
                com.android.apksig.internal.zip.CentralDirectoryRecord r9 = r0.mSignatureFileEntry
                java.lang.String r9 = r9.getName()
                java.lang.Object[] r9 = new java.lang.Object[]{r2, r9}
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$800(r7, r8, r9)
                return
            L2d:
                int r7 = r20.getStartOffset()
                int r8 = r20.getSizeBytes()
                if (r19 == 0) goto L49
                int r9 = r7 + r8
                int r10 = r9 + (-1)
                r10 = r1[r10]
                r11 = 10
                if (r10 != r11) goto L49
                int r10 = r9 + (-2)
                r10 = r1[r10]
                if (r10 != r11) goto L49
                int r8 = r8 + (-1)
            L49:
                java.util.Iterator r9 = r3.iterator()
            L4d:
                boolean r10 = r9.hasNext()
                if (r10 == 0) goto L95
                java.lang.Object r10 = r9.next()
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$NamedDigest r10 = (com.android.apksig.internal.apk.v1.V1SchemeVerifier.NamedDigest) r10
                java.lang.String r11 = r10.jcaDigestAlgorithm
                byte[] r12 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.access$1100(r11, r1, r7, r8)
                byte[] r13 = r10.digest
                boolean r14 = java.util.Arrays.equals(r13, r12)
                if (r14 != 0) goto L8c
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r14 = r0.mResult
                com.android.apksig.ApkVerifier$Issue r15 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_MANIFEST_SECTION_DIGEST_DID_NOT_VERIFY
                com.android.apksig.internal.zip.CentralDirectoryRecord r1 = r0.mSignatureFileEntry
                java.lang.String r1 = r1.getName()
                java.util.Base64$Encoder r0 = java.util.Base64.getEncoder()
                java.lang.String r0 = r0.encodeToString(r12)
                r16 = r3
                java.util.Base64$Encoder r3 = java.util.Base64.getEncoder()
                java.lang.String r3 = r3.encodeToString(r13)
                java.lang.Object[] r0 = new java.lang.Object[]{r2, r11, r1, r0, r3}
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$800(r14, r15, r0)
                goto L8e
            L8c:
                r16 = r3
            L8e:
                r0 = r17
                r1 = r21
                r3 = r16
                goto L4d
            L95:
                return
        }

        private void verifyManifestMainSectionDigest(com.android.apksig.internal.jar.ManifestParser.Section r17, com.android.apksig.internal.jar.ManifestParser.Section r18, byte[] r19, int r20, int r21) throws java.security.NoSuchAlgorithmException {
                r16 = this;
                r0 = r16
                java.lang.String r1 = "-Digest-Manifest-Main-Attributes"
                r2 = r17
                r3 = r20
                r4 = r21
                java.util.Collection r1 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.getDigestsToVerify(r2, r1, r3, r4)
                boolean r5 = r1.isEmpty()
                if (r5 == 0) goto L15
                return
            L15:
                java.util.Iterator r5 = r1.iterator()
            L19:
                boolean r6 = r5.hasNext()
                if (r6 == 0) goto L60
                java.lang.Object r6 = r5.next()
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$NamedDigest r6 = (com.android.apksig.internal.apk.v1.V1SchemeVerifier.NamedDigest) r6
                java.lang.String r7 = r6.jcaDigestAlgorithm
                int r8 = r18.getStartOffset()
                int r9 = r18.getSizeBytes()
                r10 = r19
                byte[] r8 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.access$1100(r7, r10, r8, r9)
                byte[] r9 = r6.digest
                boolean r11 = java.util.Arrays.equals(r9, r8)
                if (r11 != 0) goto L5f
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r11 = r0.mResult
                com.android.apksig.ApkVerifier$Issue r12 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_MANIFEST_MAIN_SECTION_DIGEST_DID_NOT_VERIFY
                com.android.apksig.internal.zip.CentralDirectoryRecord r13 = r0.mSignatureFileEntry
                java.lang.String r13 = r13.getName()
                java.util.Base64$Encoder r14 = java.util.Base64.getEncoder()
                java.lang.String r14 = r14.encodeToString(r8)
                java.util.Base64$Encoder r15 = java.util.Base64.getEncoder()
                java.lang.String r15 = r15.encodeToString(r9)
                java.lang.Object[] r13 = new java.lang.Object[]{r7, r13, r14, r15}
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$800(r11, r12, r13)
            L5f:
                goto L19
            L60:
                r10 = r19
                return
        }

        private java.security.cert.X509Certificate verifySignerInfoAgainstSigFile(com.android.apksig.internal.pkcs7.SignedData r19, java.util.Collection<java.security.cert.X509Certificate> r20, com.android.apksig.internal.pkcs7.SignerInfo r21, byte[] r22, int r23, int r24) throws com.android.apksig.internal.pkcs7.Pkcs7DecodingException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.SignatureException {
                r18 = this;
                r1 = r18
                r2 = r21
                r3 = r22
                com.android.apksig.internal.pkcs7.AlgorithmIdentifier r0 = r2.digestAlgorithm
                java.lang.String r10 = r0.algorithm
                com.android.apksig.internal.pkcs7.AlgorithmIdentifier r0 = r2.signatureAlgorithm
                java.lang.String r11 = r0.algorithm
                com.android.apksig.internal.util.InclusiveIntRange r12 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r23, r24)
                java.util.List r13 = com.android.apksig.internal.oid.OidConstants.getSigAlgSupportedApiLevels(r10, r11)
                java.util.List r14 = r12.getValuesNotIn(r13)
                boolean r0 = r14.isEmpty()
                if (r0 != 0) goto Ld8
            L24:
                java.lang.String r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.getUserFriendlyNameForOid(r10)
                if (r0 != 0) goto L2b
                r0 = r10
            L2b:
                java.lang.String r4 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.getUserFriendlyNameForOid(r11)
                if (r4 != 0) goto L36
                r4 = r11
                r16 = r4
                goto L38
            L36:
                r16 = r4
            L38:
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                r9 = r4
                java.util.Iterator r4 = r14.iterator()
            L42:
                boolean r5 = r4.hasNext()
                if (r5 == 0) goto Lb6
                java.lang.Object r5 = r4.next()
                com.android.apksig.internal.util.InclusiveIntRange r5 = (com.android.apksig.internal.util.InclusiveIntRange) r5
                int r6 = r9.length()
                if (r6 <= 0) goto L59
                java.lang.String r6 = ", "
                r9.append(r6)
            L59:
                int r6 = r5.getMin()
                int r7 = r5.getMax()
                if (r6 != r7) goto L6f
                int r6 = r5.getMin()
                java.lang.String r6 = java.lang.String.valueOf(r6)
                r9.append(r6)
                goto Lb5
            L6f:
                int r6 = r5.getMax()
                r7 = 2147483647(0x7fffffff, float:NaN)
                if (r6 != r7) goto L93
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>()
                int r7 = r5.getMin()
                java.lang.StringBuilder r6 = r6.append(r7)
                java.lang.String r7 = "+"
                java.lang.StringBuilder r6 = r6.append(r7)
                java.lang.String r6 = r6.toString()
                r9.append(r6)
                goto Lb5
            L93:
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>()
                int r7 = r5.getMin()
                java.lang.StringBuilder r6 = r6.append(r7)
                java.lang.String r7 = "-"
                java.lang.StringBuilder r6 = r6.append(r7)
                int r7 = r5.getMax()
                java.lang.StringBuilder r6 = r6.append(r7)
                java.lang.String r6 = r6.toString()
                r9.append(r6)
            Lb5:
                goto L42
            Lb6:
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r8 = r1.mResult
                com.android.apksig.ApkVerifier$Issue r7 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_UNSUPPORTED_SIG_ALG
                com.android.apksig.internal.zip.CentralDirectoryRecord r4 = r1.mSignatureBlockEntry
                java.lang.String r4 = r4.getName()
                java.lang.String r17 = r9.toString()
                r5 = r10
                r6 = r11
                r15 = r7
                r7 = r17
                r1 = r8
                r8 = r0
                r17 = r9
                r9 = r16
                java.lang.Object[] r4 = new java.lang.Object[]{r4, r5, r6, r7, r8, r9}
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$800(r1, r15, r4)
                r1 = 0
                return r1
            Ld8:
                com.android.apksig.internal.pkcs7.SignerIdentifier r0 = r2.sid
                r1 = r20
                java.security.cert.X509Certificate r4 = com.android.apksig.internal.x509.Certificate.findCertificate(r1, r0)
                if (r4 == 0) goto L1f3
                boolean r0 = r4.hasUnsupportedCriticalExtension()
                if (r0 != 0) goto L1eb
                boolean[] r5 = r4.getKeyUsage()
                r6 = 1
                if (r5 == 0) goto L110
                int r0 = r5.length
                r7 = 0
                if (r0 < r6) goto Lf9
                boolean r0 = r5[r7]
                if (r0 == 0) goto Lf9
                r0 = r6
                goto Lfa
            Lf9:
                r0 = r7
            Lfa:
                int r8 = r5.length
                r9 = 2
                if (r8 < r9) goto L103
                boolean r8 = r5[r6]
                if (r8 == 0) goto L103
                r7 = r6
            L103:
                if (r0 != 0) goto L110
                if (r7 == 0) goto L108
                goto L110
            L108:
                java.security.SignatureException r6 = new java.security.SignatureException
                java.lang.String r8 = "Signing certificate not authorized for use in digital signatures: keyUsage extension missing digitalSignature and nonRepudiation"
                r6.<init>(r8)
                throw r6
            L110:
                java.lang.String r7 = com.android.apksig.internal.pkcs7.AlgorithmIdentifier.getJcaSignatureAlgorithm(r10, r11)
                java.security.Signature r8 = java.security.Signature.getInstance(r7)
                java.security.PublicKey r9 = r4.getPublicKey()
                r8.initVerify(r9)     // Catch: java.security.InvalidKeyException -> L121
                goto L141
            L121:
                r0 = move-exception
                r15 = r0
                byte[] r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodePublicKey(r9)     // Catch: java.security.spec.InvalidKeySpecException -> L1e9
                java.lang.String r16 = r9.getAlgorithm()     // Catch: java.security.spec.InvalidKeySpecException -> L1e9
                java.security.KeyFactory r6 = java.security.KeyFactory.getInstance(r16)     // Catch: java.security.spec.InvalidKeySpecException -> L1e9
                java.security.spec.X509EncodedKeySpec r1 = new java.security.spec.X509EncodedKeySpec     // Catch: java.security.spec.InvalidKeySpecException -> L1e9
                r1.<init>(r0)     // Catch: java.security.spec.InvalidKeySpecException -> L1e9
                java.security.PublicKey r1 = r6.generatePublic(r1)     // Catch: java.security.spec.InvalidKeySpecException -> L1e9
                r9 = r1
                java.security.Signature r8 = java.security.Signature.getInstance(r7)
                r8.initVerify(r9)
            L141:
                com.android.apksig.internal.asn1.Asn1OpaqueObject r0 = r2.signedAttrs
                if (r0 == 0) goto L1d3
                r0 = 19
                r1 = r23
                if (r1 < r0) goto L1cb
                com.android.apksig.internal.asn1.Asn1OpaqueObject r0 = r2.signedAttrs     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L1c2
                java.nio.ByteBuffer r0 = r0.getEncoded()     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L1c2
                java.lang.Class<com.android.apksig.internal.pkcs7.Attribute> r6 = com.android.apksig.internal.pkcs7.Attribute.class
                java.util.List r0 = com.android.apksig.internal.asn1.Asn1BerParser.parseImplicitSetOf(r0, r6)     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L1c2
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$SignedAttributes r6 = new com.android.apksig.internal.apk.v1.V1SchemeVerifier$SignedAttributes     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L1c2
                r6.<init>(r0)     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L1c2
                r15 = 24
                r1 = r24
                if (r1 < r15) goto L187
                java.lang.String r15 = "1.2.840.113549.1.9.3"
                java.lang.String r15 = r6.getSingleObjectIdentifierValue(r15)     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L1c2
                if (r15 == 0) goto L17b
                r1 = r19
                r16 = r0
                com.android.apksig.internal.pkcs7.EncapsulatedContentInfo r0 = r1.encapContentInfo     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L1c2
                java.lang.String r0 = r0.contentType     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L1c2
                boolean r0 = r15.equals(r0)     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L1c2
                if (r0 != 0) goto L189
                r17 = 0
                return r17
            L17b:
                r1 = r19
                r16 = r0
                java.security.SignatureException r0 = new java.security.SignatureException     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L1c2
                java.lang.String r1 = "No Content Type in signed attributes"
                r0.<init>(r1)     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L1c2
                throw r0     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L1c2
            L187:
                r16 = r0
            L189:
                java.lang.String r0 = "1.2.840.113549.1.9.4"
                byte[] r0 = r6.getSingleOctetStringValue(r0)     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L1c2
                if (r0 == 0) goto L1ba
            L192:
                java.lang.String r1 = com.android.apksig.internal.pkcs7.AlgorithmIdentifier.getJcaDigestAlgorithm(r10)     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L1c2
                java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r1)     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L1c2
                byte[] r1 = r1.digest(r3)     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L1c2
                boolean r15 = java.util.Arrays.equals(r0, r1)     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L1c2
                if (r15 != 0) goto L1a6
                r15 = 0
                return r15
            L1a6:
                com.android.apksig.internal.asn1.Asn1OpaqueObject r0 = r2.signedAttrs
                java.nio.ByteBuffer r0 = r0.getEncoded()
                r1 = 49
                r8.update(r1)
                r1 = 1
                r0.position(r1)
                r8.update(r0)
                goto L1d6
            L1ba:
                java.security.SignatureException r1 = new java.security.SignatureException     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L1c2
                java.lang.String r15 = "No content digest in signed attributes"
                r1.<init>(r15)     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L1c2
                throw r1     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L1c2
            L1c2:
                r0 = move-exception
                java.security.SignatureException r1 = new java.security.SignatureException
                java.lang.String r6 = "Failed to parse signed attributes"
                r1.<init>(r6, r0)
                throw r1
            L1cb:
                java.security.SignatureException r0 = new java.security.SignatureException
                java.lang.String r1 = "APKs with Signed Attributes broken on platforms with API Level < 19"
                r0.<init>(r1)
                throw r0
            L1d3:
                r8.update(r3)
            L1d6:
                java.nio.ByteBuffer r0 = r2.signature
                java.nio.ByteBuffer r0 = r0.slice()
                byte[] r0 = com.android.apksig.internal.util.ByteBufferUtils.toByteArray(r0)
                boolean r1 = r8.verify(r0)
                if (r1 != 0) goto L1e8
                r1 = 0
                return r1
            L1e8:
                return r4
            L1e9:
                r0 = move-exception
                throw r15
            L1eb:
                java.security.SignatureException r0 = new java.security.SignatureException
                java.lang.String r1 = "Signing certificate has unsupported critical extensions"
                r0.<init>(r1)
                throw r0
            L1f3:
                java.security.SignatureException r0 = new java.security.SignatureException
                java.lang.String r1 = "Signing certificate referenced in SignerInfo not found in SignedData"
                r0.<init>(r1)
                throw r0
        }

        public java.lang.String getName() {
                r1 = this;
                java.lang.String r0 = r1.mName
                return r0
        }

        public com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo getResult() {
                r1 = this;
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r0 = r1.mResult
                return r0
        }

        public java.util.Set<java.lang.String> getSigFileEntryNames() {
                r1 = this;
                java.util.Set<java.lang.String> r0 = r1.mSigFileEntryNames
                return r0
        }

        public java.lang.String getSignatureBlockEntryName() {
                r1 = this;
                com.android.apksig.internal.zip.CentralDirectoryRecord r0 = r1.mSignatureBlockEntry
                java.lang.String r0 = r0.getName()
                return r0
        }

        public java.lang.String getSignatureFileEntryName() {
                r1 = this;
                com.android.apksig.internal.zip.CentralDirectoryRecord r0 = r1.mSignatureFileEntry
                java.lang.String r0 = r0.getName()
                return r0
        }

        public boolean isIgnored() {
                r1 = this;
                boolean r0 = r1.mIgnored
                return r0
        }

        void setIgnored() {
                r1 = this;
                r0 = 1
                r1.mIgnored = r0
                return
        }

        public void verifySigBlockAgainstSigFile(com.android.apksig.util.DataSource r21, long r22, int r24, int r25) throws java.io.IOException, com.android.apksig.apk.ApkFormatException, java.security.NoSuchAlgorithmException {
                r20 = this;
                r8 = r20
                r9 = r21
                r10 = r22
                java.lang.String r1 = "Malformed ZIP entry: "
                com.android.apksig.internal.zip.CentralDirectoryRecord r0 = r8.mSignatureBlockEntry     // Catch: com.android.apksig.zip.ZipFormatException -> L193
                byte[] r0 = com.android.apksig.internal.zip.LocalFileRecord.getUncompressedData(r9, r0, r10)     // Catch: com.android.apksig.zip.ZipFormatException -> L193
                r12 = r0
                com.android.apksig.internal.zip.CentralDirectoryRecord r0 = r8.mSignatureFileEntry     // Catch: com.android.apksig.zip.ZipFormatException -> L173
                byte[] r0 = com.android.apksig.internal.zip.LocalFileRecord.getUncompressedData(r9, r0, r10)     // Catch: com.android.apksig.zip.ZipFormatException -> L173
                r8.mSigFileBytes = r0     // Catch: com.android.apksig.zip.ZipFormatException -> L173
                java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r12)     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L15b
                java.lang.Class<com.android.apksig.internal.pkcs7.ContentInfo> r1 = com.android.apksig.internal.pkcs7.ContentInfo.class
                java.lang.Object r0 = com.android.apksig.internal.asn1.Asn1BerParser.parse(r0, r1)     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L15b
                com.android.apksig.internal.pkcs7.ContentInfo r0 = (com.android.apksig.internal.pkcs7.ContentInfo) r0     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L15b
                java.lang.String r1 = "1.2.840.113549.1.7.2"
                java.lang.String r2 = r0.contentType     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L15b
                boolean r1 = r1.equals(r2)     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L15b
                if (r1 == 0) goto L13c
                com.android.apksig.internal.asn1.Asn1OpaqueObject r1 = r0.content     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L15b
                java.nio.ByteBuffer r1 = r1.getEncoded()     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L15b
                java.lang.Class<com.android.apksig.internal.pkcs7.SignedData> r2 = com.android.apksig.internal.pkcs7.SignedData.class
                java.lang.Object r1 = com.android.apksig.internal.asn1.Asn1BerParser.parse(r1, r2)     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L15b
                com.android.apksig.internal.pkcs7.SignedData r1 = (com.android.apksig.internal.pkcs7.SignedData) r1     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L15b
                r13 = r1
                java.util.List<com.android.apksig.internal.pkcs7.SignerInfo> r0 = r13.signerInfos
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L5a
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r0 = r8.mResult
                com.android.apksig.ApkVerifier$Issue r1 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_SIGNERS
                com.android.apksig.internal.zip.CentralDirectoryRecord r2 = r8.mSignatureBlockEntry
                java.lang.String r2 = r2.getName()
                java.lang.Object[] r2 = new java.lang.Object[]{r2}
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$800(r0, r1, r2)
                return
            L5a:
                r0 = 0
                r1 = 0
                r2 = 24
                r14 = r24
                if (r14 >= r2) goto L71
                java.util.List<com.android.apksig.internal.pkcs7.SignerInfo> r2 = r13.signerInfos
                r3 = 0
                java.lang.Object r2 = r2.get(r3)
                com.android.apksig.internal.pkcs7.SignerInfo r2 = (com.android.apksig.internal.pkcs7.SignerInfo) r2
                java.util.List r2 = java.util.Collections.singletonList(r2)
                r15 = r2
                goto L74
            L71:
                java.util.List<com.android.apksig.internal.pkcs7.SignerInfo> r2 = r13.signerInfos
                r15 = r2
            L74:
                r2 = 0
                java.util.Iterator r16 = r15.iterator()
                r17 = r0
                r7 = r1
            L7c:
                boolean r0 = r16.hasNext()
                if (r0 == 0) goto L10d
                java.lang.Object r0 = r16.next()
                r18 = r0
                com.android.apksig.internal.pkcs7.SignerInfo r18 = (com.android.apksig.internal.pkcs7.SignerInfo) r18
                if (r2 != 0) goto La8
                java.util.List<com.android.apksig.internal.asn1.Asn1OpaqueObject> r0 = r13.certificates     // Catch: java.security.cert.CertificateException -> L95
                java.util.List r0 = com.android.apksig.internal.x509.Certificate.parseCertificates(r0)     // Catch: java.security.cert.CertificateException -> L95
                r19 = r0
                goto Laa
            L95:
                r0 = move-exception
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r1 = r8.mResult
                com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_PARSE_EXCEPTION
                com.android.apksig.internal.zip.CentralDirectoryRecord r4 = r8.mSignatureBlockEntry
                java.lang.String r4 = r4.getName()
                java.lang.Object[] r4 = new java.lang.Object[]{r4, r0}
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$800(r1, r3, r4)
                return
            La8:
                r19 = r2
            Laa:
                byte[] r5 = r8.mSigFileBytes     // Catch: java.security.SignatureException -> Ldd java.security.InvalidKeyException -> Ldf com.android.apksig.internal.pkcs7.Pkcs7DecodingException -> Lf9
                r1 = r20
                r2 = r13
                r3 = r19
                r4 = r18
                r6 = r24
                r9 = r7
                r7 = r25
                java.security.cert.X509Certificate r0 = r1.verifySignerInfoAgainstSigFile(r2, r3, r4, r5, r6, r7)     // Catch: java.security.SignatureException -> Ld7 java.security.InvalidKeyException -> Ld9 com.android.apksig.internal.pkcs7.Pkcs7DecodingException -> Ldb
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r1 = r8.mResult     // Catch: java.security.SignatureException -> Ld7 java.security.InvalidKeyException -> Ld9 com.android.apksig.internal.pkcs7.Pkcs7DecodingException -> Ldb
                boolean r1 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$600(r1)     // Catch: java.security.SignatureException -> Ld7 java.security.InvalidKeyException -> Ld9 com.android.apksig.internal.pkcs7.Pkcs7DecodingException -> Ldb
                if (r1 == 0) goto Lc5
                return
            Lc5:
                if (r0 == 0) goto Ld0
                if (r17 != 0) goto Ld0
                r1 = r18
                r2 = r0
                r17 = r1
                r7 = r2
                goto Ld1
            Ld0:
                r7 = r9
            Ld1:
                r9 = r21
                r2 = r19
                goto L7c
            Ld7:
                r0 = move-exception
                goto Le1
            Ld9:
                r0 = move-exception
                goto Le1
            Ldb:
                r0 = move-exception
                goto Lfb
            Ldd:
                r0 = move-exception
                goto Le0
            Ldf:
                r0 = move-exception
            Le0:
                r9 = r7
            Le1:
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r1 = r8.mResult
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_VERIFY_EXCEPTION
                com.android.apksig.internal.zip.CentralDirectoryRecord r3 = r8.mSignatureBlockEntry
                java.lang.String r3 = r3.getName()
                com.android.apksig.internal.zip.CentralDirectoryRecord r4 = r8.mSignatureFileEntry
                java.lang.String r4 = r4.getName()
                java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r0}
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$800(r1, r2, r3)
                return
            Lf9:
                r0 = move-exception
                r9 = r7
            Lfb:
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r1 = r8.mResult
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_PARSE_EXCEPTION
                com.android.apksig.internal.zip.CentralDirectoryRecord r3 = r8.mSignatureBlockEntry
                java.lang.String r3 = r3.getName()
                java.lang.Object[] r3 = new java.lang.Object[]{r3, r0}
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$800(r1, r2, r3)
                return
            L10d:
                r9 = r7
                if (r17 != 0) goto L128
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r0 = r8.mResult
                com.android.apksig.ApkVerifier$Issue r1 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_DID_NOT_VERIFY
                com.android.apksig.internal.zip.CentralDirectoryRecord r3 = r8.mSignatureBlockEntry
                java.lang.String r3 = r3.getName()
                com.android.apksig.internal.zip.CentralDirectoryRecord r4 = r8.mSignatureFileEntry
                java.lang.String r4 = r4.getName()
                java.lang.Object[] r3 = new java.lang.Object[]{r3, r4}
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$800(r0, r1, r3)
                return
            L128:
                java.util.List r0 = getCertificateChain(r2, r9)
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r1 = r8.mResult
                java.util.List<java.security.cert.X509Certificate> r1 = r1.certChain
                r1.clear()
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r1 = r8.mResult
                java.util.List<java.security.cert.X509Certificate> r1 = r1.certChain
                r1.addAll(r0)
                return
            L13c:
                r14 = r24
                com.android.apksig.internal.asn1.Asn1DecodingException r1 = new com.android.apksig.internal.asn1.Asn1DecodingException     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L159
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L159
                r2.<init>()     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L159
                java.lang.String r3 = "Unsupported ContentInfo.contentType: "
                java.lang.StringBuilder r2 = r2.append(r3)     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L159
                java.lang.String r3 = r0.contentType     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L159
                java.lang.StringBuilder r2 = r2.append(r3)     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L159
                java.lang.String r2 = r2.toString()     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L159
                r1.<init>(r2)     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L159
                throw r1     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L159
            L159:
                r0 = move-exception
                goto L15e
            L15b:
                r0 = move-exception
                r14 = r24
            L15e:
                r0.printStackTrace()
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r1 = r8.mResult
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_PARSE_EXCEPTION
                com.android.apksig.internal.zip.CentralDirectoryRecord r3 = r8.mSignatureBlockEntry
                java.lang.String r3 = r3.getName()
                java.lang.Object[] r3 = new java.lang.Object[]{r3, r0}
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$800(r1, r2, r3)
                return
            L173:
                r0 = move-exception
                r14 = r24
                com.android.apksig.apk.ApkFormatException r2 = new com.android.apksig.apk.ApkFormatException
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.StringBuilder r1 = r3.append(r1)
                com.android.apksig.internal.zip.CentralDirectoryRecord r3 = r8.mSignatureFileEntry
                java.lang.String r3 = r3.getName()
                java.lang.StringBuilder r1 = r1.append(r3)
                java.lang.String r1 = r1.toString()
                r2.<init>(r1, r0)
                throw r2
            L193:
                r0 = move-exception
                r14 = r24
                com.android.apksig.apk.ApkFormatException r2 = new com.android.apksig.apk.ApkFormatException
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.StringBuilder r1 = r3.append(r1)
                com.android.apksig.internal.zip.CentralDirectoryRecord r3 = r8.mSignatureBlockEntry
                java.lang.String r3 = r3.getName()
                java.lang.StringBuilder r1 = r1.append(r3)
                java.lang.String r1 = r1.toString()
                r2.<init>(r1, r0)
                throw r2
        }

        public void verifySigFileAgainstManifest(byte[] r24, com.android.apksig.internal.jar.ManifestParser.Section r25, java.util.Map<java.lang.String, com.android.apksig.internal.jar.ManifestParser.Section> r26, java.util.Map<java.lang.Integer, java.lang.String> r27, java.util.Set<java.lang.Integer> r28, int r29, int r30) throws java.security.NoSuchAlgorithmException {
                r23 = this;
                r7 = r23
                com.android.apksig.internal.jar.ManifestParser r0 = new com.android.apksig.internal.jar.ManifestParser
                byte[] r1 = r7.mSigFileBytes
                r0.<init>(r1)
                r8 = r0
                com.android.apksig.internal.jar.ManifestParser$Section r9 = r8.readSection()
                java.util.jar.Attributes$Name r0 = java.util.jar.Attributes.Name.SIGNATURE_VERSION
                java.lang.String r0 = r9.getAttributeValue(r0)
                if (r0 != 0) goto L2b
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r0 = r7.mResult
                com.android.apksig.ApkVerifier$Issue r1 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_MISSING_VERSION_ATTR_IN_SIG_FILE
                com.android.apksig.internal.zip.CentralDirectoryRecord r2 = r7.mSignatureFileEntry
                java.lang.String r2 = r2.getName()
                java.lang.Object[] r2 = new java.lang.Object[]{r2}
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$800(r0, r1, r2)
                r23.setIgnored()
                return
            L2b:
                r0 = 24
                r10 = r30
                if (r10 < r0) goto L41
                r11 = r27
                r12 = r28
                r7.checkForStrippedApkSignatures(r9, r11, r12)
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r0 = r7.mResult
                boolean r0 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$600(r0)
                if (r0 == 0) goto L45
                return
            L41:
                r11 = r27
                r12 = r28
            L45:
                r0 = 0
                java.lang.String r1 = "Created-By"
                java.lang.String r13 = r9.getAttributeValue(r1)
                if (r13 == 0) goto L5d
                java.lang.String r1 = "signtool"
                int r1 = r13.indexOf(r1)
                r2 = -1
                if (r1 == r2) goto L59
                r1 = 1
                goto L5a
            L59:
                r1 = 0
            L5a:
                r0 = r1
                r14 = r0
                goto L5e
            L5d:
                r14 = r0
            L5e:
                r0 = r23
                r1 = r9
                r2 = r14
                r3 = r24
                r4 = r29
                r5 = r30
                boolean r15 = r0.verifyManifestDigest(r1, r2, r3, r4, r5)
                if (r14 != 0) goto L7d
                r0 = r23
                r1 = r9
                r2 = r25
                r3 = r24
                r4 = r29
                r5 = r30
                r0.verifyManifestMainSectionDigest(r1, r2, r3, r4, r5)
            L7d:
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r0 = r7.mResult
                boolean r0 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$600(r0)
                if (r0 == 0) goto L86
                return
            L86:
                java.util.List r16 = r8.readAllSections()
                java.util.HashSet r0 = new java.util.HashSet
                int r1 = r16.size()
                r0.<init>(r1)
                r6 = r0
                r0 = 0
                java.util.Iterator r17 = r16.iterator()
            L99:
                boolean r1 = r17.hasNext()
                if (r1 == 0) goto L12a
                java.lang.Object r1 = r17.next()
                r18 = r1
                com.android.apksig.internal.jar.ManifestParser$Section r18 = (com.android.apksig.internal.jar.ManifestParser.Section) r18
                int r19 = r0 + 1
                java.lang.String r5 = r18.getName()
                if (r5 != 0) goto Lc8
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r0 = r7.mResult
                com.android.apksig.ApkVerifier$Issue r1 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_UNNNAMED_SIG_FILE_SECTION
                com.android.apksig.internal.zip.CentralDirectoryRecord r2 = r7.mSignatureFileEntry
                java.lang.String r2 = r2.getName()
                java.lang.Integer r3 = java.lang.Integer.valueOf(r19)
                java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$800(r0, r1, r2)
                r23.setIgnored()
                return
            Lc8:
                boolean r0 = r6.add(r5)
                if (r0 != 0) goto Le3
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r0 = r7.mResult
                com.android.apksig.ApkVerifier$Issue r1 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_DUPLICATE_SIG_FILE_SECTION
                com.android.apksig.internal.zip.CentralDirectoryRecord r2 = r7.mSignatureFileEntry
                java.lang.String r2 = r2.getName()
                java.lang.Object[] r2 = new java.lang.Object[]{r2, r5}
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$800(r0, r1, r2)
                r23.setIgnored()
                return
            Le3:
                if (r15 == 0) goto Le9
                r22 = r8
                r8 = r6
                goto L123
            Le9:
                r4 = r26
                java.lang.Object r0 = r4.get(r5)
                r20 = r0
                com.android.apksig.internal.jar.ManifestParser$Section r20 = (com.android.apksig.internal.jar.ManifestParser.Section) r20
                if (r20 != 0) goto L10d
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r0 = r7.mResult
                com.android.apksig.ApkVerifier$Issue r1 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_ZIP_ENTRY_DIGEST_IN_SIG_FILE
                com.android.apksig.internal.zip.CentralDirectoryRecord r2 = r7.mSignatureFileEntry
                java.lang.String r2 = r2.getName()
                java.lang.Object[] r2 = new java.lang.Object[]{r5, r2}
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$800(r0, r1, r2)
                r23.setIgnored()
                r22 = r8
                r8 = r6
                goto L123
            L10d:
                r0 = r23
                r1 = r18
                r2 = r14
                r3 = r20
                r4 = r24
                r21 = r5
                r5 = r29
                r22 = r8
                r8 = r6
                r6 = r30
                r0.verifyManifestIndividualSectionDigest(r1, r2, r3, r4, r5, r6)
            L123:
                r6 = r8
                r0 = r19
                r8 = r22
                goto L99
            L12a:
                r22 = r8
                r8 = r6
                r7.mSigFileEntryNames = r8
                return
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class Signers {
        private Signers() {
                r0 = this;
                r0.<init>()
                return
        }

        static /* synthetic */ void access$100(com.android.apksig.util.DataSource r0, long r1, java.util.List r3, java.util.Set r4, java.util.Map r5, java.util.Set r6, int r7, int r8, com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result r9) throws com.android.apksig.apk.ApkFormatException, java.io.IOException, java.security.NoSuchAlgorithmException {
                verify(r0, r1, r3, r4, r5, r6, r7, r8, r9)
                return
        }

        private static void verify(com.android.apksig.util.DataSource r28, long r29, java.util.List<com.android.apksig.internal.zip.CentralDirectoryRecord> r31, java.util.Set<java.lang.String> r32, java.util.Map<java.lang.Integer, java.lang.String> r33, java.util.Set<java.lang.Integer> r34, int r35, int r36, com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result r37) throws com.android.apksig.apk.ApkFormatException, java.io.IOException, java.security.NoSuchAlgorithmException {
                r10 = r37
                r0 = 0
                java.util.HashMap r1 = new java.util.HashMap
                r11 = 1
                r1.<init>(r11)
                r12 = r1
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>(r11)
                r13 = r1
                java.util.Iterator r1 = r31.iterator()
                r14 = r0
            L15:
                boolean r0 = r1.hasNext()
                java.lang.String r2 = ".SF"
                java.lang.String r15 = "META-INF/"
                if (r0 == 0) goto L64
                java.lang.Object r0 = r1.next()
                com.android.apksig.internal.zip.CentralDirectoryRecord r0 = (com.android.apksig.internal.zip.CentralDirectoryRecord) r0
                java.lang.String r3 = r0.getName()
                boolean r4 = r3.startsWith(r15)
                if (r4 != 0) goto L30
                goto L15
            L30:
                if (r14 != 0) goto L3c
                java.lang.String r4 = "META-INF/MANIFEST.MF"
                boolean r4 = r4.equals(r3)
                if (r4 == 0) goto L3c
                r14 = r0
                goto L15
            L3c:
                boolean r2 = r3.endsWith(r2)
                if (r2 == 0) goto L46
                r12.put(r3, r0)
                goto L15
            L46:
                java.lang.String r2 = ".RSA"
                boolean r2 = r3.endsWith(r2)
                if (r2 != 0) goto L60
                java.lang.String r2 = ".DSA"
                boolean r2 = r3.endsWith(r2)
                if (r2 != 0) goto L60
                java.lang.String r2 = ".EC"
                boolean r2 = r3.endsWith(r2)
                if (r2 == 0) goto L5f
                goto L60
            L5f:
                goto L15
            L60:
                r13.add(r0)
                goto L15
            L64:
                r0 = 0
                if (r14 != 0) goto L6f
                com.android.apksig.ApkVerifier$Issue r1 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_MANIFEST
                java.lang.Object[] r0 = new java.lang.Object[r0]
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.access$200(r10, r1, r0)
                return
            L6f:
                r9 = r28
                r7 = r29
                byte[] r1 = com.android.apksig.internal.zip.LocalFileRecord.getUncompressedData(r9, r14, r7)     // Catch: com.android.apksig.zip.ZipFormatException -> L2a6
                r6 = r32
                com.android.apksig.internal.util.Pair r24 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.parseManifest(r1, r6, r10)
                boolean r3 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.access$000(r37)
                if (r3 == 0) goto L87
                return
            L87:
                java.lang.Object r3 = r24.getFirst()
                r25 = r3
                com.android.apksig.internal.jar.ManifestParser$Section r25 = (com.android.apksig.internal.jar.ManifestParser.Section) r25
                java.lang.Object r3 = r24.getSecond()
                r26 = r3
                java.util.Map r26 = (java.util.Map) r26
                java.util.ArrayList r3 = new java.util.ArrayList
                int r4 = r13.size()
                r3.<init>(r4)
                r4 = r3
                java.util.Iterator r3 = r13.iterator()
            La6:
                boolean r5 = r3.hasNext()
                if (r5 == 0) goto L141
                java.lang.Object r5 = r3.next()
                com.android.apksig.internal.zip.CentralDirectoryRecord r5 = (com.android.apksig.internal.zip.CentralDirectoryRecord) r5
                java.lang.String r11 = r5.getName()
                r0 = 46
                int r0 = r11.lastIndexOf(r0)
                r22 = r3
                r3 = -1
                if (r0 == r3) goto L126
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                r6 = 0
                java.lang.String r7 = r11.substring(r6, r0)
                java.lang.StringBuilder r3 = r3.append(r7)
                java.lang.StringBuilder r3 = r3.append(r2)
                java.lang.String r3 = r3.toString()
                java.lang.Object r6 = r12.get(r3)
                com.android.apksig.internal.zip.CentralDirectoryRecord r6 = (com.android.apksig.internal.zip.CentralDirectoryRecord) r6
                if (r6 != 0) goto Lf1
                com.android.apksig.ApkVerifier$Issue r7 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_MISSING_FILE
                java.lang.Object[] r8 = new java.lang.Object[]{r11, r3}
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.access$300(r10, r7, r8)
                r7 = r29
                r6 = r32
                r3 = r22
                r0 = 0
                r11 = 1
                goto La6
            Lf1:
                int r7 = r15.length()
                java.lang.String r7 = r11.substring(r7)
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r8 = new com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo
                r23 = r0
                java.lang.String r0 = r6.getName()
                r27 = r2
                r2 = 0
                r8.<init>(r7, r11, r0, r2)
                r20 = r8
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Signer r0 = new com.android.apksig.internal.apk.v1.V1SchemeVerifier$Signer
                r21 = 0
                r16 = r0
                r17 = r7
                r18 = r5
                r19 = r6
                r16.<init>(r17, r18, r19, r20, r21)
                r4.add(r0)
                r7 = r29
                r6 = r32
                r3 = r22
                r2 = r27
                r0 = 0
                r11 = 1
                goto La6
            L126:
                r23 = r0
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = "Signature block file name does not contain extension: "
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.StringBuilder r2 = r2.append(r11)
                java.lang.String r2 = r2.toString()
                r0.<init>(r2)
                throw r0
            L141:
                boolean r0 = r4.isEmpty()
                if (r0 == 0) goto L150
                com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_SIGNATURES
                r2 = 0
                java.lang.Object[] r2 = new java.lang.Object[r2]
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.access$200(r10, r0, r2)
                return
            L150:
                java.util.Iterator r0 = r4.iterator()
            L154:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L183
                java.lang.Object r2 = r0.next()
                r8 = r2
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Signer r8 = (com.android.apksig.internal.apk.v1.V1SchemeVerifier.Signer) r8
                r2 = r8
                r3 = r28
                r11 = r4
                r4 = r29
                r6 = r35
                r7 = r36
                r2.verifySigBlockAgainstSigFile(r3, r4, r6, r7)
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r2 = r8.getResult()
                boolean r2 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$600(r2)
                if (r2 == 0) goto L181
                java.util.List<com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo> r2 = r10.signers
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r3 = r8.getResult()
                r2.add(r3)
            L181:
                r4 = r11
                goto L154
            L183:
                r11 = r4
                boolean r0 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.access$000(r37)
                if (r0 == 0) goto L18b
                return
            L18b:
                java.util.ArrayList r0 = new java.util.ArrayList
                int r2 = r11.size()
                r0.<init>(r2)
                java.util.Iterator r2 = r11.iterator()
            L198:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L1df
                java.lang.Object r3 = r2.next()
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Signer r3 = (com.android.apksig.internal.apk.v1.V1SchemeVerifier.Signer) r3
                r16 = r3
                r17 = r1
                r18 = r25
                r19 = r26
                r20 = r33
                r21 = r34
                r22 = r35
                r23 = r36
                r16.verifySigFileAgainstManifest(r17, r18, r19, r20, r21, r22, r23)
                boolean r4 = r3.isIgnored()
                if (r4 == 0) goto L1c7
                java.util.List<com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo> r4 = r10.ignoredSigners
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r5 = r3.getResult()
                r4.add(r5)
                goto L1de
            L1c7:
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r4 = r3.getResult()
                boolean r4 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.SignerInfo.access$600(r4)
                if (r4 == 0) goto L1db
                java.util.List<com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo> r4 = r10.signers
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r5 = r3.getResult()
                r4.add(r5)
                goto L1de
            L1db:
                r0.add(r3)
            L1de:
                goto L198
            L1df:
                boolean r2 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.access$000(r37)
                if (r2 == 0) goto L1e6
                return
            L1e6:
                r6 = r0
                boolean r2 = r6.isEmpty()
                if (r2 == 0) goto L1f6
                com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_SIGNATURES
                r3 = 0
                java.lang.Object[] r3 = new java.lang.Object[r3]
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.access$200(r10, r2, r3)
                return
            L1f6:
                r11 = r1
                r1 = r28
                r2 = r29
                r4 = r31
                r5 = r26
                r7 = r35
                r8 = r36
                r9 = r37
                java.util.Set r1 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.access$700(r1, r2, r4, r5, r6, r7, r8, r9)
                boolean r2 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.access$000(r37)
                if (r2 == 0) goto L211
                return
            L211:
                java.util.HashSet r2 = new java.util.HashSet
                java.util.List<com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo> r3 = r10.signers
                int r3 = r3.size()
                int r3 = r3 * 2
                r4 = 1
                int r3 = r3 + r4
                r2.<init>(r3)
                java.lang.String r3 = r14.getName()
                r2.add(r3)
                java.util.Iterator r3 = r1.iterator()
            L22b:
                boolean r4 = r3.hasNext()
                if (r4 == 0) goto L246
                java.lang.Object r4 = r3.next()
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Signer r4 = (com.android.apksig.internal.apk.v1.V1SchemeVerifier.Signer) r4
                java.lang.String r5 = r4.getSignatureBlockEntryName()
                r2.add(r5)
                java.lang.String r5 = r4.getSignatureFileEntryName()
                r2.add(r5)
                goto L22b
            L246:
                java.util.Iterator r3 = r31.iterator()
            L24a:
                boolean r4 = r3.hasNext()
                if (r4 == 0) goto L278
                java.lang.Object r4 = r3.next()
                com.android.apksig.internal.zip.CentralDirectoryRecord r4 = (com.android.apksig.internal.zip.CentralDirectoryRecord) r4
                java.lang.String r5 = r4.getName()
                boolean r7 = r5.startsWith(r15)
                if (r7 == 0) goto L277
                java.lang.String r7 = "/"
                boolean r7 = r5.endsWith(r7)
                if (r7 != 0) goto L277
                boolean r7 = r2.contains(r5)
                if (r7 != 0) goto L277
                com.android.apksig.ApkVerifier$Issue r7 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_UNPROTECTED_ZIP_ENTRY
                java.lang.Object[] r8 = new java.lang.Object[]{r5}
                com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.access$300(r10, r7, r8)
            L277:
                goto L24a
            L278:
                java.util.Iterator r3 = r6.iterator()
            L27c:
                boolean r4 = r3.hasNext()
                if (r4 == 0) goto L2a2
                java.lang.Object r4 = r3.next()
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Signer r4 = (com.android.apksig.internal.apk.v1.V1SchemeVerifier.Signer) r4
                boolean r5 = r1.contains(r4)
                if (r5 == 0) goto L298
                java.util.List<com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo> r5 = r10.signers
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r7 = r4.getResult()
                r5.add(r7)
                goto L2a1
            L298:
                java.util.List<com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo> r5 = r10.ignoredSigners
                com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result$SignerInfo r7 = r4.getResult()
                r5.add(r7)
            L2a1:
                goto L27c
            L2a2:
                r3 = 1
                r10.verified = r3
                return
            L2a6:
                r0 = move-exception
                r1 = r0
                r0 = r1
                com.android.apksig.apk.ApkFormatException r1 = new com.android.apksig.apk.ApkFormatException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = "Malformed ZIP entry: "
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.String r3 = r14.getName()
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.String r2 = r2.toString()
                r1.<init>(r2, r0)
                throw r1
        }
    }

    static {
            java.lang.String r0 = "SHA-512"
            java.lang.String r1 = "SHA-384"
            java.lang.String r2 = "SHA-256"
            java.lang.String r3 = "SHA-1"
            java.lang.String[] r4 = new java.lang.String[]{r0, r1, r2, r3}
            com.android.apksig.internal.apk.v1.V1SchemeVerifier.JB_MR2_AND_NEWER_DIGEST_ALGS = r4
            java.util.HashMap r4 = new java.util.HashMap
            r5 = 8
            r4.<init>(r5)
            com.android.apksig.internal.apk.v1.V1SchemeVerifier.UPPER_CASE_JCA_DIGEST_ALG_TO_CANONICAL = r4
            java.util.Map<java.lang.String, java.lang.String> r4 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.UPPER_CASE_JCA_DIGEST_ALG_TO_CANONICAL
            java.lang.String r5 = "MD5"
            r4.put(r5, r5)
            java.util.Map<java.lang.String, java.lang.String> r4 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.UPPER_CASE_JCA_DIGEST_ALG_TO_CANONICAL
            java.lang.String r6 = "SHA"
            r4.put(r6, r3)
            java.util.Map<java.lang.String, java.lang.String> r4 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.UPPER_CASE_JCA_DIGEST_ALG_TO_CANONICAL
            java.lang.String r6 = "SHA1"
            r4.put(r6, r3)
            java.util.Map<java.lang.String, java.lang.String> r4 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.UPPER_CASE_JCA_DIGEST_ALG_TO_CANONICAL
            r4.put(r3, r3)
            java.util.Map<java.lang.String, java.lang.String> r4 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.UPPER_CASE_JCA_DIGEST_ALG_TO_CANONICAL
            r4.put(r2, r2)
            java.util.Map<java.lang.String, java.lang.String> r4 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.UPPER_CASE_JCA_DIGEST_ALG_TO_CANONICAL
            r4.put(r1, r1)
            java.util.Map<java.lang.String, java.lang.String> r4 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.UPPER_CASE_JCA_DIGEST_ALG_TO_CANONICAL
            r4.put(r0, r0)
            java.util.HashMap r4 = new java.util.HashMap
            r6 = 5
            r4.<init>(r6)
            com.android.apksig.internal.apk.v1.V1SchemeVerifier.MIN_SDK_VESION_FROM_WHICH_DIGEST_SUPPORTED_IN_MANIFEST = r4
            java.util.Map<java.lang.String, java.lang.Integer> r4 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.MIN_SDK_VESION_FROM_WHICH_DIGEST_SUPPORTED_IN_MANIFEST
            r6 = 0
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r4.put(r5, r6)
            java.util.Map<java.lang.String, java.lang.Integer> r4 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.MIN_SDK_VESION_FROM_WHICH_DIGEST_SUPPORTED_IN_MANIFEST
            r4.put(r3, r6)
            java.util.Map<java.lang.String, java.lang.Integer> r3 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.MIN_SDK_VESION_FROM_WHICH_DIGEST_SUPPORTED_IN_MANIFEST
            r3.put(r2, r6)
            java.util.Map<java.lang.String, java.lang.Integer> r2 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.MIN_SDK_VESION_FROM_WHICH_DIGEST_SUPPORTED_IN_MANIFEST
            r3 = 9
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.put(r1, r3)
            java.util.Map<java.lang.String, java.lang.Integer> r1 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.MIN_SDK_VESION_FROM_WHICH_DIGEST_SUPPORTED_IN_MANIFEST
            r1.put(r0, r3)
            return
    }

    private V1SchemeVerifier() {
            r0 = this;
            r0.<init>()
            return
    }

    static /* synthetic */ byte[] access$1000(java.lang.String r1, byte[] r2) throws java.security.NoSuchAlgorithmException {
            byte[] r0 = digest(r1, r2)
            return r0
    }

    static /* synthetic */ byte[] access$1100(java.lang.String r1, byte[] r2, int r3, int r4) throws java.security.NoSuchAlgorithmException {
            byte[] r0 = digest(r1, r2, r3, r4)
            return r0
    }

    static /* synthetic */ java.util.Set access$700(com.android.apksig.util.DataSource r1, long r2, java.util.Collection r4, java.util.Map r5, java.util.List r6, int r7, int r8, com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result r9) throws com.android.apksig.apk.ApkFormatException, java.io.IOException, java.security.NoSuchAlgorithmException {
            java.util.Set r0 = verifyJarEntriesAgainstManifestAndSigners(r1, r2, r4, r5, r6, r7, r8, r9)
            return r0
    }

    private static java.util.Set<java.lang.String> checkForDuplicateEntries(java.util.List<com.android.apksig.internal.zip.CentralDirectoryRecord> r7, com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result r8) {
            java.util.HashSet r0 = new java.util.HashSet
            int r1 = r7.size()
            r0.<init>(r1)
            r1 = 0
            java.util.Iterator r2 = r7.iterator()
        Le:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L3c
            java.lang.Object r3 = r2.next()
            com.android.apksig.internal.zip.CentralDirectoryRecord r3 = (com.android.apksig.internal.zip.CentralDirectoryRecord) r3
            java.lang.String r4 = r3.getName()
            boolean r5 = r0.add(r4)
            if (r5 != 0) goto L3b
            if (r1 != 0) goto L2c
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            r1 = r5
        L2c:
            boolean r5 = r1.add(r4)
            if (r5 == 0) goto L3b
            com.android.apksig.ApkVerifier$Issue r5 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_DUPLICATE_ZIP_ENTRY
            java.lang.Object[] r6 = new java.lang.Object[]{r4}
            com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.access$200(r8, r5, r6)
        L3b:
            goto Le
        L3c:
            return r0
    }

    private static byte[] digest(java.lang.String r1, byte[] r2) throws java.security.NoSuchAlgorithmException {
            java.security.MessageDigest r0 = getMessageDigest(r1)
            byte[] r0 = r0.digest(r2)
            return r0
    }

    private static byte[] digest(java.lang.String r2, byte[] r3, int r4, int r5) throws java.security.NoSuchAlgorithmException {
            java.security.MessageDigest r0 = getMessageDigest(r2)
            r0.update(r3, r4, r5)
            byte[] r1 = r0.digest()
            return r1
    }

    private static java.lang.String getCanonicalJcaMessageDigestAlgorithm(java.lang.String r2) {
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.UPPER_CASE_JCA_DIGEST_ALG_TO_CANONICAL
            java.util.Locale r1 = java.util.Locale.US
            java.lang.String r1 = r2.toUpperCase(r1)
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    private static byte[] getDigest(java.util.Collection<com.android.apksig.internal.apk.v1.V1SchemeVerifier.NamedDigest> r3, java.lang.String r4) {
            java.util.Iterator r0 = r3.iterator()
        L4:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1c
            java.lang.Object r1 = r0.next()
            com.android.apksig.internal.apk.v1.V1SchemeVerifier$NamedDigest r1 = (com.android.apksig.internal.apk.v1.V1SchemeVerifier.NamedDigest) r1
            java.lang.String r2 = r1.jcaDigestAlgorithm
            boolean r2 = r2.equalsIgnoreCase(r4)
            if (r2 == 0) goto L1b
            byte[] r0 = r1.digest
            return r0
        L1b:
            goto L4
        L1c:
            r0 = 0
            return r0
    }

    public static java.util.Collection<com.android.apksig.internal.apk.v1.V1SchemeVerifier.NamedDigest> getDigestsToVerify(com.android.apksig.internal.jar.ManifestParser.Section r11, java.lang.String r12, int r13, int r14) {
            java.util.Base64$Decoder r0 = java.util.Base64.getDecoder()
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 1
            r1.<init>(r2)
            r2 = 0
            r3 = 18
            if (r13 >= r3) goto L61
            java.lang.String r4 = "Digest-Algorithms"
            java.lang.String r4 = r11.getAttributeValue(r4)
            if (r4 != 0) goto L19
            java.lang.String r4 = "SHA SHA1"
        L19:
            java.util.StringTokenizer r5 = new java.util.StringTokenizer
            r5.<init>(r4)
        L1e:
            boolean r6 = r5.hasMoreTokens()
            if (r6 == 0) goto L5a
            java.lang.String r6 = r5.nextToken()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.StringBuilder r7 = r7.append(r6)
            java.lang.StringBuilder r7 = r7.append(r12)
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = r11.getAttributeValue(r7)
            if (r8 != 0) goto L40
            goto L1e
        L40:
            java.lang.String r6 = getCanonicalJcaMessageDigestAlgorithm(r6)
            if (r6 == 0) goto L1e
            int r9 = getMinSdkVersionFromWhichSupportedInManifestOrSignatureFile(r6)
            if (r9 <= r13) goto L4d
            goto L1e
        L4d:
            com.android.apksig.internal.apk.v1.V1SchemeVerifier$NamedDigest r9 = new com.android.apksig.internal.apk.v1.V1SchemeVerifier$NamedDigest
            byte[] r10 = r0.decode(r8)
            r9.<init>(r6, r10, r2)
            r1.add(r9)
        L5a:
            boolean r6 = r1.isEmpty()
            if (r6 == 0) goto L61
            return r1
        L61:
            if (r14 < r3) goto L91
            java.lang.String[] r3 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.JB_MR2_AND_NEWER_DIGEST_ALGS
            int r4 = r3.length
            r5 = 0
        L67:
            if (r5 >= r4) goto L91
            r6 = r3[r5]
            java.lang.String r7 = getJarDigestAttributeName(r6, r12)
            java.lang.String r8 = r11.getAttributeValue(r7)
            if (r8 != 0) goto L79
        L76:
            int r5 = r5 + 1
            goto L67
        L79:
            byte[] r3 = r0.decode(r8)
            byte[] r4 = getDigest(r1, r6)
            if (r4 == 0) goto L89
            boolean r5 = java.util.Arrays.equals(r4, r3)
            if (r5 != 0) goto L91
        L89:
            com.android.apksig.internal.apk.v1.V1SchemeVerifier$NamedDigest r5 = new com.android.apksig.internal.apk.v1.V1SchemeVerifier$NamedDigest
            r5.<init>(r6, r3, r2)
            r1.add(r5)
        L91:
            return r1
    }

    private static java.lang.String getJarDigestAttributeName(java.lang.String r2, java.lang.String r3) {
            java.lang.String r0 = "SHA-1"
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 == 0) goto L1c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "SHA1"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            return r0
        L1c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            return r0
    }

    private static java.security.MessageDigest getMessageDigest(java.lang.String r1) throws java.security.NoSuchAlgorithmException {
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r1)
            return r0
    }

    public static int getMinSdkVersionFromWhichSupportedInManifestOrSignatureFile(java.lang.String r2) {
            java.util.Map<java.lang.String, java.lang.Integer> r0 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.MIN_SDK_VESION_FROM_WHICH_DIGEST_SUPPORTED_IN_MANIFEST
            java.util.Locale r1 = java.util.Locale.US
            java.lang.String r1 = r2.toUpperCase(r1)
            java.lang.Object r0 = r0.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L15
            int r1 = r0.intValue()
            goto L18
        L15:
            r1 = 2147483647(0x7fffffff, float:NaN)
        L18:
            return r1
    }

    private static java.util.List<java.lang.String> getSignerNames(java.util.List<com.android.apksig.internal.apk.v1.V1SchemeVerifier.Signer> r4) {
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto Lb
            java.util.List r0 = java.util.Collections.emptyList()
            return r0
        Lb:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r4.size()
            r0.<init>(r1)
            java.util.Iterator r1 = r4.iterator()
        L18:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2c
            java.lang.Object r2 = r1.next()
            com.android.apksig.internal.apk.v1.V1SchemeVerifier$Signer r2 = (com.android.apksig.internal.apk.v1.V1SchemeVerifier.Signer) r2
            java.lang.String r3 = r2.getName()
            r0.add(r3)
            goto L18
        L2c:
            return r0
    }

    private static boolean isJarEntryDigestNeededInManifest(java.lang.String r1) {
            java.lang.String r0 = "META-INF/"
            boolean r0 = r1.startsWith(r0)
            if (r0 == 0) goto La
            r0 = 0
            return r0
        La:
            java.lang.String r0 = "/"
            boolean r0 = r1.endsWith(r0)
            r0 = r0 ^ 1
            return r0
    }

    public static com.android.apksig.internal.util.Pair<com.android.apksig.internal.jar.ManifestParser.Section, java.util.Map<java.lang.String, com.android.apksig.internal.jar.ManifestParser.Section>> parseManifest(byte[] r10, java.util.Set<java.lang.String> r11, com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result r12) {
            com.android.apksig.internal.jar.ManifestParser r0 = new com.android.apksig.internal.jar.ManifestParser
            r0.<init>(r10)
            com.android.apksig.internal.jar.ManifestParser$Section r1 = r0.readSection()
            java.util.List r2 = r0.readAllSections()
            java.util.HashMap r3 = new java.util.HashMap
            int r4 = r2.size()
            r3.<init>(r4)
            r4 = 0
            java.util.Iterator r5 = r2.iterator()
        L1b:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L5e
            java.lang.Object r6 = r5.next()
            com.android.apksig.internal.jar.ManifestParser$Section r6 = (com.android.apksig.internal.jar.ManifestParser.Section) r6
            int r4 = r4 + 1
            java.lang.String r7 = r6.getName()
            if (r7 != 0) goto L3d
            com.android.apksig.ApkVerifier$Issue r8 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_UNNNAMED_MANIFEST_SECTION
            java.lang.Integer r9 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.access$200(r12, r8, r9)
            goto L1b
        L3d:
            java.lang.Object r8 = r3.put(r7, r6)
            if (r8 == 0) goto L4d
            com.android.apksig.ApkVerifier$Issue r8 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_DUPLICATE_MANIFEST_SECTION
            java.lang.Object[] r9 = new java.lang.Object[]{r7}
            com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.access$200(r12, r8, r9)
            goto L1b
        L4d:
            boolean r8 = r11.contains(r7)
            if (r8 != 0) goto L5d
            com.android.apksig.ApkVerifier$Issue r8 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_MISSING_ZIP_ENTRY_REFERENCED_IN_MANIFEST
            java.lang.Object[] r9 = new java.lang.Object[]{r7}
            com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.access$200(r12, r8, r9)
            goto L1b
        L5d:
            goto L1b
        L5e:
            com.android.apksig.internal.util.Pair r5 = com.android.apksig.internal.util.Pair.of(r1, r3)
            return r5
    }

    public static java.util.List<com.android.apksig.internal.zip.CentralDirectoryRecord> parseZipCentralDirectory(com.android.apksig.util.DataSource r1, com.android.apksig.apk.ApkUtils.ZipSections r2) throws java.io.IOException, com.android.apksig.apk.ApkFormatException {
            java.util.List r0 = com.android.apksig.internal.zip.ZipUtils.parseZipCentralDirectory(r1, r2)
            return r0
    }

    public static com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result verify(com.android.apksig.util.DataSource r15, com.android.apksig.apk.ApkUtils.ZipSections r16, java.util.Map<java.lang.Integer, java.lang.String> r17, java.util.Set<java.lang.Integer> r18, int r19, int r20) throws java.io.IOException, com.android.apksig.apk.ApkFormatException, java.security.NoSuchAlgorithmException {
            r10 = r19
            r11 = r20
            if (r10 > r11) goto L30
            com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result r0 = new com.android.apksig.internal.apk.v1.V1SchemeVerifier$Result
            r0.<init>()
            r12 = r0
            java.util.List r13 = parseZipCentralDirectory(r15, r16)
            java.util.Set r14 = checkForDuplicateEntries(r13, r12)
            boolean r0 = com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.access$000(r12)
            if (r0 == 0) goto L1b
            return r12
        L1b:
            long r1 = r16.getZipCentralDirectoryOffset()
            r0 = r15
            r3 = r13
            r4 = r14
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            r9 = r12
            com.android.apksig.internal.apk.v1.V1SchemeVerifier.Signers.access$100(r0, r1, r3, r4, r5, r6, r7, r8, r9)
            return r12
        L30:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "minSdkVersion ("
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r10)
            java.lang.String r2 = ") > maxSdkVersion ("
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r11)
            java.lang.String r2 = ")"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    private static java.util.Set<com.android.apksig.internal.apk.v1.V1SchemeVerifier.Signer> verifyJarEntriesAgainstManifestAndSigners(com.android.apksig.util.DataSource r21, long r22, java.util.Collection<com.android.apksig.internal.zip.CentralDirectoryRecord> r24, java.util.Map<java.lang.String, com.android.apksig.internal.jar.ManifestParser.Section> r25, java.util.List<com.android.apksig.internal.apk.v1.V1SchemeVerifier.Signer> r26, int r27, int r28, com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result r29) throws com.android.apksig.apk.ApkFormatException, java.io.IOException, java.security.NoSuchAlgorithmException {
            r1 = r29
            java.util.ArrayList r0 = new java.util.ArrayList
            r2 = r24
            r0.<init>(r2)
            r3 = r0
            java.util.Comparator<com.android.apksig.internal.zip.CentralDirectoryRecord> r0 = com.android.apksig.internal.zip.CentralDirectoryRecord.BY_LOCAL_FILE_HEADER_OFFSET_COMPARATOR
            java.util.Collections.sort(r3, r0)
            r0 = 0
            r4 = 0
            java.util.Iterator r5 = r3.iterator()
        L15:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L19f
            java.lang.Object r6 = r5.next()
            com.android.apksig.internal.zip.CentralDirectoryRecord r6 = (com.android.apksig.internal.zip.CentralDirectoryRecord) r6
            java.lang.String r7 = r6.getName()
            boolean r8 = isJarEntryDigestNeededInManifest(r7)
            if (r8 != 0) goto L2e
            r8 = r25
            goto L15
        L2e:
            r8 = r25
            java.lang.Object r9 = r8.get(r7)
            com.android.apksig.internal.jar.ManifestParser$Section r9 = (com.android.apksig.internal.jar.ManifestParser.Section) r9
            if (r9 != 0) goto L42
            com.android.apksig.ApkVerifier$Issue r10 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_ZIP_ENTRY_DIGEST_IN_MANIFEST
            java.lang.Object[] r11 = new java.lang.Object[]{r7}
            com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.access$200(r1, r10, r11)
            goto L15
        L42:
            java.util.ArrayList r10 = new java.util.ArrayList
            int r11 = r26.size()
            r10.<init>(r11)
            java.util.Iterator r11 = r26.iterator()
        L4f:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L69
            java.lang.Object r12 = r11.next()
            com.android.apksig.internal.apk.v1.V1SchemeVerifier$Signer r12 = (com.android.apksig.internal.apk.v1.V1SchemeVerifier.Signer) r12
            java.util.Set r13 = r12.getSigFileEntryNames()
            boolean r13 = r13.contains(r7)
            if (r13 == 0) goto L68
            r10.add(r12)
        L68:
            goto L4f
        L69:
            boolean r11 = r10.isEmpty()
            if (r11 == 0) goto L79
            com.android.apksig.ApkVerifier$Issue r11 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_ZIP_ENTRY_NOT_SIGNED
            java.lang.Object[] r12 = new java.lang.Object[]{r7}
            com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.access$200(r1, r11, r12)
            goto L15
        L79:
            if (r0 != 0) goto L80
            r0 = r10
            r4 = r7
            r11 = r4
            r4 = r0
            goto L9b
        L80:
            boolean r11 = r10.equals(r0)
            if (r11 != 0) goto L99
            com.android.apksig.ApkVerifier$Issue r11 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_ZIP_ENTRY_SIGNERS_MISMATCH
            java.util.List r12 = getSignerNames(r0)
            java.util.List r13 = getSignerNames(r10)
            java.lang.Object[] r12 = new java.lang.Object[]{r4, r12, r7, r13}
            com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.access$200(r1, r11, r12)
            goto L15
        L99:
            r11 = r4
            r4 = r0
        L9b:
            java.util.ArrayList r0 = new java.util.ArrayList
            java.lang.String r12 = "-Digest"
            r13 = r27
            r14 = r28
            java.util.Collection r12 = getDigestsToVerify(r9, r12, r13, r14)
            r0.<init>(r12)
            r12 = r0
            boolean r0 = r12.isEmpty()
            if (r0 == 0) goto Lc2
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_ZIP_ENTRY_DIGEST_IN_MANIFEST
            java.lang.Object[] r15 = new java.lang.Object[]{r7}
            com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.access$200(r1, r0, r15)
            r16 = r3
            r17 = r4
            r18 = r5
            goto L14c
        Lc2:
            int r0 = r12.size()
            java.security.MessageDigest[] r15 = new java.security.MessageDigest[r0]
            r0 = 0
        Lc9:
            int r2 = r12.size()
            if (r0 >= r2) goto Le2
            java.lang.Object r2 = r12.get(r0)
            com.android.apksig.internal.apk.v1.V1SchemeVerifier$NamedDigest r2 = (com.android.apksig.internal.apk.v1.V1SchemeVerifier.NamedDigest) r2
            java.lang.String r2 = r2.jcaDigestAlgorithm
            java.security.MessageDigest r2 = getMessageDigest(r2)
            r15[r0] = r2
            int r0 = r0 + 1
            r2 = r24
            goto Lc9
        Le2:
            com.android.apksig.util.DataSink r0 = com.android.apksig.util.DataSinks.asDataSink(r15)     // Catch: java.io.IOException -> L15f com.android.apksig.zip.ZipFormatException -> L17f
            r2 = r21
            r16 = r3
            r17 = r4
            r3 = r22
            com.android.apksig.internal.zip.LocalFileRecord.outputUncompressedData(r2, r6, r3, r0)     // Catch: java.io.IOException -> L157 com.android.apksig.zip.ZipFormatException -> L15b
            r0 = 0
        Lf4:
            int r2 = r12.size()
            if (r0 >= r2) goto L147
            java.lang.Object r2 = r12.get(r0)
            com.android.apksig.internal.apk.v1.V1SchemeVerifier$NamedDigest r2 = (com.android.apksig.internal.apk.v1.V1SchemeVerifier.NamedDigest) r2
            r18 = r15[r0]
            byte[] r3 = r18.digest()
            byte[] r4 = r2.digest
            boolean r4 = java.util.Arrays.equals(r4, r3)
            if (r4 != 0) goto L134
            com.android.apksig.ApkVerifier$Issue r4 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_ZIP_ENTRY_DIGEST_DID_NOT_VERIFY
            r18 = r5
            java.lang.String r5 = r2.jcaDigestAlgorithm
            r19 = r6
            java.util.Base64$Encoder r6 = java.util.Base64.getEncoder()
            java.lang.String r6 = r6.encodeToString(r3)
            r20 = r3
            java.util.Base64$Encoder r3 = java.util.Base64.getEncoder()
            byte[] r8 = r2.digest
            java.lang.String r3 = r3.encodeToString(r8)
            java.lang.String r8 = "META-INF/MANIFEST.MF"
            java.lang.Object[] r3 = new java.lang.Object[]{r7, r5, r8, r6, r3}
            com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.access$200(r1, r4, r3)
            goto L13a
        L134:
            r20 = r3
            r18 = r5
            r19 = r6
        L13a:
            int r0 = r0 + 1
            r2 = r21
            r3 = r22
            r8 = r25
            r5 = r18
            r6 = r19
            goto Lf4
        L147:
            r18 = r5
            r19 = r6
        L14c:
            r2 = r24
            r4 = r11
            r3 = r16
            r0 = r17
            r5 = r18
            goto L15
        L157:
            r0 = move-exception
            r19 = r6
            goto L166
        L15b:
            r0 = move-exception
            r19 = r6
            goto L186
        L15f:
            r0 = move-exception
            r16 = r3
            r17 = r4
            r19 = r6
        L166:
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Failed to read entry: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r7)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3, r0)
            throw r2
        L17f:
            r0 = move-exception
            r16 = r3
            r17 = r4
            r19 = r6
        L186:
            com.android.apksig.apk.ApkFormatException r2 = new com.android.apksig.apk.ApkFormatException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Malformed ZIP entry: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r7)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3, r0)
            throw r2
        L19f:
            r13 = r27
            r14 = r28
            r16 = r3
            if (r0 != 0) goto L1b4
            com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.JAR_SIG_NO_SIGNED_ZIP_ENTRIES
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]
            com.android.apksig.internal.apk.v1.V1SchemeVerifier.Result.access$200(r1, r2, r3)
            java.util.Set r2 = java.util.Collections.emptySet()
            return r2
        L1b4:
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>(r0)
            return r2
    }
}
