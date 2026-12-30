package com.softworks.ytlite;
/* compiled from: o.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0018\u0010\u0013\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/softworks/ytlite/o;", "", "()V", "POLL_MS", "", "TAG", "", "TOAST_REQUIRED", "a", "", "c", "Landroid/content/Context;", "onReady", "Ljava/lang/Runnable;", "isGranted", "", "launchApp", "openOverlaySettings", "pollUntilGranted", "toast", "msg", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class o {
    public static final com.softworks.ytlite.o INSTANCE = null;
    private static final long POLL_MS = 1000;
    private static final java.lang.String TAG = null;
    private static final java.lang.String TOAST_REQUIRED = null;

    static {
            r0 = 1
            byte[] r0 = new byte[r0]
            r1 = 0
            r2 = -12
            r0[r1] = r2
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0030: FILL_ARRAY_DATA  , data: [-101, 93, -93, 37, 124, -118, -6, 88} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.o.TAG = r0
            r0 = 56
            byte[] r0 = new byte[r0]
            r0 = {x0038: FILL_ARRAY_DATA  , data: [118, 42, -120, 114, -65, 91, 89, 116, 73, 57, -97, 109, -70, 73, 83, 61, 86, 50, -51, 114, -74, 75, 85, 61, 75, 57, -119, 32, 49, -70, -76, 116, 73, 48, -120, 97, -96, 95, 0, 53, 85, 48, -126, 119, -13, 78, 79, 116, 90, 51, -125, 116, -70, 84, 85, 49} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0058: FILL_ARRAY_DATA  , data: [57, 92, -19, 0, -45, 58, 32, 84} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.o.TOAST_REQUIRED = r0
            com.softworks.ytlite.o r0 = new com.softworks.ytlite.o
            r0.<init>()
            com.softworks.ytlite.o.INSTANCE = r0
            return
    }

    private o() {
            r0 = this;
            r0.<init>()
            return
    }

    @kotlin.jvm.JvmStatic
    public static final void a(android.content.Context r4, java.lang.Runnable r5) {
            r0 = 1
            byte[] r0 = new byte[r0]
            r1 = 0
            r2 = -50
            r0[r1] = r2
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0076: FILL_ARRAY_DATA  , data: [-83, 9, 7, -24, -115, -63, 100, 101} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x007e: FILL_ARRAY_DATA  , data: [105, -109, -36, 72, 85, -67, -80} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x0086: FILL_ARRAY_DATA  , data: [6, -3, -114, 45, 52, -39, -55, 47} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            android.content.Context r0 = r4.getApplicationContext()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r2 = isGranted(r0)
            if (r2 == 0) goto L4e
            java.lang.String r2 = com.softworks.ytlite.o.TAG
            r3 = 48
            byte[] r3 = new byte[r3]
            r3 = {x008e: FILL_ARRAY_DATA  , data: [-75, -28, 121, 119, 77, 43, 19, 123, -69, -2, 110, 96, 64, 46, 19, 123, -67, -32, 125, 107, 85, 47, 14, 123, 56, 18, -113, 37, 83, 63, 4, 53, -77, -4, 123, 37, 66, 37, 4, 47, -77, -4, 105, 100, 85, 35, 5, 53} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x00aa: FILL_ARRAY_DATA  , data: [-38, -110, 28, 5, 33, 74, 106, 91} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r3, r1)
            android.util.Log.i(r2, r1)
            r5.run()
            return
        L4e:
            java.lang.String r2 = com.softworks.ytlite.o.TAG
            r3 = 55
            byte[] r3 = new byte[r3]
            r3 = {x00b2: FILL_ARRAY_DATA  , data: [-31, -100, -74, 38, 21, -44, 120, 113, -64, -91, -121, 116, 30, -57, 96, 63, -6, -113, -73, 116, -101, 53, -110, 113, -6, -123, -78, 39, 13, -107, 42, 113, -31, -100, -74, 38, 21, -44, 120, 113, -3, -113, -89, 32, 16, -37, 102, 34, -82, -63, -13, 36, 22, -39, 109} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x00d2: FILL_ARRAY_DATA  , data: [-114, -22, -45, 84, 121, -75, 1, 81} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r3, r1)
            android.util.Log.i(r2, r1)
            com.softworks.ytlite.o r1 = com.softworks.ytlite.o.INSTANCE
            java.lang.String r2 = com.softworks.ytlite.o.TOAST_REQUIRED
            r1.toast(r0, r2)
            com.softworks.ytlite.o r1 = com.softworks.ytlite.o.INSTANCE
            r1.openOverlaySettings(r0)
            com.softworks.ytlite.o r1 = com.softworks.ytlite.o.INSTANCE
            r1.pollUntilGranted(r0, r5)
            return
    }

    public static final /* synthetic */ void access$launchApp(com.softworks.ytlite.o r0, android.content.Context r1) {
            r0.launchApp(r1)
            return
    }

    public static final /* synthetic */ void access$toast(com.softworks.ytlite.o r0, android.content.Context r1, java.lang.String r2) {
            r0.toast(r1, r2)
            return
    }

    @kotlin.jvm.JvmStatic
    public static final boolean isGranted(android.content.Context r4) {
            r0 = 1
            byte[] r1 = new byte[r0]
            r2 = -128(0xffffffffffffff80, float:NaN)
            r3 = 0
            r1[r3] = r2
            r2 = 8
            byte[] r2 = new byte[r2]
            r2 = {x0020: FILL_ARRAY_DATA  , data: [-29, 22, -57, 48, -117, 107, 17, -122} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            boolean r1 = android.provider.Settings.canDrawOverlays(r4)
            if (r1 == 0) goto L1e
            goto L1f
        L1e:
            r0 = r3
        L1f:
            return r0
    }

    private final void launchApp(android.content.Context r6) {
            r5 = this;
            r0 = 8
            android.content.pm.PackageManager r1 = r6.getPackageManager()     // Catch: java.lang.Throwable -> L30
            java.lang.String r2 = r6.getPackageName()     // Catch: java.lang.Throwable -> L30
            android.content.Intent r1 = r1.getLaunchIntentForPackage(r2)     // Catch: java.lang.Throwable -> L30
            if (r1 != 0) goto L12
            return
        L12:
            r2 = 335544320(0x14000000, float:6.4623485E-27)
            r1.addFlags(r2)     // Catch: java.lang.Throwable -> L30
            r6.startActivity(r1)     // Catch: java.lang.Throwable -> L30
            java.lang.String r2 = com.softworks.ytlite.o.TAG     // Catch: java.lang.Throwable -> L30
            r3 = 20
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L30
            r3 = {x0048: FILL_ARRAY_DATA  , data: [-7, -120, 109, 113, -12, -15, -32, -25, -75, -120, 109, 107, -8, -76, -22, -27, -16, -121, 125, 123} // fill-array     // Catch: java.lang.Throwable -> L30
            byte[] r4 = new byte[r0]     // Catch: java.lang.Throwable -> L30
            r4 = {x0056: FILL_ARRAY_DATA  , data: [-107, -23, 24, 31, -105, -103, -123, -107} // fill-array     // Catch: java.lang.Throwable -> L30
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)     // Catch: java.lang.Throwable -> L30
            android.util.Log.i(r2, r3)     // Catch: java.lang.Throwable -> L30
            goto L46
        L30:
            r1 = move-exception
            java.lang.String r2 = com.softworks.ytlite.o.TAG
            r3 = 16
            byte[] r3 = new byte[r3]
            r3 = {x005e: FILL_ARRAY_DATA  , data: [-93, -62, 58, -94, 124, 72, 122, 47, -84, -105, 40, -84, 56, 75, 111, 46} // fill-array
            byte[] r0 = new byte[r0]
            r0 = {x006a: FILL_ARRAY_DATA  , data: [-62, -73, 78, -51, 81, 39, 10, 74} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r3, r0)
            android.util.Log.w(r2, r0, r1)
        L46:
            return
    }

    private final void openOverlaySettings(android.content.Context r7) {
            r6 = this;
            r0 = 8
            android.content.Intent r1 = new android.content.Intent     // Catch: java.lang.Throwable -> L73
            r2 = 49
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L73
            r2 = {x008a: FILL_ARRAY_DATA  , data: [-121, -103, -80, 93, 23, 40, -28, 105, -107, -110, -96, 91, 17, 47, -25, 52, -56, -106, -73, 91, 17, 46, -18, 105, -85, -74, -102, 110, 63, 4, -33, 8, -80, -78, -122, 99, 57, 24, -33, 23, -93, -91, -103, 102, 43, 18, -55, 8, -88} // fill-array     // Catch: java.lang.Throwable -> L73
            byte[] r3 = new byte[r0]     // Catch: java.lang.Throwable -> L73
            r3 = {x00a8: FILL_ARRAY_DATA  , data: [-26, -9, -44, 47, 120, 65, -128, 71} // fill-array     // Catch: java.lang.Throwable -> L73
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)     // Catch: java.lang.Throwable -> L73
            java.lang.String r3 = r7.getPackageName()     // Catch: java.lang.Throwable -> L73
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L73
            r4.<init>()     // Catch: java.lang.Throwable -> L73
            java.lang.String r5 = "package:"
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L73
            java.lang.StringBuilder r3 = r4.append(r3)     // Catch: java.lang.Throwable -> L73
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L73
            android.net.Uri r3 = android.net.Uri.parse(r3)     // Catch: java.lang.Throwable -> L73
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L73
            r2 = 268435456(0x10000000, float:2.524355E-29)
            android.content.Intent r1 = r1.addFlags(r2)     // Catch: java.lang.Throwable -> L73
            r2 = 13
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L73
            r2 = {x00b0: FILL_ARRAY_DATA  , data: [117, 25, -102, 85, -15, 65, -78, 82, 60, 83, -48, 61, -76} // fill-array     // Catch: java.lang.Throwable -> L73
            byte[] r3 = new byte[r0]     // Catch: java.lang.Throwable -> L73
            r3 = {x00bc: FILL_ARRAY_DATA  , data: [20, 125, -2, 19, -99, 32, -43, 33} // fill-array     // Catch: java.lang.Throwable -> L73
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)     // Catch: java.lang.Throwable -> L73
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)     // Catch: java.lang.Throwable -> L73
            r7.startActivity(r1)     // Catch: java.lang.Throwable -> L73
            java.lang.String r2 = com.softworks.ytlite.o.TAG     // Catch: java.lang.Throwable -> L73
            java.lang.String r3 = r7.getPackageName()     // Catch: java.lang.Throwable -> L73
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L73
            r4.<init>()     // Catch: java.lang.Throwable -> L73
            java.lang.String r5 = "overlay settings opened ("
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L73
            java.lang.StringBuilder r3 = r4.append(r3)     // Catch: java.lang.Throwable -> L73
            java.lang.String r4 = ")"
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> L73
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L73
            android.util.Log.i(r2, r3)     // Catch: java.lang.Throwable -> L73
            goto L89
        L73:
            r1 = move-exception
            java.lang.String r2 = com.softworks.ytlite.o.TAG
            r3 = 30
            byte[] r3 = new byte[r3]
            r3 = {x00c4: FILL_ARRAY_DATA  , data: [62, 20, 7, -69, -95, 55, -84, -56, 34, 7, 22, -67, -92, 56, -78, -101, 113, 11, 12, -67, -88, 56, -95, -56, 55, 3, 11, -91, -88, 50} // fill-array
            byte[] r0 = new byte[r0]
            r0 = {x00d8: FILL_ARRAY_DATA  , data: [81, 98, 98, -55, -51, 86, -43, -24} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r3, r0)
            android.util.Log.w(r2, r0, r1)
        L89:
            return
    }

    private final void pollUntilGranted(android.content.Context r3, java.lang.Runnable r4) {
            r2 = this;
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            com.softworks.ytlite.o$pollUntilGranted$1 r1 = new com.softworks.ytlite.o$pollUntilGranted$1
            r1.<init>(r3, r4, r0)
            java.lang.Runnable r1 = (java.lang.Runnable) r1
            r0.post(r1)
            return
    }

    private final void toast(android.content.Context r3, java.lang.String r4) {
            r2 = this;
            r0 = r4
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch: java.lang.Throwable -> Ld
            r1 = 1
            android.widget.Toast r0 = android.widget.Toast.makeText(r3, r0, r1)     // Catch: java.lang.Throwable -> Ld
            r0.show()     // Catch: java.lang.Throwable -> Ld
            goto Le
        Ld:
            r0 = move-exception
        Le:
            return
    }
}
