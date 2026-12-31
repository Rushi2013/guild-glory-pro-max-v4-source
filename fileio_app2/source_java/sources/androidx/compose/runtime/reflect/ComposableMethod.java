package androidx.compose.runtime.reflect;
/* compiled from: ComposableMethod.jvm.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0014\u001a\u00020\u0003J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0018\u001a\u00020\bH\u0016J:\u0010\u0019\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00012\u0016\u0010\u001d\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\f\"\u0004\u0018\u00010\u0001H\u0086\u0002¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\f8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Landroidx/compose/runtime/reflect/ComposableMethod;", "", "method", "Ljava/lang/reflect/Method;", "composableInfo", "Landroidx/compose/runtime/reflect/ComposableInfo;", "(Ljava/lang/reflect/Method;Landroidx/compose/runtime/reflect/ComposableInfo;)V", "parameterCount", "", "getParameterCount", "()I", "parameterTypes", "", "Ljava/lang/Class;", "getParameterTypes", "()[Ljava/lang/Class;", "parameters", "Ljava/lang/reflect/Parameter;", "getParameters", "()[Ljava/lang/reflect/Parameter;", "asMethod", "equals", "", "other", "hashCode", "invoke", "composer", "Landroidx/compose/runtime/Composer;", "instance", "args", "(Landroidx/compose/runtime/Composer;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ComposableMethod {
    public static final int $stable = 8;
    private final androidx.compose.runtime.reflect.ComposableInfo composableInfo;
    private final java.lang.reflect.Method method;

    static {
            return
    }

    public ComposableMethod(java.lang.reflect.Method r1, androidx.compose.runtime.reflect.ComposableInfo r2) {
            r0 = this;
            r0.<init>()
            r0.method = r1
            r0.composableInfo = r2
            return
    }

    public final java.lang.reflect.Method asMethod() {
            r1 = this;
            java.lang.reflect.Method r0 = r1.method
            return r0
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.runtime.reflect.ComposableMethod
            if (r0 == 0) goto Lf
            java.lang.reflect.Method r0 = r1.method
            androidx.compose.runtime.reflect.ComposableMethod r2 = (androidx.compose.runtime.reflect.ComposableMethod) r2
            java.lang.reflect.Method r2 = r2.method
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            goto L10
        Lf:
            r2 = 0
        L10:
            return r2
    }

    public final int getParameterCount() {
            r1 = this;
            androidx.compose.runtime.reflect.ComposableInfo r0 = r1.composableInfo
            int r0 = r0.getRealParamsCount()
            return r0
    }

    public final java.lang.Class<?>[] getParameterTypes() {
            r3 = this;
            java.lang.reflect.Method r0 = r3.method
            java.lang.Class[] r0 = r0.getParameterTypes()
            androidx.compose.runtime.reflect.ComposableInfo r1 = r3.composableInfo
            int r1 = r1.getRealParamsCount()
            r2 = 0
            java.lang.Object[] r0 = kotlin.collections.ArraysKt.copyOfRange(r0, r2, r1)
            java.lang.Class[] r0 = (java.lang.Class[]) r0
            return r0
    }

    public final java.lang.reflect.Parameter[] getParameters() {
            r3 = this;
            java.lang.reflect.Method r0 = r3.method
            java.lang.reflect.Parameter[] r0 = r0.getParameters()
            androidx.compose.runtime.reflect.ComposableInfo r1 = r3.composableInfo
            int r1 = r1.getRealParamsCount()
            r2 = 0
            java.lang.Object[] r0 = kotlin.collections.ArraysKt.copyOfRange(r0, r2, r1)
            java.lang.reflect.Parameter[] r0 = (java.lang.reflect.Parameter[]) r0
            return r0
    }

    public int hashCode() {
            r1 = this;
            java.lang.reflect.Method r0 = r1.method
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.Object invoke(androidx.compose.runtime.Composer r17, java.lang.Object r18, java.lang.Object... r19) {
            r16 = this;
            r0 = r16
            r1 = r19
            androidx.compose.runtime.reflect.ComposableInfo r2 = r0.composableInfo
            int r3 = r2.component2()
            int r4 = r2.component3()
            int r2 = r2.component4()
            java.lang.reflect.Method r5 = r0.method
            java.lang.Class[] r5 = r5.getParameterTypes()
            int r5 = r5.length
            int r6 = r3 + 1
            int r4 = r4 + r6
            java.lang.Integer[] r7 = new java.lang.Integer[r2]
            r8 = 0
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            r10 = r8
        L24:
            if (r10 >= r2) goto L94
            int r11 = r10 * 31
            int r12 = r11 + 31
            int r12 = java.lang.Math.min(r12, r3)
            kotlin.ranges.IntRange r11 = kotlin.ranges.RangesKt.until(r11, r12)
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.ArrayList r12 = new java.util.ArrayList
            r13 = 10
            int r13 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r11, r13)
            r12.<init>(r13)
            java.util.Collection r12 = (java.util.Collection) r12
            java.util.Iterator r11 = r11.iterator()
        L45:
            boolean r13 = r11.hasNext()
            if (r13 == 0) goto L65
            r13 = r11
            kotlin.collections.IntIterator r13 = (kotlin.collections.IntIterator) r13
            int r13 = r13.nextInt()
            int r14 = r1.length
            if (r13 >= r14) goto L5c
            r13 = r1[r13]
            if (r13 != 0) goto L5a
            goto L5c
        L5a:
            r13 = r8
            goto L5d
        L5c:
            r13 = 1
        L5d:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r12.add(r13)
            goto L45
        L65:
            java.util.List r12 = (java.util.List) r12
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r11 = r12.iterator()
            r12 = r8
            r13 = r12
        L6f:
            boolean r14 = r11.hasNext()
            if (r14 == 0) goto L8b
            java.lang.Object r14 = r11.next()
            int r15 = r13 + 1
            if (r13 >= 0) goto L80
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L80:
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            int r13 = r14 << r13
            r12 = r12 | r13
            r13 = r15
            goto L6f
        L8b:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r12)
            r7[r10] = r11
            int r10 = r10 + 1
            goto L24
        L94:
            java.lang.Object[] r2 = new java.lang.Object[r5]
        L96:
            if (r8 >= r5) goto Ldd
            if (r8 < 0) goto Lb4
            if (r8 >= r3) goto Lb4
            if (r8 < 0) goto La7
            int r10 = kotlin.collections.ArraysKt.getLastIndex(r19)
            if (r8 > r10) goto La7
            r10 = r1[r8]
            goto Lcc
        La7:
            java.lang.reflect.Method r10 = r0.method
            java.lang.Class[] r10 = r10.getParameterTypes()
            r10 = r10[r8]
            java.lang.Object r10 = androidx.compose.runtime.reflect.ComposableMethodKt.access$getDefaultValue(r10)
            goto Lcc
        Lb4:
            if (r8 != r3) goto Lb9
            r10 = r17
            goto Lcc
        Lb9:
            if (r8 != r6) goto Lbd
        Lbb:
            r10 = r9
            goto Lcc
        Lbd:
            int r10 = r3 + 2
            if (r10 > r8) goto Lc4
            if (r8 >= r4) goto Lc4
            goto Lbb
        Lc4:
            if (r4 > r8) goto Ld1
            if (r8 >= r5) goto Ld1
            int r10 = r8 - r4
            r10 = r7[r10]
        Lcc:
            r2[r8] = r10
            int r8 = r8 + 1
            goto L96
        Ld1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Unexpected index"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        Ldd:
            java.lang.reflect.Method r1 = r0.method
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r5)
            r3 = r18
            java.lang.Object r1 = r1.invoke(r3, r2)
            return r1
    }
}
