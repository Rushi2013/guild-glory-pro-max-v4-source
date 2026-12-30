package androidx.lifecycle;
/* renamed from: androidx.lifecycle.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0242b {

    /* renamed from: a  reason: collision with root package name */
    public final java.util.HashMap f3655a;

    /* renamed from: b  reason: collision with root package name */
    public final java.util.HashMap f3656b;

    public C0242b(java.util.HashMap r5) {
            r4 = this;
            r4.<init>()
            r4.f3656b = r5
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r4.f3655a = r0
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L14:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L44
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getValue()
            androidx.lifecycle.n r1 = (androidx.lifecycle.EnumC0254n) r1
            java.util.HashMap r2 = r4.f3655a
            java.lang.Object r2 = r2.get(r1)
            java.util.List r2 = (java.util.List) r2
            if (r2 != 0) goto L3a
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.HashMap r3 = r4.f3655a
            r3.put(r1, r2)
        L3a:
            java.lang.Object r0 = r0.getKey()
            androidx.lifecycle.c r0 = (androidx.lifecycle.C0243c) r0
            r2.add(r0)
            goto L14
        L44:
            return
    }

    public static void a(java.util.List r5, androidx.lifecycle.InterfaceC0260u r6, androidx.lifecycle.EnumC0254n r7, androidx.lifecycle.InterfaceC0259t r8) {
            if (r5 == 0) goto L4c
            int r0 = r5.size()
            r1 = 1
            int r0 = r0 - r1
        L8:
            if (r0 < 0) goto L4c
            java.lang.Object r2 = r5.get(r0)
            androidx.lifecycle.c r2 = (androidx.lifecycle.C0243c) r2
            r2.getClass()
            int r3 = r2.f3657a     // Catch: java.lang.IllegalAccessException -> L27 java.lang.reflect.InvocationTargetException -> L29
            java.lang.reflect.Method r2 = r2.f3658b
            if (r3 == 0) goto L33
            if (r3 == r1) goto L2b
            r4 = 2
            if (r3 == r4) goto L1f
            goto L37
        L1f:
            java.lang.Object[] r3 = new java.lang.Object[]{r6, r7}     // Catch: java.lang.IllegalAccessException -> L27 java.lang.reflect.InvocationTargetException -> L29
            r2.invoke(r8, r3)     // Catch: java.lang.IllegalAccessException -> L27 java.lang.reflect.InvocationTargetException -> L29
            goto L37
        L27:
            r5 = move-exception
            goto L3a
        L29:
            r5 = move-exception
            goto L40
        L2b:
            java.lang.Object[] r3 = new java.lang.Object[]{r6}     // Catch: java.lang.IllegalAccessException -> L27 java.lang.reflect.InvocationTargetException -> L29
            r2.invoke(r8, r3)     // Catch: java.lang.IllegalAccessException -> L27 java.lang.reflect.InvocationTargetException -> L29
            goto L37
        L33:
            r3 = 0
            r2.invoke(r8, r3)     // Catch: java.lang.IllegalAccessException -> L27 java.lang.reflect.InvocationTargetException -> L29
        L37:
            int r0 = r0 + (-1)
            goto L8
        L3a:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            r6.<init>(r5)
            throw r6
        L40:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.String r7 = "Failed to call observer method"
            java.lang.Throwable r5 = r5.getCause()
            r6.<init>(r7, r5)
            throw r6
        L4c:
            return
    }
}
