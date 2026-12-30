package com.android.apksig.internal.apk.v4;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public abstract class V4SchemeVerifier {
    private V4SchemeVerifier() {
            r0 = this;
            r0.<init>()
            return
    }

    private static com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo parseAndVerifySignatureBlock(com.android.apksig.internal.apk.v4.V4Signature.SigningInfo r16, byte[] r17) throws java.security.NoSuchAlgorithmException {
            r1 = r16
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo r0 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo
            r0.<init>()
            r2 = r0
            r3 = 0
            r2.index = r3
            int r4 = r1.signatureAlgorithmId
            byte[] r5 = r1.signature
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$Signature> r0 = r2.signatures
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$Signature r6 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$Signature
            r6.<init>(r4, r5)
            r0.add(r6)
            com.android.apksig.internal.apk.SignatureAlgorithm r6 = com.android.apksig.internal.apk.SignatureAlgorithm.findById(r4)
            if (r6 != 0) goto L2d
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V4_SIG_UNKNOWN_SIG_ALGORITHM
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r2.addError(r0, r3)
            return r2
        L2d:
            com.android.apksig.internal.util.Pair r0 = r6.getJcaSignatureAlgorithmAndParams()
            java.lang.Object r0 = r0.getFirst()
            r7 = r0
            java.lang.String r7 = (java.lang.String) r7
            com.android.apksig.internal.util.Pair r0 = r6.getJcaSignatureAlgorithmAndParams()
            java.lang.Object r0 = r0.getSecond()
            r8 = r0
            java.security.spec.AlgorithmParameterSpec r8 = (java.security.spec.AlgorithmParameterSpec) r8
            java.lang.String r9 = r6.getJcaKeyAlgorithm()
            byte[] r10 = r1.publicKey
            java.security.KeyFactory r0 = java.security.KeyFactory.getInstance(r9)     // Catch: java.lang.Exception -> L118
            java.security.spec.X509EncodedKeySpec r11 = new java.security.spec.X509EncodedKeySpec     // Catch: java.lang.Exception -> L118
            r11.<init>(r10)     // Catch: java.lang.Exception -> L118
            java.security.PublicKey r0 = r0.generatePublic(r11)     // Catch: java.lang.Exception -> L118
            r11 = r0
            java.security.Signature r0 = java.security.Signature.getInstance(r7)     // Catch: java.security.SignatureException -> L107 java.security.InvalidAlgorithmParameterException -> L109 java.security.InvalidKeyException -> L10b
            r0.initVerify(r11)     // Catch: java.security.SignatureException -> L107 java.security.InvalidAlgorithmParameterException -> L109 java.security.InvalidKeyException -> L10b
            if (r8 == 0) goto L66
            r0.setParameter(r8)     // Catch: java.security.SignatureException -> L107 java.security.InvalidAlgorithmParameterException -> L109 java.security.InvalidKeyException -> L10b
        L66:
            r12 = r17
            r0.update(r12)     // Catch: java.security.SignatureException -> L101 java.security.InvalidAlgorithmParameterException -> L103 java.security.InvalidKeyException -> L105
            boolean r13 = r0.verify(r5)     // Catch: java.security.SignatureException -> L101 java.security.InvalidAlgorithmParameterException -> L103 java.security.InvalidKeyException -> L105
            if (r13 != 0) goto L7b
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V4_SIG_DID_NOT_VERIFY     // Catch: java.security.SignatureException -> L101 java.security.InvalidAlgorithmParameterException -> L103 java.security.InvalidKeyException -> L105
            java.lang.Object[] r13 = new java.lang.Object[]{r6}     // Catch: java.security.SignatureException -> L101 java.security.InvalidAlgorithmParameterException -> L103 java.security.InvalidKeyException -> L105
            r2.addError(r3, r13)     // Catch: java.security.SignatureException -> L101 java.security.InvalidAlgorithmParameterException -> L103 java.security.InvalidKeyException -> L105
            return r2
        L7b:
            java.util.Map<com.android.apksig.internal.apk.SignatureAlgorithm, byte[]> r13 = r2.verifiedSignatures     // Catch: java.security.SignatureException -> L101 java.security.InvalidAlgorithmParameterException -> L103 java.security.InvalidKeyException -> L105
            r13.put(r6, r5)     // Catch: java.security.SignatureException -> L101 java.security.InvalidAlgorithmParameterException -> L103 java.security.InvalidKeyException -> L105
            byte[] r0 = r1.certificate
            if (r0 != 0) goto L8d
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V4_SIG_NO_CERTIFICATE
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r2.addError(r0, r3)
            return r2
        L8d:
            com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate r0 = new com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate     // Catch: java.security.cert.CertificateException -> Lf6
            byte[] r13 = r1.certificate     // Catch: java.security.cert.CertificateException -> Lf6
            java.security.cert.X509Certificate r13 = com.android.apksig.internal.util.X509CertificateUtils.generateCertificate(r13)     // Catch: java.security.cert.CertificateException -> Lf6
            byte[] r14 = r1.certificate     // Catch: java.security.cert.CertificateException -> Lf6
            r0.<init>(r13, r14)     // Catch: java.security.cert.CertificateException -> Lf6
            r13 = r0
            java.util.List<java.security.cert.X509Certificate> r0 = r2.certs
            r0.add(r13)
            java.security.PublicKey r0 = r13.getPublicKey()     // Catch: java.security.InvalidKeyException -> Lab
            byte[] r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodePublicKey(r0)     // Catch: java.security.InvalidKeyException -> Lab
            goto Ld0
        Lab:
            r0 = move-exception
            java.io.PrintStream r14 = java.lang.System.out
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.String r3 = "Caught an exception encoding the public key: "
            java.lang.StringBuilder r3 = r15.append(r3)
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            r14.println(r3)
            r0.printStackTrace()
            java.security.PublicKey r3 = r13.getPublicKey()
            byte[] r3 = r3.getEncoded()
            r0 = r3
        Ld0:
            boolean r3 = java.util.Arrays.equals(r10, r0)
            if (r3 != 0) goto Le8
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V4_SIG_PUBLIC_KEY_MISMATCH_BETWEEN_CERTIFICATE_AND_SIGNATURES_RECORD
            java.lang.String r14 = com.android.apksig.internal.apk.ApkSigningBlockUtils.toHex(r0)
            java.lang.String r15 = com.android.apksig.internal.apk.ApkSigningBlockUtils.toHex(r10)
            java.lang.Object[] r14 = new java.lang.Object[]{r14, r15}
            r2.addError(r3, r14)
            return r2
        Le8:
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest r3 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest
            byte[] r14 = r1.apkDigest
            r15 = 0
            r3.<init>(r15, r14)
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest> r14 = r2.contentDigests
            r14.add(r3)
            return r2
        Lf6:
            r0 = move-exception
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V4_SIG_MALFORMED_CERTIFICATE
            java.lang.Object[] r13 = new java.lang.Object[]{r0}
            r2.addError(r3, r13)
            return r2
        L101:
            r0 = move-exception
            goto L10e
        L103:
            r0 = move-exception
            goto L10e
        L105:
            r0 = move-exception
            goto L10e
        L107:
            r0 = move-exception
            goto L10c
        L109:
            r0 = move-exception
            goto L10c
        L10b:
            r0 = move-exception
        L10c:
            r12 = r17
        L10e:
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V4_SIG_VERIFY_EXCEPTION
            java.lang.Object[] r13 = new java.lang.Object[]{r6, r0}
            r2.addError(r3, r13)
            return r2
        L118:
            r0 = move-exception
            r12 = r17
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V4_SIG_MALFORMED_PUBLIC_KEY
            java.lang.Object[] r11 = new java.lang.Object[]{r0}
            r2.addError(r3, r11)
            return r2
    }

    public static com.android.apksig.internal.apk.ApkSigningBlockUtils.Result verify(com.android.apksig.util.DataSource r14, java.io.File r15) throws java.io.IOException, java.security.NoSuchAlgorithmException {
            java.io.FileInputStream r0 = new java.io.FileInputStream
            r0.<init>(r15)
            com.android.apksig.internal.apk.v4.V4Signature r1 = com.android.apksig.internal.apk.v4.V4Signature.readFrom(r0)     // Catch: java.lang.Throwable -> L9a
            byte[] r2 = com.android.apksig.internal.apk.v4.V4Signature.readBytes(r0)     // Catch: java.lang.Throwable -> L9a
            r0.close()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r0 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$Result
            r3 = 4
            r0.<init>(r3)
            if (r1 != 0) goto L24
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V4_SIG_NO_SIGNATURES
            java.lang.String r4 = "Signature file does not contain a v4 signature."
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            r0.addError(r3, r4)
            return r0
        L24:
            int r3 = r1.version
            r4 = 2
            if (r3 == r4) goto L3c
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V4_SIG_VERSION_NOT_CURRENT
            int r5 = r1.version
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r5, r4}
            r0.addWarning(r3, r4)
        L3c:
            byte[] r3 = r1.hashingInfo
            com.android.apksig.internal.apk.v4.V4Signature$HashingInfo r3 = com.android.apksig.internal.apk.v4.V4Signature.HashingInfo.fromByteArray(r3)
            byte[] r4 = r1.signingInfos
            com.android.apksig.internal.apk.v4.V4Signature$SigningInfos r4 = com.android.apksig.internal.apk.v4.V4Signature.SigningInfos.fromByteArray(r4)
            com.android.apksig.internal.apk.v4.V4Signature$SigningInfo r5 = r4.signingInfo
            long r6 = r14.size()
            byte[] r6 = com.android.apksig.internal.apk.v4.V4Signature.getSignedData(r6, r3, r5)
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo r7 = parseAndVerifySignatureBlock(r5, r6)
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r8 = r0.signers
            r8.add(r7)
            boolean r8 = r0.containsErrors()
            if (r8 == 0) goto L62
            return r0
        L62:
            com.android.apksig.internal.apk.v4.V4Signature$SigningInfoBlock[] r5 = r4.signingInfoBlocks
            int r6 = r5.length
            r8 = 0
        L66:
            if (r8 >= r6) goto L8b
            r9 = r5[r8]
            byte[] r10 = r9.signingInfo
            com.android.apksig.internal.apk.v4.V4Signature$SigningInfo r10 = com.android.apksig.internal.apk.v4.V4Signature.SigningInfo.fromByteArray(r10)
            long r11 = r14.size()
            byte[] r11 = com.android.apksig.internal.apk.v4.V4Signature.getSignedData(r11, r3, r10)
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r12 = r0.signers
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo r13 = parseAndVerifySignatureBlock(r10, r11)
            r12.add(r13)
            boolean r12 = r0.containsErrors()
            if (r12 == 0) goto L88
            return r0
        L88:
            int r8 = r8 + 1
            goto L66
        L8b:
            byte[] r5 = r3.rawRootHash
            verifyRootHashAndTree(r14, r7, r5, r2)
            boolean r5 = r0.containsErrors()
            if (r5 != 0) goto L99
            r5 = 1
            r0.verified = r5
        L99:
            return r0
        L9a:
            r1 = move-exception
            r0.close()     // Catch: java.lang.Throwable -> L9f
            goto La3
        L9f:
            r2 = move-exception
            r1.addSuppressed(r2)
        La3:
            throw r1
    }

    private static void verifyRootHashAndTree(com.android.apksig.util.DataSource r7, com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo r8, byte[] r9, byte[] r10) throws java.io.IOException, java.security.NoSuchAlgorithmException {
            com.android.apksig.internal.apk.ApkSigningBlockUtils$VerityTreeAndDigest r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.computeChunkVerityTreeAndDigest(r7)
            com.android.apksig.internal.apk.ContentDigestAlgorithm r1 = r0.contentDigestAlgorithm
            byte[] r2 = r0.rootHash
            byte[] r3 = r0.tree
            boolean r4 = java.util.Arrays.equals(r9, r2)
            if (r4 != 0) goto L23
            com.android.apksig.ApkVerifier$Issue r4 = com.android.apksig.ApkVerifier.Issue.V4_SIG_APK_ROOT_DID_NOT_VERIFY
            java.lang.String r5 = com.android.apksig.internal.apk.ApkSigningBlockUtils.toHex(r9)
            java.lang.String r6 = com.android.apksig.internal.apk.ApkSigningBlockUtils.toHex(r2)
            java.lang.Object[] r5 = new java.lang.Object[]{r1, r5, r6}
            r8.addError(r4, r5)
            return
        L23:
            if (r10 == 0) goto L3d
            boolean r4 = java.util.Arrays.equals(r10, r3)
            if (r4 != 0) goto L3d
            com.android.apksig.ApkVerifier$Issue r4 = com.android.apksig.ApkVerifier.Issue.V4_SIG_APK_TREE_DID_NOT_VERIFY
            java.lang.String r5 = com.android.apksig.internal.apk.ApkSigningBlockUtils.toHex(r9)
            java.lang.String r6 = com.android.apksig.internal.apk.ApkSigningBlockUtils.toHex(r2)
            java.lang.Object[] r5 = new java.lang.Object[]{r1, r5, r6}
            r8.addError(r4, r5)
            return
        L3d:
            java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> r4 = r8.verifiedContentDigests
            r4.put(r1, r2)
            return
    }
}
