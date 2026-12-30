package x9.q4;
/* compiled from: d.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"Lx9/q4/d;", "Landroid/app/Application;", "()V", "delegateToOriginal", "", "loadAgentLib", "onCreate", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes5.dex */
public final class d extends android.app.Application {
    public static final x9.q4.d.Companion Companion = null;
    private static final java.lang.String META_ORIGINAL = null;
    private static final java.lang.String META_ORIGINAL_LAUNCHER = null;
    private static final java.lang.String TAG = null;
    private static volatile boolean libLoaded;
    private static boolean sLibLoaded;

    /* compiled from: d.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lx9/q4/d$Companion;", "", "()V", "META_ORIGINAL", "", "META_ORIGINAL_LAUNCHER", "TAG", "<set-?>", "", "libLoaded", "getLibLoaded", "()Z", "sLibLoaded", "originalLauncher", "context", "Landroid/content/Context;", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app/apk_extracted/classes5.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final boolean getLibLoaded() {
                r1 = this;
                boolean r0 = x9.q4.d.access$getLibLoaded$cp()
                return r0
        }

        public final java.lang.String originalLauncher(android.content.Context r6) {
                r5 = this;
                r0 = 7
                byte[] r0 = new byte[r0]
                r0 = {x0040: FILL_ARRAY_DATA  , data: [-7, 1, 106, 76, -46, -69, -46} // fill-array
                r1 = 8
                byte[] r2 = new byte[r1]
                r2 = {x0048: FILL_ARRAY_DATA  , data: [-102, 110, 4, 56, -73, -61, -90, 98} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                r0 = 0
                android.content.pm.PackageManager r2 = r6.getPackageManager()     // Catch: java.lang.Throwable -> L3d
                java.lang.String r3 = r6.getPackageName()     // Catch: java.lang.Throwable -> L3d
                r4 = 128(0x80, float:1.8E-43)
                android.content.pm.ApplicationInfo r2 = r2.getApplicationInfo(r3, r4)     // Catch: java.lang.Throwable -> L3d
                android.os.Bundle r2 = r2.metaData     // Catch: java.lang.Throwable -> L3d
                if (r2 == 0) goto L3e
                byte[] r3 = new byte[r1]     // Catch: java.lang.Throwable -> L3d
                r3 = {x0050: FILL_ARRAY_DATA  , data: [115, -22, 74, 125, -120, 78, -74, 71} // fill-array     // Catch: java.lang.Throwable -> L3d
                byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L3d
                r1 = {x0058: FILL_ARRAY_DATA  , data: [11, -45, 100, 12, -68, 96, -37, 118} // fill-array     // Catch: java.lang.Throwable -> L3d
                java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r3, r1)     // Catch: java.lang.Throwable -> L3d
                java.lang.String r0 = r2.getString(r1)     // Catch: java.lang.Throwable -> L3d
                goto L3e
            L3d:
                r1 = move-exception
            L3e:
                return r0
        }
    }

    static {
            r0 = 1
            byte[] r0 = new byte[r0]
            r1 = 0
            r2 = 53
            r0[r1] = r2
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x003e: FILL_ARRAY_DATA  , data: [81, 91, 3, 63, 18, -54, -115, 105} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            x9.q4.d.TAG = r0
            byte[] r0 = new byte[r1]
            r0 = {x0046: FILL_ARRAY_DATA  , data: [-10, -60, 89, 33, -74, 63, 5, -110} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x004e: FILL_ARRAY_DATA  , data: [-114, -3, 119, 80, -126, 17, 104, -94} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            x9.q4.d.META_ORIGINAL = r0
            byte[] r0 = new byte[r1]
            r0 = {x0056: FILL_ARRAY_DATA  , data: [3, -92, -20, 32, 89, 78, -69, -29} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x005e: FILL_ARRAY_DATA  , data: [123, -99, -62, 81, 109, 96, -42, -46} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            x9.q4.d.META_ORIGINAL_LAUNCHER = r0
            x9.q4.d$Companion r0 = new x9.q4.d$Companion
            r1 = 0
            r0.<init>(r1)
            x9.q4.d.Companion = r0
            return
    }

    public d() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ boolean access$getLibLoaded$cp() {
            boolean r0 = x9.q4.d.libLoaded
            return r0
    }

    private final void delegateToOriginal() {
            r13 = this;
            r0 = 8
            android.content.pm.PackageManager r1 = r13.getPackageManager()     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r2 = r13.getPackageName()     // Catch: java.lang.Throwable -> Lc6
            r3 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r1 = r1.getApplicationInfo(r2, r3)     // Catch: java.lang.Throwable -> Lc6
            android.os.Bundle r1 = r1.metaData     // Catch: java.lang.Throwable -> Lc6
            if (r1 != 0) goto L19
            return
        L19:
            java.lang.String r2 = x9.q4.d.META_ORIGINAL     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r2 = r1.getString(r2)     // Catch: java.lang.Throwable -> Lc6
            if (r2 != 0) goto L22
            return
        L22:
            r3 = r2
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch: java.lang.Throwable -> Lc6
            int r3 = r3.length()     // Catch: java.lang.Throwable -> Lc6
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L2f
            r3 = r4
            goto L30
        L2f:
            r3 = r5
        L30:
            if (r3 == 0) goto L33
            return
        L33:
            java.lang.Class r3 = java.lang.Class.forName(r2)     // Catch: java.lang.Throwable -> Lc6
            r6 = 0
            java.lang.Class[] r7 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> L50
            java.lang.Class<android.content.Context> r8 = android.content.Context.class
            r7[r5] = r8     // Catch: java.lang.Throwable -> L50
            java.lang.reflect.Constructor r7 = r3.getDeclaredConstructor(r7)     // Catch: java.lang.Throwable -> L50
            r7.setAccessible(r4)     // Catch: java.lang.Throwable -> L50
            java.lang.Object[] r8 = new java.lang.Object[]{r13}     // Catch: java.lang.Throwable -> L50
            java.lang.Object r8 = r7.newInstance(r8)     // Catch: java.lang.Throwable -> L50
            r6 = r8
            goto La4
        L50:
            r7 = move-exception
            java.lang.Class[] r8 = new java.lang.Class[r5]     // Catch: java.lang.Throwable -> L8e
            java.lang.reflect.Constructor r8 = r3.getDeclaredConstructor(r8)     // Catch: java.lang.Throwable -> L8e
            r8.setAccessible(r4)     // Catch: java.lang.Throwable -> L8e
            java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r9 = r8.newInstance(r9)     // Catch: java.lang.Throwable -> L8e
            r6 = r9
            boolean r9 = r6 instanceof android.app.Application     // Catch: java.lang.Throwable -> L8e
            if (r9 == 0) goto La4
            java.lang.Class<android.app.Application> r9 = android.app.Application.class
            r10 = 6
            byte[] r10 = new byte[r10]     // Catch: java.lang.Throwable -> L8e
            r10 = {x00de: FILL_ARRAY_DATA  , data: [-128, 82, 91, -41, 17, -26} // fill-array     // Catch: java.lang.Throwable -> L8e
            byte[] r11 = new byte[r0]     // Catch: java.lang.Throwable -> L8e
            r11 = {x00e6: FILL_ARRAY_DATA  , data: [-31, 38, 47, -74, 114, -114, -83, 84} // fill-array     // Catch: java.lang.Throwable -> L8e
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r11)     // Catch: java.lang.Throwable -> L8e
            java.lang.Class[] r11 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> L8e
            java.lang.Class<android.content.Context> r12 = android.content.Context.class
            r11[r5] = r12     // Catch: java.lang.Throwable -> L8e
            java.lang.reflect.Method r9 = r9.getDeclaredMethod(r10, r11)     // Catch: java.lang.Throwable -> L8e
            r9.setAccessible(r4)     // Catch: java.lang.Throwable -> L8e
            java.lang.Object[] r10 = new java.lang.Object[]{r13}     // Catch: java.lang.Throwable -> L8e
            r9.invoke(r6, r10)     // Catch: java.lang.Throwable -> L8e
            goto La4
        L8e:
            r8 = move-exception
            java.lang.String r9 = x9.q4.d.TAG     // Catch: java.lang.Throwable -> Lc6
            r10 = 32
            byte[] r10 = new byte[r10]     // Catch: java.lang.Throwable -> Lc6
            r10 = {x00ee: FILL_ARRAY_DATA  , data: [53, -26, 103, 1, -8, 30, -36, -45, 34, -87, 113, 2, -14, 77, -58, -50, 35, -22, 102, 77, -13, 76, -37, -37, 63, -25, 115, 1, -68, 95, -62, -52} // fill-array     // Catch: java.lang.Throwable -> Lc6
            byte[] r11 = new byte[r0]     // Catch: java.lang.Throwable -> Lc6
            r11 = {x0102: FILL_ARRAY_DATA  , data: [86, -119, 18, 109, -100, 62, -78, -68} // fill-array     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r11)     // Catch: java.lang.Throwable -> Lc6
            android.util.Log.w(r9, r10, r8)     // Catch: java.lang.Throwable -> Lc6
        La4:
            if (r6 != 0) goto La7
            return
        La7:
            java.lang.Class<android.app.Application> r7 = android.app.Application.class
            byte[] r8 = new byte[r0]     // Catch: java.lang.Throwable -> Lc6
            r8 = {x010a: FILL_ARRAY_DATA  , data: [-8, -77, -70, 115, 51, -107, -112, -7} // fill-array     // Catch: java.lang.Throwable -> Lc6
            byte[] r9 = new byte[r0]     // Catch: java.lang.Throwable -> Lc6
            r9 = {x0112: FILL_ARRAY_DATA  , data: [-105, -35, -7, 1, 86, -12, -28, -100} // fill-array     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r8, r9)     // Catch: java.lang.Throwable -> Lc6
            java.lang.Class[] r9 = new java.lang.Class[r5]     // Catch: java.lang.Throwable -> Lc6
            java.lang.reflect.Method r7 = r7.getDeclaredMethod(r8, r9)     // Catch: java.lang.Throwable -> Lc6
            r7.setAccessible(r4)     // Catch: java.lang.Throwable -> Lc6
            java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> Lc6
            r7.invoke(r6, r4)     // Catch: java.lang.Throwable -> Lc6
            goto Ldc
        Lc6:
            r1 = move-exception
            java.lang.String r2 = x9.q4.d.TAG
            r3 = 31
            byte[] r3 = new byte[r3]
            r3 = {x011a: FILL_ARRAY_DATA  , data: [-123, -80, 41, -24, 111, -105, -27, -83, -63, -95, 42, -83, 103, -124, -8, -81, -120, -69, 36, -31, 40, -105, -31, -72, -63, -77, 36, -28, 100, -109, -11} // fill-array
            byte[] r0 = new byte[r0]
            r0 = {x012e: FILL_ARRAY_DATA  , data: [-31, -43, 69, -115, 8, -10, -111, -56} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r3, r0)
            android.util.Log.w(r2, r0, r1)
        Ldc:
            return
    }

    private final void loadAgentLib() {
            r4 = this;
            boolean r0 = x9.q4.d.sLibLoaded
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 4
            r1 = 8
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L35
            r0 = {x0050: FILL_ARRAY_DATA  , data: [119, -46, 34, -71} // fill-array     // Catch: java.lang.Throwable -> L35
            byte[] r2 = new byte[r1]     // Catch: java.lang.Throwable -> L35
            r2 = {x0056: FILL_ARRAY_DATA  , data: [4, -85, 76, -38, 61, -122, -45, 32} // fill-array     // Catch: java.lang.Throwable -> L35
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)     // Catch: java.lang.Throwable -> L35
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Throwable -> L35
            r0 = 1
            x9.q4.d.sLibLoaded = r0     // Catch: java.lang.Throwable -> L35
            x9.q4.d.libLoaded = r0     // Catch: java.lang.Throwable -> L35
            java.lang.String r0 = x9.q4.d.TAG     // Catch: java.lang.Throwable -> L35
            r2 = 14
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L35
            r2 = {x005e: FILL_ARRAY_DATA  , data: [98, 68, -90, -81, -79, -11, -63, 107, 98, 66, -91, -72, -83, -1} // fill-array     // Catch: java.lang.Throwable -> L35
            byte[] r3 = new byte[r1]     // Catch: java.lang.Throwable -> L35
            r3 = {x006a: FILL_ARRAY_DATA  , data: [14, 45, -60, -36, -56, -101, -94, 75} // fill-array     // Catch: java.lang.Throwable -> L35
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)     // Catch: java.lang.Throwable -> L35
            android.util.Log.i(r0, r2)     // Catch: java.lang.Throwable -> L35
            goto L4e
        L35:
            r0 = move-exception
            java.lang.String r2 = x9.q4.d.TAG
            r3 = 52
            byte[] r3 = new byte[r3]
            r3 = {x0072: FILL_ARRAY_DATA  , data: [-10, -27, 123, -115, 92, -57, -41, -70, -5, -8, 99, -55, 118, -49, -36, -92, -1, -18, 58, 11, -112, 61, -107, -119, -54, -63, 58, -98, 121, -62, -39, -24, -8, -17, 58, -102, 120, -63, -62, -90, -70, -21, 105, -55, 125, -63, -47, -95, -4, -29, 127, -115} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0090: FILL_ARRAY_DATA  , data: [-102, -118, 26, -23, 16, -82, -75, -56} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r3, r1)
            android.util.Log.e(r2, r1, r0)
            r1 = 0
            x9.q4.d.libLoaded = r1
        L4e:
            return
    }

    @Override // android.app.Application
    public void onCreate() {
            r4 = this;
            super.onCreate()
            r4.delegateToOriginal()
            r4.loadAgentLib()
            com.softworks.ytlite.SessionState r0 = com.softworks.ytlite.SessionState.INSTANCE     // Catch: java.lang.Throwable -> L12
            r1 = r4
            android.content.Context r1 = (android.content.Context) r1     // Catch: java.lang.Throwable -> L12
            r0.onProcessStart(r1)     // Catch: java.lang.Throwable -> L12
            goto L2a
        L12:
            r0 = move-exception
            java.lang.String r1 = x9.q4.d.TAG
            r2 = 25
            byte[] r2 = new byte[r2]
            r2 = {x002c: FILL_ARRAY_DATA  , data: [116, -102, -125, -19, 95, -47, 33, 111, 112, -98, -124, -5, 82, -46, 39, 97, 97, -113, -41, -18, 30, -56, 63, 101, 119} // fill-array
            r3 = 8
            byte[] r3 = new byte[r3]
            r3 = {x003e: FILL_ARRAY_DATA  , data: [19, -5, -9, -120, 127, -95, 83, 0} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            android.util.Log.w(r1, r2, r0)
        L2a:
            return
    }
}
