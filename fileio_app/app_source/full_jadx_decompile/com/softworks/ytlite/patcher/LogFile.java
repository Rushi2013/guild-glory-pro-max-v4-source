package com.softworks.ytlite.patcher;
/* compiled from: LogFile.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\b\u0010\u000f\u001a\u00020\u0006H\u0002J \u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/softworks/ytlite/patcher/LogFile;", "", "()V", "MAX_BYTES", "", "TAG", "", "e", "", "context", "Landroid/content/Context;", "msg", "t", "", "i", "ts", "write", "level", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes4.dex */
public final class LogFile {
    public static final com.softworks.ytlite.patcher.LogFile INSTANCE = null;
    private static final long MAX_BYTES = 524288;
    private static final java.lang.String TAG = null;

    static {
            r0 = 9
            byte[] r0 = new byte[r0]
            r0 = {x001c: FILL_ARRAY_DATA  , data: [-16, -110, -104, 88, -75, 68, -99, 77, -37} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0026: FILL_ARRAY_DATA  , data: [-87, -26, -56, 57, -63, 39, -11, 40} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.patcher.LogFile.TAG = r0
            com.softworks.ytlite.patcher.LogFile r0 = new com.softworks.ytlite.patcher.LogFile
            r0.<init>()
            com.softworks.ytlite.patcher.LogFile.INSTANCE = r0
            return
    }

    private LogFile() {
            r0 = this;
            r0.<init>()
            return
    }

    private final java.lang.String ts() {
            r4 = this;
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            r1 = 23
            byte[] r1 = new byte[r1]
            r1 = {x0036: FILL_ARRAY_DATA  , data: [77, 19, 72, -84, -14, 19, -48, 54, 80, 14, 17, -99, -105, 100, -16, 118, 14, 25, 66, -5, -116, 13, -50} // fill-array
            r2 = 8
            byte[] r3 = new byte[r2]
            r3 = {x0046: FILL_ARRAY_DATA  , data: [52, 106, 49, -43, -33, 94, -99, 27} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            java.util.Locale r3 = java.util.Locale.US
            r0.<init>(r1, r3)
            java.util.Date r1 = new java.util.Date
            r1.<init>()
            java.lang.String r0 = r0.format(r1)
            r1 = 11
            byte[] r1 = new byte[r1]
            r1 = {x004e: FILL_ARRAY_DATA  , data: [99, -85, -89, 124, 61, 37, -21, 50, 43, -22, -4} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x0058: FILL_ARRAY_DATA  , data: [5, -60, -43, 17, 92, 81, -61, 28} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
    }

    private final synchronized void write(android.content.Context r8, java.lang.String r9, java.lang.String r10) {
            r7 = this;
            monitor-enter(r7)
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L6a
            java.io.File r1 = r8.getFilesDir()     // Catch: java.lang.Throwable -> L6a
            r2 = 8
            byte[] r3 = new byte[r2]     // Catch: java.lang.Throwable -> L6a
            r3 = {x006e: FILL_ARRAY_DATA  , data: [81, -41, 46, 114, 122, -52, 75, -54} // fill-array     // Catch: java.lang.Throwable -> L6a
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L6a
            r2 = {x0076: FILL_ARRAY_DATA  , data: [61, -72, 73, 1, 84, -72, 51, -66} // fill-array     // Catch: java.lang.Throwable -> L6a
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r3, r2)     // Catch: java.lang.Throwable -> L6a
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L6a
            long r1 = r0.length()     // Catch: java.lang.Throwable -> L6a
            r3 = 524288(0x80000, double:2.590327E-318)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L29
            r0.delete()     // Catch: java.lang.Throwable -> L6a
        L29:
            java.io.FileWriter r1 = new java.io.FileWriter     // Catch: java.lang.Throwable -> L6a
            r2 = 1
            r1.<init>(r0, r2)     // Catch: java.lang.Throwable -> L6a
            java.io.Closeable r1 = (java.io.Closeable) r1     // Catch: java.lang.Throwable -> L6a
            r2 = r1
            java.io.FileWriter r2 = (java.io.FileWriter) r2     // Catch: java.lang.Throwable -> L63
            r3 = 0
            com.softworks.ytlite.patcher.LogFile r4 = com.softworks.ytlite.patcher.LogFile.INSTANCE     // Catch: java.lang.Throwable -> L63
            java.lang.String r4 = r4.ts()     // Catch: java.lang.Throwable -> L63
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4     // Catch: java.lang.Throwable -> L63
            java.io.Writer r4 = r2.append(r4)     // Catch: java.lang.Throwable -> L63
            r5 = 32
            java.io.Writer r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L63
            r6 = r9
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6     // Catch: java.lang.Throwable -> L63
            java.io.Writer r4 = r4.append(r6)     // Catch: java.lang.Throwable -> L63
            java.io.Writer r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L63
            r5 = r10
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5     // Catch: java.lang.Throwable -> L63
            java.io.Writer r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L63
            r5 = 10
            r4.append(r5)     // Catch: java.lang.Throwable -> L63
            r2 = 0
            kotlin.io.CloseableKt.closeFinally(r1, r2)     // Catch: java.lang.Throwable -> L6a
            goto L6b
        L63:
            r2 = move-exception
            throw r2     // Catch: java.lang.Throwable -> L65
        L65:
            r3 = move-exception
            kotlin.io.CloseableKt.closeFinally(r1, r2)     // Catch: java.lang.Throwable -> L6a
            throw r3     // Catch: java.lang.Throwable -> L6a
        L6a:
            r0 = move-exception
        L6b:
            monitor-exit(r7)
            return
    }

    public final void e(android.content.Context r5, java.lang.String r6) {
            r4 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x0040: FILL_ARRAY_DATA  , data: [-50, 116, -119, -36, -38, -17, -25} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0048: FILL_ARRAY_DATA  , data: [-83, 27, -25, -88, -65, -105, -109, -53} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 3
            byte[] r0 = new byte[r0]
            r0 = {x0050: FILL_ARRAY_DATA  , data: [65, -109, -93} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x0056: FILL_ARRAY_DATA  , data: [44, -32, -60, -47, 127, -102, -72, -82} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = com.softworks.ytlite.patcher.LogFile.TAG
            android.util.Log.e(r0, r6)
            r0 = 1
            byte[] r0 = new byte[r0]
            r2 = 0
            r3 = 87
            r0[r2] = r3
            byte[] r1 = new byte[r1]
            r1 = {x005e: FILL_ARRAY_DATA  , data: [18, 81, -12, 23, 93, -15, -38, 98} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            r4.write(r5, r0, r6)
            return
    }

    public final void e(android.content.Context r6, java.lang.String r7, java.lang.Throwable r8) {
            r5 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x006c: FILL_ARRAY_DATA  , data: [61, 70, -79, -25, -122, -55, -52} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0074: FILL_ARRAY_DATA  , data: [94, 41, -33, -109, -29, -79, -72, -113} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r0 = 3
            byte[] r0 = new byte[r0]
            r0 = {x007c: FILL_ARRAY_DATA  , data: [-98, 86, -108} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x0082: FILL_ARRAY_DATA  , data: [-13, 37, -13, -51, 98, -108, -115, -18} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = 1
            byte[] r2 = new byte[r0]
            r3 = -39
            r4 = 0
            r2[r4] = r3
            byte[] r3 = new byte[r1]
            r3 = {x008a: FILL_ARRAY_DATA  , data: [-83, 127, 46, 97, -43, -99, 92, -25} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r2)
            java.lang.String r2 = com.softworks.ytlite.patcher.LogFile.TAG
            android.util.Log.e(r2, r7, r8)
            byte[] r0 = new byte[r0]
            r2 = -5
            r0[r4] = r2
            byte[] r1 = new byte[r1]
            r1 = {x0092: FILL_ARRAY_DATA  , data: [-66, 27, -46, 53, -96, 45, 59, -11} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            java.lang.String r1 = kotlin.ExceptionsKt.stackTraceToString(r8)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r2 = r2.append(r7)
            java.lang.String r3 = " | "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r1 = r1.toString()
            r5.write(r6, r0, r1)
            return
    }

    public final void i(android.content.Context r5, java.lang.String r6) {
            r4 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x0040: FILL_ARRAY_DATA  , data: [-97, -119, -100, 47, 60, 37, -22} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0048: FILL_ARRAY_DATA  , data: [-4, -26, -14, 91, 89, 93, -98, 6} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 3
            byte[] r0 = new byte[r0]
            r0 = {x0050: FILL_ARRAY_DATA  , data: [70, 46, -98} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x0056: FILL_ARRAY_DATA  , data: [43, 93, -7, -117, -72, 121, -106, -45} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = com.softworks.ytlite.patcher.LogFile.TAG
            android.util.Log.i(r0, r6)
            r0 = 1
            byte[] r0 = new byte[r0]
            r2 = 0
            r3 = -121(0xffffffffffffff87, float:NaN)
            r0[r2] = r3
            byte[] r1 = new byte[r1]
            r1 = {x005e: FILL_ARRAY_DATA  , data: [-50, 69, 90, 42, 22, -113, -106, -117} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            r4.write(r5, r0, r6)
            return
    }
}
