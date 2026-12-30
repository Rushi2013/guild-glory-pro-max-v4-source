package com.android.apksig.internal.apk.stamp;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public abstract class V1SourceStampSigner {
    public static final int V1_SOURCE_STAMP_BLOCK_ID = 722016414;

    /* renamed from: com.android.apksig.internal.apk.stamp.V1SourceStampSigner$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static final class SourceStampBlock {
        public java.util.List<com.android.apksig.internal.util.Pair<java.lang.Integer, byte[]>> signedDigests;
        public byte[] stampCertificate;

        private SourceStampBlock() {
                r0 = this;
                r0.<init>()
                return
        }

        /* synthetic */ SourceStampBlock(com.android.apksig.internal.apk.stamp.V1SourceStampSigner.AnonymousClass1 r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    private V1SourceStampSigner() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.android.apksig.internal.util.Pair<byte[], java.lang.Integer> generateSourceStampBlock(com.android.apksig.internal.apk.ApkSigningBlockUtils.SignerConfig r6, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> r7) throws java.security.SignatureException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException {
            java.util.List<java.security.cert.X509Certificate> r0 = r6.certificates
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L98
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Set r1 = r7.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L15:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3d
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            com.android.apksig.internal.apk.ContentDigestAlgorithm r3 = (com.android.apksig.internal.apk.ContentDigestAlgorithm) r3
            int r3 = r3.getId()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r4 = r2.getValue()
            byte[] r4 = (byte[]) r4
            com.android.apksig.internal.util.Pair r3 = com.android.apksig.internal.util.Pair.of(r3, r4)
            r0.add(r3)
            goto L15
        L3d:
            com.android.apksig.internal.apk.stamp.V1SourceStampSigner$$ExternalSyntheticLambda0 r1 = new com.android.apksig.internal.apk.stamp.V1SourceStampSigner$$ExternalSyntheticLambda0
            r1.<init>()
            java.util.Comparator r1 = java.util.Comparator.comparing(r1)
            java.util.Collections.sort(r0, r1)
            com.android.apksig.internal.apk.stamp.V1SourceStampSigner$SourceStampBlock r1 = new com.android.apksig.internal.apk.stamp.V1SourceStampSigner$SourceStampBlock
            r2 = 0
            r1.<init>(r2)
            java.util.List<java.security.cert.X509Certificate> r2 = r6.certificates     // Catch: java.security.cert.CertificateEncodingException -> L8f
            r3 = 0
            java.lang.Object r2 = r2.get(r3)     // Catch: java.security.cert.CertificateEncodingException -> L8f
            java.security.cert.X509Certificate r2 = (java.security.cert.X509Certificate) r2     // Catch: java.security.cert.CertificateEncodingException -> L8f
            byte[] r2 = r2.getEncoded()     // Catch: java.security.cert.CertificateEncodingException -> L8f
            r1.stampCertificate = r2     // Catch: java.security.cert.CertificateEncodingException -> L8f
            byte[] r2 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(r0)
            java.util.List r4 = com.android.apksig.internal.apk.ApkSigningBlockUtils.generateSignaturesOverData(r6, r2)
            r1.signedDigests = r4
            r4 = 2
            byte[][] r4 = new byte[r4]
            byte[] r5 = r1.stampCertificate
            r4[r3] = r5
            java.util.List<com.android.apksig.internal.util.Pair<java.lang.Integer, byte[]>> r3 = r1.signedDigests
            byte[] r3 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(r3)
            r5 = 1
            r4[r5] = r3
            byte[] r3 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedElements(r4)
            byte[] r4 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsLengthPrefixedElement(r3)
            r5 = 722016414(0x2b09189e, float:4.870634E-13)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            com.android.apksig.internal.util.Pair r4 = com.android.apksig.internal.util.Pair.of(r4, r5)
            return r4
        L8f:
            r2 = move-exception
            java.security.SignatureException r3 = new java.security.SignatureException
            java.lang.String r4 = "Retrieving the encoded form of the stamp certificate failed"
            r3.<init>(r4, r2)
            throw r3
        L98:
            java.security.SignatureException r0 = new java.security.SignatureException
            java.lang.String r1 = "No certificates configured for signer"
            r0.<init>(r1)
            throw r0
    }
}
