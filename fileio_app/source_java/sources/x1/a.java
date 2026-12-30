package x1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class a implements v1.d, x1.d, java.io.Serializable {

    /* renamed from: d  reason: collision with root package name */
    public final v1.d f7890d;

    public a(v1.d r1) {
            r0 = this;
            r0.<init>()
            r0.f7890d = r1
            return
    }

    public v1.d b(java.lang.Object r1, v1.d r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "create(Any?;Continuation) has not been overridden"
            r1.<init>(r2)
            throw r1
    }

    public java.lang.StackTraceElement c() {
            r8 = this;
            java.lang.Class r0 = r8.getClass()
            java.lang.Class<x1.e> r1 = x1.e.class
            java.lang.annotation.Annotation r0 = r0.getAnnotation(r1)
            x1.e r0 = (x1.e) r0
            r1 = 0
            if (r0 != 0) goto L11
            goto Led
        L11:
            int r2 = r0.v()
            r3 = 1
            if (r2 > r3) goto Lee
            r2 = -1
            java.lang.Class r4 = r8.getClass()     // Catch: java.lang.Exception -> L3c
            java.lang.String r5 = "label"
            java.lang.reflect.Field r4 = r4.getDeclaredField(r5)     // Catch: java.lang.Exception -> L3c
            r4.setAccessible(r3)     // Catch: java.lang.Exception -> L3c
            java.lang.Object r4 = r4.get(r8)     // Catch: java.lang.Exception -> L3c
            boolean r5 = r4 instanceof java.lang.Integer     // Catch: java.lang.Exception -> L3c
            if (r5 == 0) goto L31
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Exception -> L3c
            goto L32
        L31:
            r4 = r1
        L32:
            if (r4 == 0) goto L39
            int r4 = r4.intValue()     // Catch: java.lang.Exception -> L3c
            goto L3a
        L39:
            r4 = 0
        L3a:
            int r4 = r4 - r3
            goto L3d
        L3c:
            r4 = r2
        L3d:
            if (r4 >= 0) goto L40
            goto L46
        L40:
            int[] r2 = r0.l()
            r2 = r2[r4]
        L46:
            F0.n r3 = x1.f.f7895b
            F0.n r4 = x1.f.f7894a
            if (r3 != 0) goto L88
            java.lang.Class<java.lang.Class> r3 = java.lang.Class.class
            java.lang.String r5 = "getModule"
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r5, r1)     // Catch: java.lang.Exception -> L85
            java.lang.Class r5 = r8.getClass()     // Catch: java.lang.Exception -> L85
            java.lang.ClassLoader r5 = r5.getClassLoader()     // Catch: java.lang.Exception -> L85
            java.lang.String r6 = "java.lang.Module"
            java.lang.Class r5 = r5.loadClass(r6)     // Catch: java.lang.Exception -> L85
            java.lang.String r6 = "getDescriptor"
            java.lang.reflect.Method r5 = r5.getDeclaredMethod(r6, r1)     // Catch: java.lang.Exception -> L85
            java.lang.Class r6 = r8.getClass()     // Catch: java.lang.Exception -> L85
            java.lang.ClassLoader r6 = r6.getClassLoader()     // Catch: java.lang.Exception -> L85
            java.lang.String r7 = "java.lang.module.ModuleDescriptor"
            java.lang.Class r6 = r6.loadClass(r7)     // Catch: java.lang.Exception -> L85
            java.lang.String r7 = "name"
            java.lang.reflect.Method r6 = r6.getDeclaredMethod(r7, r1)     // Catch: java.lang.Exception -> L85
            F0.n r7 = new F0.n     // Catch: java.lang.Exception -> L85
            r7.<init>(r3, r5, r6)     // Catch: java.lang.Exception -> L85
            x1.f.f7895b = r7     // Catch: java.lang.Exception -> L85
            r3 = r7
            goto L88
        L85:
            x1.f.f7895b = r4
            r3 = r4
        L88:
            if (r3 != r4) goto L8b
            goto Lc0
        L8b:
            java.lang.Object r4 = r3.f1269b
            java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4
            if (r4 == 0) goto L9a
            java.lang.Class r5 = r8.getClass()
            java.lang.Object r4 = r4.invoke(r5, r1)
            goto L9b
        L9a:
            r4 = r1
        L9b:
            if (r4 != 0) goto L9e
            goto Lc0
        L9e:
            java.lang.Object r5 = r3.f1268a
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5
            if (r5 == 0) goto La9
            java.lang.Object r4 = r5.invoke(r4, r1)
            goto Laa
        La9:
            r4 = r1
        Laa:
            if (r4 != 0) goto Lad
            goto Lc0
        Lad:
            java.lang.Object r3 = r3.f1270c
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3
            if (r3 == 0) goto Lb8
            java.lang.Object r3 = r3.invoke(r4, r1)
            goto Lb9
        Lb8:
            r3 = r1
        Lb9:
            boolean r4 = r3 instanceof java.lang.String
            if (r4 == 0) goto Lc0
            r1 = r3
            java.lang.String r1 = (java.lang.String) r1
        Lc0:
            if (r1 != 0) goto Lc7
            java.lang.String r1 = r0.c()
            goto Ldf
        Lc7:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            r1 = 47
            r3.append(r1)
            java.lang.String r1 = r0.c()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
        Ldf:
            java.lang.StackTraceElement r3 = new java.lang.StackTraceElement
            java.lang.String r4 = r0.m()
            java.lang.String r0 = r0.f()
            r3.<init>(r1, r4, r0, r2)
            r1 = r3
        Led:
            return r1
        Lee:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Debug metadata version mismatch. Expected: 1, got "
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r2 = ". Please update the Kotlin standard library."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public abstract java.lang.Object d(java.lang.Object r1);

    public void e() {
            r0 = this;
            return
    }

    public x1.d h() {
            r2 = this;
            v1.d r0 = r2.f7890d
            boolean r1 = r0 instanceof x1.d
            if (r1 == 0) goto L9
            x1.d r0 = (x1.d) r0
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    @Override // v1.d
    public final void r(java.lang.Object r4) {
            r3 = this;
            r0 = r3
        L1:
            x1.a r0 = (x1.a) r0
            v1.d r1 = r0.f7890d
            D1.i.b(r1)
            java.lang.Object r4 = r0.d(r4)     // Catch: java.lang.Throwable -> L11
            w1.a r2 = w1.a.f7763d     // Catch: java.lang.Throwable -> L11
            if (r4 != r2) goto L16
            return
        L11:
            r4 = move-exception
            r1.i r4 = Y.d.O(r4)
        L16:
            r0.e()
            boolean r0 = r1 instanceof x1.a
            if (r0 == 0) goto L1f
            r0 = r1
            goto L1
        L1f:
            r1.r(r4)
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Continuation at "
            r0.<init>(r1)
            java.lang.StackTraceElement r1 = r2.c()
            if (r1 == 0) goto Le
            goto L16
        Le:
            java.lang.Class r1 = r2.getClass()
            java.lang.String r1 = r1.getName()
        L16:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
