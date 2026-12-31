package androidx.compose.runtime;
/* compiled from: CompositionLocalMap.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a3\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010\u0007\u001a \u0010\b\u001a\u00020\t\"\u0004\b\u0000\u0010\n*\u00020\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\fH\u0000\u001a=\u0010\r\u001a\u00020\u0001*\u00020\u00012.\u0010\u000e\u001a*\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00120\u0010\u0012\u0004\u0012\u00020\u00130\u000fH\u0080\b\u001a%\u0010\u0014\u001a\u0002H\n\"\u0004\b\u0000\u0010\n*\u00020\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\fH\u0000¢\u0006\u0002\u0010\u0015¨\u0006\u0016"}, d2 = {"updateCompositionMap", "Landroidx/compose/runtime/PersistentCompositionLocalMap;", "values", "", "Landroidx/compose/runtime/ProvidedValue;", "parentScope", "previous", "([Landroidx/compose/runtime/ProvidedValue;Landroidx/compose/runtime/PersistentCompositionLocalMap;Landroidx/compose/runtime/PersistentCompositionLocalMap;)Landroidx/compose/runtime/PersistentCompositionLocalMap;", "contains", "", "T", "key", "Landroidx/compose/runtime/CompositionLocal;", "mutate", "mutator", "Lkotlin/Function1;", "", "", "Landroidx/compose/runtime/ValueHolder;", "", "read", "(Landroidx/compose/runtime/PersistentCompositionLocalMap;Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CompositionLocalMapKt {
    public static final <T> boolean contains(androidx.compose.runtime.PersistentCompositionLocalMap r1, androidx.compose.runtime.CompositionLocal<T> r2) {
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            boolean r1 = r1.containsKey(r2)
            return r1
    }

    public static final androidx.compose.runtime.PersistentCompositionLocalMap mutate(androidx.compose.runtime.PersistentCompositionLocalMap r0, kotlin.jvm.functions.Function1<? super java.util.Map<androidx.compose.runtime.CompositionLocal<java.lang.Object>, androidx.compose.runtime.ValueHolder<java.lang.Object>>, kotlin.Unit> r1) {
            androidx.compose.runtime.PersistentCompositionLocalMap$Builder r0 = r0.builder()
            r1.invoke(r0)
            androidx.compose.runtime.PersistentCompositionLocalMap r0 = r0.build()
            return r0
    }

    public static final <T> T read(androidx.compose.runtime.PersistentCompositionLocalMap r2, androidx.compose.runtime.CompositionLocal<T> r3) {
            r0 = r2
            java.util.Map r0 = (java.util.Map) r0
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r1)
            java.lang.Object r0 = r0.get(r3)
            if (r0 != 0) goto L12
            androidx.compose.runtime.ValueHolder r0 = r3.getDefaultValueHolder$runtime_release()
        L12:
            androidx.compose.runtime.ValueHolder r0 = (androidx.compose.runtime.ValueHolder) r0
            java.lang.Object r2 = r0.readValue(r2)
            return r2
    }

    public static final androidx.compose.runtime.PersistentCompositionLocalMap updateCompositionMap(androidx.compose.runtime.ProvidedValue<?>[] r7, androidx.compose.runtime.PersistentCompositionLocalMap r8, androidx.compose.runtime.PersistentCompositionLocalMap r9) {
            androidx.compose.runtime.internal.PersistentCompositionLocalHashMap r0 = androidx.compose.runtime.internal.PersistentCompositionLocalMapKt.persistentCompositionLocalHashMapOf()
            androidx.compose.runtime.internal.PersistentCompositionLocalHashMap$Builder r0 = r0.builder()
            androidx.compose.runtime.PersistentCompositionLocalMap$Builder r0 = (androidx.compose.runtime.PersistentCompositionLocalMap.Builder) r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r9 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap) r9
            int r1 = r7.length
            r2 = 0
        Le:
            if (r2 >= r1) goto L44
            r3 = r7[r2]
            androidx.compose.runtime.CompositionLocal r4 = r3.getCompositionLocal()
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.ProvidableCompositionLocal<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r5)
            androidx.compose.runtime.ProvidableCompositionLocal r4 = (androidx.compose.runtime.ProvidableCompositionLocal) r4
            boolean r5 = r3.getCanOverride()
            if (r5 != 0) goto L2c
            r5 = r4
            androidx.compose.runtime.CompositionLocal r5 = (androidx.compose.runtime.CompositionLocal) r5
            boolean r5 = contains(r8, r5)
            if (r5 != 0) goto L41
        L2c:
            java.lang.Object r5 = r9.get(r4)
            androidx.compose.runtime.ValueHolder r5 = (androidx.compose.runtime.ValueHolder) r5
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r6)
            androidx.compose.runtime.ValueHolder r3 = r4.updatedStateOf$runtime_release(r3, r5)
            r5 = r0
            java.util.Map r5 = (java.util.Map) r5
            r5.put(r4, r3)
        L41:
            int r2 = r2 + 1
            goto Le
        L44:
            androidx.compose.runtime.PersistentCompositionLocalMap r7 = r0.build()
            return r7
    }

    public static /* synthetic */ androidx.compose.runtime.PersistentCompositionLocalMap updateCompositionMap$default(androidx.compose.runtime.ProvidedValue[] r0, androidx.compose.runtime.PersistentCompositionLocalMap r1, androidx.compose.runtime.PersistentCompositionLocalMap r2, int r3, java.lang.Object r4) {
            r3 = r3 & 4
            if (r3 == 0) goto La
            androidx.compose.runtime.internal.PersistentCompositionLocalHashMap r2 = androidx.compose.runtime.internal.PersistentCompositionLocalMapKt.persistentCompositionLocalHashMapOf()
            androidx.compose.runtime.PersistentCompositionLocalMap r2 = (androidx.compose.runtime.PersistentCompositionLocalMap) r2
        La:
            androidx.compose.runtime.PersistentCompositionLocalMap r0 = updateCompositionMap(r0, r1, r2)
            return r0
    }
}
