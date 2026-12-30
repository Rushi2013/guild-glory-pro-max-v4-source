package f1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static final G.AbstractC0114p0 f4166a = null;

    static {
            r0 = 0
            java.lang.Class<androidx.lifecycle.u> r1 = androidx.lifecycle.InterfaceC0260u.class
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch: java.lang.Throwable -> L29
            D1.i.b(r1)     // Catch: java.lang.Throwable -> L29
            java.lang.String r2 = "androidx.compose.ui.platform.AndroidCompositionLocals_androidKt"
            java.lang.String r3 = "getLocalLifecycleOwner"
            java.lang.Class r1 = r1.loadClass(r2)     // Catch: java.lang.Throwable -> L29
            java.lang.reflect.Method r1 = r1.getMethod(r3, r0)     // Catch: java.lang.Throwable -> L29
            java.lang.annotation.Annotation[] r2 = r1.getAnnotations()     // Catch: java.lang.Throwable -> L29
            int r3 = r2.length     // Catch: java.lang.Throwable -> L29
            r4 = 0
        L1c:
            if (r4 >= r3) goto L2b
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L29
            boolean r5 = r5 instanceof r1.InterfaceC0859a     // Catch: java.lang.Throwable -> L29
            if (r5 == 0) goto L26
        L24:
            r1 = r0
            goto L3a
        L26:
            int r4 = r4 + 1
            goto L1c
        L29:
            r1 = move-exception
            goto L36
        L2b:
            java.lang.Object r1 = r1.invoke(r0, r0)     // Catch: java.lang.Throwable -> L29
            boolean r2 = r1 instanceof G.AbstractC0114p0     // Catch: java.lang.Throwable -> L29
            if (r2 == 0) goto L24
            G.p0 r1 = (G.AbstractC0114p0) r1     // Catch: java.lang.Throwable -> L29
            goto L3a
        L36:
            r1.i r1 = Y.d.O(r1)
        L3a:
            boolean r2 = r1 instanceof r1.C0867i
            if (r2 == 0) goto L3f
            goto L40
        L3f:
            r0 = r1
        L40:
            G.p0 r0 = (G.AbstractC0114p0) r0
            if (r0 != 0) goto L4c
            f1.a r0 = f1.C0348a.f4165e
            G.T0 r1 = new G.T0
            r1.<init>(r0)
            r0 = r1
        L4c:
            f1.b.f4166a = r0
            return
    }
}
