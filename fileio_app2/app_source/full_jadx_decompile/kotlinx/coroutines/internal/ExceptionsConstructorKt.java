package kotlinx.coroutines.internal;
/* compiled from: ExceptionsConstructor.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a2\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005j\u0002`\u0007\"\b\b\u0000\u0010\b*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\nH\u0002\u001a.\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005j\u0002`\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005H\u0002\u001a!\u0010\r\u001a\u0004\u0018\u0001H\b\"\b\b\u0000\u0010\b*\u00020\u00062\u0006\u0010\u000e\u001a\u0002H\bH\u0000¢\u0006\u0002\u0010\u000f\u001a\u001b\u0010\u0010\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0003H\u0082\u0010\u001a\u0018\u0010\u0012\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u0013\u001a\u00020\u0003H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000*(\b\u0002\u0010\u0014\"\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¨\u0006\u0015"}, d2 = {"ctorCache", "Lkotlinx/coroutines/internal/CtorCache;", "throwableFields", "", "createConstructor", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/Ctor;", "E", "clz", "Ljava/lang/Class;", "safeCtor", "block", "tryCopyException", "exception", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "fieldsCount", "accumulator", "fieldsCountOrDefault", "defaultValue", "Ctor", "kotlinx-coroutines-core"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class ExceptionsConstructorKt {
    private static final kotlinx.coroutines.internal.CtorCache ctorCache = null;
    private static final int throwableFields = 0;

    static {
            java.lang.Class<java.lang.Throwable> r0 = java.lang.Throwable.class
            r1 = -1
            int r0 = fieldsCountOrDefault(r0, r1)
            kotlinx.coroutines.internal.ExceptionsConstructorKt.throwableFields = r0
            boolean r0 = kotlinx.coroutines.internal.FastServiceLoaderKt.getANDROID_DETECTED()     // Catch: java.lang.Throwable -> L19
            if (r0 == 0) goto L14
            kotlinx.coroutines.internal.WeakMapCtorCache r0 = kotlinx.coroutines.internal.WeakMapCtorCache.INSTANCE     // Catch: java.lang.Throwable -> L19
            kotlinx.coroutines.internal.CtorCache r0 = (kotlinx.coroutines.internal.CtorCache) r0     // Catch: java.lang.Throwable -> L19
            goto L1d
        L14:
            kotlinx.coroutines.internal.ClassValueCtorCache r0 = kotlinx.coroutines.internal.ClassValueCtorCache.INSTANCE     // Catch: java.lang.Throwable -> L19
            kotlinx.coroutines.internal.CtorCache r0 = (kotlinx.coroutines.internal.CtorCache) r0     // Catch: java.lang.Throwable -> L19
            goto L1d
        L19:
            kotlinx.coroutines.internal.WeakMapCtorCache r0 = kotlinx.coroutines.internal.WeakMapCtorCache.INSTANCE
            kotlinx.coroutines.internal.CtorCache r0 = (kotlinx.coroutines.internal.CtorCache) r0
        L1d:
            kotlinx.coroutines.internal.ExceptionsConstructorKt.ctorCache = r0
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$createConstructor(java.lang.Class r0) {
            kotlin.jvm.functions.Function1 r0 = createConstructor(r0)
            return r0
    }

    private static final <E extends java.lang.Throwable> kotlin.jvm.functions.Function1<java.lang.Throwable, java.lang.Throwable> createConstructor(java.lang.Class<E> r12) {
            kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$nullResult$1 r0 = kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$nullResult$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            int r1 = kotlinx.coroutines.internal.ExceptionsConstructorKt.throwableFields
            r2 = 0
            int r3 = fieldsCountOrDefault(r12, r2)
            if (r1 == r3) goto Le
            return r0
        Le:
            java.lang.reflect.Constructor[] r12 = r12.getConstructors()
            java.util.ArrayList r1 = new java.util.ArrayList
            int r3 = r12.length
            r1.<init>(r3)
            java.util.Collection r1 = (java.util.Collection) r1
            int r3 = r12.length
            r4 = r2
        L1c:
            r5 = 0
            if (r4 >= r3) goto Lc8
            r6 = r12[r4]
            java.lang.Class[] r7 = r6.getParameterTypes()
            int r8 = r7.length
            if (r8 == 0) goto Lae
            r9 = 2
            r10 = -1
            r11 = 1
            if (r8 == r11) goto L6b
            if (r8 == r9) goto L39
            java.lang.Integer r6 = java.lang.Integer.valueOf(r10)
            kotlin.Pair r5 = kotlin.TuplesKt.to(r5, r6)
            goto Lc1
        L39:
            r8 = r7[r2]
            java.lang.Class<java.lang.String> r9 = java.lang.String.class
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)
            if (r8 == 0) goto L62
            r7 = r7[r11]
            java.lang.Class<java.lang.Throwable> r8 = java.lang.Throwable.class
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r8)
            if (r7 == 0) goto L62
            kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$1$1 r5 = new kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$1$1
            r5.<init>(r6)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            kotlin.jvm.functions.Function1 r5 = safeCtor(r5)
            r6 = 3
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            kotlin.Pair r5 = kotlin.TuplesKt.to(r5, r6)
            goto Lc1
        L62:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r10)
            kotlin.Pair r5 = kotlin.TuplesKt.to(r5, r6)
            goto Lc1
        L6b:
            r7 = r7[r2]
            java.lang.Class<java.lang.String> r8 = java.lang.String.class
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r8)
            if (r8 == 0) goto L89
            kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$1$2 r5 = new kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$1$2
            r5.<init>(r6)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            kotlin.jvm.functions.Function1 r5 = safeCtor(r5)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r9)
            kotlin.Pair r5 = kotlin.TuplesKt.to(r5, r6)
            goto Lc1
        L89:
            java.lang.Class<java.lang.Throwable> r8 = java.lang.Throwable.class
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r8)
            if (r7 == 0) goto La5
            kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$1$3 r5 = new kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$1$3
            r5.<init>(r6)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            kotlin.jvm.functions.Function1 r5 = safeCtor(r5)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r11)
            kotlin.Pair r5 = kotlin.TuplesKt.to(r5, r6)
            goto Lc1
        La5:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r10)
            kotlin.Pair r5 = kotlin.TuplesKt.to(r5, r6)
            goto Lc1
        Lae:
            kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$1$4 r5 = new kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$1$4
            r5.<init>(r6)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            kotlin.jvm.functions.Function1 r5 = safeCtor(r5)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            kotlin.Pair r5 = kotlin.TuplesKt.to(r5, r6)
        Lc1:
            r1.add(r5)
            int r4 = r4 + 1
            goto L1c
        Lc8:
            java.util.List r1 = (java.util.List) r1
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r12 = r1.iterator()
            boolean r1 = r12.hasNext()
            if (r1 != 0) goto Ld7
            goto L10a
        Ld7:
            java.lang.Object r5 = r12.next()
            boolean r1 = r12.hasNext()
            if (r1 != 0) goto Le2
            goto L10a
        Le2:
            r1 = r5
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r1 = r1.getSecond()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
        Lef:
            java.lang.Object r2 = r12.next()
            r3 = r2
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.lang.Object r3 = r3.getSecond()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            if (r1 >= r3) goto L104
            r5 = r2
            r1 = r3
        L104:
            boolean r2 = r12.hasNext()
            if (r2 != 0) goto Lef
        L10a:
            kotlin.Pair r5 = (kotlin.Pair) r5
            if (r5 == 0) goto L118
            java.lang.Object r12 = r5.getFirst()
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            if (r12 != 0) goto L117
            goto L118
        L117:
            r0 = r12
        L118:
            return r0
    }

    private static final int fieldsCount(java.lang.Class<?> r5, int r6) {
        L0:
            java.lang.reflect.Field[] r0 = r5.getDeclaredFields()
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L7:
            if (r2 >= r1) goto L1a
            r4 = r0[r2]
            int r4 = r4.getModifiers()
            boolean r4 = java.lang.reflect.Modifier.isStatic(r4)
            if (r4 != 0) goto L17
            int r3 = r3 + 1
        L17:
            int r2 = r2 + 1
            goto L7
        L1a:
            int r6 = r6 + r3
            java.lang.Class r5 = r5.getSuperclass()
            if (r5 != 0) goto L0
            return r6
    }

    static /* synthetic */ int fieldsCount$default(java.lang.Class r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            int r0 = fieldsCount(r0, r1)
            return r0
    }

    private static final int fieldsCountOrDefault(java.lang.Class<?> r3, int r4) {
            kotlin.jvm.JvmClassMappingKt.getKotlinClass(r3)
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L15
            r0 = 1
            r1 = 0
            r2 = 0
            int r3 = fieldsCount$default(r3, r2, r0, r1)     // Catch: java.lang.Throwable -> L15
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L15
            java.lang.Object r3 = kotlin.Result.m6622constructorimpl(r3)     // Catch: java.lang.Throwable -> L15
            goto L20
        L15:
            r3 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r3)
            java.lang.Object r3 = kotlin.Result.m6622constructorimpl(r3)
        L20:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            boolean r0 = kotlin.Result.m6628isFailureimpl(r3)
            if (r0 == 0) goto L2b
            r3 = r4
        L2b:
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            return r3
    }

    private static final kotlin.jvm.functions.Function1<java.lang.Throwable, java.lang.Throwable> safeCtor(kotlin.jvm.functions.Function1<? super java.lang.Throwable, ? extends java.lang.Throwable> r1) {
            kotlinx.coroutines.internal.ExceptionsConstructorKt$safeCtor$1 r0 = new kotlinx.coroutines.internal.ExceptionsConstructorKt$safeCtor$1
            r0.<init>(r1)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            return r0
    }

    public static final <E extends java.lang.Throwable> E tryCopyException(E r2) {
            boolean r0 = r2 instanceof kotlinx.coroutines.CopyableThrowable
            if (r0 == 0) goto L26
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L11
            kotlinx.coroutines.CopyableThrowable r2 = (kotlinx.coroutines.CopyableThrowable) r2     // Catch: java.lang.Throwable -> L11
            java.lang.Throwable r2 = r2.createCopy()     // Catch: java.lang.Throwable -> L11
            java.lang.Object r2 = kotlin.Result.m6622constructorimpl(r2)     // Catch: java.lang.Throwable -> L11
            goto L1c
        L11:
            r2 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
            java.lang.Object r2 = kotlin.Result.m6622constructorimpl(r2)
        L1c:
            boolean r0 = kotlin.Result.m6628isFailureimpl(r2)
            if (r0 == 0) goto L23
            r2 = 0
        L23:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            return r2
        L26:
            kotlinx.coroutines.internal.CtorCache r0 = kotlinx.coroutines.internal.ExceptionsConstructorKt.ctorCache
            java.lang.Class r1 = r2.getClass()
            kotlin.jvm.functions.Function1 r0 = r0.get(r1)
            java.lang.Object r2 = r0.invoke(r2)
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            return r2
    }
}
