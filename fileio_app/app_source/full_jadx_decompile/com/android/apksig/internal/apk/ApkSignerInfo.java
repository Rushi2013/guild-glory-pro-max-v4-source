package com.android.apksig.internal.apk;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class ApkSignerInfo {
    public java.util.List<java.security.cert.X509Certificate> certificateLineage;
    public java.util.List<java.security.cert.X509Certificate> certs;
    public int index;
    private final java.util.List<com.android.apksig.ApkVerificationIssue> mErrors;
    private final java.util.List<com.android.apksig.ApkVerificationIssue> mInfoMessages;
    private final java.util.List<com.android.apksig.ApkVerificationIssue> mWarnings;
    public long timestamp;

    public ApkSignerInfo() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.certs = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.certificateLineage = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mInfoMessages = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mWarnings = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mErrors = r0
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

    public void addInfoMessage(int r3, java.lang.Object... r4) {
            r2 = this;
            java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r2.mInfoMessages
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
            r1 = this;
            java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r1.mErrors
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
    }

    public boolean containsInfoMessages() {
            r1 = this;
            java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r1.mInfoMessages
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
    }

    public boolean containsWarnings() {
            r1 = this;
            java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r1.mWarnings
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
    }

    public java.util.List<? extends com.android.apksig.ApkVerificationIssue> getErrors() {
            r1 = this;
            java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r1.mErrors
            return r0
    }

    public java.util.List<? extends com.android.apksig.ApkVerificationIssue> getInfoMessages() {
            r1 = this;
            java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r1.mInfoMessages
            return r0
    }

    public java.util.List<? extends com.android.apksig.ApkVerificationIssue> getWarnings() {
            r1 = this;
            java.util.List<com.android.apksig.ApkVerificationIssue> r0 = r1.mWarnings
            return r0
    }
}
