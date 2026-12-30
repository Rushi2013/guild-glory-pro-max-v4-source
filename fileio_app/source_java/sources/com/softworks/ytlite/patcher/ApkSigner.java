package com.softworks.ytlite.patcher;
/* compiled from: ApkSigner.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0012\u001a\u00020\u0013J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/softworks/ytlite/patcher/ApkSigner;", "", "()V", "CERT_DER_B64", "", "KEY_DER_B64", "TAG", "cert", "Ljava/security/cert/X509Certificate;", "getCert", "()Ljava/security/cert/X509Certificate;", "cert$delegate", "Lkotlin/Lazy;", "privateKey", "Ljava/security/PrivateKey;", "getPrivateKey", "()Ljava/security/PrivateKey;", "privateKey$delegate", "certDigestSha256", "", "sign", "", "context", "Landroid/content/Context;", "unsignedApk", "Ljava/io/File;", "signedApk", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes4.dex */
public final class ApkSigner {
    private static final java.lang.String CERT_DER_B64 = null;
    public static final com.softworks.ytlite.patcher.ApkSigner INSTANCE = null;
    private static final java.lang.String KEY_DER_B64 = null;
    private static final java.lang.String TAG = null;
    private static final kotlin.Lazy cert$delegate = null;
    private static final kotlin.Lazy privateKey$delegate = null;

    static {
            r0 = 9
            byte[] r0 = new byte[r0]
            r0 = {x0054: FILL_ARRAY_DATA  , data: [-69, -16, -27, -55, 93, 29, 53, 56, -112} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x005e: FILL_ARRAY_DATA  , data: [-30, -124, -75, -88, 41, 126, 93, 93} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.patcher.ApkSigner.TAG = r0
            r0 = 1628(0x65c, float:2.281E-42)
            byte[] r0 = new byte[r0]
            r0 = {x0066: FILL_ARRAY_DATA  , data: [95, 48, -57, -93, 104, 38, -40, 18, 83, 61, -49, -88, 92, 54, -6, 33, 122, 18, -25, -95, 39, 38, -95, 18, 83, 40, -53, -96, 95, 16, -62, 19, 80, 50, -27, -111, 121, 54, -62, 60, 83, 30, -53, -89, 95, 62, -40, 18, 83, 40, -54, -81, 84, 22, -2, 57, 119, 54, -52, -85, 75, 99, -89, 62, 71, 26, -9, -86, 84, 41, -12, 63, 96, 26, -21, -123, 76, 53, -4, 42, 70, 8, -91, -46, 81, 35, -10, 104, 65, 1, -55, -65, 84, 60, -16, 59, 116, 11, -19, -33, 70, 103, -13, 123, 57, 46, -59, -75, 106, 99, -94, 63, 120, 51, -69, -78, 74, 54, -36, 35, 90, 58, -65, -118, 90, 61, -4, 62, 83, 45, -6, -127, 100, 6, -40, 24, 85, 78, -30, -118, 91, 38, -6, 63, 94, 73, -26, -86, 41, 103, -59, 34, 67, 11, -62, -46, 77, 7, -95, 24, 107, 20, -25, -87, 92, 0, -27, 21, 112, 79, -58, -128, 74, 59, -2, 20, 118, 10, -5, -96, 88, 31, -8, 123, 65, 51, -2, -114, 119, 96, -5, 41, 39, 86, -5, -81, 110, 62, -30, 40, 107, 18, -33, -42, 85, 56, -32, 104, 118, 75, -42, -41, 91, 9, -61, 25, 64, 31, -36, -94, 87, 50, -16, 27, 123, 10, -51, -125, 49, 61, -3, 19, 38, 55, -5, -108, 105, 31, -32, 8, 116, 65, -7, -66, 116, 32, -57, 1, 39, 78, -44, -110, 102, 22, -21, 50, 103, 47, -34, -128, 88, 29, -1, 9, 116, 15, -41, -125, 42, 30, -58, 1, 57, 28, -66, -114, 38, 103, -70, 25, 84, 64, -59, -76, 104, 34, -5, 62, 36, 27, -20, -76, 109, 59, -40, 24, 67, 74, -62, -96, 115, 104, -66, 50, 94, 55, -12, -111, 115, 19, -9, 30, 84, 74, -32, -48, 39, 126, -32, 0, 68, 15, -37, -125, 39, 126, -64, 63, 98, 26, -55, -55, 121, 21, -30, 10, 84, 13, -65, -42, 103, 53, -34, 40, 102, 48, -72, -97, 104, 56, -23, 31, 99, 62, -32, -112, 83, 2, -2, 0, 91, 18, -57, -79, 102, 31, -93, 41, 67, 3, -37, -114, 106, 22, -13, 21, 100, 20, -67, -68, 92, 58, -39, 102, 66, 9, -30, -100, 47, 19, -38, 2, 83, 30, -61, -92, 95, 16, -44, 19, 117, 30, -53, -89, 85, 104, -10, 98, 74, 56, -28, -119, 38, 56, -70, 1, 33, 43, -12, -92, 72, 98, -16, 54, 36, 3, -20, -109, 106, 26, -45, 59, 103, 27, -49, -97, 80, 24, -59, 17, 127, 32, -12, -93, 122, 1, -57, 35, 98, 41, -1, -76, 120, 122, -33, 97, 116, 40, -34, -47, 95, 5, -36, 62, 38, 78, -4, -97, 125, 20, -33, 97, 35, 49, -62, -100, 103, 36, -46, 57, 36, 44, -49, -87, 47, 39, -95, 24, 70, 35, -56, -65, 79, 39, -6, 40, 126, 72, -27, -85, 73, 25, -92, 31, 66, 24, -91, -118, 41, 96, -7, 103, 80, 29, -4, -115, 112, 34, -48, 57, 91, 52, -62, -120, 100, 59, -8, 54, 38, 12, -36, -113, 70, 99, -26, 49, 97, 73, -12, -83, 124, 5, -56, 31, 96, 47, -95, -51, 108, 8, -9, 98, 126, 63, -28, -89, 85, 58, -41, 7, 120, 46, -37, -95, 109, 126, -40, 99, 37, 58, -56, -74, 93, 60, -3, 98, 42, 86, -21, -89, 91, 35, -29, 23, 94, 40, -21, -33, 80, 99, -13, 5, 91, 72, -23, -79, 121, 27, -66, 5, 102, 55, -35, -94, 83, 23, -40, 52, 97, 74, -60, -97, 87, 16, -11, 6, 99, 18, -5, -48, 49, 99, -48, 2, 94, 44, -44, -82, 49, 102, -29, 34, 71, 11, -22, -96, 111, 55, -31, 6, 69, 78, -37, -46, 77, 31, -26, 53, 106, 0, -4, -100, 106, 63, -4, 9, 69, 46, -24, -44, 118, 122, -91, 123, 96, 30, -53, -51, 81, 32, -60, 123, 39, 24, -64, -100, 119, 2, -11, 97, 124, 46, -42, -55, 71, 8, -57, 127, 103, 13, -55, -124, 43, 98, -8, 51, 124, 27, -2, -43, 46, 21, -53, 52, 117, 8, -2, -34, 118, 57, -93, 39, 93, 45, -30, -48, 46, 7, -31, 33, 100, 15, -53, -48, 104, 4, -41, 38, 120, 29, -69, -117, 100, 30, -58, 7, 99, 15, -52, -45, 119, 59, -41, 32, 43, 40, -59, -92, 121, 0, -43, 123, 86, 62, -9, -100, 124, 56, -9, 5, 36, 48, -17, -76, 121, 39, -63, 105, 100, 17, -21, -46, 110, 11, -11, 57, 66, 46, -29, -116, 92, 31, -26, 62, 125, 50, -4, -93, 46, 53, -62, 62, 91, 0, -36, -117, 42, 26, -29, 35, 123, 17, -23, -77, 122, 6, -34, 39, 115, 24, -28, -68, 44, 4, -94, 0, 70, 77, -1, -98, 46, 6, -29, 28, 107, 14, -24, -109, 91, 0, -8, 61, 87, 63, -6, -116, 90, 55, -21, 59, 38, 40, -7, -93, 124, 11, -44, 35, 57, 61, -44, -126, 117, 41, -8, 54, 119, 46, -55, -118, 78, 43, -45, 103, 92, 59, -32, -112, 100, 29, -48, 33, 117, 19, -69, -117, 87, 51, -63, 60, 91, 11, -69, -46, 75, 21, -13, 51, 92, 28, -53, -33, 118, 100, -39, 59, 116, 49, -49, -125, 45, 9, -28, 61, 80, 44, -40, -107, 114, 52, -3, 60, 112, 40, -44, -47, 75, 3, -42, 34, 90, 14, -59, -92, 121, 0, -43, 26, 96, 31, -10, -73, 118, 20, -44, 4, 96, 8, -33, -44, 122, 19, -91, 55, 119, 8, -74, -113, 110, 25, -46, 23, 75, 62, -49, -51, 121, 32, -53, 52, 32, 62, -37, -108, 39, 31, -45, 24, 94, 48, -62, -107, 123, 34, -34, 27, 120, 11, -74, -79, 104, 60, -46, 29, 85, 41, -62, -127, 38, 63, -66, 26, 74, 48, -70, -34, 123, 31, -63, 22, 123, 33, -17, -118, 41, 97, -91, 5, 122, 22, -51, -95, 78, 63, -60, 97, 66, 63, -60, -82, 113, 102, -36, 55, 106, 16, -65, -124, 89, 43, -38, 127, 127, 17, -5, -81, 84, 104, -32, 51, 43, 45, -40, -85, 91, 54, -30, 17, 121, 27, -39, -89, 112, 43, -39, 53, 89, 30, -55, -82, 40, 25, -48, 3, 115, 72, -67, -125, 86, 60, -43, 24, 126, 48, -58, -48, 106, 9, -30, 40, 32, 61, -68, -113, 82, 62, -25, 39, 71, 43, -5, -46, 42, 3, -30, 104, 70, 14, -59, -92, 121, 0, -46, 29, 101, 50, -29, -92, 93, 18, -5, 105, 72, 14, -74, -66, 117, 103, -23, 24, 81, 77, -28, -107, 49, 32, -39, 0, 80, 16, -64, -51, 39, 25, -61, 52, 115, 60, -54, -42, 43, 40, -62, 55, 96, 33, -55, -55, 110, 55, -92, 30, 89, 74, -68, -82, 40, 21, -2, 56, 64, 32, -27, -88, 115, 51, -94, 63, 116, 61, -64, -118, 108, 11, -14, 42, 37, 31, -3, -119, 102, 5, -30, 103, 118, 9, -25, -86, 73, 39, -16, 55, 117, 50, -19, -33, 47, 28, -89, 100, 71, 35, -37, -126, 68, 40, -48, 54, 65, 14, -4, -42, 115, 1, -25, 36, 72, 10, -60, -112, 49, 105, -40, 57, 36, 0, -60, -78, 76, 100, -21, 101, 57, 53, -34, -48, 103, 28, -53, 104, 74, 73, -39, -45, 43, 99, -43, 24, 112, 52, -60, -68, 39, 98, -45, 25, 74, 46, -22, -82, 125, 16, -88, 36, 36, 62, -24, -85, 41, 36, -70, 2, 84, 40, -59, -92, 121, 0, -46, 33, 104, 45, -42, -96, 104, 36, -26, 49, 70, 16, -2, -44, 116, 101, -29, 17, 93, 40, -17, -55, 46, 0, -40, 8, 69, 82, -58, -95, 108, 38, -41, 5, 97, 0, -59, -116, 105, 63, -13, 37, 83, 58, -65, -41, 80, 96, -14, 26, 96, 23, -54, -45, 79, 38, -26, 58, 93, 19, -58, -128, 49, 33, -66, 63, 127, 30, -56, -89, 92, 100, -7, 49, 71, 63, -8, -97, 114, 56, -63, 28, 71, 60, -32, -113, 43, 96, -23, 123, 68, 49, -62, -125, 118, 40, -94, 102, 71, 53, -7, -97, 100, 99, -30, 17, 64, 86, -35, -74, 83, 18, -3, 123, 81, 21, -53, -100, 39, 62, -9, 63, 32, 49, -70, -126, 103, 43, -60, 18, 121, 43, -63, -111, 47, 7, -38, 35, 35, 10, -74, -110, 121, 0, -89, 99, 126, 86, -19, -119, 111, 102, -48, 21, 57, 78, -12, -125, 38, 24, -29, 22, 75, 41, -5, -65, 124, 31, -62, 4, 87, 14, -59, -92, 121, 0, -46, 35, 90, 27, -28, -48, 89, 51, -28, 101, 67, 12, -33, -98, 127, 26, -63, 0, 117, 0, -64, -46, 118, 126, -59, 2, 66, 76, -74, -116, 46, 2, -96, 55, 117, 52, -5, -97, 90, 100, -6, 10, 84, 23, -34, -74, 46, 11, -59, 2, 101, 33, -21, -51, 122, 28, -28, 9, 124, 74, -8, -98, 121, 55, -70, 40, 115, 59, -63, -51, 91, 40, -48, 24, 87, 82, -12, -95, 89, 21, -44, 63, 123, 13, -57, -96, 49, 60, -4, 50, 88, 53, -7, -55, 112, 16, -45, 39, 86, 20, -52, -96, 91, 104, -42, 127, 75, 60, -8, -98, 39, 58, -55, 105, 120, 14, -72, -115, 44, 20, -59, 23, 115, 59, -42, -65, 47, 103, -31, 26, 101, 33, -55, -51, 100, 26, -35, 1, 71, 63, -63, -87, 43, 98, -62, 60, 80, 48, -21, -33, 118, 37, -88, 41, 93, 49, -27, -73, 95, 5, -38, 38, 104, 19, -53, -107, 86, 11, -32, 57, 125, 30, -77, -37} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x0398: FILL_ARRAY_DATA  , data: [18, 121, -114, -26, 30, 81, -111, 80} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.patcher.ApkSigner.KEY_DER_B64 = r0
            r0 = 980(0x3d4, float:1.373E-42)
            byte[] r0 = new byte[r0]
            r0 = {x03a0: FILL_ARRAY_DATA  , data: [-46, -87, 89, -34, 59, 33, 29, -18, -34, -125, 95, -6, 72, 44, 23, -17, -34, -121, 89, -41, 109, 41, 18, -63, -24, -75, 91, -1, 81, 116, 31, -26, -46, -95, 32, -38, 74, 8, 47, -22, -52, -87, 114, -82, 77, 10, 27, -17, -36, -105, 69, -36, 68, 24, 41, -43, -38, -92, 81, -46, 75, 60, 16, -5, -35, -95, 127, -48, 75, 106, 50, -8, -42, -91, 104, -19, 109, 28, 11, -43, -40, -92, 81, -54, 75, 60, 16, -5, -35, -95, 93, -48, 77, 106, 50, -8, -42, -91, 104, -19, 109, 28, 11, -54, -54, -115, 70, -18, 83, 12, 24, -41, -59, -76, 81, -6, 79, 44, 110, -44, -47, -118, 81, -27, 68, 31, 27, -38, -46, -92, 81, -22, 68, 31, 28, -52, -40, -95, 40, -28, 68, 31, 11, -97, -46, -92, 85, -22, 68, 15, 31, -38, -46, -92, 81, -22, 68, 29, 49, -38, -45, -92, 85, -52, 68, 26, 106, -22, -34, -47, 69, -40, 74, 60, 41, -27, -56, -74, 65, -6, 93, 28, 50, -99, -59, -76, 85, -60, 68, 25, 7, -22, -34, -47, 69, -40, 72, 44, 41, -3, -56, -74, 65, -6, 93, 28, 50, -99, -59, -77, 82, -50, 83, 12, 38, -63, -58, -72, 94, -15, 68, 18, 23, -17, -42, -118, 81, -45, 75, 60, 53, -36, -9, -117, 121, -38, 48, 44, 110, -17, -34, -79, 85, -37, 72, 26, 17, -18, -34, -79, 40, -36, 68, 18, 23, -17, -36, -121, 91, -34, 72, 10, 27, -20, -26, -93, 66, -20, 64, 53, 52, -54, -53, -90, 94, -24, 121, 106, 22, -32, -10, -103, 115, -59, 120, 16, 109, -27, -15, -91, 72, -57, 122, 107, 104, -37, -22, -92, 97, -87, 89, 30, 45, -1, -14, -93, 74, -16, 121, 19, 104, -98, -49, -74, 59, -16, 38, 45, 50, -60, -12, -110, 116, -23, 63, 18, 39, -56, -54, -48, 36, -39, 69, 25, 41, -39, -59, -79, 37, -57, 121, 44, 27, -102, -58, -83, 33, -12, 75, 35, 43, -104, -59, -78, 93, -41, 66, 24, 103, -28, -52, -53, 59, -10, 63, 107, 21, -44, -76, -91, 124, -7, 75, 99, 46, -62, -11, -121, 69, -47, 91, 28, 117, -59, -84, -48, 36, -85, 72, 104, 60, -31, -9, -78, 68, -60, 127, 48, 55, -52, -58, -71, 100, -60, 49, 46, 56, -102, -10, -85, 113, -47, 68, 56, 46, -24, -47, -93, 127, -20, 127, 19, 58, -63, -90, -78, 86, -83, 90, 30, 6, -99, -50, -103, 88, -38, 96, 52, 44, -20, -15, -106, 37, -57, 88, 46, 26, -49, -18, -40, 84, -4, 101, 104, 113, -32, -39, -44, 38, -15, 92, 20, 59, -97, -3, -125, 66, -18, 59, 108, 50, -7, -84, -104, 67, -88, 59, 19, 105, -97, -41, -107, 84, -15, 98, 11, 48, -39, -42, -122, 95, -21, 96, 25, 56, -2, -12, -126, 39, -44, 60, 112, 51, -97, -81, -126, 89, -28, 75, 107, 16, -44, -25, -70, 102, -5, 59, 34, 36, -50, -89, -86, 119, -59, 115, 9, 58, -104, -76, -106, 118, -85, 99, 106, 60, -100, -41, -106, 118, -83, 66, 16, 6, -17, -23, -44, 81, -86, 78, 9, 60, -55, -5, -83, 126, -55, 122, 57, 13, -30, -20, -110, 36, -18, 93, 42, 54, -35, -88, -102, 85, -20, 77, 34, 20, -18, -39, -109, 68, -7, 122, 48, 19, -100, -42, -126, 66, -16, 113, 23, 107, -39, -83, -79, 74, -33, 34, 49, 104, -9, -4, -39, 65, -50, 98, 10, 23, -23, -34, -79, 81, -33, 68, 26, 110, -22, -36, -77, 97, -38, 90, 18, 60, -98, -37, -79, 85, -33, 74, 44, 11, -20, -34, -44, 89, -33, 72, 10, 29, -30, -11, -74, 99, -46, 94, 99, 108, -98, -87, -76, 87, -5, 96, 2, 13, -2, -21, -73, 94, -74, 103, 22, 42, -108, -38, -109, 90, -84, 102, 18, 39, -52, -19, -115, 67, -60, 57, 3, 22, -53, -53, -106, 102, -28, 83, 61, 22, -37, -59, -118, 71, -40, 80, 19, 43, -49, -6, -43, 35, -85, 72, 109, 23, -18, -88, -102, 34, -37, 83, 25, 55, -9, -54, -73, 106, -44, 95, 99, 18, -59, -88, -104, 59, -42, 56, 17, 40, -22, -49, -80, 97, -6, 100, 29, 61, -33, -12, -120, 88, -14, 80, 8, 15, -104, -23, -108, 32, -10, 49, 116, 106, -28, -76, -72, 40, -44, 94, 34, 106, -3, -59, -103, 94, -19, 38, 56, 36, -20, -5, -91, 74, -86, 109, 111, 11, -8, -2, -78, 74, -56, 77, 63, 31, -1, -18, -122, 34, -9, 60, 2, 45, -97, -8, -84, 34, -59, 122, 45, 10, -36, -27, -127, 116, -44, 95, 53, 13, -2, -76, -111, 83, -59, 94, 1, 59, -62, -6, -46, 124, -22, 113, 45, 106, -2, -80, -111, 81, -40, 107, 18, 29, -8, -34, -117, 84, -25, 126, 19, 42, -18, -38, -91, 73, -88, 120, 48, 8, -26, -6, -118, 90, -45, 57, 19, 53, -25, -10, -108, 121, -43, 64, 44, 52, -39, -20, -79, 97, -36, 110, 56, 106, -18, -6, -93, 127, -46, 64, 31, 8, -62, -90, -82, 86, -24, 64, 106, 60, -18, -86, -112, 95, -57, 91, 49, 31, -99, -49, -123, 92, -22, 38, 10, 18, -107, -10, -111, 63, -44, 96, 8, 61, -126, -17, -105, 91, -8, 59, 106, 61, -33, -44, -114, 97, -15, 83, 18, 16, -61, -87, -110, 98, -82, 63, 34, 41, -53, -43, -80, 67, -19, 74, 108, 51, -107, -9, -80, 118, -12, 81, 41, 7, -53, -57, -104, 122, -41, 60, 110, 21, -57, -16, -75, 119, -60, 58, 1, 41, -54, -57, -71, 39, -23, 110, 47, 17, -49, -12, -83, 33, -34} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x058e: FILL_ARRAY_DATA  , data: [-97, -32, 16, -99, 9, 91, 94, -83} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.patcher.ApkSigner.CERT_DER_B64 = r0
            com.softworks.ytlite.patcher.ApkSigner r0 = new com.softworks.ytlite.patcher.ApkSigner
            r0.<init>()
            com.softworks.ytlite.patcher.ApkSigner.INSTANCE = r0
            com.softworks.ytlite.patcher.ApkSigner$privateKey$2 r0 = com.softworks.ytlite.patcher.ApkSigner$privateKey$2.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            kotlin.Lazy r0 = kotlin.LazyKt.lazy(r0)
            com.softworks.ytlite.patcher.ApkSigner.privateKey$delegate = r0
            com.softworks.ytlite.patcher.ApkSigner$cert$2 r0 = com.softworks.ytlite.patcher.ApkSigner$cert$2.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            kotlin.Lazy r0 = kotlin.LazyKt.lazy(r0)
            com.softworks.ytlite.patcher.ApkSigner.cert$delegate = r0
            return
    }

    private ApkSigner() {
            r0 = this;
            r0.<init>()
            return
    }

    private final java.security.cert.X509Certificate getCert() {
            r1 = this;
            kotlin.Lazy r0 = com.softworks.ytlite.patcher.ApkSigner.cert$delegate
            java.lang.Object r0 = r0.getValue()
            java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0
            return r0
    }

    private final java.security.PrivateKey getPrivateKey() {
            r3 = this;
            kotlin.Lazy r0 = com.softworks.ytlite.patcher.ApkSigner.privateKey$delegate
            java.lang.Object r0 = r0.getValue()
            r1 = 13
            byte[] r1 = new byte[r1]
            r1 = {x001e: FILL_ARRAY_DATA  , data: [-23, 3, -81, 103, 31, 86, -60, 7, -90, 72, -11, 31, 87} // fill-array
            r2 = 8
            byte[] r2 = new byte[r2]
            r2 = {x002a: FILL_ARRAY_DATA  , data: [-114, 102, -37, 49, 126, 58, -79, 98} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.security.PrivateKey r0 = (java.security.PrivateKey) r0
            return r0
    }

    public final byte[] certDigestSha256() {
            r3 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x0036: FILL_ARRAY_DATA  , data: [28, 58, 94, 113, -1, -122, -22} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x003e: FILL_ARRAY_DATA  , data: [79, 114, 31, 92, -51, -77, -36, -54} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)
            java.security.cert.X509Certificate r2 = r3.getCert()
            byte[] r2 = r2.getEncoded()
            byte[] r0 = r0.digest(r2)
            r2 = 11
            byte[] r2 = new byte[r2]
            r2 = {x0046: FILL_ARRAY_DATA  , data: [66, 109, -102, -45, 11, -120, -69, -25, 8, 42, -44} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0050: FILL_ARRAY_DATA  , data: [38, 4, -3, -74, 120, -4, -109, -55} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
    }

    public final boolean sign(android.content.Context r9, java.io.File r10, java.io.File r11) {
            r8 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x0104: FILL_ARRAY_DATA  , data: [79, 40, 92, 52, 37, -106, 32} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x010c: FILL_ARRAY_DATA  , data: [44, 71, 50, 64, 64, -18, 84, -93} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 11
            byte[] r2 = new byte[r0]
            r2 = {x0114: FILL_ARRAY_DATA  , data: [115, 42, 49, 7, 43, -91, -57, 84, 71, 52, 41} // fill-array
            byte[] r3 = new byte[r1]
            r3 = {x011e: FILL_ARRAY_DATA  , data: [6, 68, 66, 110, 76, -53, -94, 48} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r2)
            r2 = 9
            byte[] r2 = new byte[r2]
            r2 = {x0126: FILL_ARRAY_DATA  , data: [52, -99, 71, 7, -91, -4, -13, -116, 44} // fill-array
            byte[] r3 = new byte[r1]
            r3 = {x0130: FILL_ARRAY_DATA  , data: [71, -12, 32, 105, -64, -104, -78, -4} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r2)
            com.softworks.ytlite.patcher.LogFile r2 = com.softworks.ytlite.patcher.LogFile.INSTANCE     // Catch: java.lang.Throwable -> Lce
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lce
            r3.<init>()     // Catch: java.lang.Throwable -> Lce
            java.lang.String r4 = "apksig start: "
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> Lce
            java.lang.StringBuilder r3 = r3.append(r10)     // Catch: java.lang.Throwable -> Lce
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> Lce
            r2.i(r9, r3)     // Catch: java.lang.Throwable -> Lce
            com.android.apksig.ApkSigner$SignerConfig$Builder r2 = new com.android.apksig.ApkSigner$SignerConfig$Builder     // Catch: java.lang.Throwable -> Lce
            r3 = 10
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> Lce
            r3 = {x0138: FILL_ARRAY_DATA  , data: [-4, -101, 72, 65, 96, 69, 55, -74, -32, -99} // fill-array     // Catch: java.lang.Throwable -> Lce
            byte[] r4 = new byte[r1]     // Catch: java.lang.Throwable -> Lce
            r4 = {x0142: FILL_ARRAY_DATA  , data: [-123, -17, 23, 49, 1, 49, 84, -34} // fill-array     // Catch: java.lang.Throwable -> Lce
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)     // Catch: java.lang.Throwable -> Lce
            java.security.PrivateKey r4 = r8.getPrivateKey()     // Catch: java.lang.Throwable -> Lce
            java.security.cert.X509Certificate r5 = r8.getCert()     // Catch: java.lang.Throwable -> Lce
            java.util.List r5 = kotlin.collections.CollectionsKt.listOf(r5)     // Catch: java.lang.Throwable -> Lce
            r2.<init>(r3, r4, r5)     // Catch: java.lang.Throwable -> Lce
            com.android.apksig.ApkSigner$SignerConfig r2 = r2.build()     // Catch: java.lang.Throwable -> Lce
            com.android.apksig.ApkSigner$Builder r3 = new com.android.apksig.ApkSigner$Builder     // Catch: java.lang.Throwable -> Lce
            java.util.List r4 = kotlin.collections.CollectionsKt.listOf(r2)     // Catch: java.lang.Throwable -> Lce
            r3.<init>(r4)     // Catch: java.lang.Throwable -> Lce
            com.android.apksig.ApkSigner$Builder r3 = r3.setInputApk(r10)     // Catch: java.lang.Throwable -> Lce
            com.android.apksig.ApkSigner$Builder r3 = r3.setOutputApk(r11)     // Catch: java.lang.Throwable -> Lce
            r4 = 21
            com.android.apksig.ApkSigner$Builder r3 = r3.setMinSdkVersion(r4)     // Catch: java.lang.Throwable -> Lce
            r4 = 1
            com.android.apksig.ApkSigner$Builder r3 = r3.setV1SigningEnabled(r4)     // Catch: java.lang.Throwable -> Lce
            com.android.apksig.ApkSigner$Builder r3 = r3.setV2SigningEnabled(r4)     // Catch: java.lang.Throwable -> Lce
            com.android.apksig.ApkSigner$Builder r3 = r3.setV3SigningEnabled(r4)     // Catch: java.lang.Throwable -> Lce
            com.android.apksig.ApkSigner r3 = r3.build()     // Catch: java.lang.Throwable -> Lce
            r3.sign()     // Catch: java.lang.Throwable -> Lce
            com.softworks.ytlite.patcher.LogFile r3 = com.softworks.ytlite.patcher.LogFile.INSTANCE     // Catch: java.lang.Throwable -> Lce
            r5 = 25
            byte[] r6 = new byte[r5]     // Catch: java.lang.Throwable -> Lce
            r6 = {x014a: FILL_ARRAY_DATA  , data: [108, -13, 123, -102, 107, 83, -23, 101, 60, -84, 102, -37, 45, 66, -6, 51, 126, -22, 119, -121, 103, 80, -23, 92, 70} // fill-array     // Catch: java.lang.Throwable -> Lce
            byte[] r7 = new byte[r1]     // Catch: java.lang.Throwable -> Lce
            r7 = {x015c: FILL_ARRAY_DATA  , data: [13, -125, 16, -23, 2, 52, -55, 19} // fill-array     // Catch: java.lang.Throwable -> Lce
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r6, r7)     // Catch: java.lang.Throwable -> Lce
            r3.i(r9, r6)     // Catch: java.lang.Throwable -> Lce
            java.lang.String r3 = com.softworks.ytlite.patcher.ApkSigner.TAG     // Catch: java.lang.Throwable -> Lce
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> Lce
            r5 = {x0164: FILL_ARRAY_DATA  , data: [-104, -53, -53, -116, 114, -6, -11, 112, -56, -108, -42, -51, 52, -21, -26, 38, -118, -46, -57, -111, 126, -7, -11, 73, -78} // fill-array     // Catch: java.lang.Throwable -> Lce
            byte[] r6 = new byte[r1]     // Catch: java.lang.Throwable -> Lce
            r6 = {x0176: FILL_ARRAY_DATA  , data: [-7, -69, -96, -1, 27, -99, -43, 6} // fill-array     // Catch: java.lang.Throwable -> Lce
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)     // Catch: java.lang.Throwable -> Lce
            android.util.Log.i(r3, r5)     // Catch: java.lang.Throwable -> Lce
            goto L102
        Lce:
            r2 = move-exception
            com.softworks.ytlite.patcher.LogFile r3 = com.softworks.ytlite.patcher.LogFile.INSTANCE
            java.lang.String r4 = r2.getMessage()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "sign failed: "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.String r4 = r4.toString()
            r3.e(r9, r4)
            java.lang.String r3 = com.softworks.ytlite.patcher.ApkSigner.TAG
            byte[] r0 = new byte[r0]
            r0 = {x017e: FILL_ARRAY_DATA  , data: [85, 122, -50, -108, 91, -42, -115, -38, 74, 118, -51} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0188: FILL_ARRAY_DATA  , data: [38, 19, -87, -6, 123, -80, -20, -77} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            android.util.Log.e(r3, r0, r2)
            r11.delete()
            r4 = 0
        L102:
            return r4
    }
}
