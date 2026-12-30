package T0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e extends i0.c {

    /* renamed from: g  reason: collision with root package name */
    public static final java.lang.Class f2895g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final java.lang.reflect.Constructor f2896h = null;

    /* renamed from: i  reason: collision with root package name */
    public static final java.lang.reflect.Method f2897i = null;

    /* renamed from: j  reason: collision with root package name */
    public static final java.lang.reflect.Method f2898j = null;

    static {
            r0 = 0
            java.lang.String r1 = "android.graphics.FontFamily"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.NoSuchMethodException -> L36 java.lang.ClassNotFoundException -> L38
            java.lang.reflect.Constructor r2 = r1.getConstructor(r0)     // Catch: java.lang.NoSuchMethodException -> L36 java.lang.ClassNotFoundException -> L38
            java.lang.String r3 = "addFontWeightStyle"
            java.lang.Class<java.nio.ByteBuffer> r4 = java.nio.ByteBuffer.class
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L36 java.lang.ClassNotFoundException -> L38
            java.lang.Class<java.util.List> r6 = java.util.List.class
            java.lang.Class r7 = java.lang.Boolean.TYPE     // Catch: java.lang.NoSuchMethodException -> L36 java.lang.ClassNotFoundException -> L38
            java.lang.Class[] r4 = new java.lang.Class[]{r4, r5, r6, r5, r7}     // Catch: java.lang.NoSuchMethodException -> L36 java.lang.ClassNotFoundException -> L38
            java.lang.reflect.Method r3 = r1.getMethod(r3, r4)     // Catch: java.lang.NoSuchMethodException -> L36 java.lang.ClassNotFoundException -> L38
            r4 = 1
            java.lang.Object r4 = java.lang.reflect.Array.newInstance(r1, r4)     // Catch: java.lang.NoSuchMethodException -> L36 java.lang.ClassNotFoundException -> L38
            java.lang.Class<android.graphics.Typeface> r5 = android.graphics.Typeface.class
            java.lang.String r6 = "createFromFamiliesWithDefault"
            java.lang.Class r4 = r4.getClass()     // Catch: java.lang.NoSuchMethodException -> L36 java.lang.ClassNotFoundException -> L38
            java.lang.Class[] r4 = new java.lang.Class[]{r4}     // Catch: java.lang.NoSuchMethodException -> L36 java.lang.ClassNotFoundException -> L38
            java.lang.reflect.Method r0 = r5.getMethod(r6, r4)     // Catch: java.lang.NoSuchMethodException -> L36 java.lang.ClassNotFoundException -> L38
            r8 = r2
            r2 = r0
            r0 = r8
            goto L49
        L36:
            r1 = move-exception
            goto L39
        L38:
            r1 = move-exception
        L39:
            java.lang.Class r2 = r1.getClass()
            java.lang.String r2 = r2.getName()
            java.lang.String r3 = "TypefaceCompatApi24Impl"
            android.util.Log.e(r3, r2, r1)
            r1 = r0
            r2 = r1
            r3 = r2
        L49:
            T0.e.f2896h = r0
            T0.e.f2895g = r1
            T0.e.f2897i = r3
            T0.e.f2898j = r2
            return
    }

    @Override // i0.c
    public final android.graphics.Typeface m(android.content.Context r12, W0.d[] r13) {
            r11 = this;
            r0 = 0
            java.lang.reflect.Constructor r1 = T0.e.f2896h     // Catch: java.lang.Throwable -> L8
            java.lang.Object r1 = r1.newInstance(r0)     // Catch: java.lang.Throwable -> L8
            goto L9
        L8:
            r1 = r0
        L9:
            if (r1 != 0) goto Lc
            return r0
        Lc:
            j.H r2 = new j.H
            r3 = 0
            r2.<init>(r3)
            int r4 = r13.length
            r5 = r3
        L14:
            if (r5 >= r4) goto L56
            r6 = r13[r5]
            android.net.Uri r7 = r6.f3034a
            java.lang.Object r8 = r2.get(r7)
            java.nio.ByteBuffer r8 = (java.nio.ByteBuffer) r8
            if (r8 != 0) goto L29
            java.nio.MappedByteBuffer r8 = F1.a.S(r12, r7)
            r2.put(r7, r8)
        L29:
            if (r8 != 0) goto L2c
            return r0
        L2c:
            int r7 = r6.f3035b
            int r9 = r6.f3036c
            boolean r6 = r6.f3037d
            java.lang.reflect.Method r10 = T0.e.f2897i     // Catch: java.lang.Throwable -> L4f
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L4f
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L4f
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch: java.lang.Throwable -> L4f
            java.lang.Object[] r6 = new java.lang.Object[]{r8, r7, r0, r9, r6}     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r6 = r10.invoke(r1, r6)     // Catch: java.lang.Throwable -> L4f
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.lang.Throwable -> L4f
            boolean r6 = r6.booleanValue()     // Catch: java.lang.Throwable -> L4f
            goto L50
        L4f:
            r6 = r3
        L50:
            if (r6 != 0) goto L53
            return r0
        L53:
            int r5 = r5 + 1
            goto L14
        L56:
            java.lang.Class r12 = T0.e.f2895g     // Catch: java.lang.Throwable -> L6d
            r13 = 1
            java.lang.Object r12 = java.lang.reflect.Array.newInstance(r12, r13)     // Catch: java.lang.Throwable -> L6d
            java.lang.reflect.Array.set(r12, r3, r1)     // Catch: java.lang.Throwable -> L6d
            java.lang.reflect.Method r13 = T0.e.f2898j     // Catch: java.lang.Throwable -> L6d
            java.lang.Object[] r12 = new java.lang.Object[]{r12}     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r12 = r13.invoke(r0, r12)     // Catch: java.lang.Throwable -> L6d
            android.graphics.Typeface r12 = (android.graphics.Typeface) r12     // Catch: java.lang.Throwable -> L6d
            goto L6e
        L6d:
            r12 = r0
        L6e:
            if (r12 != 0) goto L71
            return r0
        L71:
            android.graphics.Typeface r12 = android.graphics.Typeface.create(r12, r3)
            return r12
    }
}
