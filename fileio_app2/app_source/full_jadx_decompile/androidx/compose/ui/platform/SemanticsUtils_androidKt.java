package androidx.compose.ui.platform;
/* compiled from: SemanticsUtils.android.kt */
@kotlin.Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\u0010\b\u001a\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a\u001c\u0010\u000b\u001a\u0004\u0018\u00010\f*\b\u0012\u0004\u0012\u00020\f0\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000\u001a\u0012\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011*\u00020\u0013H\u0000\u001a\f\u0010\u0014\u001a\u00020\u0015*\u00020\u0016H\u0000\u001a\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u0018*\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u000fH\u0000\u001a\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u001b*\u00020\u001cH\u0000ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001f"}, d2 = {"DefaultFakeNodeBounds", "Landroidx/compose/ui/geometry/Rect;", "getDefaultFakeNodeBounds", "()Landroidx/compose/ui/geometry/Rect;", "getScrollViewportLength", "", "configuration", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "(Landroidx/compose/ui/semantics/SemanticsConfiguration;)Ljava/lang/Float;", "getTextLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "findById", "Landroidx/compose/ui/platform/ScrollObservationScope;", "", "id", "", "getAllUncoveredSemanticsNodesToIntObjectMap", "Landroidx/collection/IntObjectMap;", "Landroidx/compose/ui/platform/SemanticsNodeWithAdjustedBounds;", "Landroidx/compose/ui/semantics/SemanticsOwner;", "isImportantForAccessibility", "", "Landroidx/compose/ui/semantics/SemanticsNode;", "semanticsIdToView", "Landroid/view/View;", "Landroidx/compose/ui/platform/AndroidViewsHandler;", "toLegacyClassName", "", "Landroidx/compose/ui/semantics/Role;", "toLegacyClassName-V4PA4sw", "(I)Ljava/lang/String;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SemanticsUtils_androidKt {
    private static final androidx.compose.ui.geometry.Rect DefaultFakeNodeBounds = null;

    static {
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            r1 = 0
            r2 = 1092616192(0x41200000, float:10.0)
            r0.<init>(r1, r1, r2, r2)
            androidx.compose.ui.platform.SemanticsUtils_androidKt.DefaultFakeNodeBounds = r0
            return
    }

    public static final androidx.compose.ui.platform.ScrollObservationScope findById(java.util.List<androidx.compose.ui.platform.ScrollObservationScope> r3, int r4) {
            int r0 = r3.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L1d
            java.lang.Object r2 = r3.get(r1)
            androidx.compose.ui.platform.ScrollObservationScope r2 = (androidx.compose.ui.platform.ScrollObservationScope) r2
            int r2 = r2.getSemanticsNodeId()
            if (r2 != r4) goto L1a
            java.lang.Object r3 = r3.get(r1)
            androidx.compose.ui.platform.ScrollObservationScope r3 = (androidx.compose.ui.platform.ScrollObservationScope) r3
            return r3
        L1a:
            int r1 = r1 + 1
            goto L5
        L1d:
            r3 = 0
            return r3
    }

    public static final androidx.collection.IntObjectMap<androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds> getAllUncoveredSemanticsNodesToIntObjectMap(androidx.compose.ui.semantics.SemanticsOwner r6) {
            androidx.compose.ui.semantics.SemanticsNode r6 = r6.getUnmergedRootSemanticsNode()
            androidx.collection.MutableIntObjectMap r0 = androidx.collection.IntObjectMapKt.mutableIntObjectMapOf()
            androidx.compose.ui.node.LayoutNode r1 = r6.getLayoutNode$ui_release()
            boolean r1 = r1.isPlaced()
            if (r1 == 0) goto L51
            androidx.compose.ui.node.LayoutNode r1 = r6.getLayoutNode$ui_release()
            boolean r1 = r1.isAttached()
            if (r1 != 0) goto L1d
            goto L51
        L1d:
            androidx.compose.ui.geometry.Rect r1 = r6.getBoundsInRoot()
            android.graphics.Region r2 = new android.graphics.Region
            float r3 = r1.getLeft()
            int r3 = java.lang.Math.round(r3)
            float r4 = r1.getTop()
            int r4 = java.lang.Math.round(r4)
            float r5 = r1.getRight()
            int r5 = java.lang.Math.round(r5)
            float r1 = r1.getBottom()
            int r1 = java.lang.Math.round(r1)
            r2.<init>(r3, r4, r5, r1)
            android.graphics.Region r1 = new android.graphics.Region
            r1.<init>()
            getAllUncoveredSemanticsNodesToIntObjectMap$findAllSemanticNodesRecursive(r2, r6, r0, r6, r1)
            androidx.collection.IntObjectMap r0 = (androidx.collection.IntObjectMap) r0
            return r0
        L51:
            androidx.collection.IntObjectMap r0 = (androidx.collection.IntObjectMap) r0
            return r0
    }

    private static final void getAllUncoveredSemanticsNodesToIntObjectMap$findAllSemanticNodesRecursive(android.graphics.Region r9, androidx.compose.ui.semantics.SemanticsNode r10, androidx.collection.MutableIntObjectMap<androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds> r11, androidx.compose.ui.semantics.SemanticsNode r12, android.graphics.Region r13) {
            androidx.compose.ui.node.LayoutNode r0 = r12.getLayoutNode$ui_release()
            boolean r0 = r0.isPlaced()
            r1 = 1
            if (r0 == 0) goto L18
            androidx.compose.ui.node.LayoutNode r0 = r12.getLayoutNode$ui_release()
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto L16
            goto L18
        L16:
            r0 = 0
            goto L19
        L18:
            r0 = r1
        L19:
            boolean r2 = r9.isEmpty()
            if (r2 == 0) goto L29
            int r2 = r12.getId()
            int r3 = r10.getId()
            if (r2 != r3) goto L31
        L29:
            if (r0 == 0) goto L32
            boolean r0 = r12.isFake$ui_release()
            if (r0 != 0) goto L32
        L31:
            return
        L32:
            androidx.compose.ui.geometry.Rect r0 = r12.getTouchBoundsInRoot()
            float r2 = r0.getLeft()
            int r4 = java.lang.Math.round(r2)
            float r2 = r0.getTop()
            int r5 = java.lang.Math.round(r2)
            float r2 = r0.getRight()
            int r6 = java.lang.Math.round(r2)
            float r0 = r0.getBottom()
            int r7 = java.lang.Math.round(r0)
            r13.set(r4, r5, r6, r7)
            int r0 = r12.getId()
            int r2 = r10.getId()
            r3 = -1
            if (r0 != r2) goto L66
            r0 = r3
            goto L6a
        L66:
            int r0 = r12.getId()
        L6a:
            android.graphics.Region$Op r2 = android.graphics.Region.Op.INTERSECT
            boolean r2 = r13.op(r9, r2)
            if (r2 == 0) goto La2
            androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds r2 = new androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds
            android.graphics.Rect r8 = r13.getBounds()
            r2.<init>(r12, r8)
            r11.set(r0, r2)
            java.util.List r0 = r12.getReplacedChildren$ui_release()
            int r2 = r0.size()
            int r2 = r2 - r1
        L87:
            if (r3 >= r2) goto L95
            java.lang.Object r1 = r0.get(r2)
            androidx.compose.ui.semantics.SemanticsNode r1 = (androidx.compose.ui.semantics.SemanticsNode) r1
            getAllUncoveredSemanticsNodesToIntObjectMap$findAllSemanticNodesRecursive(r9, r10, r11, r1, r13)
            int r2 = r2 + (-1)
            goto L87
        L95:
            boolean r10 = isImportantForAccessibility(r12)
            if (r10 == 0) goto Lfd
            android.graphics.Region$Op r8 = android.graphics.Region.Op.DIFFERENCE
            r3 = r9
            r3.op(r4, r5, r6, r7, r8)
            goto Lfd
        La2:
            boolean r9 = r12.isFake$ui_release()
            if (r9 == 0) goto Lef
            androidx.compose.ui.semantics.SemanticsNode r9 = r12.getParent()
            if (r9 == 0) goto Lbf
            androidx.compose.ui.layout.LayoutInfo r10 = r9.getLayoutInfo()
            if (r10 == 0) goto Lbf
            boolean r10 = r10.isPlaced()
            if (r10 != r1) goto Lbf
            androidx.compose.ui.geometry.Rect r9 = r9.getBoundsInRoot()
            goto Lc1
        Lbf:
            androidx.compose.ui.geometry.Rect r9 = androidx.compose.ui.platform.SemanticsUtils_androidKt.DefaultFakeNodeBounds
        Lc1:
            androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds r10 = new androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds
            android.graphics.Rect r13 = new android.graphics.Rect
            float r1 = r9.getLeft()
            int r1 = java.lang.Math.round(r1)
            float r2 = r9.getTop()
            int r2 = java.lang.Math.round(r2)
            float r3 = r9.getRight()
            int r3 = java.lang.Math.round(r3)
            float r9 = r9.getBottom()
            int r9 = java.lang.Math.round(r9)
            r13.<init>(r1, r2, r3, r9)
            r10.<init>(r12, r13)
            r11.set(r0, r10)
            goto Lfd
        Lef:
            if (r0 != r3) goto Lfd
            androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds r9 = new androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds
            android.graphics.Rect r10 = r13.getBounds()
            r9.<init>(r12, r10)
            r11.set(r0, r9)
        Lfd:
            return
    }

    public static final androidx.compose.ui.geometry.Rect getDefaultFakeNodeBounds() {
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.platform.SemanticsUtils_androidKt.DefaultFakeNodeBounds
            return r0
    }

    public static final java.lang.Float getScrollViewportLength(androidx.compose.ui.semantics.SemanticsConfiguration r2) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            androidx.compose.ui.semantics.SemanticsActions r1 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getGetScrollViewportLength()
            java.lang.Object r2 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r2, r1)
            androidx.compose.ui.semantics.AccessibilityAction r2 = (androidx.compose.ui.semantics.AccessibilityAction) r2
            r1 = 0
            if (r2 == 0) goto L32
            kotlin.Function r2 = r2.getAction()
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            if (r2 == 0) goto L32
            java.lang.Object r2 = r2.invoke(r0)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L32
            r2 = 0
            java.lang.Object r2 = r0.get(r2)
            r1 = r2
            java.lang.Float r1 = (java.lang.Float) r1
        L32:
            return r1
    }

    public static final androidx.compose.ui.text.TextLayoutResult getTextLayoutResult(androidx.compose.ui.semantics.SemanticsConfiguration r2) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            androidx.compose.ui.semantics.SemanticsActions r1 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getGetTextLayoutResult()
            java.lang.Object r2 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r2, r1)
            androidx.compose.ui.semantics.AccessibilityAction r2 = (androidx.compose.ui.semantics.AccessibilityAction) r2
            r1 = 0
            if (r2 == 0) goto L32
            kotlin.Function r2 = r2.getAction()
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            if (r2 == 0) goto L32
            java.lang.Object r2 = r2.invoke(r0)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L32
            r2 = 0
            java.lang.Object r2 = r0.get(r2)
            r1 = r2
            androidx.compose.ui.text.TextLayoutResult r1 = (androidx.compose.ui.text.TextLayoutResult) r1
        L32:
            return r1
    }

    public static final boolean isImportantForAccessibility(androidx.compose.ui.semantics.SemanticsNode r1) {
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r1.getUnmergedConfig$ui_release()
            boolean r0 = r0.isMergingSemanticsOfDescendants()
            if (r0 != 0) goto L17
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r1.getUnmergedConfig$ui_release()
            boolean r1 = r1.containsImportantForAccessibility$ui_release()
            if (r1 == 0) goto L15
            goto L17
        L15:
            r1 = 0
            goto L18
        L17:
            r1 = 1
        L18:
            return r1
    }

    public static final android.view.View semanticsIdToView(androidx.compose.ui.platform.AndroidViewsHandler r3, int r4) {
            java.util.HashMap r3 = r3.getLayoutNodeToHolder()
            java.util.Set r3 = r3.entrySet()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        Le:
            boolean r0 = r3.hasNext()
            r1 = 0
            if (r0 == 0) goto L29
            java.lang.Object r0 = r3.next()
            r2 = r0
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getKey()
            androidx.compose.ui.node.LayoutNode r2 = (androidx.compose.ui.node.LayoutNode) r2
            int r2 = r2.getSemanticsId()
            if (r2 != r4) goto Le
            goto L2a
        L29:
            r0 = r1
        L2a:
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            if (r0 == 0) goto L35
            java.lang.Object r3 = r0.getValue()
            r1 = r3
            androidx.compose.ui.viewinterop.AndroidViewHolder r1 = (androidx.compose.ui.viewinterop.AndroidViewHolder) r1
        L35:
            android.view.View r1 = (android.view.View) r1
            return r1
    }

    /* renamed from: toLegacyClassName-V4PA4sw  reason: not valid java name */
    public static final java.lang.String m5567toLegacyClassNameV4PA4sw(int r1) {
            androidx.compose.ui.semantics.Role$Companion r0 = androidx.compose.ui.semantics.Role.Companion
            int r0 = r0.m5594getButtono7Vup1c()
            boolean r0 = androidx.compose.ui.semantics.Role.m5590equalsimpl0(r1, r0)
            if (r0 == 0) goto Lf
            java.lang.String r1 = "android.widget.Button"
            goto L4c
        Lf:
            androidx.compose.ui.semantics.Role$Companion r0 = androidx.compose.ui.semantics.Role.Companion
            int r0 = r0.m5595getCheckboxo7Vup1c()
            boolean r0 = androidx.compose.ui.semantics.Role.m5590equalsimpl0(r1, r0)
            if (r0 == 0) goto L1e
            java.lang.String r1 = "android.widget.CheckBox"
            goto L4c
        L1e:
            androidx.compose.ui.semantics.Role$Companion r0 = androidx.compose.ui.semantics.Role.Companion
            int r0 = r0.m5598getRadioButtono7Vup1c()
            boolean r0 = androidx.compose.ui.semantics.Role.m5590equalsimpl0(r1, r0)
            if (r0 == 0) goto L2d
            java.lang.String r1 = "android.widget.RadioButton"
            goto L4c
        L2d:
            androidx.compose.ui.semantics.Role$Companion r0 = androidx.compose.ui.semantics.Role.Companion
            int r0 = r0.m5597getImageo7Vup1c()
            boolean r0 = androidx.compose.ui.semantics.Role.m5590equalsimpl0(r1, r0)
            if (r0 == 0) goto L3c
            java.lang.String r1 = "android.widget.ImageView"
            goto L4c
        L3c:
            androidx.compose.ui.semantics.Role$Companion r0 = androidx.compose.ui.semantics.Role.Companion
            int r0 = r0.m5596getDropdownListo7Vup1c()
            boolean r1 = androidx.compose.ui.semantics.Role.m5590equalsimpl0(r1, r0)
            if (r1 == 0) goto L4b
            java.lang.String r1 = "android.widget.Spinner"
            goto L4c
        L4b:
            r1 = 0
        L4c:
            return r1
    }
}
