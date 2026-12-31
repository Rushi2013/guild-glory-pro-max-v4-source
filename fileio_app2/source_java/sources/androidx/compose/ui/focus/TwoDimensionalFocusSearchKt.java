package androidx.compose.ui.focus;
/* compiled from: TwoDimensionalFocusSearch.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a2\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a2\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\f\u001a\f\u0010\u0012\u001a\u00020\u0013*\u00020\u0013H\u0002\u001a\f\u0010\u0014\u001a\u00020\u0006*\u00020\u0006H\u0002\u001a\u001a\u0010\u0015\u001a\u00020\u0016*\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u0019H\u0002\u001a.\u0010\u001a\u001a\u0004\u0018\u00010\u0013*\b\u0012\u0004\u0012\u00020\u00130\u00192\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a2\u0010\u001e\u001a\u00020\u0004*\u00020\u00132\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00040 H\u0000ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001a:\u0010#\u001a\u00020\u0004*\u00020\u00132\u0006\u0010$\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00040 H\u0002ø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001a:\u0010'\u001a\u00020\u0004*\u00020\u00132\u0006\u0010$\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00040 H\u0002ø\u0001\u0000¢\u0006\u0004\b(\u0010&\u001a\f\u0010)\u001a\u00020\u0006*\u00020\u0006H\u0002\u001a>\u0010*\u001a\u0004\u0018\u00010\u0004*\u00020\u00132\u0006\u0010\t\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00040 H\u0000ø\u0001\u0000¢\u0006\u0004\b,\u0010-\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006."}, d2 = {"InvalidFocusDirection", "", "NoActiveChild", "beamBeats", "", "source", "Landroidx/compose/ui/geometry/Rect;", "rect1", "rect2", "direction", "Landroidx/compose/ui/focus/FocusDirection;", "beamBeats-I7lrPNg", "(Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/geometry/Rect;I)Z", "isBetterCandidate", "proposedCandidate", "currentCandidate", "focusedRect", "isBetterCandidate-I7lrPNg", "activeNode", "Landroidx/compose/ui/focus/FocusTargetNode;", "bottomRight", "collectAccessibleChildren", "", "Landroidx/compose/ui/node/DelegatableNode;", "accessibleChildren", "Landroidx/compose/runtime/collection/MutableVector;", "findBestCandidate", "focusRect", "findBestCandidate-4WY_MpI", "(Landroidx/compose/runtime/collection/MutableVector;Landroidx/compose/ui/geometry/Rect;I)Landroidx/compose/ui/focus/FocusTargetNode;", "findChildCorrespondingToFocusEnter", "onFound", "Lkotlin/Function1;", "findChildCorrespondingToFocusEnter--OM-vw8", "(Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Z", "generateAndSearchChildren", "focusedItem", "generateAndSearchChildren-4C6V_qg", "(Landroidx/compose/ui/focus/FocusTargetNode;Landroidx/compose/ui/geometry/Rect;ILkotlin/jvm/functions/Function1;)Z", "searchChildren", "searchChildren-4C6V_qg", "topLeft", "twoDimensionalFocusSearch", "previouslyFocusedRect", "twoDimensionalFocusSearch-sMXa3k8", "(Landroidx/compose/ui/focus/FocusTargetNode;ILandroidx/compose/ui/geometry/Rect;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TwoDimensionalFocusSearchKt {
    private static final java.lang.String InvalidFocusDirection = "This function should only be used for 2-D focus search";
    private static final java.lang.String NoActiveChild = "ActiveParent must have a focusedChild";

    /* compiled from: TwoDimensionalFocusSearch.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.focus.FocusStateImpl[] r0 = androidx.compose.ui.focus.FocusStateImpl.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.ActiveParent     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Active     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Captured     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Inactive     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.compose.ui.focus.TwoDimensionalFocusSearchKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* renamed from: access$searchChildren-4C6V_qg  reason: not valid java name */
    public static final /* synthetic */ boolean m3557access$searchChildren4C6V_qg(androidx.compose.ui.focus.FocusTargetNode r0, androidx.compose.ui.geometry.Rect r1, int r2, kotlin.jvm.functions.Function1 r3) {
            boolean r0 = m3563searchChildren4C6V_qg(r0, r1, r2, r3)
            return r0
    }

    private static final androidx.compose.ui.focus.FocusTargetNode activeNode(androidx.compose.ui.focus.FocusTargetNode r2) {
            androidx.compose.ui.focus.FocusStateImpl r0 = r2.getFocusState()
            androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.ActiveParent
            if (r0 != r1) goto L1b
            androidx.compose.ui.focus.FocusTargetNode r2 = androidx.compose.ui.focus.FocusTraversalKt.findActiveFocusNode(r2)
            if (r2 == 0) goto Lf
            return r2
        Lf:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "ActiveParent must have a focusedChild"
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
        L1b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "Searching for active node in inactive hierarchy"
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
    }

    /* renamed from: beamBeats-I7lrPNg  reason: not valid java name */
    private static final boolean m3558beamBeatsI7lrPNg(androidx.compose.ui.geometry.Rect r3, androidx.compose.ui.geometry.Rect r4, androidx.compose.ui.geometry.Rect r5, int r6) {
            boolean r0 = beamBeats_I7lrPNg$inSourceBeam(r5, r6, r3)
            r1 = 0
            if (r0 != 0) goto L3d
            boolean r0 = beamBeats_I7lrPNg$inSourceBeam(r4, r6, r3)
            if (r0 != 0) goto Le
            goto L3d
        Le:
            boolean r0 = beamBeats_I7lrPNg$isInDirectionOfSearch(r5, r6, r3)
            r2 = 1
            if (r0 != 0) goto L17
        L15:
            r1 = r2
            goto L3d
        L17:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3520getLeftdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r6, r0)
            if (r0 != 0) goto L15
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3523getRightdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r6, r0)
            if (r0 == 0) goto L30
            goto L15
        L30:
            float r4 = beamBeats_I7lrPNg$majorAxisDistance$6(r4, r6, r3)
            float r3 = beamBeats_I7lrPNg$majorAxisDistanceToFarEdge(r5, r6, r3)
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 >= 0) goto L3d
            goto L15
        L3d:
            return r1
    }

    private static final boolean beamBeats_I7lrPNg$inSourceBeam(androidx.compose.ui.geometry.Rect r3, int r4, androidx.compose.ui.geometry.Rect r5) {
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3520getLeftdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
            r1 = 1
            if (r0 == 0) goto Lf
            r0 = r1
            goto L19
        Lf:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3523getRightdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
        L19:
            r2 = 0
            if (r0 == 0) goto L37
            float r4 = r3.getBottom()
            float r0 = r5.getTop()
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 <= 0) goto L35
            float r3 = r3.getTop()
            float r4 = r5.getBottom()
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L35
            goto L69
        L35:
            r1 = r2
            goto L69
        L37:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3524getUpdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
            if (r0 == 0) goto L45
            r4 = r1
            goto L4f
        L45:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3517getDowndhqQ8s()
            boolean r4 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
        L4f:
            if (r4 == 0) goto L6a
            float r4 = r3.getRight()
            float r0 = r5.getLeft()
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 <= 0) goto L35
            float r3 = r3.getLeft()
            float r4 = r5.getRight()
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L35
        L69:
            return r1
        L6a:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "This function should only be used for 2-D focus search"
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    private static final boolean beamBeats_I7lrPNg$isInDirectionOfSearch(androidx.compose.ui.geometry.Rect r3, int r4, androidx.compose.ui.geometry.Rect r5) {
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3520getLeftdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L1d
            float r4 = r5.getLeft()
            float r3 = r3.getRight()
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 < 0) goto L1b
            goto L67
        L1b:
            r1 = r2
            goto L67
        L1d:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3523getRightdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
            if (r0 == 0) goto L36
            float r4 = r5.getRight()
            float r3 = r3.getLeft()
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 > 0) goto L1b
            goto L67
        L36:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3524getUpdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
            if (r0 == 0) goto L4f
            float r4 = r5.getTop()
            float r3 = r3.getBottom()
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 < 0) goto L1b
            goto L67
        L4f:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3517getDowndhqQ8s()
            boolean r4 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
            if (r4 == 0) goto L68
            float r4 = r5.getBottom()
            float r3 = r3.getTop()
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 > 0) goto L1b
        L67:
            return r1
        L68:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "This function should only be used for 2-D focus search"
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    private static final float beamBeats_I7lrPNg$majorAxisDistance$6(androidx.compose.ui.geometry.Rect r1, int r2, androidx.compose.ui.geometry.Rect r3) {
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3520getLeftdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r2, r0)
            if (r0 == 0) goto L16
            float r2 = r3.getLeft()
            float r1 = r1.getRight()
        L14:
            float r2 = r2 - r1
            goto L57
        L16:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3523getRightdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r2, r0)
            if (r0 == 0) goto L2d
            float r1 = r1.getLeft()
            float r2 = r3.getRight()
        L2a:
            float r2 = r1 - r2
            goto L57
        L2d:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3524getUpdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r2, r0)
            if (r0 == 0) goto L42
            float r2 = r3.getTop()
            float r1 = r1.getBottom()
            goto L14
        L42:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3517getDowndhqQ8s()
            boolean r2 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r2, r0)
            if (r2 == 0) goto L5d
            float r1 = r1.getTop()
            float r2 = r3.getBottom()
            goto L2a
        L57:
            r1 = 0
            float r1 = java.lang.Math.max(r1, r2)
            return r1
        L5d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "This function should only be used for 2-D focus search"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    private static final float beamBeats_I7lrPNg$majorAxisDistanceToFarEdge(androidx.compose.ui.geometry.Rect r1, int r2, androidx.compose.ui.geometry.Rect r3) {
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3520getLeftdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r2, r0)
            if (r0 == 0) goto L16
            float r2 = r3.getLeft()
            float r1 = r1.getLeft()
        L14:
            float r2 = r2 - r1
            goto L57
        L16:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3523getRightdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r2, r0)
            if (r0 == 0) goto L2d
            float r1 = r1.getRight()
            float r2 = r3.getRight()
        L2a:
            float r2 = r1 - r2
            goto L57
        L2d:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3524getUpdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r2, r0)
            if (r0 == 0) goto L42
            float r2 = r3.getTop()
            float r1 = r1.getTop()
            goto L14
        L42:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3517getDowndhqQ8s()
            boolean r2 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r2, r0)
            if (r2 == 0) goto L5e
            float r1 = r1.getBottom()
            float r2 = r3.getBottom()
            goto L2a
        L57:
            r1 = 1065353216(0x3f800000, float:1.0)
            float r1 = java.lang.Math.max(r1, r2)
            return r1
        L5e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "This function should only be used for 2-D focus search"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    private static final androidx.compose.ui.geometry.Rect bottomRight(androidx.compose.ui.geometry.Rect r4) {
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            float r1 = r4.getRight()
            float r2 = r4.getBottom()
            float r3 = r4.getRight()
            float r4 = r4.getBottom()
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    private static final void collectAccessibleChildren(androidx.compose.ui.node.DelegatableNode r10, androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.focus.FocusTargetNode> r11) {
            r0 = 1024(0x400, float:1.435E-42)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r1 = r10.getNode()
            boolean r1 = r1.isAttached()
            if (r1 == 0) goto Ld1
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            r2 = 16
            androidx.compose.ui.Modifier$Node[] r3 = new androidx.compose.ui.Modifier.Node[r2]
            r4 = 0
            r1.<init>(r3, r4)
            androidx.compose.ui.Modifier$Node r3 = r10.getNode()
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            if (r3 != 0) goto L2c
            androidx.compose.ui.Modifier$Node r10 = r10.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r10)
            goto L2f
        L2c:
            r1.add(r3)
        L2f:
            boolean r10 = r1.isNotEmpty()
            if (r10 == 0) goto Ld0
            int r10 = r1.getSize()
            r3 = 1
            int r10 = r10 - r3
            java.lang.Object r10 = r1.removeAt(r10)
            androidx.compose.ui.Modifier$Node r10 = (androidx.compose.ui.Modifier.Node) r10
            int r5 = r10.getAggregateChildKindSet$ui_release()
            r5 = r5 & r0
            if (r5 != 0) goto L4c
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r1, r10)
            goto L2f
        L4c:
            if (r10 == 0) goto L2f
            int r5 = r10.getKindSet$ui_release()
            r5 = r5 & r0
            if (r5 == 0) goto Lca
            r5 = 0
            r6 = r5
        L57:
            if (r10 == 0) goto L2f
            boolean r7 = r10 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r7 == 0) goto L85
            androidx.compose.ui.focus.FocusTargetNode r10 = (androidx.compose.ui.focus.FocusTargetNode) r10
            boolean r7 = r10.isAttached()
            if (r7 == 0) goto Lc5
            r7 = r10
            androidx.compose.ui.node.DelegatableNode r7 = (androidx.compose.ui.node.DelegatableNode) r7
            androidx.compose.ui.node.LayoutNode r8 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r7)
            boolean r8 = r8.isDeactivated()
            if (r8 == 0) goto L73
            goto Lc5
        L73:
            androidx.compose.ui.focus.FocusProperties r8 = r10.fetchFocusProperties$ui_release()
            boolean r8 = r8.getCanFocus()
            if (r8 == 0) goto L81
            r11.add(r10)
            goto Lc5
        L81:
            collectAccessibleChildren(r7, r11)
            goto Lc5
        L85:
            int r7 = r10.getKindSet$ui_release()
            r7 = r7 & r0
            if (r7 == 0) goto Lc5
            boolean r7 = r10 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto Lc5
            r7 = r10
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r8 = r4
        L98:
            if (r7 == 0) goto Lc2
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r0
            if (r9 == 0) goto Lbd
            int r8 = r8 + 1
            if (r8 != r3) goto La7
            r10 = r7
            goto Lbd
        La7:
            if (r6 != 0) goto Lb0
            androidx.compose.runtime.collection.MutableVector r6 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r2]
            r6.<init>(r9, r4)
        Lb0:
            if (r10 == 0) goto Lb8
            if (r6 == 0) goto Lb7
            r6.add(r10)
        Lb7:
            r10 = r5
        Lb8:
            if (r6 == 0) goto Lbd
            r6.add(r7)
        Lbd:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto L98
        Lc2:
            if (r8 != r3) goto Lc5
            goto L57
        Lc5:
            androidx.compose.ui.Modifier$Node r10 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r6)
            goto L57
        Lca:
            androidx.compose.ui.Modifier$Node r10 = r10.getChild$ui_release()
            goto L4c
        Ld0:
            return
        Ld1:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "visitChildren called on an unattached node"
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
    }

    /* renamed from: findBestCandidate-4WY_MpI  reason: not valid java name */
    private static final androidx.compose.ui.focus.FocusTargetNode m3559findBestCandidate4WY_MpI(androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.focus.FocusTargetNode> r7, androidx.compose.ui.geometry.Rect r8, int r9) {
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3520getLeftdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r9, r0)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L19
            float r0 = r8.getWidth()
            float r2 = (float) r2
            float r0 = r0 + r2
            androidx.compose.ui.geometry.Rect r0 = r8.translate(r0, r1)
            goto L5f
        L19:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3523getRightdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r9, r0)
            if (r0 == 0) goto L31
            float r0 = r8.getWidth()
            float r2 = (float) r2
            float r0 = r0 + r2
            float r0 = -r0
            androidx.compose.ui.geometry.Rect r0 = r8.translate(r0, r1)
            goto L5f
        L31:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3524getUpdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r9, r0)
            if (r0 == 0) goto L48
            float r0 = r8.getHeight()
            float r2 = (float) r2
            float r0 = r0 + r2
            androidx.compose.ui.geometry.Rect r0 = r8.translate(r1, r0)
            goto L5f
        L48:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3517getDowndhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r9, r0)
            if (r0 == 0) goto L86
            float r0 = r8.getHeight()
            float r2 = (float) r2
            float r0 = r0 + r2
            float r0 = -r0
            androidx.compose.ui.geometry.Rect r0 = r8.translate(r1, r0)
        L5f:
            int r1 = r7.getSize()
            r2 = 0
            if (r1 <= 0) goto L85
            java.lang.Object[] r7 = r7.getContent()
            r3 = 0
        L6b:
            r4 = r7[r3]
            androidx.compose.ui.focus.FocusTargetNode r4 = (androidx.compose.ui.focus.FocusTargetNode) r4
            boolean r5 = androidx.compose.ui.focus.FocusTraversalKt.isEligibleForFocusSearch(r4)
            if (r5 == 0) goto L81
            androidx.compose.ui.geometry.Rect r5 = androidx.compose.ui.focus.FocusTraversalKt.focusRect(r4)
            boolean r6 = m3562isBetterCandidateI7lrPNg(r5, r0, r8, r9)
            if (r6 == 0) goto L81
            r2 = r4
            r0 = r5
        L81:
            int r3 = r3 + 1
            if (r3 < r1) goto L6b
        L85:
            return r2
        L86:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "This function should only be used for 2-D focus search"
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
    }

    /* renamed from: findChildCorrespondingToFocusEnter--OM-vw8  reason: not valid java name */
    public static final boolean m3560findChildCorrespondingToFocusEnterOMvw8(androidx.compose.ui.focus.FocusTargetNode r4, int r5, kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusTargetNode, java.lang.Boolean> r6) {
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.ui.focus.FocusTargetNode[] r1 = new androidx.compose.ui.focus.FocusTargetNode[r1]
            r2 = 0
            r0.<init>(r1, r2)
            r1 = r4
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            collectAccessibleChildren(r1, r0)
            int r1 = r0.getSize()
            r3 = 1
            if (r1 > r3) goto L34
            boolean r4 = r0.isEmpty()
            if (r4 == 0) goto L1f
            r4 = 0
            goto L25
        L1f:
            java.lang.Object[] r4 = r0.getContent()
            r4 = r4[r2]
        L25:
            androidx.compose.ui.focus.FocusTargetNode r4 = (androidx.compose.ui.focus.FocusTargetNode) r4
            if (r4 == 0) goto L33
            java.lang.Object r4 = r6.invoke(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r2 = r4.booleanValue()
        L33:
            return r2
        L34:
            androidx.compose.ui.focus.FocusDirection$Companion r1 = androidx.compose.ui.focus.FocusDirection.Companion
            int r1 = r1.m3518getEnterdhqQ8s()
            boolean r1 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r5, r1)
            if (r1 == 0) goto L46
            androidx.compose.ui.focus.FocusDirection$Companion r5 = androidx.compose.ui.focus.FocusDirection.Companion
            int r5 = r5.m3523getRightdhqQ8s()
        L46:
            androidx.compose.ui.focus.FocusDirection$Companion r1 = androidx.compose.ui.focus.FocusDirection.Companion
            int r1 = r1.m3523getRightdhqQ8s()
            boolean r1 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r5, r1)
            if (r1 == 0) goto L54
            r1 = r3
            goto L5e
        L54:
            androidx.compose.ui.focus.FocusDirection$Companion r1 = androidx.compose.ui.focus.FocusDirection.Companion
            int r1 = r1.m3517getDowndhqQ8s()
            boolean r1 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r5, r1)
        L5e:
            if (r1 == 0) goto L69
            androidx.compose.ui.geometry.Rect r4 = androidx.compose.ui.focus.FocusTraversalKt.focusRect(r4)
            androidx.compose.ui.geometry.Rect r4 = topLeft(r4)
            goto L8a
        L69:
            androidx.compose.ui.focus.FocusDirection$Companion r1 = androidx.compose.ui.focus.FocusDirection.Companion
            int r1 = r1.m3520getLeftdhqQ8s()
            boolean r1 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r5, r1)
            if (r1 == 0) goto L76
            goto L80
        L76:
            androidx.compose.ui.focus.FocusDirection$Companion r1 = androidx.compose.ui.focus.FocusDirection.Companion
            int r1 = r1.m3524getUpdhqQ8s()
            boolean r3 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r5, r1)
        L80:
            if (r3 == 0) goto L9b
            androidx.compose.ui.geometry.Rect r4 = androidx.compose.ui.focus.FocusTraversalKt.focusRect(r4)
            androidx.compose.ui.geometry.Rect r4 = bottomRight(r4)
        L8a:
            androidx.compose.ui.focus.FocusTargetNode r4 = m3559findBestCandidate4WY_MpI(r0, r4, r5)
            if (r4 == 0) goto L9a
            java.lang.Object r4 = r6.invoke(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r2 = r4.booleanValue()
        L9a:
            return r2
        L9b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "This function should only be used for 2-D focus search"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
    }

    /* renamed from: generateAndSearchChildren-4C6V_qg  reason: not valid java name */
    private static final boolean m3561generateAndSearchChildren4C6V_qg(androidx.compose.ui.focus.FocusTargetNode r1, androidx.compose.ui.geometry.Rect r2, int r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusTargetNode, java.lang.Boolean> r4) {
            boolean r0 = m3563searchChildren4C6V_qg(r1, r2, r3, r4)
            if (r0 == 0) goto L8
            r1 = 1
            return r1
        L8:
            androidx.compose.ui.focus.TwoDimensionalFocusSearchKt$generateAndSearchChildren$1 r0 = new androidx.compose.ui.focus.TwoDimensionalFocusSearchKt$generateAndSearchChildren$1
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            java.lang.Object r1 = androidx.compose.ui.focus.BeyondBoundsLayoutKt.m3507searchBeyondBoundsOMvw8(r1, r3, r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L1c
            boolean r1 = r1.booleanValue()
            goto L1d
        L1c:
            r1 = 0
        L1d:
            return r1
    }

    /* renamed from: isBetterCandidate-I7lrPNg  reason: not valid java name */
    private static final boolean m3562isBetterCandidateI7lrPNg(androidx.compose.ui.geometry.Rect r5, androidx.compose.ui.geometry.Rect r6, androidx.compose.ui.geometry.Rect r7, int r8) {
            boolean r0 = isBetterCandidate_I7lrPNg$isCandidate(r5, r8, r7)
            r1 = 0
            if (r0 != 0) goto L8
            goto L2c
        L8:
            boolean r0 = isBetterCandidate_I7lrPNg$isCandidate(r6, r8, r7)
            r2 = 1
            if (r0 != 0) goto L11
        Lf:
            r1 = r2
            goto L2c
        L11:
            boolean r0 = m3558beamBeatsI7lrPNg(r7, r5, r6, r8)
            if (r0 == 0) goto L18
            goto Lf
        L18:
            boolean r0 = m3558beamBeatsI7lrPNg(r7, r6, r5, r8)
            if (r0 == 0) goto L1f
            goto L2c
        L1f:
            long r3 = isBetterCandidate_I7lrPNg$weightedDistance(r8, r7, r5)
            long r5 = isBetterCandidate_I7lrPNg$weightedDistance(r8, r7, r6)
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 >= 0) goto L2c
            goto Lf
        L2c:
            return r1
    }

    private static final boolean isBetterCandidate_I7lrPNg$isCandidate(androidx.compose.ui.geometry.Rect r3, int r4, androidx.compose.ui.geometry.Rect r5) {
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3520getLeftdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L37
            float r4 = r5.getRight()
            float r0 = r3.getRight()
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 > 0) goto L26
            float r4 = r5.getLeft()
            float r0 = r3.getRight()
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 < 0) goto L34
        L26:
            float r4 = r5.getLeft()
            float r3 = r3.getLeft()
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 <= 0) goto L34
            goto Lc9
        L34:
            r1 = r2
            goto Lc9
        L37:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3523getRightdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
            if (r0 == 0) goto L68
            float r4 = r5.getLeft()
            float r0 = r3.getLeft()
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 < 0) goto L5b
            float r4 = r5.getRight()
            float r0 = r3.getLeft()
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 > 0) goto L34
        L5b:
            float r4 = r5.getRight()
            float r3 = r3.getRight()
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 >= 0) goto L34
            goto Lc9
        L68:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3524getUpdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
            if (r0 == 0) goto L99
            float r4 = r5.getBottom()
            float r0 = r3.getBottom()
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 > 0) goto L8c
            float r4 = r5.getTop()
            float r0 = r3.getBottom()
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 < 0) goto L34
        L8c:
            float r4 = r5.getTop()
            float r3 = r3.getTop()
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 <= 0) goto L34
            goto Lc9
        L99:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3517getDowndhqQ8s()
            boolean r4 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
            if (r4 == 0) goto Lca
            float r4 = r5.getTop()
            float r0 = r3.getTop()
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 < 0) goto Lbd
            float r4 = r5.getBottom()
            float r0 = r3.getTop()
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 > 0) goto L34
        Lbd:
            float r4 = r5.getBottom()
            float r3 = r3.getBottom()
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 >= 0) goto L34
        Lc9:
            return r1
        Lca:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "This function should only be used for 2-D focus search"
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    private static final float isBetterCandidate_I7lrPNg$majorAxisDistance(androidx.compose.ui.geometry.Rect r1, int r2, androidx.compose.ui.geometry.Rect r3) {
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3520getLeftdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r2, r0)
            if (r0 == 0) goto L16
            float r2 = r3.getLeft()
            float r1 = r1.getRight()
        L14:
            float r2 = r2 - r1
            goto L57
        L16:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3523getRightdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r2, r0)
            if (r0 == 0) goto L2d
            float r1 = r1.getLeft()
            float r2 = r3.getRight()
        L2a:
            float r2 = r1 - r2
            goto L57
        L2d:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3524getUpdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r2, r0)
            if (r0 == 0) goto L42
            float r2 = r3.getTop()
            float r1 = r1.getBottom()
            goto L14
        L42:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3517getDowndhqQ8s()
            boolean r2 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r2, r0)
            if (r2 == 0) goto L5d
            float r1 = r1.getTop()
            float r2 = r3.getBottom()
            goto L2a
        L57:
            r1 = 0
            float r1 = java.lang.Math.max(r1, r2)
            return r1
        L5d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "This function should only be used for 2-D focus search"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    private static final float isBetterCandidate_I7lrPNg$minorAxisDistance(androidx.compose.ui.geometry.Rect r3, int r4, androidx.compose.ui.geometry.Rect r5) {
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3520getLeftdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
            r1 = 1
            if (r0 == 0) goto Lf
            r0 = r1
            goto L19
        Lf:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3523getRightdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
        L19:
            r2 = 2
            if (r0 == 0) goto L33
            float r4 = r5.getTop()
            float r5 = r5.getHeight()
            float r0 = (float) r2
            float r5 = r5 / r0
            float r4 = r4 + r5
            float r5 = r3.getTop()
            float r3 = r3.getHeight()
        L2f:
            float r3 = r3 / r0
            float r5 = r5 + r3
            float r4 = r4 - r5
            goto L60
        L33:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3524getUpdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
            if (r0 == 0) goto L40
            goto L4a
        L40:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3517getDowndhqQ8s()
            boolean r1 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r4, r0)
        L4a:
            if (r1 == 0) goto L61
            float r4 = r5.getLeft()
            float r5 = r5.getWidth()
            float r0 = (float) r2
            float r5 = r5 / r0
            float r4 = r4 + r5
            float r5 = r3.getLeft()
            float r3 = r3.getWidth()
            goto L2f
        L60:
            return r4
        L61:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "This function should only be used for 2-D focus search"
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    private static final long isBetterCandidate_I7lrPNg$weightedDistance(int r4, androidx.compose.ui.geometry.Rect r5, androidx.compose.ui.geometry.Rect r6) {
            float r0 = isBetterCandidate_I7lrPNg$majorAxisDistance(r6, r4, r5)
            float r0 = java.lang.Math.abs(r0)
            long r0 = (long) r0
            float r4 = isBetterCandidate_I7lrPNg$minorAxisDistance(r6, r4, r5)
            float r4 = java.lang.Math.abs(r4)
            long r4 = (long) r4
            r6 = 13
            long r2 = (long) r6
            long r2 = r2 * r0
            long r2 = r2 * r0
            long r4 = r4 * r4
            long r2 = r2 + r4
            return r2
    }

    /* renamed from: searchChildren-4C6V_qg  reason: not valid java name */
    private static final boolean m3563searchChildren4C6V_qg(androidx.compose.ui.focus.FocusTargetNode r11, androidx.compose.ui.geometry.Rect r12, int r13, kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusTargetNode, java.lang.Boolean> r14) {
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.ui.focus.FocusTargetNode[] r2 = new androidx.compose.ui.focus.FocusTargetNode[r1]
            r3 = 0
            r0.<init>(r2, r3)
            androidx.compose.ui.node.DelegatableNode r11 = (androidx.compose.ui.node.DelegatableNode) r11
            r2 = 1024(0x400, float:1.435E-42)
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            androidx.compose.ui.Modifier$Node r4 = r11.getNode()
            boolean r4 = r4.isAttached()
            if (r4 == 0) goto Lea
            androidx.compose.runtime.collection.MutableVector r4 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r5 = new androidx.compose.ui.Modifier.Node[r1]
            r4.<init>(r5, r3)
            androidx.compose.ui.Modifier$Node r5 = r11.getNode()
            androidx.compose.ui.Modifier$Node r5 = r5.getChild$ui_release()
            if (r5 != 0) goto L35
            androidx.compose.ui.Modifier$Node r11 = r11.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r4, r11)
            goto L38
        L35:
            r4.add(r5)
        L38:
            boolean r11 = r4.isNotEmpty()
            r5 = 1
            if (r11 == 0) goto Lbc
            int r11 = r4.getSize()
            int r11 = r11 - r5
            java.lang.Object r11 = r4.removeAt(r11)
            androidx.compose.ui.Modifier$Node r11 = (androidx.compose.ui.Modifier.Node) r11
            int r6 = r11.getAggregateChildKindSet$ui_release()
            r6 = r6 & r2
            if (r6 != 0) goto L55
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r4, r11)
            goto L38
        L55:
            if (r11 == 0) goto L38
            int r6 = r11.getKindSet$ui_release()
            r6 = r6 & r2
            if (r6 == 0) goto Lb7
            r6 = 0
            r7 = r6
        L60:
            if (r11 == 0) goto L38
            boolean r8 = r11 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r8 == 0) goto L72
            androidx.compose.ui.focus.FocusTargetNode r11 = (androidx.compose.ui.focus.FocusTargetNode) r11
            boolean r8 = r11.isAttached()
            if (r8 == 0) goto Lb2
            r0.add(r11)
            goto Lb2
        L72:
            int r8 = r11.getKindSet$ui_release()
            r8 = r8 & r2
            if (r8 == 0) goto Lb2
            boolean r8 = r11 instanceof androidx.compose.ui.node.DelegatingNode
            if (r8 == 0) goto Lb2
            r8 = r11
            androidx.compose.ui.node.DelegatingNode r8 = (androidx.compose.ui.node.DelegatingNode) r8
            androidx.compose.ui.Modifier$Node r8 = r8.getDelegate$ui_release()
            r9 = r3
        L85:
            if (r8 == 0) goto Laf
            int r10 = r8.getKindSet$ui_release()
            r10 = r10 & r2
            if (r10 == 0) goto Laa
            int r9 = r9 + 1
            if (r9 != r5) goto L94
            r11 = r8
            goto Laa
        L94:
            if (r7 != 0) goto L9d
            androidx.compose.runtime.collection.MutableVector r7 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r10 = new androidx.compose.ui.Modifier.Node[r1]
            r7.<init>(r10, r3)
        L9d:
            if (r11 == 0) goto La5
            if (r7 == 0) goto La4
            r7.add(r11)
        La4:
            r11 = r6
        La5:
            if (r7 == 0) goto Laa
            r7.add(r8)
        Laa:
            androidx.compose.ui.Modifier$Node r8 = r8.getChild$ui_release()
            goto L85
        Laf:
            if (r9 != r5) goto Lb2
            goto L60
        Lb2:
            androidx.compose.ui.Modifier$Node r11 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r7)
            goto L60
        Lb7:
            androidx.compose.ui.Modifier$Node r11 = r11.getChild$ui_release()
            goto L55
        Lbc:
            boolean r11 = r0.isNotEmpty()
            if (r11 == 0) goto Le9
            androidx.compose.ui.focus.FocusTargetNode r11 = m3559findBestCandidate4WY_MpI(r0, r12, r13)
            if (r11 != 0) goto Lc9
            return r3
        Lc9:
            androidx.compose.ui.focus.FocusProperties r1 = r11.fetchFocusProperties$ui_release()
            boolean r1 = r1.getCanFocus()
            if (r1 == 0) goto Lde
            java.lang.Object r11 = r14.invoke(r11)
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            return r11
        Lde:
            boolean r1 = m3561generateAndSearchChildren4C6V_qg(r11, r12, r13, r14)
            if (r1 == 0) goto Le5
            return r5
        Le5:
            r0.remove(r11)
            goto Lbc
        Le9:
            return r3
        Lea:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "visitChildren called on an unattached node"
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
    }

    private static final androidx.compose.ui.geometry.Rect topLeft(androidx.compose.ui.geometry.Rect r4) {
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            float r1 = r4.getLeft()
            float r2 = r4.getTop()
            float r3 = r4.getLeft()
            float r4 = r4.getTop()
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    /* renamed from: twoDimensionalFocusSearch-sMXa3k8  reason: not valid java name */
    public static final java.lang.Boolean m3564twoDimensionalFocusSearchsMXa3k8(androidx.compose.ui.focus.FocusTargetNode r8, int r9, androidx.compose.ui.geometry.Rect r10, kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusTargetNode, java.lang.Boolean> r11) {
            androidx.compose.ui.focus.FocusStateImpl r0 = r8.getFocusState()
            int[] r1 = androidx.compose.ui.focus.TwoDimensionalFocusSearchKt.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 4
            r2 = 3
            r3 = 2
            r4 = 1
            if (r0 == r4) goto L4c
            if (r0 == r3) goto L43
            if (r0 == r2) goto L43
            if (r0 != r1) goto L3d
            androidx.compose.ui.focus.FocusProperties r0 = r8.fetchFocusProperties$ui_release()
            boolean r0 = r0.getCanFocus()
            if (r0 == 0) goto L29
            java.lang.Object r8 = r11.invoke(r8)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            goto L3c
        L29:
            if (r10 != 0) goto L34
            boolean r8 = m3560findChildCorrespondingToFocusEnterOMvw8(r8, r9, r11)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            goto L3c
        L34:
            boolean r8 = m3563searchChildren4C6V_qg(r8, r10, r9, r11)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
        L3c:
            return r8
        L3d:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
        L43:
            boolean r8 = m3560findChildCorrespondingToFocusEnterOMvw8(r8, r9, r11)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            return r8
        L4c:
            androidx.compose.ui.focus.FocusTargetNode r0 = androidx.compose.ui.focus.FocusTraversalKt.getActiveChild(r8)
            java.lang.String r5 = "ActiveParent must have a focusedChild"
            if (r0 == 0) goto Laa
            androidx.compose.ui.focus.FocusStateImpl r6 = r0.getFocusState()
            int[] r7 = androidx.compose.ui.focus.TwoDimensionalFocusSearchKt.WhenMappings.$EnumSwitchMapping$0
            int r6 = r6.ordinal()
            r6 = r7[r6]
            if (r6 == r4) goto L87
            if (r6 == r3) goto L78
            if (r6 == r2) goto L78
            if (r6 == r1) goto L6e
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
        L6e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = r5.toString()
            r8.<init>(r9)
            throw r8
        L78:
            if (r10 != 0) goto L7e
            androidx.compose.ui.geometry.Rect r10 = androidx.compose.ui.focus.FocusTraversalKt.focusRect(r0)
        L7e:
            boolean r8 = m3561generateAndSearchChildren4C6V_qg(r8, r10, r9, r11)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            return r8
        L87:
            java.lang.Boolean r1 = m3564twoDimensionalFocusSearchsMXa3k8(r0, r9, r10, r11)
            r2 = 0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r2 != 0) goto L97
            return r1
        L97:
            if (r10 != 0) goto La1
            androidx.compose.ui.focus.FocusTargetNode r10 = activeNode(r0)
            androidx.compose.ui.geometry.Rect r10 = androidx.compose.ui.focus.FocusTraversalKt.focusRect(r10)
        La1:
            boolean r8 = m3561generateAndSearchChildren4C6V_qg(r8, r10, r9, r11)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            return r8
        Laa:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = r5.toString()
            r8.<init>(r9)
            throw r8
    }
}
