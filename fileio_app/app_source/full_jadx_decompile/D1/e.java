package D1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e implements J1.b, D1.d {

    /* renamed from: e  reason: collision with root package name */
    public static final java.util.Map f929e = null;

    /* renamed from: f  reason: collision with root package name */
    public static final java.util.HashMap f930f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final java.util.LinkedHashMap f931g = null;

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.Class f932d;

    static {
            java.lang.Class<kotlin.jvm.functions.Function19> r19 = kotlin.jvm.functions.Function19.class
            java.lang.Class<kotlin.jvm.functions.Function20> r20 = kotlin.jvm.functions.Function20.class
            java.lang.Class<kotlin.jvm.functions.Function0> r0 = kotlin.jvm.functions.Function0.class
            java.lang.Class<kotlin.jvm.functions.Function1> r1 = kotlin.jvm.functions.Function1.class
            java.lang.Class<kotlin.jvm.functions.Function2> r2 = kotlin.jvm.functions.Function2.class
            java.lang.Class<kotlin.jvm.functions.Function3> r3 = kotlin.jvm.functions.Function3.class
            java.lang.Class<kotlin.jvm.functions.Function4> r4 = kotlin.jvm.functions.Function4.class
            java.lang.Class<kotlin.jvm.functions.Function5> r5 = kotlin.jvm.functions.Function5.class
            java.lang.Class<kotlin.jvm.functions.Function6> r6 = kotlin.jvm.functions.Function6.class
            java.lang.Class<kotlin.jvm.functions.Function7> r7 = kotlin.jvm.functions.Function7.class
            java.lang.Class<kotlin.jvm.functions.Function8> r8 = kotlin.jvm.functions.Function8.class
            java.lang.Class<kotlin.jvm.functions.Function9> r9 = kotlin.jvm.functions.Function9.class
            java.lang.Class<kotlin.jvm.functions.Function10> r10 = kotlin.jvm.functions.Function10.class
            java.lang.Class<kotlin.jvm.functions.Function11> r11 = kotlin.jvm.functions.Function11.class
            java.lang.Class<kotlin.jvm.functions.Function12> r12 = kotlin.jvm.functions.Function12.class
            java.lang.Class<kotlin.jvm.functions.Function13> r13 = kotlin.jvm.functions.Function13.class
            java.lang.Class<kotlin.jvm.functions.Function14> r14 = kotlin.jvm.functions.Function14.class
            java.lang.Class<kotlin.jvm.functions.Function15> r15 = kotlin.jvm.functions.Function15.class
            java.lang.Class<kotlin.jvm.functions.Function16> r16 = kotlin.jvm.functions.Function16.class
            java.lang.Class<kotlin.jvm.functions.Function17> r17 = kotlin.jvm.functions.Function17.class
            java.lang.Class<kotlin.jvm.functions.Function18> r18 = kotlin.jvm.functions.Function18.class
            java.lang.Class<kotlin.jvm.functions.Function21> r21 = kotlin.jvm.functions.Function21.class
            java.lang.Class<kotlin.jvm.functions.Function22> r22 = kotlin.jvm.functions.Function22.class
            java.lang.Class[] r0 = new java.lang.Class[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22}
            java.util.List r0 = s1.m.H(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = s1.n.K(r0)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
            r2 = 0
            r3 = r2
        L45:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L68
            java.lang.Object r4 = r0.next()
            int r5 = r3 + 1
            if (r3 < 0) goto L63
            java.lang.Class r4 = (java.lang.Class) r4
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1.g r6 = new r1.g
            r6.<init>(r4, r3)
            r1.add(r6)
            r3 = r5
            goto L45
        L63:
            s1.m.J()
            r0 = 0
            throw r0
        L68:
            s1.u r0 = s1.u.f7170d
            int r3 = r1.size()
            if (r3 == 0) goto Lb0
            r0 = 1
            if (r3 == r0) goto L98
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            int r2 = r1.size()
            int r2 = s1.w.L(r2)
            r0.<init>(r2)
            java.util.Iterator r1 = r1.iterator()
        L84:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lb0
            java.lang.Object r2 = r1.next()
            r1.g r2 = (r1.C0865g) r2
            java.lang.Object r3 = r2.f7011d
            java.lang.Object r2 = r2.f7012e
            r0.put(r3, r2)
            goto L84
        L98:
            java.lang.Object r0 = r1.get(r2)
            r1.g r0 = (r1.C0865g) r0
            java.lang.String r1 = "pair"
            D1.i.e(r0, r1)
            java.lang.Object r1 = r0.f7011d
            java.lang.Object r0 = r0.f7012e
            java.util.Map r0 = java.util.Collections.singletonMap(r1, r0)
            java.lang.String r1 = "singletonMap(...)"
            D1.i.d(r0, r1)
        Lb0:
            D1.e.f929e = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "boolean"
            java.lang.String r2 = "kotlin.Boolean"
            r0.put(r1, r2)
            java.lang.String r1 = "char"
            java.lang.String r3 = "kotlin.Char"
            r0.put(r1, r3)
            java.lang.String r1 = "byte"
            java.lang.String r4 = "kotlin.Byte"
            r0.put(r1, r4)
            java.lang.String r1 = "short"
            java.lang.String r5 = "kotlin.Short"
            r0.put(r1, r5)
            java.lang.String r1 = "int"
            java.lang.String r6 = "kotlin.Int"
            r0.put(r1, r6)
            java.lang.String r1 = "float"
            java.lang.String r7 = "kotlin.Float"
            r0.put(r1, r7)
            java.lang.String r1 = "long"
            java.lang.String r8 = "kotlin.Long"
            r0.put(r1, r8)
            java.lang.String r1 = "double"
            java.lang.String r9 = "kotlin.Double"
            r0.put(r1, r9)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.String r10 = "java.lang.Boolean"
            r1.put(r10, r2)
            java.lang.String r2 = "java.lang.Character"
            r1.put(r2, r3)
            java.lang.String r2 = "java.lang.Byte"
            r1.put(r2, r4)
            java.lang.String r2 = "java.lang.Short"
            r1.put(r2, r5)
            java.lang.String r2 = "java.lang.Integer"
            r1.put(r2, r6)
            java.lang.String r2 = "java.lang.Float"
            r1.put(r2, r7)
            java.lang.String r2 = "java.lang.Long"
            r1.put(r2, r8)
            java.lang.String r2 = "java.lang.Double"
            r1.put(r2, r9)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r3 = "java.lang.Object"
            java.lang.String r4 = "kotlin.Any"
            r2.put(r3, r4)
            java.lang.String r3 = "java.lang.String"
            java.lang.String r4 = "kotlin.String"
            r2.put(r3, r4)
            java.lang.String r3 = "java.lang.CharSequence"
            java.lang.String r4 = "kotlin.CharSequence"
            r2.put(r3, r4)
            java.lang.String r3 = "java.lang.Throwable"
            java.lang.String r4 = "kotlin.Throwable"
            r2.put(r3, r4)
            java.lang.String r3 = "java.lang.Cloneable"
            java.lang.String r4 = "kotlin.Cloneable"
            r2.put(r3, r4)
            java.lang.String r3 = "java.lang.Number"
            java.lang.String r4 = "kotlin.Number"
            r2.put(r3, r4)
            java.lang.String r3 = "java.lang.Comparable"
            java.lang.String r4 = "kotlin.Comparable"
            r2.put(r3, r4)
            java.lang.String r3 = "java.lang.Enum"
            java.lang.String r4 = "kotlin.Enum"
            r2.put(r3, r4)
            java.lang.String r3 = "java.lang.annotation.Annotation"
            java.lang.String r4 = "kotlin.Annotation"
            r2.put(r3, r4)
            java.lang.String r3 = "java.lang.Iterable"
            java.lang.String r4 = "kotlin.collections.Iterable"
            r2.put(r3, r4)
            java.lang.String r3 = "java.util.Iterator"
            java.lang.String r4 = "kotlin.collections.Iterator"
            r2.put(r3, r4)
            java.lang.String r3 = "java.util.Collection"
            java.lang.String r4 = "kotlin.collections.Collection"
            r2.put(r3, r4)
            java.lang.String r3 = "java.util.List"
            java.lang.String r4 = "kotlin.collections.List"
            r2.put(r3, r4)
            java.lang.String r3 = "java.util.Set"
            java.lang.String r4 = "kotlin.collections.Set"
            r2.put(r3, r4)
            java.lang.String r3 = "java.util.ListIterator"
            java.lang.String r4 = "kotlin.collections.ListIterator"
            r2.put(r3, r4)
            java.lang.String r3 = "java.util.Map"
            java.lang.String r4 = "kotlin.collections.Map"
            r2.put(r3, r4)
            java.lang.String r3 = "java.util.Map$Entry"
            java.lang.String r4 = "kotlin.collections.Map.Entry"
            r2.put(r3, r4)
            java.lang.String r3 = "kotlin.jvm.internal.StringCompanionObject"
            java.lang.String r4 = "kotlin.String.Companion"
            r2.put(r3, r4)
            java.lang.String r3 = "kotlin.jvm.internal.EnumCompanionObject"
            java.lang.String r4 = "kotlin.Enum.Companion"
            r2.put(r3, r4)
            r2.putAll(r0)
            r2.putAll(r1)
            java.util.Collection r0 = r0.values()
            java.lang.String r1 = "<get-values>(...)"
            D1.i.d(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L1bb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1eb
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "kotlin.jvm.internal."
            r3.<init>(r4)
            D1.i.b(r1)
            java.lang.String r4 = L1.g.B0(r1)
            r3.append(r4)
            java.lang.String r4 = "CompanionObject"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = ".Companion"
            java.lang.String r1 = r1.concat(r4)
            r2.put(r3, r1)
            goto L1bb
        L1eb:
            java.util.Map r0 = D1.e.f929e
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L1f5:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L227
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r3 = r1.getKey()
            java.lang.Class r3 = (java.lang.Class) r3
            java.lang.Object r1 = r1.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.String r3 = r3.getName()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "kotlin.Function"
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r2.put(r3, r1)
            goto L1f5
        L227:
            D1.e.f930f = r2
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            int r1 = r2.size()
            int r1 = s1.w.L(r1)
            r0.<init>(r1)
            java.util.Set r1 = r2.entrySet()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L240:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L25e
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = L1.g.B0(r2)
            r0.put(r3, r2)
            goto L240
        L25e:
            D1.e.f931g = r0
            return
    }

    public e(java.lang.Class r2) {
            r1 = this;
            java.lang.String r0 = "jClass"
            D1.i.e(r2, r0)
            r1.<init>()
            r1.f932d = r2
            return
    }

    @Override // D1.d
    public final java.lang.Class a() {
            r1 = this;
            java.lang.Class r0 = r1.f932d
            return r0
    }

    public final java.lang.String b() {
            r5 = this;
            java.lang.Class r0 = r5.f932d
            java.lang.String r1 = "jClass"
            D1.i.e(r0, r1)
            boolean r1 = r0.isAnonymousClass()
            r2 = 0
            if (r1 == 0) goto L10
            goto Lae
        L10:
            boolean r1 = r0.isLocalClass()
            if (r1 == 0) goto L75
            java.lang.String r1 = r0.getSimpleName()
            java.lang.reflect.Method r2 = r0.getEnclosingMethod()
            r3 = 36
            if (r2 == 0) goto L3b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = r2.getName()
            r0.append(r2)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = L1.g.A0(r1, r0)
            goto Lae
        L3b:
            java.lang.reflect.Constructor r0 = r0.getEnclosingConstructor()
            if (r0 == 0) goto L59
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r0 = r0.getName()
            r2.append(r0)
            r2.append(r3)
            java.lang.String r0 = r2.toString()
            java.lang.String r2 = L1.g.A0(r1, r0)
            goto Lae
        L59:
            r0 = 6
            r2 = 0
            int r0 = L1.g.u0(r1, r3, r2, r2, r0)
            r2 = -1
            if (r0 != r2) goto L64
            r2 = r1
            goto Lae
        L64:
            int r0 = r0 + 1
            int r2 = r1.length()
            java.lang.String r0 = r1.substring(r0, r2)
            java.lang.String r1 = "substring(...)"
            D1.i.d(r0, r1)
            r2 = r0
            goto Lae
        L75:
            boolean r1 = r0.isArray()
            java.util.LinkedHashMap r3 = D1.e.f931g
            if (r1 == 0) goto L9d
            java.lang.Class r0 = r0.getComponentType()
            boolean r1 = r0.isPrimitive()
            java.lang.String r4 = "Array"
            if (r1 == 0) goto L99
            java.lang.String r0 = r0.getName()
            java.lang.Object r0 = r3.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L99
            java.lang.String r2 = r0.concat(r4)
        L99:
            if (r2 != 0) goto Lae
            r2 = r4
            goto Lae
        L9d:
            java.lang.String r1 = r0.getName()
            java.lang.Object r1 = r3.get(r1)
            r2 = r1
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto Lae
            java.lang.String r2 = r0.getSimpleName()
        Lae:
            return r2
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof D1.e
            if (r0 == 0) goto L16
            java.lang.Class r0 = a.AbstractC0220a.D(r1)
            J1.b r2 = (J1.b) r2
            java.lang.Class r2 = a.AbstractC0220a.D(r2)
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L16
            r2 = 1
            goto L17
        L16:
            r2 = 0
        L17:
            return r2
    }

    @Override // kotlin.reflect.KAnnotatedElement
    public final java.util.List getAnnotations() {
            r1 = this;
            C1.a r0 = new C1.a
            r0.<init>()
            throw r0
    }

    public final int hashCode() {
            r1 = this;
            java.lang.Class r0 = a.AbstractC0220a.D(r1)
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r2.f932d
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            java.lang.String r1 = " (Kotlin reflection is not available)"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
