package s1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class l extends s1.r {
    public static double N(java.util.ArrayList r5) {
            java.util.Iterator r5 = r5.iterator()
            r0 = 0
            r2 = 0
        L7:
            boolean r3 = r5.hasNext()
            if (r3 == 0) goto L26
            java.lang.Object r3 = r5.next()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            double r3 = (double) r3
            double r0 = r0 + r3
            int r2 = r2 + 1
            if (r2 < 0) goto L1e
            goto L7
        L1e:
            java.lang.ArithmeticException r5 = new java.lang.ArithmeticException
            java.lang.String r0 = "Count overflow has happened."
            r5.<init>(r0)
            throw r5
        L26:
            if (r2 != 0) goto L2b
            r0 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            goto L2d
        L2b:
            double r2 = (double) r2
            double r0 = r0 / r2
        L2d:
            return r0
    }

    public static boolean O(java.lang.Iterable r3, java.lang.Object r4) {
            java.lang.String r0 = "<this>"
            D1.i.e(r3, r0)
            boolean r0 = r3 instanceof java.util.Collection
            if (r0 == 0) goto L10
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.contains(r4)
            return r3
        L10:
            boolean r0 = r3 instanceof java.util.List
            r1 = 0
            if (r0 == 0) goto L1c
            java.util.List r3 = (java.util.List) r3
            int r3 = r3.indexOf(r4)
            goto L3e
        L1c:
            java.util.Iterator r3 = r3.iterator()
            r0 = r1
        L21:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L3d
            java.lang.Object r2 = r3.next()
            if (r0 < 0) goto L38
            boolean r2 = D1.i.a(r4, r2)
            if (r2 == 0) goto L35
            r3 = r0
            goto L3e
        L35:
            int r0 = r0 + 1
            goto L21
        L38:
            s1.m.J()
            r3 = 0
            throw r3
        L3d:
            r3 = -1
        L3e:
            if (r3 < 0) goto L41
            r1 = 1
        L41:
            return r1
    }

    public static java.lang.Object P(java.util.List r1) {
            java.lang.String r0 = "<this>"
            D1.i.e(r1, r0)
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L11
            r0 = 0
            java.lang.Object r1 = r1.get(r0)
            return r1
        L11:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r0 = "List is empty."
            r1.<init>(r0)
            throw r1
    }

    public static java.lang.Object Q(java.util.List r1) {
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L8
            r1 = 0
            goto Ld
        L8:
            r0 = 0
            java.lang.Object r1 = r1.get(r0)
        Ld:
            return r1
    }

    public static java.lang.Object R(int r1, java.util.List r2) {
            if (r1 < 0) goto Ld
            int r0 = r2.size()
            if (r1 >= r0) goto Ld
            java.lang.Object r1 = r2.get(r1)
            goto Le
        Ld:
            r1 = 0
        Le:
            return r1
    }

    public static final void S(java.lang.Iterable r2, java.lang.StringBuilder r3, java.lang.CharSequence r4, java.lang.CharSequence r5, java.lang.CharSequence r6, int r7, java.lang.CharSequence r8, kotlin.jvm.functions.Function1 r9) {
            java.lang.String r0 = "<this>"
            D1.i.e(r2, r0)
            java.lang.String r0 = "separator"
            D1.i.e(r4, r0)
            java.lang.String r0 = "prefix"
            D1.i.e(r5, r0)
            java.lang.String r0 = "postfix"
            D1.i.e(r6, r0)
            java.lang.String r0 = "truncated"
            D1.i.e(r8, r0)
            r3.append(r5)
            java.util.Iterator r2 = r2.iterator()
            r5 = 0
        L21:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L66
            java.lang.Object r0 = r2.next()
            int r5 = r5 + 1
            r1 = 1
            if (r5 <= r1) goto L33
            r3.append(r4)
        L33:
            if (r7 < 0) goto L37
            if (r5 > r7) goto L66
        L37:
            if (r9 == 0) goto L43
            java.lang.Object r0 = r9.invoke(r0)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r3.append(r0)
            goto L21
        L43:
            if (r0 != 0) goto L46
            goto L48
        L46:
            boolean r1 = r0 instanceof java.lang.CharSequence
        L48:
            if (r1 == 0) goto L50
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r3.append(r0)
            goto L21
        L50:
            boolean r1 = r0 instanceof java.lang.Character
            if (r1 == 0) goto L5e
            java.lang.Character r0 = (java.lang.Character) r0
            char r0 = r0.charValue()
            r3.append(r0)
            goto L21
        L5e:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r3.append(r0)
            goto L21
        L66:
            if (r7 < 0) goto L6d
            if (r5 <= r7) goto L6d
            r3.append(r8)
        L6d:
            r3.append(r6)
            return
    }

    public static /* synthetic */ void T(java.util.List r8, java.lang.StringBuilder r9, A.C0027y r10, int r11) {
            r11 = r11 & 64
            if (r11 == 0) goto L5
            r10 = 0
        L5:
            r7 = r10
            java.lang.String r2 = "\n"
            java.lang.String r4 = ""
            r5 = -1
            java.lang.String r6 = "..."
            r0 = r8
            r1 = r9
            r3 = r4
            S(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static java.lang.String U(java.lang.Iterable r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, kotlin.jvm.functions.Function1 r12, int r13) {
            r0 = r13 & 1
            if (r0 == 0) goto L6
            java.lang.String r9 = ", "
        L6:
            r2 = r9
            r9 = r13 & 2
            java.lang.String r0 = ""
            if (r9 == 0) goto Lf
            r3 = r0
            goto L10
        Lf:
            r3 = r10
        L10:
            r9 = r13 & 4
            if (r9 == 0) goto L16
            r4 = r0
            goto L17
        L16:
            r4 = r11
        L17:
            r9 = r13 & 32
            if (r9 == 0) goto L1c
            r12 = 0
        L1c:
            r7 = r12
            java.lang.String r9 = "<this>"
            D1.i.e(r8, r9)
            java.lang.String r9 = "separator"
            D1.i.e(r2, r9)
            java.lang.String r9 = "prefix"
            D1.i.e(r3, r9)
            java.lang.String r9 = "postfix"
            D1.i.e(r4, r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r5 = -1
            java.lang.String r6 = "..."
            r0 = r8
            r1 = r9
            S(r0, r1, r2, r3, r4, r5, r6, r7)
            java.lang.String r8 = r9.toString()
            java.lang.String r9 = "toString(...)"
            D1.i.d(r8, r9)
            return r8
    }

    public static java.lang.Object V(java.util.List r1) {
            java.lang.String r0 = "<this>"
            D1.i.e(r1, r0)
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L14
            int r0 = s1.m.G(r1)
            java.lang.Object r1 = r1.get(r0)
            return r1
        L14:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r0 = "List is empty."
            r1.<init>(r0)
            throw r1
    }

    public static java.lang.Object W(java.util.List r1) {
            java.lang.String r0 = "<this>"
            D1.i.e(r1, r0)
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Ld
            r1 = 0
            goto L17
        Ld:
            int r0 = r1.size()
            int r0 = r0 + (-1)
            java.lang.Object r1 = r1.get(r0)
        L17:
            return r1
    }

    public static java.lang.Comparable X(java.lang.Iterable r3) {
            java.util.Iterator r3 = r3.iterator()
            boolean r0 = r3.hasNext()
            if (r0 != 0) goto Lc
            r3 = 0
            return r3
        Lc:
            java.lang.Object r0 = r3.next()
            java.lang.Comparable r0 = (java.lang.Comparable) r0
        L12:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L26
            java.lang.Object r1 = r3.next()
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            int r2 = r0.compareTo(r1)
            if (r2 <= 0) goto L12
            r0 = r1
            goto L12
        L26:
            return r0
    }

    public static java.util.ArrayList Y(java.util.Collection r3, java.lang.Iterable r4) {
            java.lang.String r0 = "<this>"
            D1.i.e(r3, r0)
            java.lang.String r0 = "elements"
            D1.i.e(r4, r0)
            boolean r0 = r4 instanceof java.util.Collection
            if (r0 == 0) goto L25
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r3.size()
            java.util.Collection r4 = (java.util.Collection) r4
            int r2 = r4.size()
            int r2 = r2 + r1
            r0.<init>(r2)
            r0.addAll(r3)
            r0.addAll(r4)
            return r0
        L25:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r3)
            s1.r.M(r4, r0)
            return r0
    }

    public static java.util.ArrayList Z(java.util.List r2, java.io.Serializable r3) {
            java.lang.String r0 = "<this>"
            D1.i.e(r2, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r2.size()
            int r1 = r1 + 1
            r0.<init>(r1)
            r0.addAll(r2)
            r0.add(r3)
            return r0
    }

    public static java.util.List a0(java.util.ArrayList r3) {
            int r0 = r3.size()
            r1 = 1
            if (r0 > r1) goto Lc
            java.util.List r3 = d0(r3)
            return r3
        Lc:
            r0 = 0
            java.lang.Comparable[] r0 = new java.lang.Comparable[r0]
            java.lang.Object[] r3 = r3.toArray(r0)
            r0 = r3
            java.lang.Comparable[] r0 = (java.lang.Comparable[]) r0
            java.lang.String r2 = "<this>"
            D1.i.e(r0, r2)
            int r2 = r0.length
            if (r2 <= r1) goto L21
            java.util.Arrays.sort(r0)
        L21:
            java.util.List r3 = s1.k.q0(r3)
            return r3
    }

    public static java.util.List b0(int r3, java.util.List r4) {
            if (r3 < 0) goto L49
            if (r3 != 0) goto L7
            s1.t r3 = s1.t.f7169d
            return r3
        L7:
            int r0 = r4.size()
            if (r3 < r0) goto L12
            java.util.List r3 = d0(r4)
            return r3
        L12:
            r1 = 1
            if (r3 != r1) goto L1e
            java.lang.Object r3 = V(r4)
            java.util.List r3 = Y.f.v(r3)
            return r3
        L1e:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r3)
            boolean r2 = r4 instanceof java.util.RandomAccess
            if (r2 == 0) goto L35
            int r3 = r0 - r3
        L29:
            if (r3 >= r0) goto L48
            java.lang.Object r2 = r4.get(r3)
            r1.add(r2)
            int r3 = r3 + 1
            goto L29
        L35:
            int r0 = r0 - r3
            java.util.ListIterator r3 = r4.listIterator(r0)
        L3a:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L48
            java.lang.Object r4 = r3.next()
            r1.add(r4)
            goto L3a
        L48:
            return r1
        L49:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "Requested element count "
            r4.<init>(r0)
            r4.append(r3)
            java.lang.String r3 = " is less than zero."
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public static final void c0(java.lang.Iterable r1, java.util.AbstractCollection r2) {
            java.lang.String r0 = "<this>"
            D1.i.e(r1, r0)
            java.util.Iterator r1 = r1.iterator()
        L9:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L17
            java.lang.Object r0 = r1.next()
            r2.add(r0)
            goto L9
        L17:
            return
    }

    public static java.util.List d0(java.lang.Iterable r5) {
            java.lang.String r0 = "<this>"
            D1.i.e(r5, r0)
            boolean r0 = r5 instanceof java.util.Collection
            s1.t r1 = s1.t.f7169d
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L35
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            int r4 = r0.size()
            if (r4 == 0) goto L34
            if (r4 == r3) goto L1d
            java.util.ArrayList r1 = e0(r0)
            goto L34
        L1d:
            boolean r0 = r5 instanceof java.util.List
            if (r0 == 0) goto L28
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r5 = r5.get(r2)
            goto L30
        L28:
            java.util.Iterator r5 = r5.iterator()
            java.lang.Object r5 = r5.next()
        L30:
            java.util.List r1 = Y.f.v(r5)
        L34:
            return r1
        L35:
            if (r0 == 0) goto L3e
            java.util.Collection r5 = (java.util.Collection) r5
            java.util.ArrayList r5 = e0(r5)
            goto L47
        L3e:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            c0(r5, r0)
            r5 = r0
        L47:
            int r0 = r5.size()
            if (r0 == 0) goto L59
            if (r0 == r3) goto L51
            r1 = r5
            goto L59
        L51:
            java.lang.Object r5 = r5.get(r2)
            java.util.List r1 = Y.f.v(r5)
        L59:
            return r1
    }

    public static java.util.ArrayList e0(java.util.Collection r1) {
            java.lang.String r0 = "<this>"
            D1.i.e(r1, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r1)
            return r0
    }

    public static java.util.Set f0(java.util.ArrayList r2) {
            s1.v r0 = s1.v.f7171d
            int r1 = r2.size()
            if (r1 == 0) goto L2a
            r0 = 1
            if (r1 == r0) goto L1c
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            int r1 = r2.size()
            int r1 = s1.w.L(r1)
            r0.<init>(r1)
            c0(r2, r0)
            goto L2a
        L1c:
            r0 = 0
            java.lang.Object r2 = r2.get(r0)
            java.util.Set r0 = java.util.Collections.singleton(r2)
            java.lang.String r2 = "singleton(...)"
            D1.i.d(r0, r2)
        L2a:
            return r0
    }
}
