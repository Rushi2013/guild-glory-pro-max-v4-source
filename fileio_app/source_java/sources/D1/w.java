package D1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class w {
    public static java.util.Collection a(java.util.LinkedHashSet r1) {
            boolean r0 = r1 instanceof E1.a
            if (r0 == 0) goto L10
            boolean r0 = r1 instanceof E1.b
            if (r0 == 0) goto L9
            goto L10
        L9:
            java.lang.String r0 = "kotlin.collections.MutableCollection"
            f(r1, r0)
            r1 = 0
            throw r1
        L10:
            return r1
    }

    public static java.util.List b(java.lang.Object r1) {
            boolean r0 = r1 instanceof E1.a
            if (r0 == 0) goto L10
            boolean r0 = r1 instanceof E1.c
            if (r0 == 0) goto L9
            goto L10
        L9:
            java.lang.String r0 = "kotlin.collections.MutableList"
            f(r1, r0)
            r1 = 0
            throw r1
        L10:
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.ClassCastException -> L13
            return r1
        L13:
            r1 = move-exception
            java.lang.Class<D1.w> r0 = D1.w.class
            java.lang.String r0 = r0.getName()
            D1.i.g(r1, r0)
            throw r1
    }

    public static java.util.Map c(java.lang.Object r1) {
            boolean r0 = r1 instanceof E1.a
            if (r0 == 0) goto L10
            boolean r0 = r1 instanceof E1.d
            if (r0 == 0) goto L9
            goto L10
        L9:
            java.lang.String r0 = "kotlin.collections.MutableMap"
            f(r1, r0)
            r1 = 0
            throw r1
        L10:
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.ClassCastException -> L13
            return r1
        L13:
            r1 = move-exception
            java.lang.Class<D1.w> r0 = D1.w.class
            java.lang.String r0 = r0.getName()
            D1.i.g(r1, r0)
            throw r1
    }

    public static void d(int r2, java.lang.Object r3) {
            if (r3 == 0) goto L1c
            boolean r0 = e(r2, r3)
            if (r0 == 0) goto L9
            goto L1c
        L9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "kotlin.jvm.functions.Function"
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            f(r3, r2)
            r2 = 0
            throw r2
        L1c:
            return
    }

    public static boolean e(int r3, java.lang.Object r4) {
            boolean r0 = r4 instanceof r1.InterfaceC0861c
            r1 = 0
            if (r0 == 0) goto Lb9
            boolean r0 = r4 instanceof kotlin.jvm.internal.FunctionBase
            r2 = 1
            if (r0 == 0) goto L12
            kotlin.jvm.internal.FunctionBase r4 = (kotlin.jvm.internal.FunctionBase) r4
            int r4 = r4.getArity()
            goto Lb6
        L12:
            boolean r0 = r4 instanceof kotlin.jvm.functions.Function0
            if (r0 == 0) goto L19
            r4 = r1
            goto Lb6
        L19:
            boolean r0 = r4 instanceof kotlin.jvm.functions.Function1
            if (r0 == 0) goto L20
            r4 = r2
            goto Lb6
        L20:
            boolean r0 = r4 instanceof kotlin.jvm.functions.Function2
            if (r0 == 0) goto L27
            r4 = 2
            goto Lb6
        L27:
            boolean r0 = r4 instanceof kotlin.jvm.functions.Function3
            if (r0 == 0) goto L2e
            r4 = 3
            goto Lb6
        L2e:
            boolean r0 = r4 instanceof kotlin.jvm.functions.Function4
            if (r0 == 0) goto L35
            r4 = 4
            goto Lb6
        L35:
            boolean r0 = r4 instanceof kotlin.jvm.functions.Function5
            if (r0 == 0) goto L3c
            r4 = 5
            goto Lb6
        L3c:
            boolean r0 = r4 instanceof kotlin.jvm.functions.Function6
            if (r0 == 0) goto L43
            r4 = 6
            goto Lb6
        L43:
            boolean r0 = r4 instanceof kotlin.jvm.functions.Function7
            if (r0 == 0) goto L4a
            r4 = 7
            goto Lb6
        L4a:
            boolean r0 = r4 instanceof kotlin.jvm.functions.Function8
            if (r0 == 0) goto L52
            r4 = 8
            goto Lb6
        L52:
            boolean r0 = r4 instanceof kotlin.jvm.functions.Function9
            if (r0 == 0) goto L5a
            r4 = 9
            goto Lb6
        L5a:
            boolean r0 = r4 instanceof kotlin.jvm.functions.Function10
            if (r0 == 0) goto L61
            r4 = 10
            goto Lb6
        L61:
            boolean r0 = r4 instanceof kotlin.jvm.functions.Function11
            if (r0 == 0) goto L68
            r4 = 11
            goto Lb6
        L68:
            boolean r0 = r4 instanceof kotlin.jvm.functions.Function12
            if (r0 == 0) goto L6f
            r4 = 12
            goto Lb6
        L6f:
            boolean r0 = r4 instanceof kotlin.jvm.functions.Function13
            if (r0 == 0) goto L76
            r4 = 13
            goto Lb6
        L76:
            boolean r0 = r4 instanceof kotlin.jvm.functions.Function14
            if (r0 == 0) goto L7d
            r4 = 14
            goto Lb6
        L7d:
            boolean r0 = r4 instanceof kotlin.jvm.functions.Function15
            if (r0 == 0) goto L84
            r4 = 15
            goto Lb6
        L84:
            boolean r0 = r4 instanceof kotlin.jvm.functions.Function16
            if (r0 == 0) goto L8b
            r4 = 16
            goto Lb6
        L8b:
            boolean r0 = r4 instanceof kotlin.jvm.functions.Function17
            if (r0 == 0) goto L92
            r4 = 17
            goto Lb6
        L92:
            boolean r0 = r4 instanceof kotlin.jvm.functions.Function18
            if (r0 == 0) goto L99
            r4 = 18
            goto Lb6
        L99:
            boolean r0 = r4 instanceof kotlin.jvm.functions.Function19
            if (r0 == 0) goto La0
            r4 = 19
            goto Lb6
        La0:
            boolean r0 = r4 instanceof kotlin.jvm.functions.Function20
            if (r0 == 0) goto La7
            r4 = 20
            goto Lb6
        La7:
            boolean r0 = r4 instanceof kotlin.jvm.functions.Function21
            if (r0 == 0) goto Lae
            r4 = 21
            goto Lb6
        Lae:
            boolean r4 = r4 instanceof kotlin.jvm.functions.Function22
            if (r4 == 0) goto Lb5
            r4 = 22
            goto Lb6
        Lb5:
            r4 = -1
        Lb6:
            if (r4 != r3) goto Lb9
            r1 = r2
        Lb9:
            return r1
    }

    public static void f(java.lang.Object r1, java.lang.String r2) {
            if (r1 != 0) goto L5
            java.lang.String r1 = "null"
            goto Ld
        L5:
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
        Ld:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = " cannot be cast to "
            r0.append(r1)
            r0.append(r2)
            java.lang.String r1 = r0.toString()
            java.lang.ClassCastException r2 = new java.lang.ClassCastException
            r2.<init>(r1)
            java.lang.Class<D1.w> r1 = D1.w.class
            java.lang.String r1 = r1.getName()
            D1.i.g(r2, r1)
            throw r2
    }
}
