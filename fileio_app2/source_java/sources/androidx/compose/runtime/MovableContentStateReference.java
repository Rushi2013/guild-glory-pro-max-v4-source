package androidx.compose.runtime;
/* compiled from: Composer.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B]\b\u0000\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u001a\u0010\u000b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r0\f\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011R\u0014\u0010\t\u001a\u00020\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R.\u0010\u000b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r0\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000f\u001a\u00020\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Landroidx/compose/runtime/MovableContentStateReference;", "", "content", "Landroidx/compose/runtime/MovableContent;", "parameter", "composition", "Landroidx/compose/runtime/ControlledComposition;", "slotTable", "Landroidx/compose/runtime/SlotTable;", "anchor", "Landroidx/compose/runtime/Anchor;", "invalidations", "", "Lkotlin/Pair;", "Landroidx/compose/runtime/RecomposeScopeImpl;", "locals", "Landroidx/compose/runtime/PersistentCompositionLocalMap;", "(Landroidx/compose/runtime/MovableContent;Ljava/lang/Object;Landroidx/compose/runtime/ControlledComposition;Landroidx/compose/runtime/SlotTable;Landroidx/compose/runtime/Anchor;Ljava/util/List;Landroidx/compose/runtime/PersistentCompositionLocalMap;)V", "getAnchor$runtime_release", "()Landroidx/compose/runtime/Anchor;", "getComposition$runtime_release", "()Landroidx/compose/runtime/ControlledComposition;", "getContent$runtime_release", "()Landroidx/compose/runtime/MovableContent;", "getInvalidations$runtime_release", "()Ljava/util/List;", "setInvalidations$runtime_release", "(Ljava/util/List;)V", "getLocals$runtime_release", "()Landroidx/compose/runtime/PersistentCompositionLocalMap;", "getParameter$runtime_release", "()Ljava/lang/Object;", "getSlotTable$runtime_release", "()Landroidx/compose/runtime/SlotTable;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MovableContentStateReference {
    public static final int $stable = 8;
    private final androidx.compose.runtime.Anchor anchor;
    private final androidx.compose.runtime.ControlledComposition composition;
    private final androidx.compose.runtime.MovableContent<java.lang.Object> content;
    private java.util.List<? extends kotlin.Pair<androidx.compose.runtime.RecomposeScopeImpl, ? extends java.lang.Object>> invalidations;
    private final androidx.compose.runtime.PersistentCompositionLocalMap locals;
    private final java.lang.Object parameter;
    private final androidx.compose.runtime.SlotTable slotTable;

    static {
            return
    }

    public MovableContentStateReference(androidx.compose.runtime.MovableContent<java.lang.Object> r1, java.lang.Object r2, androidx.compose.runtime.ControlledComposition r3, androidx.compose.runtime.SlotTable r4, androidx.compose.runtime.Anchor r5, java.util.List<? extends kotlin.Pair<androidx.compose.runtime.RecomposeScopeImpl, ? extends java.lang.Object>> r6, androidx.compose.runtime.PersistentCompositionLocalMap r7) {
            r0 = this;
            r0.<init>()
            r0.content = r1
            r0.parameter = r2
            r0.composition = r3
            r0.slotTable = r4
            r0.anchor = r5
            r0.invalidations = r6
            r0.locals = r7
            return
    }

    public final androidx.compose.runtime.Anchor getAnchor$runtime_release() {
            r1 = this;
            androidx.compose.runtime.Anchor r0 = r1.anchor
            return r0
    }

    public final androidx.compose.runtime.ControlledComposition getComposition$runtime_release() {
            r1 = this;
            androidx.compose.runtime.ControlledComposition r0 = r1.composition
            return r0
    }

    public final androidx.compose.runtime.MovableContent<java.lang.Object> getContent$runtime_release() {
            r1 = this;
            androidx.compose.runtime.MovableContent<java.lang.Object> r0 = r1.content
            return r0
    }

    public final java.util.List<kotlin.Pair<androidx.compose.runtime.RecomposeScopeImpl, java.lang.Object>> getInvalidations$runtime_release() {
            r1 = this;
            java.util.List<? extends kotlin.Pair<androidx.compose.runtime.RecomposeScopeImpl, ? extends java.lang.Object>> r0 = r1.invalidations
            return r0
    }

    public final androidx.compose.runtime.PersistentCompositionLocalMap getLocals$runtime_release() {
            r1 = this;
            androidx.compose.runtime.PersistentCompositionLocalMap r0 = r1.locals
            return r0
    }

    public final java.lang.Object getParameter$runtime_release() {
            r1 = this;
            java.lang.Object r0 = r1.parameter
            return r0
    }

    public final androidx.compose.runtime.SlotTable getSlotTable$runtime_release() {
            r1 = this;
            androidx.compose.runtime.SlotTable r0 = r1.slotTable
            return r0
    }

    public final void setInvalidations$runtime_release(java.util.List<? extends kotlin.Pair<androidx.compose.runtime.RecomposeScopeImpl, ? extends java.lang.Object>> r1) {
            r0 = this;
            r0.invalidations = r1
            return
    }
}
