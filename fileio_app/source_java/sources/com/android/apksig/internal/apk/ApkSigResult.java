package com.android.apksig.internal.apk;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class ApkSigResult {
    private final java.util.List<com.android.apksig.ApkVerificationIssue> mErrors;
    public final java.util.List<com.android.apksig.internal.apk.ApkSignerInfo> mSigners;
    private final java.util.List<com.android.apksig.ApkVerificationIssue> mWarnings;
    public final int signatureSchemeVersion;
    public boolean verified;

    public ApkSigResult(int r2) {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mSigners = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mWarnings = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mErrors = r0
            r1.signatureSchemeVersion = r2
            return
    }

    public void addError(int r3, java.lang.Object... r4) {
            r2 = this;
            java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r2.mErrors
            com.android.apksig.ApkVerificationIssue r1 = new com.android.apksig.ApkVerificationIssue
            r1.<init>(r3, r4)
            r0.add(r1)
            return
    }

    public void addWarning(int r3, java.lang.Object... r4) {
            r2 = this;
            java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r2.mWarnings
            com.android.apksig.ApkVerificationIssue r1 = new com.android.apksig.ApkVerificationIssue
            r1.<init>(r3, r4)
            r0.add(r1)
            return
    }

    public boolean containsErrors() {
            r4 = this;
            java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r4.mErrors
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 != 0) goto La
            return r1
        La:
            java.util.List<com.android.apksig.internal.apk.ApkSignerInfo> r0 = r4.mSigners
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L2c
            java.util.List<com.android.apksig.internal.apk.ApkSignerInfo> r0 = r4.mSigners
            java.util.Iterator r0 = r0.iterator()
        L18:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2c
            java.lang.Object r2 = r0.next()
            com.android.apksig.internal.apk.ApkSignerInfo r2 = (com.android.apksig.internal.apk.ApkSignerInfo) r2
            boolean r3 = r2.containsErrors()
            if (r3 == 0) goto L2b
            return r1
        L2b:
            goto L18
        L2c:
            r0 = 0
            return r0
    }

    public boolean containsWarnings() {
            r4 = this;
            java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r4.mWarnings
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 != 0) goto La
            return r1
        La:
            java.util.List<com.android.apksig.internal.apk.ApkSignerInfo> r0 = r4.mSigners
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L2c
            java.util.List<com.android.apksig.internal.apk.ApkSignerInfo> r0 = r4.mSigners
            java.util.Iterator r0 = r0.iterator()
        L18:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2c
            java.lang.Object r2 = r0.next()
            com.android.apksig.internal.apk.ApkSignerInfo r2 = (com.android.apksig.internal.apk.ApkSignerInfo) r2
            boolean r3 = r2.containsWarnings()
            if (r3 == 0) goto L2b
            return r1
        L2b:
            goto L18
        L2c:
            r0 = 0
            return r0
    }

    public java.util.List<? extends com.android.apksig.ApkVerificationIssue> getErrors() {
            r1 = this;
            java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r1.mErrors
            return r0
    }

    public java.util.List<? extends com.android.apksig.ApkVerificationIssue> getWarnings() {
            r1 = this;
            java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r1.mWarnings
            return r0
    }
}
