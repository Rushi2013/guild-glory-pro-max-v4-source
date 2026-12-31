package androidx.compose.runtime;
/* compiled from: Composer.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Bj\b\u0000\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b\u0012\u0019\u0010\f\u001a\u0015\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r¢\u0006\u0002\b\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0002\u0010\u0011J\u0013\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0002\b+R \u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00078G@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R'\u0010\f\u001a\u0015\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r¢\u0006\u0002\b\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00028\u00008@X\u0080\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0014\u0010 \u001a\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0015R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0012\u0010$\u001a\u0004\u0018\u00018\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010%R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010\u0005\u001a\u00028\u00008F¢\u0006\f\u0012\u0004\b(\u0010\u001c\u001a\u0004\b)\u0010\u001e¨\u0006,"}, d2 = {"Landroidx/compose/runtime/ProvidedValue;", "T", "", "compositionLocal", "Landroidx/compose/runtime/CompositionLocal;", "value", "explicitNull", "", "mutationPolicy", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "state", "Landroidx/compose/runtime/MutableState;", "compute", "Lkotlin/Function1;", "Landroidx/compose/runtime/CompositionLocalAccessorScope;", "Lkotlin/ExtensionFunctionType;", "isDynamic", "(Landroidx/compose/runtime/CompositionLocal;Ljava/lang/Object;ZLandroidx/compose/runtime/SnapshotMutationPolicy;Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function1;Z)V", "<set-?>", "canOverride", "getCanOverride", "()Z", "getCompositionLocal", "()Landroidx/compose/runtime/CompositionLocal;", "getCompute$runtime_release", "()Lkotlin/jvm/functions/Function1;", "effectiveValue", "getEffectiveValue$runtime_release$annotations", "()V", "getEffectiveValue$runtime_release", "()Ljava/lang/Object;", "isDynamic$runtime_release", "isStatic", "isStatic$runtime_release", "getMutationPolicy$runtime_release", "()Landroidx/compose/runtime/SnapshotMutationPolicy;", "providedValue", "Ljava/lang/Object;", "getState$runtime_release", "()Landroidx/compose/runtime/MutableState;", "getValue$annotations", "getValue", "ifNotAlreadyProvided", "ifNotAlreadyProvided$runtime_release", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ProvidedValue<T> {
    public static final int $stable = 8;
    private boolean canOverride;
    private final androidx.compose.runtime.CompositionLocal<T> compositionLocal;
    private final kotlin.jvm.functions.Function1<androidx.compose.runtime.CompositionLocalAccessorScope, T> compute;
    private final boolean explicitNull;
    private final boolean isDynamic;
    private final androidx.compose.runtime.SnapshotMutationPolicy<T> mutationPolicy;
    private final T providedValue;
    private final androidx.compose.runtime.MutableState<T> state;

    static {
            return
    }

    public ProvidedValue(androidx.compose.runtime.CompositionLocal<T> r1, T r2, boolean r3, androidx.compose.runtime.SnapshotMutationPolicy<T> r4, androidx.compose.runtime.MutableState<T> r5, kotlin.jvm.functions.Function1<? super androidx.compose.runtime.CompositionLocalAccessorScope, ? extends T> r6, boolean r7) {
            r0 = this;
            r0.<init>()
            r0.compositionLocal = r1
            r0.explicitNull = r3
            r0.mutationPolicy = r4
            r0.state = r5
            r0.compute = r6
            r0.isDynamic = r7
            r0.providedValue = r2
            r1 = 1
            r0.canOverride = r1
            return
    }

    public static /* synthetic */ void getEffectiveValue$runtime_release$annotations() {
            return
    }

    public static /* synthetic */ void getValue$annotations() {
            return
    }

    public final boolean getCanOverride() {
            r1 = this;
            boolean r0 = r1.canOverride
            return r0
    }

    public final androidx.compose.runtime.CompositionLocal<T> getCompositionLocal() {
            r1 = this;
            androidx.compose.runtime.CompositionLocal<T> r0 = r1.compositionLocal
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.runtime.CompositionLocalAccessorScope, T> getCompute$runtime_release() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.runtime.CompositionLocalAccessorScope, T> r0 = r1.compute
            return r0
    }

    public final T getEffectiveValue$runtime_release() {
            r1 = this;
            boolean r0 = r1.explicitNull
            if (r0 == 0) goto L6
            r0 = 0
            goto L13
        L6:
            androidx.compose.runtime.MutableState<T> r0 = r1.state
            if (r0 == 0) goto Lf
            java.lang.Object r0 = r0.getValue()
            goto L13
        Lf:
            T r0 = r1.providedValue
            if (r0 == 0) goto L14
        L13:
            return r0
        L14:
            java.lang.String r0 = "Unexpected form of a provided value"
            androidx.compose.runtime.ComposerKt.composeRuntimeError(r0)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
    }

    public final androidx.compose.runtime.SnapshotMutationPolicy<T> getMutationPolicy$runtime_release() {
            r1 = this;
            androidx.compose.runtime.SnapshotMutationPolicy<T> r0 = r1.mutationPolicy
            return r0
    }

    public final androidx.compose.runtime.MutableState<T> getState$runtime_release() {
            r1 = this;
            androidx.compose.runtime.MutableState<T> r0 = r1.state
            return r0
    }

    public final T getValue() {
            r1 = this;
            T r0 = r1.providedValue
            return r0
    }

    public final androidx.compose.runtime.ProvidedValue<T> ifNotAlreadyProvided$runtime_release() {
            r1 = this;
            r0 = r1
            androidx.compose.runtime.ProvidedValue r0 = (androidx.compose.runtime.ProvidedValue) r0
            r0 = 0
            r1.canOverride = r0
            return r1
    }

    public final boolean isDynamic$runtime_release() {
            r1 = this;
            boolean r0 = r1.isDynamic
            return r0
    }

    public final boolean isStatic$runtime_release() {
            r1 = this;
            boolean r0 = r1.explicitNull
            if (r0 != 0) goto La
            java.lang.Object r0 = r1.getValue()
            if (r0 == 0) goto L10
        La:
            boolean r0 = r1.isDynamic
            if (r0 != 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            return r0
    }
}
