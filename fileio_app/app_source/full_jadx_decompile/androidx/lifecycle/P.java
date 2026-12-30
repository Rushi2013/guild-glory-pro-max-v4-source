package androidx.lifecycle;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class P extends androidx.lifecycle.S {

    /* renamed from: c  reason: collision with root package name */
    public static androidx.lifecycle.P f3644c;

    /* renamed from: d  reason: collision with root package name */
    public static final E0.a f3645d = null;

    /* renamed from: b  reason: collision with root package name */
    public final android.app.Application f3646b;

    static {
            E0.a r0 = new E0.a
            r1 = 12
            r0.<init>(r1)
            androidx.lifecycle.P.f3645d = r0
            return
    }

    public P(android.app.Application r1) {
            r0 = this;
            r0.<init>()
            r0.f3646b = r1
            return
    }

    @Override // androidx.lifecycle.S, androidx.lifecycle.Q
    public final androidx.lifecycle.O b(java.lang.Class r2) {
            r1 = this;
            android.app.Application r0 = r1.f3646b
            if (r0 == 0) goto L9
            androidx.lifecycle.O r2 = r1.d(r2, r0)
            return r2
        L9:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras)."
            r2.<init>(r0)
            throw r2
    }

    @Override // androidx.lifecycle.S, androidx.lifecycle.Q
    public final androidx.lifecycle.O c(java.lang.Class r2, g1.C0354c r3) {
            r1 = this;
            android.app.Application r0 = r1.f3646b
            if (r0 == 0) goto L9
            androidx.lifecycle.O r2 = r1.b(r2)
            goto L26
        L9:
            E0.a r0 = androidx.lifecycle.P.f3645d
            java.util.LinkedHashMap r3 = r3.f4169a
            java.lang.Object r3 = r3.get(r0)
            android.app.Application r3 = (android.app.Application) r3
            if (r3 == 0) goto L1a
            androidx.lifecycle.O r2 = r1.d(r2, r3)
            goto L26
        L1a:
            java.lang.Class<androidx.lifecycle.a> r3 = androidx.lifecycle.AbstractC0241a.class
            boolean r3 = r3.isAssignableFrom(r2)
            if (r3 != 0) goto L27
            androidx.lifecycle.O r2 = Y.f.p(r2)
        L26:
            return r2
        L27:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "CreationExtras must have an application by `APPLICATION_KEY`"
            r2.<init>(r3)
            throw r2
    }

    public final androidx.lifecycle.O d(java.lang.Class r4, android.app.Application r5) {
            r3 = this;
            java.lang.String r0 = "Cannot create an instance of "
            java.lang.Class<androidx.lifecycle.a> r1 = androidx.lifecycle.AbstractC0241a.class
            boolean r1 = r1.isAssignableFrom(r4)
            if (r1 == 0) goto L74
            java.lang.Class<android.app.Application> r1 = android.app.Application.class
            java.lang.Class[] r1 = new java.lang.Class[]{r1}     // Catch: java.lang.reflect.InvocationTargetException -> L24 java.lang.InstantiationException -> L26 java.lang.IllegalAccessException -> L28 java.lang.NoSuchMethodException -> L2a
            java.lang.reflect.Constructor r1 = r4.getConstructor(r1)     // Catch: java.lang.reflect.InvocationTargetException -> L24 java.lang.InstantiationException -> L26 java.lang.IllegalAccessException -> L28 java.lang.NoSuchMethodException -> L2a
            java.lang.Object[] r5 = new java.lang.Object[]{r5}     // Catch: java.lang.reflect.InvocationTargetException -> L24 java.lang.InstantiationException -> L26 java.lang.IllegalAccessException -> L28 java.lang.NoSuchMethodException -> L2a
            java.lang.Object r5 = r1.newInstance(r5)     // Catch: java.lang.reflect.InvocationTargetException -> L24 java.lang.InstantiationException -> L26 java.lang.IllegalAccessException -> L28 java.lang.NoSuchMethodException -> L2a
            androidx.lifecycle.O r5 = (androidx.lifecycle.O) r5     // Catch: java.lang.reflect.InvocationTargetException -> L24 java.lang.InstantiationException -> L26 java.lang.IllegalAccessException -> L28 java.lang.NoSuchMethodException -> L2a
            java.lang.String r4 = "{\n                try {\n…          }\n            }"
            D1.i.d(r5, r4)
            goto L78
        L24:
            r5 = move-exception
            goto L2c
        L26:
            r5 = move-exception
            goto L3e
        L28:
            r5 = move-exception
            goto L50
        L2a:
            r5 = move-exception
            goto L62
        L2c:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            r1.<init>(r4, r5)
            throw r1
        L3e:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            r1.<init>(r4, r5)
            throw r1
        L50:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            r1.<init>(r4, r5)
            throw r1
        L62:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            r1.<init>(r4, r5)
            throw r1
        L74:
            androidx.lifecycle.O r5 = Y.f.p(r4)
        L78:
            return r5
    }
}
