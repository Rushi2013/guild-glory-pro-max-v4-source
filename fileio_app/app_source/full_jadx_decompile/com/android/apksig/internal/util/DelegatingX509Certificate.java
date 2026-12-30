package com.android.apksig.internal.util;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class DelegatingX509Certificate extends java.security.cert.X509Certificate {
    private static final long serialVersionUID = 1;
    private final java.security.cert.X509Certificate mDelegate;

    public DelegatingX509Certificate(java.security.cert.X509Certificate r1) {
            r0 = this;
            r0.<init>()
            r0.mDelegate = r1
            return
    }

    @Override // java.security.cert.X509Certificate
    public void checkValidity() throws java.security.cert.CertificateExpiredException, java.security.cert.CertificateNotYetValidException {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            r0.checkValidity()
            return
    }

    @Override // java.security.cert.X509Certificate
    public void checkValidity(java.util.Date r2) throws java.security.cert.CertificateExpiredException, java.security.cert.CertificateNotYetValidException {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            r0.checkValidity(r2)
            return
    }

    @Override // java.security.cert.X509Certificate
    public int getBasicConstraints() {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            int r0 = r0.getBasicConstraints()
            return r0
    }

    @Override // java.security.cert.X509Extension
    public java.util.Set<java.lang.String> getCriticalExtensionOIDs() {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            java.util.Set r0 = r0.getCriticalExtensionOIDs()
            return r0
    }

    @Override // java.security.cert.Certificate
    public byte[] getEncoded() throws java.security.cert.CertificateEncodingException {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            byte[] r0 = r0.getEncoded()
            return r0
    }

    @Override // java.security.cert.X509Certificate
    public java.util.List<java.lang.String> getExtendedKeyUsage() throws java.security.cert.CertificateParsingException {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            java.util.List r0 = r0.getExtendedKeyUsage()
            return r0
    }

    @Override // java.security.cert.X509Extension
    public byte[] getExtensionValue(java.lang.String r2) {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            byte[] r0 = r0.getExtensionValue(r2)
            return r0
    }

    @Override // java.security.cert.X509Certificate
    public java.util.Collection<java.util.List<?>> getIssuerAlternativeNames() throws java.security.cert.CertificateParsingException {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            java.util.Collection r0 = r0.getIssuerAlternativeNames()
            return r0
    }

    @Override // java.security.cert.X509Certificate
    public java.security.Principal getIssuerDN() {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            java.security.Principal r0 = r0.getIssuerDN()
            return r0
    }

    @Override // java.security.cert.X509Certificate
    public boolean[] getIssuerUniqueID() {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            boolean[] r0 = r0.getIssuerUniqueID()
            return r0
    }

    @Override // java.security.cert.X509Certificate
    public javax.security.auth.x500.X500Principal getIssuerX500Principal() {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            javax.security.auth.x500.X500Principal r0 = r0.getIssuerX500Principal()
            return r0
    }

    @Override // java.security.cert.X509Certificate
    public boolean[] getKeyUsage() {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            boolean[] r0 = r0.getKeyUsage()
            return r0
    }

    @Override // java.security.cert.X509Extension
    public java.util.Set<java.lang.String> getNonCriticalExtensionOIDs() {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            java.util.Set r0 = r0.getNonCriticalExtensionOIDs()
            return r0
    }

    @Override // java.security.cert.X509Certificate
    public java.util.Date getNotAfter() {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            java.util.Date r0 = r0.getNotAfter()
            return r0
    }

    @Override // java.security.cert.X509Certificate
    public java.util.Date getNotBefore() {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            java.util.Date r0 = r0.getNotBefore()
            return r0
    }

    @Override // java.security.cert.Certificate
    public java.security.PublicKey getPublicKey() {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            java.security.PublicKey r0 = r0.getPublicKey()
            return r0
    }

    @Override // java.security.cert.X509Certificate
    public java.math.BigInteger getSerialNumber() {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            java.math.BigInteger r0 = r0.getSerialNumber()
            return r0
    }

    @Override // java.security.cert.X509Certificate
    public java.lang.String getSigAlgName() {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            java.lang.String r0 = r0.getSigAlgName()
            return r0
    }

    @Override // java.security.cert.X509Certificate
    public java.lang.String getSigAlgOID() {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            java.lang.String r0 = r0.getSigAlgOID()
            return r0
    }

    @Override // java.security.cert.X509Certificate
    public byte[] getSigAlgParams() {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            byte[] r0 = r0.getSigAlgParams()
            return r0
    }

    @Override // java.security.cert.X509Certificate
    public byte[] getSignature() {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            byte[] r0 = r0.getSignature()
            return r0
    }

    @Override // java.security.cert.X509Certificate
    public java.util.Collection<java.util.List<?>> getSubjectAlternativeNames() throws java.security.cert.CertificateParsingException {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            java.util.Collection r0 = r0.getSubjectAlternativeNames()
            return r0
    }

    @Override // java.security.cert.X509Certificate
    public java.security.Principal getSubjectDN() {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            java.security.Principal r0 = r0.getSubjectDN()
            return r0
    }

    @Override // java.security.cert.X509Certificate
    public boolean[] getSubjectUniqueID() {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            boolean[] r0 = r0.getSubjectUniqueID()
            return r0
    }

    @Override // java.security.cert.X509Certificate
    public javax.security.auth.x500.X500Principal getSubjectX500Principal() {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            javax.security.auth.x500.X500Principal r0 = r0.getSubjectX500Principal()
            return r0
    }

    @Override // java.security.cert.X509Certificate
    public byte[] getTBSCertificate() throws java.security.cert.CertificateEncodingException {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            byte[] r0 = r0.getTBSCertificate()
            return r0
    }

    @Override // java.security.cert.X509Certificate
    public int getVersion() {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            int r0 = r0.getVersion()
            return r0
    }

    @Override // java.security.cert.X509Extension
    public boolean hasUnsupportedCriticalExtension() {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            boolean r0 = r0.hasUnsupportedCriticalExtension()
            return r0
    }

    @Override // java.security.cert.Certificate
    public java.lang.String toString() {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // java.security.cert.Certificate
    public void verify(java.security.PublicKey r2) throws java.security.cert.CertificateException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.NoSuchProviderException, java.security.SignatureException {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            r0.verify(r2)
            return
    }

    @Override // java.security.cert.Certificate
    public void verify(java.security.PublicKey r2, java.lang.String r3) throws java.security.cert.CertificateException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.NoSuchProviderException, java.security.SignatureException {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            r0.verify(r2, r3)
            return
    }

    @Override // java.security.cert.X509Certificate, java.security.cert.Certificate
    public void verify(java.security.PublicKey r2, java.security.Provider r3) throws java.security.cert.CertificateException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.SignatureException {
            r1 = this;
            java.security.cert.X509Certificate r0 = r1.mDelegate
            r0.verify(r2, r3)
            return
    }
}
