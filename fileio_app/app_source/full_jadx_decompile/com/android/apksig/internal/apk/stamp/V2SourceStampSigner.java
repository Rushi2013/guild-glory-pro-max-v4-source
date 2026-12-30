package com.android.apksig.internal.apk.stamp;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class V2SourceStampSigner {
    public static final int V2_SOURCE_STAMP_BLOCK_ID = 1845461005;
    private final java.util.Map<java.lang.Integer, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]>> mSignatureSchemeDigestInfos;
    private final com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig mSourceStampSignerConfig;
    private final boolean mSourceStampTimestampEnabled;

    /* renamed from: com.android.apksig.internal.apk.stamp.V2SourceStampSigner$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class Builder {
        private final java.util.Map<java.lang.Integer, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]>> mSignatureSchemeDigestInfos;
        private final com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig mSourceStampSignerConfig;
        private boolean mSourceStampTimestampEnabled;

        public Builder(com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig r2, java.util.Map<java.lang.Integer, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]>> r3) {
                r1 = this;
                r1.<init>()
                r0 = 1
                r1.mSourceStampTimestampEnabled = r0
                r1.mSourceStampSignerConfig = r2
                r1.mSignatureSchemeDigestInfos = r3
                return
        }

        static /* synthetic */ com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig access$000(com.android.apksig.internal.apk.stamp.V2SourceStampSigner.Builder r1) {
                com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r0 = r1.mSourceStampSignerConfig
                return r0
        }

        static /* synthetic */ java.util.Map access$100(com.android.apksig.internal.apk.stamp.V2SourceStampSigner.Builder r1) {
                java.util.Map<java.lang.Integer, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]>> r0 = r1.mSignatureSchemeDigestInfos
                return r0
        }

        static /* synthetic */ boolean access$200(com.android.apksig.internal.apk.stamp.V2SourceStampSigner.Builder r1) {
                boolean r0 = r1.mSourceStampTimestampEnabled
                return r0
        }

        public com.android.apksig.internal.apk.stamp.V2SourceStampSigner build() {
                r2 = this;
                com.android.apksig.internal.apk.stamp.V2SourceStampSigner r0 = new com.android.apksig.internal.apk.stamp.V2SourceStampSigner
                r1 = 0
                r0.<init>(r2, r1)
                return r0
        }

        public com.android.apksig.internal.apk.stamp.V2SourceStampSigner.Builder setSourceStampTimestampEnabled(boolean r1) {
                r0 = this;
                r0.mSourceStampTimestampEnabled = r1
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static final class SourceStampBlock {
        public java.util.List<com.android.apksig.internal.util.Pair<java.lang.Integer, byte[]>> signedDigests;
        public java.util.List<com.android.apksig.internal.util.Pair<java.lang.Integer, byte[]>> signedStampAttributes;
        public byte[] stampAttributes;
        public byte[] stampCertificate;

        private SourceStampBlock() {
                r0 = this;
                r0.<init>()
                return
        }

        /* synthetic */ SourceStampBlock(com.android.apksig.internal.apk.stamp.V2SourceStampSigner.AnonymousClass1 r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    private V2SourceStampSigner(com.android.apksig.internal.apk.stamp.V2SourceStampSigner.Builder r2) {
            r1 = this;
            r1.<init>()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r0 = com.android.apksig.internal.apk.stamp.V2SourceStampSigner.Builder.access$000(r2)
            r1.mSourceStampSignerConfig = r0
            java.util.Map r0 = com.android.apksig.internal.apk.stamp.V2SourceStampSigner.Builder.access$100(r2)
            r1.mSignatureSchemeDigestInfos = r0
            boolean r0 = com.android.apksig.internal.apk.stamp.V2SourceStampSigner.Builder.access$200(r2)
            r1.mSourceStampTimestampEnabled = r0
            return
    }

    /* synthetic */ V2SourceStampSigner(com.android.apksig.internal.apk.stamp.V2SourceStampSigner.Builder r1, com.android.apksig.internal.apk.stamp.V2SourceStampSigner.AnonymousClass1 r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private static byte[] encodeStampAttributes(java.util.Map<java.lang.Integer, byte[]> r5) {
            r0 = 0
            java.util.Collection r1 = r5.values()
            java.util.Iterator r1 = r1.iterator()
        L9:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L1a
            java.lang.Object r2 = r1.next()
            byte[] r2 = (byte[]) r2
            int r3 = r2.length
            int r3 = r3 + 8
            int r0 = r0 + r3
            goto L9
        L1a:
            int r1 = r0 + 4
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r1)
            java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN
            r1.order(r2)
            r1.putInt(r0)
            java.util.Set r2 = r5.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L30:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L5f
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getValue()
            byte[] r4 = (byte[]) r4
            int r4 = r4.length
            int r4 = r4 + 4
            r1.putInt(r4)
            java.lang.Object r4 = r3.getKey()
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            r1.putInt(r4)
            java.lang.Object r4 = r3.getValue()
            byte[] r4 = (byte[]) r4
            r1.put(r4)
            goto L30
        L5f:
            byte[] r2 = r1.array()
            return r2
    }

    public static com.android.apksig.internal.util.Pair<byte[], java.lang.Integer> generateSourceStampBlock(com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig r1, java.util.Map<java.lang.Integer, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]>> r2) throws java.security.SignatureException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException {
            com.android.apksig.internal.apk.stamp.V2SourceStampSigner$Builder r0 = new com.android.apksig.internal.apk.stamp.V2SourceStampSigner$Builder
            r0.<init>(r1, r2)
            com.android.apksig.internal.apk.stamp.V2SourceStampSigner r0 = r0.build()
            com.android.apksig.internal.util.Pair r0 = r0.generateSourceStampBlock()
            return r0
    }

    private java.util.Map<java.lang.Integer, byte[]> generateStampAttributes(com.android.apksig.SigningCertificateLineage r7) {
            r6 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            boolean r1 = r6.mSourceStampTimestampEnabled
            if (r1 == 0) goto L4d
            java.time.Instant r1 = java.time.Instant.now()
            long r1 = r1.getEpochSecond()
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L34
            r3 = 8
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.allocate(r3)
            java.nio.ByteOrder r4 = java.nio.ByteOrder.LITTLE_ENDIAN
            r3.order(r4)
            r3.putLong(r1)
            r4 = -465807034(0xffffffffe43c5946, float:-1.3897683E22)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            byte[] r5 = r3.array()
            r0.put(r4, r5)
            goto L4d
        L34:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Received an invalid value from Instant#getTimestamp: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L4d:
            if (r7 == 0) goto L5d
            r1 = -1654455305(0xffffffff9d6303f7, float:-3.004525E-21)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            byte[] r2 = r7.encodeSigningCertificateLineage()
            r0.put(r1, r2)
        L5d:
            return r0
    }

    private static void getSignedDigestsFor(int r6, java.util.Map<java.lang.Integer, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]>> r7, com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig r8, java.util.List<com.android.apksig.internal.util.Pair<java.lang.Integer, byte[]>> r9) throws java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.SignatureException {
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            boolean r0 = r7.containsKey(r0)
            if (r0 != 0) goto Lb
            return
        Lb:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            java.lang.Object r0 = r7.get(r0)
            java.util.Map r0 = (java.util.Map) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Set r2 = r0.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L23:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L4b
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            com.android.apksig.internal.apk.ContentDigestAlgorithm r4 = (com.android.apksig.internal.apk.ContentDigestAlgorithm) r4
            int r4 = r4.getId()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r5 = r3.getValue()
            byte[] r5 = (byte[]) r5
            com.android.apksig.internal.util.Pair r4 = com.android.apksig.internal.util.Pair.of(r4, r5)
            r1.add(r4)
            goto L23
        L4b:
            com.android.apksig.internal.apk.stamp.V1SourceStampSigner$$ExternalSyntheticLambda0 r2 = new com.android.apksig.internal.apk.stamp.V1SourceStampSigner$$ExternalSyntheticLambda0
            r2.<init>()
            java.util.Comparator r2 = java.util.Comparator.comparing(r2)
            java.util.Collections.sort(r1, r2)
            byte[] r2 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(r1)
            java.util.List r3 = com.android.apksig.internal.apk.ApkSigningBlockUtils.generateSignaturesOverData(r8, r2)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
            byte[] r5 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(r3)
            com.android.apksig.internal.util.Pair r4 = com.android.apksig.internal.util.Pair.of(r4, r5)
            r9.add(r4)
            return
    }

    public com.android.apksig.internal.util.Pair<byte[], java.lang.Integer> generateSourceStampBlock() throws java.security.SignatureException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException {
            r8 = this;
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r0 = r8.mSourceStampSignerConfig
            java.util.List<java.security.cert.X509Certificate> r0 = r0.certificates
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L9d
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Map<java.lang.Integer, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]>> r1 = r8.mSignatureSchemeDigestInfos
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r2 = r8.mSourceStampSignerConfig
            r3 = 3
            getSignedDigestsFor(r3, r1, r2, r0)
            java.util.Map<java.lang.Integer, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]>> r1 = r8.mSignatureSchemeDigestInfos
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r2 = r8.mSourceStampSignerConfig
            r4 = 2
            getSignedDigestsFor(r4, r1, r2, r0)
            java.util.Map<java.lang.Integer, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]>> r1 = r8.mSignatureSchemeDigestInfos
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r2 = r8.mSourceStampSignerConfig
            r5 = 1
            getSignedDigestsFor(r5, r1, r2, r0)
            com.android.apksig.internal.apk.stamp.V1SourceStampSigner$$ExternalSyntheticLambda0 r1 = new com.android.apksig.internal.apk.stamp.V1SourceStampSigner$$ExternalSyntheticLambda0
            r1.<init>()
            java.util.Comparator r1 = java.util.Comparator.comparing(r1)
            java.util.Collections.sort(r0, r1)
            com.android.apksig.internal.apk.stamp.V2SourceStampSigner$SourceStampBlock r1 = new com.android.apksig.internal.apk.stamp.V2SourceStampSigner$SourceStampBlock
            r2 = 0
            r1.<init>(r2)
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r2 = r8.mSourceStampSignerConfig     // Catch: java.security.cert.CertificateEncodingException -> L94
            java.util.List<java.security.cert.X509Certificate> r2 = r2.certificates     // Catch: java.security.cert.CertificateEncodingException -> L94
            r6 = 0
            java.lang.Object r2 = r2.get(r6)     // Catch: java.security.cert.CertificateEncodingException -> L94
            java.security.cert.X509Certificate r2 = (java.security.cert.X509Certificate) r2     // Catch: java.security.cert.CertificateEncodingException -> L94
            byte[] r2 = r2.getEncoded()     // Catch: java.security.cert.CertificateEncodingException -> L94
            r1.stampCertificate = r2     // Catch: java.security.cert.CertificateEncodingException -> L94
            r1.signedDigests = r0
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r2 = r8.mSourceStampSignerConfig
            com.android.apksig.SigningCertificateLineage r2 = r2.mSigningCertificateLineage
            java.util.Map r2 = r8.generateStampAttributes(r2)
            byte[] r2 = encodeStampAttributes(r2)
            r1.stampAttributes = r2
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SignerConfig r2 = r8.mSourceStampSignerConfig
            byte[] r7 = r1.stampAttributes
            java.util.List r2 = com.android.apksig.internal.apk.ApkSigningBlockUtils.generateSignaturesOverData(r2, r7)
            r1.signedStampAttributes = r2
            r2 = 4
            byte[][] r2 = new byte[r2]
            byte[] r7 = r1.stampCertificate
            r2[r6] = r7
            java.util.List<com.android.apksig.internal.util.Pair<java.lang.Integer, byte[]>> r6 = r1.signedDigests
            byte[] r6 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(r6)
            r2[r5] = r6
            byte[] r5 = r1.stampAttributes
            r2[r4] = r5
            java.util.List<com.android.apksig.internal.util.Pair<java.lang.Integer, byte[]>> r4 = r1.signedStampAttributes
            byte[] r4 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(r4)
            r2[r3] = r4
            byte[] r2 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedElements(r2)
            byte[] r3 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsLengthPrefixedElement(r2)
            r4 = 1845461005(0x6dff800d, float:9.884185E27)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            com.android.apksig.internal.util.Pair r3 = com.android.apksig.internal.util.Pair.of(r3, r4)
            return r3
        L94:
            r2 = move-exception
            java.security.SignatureException r3 = new java.security.SignatureException
            java.lang.String r4 = "Retrieving the encoded form of the stamp certificate failed"
            r3.<init>(r4, r2)
            throw r3
        L9d:
            java.security.SignatureException r0 = new java.security.SignatureException
            java.lang.String r1 = "No certificates configured for signer"
            r0.<init>(r1)
            throw r0
    }
}
