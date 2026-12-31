package androidx.compose.runtime.reflect;
/* compiled from: ComposableMethod.jvm.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\u001a\u0018\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001a\f\u0010\u0006\u001a\u0004\u0018\u00010\u0007*\u00020\b\u001a(\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u000b0\n\"\u0006\b\u0000\u0010\u000b\u0018\u0001*\u0002H\u000b2\u0006\u0010\f\u001a\u00020\u0001H\u0082\b¢\u0006\u0002\u0010\r\u001a\f\u0010\u000e\u001a\u00020\u000f*\u00020\bH\u0002\u001a7\u0010\u0010\u001a\u00020\u0007*\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u001a\u0010\u0014\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00110\n\"\u0006\u0012\u0002\b\u00030\u0011¢\u0006\u0002\u0010\u0015\u001a\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0017*\u0006\u0012\u0002\b\u00030\u0011H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"BITS_PER_INT", "", "changedParamCount", "realValueParams", "thisParams", "defaultParamCount", "asComposableMethod", "Landroidx/compose/runtime/reflect/ComposableMethod;", "Ljava/lang/reflect/Method;", "dup", "", "T", "count", "(Ljava/lang/Object;I)[Ljava/lang/Object;", "getComposableInfo", "Landroidx/compose/runtime/reflect/ComposableInfo;", "getDeclaredComposableMethod", "Ljava/lang/Class;", "methodName", "", "args", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Landroidx/compose/runtime/reflect/ComposableMethod;", "getDefaultValue", "", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ComposableMethodKt {
    private static final int BITS_PER_INT = 31;

    public static final /* synthetic */ java.lang.Object access$getDefaultValue(java.lang.Class r0) {
            java.lang.Object r0 = getDefaultValue(r0)
            return r0
    }

    public static final androidx.compose.runtime.reflect.ComposableMethod asComposableMethod(java.lang.reflect.Method r2) {
            androidx.compose.runtime.reflect.ComposableInfo r0 = getComposableInfo(r2)
            boolean r1 = r0.isComposable()
            if (r1 == 0) goto L10
            androidx.compose.runtime.reflect.ComposableMethod r1 = new androidx.compose.runtime.reflect.ComposableMethod
            r1.<init>(r2, r0)
            return r1
        L10:
            r2 = 0
            return r2
    }

    private static final int changedParamCount(int r2, int r3) {
            if (r2 != 0) goto L4
            r2 = 1
            return r2
        L4:
            int r2 = r2 + r3
            double r2 = (double) r2
            r0 = 4621819117588971520(0x4024000000000000, double:10.0)
            double r2 = r2 / r0
            double r2 = java.lang.Math.ceil(r2)
            int r2 = (int) r2
            return r2
    }

    private static final int defaultParamCount(int r4) {
            double r0 = (double) r4
            r2 = 4629418941960159232(0x403f000000000000, double:31.0)
            double r0 = r0 / r2
            double r0 = java.lang.Math.ceil(r0)
            int r4 = (int) r0
            return r4
    }

    private static final /* synthetic */ <T> T[] dup(T r3, int r4) {
            r0 = 0
            kotlin.ranges.IntRange r4 = kotlin.ranges.RangesKt.until(r0, r4)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, r2)
            r1.<init>(r2)
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Iterator r4 = r4.iterator()
        L18:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L28
            r2 = r4
            kotlin.collections.IntIterator r2 = (kotlin.collections.IntIterator) r2
            r2.nextInt()
            r1.add(r3)
            goto L18
        L28:
            java.util.List r1 = (java.util.List) r1
            java.util.Collection r1 = (java.util.Collection) r1
            r3 = r1
            java.util.Collection r3 = (java.util.Collection) r3
            java.lang.String r3 = "T?"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r0, r3)
            java.lang.Object[] r3 = new java.lang.Object[r0]
            java.lang.Object[] r3 = r1.toArray(r3)
            return r3
    }

    private static final androidx.compose.runtime.reflect.ComposableInfo getComposableInfo(java.lang.reflect.Method r7) {
            java.lang.Class[] r0 = r7.getParameterTypes()
            int r1 = r0.length
            r2 = -1
            int r1 = r1 + r2
            if (r1 < 0) goto L1b
        L9:
            int r3 = r1 + (-1)
            r4 = r0[r1]
            java.lang.Class<androidx.compose.runtime.Composer> r5 = androidx.compose.runtime.Composer.class
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 == 0) goto L16
            goto L1c
        L16:
            if (r3 >= 0) goto L19
            goto L1b
        L19:
            r1 = r3
            goto L9
        L1b:
            r1 = r2
        L1c:
            r0 = 0
            if (r1 != r2) goto L2a
            androidx.compose.runtime.reflect.ComposableInfo r1 = new androidx.compose.runtime.reflect.ComposableInfo
            java.lang.Class[] r7 = r7.getParameterTypes()
            int r7 = r7.length
            r1.<init>(r0, r7, r0, r0)
            return r1
        L2a:
            int r2 = r7.getModifiers()
            boolean r2 = java.lang.reflect.Modifier.isStatic(r2)
            r3 = 1
            r2 = r2 ^ r3
            int r2 = changedParamCount(r1, r2)
            int r4 = r1 + 1
            int r4 = r4 + r2
            java.lang.Class[] r7 = r7.getParameterTypes()
            int r7 = r7.length
            if (r7 == r4) goto L47
            int r5 = defaultParamCount(r1)
            goto L48
        L47:
            r5 = r0
        L48:
            androidx.compose.runtime.reflect.ComposableInfo r6 = new androidx.compose.runtime.reflect.ComposableInfo
            int r4 = r4 + r5
            if (r4 != r7) goto L4e
            r0 = r3
        L4e:
            r6.<init>(r0, r1, r2, r5)
            return r6
    }

    public static final androidx.compose.runtime.reflect.ComposableMethod getDeclaredComposableMethod(java.lang.Class<?> r8, java.lang.String r9, java.lang.Class<?>... r10) throws java.lang.NoSuchMethodException {
            int r0 = r10.length
            r1 = 0
            int r0 = changedParamCount(r0, r1)
            r2 = 10
            kotlin.jvm.internal.SpreadBuilder r3 = new kotlin.jvm.internal.SpreadBuilder     // Catch: java.lang.ReflectiveOperationException -> L5c
            r4 = 3
            r3.<init>(r4)     // Catch: java.lang.ReflectiveOperationException -> L5c
            r3.addSpread(r10)     // Catch: java.lang.ReflectiveOperationException -> L5c
            java.lang.Class<androidx.compose.runtime.Composer> r4 = androidx.compose.runtime.Composer.class
            r3.add(r4)     // Catch: java.lang.ReflectiveOperationException -> L5c
            java.lang.Class r4 = java.lang.Integer.TYPE     // Catch: java.lang.ReflectiveOperationException -> L5c
            kotlin.ranges.IntRange r5 = kotlin.ranges.RangesKt.until(r1, r0)     // Catch: java.lang.ReflectiveOperationException -> L5c
            java.lang.Iterable r5 = (java.lang.Iterable) r5     // Catch: java.lang.ReflectiveOperationException -> L5c
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.ReflectiveOperationException -> L5c
            int r7 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r5, r2)     // Catch: java.lang.ReflectiveOperationException -> L5c
            r6.<init>(r7)     // Catch: java.lang.ReflectiveOperationException -> L5c
            java.util.Collection r6 = (java.util.Collection) r6     // Catch: java.lang.ReflectiveOperationException -> L5c
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.ReflectiveOperationException -> L5c
        L2d:
            boolean r7 = r5.hasNext()     // Catch: java.lang.ReflectiveOperationException -> L5c
            if (r7 == 0) goto L3d
            r7 = r5
            kotlin.collections.IntIterator r7 = (kotlin.collections.IntIterator) r7     // Catch: java.lang.ReflectiveOperationException -> L5c
            r7.nextInt()     // Catch: java.lang.ReflectiveOperationException -> L5c
            r6.add(r4)     // Catch: java.lang.ReflectiveOperationException -> L5c
            goto L2d
        L3d:
            java.util.List r6 = (java.util.List) r6     // Catch: java.lang.ReflectiveOperationException -> L5c
            java.util.Collection r6 = (java.util.Collection) r6     // Catch: java.lang.ReflectiveOperationException -> L5c
            java.lang.Class[] r4 = new java.lang.Class[r1]     // Catch: java.lang.ReflectiveOperationException -> L5c
            java.lang.Object[] r4 = r6.toArray(r4)     // Catch: java.lang.ReflectiveOperationException -> L5c
            r3.addSpread(r4)     // Catch: java.lang.ReflectiveOperationException -> L5c
            int r4 = r3.size()     // Catch: java.lang.ReflectiveOperationException -> L5c
            java.lang.Class[] r4 = new java.lang.Class[r4]     // Catch: java.lang.ReflectiveOperationException -> L5c
            java.lang.Object[] r3 = r3.toArray(r4)     // Catch: java.lang.ReflectiveOperationException -> L5c
            java.lang.Class[] r3 = (java.lang.Class[]) r3     // Catch: java.lang.ReflectiveOperationException -> L5c
            java.lang.reflect.Method r10 = r8.getDeclaredMethod(r9, r3)     // Catch: java.lang.ReflectiveOperationException -> L5c
            goto Le9
        L5c:
            int r3 = r10.length
            int r3 = defaultParamCount(r3)
            kotlin.jvm.internal.SpreadBuilder r4 = new kotlin.jvm.internal.SpreadBuilder     // Catch: java.lang.ReflectiveOperationException -> Le8
            r5 = 4
            r4.<init>(r5)     // Catch: java.lang.ReflectiveOperationException -> Le8
            r4.addSpread(r10)     // Catch: java.lang.ReflectiveOperationException -> Le8
            java.lang.Class<androidx.compose.runtime.Composer> r10 = androidx.compose.runtime.Composer.class
            r4.add(r10)     // Catch: java.lang.ReflectiveOperationException -> Le8
            java.lang.Class r10 = java.lang.Integer.TYPE     // Catch: java.lang.ReflectiveOperationException -> Le8
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r1, r0)     // Catch: java.lang.ReflectiveOperationException -> Le8
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.ReflectiveOperationException -> Le8
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.ReflectiveOperationException -> Le8
            int r6 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r0, r2)     // Catch: java.lang.ReflectiveOperationException -> Le8
            r5.<init>(r6)     // Catch: java.lang.ReflectiveOperationException -> Le8
            java.util.Collection r5 = (java.util.Collection) r5     // Catch: java.lang.ReflectiveOperationException -> Le8
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.ReflectiveOperationException -> Le8
        L86:
            boolean r6 = r0.hasNext()     // Catch: java.lang.ReflectiveOperationException -> Le8
            if (r6 == 0) goto L96
            r6 = r0
            kotlin.collections.IntIterator r6 = (kotlin.collections.IntIterator) r6     // Catch: java.lang.ReflectiveOperationException -> Le8
            r6.nextInt()     // Catch: java.lang.ReflectiveOperationException -> Le8
            r5.add(r10)     // Catch: java.lang.ReflectiveOperationException -> Le8
            goto L86
        L96:
            java.util.List r5 = (java.util.List) r5     // Catch: java.lang.ReflectiveOperationException -> Le8
            java.util.Collection r5 = (java.util.Collection) r5     // Catch: java.lang.ReflectiveOperationException -> Le8
            java.lang.Class[] r10 = new java.lang.Class[r1]     // Catch: java.lang.ReflectiveOperationException -> Le8
            java.lang.Object[] r10 = r5.toArray(r10)     // Catch: java.lang.ReflectiveOperationException -> Le8
            r4.addSpread(r10)     // Catch: java.lang.ReflectiveOperationException -> Le8
            java.lang.Class r10 = java.lang.Integer.TYPE     // Catch: java.lang.ReflectiveOperationException -> Le8
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r1, r3)     // Catch: java.lang.ReflectiveOperationException -> Le8
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.ReflectiveOperationException -> Le8
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.ReflectiveOperationException -> Le8
            int r2 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r0, r2)     // Catch: java.lang.ReflectiveOperationException -> Le8
            r3.<init>(r2)     // Catch: java.lang.ReflectiveOperationException -> Le8
            java.util.Collection r3 = (java.util.Collection) r3     // Catch: java.lang.ReflectiveOperationException -> Le8
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.ReflectiveOperationException -> Le8
        Lba:
            boolean r2 = r0.hasNext()     // Catch: java.lang.ReflectiveOperationException -> Le8
            if (r2 == 0) goto Lca
            r2 = r0
            kotlin.collections.IntIterator r2 = (kotlin.collections.IntIterator) r2     // Catch: java.lang.ReflectiveOperationException -> Le8
            r2.nextInt()     // Catch: java.lang.ReflectiveOperationException -> Le8
            r3.add(r10)     // Catch: java.lang.ReflectiveOperationException -> Le8
            goto Lba
        Lca:
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.ReflectiveOperationException -> Le8
            java.util.Collection r3 = (java.util.Collection) r3     // Catch: java.lang.ReflectiveOperationException -> Le8
            java.lang.Class[] r10 = new java.lang.Class[r1]     // Catch: java.lang.ReflectiveOperationException -> Le8
            java.lang.Object[] r10 = r3.toArray(r10)     // Catch: java.lang.ReflectiveOperationException -> Le8
            r4.addSpread(r10)     // Catch: java.lang.ReflectiveOperationException -> Le8
            int r10 = r4.size()     // Catch: java.lang.ReflectiveOperationException -> Le8
            java.lang.Class[] r10 = new java.lang.Class[r10]     // Catch: java.lang.ReflectiveOperationException -> Le8
            java.lang.Object[] r10 = r4.toArray(r10)     // Catch: java.lang.ReflectiveOperationException -> Le8
            java.lang.Class[] r10 = (java.lang.Class[]) r10     // Catch: java.lang.ReflectiveOperationException -> Le8
            java.lang.reflect.Method r10 = r8.getDeclaredMethod(r9, r10)     // Catch: java.lang.ReflectiveOperationException -> Le8
            goto Le9
        Le8:
            r10 = 0
        Le9:
            if (r10 == 0) goto Lf3
            androidx.compose.runtime.reflect.ComposableMethod r8 = asComposableMethod(r10)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            return r8
        Lf3:
            java.lang.NoSuchMethodException r10 = new java.lang.NoSuchMethodException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r8 = r8.getName()
            java.lang.StringBuilder r8 = r0.append(r8)
            r0 = 46
            java.lang.StringBuilder r8 = r8.append(r0)
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.String r8 = r8.toString()
            r10.<init>(r8)
            throw r10
    }

    private static final java.lang.Object getDefaultValue(java.lang.Class<?> r2) {
            java.lang.String r2 = r2.getName()
            if (r2 == 0) goto L89
            int r0 = r2.hashCode()
            r1 = 0
            switch(r0) {
                case -1325958191: goto L79;
                case 104431: goto L6b;
                case 3039496: goto L5d;
                case 3052374: goto L4f;
                case 3327612: goto L3f;
                case 64711720: goto L31;
                case 97526364: goto L21;
                case 109413500: goto L10;
                default: goto Le;
            }
        Le:
            goto L89
        L10:
            java.lang.String r0 = "short"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L1b
            goto L89
        L1b:
            java.lang.Short r2 = java.lang.Short.valueOf(r1)
            goto L8a
        L21:
            java.lang.String r0 = "float"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L2b
            goto L89
        L2b:
            r2 = 0
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            goto L8a
        L31:
            java.lang.String r0 = "boolean"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L3a
            goto L89
        L3a:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            goto L8a
        L3f:
            java.lang.String r0 = "long"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L48
            goto L89
        L48:
            r0 = 0
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            goto L8a
        L4f:
            java.lang.String r0 = "char"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L58
            goto L89
        L58:
            java.lang.Character r2 = java.lang.Character.valueOf(r1)
            goto L8a
        L5d:
            java.lang.String r0 = "byte"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L66
            goto L89
        L66:
            java.lang.Byte r2 = java.lang.Byte.valueOf(r1)
            goto L8a
        L6b:
            java.lang.String r0 = "int"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L74
            goto L89
        L74:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            goto L8a
        L79:
            java.lang.String r0 = "double"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L82
            goto L89
        L82:
            r0 = 0
            java.lang.Double r2 = java.lang.Double.valueOf(r0)
            goto L8a
        L89:
            r2 = 0
        L8a:
            return r2
    }
}
