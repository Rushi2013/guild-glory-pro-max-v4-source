package D1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class i {
    public static boolean a(java.lang.Object r0, java.lang.Object r1) {
            if (r0 != 0) goto L8
            if (r1 != 0) goto L6
            r0 = 1
            goto Lc
        L6:
            r0 = 0
            goto Lc
        L8:
            boolean r0 = r0.equals(r1)
        Lc:
            return r0
    }

    public static void b(java.lang.Object r1) {
            if (r1 == 0) goto L3
            return
        L3:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            r1.<init>()
            java.lang.Class<D1.i> r0 = D1.i.class
            java.lang.String r0 = r0.getName()
            g(r1, r0)
            throw r1
    }

    public static void c(java.lang.Object r0, java.lang.String r1) {
            if (r0 == 0) goto L3
            return
        L3:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r1)
            java.lang.Class<D1.i> r1 = D1.i.class
            java.lang.String r1 = r1.getName()
            g(r0, r1)
            throw r0
    }

    public static void d(java.lang.Object r1, java.lang.String r2) {
            if (r1 == 0) goto L3
            return
        L3:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = " must not be null"
            java.lang.String r2 = r2.concat(r0)
            r1.<init>(r2)
            java.lang.Class<D1.i> r2 = D1.i.class
            java.lang.String r2 = r2.getName()
            g(r1, r2)
            throw r1
    }

    public static void e(java.lang.Object r5, java.lang.String r6) {
            if (r5 != 0) goto L64
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.StackTraceElement[] r0 = r0.getStackTrace()
            java.lang.Class<D1.i> r1 = D1.i.class
            java.lang.String r2 = r1.getName()
            r3 = 0
        L13:
            r4 = r0[r3]
            java.lang.String r4 = r4.getClassName()
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L22
            int r3 = r3 + 1
            goto L13
        L22:
            r4 = r0[r3]
            java.lang.String r4 = r4.getClassName()
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L31
            int r3 = r3 + 1
            goto L22
        L31:
            r0 = r0[r3]
            java.lang.String r2 = r0.getClassName()
            java.lang.String r0 = r0.getMethodName()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Parameter specified as non-null is null: method "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = "."
            r3.append(r2)
            r3.append(r0)
            java.lang.String r0 = ", parameter "
            r3.append(r0)
            r3.append(r6)
            java.lang.String r6 = r3.toString()
            r5.<init>(r6)
            java.lang.String r6 = r1.getName()
            g(r5, r6)
            throw r5
        L64:
            return
    }

    public static int f(int r0, int r1) {
            if (r0 >= r1) goto L4
            r0 = -1
            goto L9
        L4:
            if (r0 != r1) goto L8
            r0 = 0
            goto L9
        L8:
            r0 = 1
        L9:
            return r0
    }

    public static void g(java.lang.RuntimeException r5, java.lang.String r6) {
            java.lang.StackTraceElement[] r0 = r5.getStackTrace()
            int r1 = r0.length
            r2 = -1
            r3 = 0
        L7:
            if (r3 >= r1) goto L19
            r4 = r0[r3]
            java.lang.String r4 = r4.getClassName()
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L16
            r2 = r3
        L16:
            int r3 = r3 + 1
            goto L7
        L19:
            int r2 = r2 + 1
            java.lang.Object[] r6 = java.util.Arrays.copyOfRange(r0, r2, r1)
            java.lang.StackTraceElement[] r6 = (java.lang.StackTraceElement[]) r6
            r5.setStackTrace(r6)
            return
    }

    public static void h(java.lang.String r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "lateinit property "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = " has not been initialized"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            M1.o r0 = new M1.o
            r0.<init>(r2)
            java.lang.Class<D1.i> r2 = D1.i.class
            java.lang.String r2 = r2.getName()
            g(r0, r2)
            throw r0
    }
}
