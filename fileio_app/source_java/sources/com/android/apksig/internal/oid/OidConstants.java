package com.android.apksig.internal.oid;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class OidConstants {
    public static final java.lang.String OID_DIGEST_MD5 = "1.2.840.113549.2.5";
    public static final java.lang.String OID_DIGEST_SHA1 = "1.3.14.3.2.26";
    public static final java.lang.String OID_DIGEST_SHA224 = "2.16.840.1.101.3.4.2.4";
    public static final java.lang.String OID_DIGEST_SHA256 = "2.16.840.1.101.3.4.2.1";
    public static final java.lang.String OID_DIGEST_SHA384 = "2.16.840.1.101.3.4.2.2";
    public static final java.lang.String OID_DIGEST_SHA512 = "2.16.840.1.101.3.4.2.3";
    public static final java.lang.String OID_SIG_DSA = "1.2.840.10040.4.1";
    public static final java.lang.String OID_SIG_EC_PUBLIC_KEY = "1.2.840.10045.2.1";
    public static final java.lang.String OID_SIG_MD5_WITH_RSA = "1.2.840.113549.1.1.4";
    public static final java.lang.String OID_SIG_RSA = "1.2.840.113549.1.1.1";
    public static final java.lang.String OID_SIG_SHA1_WITH_DSA = "1.2.840.10040.4.3";
    public static final java.lang.String OID_SIG_SHA1_WITH_ECDSA = "1.2.840.10045.4.1";
    public static final java.lang.String OID_SIG_SHA1_WITH_RSA = "1.2.840.113549.1.1.5";
    public static final java.lang.String OID_SIG_SHA224_WITH_DSA = "2.16.840.1.101.3.4.3.1";
    public static final java.lang.String OID_SIG_SHA224_WITH_ECDSA = "1.2.840.10045.4.3.1";
    public static final java.lang.String OID_SIG_SHA224_WITH_RSA = "1.2.840.113549.1.1.14";
    public static final java.lang.String OID_SIG_SHA256_WITH_DSA = "2.16.840.1.101.3.4.3.2";
    public static final java.lang.String OID_SIG_SHA256_WITH_ECDSA = "1.2.840.10045.4.3.2";
    public static final java.lang.String OID_SIG_SHA256_WITH_RSA = "1.2.840.113549.1.1.11";
    public static final java.lang.String OID_SIG_SHA384_WITH_DSA = "2.16.840.1.101.3.4.3.3";
    public static final java.lang.String OID_SIG_SHA384_WITH_ECDSA = "1.2.840.10045.4.3.3";
    public static final java.lang.String OID_SIG_SHA384_WITH_RSA = "1.2.840.113549.1.1.12";
    public static final java.lang.String OID_SIG_SHA512_WITH_DSA = "2.16.840.1.101.3.4.3.4";
    public static final java.lang.String OID_SIG_SHA512_WITH_ECDSA = "1.2.840.10045.4.3.4";
    public static final java.lang.String OID_SIG_SHA512_WITH_RSA = "1.2.840.113549.1.1.13";
    public static final java.util.Map<java.lang.String, java.lang.String> OID_TO_JCA_DIGEST_ALG = null;
    public static final java.util.Map<java.lang.String, java.lang.String> OID_TO_JCA_SIGNATURE_ALG = null;
    public static final java.util.Map<java.lang.String, java.util.List<com.android.apksig.internal.util.InclusiveIntRange>> SUPPORTED_SIG_ALG_OIDS = null;

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class OidToUserFriendlyNameMapper {
        private static final java.util.Map<java.lang.String, java.lang.String> OID_TO_USER_FRIENDLY_NAME = null;

        static {
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME = r0
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "1.2.840.113549.2.5"
                java.lang.String r2 = "MD5"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "1.3.14.3.2.26"
                java.lang.String r2 = "SHA-1"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "2.16.840.1.101.3.4.2.4"
                java.lang.String r2 = "SHA-224"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "2.16.840.1.101.3.4.2.1"
                java.lang.String r2 = "SHA-256"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "2.16.840.1.101.3.4.2.2"
                java.lang.String r2 = "SHA-384"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "2.16.840.1.101.3.4.2.3"
                java.lang.String r2 = "SHA-512"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "1.2.840.113549.1.1.1"
                java.lang.String r2 = "RSA"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "1.2.840.113549.1.1.4"
                java.lang.String r2 = "MD5 with RSA"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "1.2.840.113549.1.1.5"
                java.lang.String r2 = "SHA-1 with RSA"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "1.2.840.113549.1.1.14"
                java.lang.String r2 = "SHA-224 with RSA"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "1.2.840.113549.1.1.11"
                java.lang.String r2 = "SHA-256 with RSA"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "1.2.840.113549.1.1.12"
                java.lang.String r2 = "SHA-384 with RSA"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "1.2.840.113549.1.1.13"
                java.lang.String r2 = "SHA-512 with RSA"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "1.2.840.10040.4.1"
                java.lang.String r2 = "DSA"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "1.2.840.10040.4.3"
                java.lang.String r2 = "SHA-1 with DSA"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "2.16.840.1.101.3.4.3.1"
                java.lang.String r2 = "SHA-224 with DSA"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "2.16.840.1.101.3.4.3.2"
                java.lang.String r2 = "SHA-256 with DSA"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "2.16.840.1.101.3.4.3.3"
                java.lang.String r2 = "SHA-384 with DSA"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "2.16.840.1.101.3.4.3.4"
                java.lang.String r2 = "SHA-512 with DSA"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "1.2.840.10045.2.1"
                java.lang.String r2 = "ECDSA"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "1.2.840.10045.4.1"
                java.lang.String r2 = "SHA-1 with ECDSA"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "1.2.840.10045.4.3.1"
                java.lang.String r2 = "SHA-224 with ECDSA"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "1.2.840.10045.4.3.2"
                java.lang.String r2 = "SHA-256 with ECDSA"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "1.2.840.10045.4.3.3"
                java.lang.String r2 = "SHA-384 with ECDSA"
                r0.put(r1, r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.String r1 = "1.2.840.10045.4.3.4"
                java.lang.String r2 = "SHA-512 with ECDSA"
                r0.put(r1, r2)
                return
        }

        private OidToUserFriendlyNameMapper() {
                r0 = this;
                r0.<init>()
                return
        }

        public static java.lang.String getUserFriendlyNameForOid(java.lang.String r1) {
                java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OidToUserFriendlyNameMapper.OID_TO_USER_FRIENDLY_NAME
                java.lang.Object r0 = r0.get(r1)
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }
    }

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.android.apksig.internal.oid.OidConstants.SUPPORTED_SIG_ALG_OIDS = r0
            r0 = 1
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            r2 = 0
            com.android.apksig.internal.util.InclusiveIntRange r3 = com.android.apksig.internal.util.InclusiveIntRange.from(r2)
            r1[r2] = r3
            java.lang.String r3 = "1.2.840.113549.2.5"
            java.lang.String r4 = "1.2.840.113549.1.1.1"
            addSupportedSigAlg(r3, r4, r1)
            r1 = 2
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r1]
            r4 = 8
            com.android.apksig.internal.util.InclusiveIntRange r4 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r2, r4)
            r1[r2] = r4
            r4 = 21
            com.android.apksig.internal.util.InclusiveIntRange r5 = com.android.apksig.internal.util.InclusiveIntRange.from(r4)
            r1[r0] = r5
            java.lang.String r5 = "1.2.840.113549.1.1.4"
            addSupportedSigAlg(r3, r5, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            r6 = 23
            com.android.apksig.internal.util.InclusiveIntRange r7 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r2] = r7
            java.lang.String r7 = "1.2.840.113549.1.1.5"
            addSupportedSigAlg(r3, r7, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r8 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r2] = r8
            java.lang.String r8 = "1.2.840.113549.1.1.14"
            addSupportedSigAlg(r3, r8, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r9 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r2] = r9
            java.lang.String r9 = "1.2.840.113549.1.1.11"
            addSupportedSigAlg(r3, r9, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r10 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r2] = r10
            java.lang.String r10 = "1.2.840.113549.1.1.12"
            addSupportedSigAlg(r3, r10, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r11 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r2] = r11
            java.lang.String r11 = "1.2.840.113549.1.1.13"
            addSupportedSigAlg(r3, r11, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r12 = com.android.apksig.internal.util.InclusiveIntRange.from(r2)
            r1[r2] = r12
            java.lang.String r12 = "1.3.14.3.2.26"
            java.lang.String r13 = "1.2.840.113549.1.1.1"
            addSupportedSigAlg(r12, r13, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r13 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r2] = r13
            addSupportedSigAlg(r12, r5, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r13 = com.android.apksig.internal.util.InclusiveIntRange.from(r2)
            r1[r2] = r13
            addSupportedSigAlg(r12, r7, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r13 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r2] = r13
            addSupportedSigAlg(r12, r8, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r13 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r2] = r13
            addSupportedSigAlg(r12, r9, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r13 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r2] = r13
            addSupportedSigAlg(r12, r10, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r13 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r2] = r13
            addSupportedSigAlg(r12, r11, r1)
            r1 = 2
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r1]
            r13 = 8
            com.android.apksig.internal.util.InclusiveIntRange r13 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r2, r13)
            r1[r2] = r13
            com.android.apksig.internal.util.InclusiveIntRange r13 = com.android.apksig.internal.util.InclusiveIntRange.from(r4)
            r1[r0] = r13
            java.lang.String r13 = "2.16.840.1.101.3.4.2.4"
            java.lang.String r14 = "1.2.840.113549.1.1.1"
            addSupportedSigAlg(r13, r14, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r14 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r2] = r14
            addSupportedSigAlg(r13, r5, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r14 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r2] = r14
            addSupportedSigAlg(r13, r7, r1)
            r1 = 2
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r1]
            r14 = 8
            com.android.apksig.internal.util.InclusiveIntRange r14 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r2, r14)
            r1[r2] = r14
            com.android.apksig.internal.util.InclusiveIntRange r14 = com.android.apksig.internal.util.InclusiveIntRange.from(r4)
            r1[r0] = r14
            addSupportedSigAlg(r13, r8, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r14 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r4)
            r1[r2] = r14
            addSupportedSigAlg(r13, r9, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r14 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r2] = r14
            addSupportedSigAlg(r13, r10, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r14 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r2] = r14
            addSupportedSigAlg(r13, r11, r1)
            r1 = 2
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r1]
            r14 = 8
            com.android.apksig.internal.util.InclusiveIntRange r14 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r2, r14)
            r1[r2] = r14
            r14 = 18
            com.android.apksig.internal.util.InclusiveIntRange r15 = com.android.apksig.internal.util.InclusiveIntRange.from(r14)
            r1[r0] = r15
            java.lang.String r15 = "2.16.840.1.101.3.4.2.1"
            java.lang.String r14 = "1.2.840.113549.1.1.1"
            addSupportedSigAlg(r15, r14, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r14 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r2] = r14
            addSupportedSigAlg(r15, r5, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r14 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r4)
            r1[r2] = r14
            addSupportedSigAlg(r15, r7, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r14 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r2] = r14
            addSupportedSigAlg(r15, r8, r1)
            r1 = 2
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r1]
            r14 = 8
            com.android.apksig.internal.util.InclusiveIntRange r14 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r2, r14)
            r1[r2] = r14
            r14 = 18
            com.android.apksig.internal.util.InclusiveIntRange r17 = com.android.apksig.internal.util.InclusiveIntRange.from(r14)
            r1[r0] = r17
            addSupportedSigAlg(r15, r9, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r14 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r2] = r14
            addSupportedSigAlg(r15, r10, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r14 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r2] = r14
            addSupportedSigAlg(r15, r11, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            r14 = 18
            com.android.apksig.internal.util.InclusiveIntRange r17 = com.android.apksig.internal.util.InclusiveIntRange.from(r14)
            r1[r2] = r17
            java.lang.String r14 = "2.16.840.1.101.3.4.2.2"
            java.lang.String r2 = "1.2.840.113549.1.1.1"
            addSupportedSigAlg(r14, r2, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r2 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r17 = 0
            r1[r17] = r2
            addSupportedSigAlg(r14, r5, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r2 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r17] = r2
            addSupportedSigAlg(r14, r7, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r2 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r17] = r2
            addSupportedSigAlg(r14, r8, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r2 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r17] = r2
            addSupportedSigAlg(r14, r9, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r2 = com.android.apksig.internal.util.InclusiveIntRange.from(r4)
            r1[r17] = r2
            addSupportedSigAlg(r14, r10, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r2 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r17] = r2
            addSupportedSigAlg(r14, r11, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            r2 = 18
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.from(r2)
            r1[r17] = r18
            java.lang.String r2 = "2.16.840.1.101.3.4.2.3"
            java.lang.String r4 = "1.2.840.113549.1.1.1"
            addSupportedSigAlg(r2, r4, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            r4 = 21
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r17] = r18
            addSupportedSigAlg(r2, r5, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r17] = r18
            addSupportedSigAlg(r2, r7, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r17] = r18
            addSupportedSigAlg(r2, r8, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r17] = r18
            addSupportedSigAlg(r2, r9, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r4)
            r1[r17] = r18
            addSupportedSigAlg(r2, r10, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.from(r4)
            r1[r17] = r18
            addSupportedSigAlg(r2, r11, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r4, r6)
            r1[r17] = r18
            java.lang.String r4 = "1.2.840.10040.4.3"
            addSupportedSigAlg(r3, r4, r1)
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r0]
            r0 = 21
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r0, r6)
            r1[r17] = r18
            java.lang.String r0 = "2.16.840.1.101.3.4.3.1"
            addSupportedSigAlg(r3, r0, r1)
            r19 = r11
            r1 = 1
            com.android.apksig.internal.util.InclusiveIntRange[] r11 = new com.android.apksig.internal.util.InclusiveIntRange[r1]
            r1 = 21
            com.android.apksig.internal.util.InclusiveIntRange r20 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r1, r6)
            r11[r17] = r20
            java.lang.String r1 = "2.16.840.1.101.3.4.3.2"
            addSupportedSigAlg(r3, r1, r11)
            r11 = 1
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            com.android.apksig.internal.util.InclusiveIntRange r20 = com.android.apksig.internal.util.InclusiveIntRange.from(r17)
            r6[r17] = r20
            java.lang.String r11 = "1.2.840.10040.4.1"
            addSupportedSigAlg(r12, r11, r6)
            r6 = 1
            com.android.apksig.internal.util.InclusiveIntRange[] r11 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            r20 = 9
            com.android.apksig.internal.util.InclusiveIntRange r20 = com.android.apksig.internal.util.InclusiveIntRange.from(r20)
            r11[r17] = r20
            addSupportedSigAlg(r12, r4, r11)
            com.android.apksig.internal.util.InclusiveIntRange[] r11 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            r21 = r10
            r6 = 21
            r10 = 23
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r6, r10)
            r11[r17] = r18
            addSupportedSigAlg(r12, r0, r11)
            r20 = r9
            r11 = 1
            com.android.apksig.internal.util.InclusiveIntRange[] r9 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            com.android.apksig.internal.util.InclusiveIntRange r22 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r6, r10)
            r9[r17] = r22
            addSupportedSigAlg(r12, r1, r9)
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            r9 = 22
            com.android.apksig.internal.util.InclusiveIntRange r9 = com.android.apksig.internal.util.InclusiveIntRange.from(r9)
            r6[r17] = r9
            java.lang.String r9 = "1.2.840.10040.4.1"
            addSupportedSigAlg(r13, r9, r6)
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            r9 = 21
            r10 = 23
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r9, r10)
            r6[r17] = r18
            addSupportedSigAlg(r13, r4, r6)
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            com.android.apksig.internal.util.InclusiveIntRange r10 = com.android.apksig.internal.util.InclusiveIntRange.from(r9)
            r6[r17] = r10
            addSupportedSigAlg(r13, r0, r6)
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            r10 = 23
            com.android.apksig.internal.util.InclusiveIntRange r22 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r9, r10)
            r6[r17] = r22
            addSupportedSigAlg(r13, r1, r6)
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            r9 = 22
            com.android.apksig.internal.util.InclusiveIntRange r9 = com.android.apksig.internal.util.InclusiveIntRange.from(r9)
            r6[r17] = r9
            java.lang.String r9 = "1.2.840.10040.4.1"
            addSupportedSigAlg(r15, r9, r6)
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            r9 = 21
            r10 = 23
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r9, r10)
            r6[r17] = r18
            addSupportedSigAlg(r15, r4, r6)
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r9, r10)
            r6[r17] = r18
            addSupportedSigAlg(r15, r0, r6)
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            com.android.apksig.internal.util.InclusiveIntRange r10 = com.android.apksig.internal.util.InclusiveIntRange.from(r9)
            r6[r17] = r10
            addSupportedSigAlg(r15, r1, r6)
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            r10 = 23
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r9, r10)
            r6[r17] = r18
            addSupportedSigAlg(r14, r4, r6)
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r9, r10)
            r6[r17] = r18
            addSupportedSigAlg(r14, r0, r6)
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r9, r10)
            r6[r17] = r18
            addSupportedSigAlg(r14, r1, r6)
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r9, r10)
            r6[r17] = r18
            addSupportedSigAlg(r2, r4, r6)
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r9, r10)
            r6[r17] = r18
            addSupportedSigAlg(r2, r0, r6)
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            com.android.apksig.internal.util.InclusiveIntRange r22 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r9, r10)
            r6[r17] = r22
            addSupportedSigAlg(r2, r1, r6)
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            r9 = 18
            com.android.apksig.internal.util.InclusiveIntRange r10 = com.android.apksig.internal.util.InclusiveIntRange.from(r9)
            r6[r17] = r10
            java.lang.String r9 = "1.2.840.10045.2.1"
            addSupportedSigAlg(r12, r9, r6)
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            r9 = 21
            com.android.apksig.internal.util.InclusiveIntRange r10 = com.android.apksig.internal.util.InclusiveIntRange.from(r9)
            r6[r17] = r10
            java.lang.String r9 = "1.2.840.10045.2.1"
            addSupportedSigAlg(r13, r9, r6)
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            r9 = 18
            com.android.apksig.internal.util.InclusiveIntRange r10 = com.android.apksig.internal.util.InclusiveIntRange.from(r9)
            r6[r17] = r10
            java.lang.String r10 = "1.2.840.10045.2.1"
            addSupportedSigAlg(r15, r10, r6)
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            com.android.apksig.internal.util.InclusiveIntRange r10 = com.android.apksig.internal.util.InclusiveIntRange.from(r9)
            r6[r17] = r10
            java.lang.String r10 = "1.2.840.10045.2.1"
            addSupportedSigAlg(r14, r10, r6)
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            com.android.apksig.internal.util.InclusiveIntRange r10 = com.android.apksig.internal.util.InclusiveIntRange.from(r9)
            r6[r17] = r10
            java.lang.String r9 = "1.2.840.10045.2.1"
            addSupportedSigAlg(r2, r9, r6)
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            r9 = 21
            r10 = 23
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r9, r10)
            r6[r17] = r18
            java.lang.String r9 = "1.2.840.10045.4.1"
            addSupportedSigAlg(r3, r9, r6)
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r11]
            r11 = 21
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r10)
            r6[r17] = r18
            java.lang.String r10 = "1.2.840.10045.4.3.1"
            addSupportedSigAlg(r3, r10, r6)
            r22 = r1
            r6 = 1
            com.android.apksig.internal.util.InclusiveIntRange[] r1 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            r6 = 23
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r6)
            r1[r17] = r18
            java.lang.String r6 = "1.2.840.10045.4.3.2"
            addSupportedSigAlg(r3, r6, r1)
            r1 = 1
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r1]
            r1 = 23
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r1)
            r6[r17] = r18
            java.lang.String r1 = "1.2.840.10045.4.3.3"
            addSupportedSigAlg(r3, r1, r6)
            r1 = 1
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r1]
            r1 = 23
            com.android.apksig.internal.util.InclusiveIntRange r23 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r1)
            r6[r17] = r23
            java.lang.String r1 = "1.2.840.10045.4.3.4"
            addSupportedSigAlg(r3, r1, r6)
            r1 = 1
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r1]
            r11 = 18
            com.android.apksig.internal.util.InclusiveIntRange r11 = com.android.apksig.internal.util.InclusiveIntRange.from(r11)
            r6[r17] = r11
            addSupportedSigAlg(r12, r9, r6)
            com.android.apksig.internal.util.InclusiveIntRange[] r6 = new com.android.apksig.internal.util.InclusiveIntRange[r1]
            r1 = 23
            r11 = 21
            com.android.apksig.internal.util.InclusiveIntRange r16 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r1)
            r6[r17] = r16
            addSupportedSigAlg(r12, r10, r6)
            r6 = 1
            r16 = r0
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r1)
            r0[r17] = r18
            java.lang.String r1 = "1.2.840.10045.4.3.2"
            addSupportedSigAlg(r12, r1, r0)
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            r1 = 23
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r1)
            r0[r17] = r18
            java.lang.String r1 = "1.2.840.10045.4.3.3"
            addSupportedSigAlg(r12, r1, r0)
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            r1 = 23
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r1)
            r0[r17] = r18
            java.lang.String r1 = "1.2.840.10045.4.3.4"
            addSupportedSigAlg(r12, r1, r0)
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            r1 = 23
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r1)
            r0[r17] = r18
            addSupportedSigAlg(r13, r9, r0)
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            com.android.apksig.internal.util.InclusiveIntRange r1 = com.android.apksig.internal.util.InclusiveIntRange.from(r11)
            r0[r17] = r1
            addSupportedSigAlg(r13, r10, r0)
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            r1 = 23
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r1)
            r0[r17] = r18
            java.lang.String r1 = "1.2.840.10045.4.3.2"
            addSupportedSigAlg(r13, r1, r0)
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            r1 = 23
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r1)
            r0[r17] = r18
            java.lang.String r1 = "1.2.840.10045.4.3.3"
            addSupportedSigAlg(r13, r1, r0)
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            r1 = 23
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r1)
            r0[r17] = r18
            java.lang.String r1 = "1.2.840.10045.4.3.4"
            addSupportedSigAlg(r13, r1, r0)
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            r1 = 23
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r1)
            r0[r17] = r18
            addSupportedSigAlg(r15, r9, r0)
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r1)
            r0[r17] = r18
            addSupportedSigAlg(r15, r10, r0)
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            com.android.apksig.internal.util.InclusiveIntRange r1 = com.android.apksig.internal.util.InclusiveIntRange.from(r11)
            r0[r17] = r1
            java.lang.String r1 = "1.2.840.10045.4.3.2"
            addSupportedSigAlg(r15, r1, r0)
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            r1 = 23
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r1)
            r0[r17] = r18
            java.lang.String r1 = "1.2.840.10045.4.3.3"
            addSupportedSigAlg(r15, r1, r0)
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            r1 = 23
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r1)
            r0[r17] = r18
            java.lang.String r1 = "1.2.840.10045.4.3.4"
            addSupportedSigAlg(r15, r1, r0)
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            r1 = 23
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r1)
            r0[r17] = r18
            addSupportedSigAlg(r14, r9, r0)
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r1)
            r0[r17] = r18
            addSupportedSigAlg(r14, r10, r0)
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r1)
            r0[r17] = r18
            java.lang.String r1 = "1.2.840.10045.4.3.2"
            addSupportedSigAlg(r14, r1, r0)
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            com.android.apksig.internal.util.InclusiveIntRange r1 = com.android.apksig.internal.util.InclusiveIntRange.from(r11)
            r0[r17] = r1
            java.lang.String r1 = "1.2.840.10045.4.3.3"
            addSupportedSigAlg(r14, r1, r0)
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            r1 = 23
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r1)
            r0[r17] = r18
            java.lang.String r1 = "1.2.840.10045.4.3.4"
            addSupportedSigAlg(r14, r1, r0)
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            r1 = 23
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r1)
            r0[r17] = r18
            addSupportedSigAlg(r2, r9, r0)
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r1)
            r0[r17] = r18
            addSupportedSigAlg(r2, r10, r0)
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            com.android.apksig.internal.util.InclusiveIntRange r18 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r1)
            r0[r17] = r18
            java.lang.String r1 = "1.2.840.10045.4.3.2"
            addSupportedSigAlg(r2, r1, r0)
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            r1 = 23
            com.android.apksig.internal.util.InclusiveIntRange r1 = com.android.apksig.internal.util.InclusiveIntRange.fromTo(r11, r1)
            r0[r17] = r1
            java.lang.String r1 = "1.2.840.10045.4.3.3"
            addSupportedSigAlg(r2, r1, r0)
            com.android.apksig.internal.util.InclusiveIntRange[] r0 = new com.android.apksig.internal.util.InclusiveIntRange[r6]
            com.android.apksig.internal.util.InclusiveIntRange r1 = com.android.apksig.internal.util.InclusiveIntRange.from(r11)
            r0[r17] = r1
            java.lang.String r1 = "1.2.840.10045.4.3.4"
            addSupportedSigAlg(r2, r1, r0)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_DIGEST_ALG = r0
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_DIGEST_ALG
            java.lang.String r1 = "MD5"
            r0.put(r3, r1)
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_DIGEST_ALG
            java.lang.String r1 = "SHA-1"
            r0.put(r12, r1)
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_DIGEST_ALG
            java.lang.String r1 = "SHA-224"
            r0.put(r13, r1)
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_DIGEST_ALG
            java.lang.String r1 = "SHA-256"
            r0.put(r15, r1)
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_DIGEST_ALG
            java.lang.String r1 = "SHA-384"
            r0.put(r14, r1)
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_DIGEST_ALG
            java.lang.String r1 = "SHA-512"
            r0.put(r2, r1)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_SIGNATURE_ALG = r0
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_SIGNATURE_ALG
            java.lang.String r1 = "MD5withRSA"
            r0.put(r5, r1)
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_SIGNATURE_ALG
            java.lang.String r1 = "SHA1withRSA"
            r0.put(r7, r1)
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_SIGNATURE_ALG
            java.lang.String r1 = "SHA224withRSA"
            r0.put(r8, r1)
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_SIGNATURE_ALG
            java.lang.String r1 = "SHA256withRSA"
            r2 = r20
            r0.put(r2, r1)
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_SIGNATURE_ALG
            java.lang.String r1 = "SHA384withRSA"
            r2 = r21
            r0.put(r2, r1)
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_SIGNATURE_ALG
            java.lang.String r1 = "SHA512withRSA"
            r2 = r19
            r0.put(r2, r1)
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_SIGNATURE_ALG
            java.lang.String r1 = "SHA1withDSA"
            r0.put(r4, r1)
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_SIGNATURE_ALG
            java.lang.String r1 = "SHA224withDSA"
            r2 = r16
            r0.put(r2, r1)
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_SIGNATURE_ALG
            java.lang.String r1 = "SHA256withDSA"
            r2 = r22
            r0.put(r2, r1)
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_SIGNATURE_ALG
            java.lang.String r1 = "SHA1withECDSA"
            r0.put(r9, r1)
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_SIGNATURE_ALG
            java.lang.String r1 = "SHA224withECDSA"
            r0.put(r10, r1)
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_SIGNATURE_ALG
            java.lang.String r1 = "1.2.840.10045.4.3.2"
            java.lang.String r2 = "SHA256withECDSA"
            r0.put(r1, r2)
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_SIGNATURE_ALG
            java.lang.String r1 = "1.2.840.10045.4.3.3"
            java.lang.String r2 = "SHA384withECDSA"
            r0.put(r1, r2)
            java.util.Map<java.lang.String, java.lang.String> r0 = com.android.apksig.internal.oid.OidConstants.OID_TO_JCA_SIGNATURE_ALG
            java.lang.String r1 = "1.2.840.10045.4.3.4"
            java.lang.String r2 = "SHA512withECDSA"
            r0.put(r1, r2)
            return
    }

    private OidConstants() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void addSupportedSigAlg(java.lang.String r3, java.lang.String r4, com.android.apksig.internal.util.InclusiveIntRange... r5) {
            java.util.Map<java.lang.String, java.util.List<com.android.apksig.internal.util.InclusiveIntRange>> r0 = com.android.apksig.internal.oid.OidConstants.SUPPORTED_SIG_ALG_OIDS
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r2 = "with"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.util.List r2 = java.util.Arrays.asList(r5)
            r0.put(r1, r2)
            return
    }

    public static java.util.List<com.android.apksig.internal.util.InclusiveIntRange> getSigAlgSupportedApiLevels(java.lang.String r3, java.lang.String r4) {
            java.util.Map<java.lang.String, java.util.List<com.android.apksig.internal.util.InclusiveIntRange>> r0 = com.android.apksig.internal.oid.OidConstants.SUPPORTED_SIG_ALG_OIDS
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r2 = "with"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.Object r0 = r0.get(r1)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L23
            r1 = r0
            goto L27
        L23:
            java.util.List r1 = java.util.Collections.emptyList()
        L27:
            return r1
    }
}
