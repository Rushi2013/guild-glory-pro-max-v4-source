package T0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class f extends T0.d {

    /* renamed from: g  reason: collision with root package name */
    public final java.lang.Class f2899g;

    /* renamed from: h  reason: collision with root package name */
    public final java.lang.reflect.Constructor f2900h;

    /* renamed from: i  reason: collision with root package name */
    public final java.lang.reflect.Method f2901i;

    /* renamed from: j  reason: collision with root package name */
    public final java.lang.reflect.Method f2902j;

    /* renamed from: k  reason: collision with root package name */
    public final java.lang.reflect.Method f2903k;

    /* renamed from: l  reason: collision with root package name */
    public final java.lang.reflect.Method f2904l;

    /* renamed from: m  reason: collision with root package name */
    public final java.lang.reflect.Method f2905m;

    public f() {
            r8 = this;
            r8.<init>()
            r0 = 0
            java.lang.String r1 = "android.graphics.FontFamily"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.NoSuchMethodException -> L36 java.lang.ClassNotFoundException -> L38
            java.lang.reflect.Constructor r2 = r1.getConstructor(r0)     // Catch: java.lang.NoSuchMethodException -> L36 java.lang.ClassNotFoundException -> L38
            java.lang.reflect.Method r3 = N(r1)     // Catch: java.lang.NoSuchMethodException -> L36 java.lang.ClassNotFoundException -> L38
            java.lang.Class r4 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L36 java.lang.ClassNotFoundException -> L38
            java.lang.Class<android.graphics.fonts.FontVariationAxis[]> r5 = android.graphics.fonts.FontVariationAxis[].class
            java.lang.Class<java.nio.ByteBuffer> r6 = java.nio.ByteBuffer.class
            java.lang.Class[] r4 = new java.lang.Class[]{r6, r4, r5, r4, r4}     // Catch: java.lang.NoSuchMethodException -> L36 java.lang.ClassNotFoundException -> L38
            java.lang.String r5 = "addFontFromBuffer"
            java.lang.reflect.Method r4 = r1.getMethod(r5, r4)     // Catch: java.lang.NoSuchMethodException -> L36 java.lang.ClassNotFoundException -> L38
            java.lang.String r5 = "freeze"
            java.lang.reflect.Method r5 = r1.getMethod(r5, r0)     // Catch: java.lang.NoSuchMethodException -> L36 java.lang.ClassNotFoundException -> L38
            java.lang.String r6 = "abortCreation"
            java.lang.reflect.Method r6 = r1.getMethod(r6, r0)     // Catch: java.lang.NoSuchMethodException -> L36 java.lang.ClassNotFoundException -> L38
            java.lang.reflect.Method r0 = r8.O(r1)     // Catch: java.lang.NoSuchMethodException -> L36 java.lang.ClassNotFoundException -> L38
            r7 = r1
            r1 = r0
            r0 = r7
            goto L52
        L36:
            r1 = move-exception
            goto L39
        L38:
            r1 = move-exception
        L39:
            java.lang.Class r2 = r1.getClass()
            java.lang.String r2 = r2.getName()
            java.lang.String r3 = "Unable to collect necessary methods for class "
            java.lang.String r2 = r3.concat(r2)
            java.lang.String r3 = "TypefaceCompatApi26Impl"
            android.util.Log.e(r3, r2, r1)
            r1 = r0
            r2 = r1
            r3 = r2
            r4 = r3
            r5 = r4
            r6 = r5
        L52:
            r8.f2899g = r0
            r8.f2900h = r2
            r8.f2901i = r3
            r8.f2902j = r4
            r8.f2903k = r5
            r8.f2904l = r6
            r8.f2905m = r1
            return
    }

    public static java.lang.reflect.Method N(java.lang.Class r8) {
            java.lang.Class r6 = java.lang.Integer.TYPE
            java.lang.Class r3 = java.lang.Boolean.TYPE
            java.lang.Class<android.graphics.fonts.FontVariationAxis[]> r7 = android.graphics.fonts.FontVariationAxis[].class
            java.lang.Class<android.content.res.AssetManager> r0 = android.content.res.AssetManager.class
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            r2 = r6
            r4 = r6
            r5 = r6
            java.lang.Class[] r0 = new java.lang.Class[]{r0, r1, r2, r3, r4, r5, r6, r7}
            java.lang.String r1 = "addFontFromAssetManager"
            java.lang.reflect.Method r8 = r8.getMethod(r1, r0)
            return r8
    }

    public final void L(java.lang.Object r3) {
            r2 = this;
            java.lang.reflect.Method r0 = r2.f2904l     // Catch: java.lang.Throwable -> L6
            r1 = 0
            r0.invoke(r3, r1)     // Catch: java.lang.Throwable -> L6
        L6:
            return
    }

    public android.graphics.Typeface M(java.lang.Object r5) {
            r4 = this;
            r0 = 0
            java.lang.Class r1 = r4.f2899g     // Catch: java.lang.Throwable -> L22
            r2 = 1
            java.lang.Object r1 = java.lang.reflect.Array.newInstance(r1, r2)     // Catch: java.lang.Throwable -> L22
            r2 = 0
            java.lang.reflect.Array.set(r1, r2, r5)     // Catch: java.lang.Throwable -> L22
            java.lang.reflect.Method r5 = r4.f2905m     // Catch: java.lang.Throwable -> L22
            r2 = -1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L22
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L22
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r3, r2}     // Catch: java.lang.Throwable -> L22
            java.lang.Object r5 = r5.invoke(r0, r1)     // Catch: java.lang.Throwable -> L22
            android.graphics.Typeface r5 = (android.graphics.Typeface) r5     // Catch: java.lang.Throwable -> L22
            return r5
        L22:
            return r0
    }

    public java.lang.reflect.Method O(java.lang.Class r4) {
            r3 = this;
            r0 = 1
            java.lang.Object r4 = java.lang.reflect.Array.newInstance(r4, r0)
            java.lang.Class r4 = r4.getClass()
            java.lang.Class r1 = java.lang.Integer.TYPE
            java.lang.Class[] r4 = new java.lang.Class[]{r4, r1, r1}
            java.lang.Class<android.graphics.Typeface> r1 = android.graphics.Typeface.class
            java.lang.String r2 = "createFromFamiliesWithDefault"
            java.lang.reflect.Method r4 = r1.getDeclaredMethod(r2, r4)
            r4.setAccessible(r0)
            return r4
    }

    @Override // T0.d, i0.c
    public final android.graphics.Typeface m(android.content.Context r12, W0.d[] r13) {
            r11 = this;
            int r0 = r13.length
            r1 = 0
            r2 = 1
            if (r0 >= r2) goto L6
            return r1
        L6:
            java.lang.reflect.Method r0 = r11.f2901i
            if (r0 != 0) goto L11
            java.lang.String r3 = "TypefaceCompatApi26Impl"
            java.lang.String r4 = "Unable to collect necessary private methods. Fallback to legacy implementation."
            android.util.Log.w(r3, r4)
        L11:
            if (r0 == 0) goto La9
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            int r3 = r13.length
            r4 = 0
            r5 = r4
        L1b:
            if (r5 >= r3) goto L37
            r6 = r13[r5]
            int r7 = r6.f3038e
            if (r7 == 0) goto L24
            goto L34
        L24:
            android.net.Uri r6 = r6.f3034a
            boolean r7 = r0.containsKey(r6)
            if (r7 == 0) goto L2d
            goto L34
        L2d:
            java.nio.MappedByteBuffer r7 = F1.a.S(r12, r6)
            r0.put(r6, r7)
        L34:
            int r5 = r5 + 1
            goto L1b
        L37:
            java.util.Map r12 = java.util.Collections.unmodifiableMap(r0)
            java.lang.reflect.Constructor r0 = r11.f2900h     // Catch: java.lang.Throwable -> L42
            java.lang.Object r0 = r0.newInstance(r1)     // Catch: java.lang.Throwable -> L42
            goto L43
        L42:
            r0 = r1
        L43:
            if (r0 != 0) goto L46
            return r1
        L46:
            int r3 = r13.length
            r5 = r4
            r6 = r5
        L49:
            if (r5 >= r3) goto L86
            r7 = r13[r5]
            android.net.Uri r8 = r7.f3034a
            java.lang.Object r8 = r12.get(r8)
            java.nio.ByteBuffer r8 = (java.nio.ByteBuffer) r8
            if (r8 != 0) goto L58
            goto L83
        L58:
            int r6 = r7.f3035b
            int r9 = r7.f3036c
            boolean r7 = r7.f3037d
            java.lang.reflect.Method r10 = r11.f2902j     // Catch: java.lang.Throwable -> L7b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L7b
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L7b
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L7b
            java.lang.Object[] r6 = new java.lang.Object[]{r8, r6, r1, r9, r7}     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r6 = r10.invoke(r0, r6)     // Catch: java.lang.Throwable -> L7b
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.lang.Throwable -> L7b
            boolean r6 = r6.booleanValue()     // Catch: java.lang.Throwable -> L7b
            goto L7c
        L7b:
            r6 = r4
        L7c:
            if (r6 != 0) goto L82
            r11.L(r0)
            return r1
        L82:
            r6 = r2
        L83:
            int r5 = r5 + 1
            goto L49
        L86:
            if (r6 != 0) goto L8c
            r11.L(r0)
            return r1
        L8c:
            java.lang.reflect.Method r12 = r11.f2903k     // Catch: java.lang.Throwable -> L99
            java.lang.Object r12 = r12.invoke(r0, r1)     // Catch: java.lang.Throwable -> L99
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch: java.lang.Throwable -> L99
            boolean r12 = r12.booleanValue()     // Catch: java.lang.Throwable -> L99
            goto L9a
        L99:
            r12 = r4
        L9a:
            if (r12 != 0) goto L9d
            return r1
        L9d:
            android.graphics.Typeface r12 = r11.M(r0)
            if (r12 != 0) goto La4
            return r1
        La4:
            android.graphics.Typeface r12 = android.graphics.Typeface.create(r12, r4)
            return r12
        La9:
            W0.d r13 = r11.r(r13)
            android.content.ContentResolver r12 = r12.getContentResolver()
            android.net.Uri r0 = r13.f3034a     // Catch: java.io.IOException -> Le8
            java.lang.String r2 = "r"
            android.os.ParcelFileDescriptor r12 = r12.openFileDescriptor(r0, r2, r1)     // Catch: java.io.IOException -> Le8
            if (r12 != 0) goto Lc1
            if (r12 == 0) goto Lc0
            r12.close()     // Catch: java.io.IOException -> Le8
        Lc0:
            return r1
        Lc1:
            android.graphics.Typeface$Builder r0 = new android.graphics.Typeface$Builder     // Catch: java.lang.Throwable -> Lde
            java.io.FileDescriptor r2 = r12.getFileDescriptor()     // Catch: java.lang.Throwable -> Lde
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Lde
            int r2 = r13.f3036c     // Catch: java.lang.Throwable -> Lde
            android.graphics.Typeface$Builder r0 = r0.setWeight(r2)     // Catch: java.lang.Throwable -> Lde
            boolean r13 = r13.f3037d     // Catch: java.lang.Throwable -> Lde
            android.graphics.Typeface$Builder r13 = r0.setItalic(r13)     // Catch: java.lang.Throwable -> Lde
            android.graphics.Typeface r13 = r13.build()     // Catch: java.lang.Throwable -> Lde
            r12.close()     // Catch: java.io.IOException -> Le8
            return r13
        Lde:
            r13 = move-exception
            r12.close()     // Catch: java.lang.Throwable -> Le3
            goto Le7
        Le3:
            r12 = move-exception
            r13.addSuppressed(r12)     // Catch: java.io.IOException -> Le8
        Le7:
            throw r13     // Catch: java.io.IOException -> Le8
        Le8:
            return r1
    }
}
