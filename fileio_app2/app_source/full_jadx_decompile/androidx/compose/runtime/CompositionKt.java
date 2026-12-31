package androidx.compose.runtime;
/* compiled from: Composition.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0000\u001a\u001a\u0010\u000e\u001a\u00020\u000f2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u0012\u001a\u00020\u0013\u001a$\u0010\u000e\u001a\u00020\u000f2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\bH\u0007\u001a\u001c\u0010\u0014\u001a\u00020\t2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007\u001a$\u0010\u0014\u001a\u00020\t2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\bH\u0007\u001a\u001a\u0010\u0015\u001a\u00020\u00162\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u0012\u001a\u00020\u0013\u001a'\u0010\u0017\u001a\u0004\u0018\u0001H\u0018\"\u0004\b\u0000\u0010\u0018*\u00020\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00180\u0001H\u0000¢\u0006\u0002\u0010\u001a\u001a\u001c\u0010\u001b\u001a\u00020\u001c*\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0002\u001a(\u0010\u001b\u001a\u00020\u001c\"\u0004\b\u0000\u0010\u0018*\b\u0012\u0004\u0012\u0002H\u00180!2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0002\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001e\u0010\u0007\u001a\u00020\b*\u00020\t8GX\u0087\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\""}, d2 = {"CompositionImplServiceKey", "Landroidx/compose/runtime/CompositionServiceKey;", "Landroidx/compose/runtime/CompositionImpl;", "getCompositionImplServiceKey", "()Landroidx/compose/runtime/CompositionServiceKey;", "PendingApplyNoModifications", "", "recomposeCoroutineContext", "Lkotlin/coroutines/CoroutineContext;", "Landroidx/compose/runtime/ControlledComposition;", "getRecomposeCoroutineContext$annotations", "(Landroidx/compose/runtime/ControlledComposition;)V", "getRecomposeCoroutineContext", "(Landroidx/compose/runtime/ControlledComposition;)Lkotlin/coroutines/CoroutineContext;", "Composition", "Landroidx/compose/runtime/Composition;", "applier", "Landroidx/compose/runtime/Applier;", "parent", "Landroidx/compose/runtime/CompositionContext;", "ControlledComposition", "ReusableComposition", "Landroidx/compose/runtime/ReusableComposition;", "getCompositionService", "T", "key", "(Landroidx/compose/runtime/Composition;Landroidx/compose/runtime/CompositionServiceKey;)Ljava/lang/Object;", "swap", "", "Landroidx/collection/MutableIntList;", "a", "", "b", "", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CompositionKt {
    private static final androidx.compose.runtime.CompositionServiceKey<androidx.compose.runtime.CompositionImpl> CompositionImplServiceKey = null;
    private static final java.lang.Object PendingApplyNoModifications = null;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            androidx.compose.runtime.CompositionKt.PendingApplyNoModifications = r0
            androidx.compose.runtime.CompositionKt$CompositionImplServiceKey$1 r0 = new androidx.compose.runtime.CompositionKt$CompositionImplServiceKey$1
            r0.<init>()
            androidx.compose.runtime.CompositionServiceKey r0 = (androidx.compose.runtime.CompositionServiceKey) r0
            androidx.compose.runtime.CompositionKt.CompositionImplServiceKey = r0
            return
    }

    public static final androidx.compose.runtime.Composition Composition(androidx.compose.runtime.Applier<?> r7, androidx.compose.runtime.CompositionContext r8) {
            androidx.compose.runtime.CompositionImpl r6 = new androidx.compose.runtime.CompositionImpl
            r4 = 4
            r5 = 0
            r3 = 0
            r0 = r6
            r1 = r8
            r2 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.runtime.Composition r6 = (androidx.compose.runtime.Composition) r6
            return r6
    }

    public static final androidx.compose.runtime.Composition Composition(androidx.compose.runtime.Applier<?> r1, androidx.compose.runtime.CompositionContext r2, kotlin.coroutines.CoroutineContext r3) {
            androidx.compose.runtime.CompositionImpl r0 = new androidx.compose.runtime.CompositionImpl
            r0.<init>(r2, r1, r3)
            androidx.compose.runtime.Composition r0 = (androidx.compose.runtime.Composition) r0
            return r0
    }

    public static final androidx.compose.runtime.ControlledComposition ControlledComposition(androidx.compose.runtime.Applier<?> r7, androidx.compose.runtime.CompositionContext r8) {
            androidx.compose.runtime.CompositionImpl r6 = new androidx.compose.runtime.CompositionImpl
            r4 = 4
            r5 = 0
            r3 = 0
            r0 = r6
            r1 = r8
            r2 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.runtime.ControlledComposition r6 = (androidx.compose.runtime.ControlledComposition) r6
            return r6
    }

    public static final androidx.compose.runtime.ControlledComposition ControlledComposition(androidx.compose.runtime.Applier<?> r1, androidx.compose.runtime.CompositionContext r2, kotlin.coroutines.CoroutineContext r3) {
            androidx.compose.runtime.CompositionImpl r0 = new androidx.compose.runtime.CompositionImpl
            r0.<init>(r2, r1, r3)
            androidx.compose.runtime.ControlledComposition r0 = (androidx.compose.runtime.ControlledComposition) r0
            return r0
    }

    public static final androidx.compose.runtime.ReusableComposition ReusableComposition(androidx.compose.runtime.Applier<?> r7, androidx.compose.runtime.CompositionContext r8) {
            androidx.compose.runtime.CompositionImpl r6 = new androidx.compose.runtime.CompositionImpl
            r4 = 4
            r5 = 0
            r3 = 0
            r0 = r6
            r1 = r8
            r2 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.runtime.ReusableComposition r6 = (androidx.compose.runtime.ReusableComposition) r6
            return r6
    }

    public static final /* synthetic */ java.lang.Object access$getPendingApplyNoModifications$p() {
            java.lang.Object r0 = androidx.compose.runtime.CompositionKt.PendingApplyNoModifications
            return r0
    }

    public static final /* synthetic */ void access$swap(androidx.collection.MutableIntList r0, int r1, int r2) {
            swap(r0, r1, r2)
            return
    }

    public static final /* synthetic */ void access$swap(java.util.List r0, int r1, int r2) {
            swap(r0, r1, r2)
            return
    }

    public static final androidx.compose.runtime.CompositionServiceKey<androidx.compose.runtime.CompositionImpl> getCompositionImplServiceKey() {
            androidx.compose.runtime.CompositionServiceKey<androidx.compose.runtime.CompositionImpl> r0 = androidx.compose.runtime.CompositionKt.CompositionImplServiceKey
            return r0
    }

    public static final <T> T getCompositionService(androidx.compose.runtime.Composition r2, androidx.compose.runtime.CompositionServiceKey<T> r3) {
            boolean r0 = r2 instanceof androidx.compose.runtime.CompositionServices
            r1 = 0
            if (r0 == 0) goto L8
            androidx.compose.runtime.CompositionServices r2 = (androidx.compose.runtime.CompositionServices) r2
            goto L9
        L8:
            r2 = r1
        L9:
            if (r2 == 0) goto Lf
            java.lang.Object r1 = r2.getCompositionService(r3)
        Lf:
            return r1
    }

    public static final kotlin.coroutines.CoroutineContext getRecomposeCoroutineContext(androidx.compose.runtime.ControlledComposition r1) {
            boolean r0 = r1 instanceof androidx.compose.runtime.CompositionImpl
            if (r0 == 0) goto L7
            androidx.compose.runtime.CompositionImpl r1 = (androidx.compose.runtime.CompositionImpl) r1
            goto L8
        L7:
            r1 = 0
        L8:
            if (r1 == 0) goto L10
            kotlin.coroutines.CoroutineContext r1 = r1.getRecomposeContext()
            if (r1 != 0) goto L14
        L10:
            kotlin.coroutines.EmptyCoroutineContext r1 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
        L14:
            return r1
    }

    public static /* synthetic */ void getRecomposeCoroutineContext$annotations(androidx.compose.runtime.ControlledComposition r0) {
            return
    }

    private static final void swap(androidx.collection.MutableIntList r2, int r3, int r4) {
            int r0 = r2.get(r3)
            int r1 = r2.get(r4)
            r2.set(r3, r1)
            r2.set(r4, r0)
            return
    }

    private static final <T> void swap(java.util.List<T> r2, int r3, int r4) {
            java.lang.Object r0 = r2.get(r3)
            java.lang.Object r1 = r2.get(r4)
            r2.set(r3, r1)
            r2.set(r4, r0)
            return
    }
}
