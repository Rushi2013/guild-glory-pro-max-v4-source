package androidx.compose.runtime.saveable;
/* compiled from: RememberSaveable.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u0003BE\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00028\u0000\u0012\u0010\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\r¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\u001f\u0010\u0017\u001a\u0004\u0018\u00018\u00002\u0010\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\r¢\u0006\u0002\u0010\u0018J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010\u001c\u001a\u00020\u001aH\u0016J\b\u0010\u001d\u001a\u00020\u001aH\u0002JK\u0010\u001e\u001a\u00020\u001a2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u00002\u0010\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\r¢\u0006\u0002\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00028\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012R\u0016\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Landroidx/compose/runtime/saveable/SaveableHolder;", "T", "Landroidx/compose/runtime/saveable/SaverScope;", "Landroidx/compose/runtime/RememberObserver;", "saver", "Landroidx/compose/runtime/saveable/Saver;", "", "registry", "Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "key", "", "value", "inputs", "", "(Landroidx/compose/runtime/saveable/Saver;Landroidx/compose/runtime/saveable/SaveableStateRegistry;Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/Object;)V", "entry", "Landroidx/compose/runtime/saveable/SaveableStateRegistry$Entry;", "[Ljava/lang/Object;", "Ljava/lang/Object;", "valueProvider", "Lkotlin/Function0;", "canBeSaved", "", "getValueIfInputsDidntChange", "([Ljava/lang/Object;)Ljava/lang/Object;", "onAbandoned", "", "onForgotten", "onRemembered", "register", "update", "runtime-saveable_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SaveableHolder<T> implements androidx.compose.runtime.saveable.SaverScope, androidx.compose.runtime.RememberObserver {
    private androidx.compose.runtime.saveable.SaveableStateRegistry.Entry entry;
    private java.lang.Object[] inputs;
    private java.lang.String key;
    private androidx.compose.runtime.saveable.SaveableStateRegistry registry;
    private androidx.compose.runtime.saveable.Saver<T, java.lang.Object> saver;
    private T value;
    private final kotlin.jvm.functions.Function0<java.lang.Object> valueProvider;

    public SaveableHolder(androidx.compose.runtime.saveable.Saver<T, java.lang.Object> r1, androidx.compose.runtime.saveable.SaveableStateRegistry r2, java.lang.String r3, T r4, java.lang.Object[] r5) {
            r0 = this;
            r0.<init>()
            r0.saver = r1
            r0.registry = r2
            r0.key = r3
            r0.value = r4
            r0.inputs = r5
            androidx.compose.runtime.saveable.SaveableHolder$valueProvider$1 r1 = new androidx.compose.runtime.saveable.SaveableHolder$valueProvider$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r0.valueProvider = r1
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.saveable.Saver access$getSaver$p(androidx.compose.runtime.saveable.SaveableHolder r0) {
            androidx.compose.runtime.saveable.Saver<T, java.lang.Object> r0 = r0.saver
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getValue$p(androidx.compose.runtime.saveable.SaveableHolder r0) {
            T r0 = r0.value
            return r0
    }

    private final void register() {
            r3 = this;
            androidx.compose.runtime.saveable.SaveableStateRegistry r0 = r3.registry
            androidx.compose.runtime.saveable.SaveableStateRegistry$Entry r1 = r3.entry
            if (r1 != 0) goto L1c
            if (r0 == 0) goto L1b
            kotlin.jvm.functions.Function0<java.lang.Object> r1 = r3.valueProvider
            java.lang.Object r1 = r1.invoke()
            androidx.compose.runtime.saveable.RememberSaveableKt.access$requireCanBeSaved(r0, r1)
            java.lang.String r1 = r3.key
            kotlin.jvm.functions.Function0<java.lang.Object> r2 = r3.valueProvider
            androidx.compose.runtime.saveable.SaveableStateRegistry$Entry r0 = r0.registerProvider(r1, r2)
            r3.entry = r0
        L1b:
            return
        L1c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "entry("
            r0.<init>(r1)
            androidx.compose.runtime.saveable.SaveableStateRegistry$Entry r1 = r3.entry
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ") is not null"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    @Override // androidx.compose.runtime.saveable.SaverScope
    public boolean canBeSaved(java.lang.Object r2) {
            r1 = this;
            androidx.compose.runtime.saveable.SaveableStateRegistry r0 = r1.registry
            if (r0 == 0) goto Ld
            boolean r2 = r0.canBeSaved(r2)
            if (r2 == 0) goto Lb
            goto Ld
        Lb:
            r2 = 0
            goto Le
        Ld:
            r2 = 1
        Le:
            return r2
    }

    public final T getValueIfInputsDidntChange(java.lang.Object[] r2) {
            r1 = this;
            java.lang.Object[] r0 = r1.inputs
            boolean r2 = java.util.Arrays.equals(r2, r0)
            if (r2 == 0) goto Lb
            T r2 = r1.value
            goto Lc
        Lb:
            r2 = 0
        Lc:
            return r2
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onAbandoned() {
            r1 = this;
            androidx.compose.runtime.saveable.SaveableStateRegistry$Entry r0 = r1.entry
            if (r0 == 0) goto L7
            r0.unregister()
        L7:
            return
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onForgotten() {
            r1 = this;
            androidx.compose.runtime.saveable.SaveableStateRegistry$Entry r0 = r1.entry
            if (r0 == 0) goto L7
            r0.unregister()
        L7:
            return
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onRemembered() {
            r0 = this;
            r0.register()
            return
    }

    public final void update(androidx.compose.runtime.saveable.Saver<T, java.lang.Object> r3, androidx.compose.runtime.saveable.SaveableStateRegistry r4, java.lang.String r5, T r6, java.lang.Object[] r7) {
            r2 = this;
            androidx.compose.runtime.saveable.SaveableStateRegistry r0 = r2.registry
            r1 = 1
            if (r0 == r4) goto L9
            r2.registry = r4
            r4 = r1
            goto La
        L9:
            r4 = 0
        La:
            java.lang.String r0 = r2.key
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 != 0) goto L15
            r2.key = r5
            goto L16
        L15:
            r1 = r4
        L16:
            r2.saver = r3
            r2.value = r6
            r2.inputs = r7
            androidx.compose.runtime.saveable.SaveableStateRegistry$Entry r3 = r2.entry
            if (r3 == 0) goto L2d
            if (r1 == 0) goto L2d
            if (r3 == 0) goto L27
            r3.unregister()
        L27:
            r3 = 0
            r2.entry = r3
            r2.register()
        L2d:
            return
    }
}
