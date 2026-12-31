package androidx.compose.runtime.changelist;
/* compiled from: Operation.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a(\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0002\u001a(\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\f\u001a\u00020\u0001H\u0002\u001a(\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¨\u0006\u0014"}, d2 = {"currentNodeIndex", "", "slots", "Landroidx/compose/runtime/SlotWriter;", "positionToInsert", "anchor", "Landroidx/compose/runtime/Anchor;", "applier", "Landroidx/compose/runtime/Applier;", "", "positionToParentOf", "", "index", "releaseMovableGroupAtCurrent", "composition", "Landroidx/compose/runtime/ControlledComposition;", "parentContext", "Landroidx/compose/runtime/CompositionContext;", "reference", "Landroidx/compose/runtime/MovableContentStateReference;", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class OperationKt {
    public static final /* synthetic */ int access$positionToInsert(androidx.compose.runtime.SlotWriter r0, androidx.compose.runtime.Anchor r1, androidx.compose.runtime.Applier r2) {
            int r0 = positionToInsert(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ void access$positionToParentOf(androidx.compose.runtime.SlotWriter r0, androidx.compose.runtime.Applier r1, int r2) {
            positionToParentOf(r0, r1, r2)
            return
    }

    public static final /* synthetic */ void access$releaseMovableGroupAtCurrent(androidx.compose.runtime.ControlledComposition r0, androidx.compose.runtime.CompositionContext r1, androidx.compose.runtime.MovableContentStateReference r2, androidx.compose.runtime.SlotWriter r3) {
            releaseMovableGroupAtCurrent(r0, r1, r2, r3)
            return
    }

    private static final int currentNodeIndex(androidx.compose.runtime.SlotWriter r6) {
            int r0 = r6.getCurrentGroup()
            int r1 = r6.getParent()
        L8:
            if (r1 < 0) goto L15
            boolean r2 = r6.isNode(r1)
            if (r2 != 0) goto L15
            int r1 = r6.parent(r1)
            goto L8
        L15:
            r2 = 1
            int r1 = r1 + r2
            r3 = 0
            r4 = r3
        L19:
            if (r1 >= r0) goto L3e
            boolean r5 = r6.indexInGroup(r0, r1)
            if (r5 == 0) goto L2b
            boolean r5 = r6.isNode(r1)
            if (r5 == 0) goto L28
            r4 = r3
        L28:
            int r1 = r1 + 1
            goto L19
        L2b:
            boolean r5 = r6.isNode(r1)
            if (r5 == 0) goto L33
            r5 = r2
            goto L37
        L33:
            int r5 = r6.nodeCount(r1)
        L37:
            int r4 = r4 + r5
            int r5 = r6.groupSize(r1)
            int r1 = r1 + r5
            goto L19
        L3e:
            return r4
    }

    private static final int positionToInsert(androidx.compose.runtime.SlotWriter r4, androidx.compose.runtime.Anchor r5, androidx.compose.runtime.Applier<java.lang.Object> r6) {
            int r5 = r4.anchorIndex(r5)
            int r0 = r4.getCurrentGroup()
            r1 = 1
            r2 = 0
            if (r0 >= r5) goto Le
            r0 = r1
            goto Lf
        Le:
            r0 = r2
        Lf:
            androidx.compose.runtime.ComposerKt.runtimeCheck(r0)
            positionToParentOf(r4, r6, r5)
            int r0 = currentNodeIndex(r4)
        L19:
            int r3 = r4.getCurrentGroup()
            if (r3 >= r5) goto L41
            boolean r3 = r4.indexInCurrentGroup(r5)
            if (r3 == 0) goto L3b
            boolean r3 = r4.isNode()
            if (r3 == 0) goto L37
            int r0 = r4.getCurrentGroup()
            java.lang.Object r0 = r4.node(r0)
            r6.down(r0)
            r0 = r2
        L37:
            r4.startGroup()
            goto L19
        L3b:
            int r3 = r4.skipGroup()
            int r0 = r0 + r3
            goto L19
        L41:
            int r4 = r4.getCurrentGroup()
            if (r4 != r5) goto L48
            goto L49
        L48:
            r1 = r2
        L49:
            androidx.compose.runtime.ComposerKt.runtimeCheck(r1)
            return r0
    }

    private static final void positionToParentOf(androidx.compose.runtime.SlotWriter r1, androidx.compose.runtime.Applier<java.lang.Object> r2, int r3) {
        L0:
            boolean r0 = r1.indexInParent(r3)
            if (r0 != 0) goto L1a
            r1.skipToGroupEnd()
            int r0 = r1.getParent()
            boolean r0 = r1.isNode(r0)
            if (r0 == 0) goto L16
            r2.up()
        L16:
            r1.endGroup()
            goto L0
        L1a:
            return
    }

    private static final void releaseMovableGroupAtCurrent(androidx.compose.runtime.ControlledComposition r5, androidx.compose.runtime.CompositionContext r6, androidx.compose.runtime.MovableContentStateReference r7, androidx.compose.runtime.SlotWriter r8) {
            androidx.compose.runtime.SlotTable r0 = new androidx.compose.runtime.SlotTable
            r0.<init>()
            boolean r1 = r8.getCollectingSourceInformation()
            if (r1 == 0) goto Le
            r0.collectSourceInformation()
        Le:
            boolean r1 = r8.getCollectingCalledInformation()
            if (r1 == 0) goto L17
            r0.collectCalledByInformation()
        L17:
            androidx.compose.runtime.SlotWriter r1 = r0.openWriter()
            r2 = 0
            r1.beginInsert()     // Catch: java.lang.Throwable -> L75
            androidx.compose.runtime.MovableContent r3 = r7.getContent$runtime_release()     // Catch: java.lang.Throwable -> L75
            r4 = 126665345(0x78cc281, float:2.1179178E-34)
            r1.startGroup(r4, r3)     // Catch: java.lang.Throwable -> L75
            r3 = 0
            r4 = 1
            androidx.compose.runtime.SlotWriter.markGroup$default(r1, r2, r4, r3)     // Catch: java.lang.Throwable -> L75
            java.lang.Object r3 = r7.getParameter$runtime_release()     // Catch: java.lang.Throwable -> L75
            r1.update(r3)     // Catch: java.lang.Throwable -> L75
            androidx.compose.runtime.Anchor r3 = r7.getAnchor$runtime_release()     // Catch: java.lang.Throwable -> L75
            java.util.List r8 = r8.moveTo(r3, r4, r1)     // Catch: java.lang.Throwable -> L75
            r1.skipGroup()     // Catch: java.lang.Throwable -> L75
            r1.endGroup()     // Catch: java.lang.Throwable -> L75
            r1.endInsert()     // Catch: java.lang.Throwable -> L75
            r1.close(r4)
            androidx.compose.runtime.MovableContentState r1 = new androidx.compose.runtime.MovableContentState
            r1.<init>(r0)
            androidx.compose.runtime.RecomposeScopeImpl$Companion r3 = androidx.compose.runtime.RecomposeScopeImpl.Companion
            boolean r3 = r3.hasAnchoredRecomposeScopes$runtime_release(r0, r8)
            if (r3 == 0) goto L71
            androidx.compose.runtime.changelist.OperationKt$releaseMovableGroupAtCurrent$movableContentRecomposeScopeOwner$1 r3 = new androidx.compose.runtime.changelist.OperationKt$releaseMovableGroupAtCurrent$movableContentRecomposeScopeOwner$1
            r3.<init>(r5, r7)
            androidx.compose.runtime.SlotWriter r5 = r0.openWriter()
            androidx.compose.runtime.RecomposeScopeImpl$Companion r0 = androidx.compose.runtime.RecomposeScopeImpl.Companion     // Catch: java.lang.Throwable -> L6c
            androidx.compose.runtime.RecomposeScopeOwner r3 = (androidx.compose.runtime.RecomposeScopeOwner) r3     // Catch: java.lang.Throwable -> L6c
            r0.adoptAnchoredScopes$runtime_release(r5, r8, r3)     // Catch: java.lang.Throwable -> L6c
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6c
            r5.close(r4)
            goto L71
        L6c:
            r6 = move-exception
            r5.close(r2)
            throw r6
        L71:
            r6.movableContentStateReleased$runtime_release(r7, r1)
            return
        L75:
            r5 = move-exception
            r1.close(r2)
            throw r5
    }
}
