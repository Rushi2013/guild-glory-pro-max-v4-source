package androidx.compose.ui.platform.accessibility;
/* compiled from: CollectionInfo.android.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0004\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002\u001a\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0000\u001a\u0018\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0000\u001a\f\u0010\u000e\u001a\u00020\u0001*\u00020\u0007H\u0000\u001a\u0014\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010*\u00020\u0002H\u0002\u001a\u001c\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00130\u0013*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u0002\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003¨\u0006\u0016"}, d2 = {"isLazyCollection", "", "Landroidx/compose/ui/semantics/CollectionInfo;", "(Landroidx/compose/ui/semantics/CollectionInfo;)Z", "calculateIfHorizontallyStacked", "items", "", "Landroidx/compose/ui/semantics/SemanticsNode;", "setCollectionInfo", "", "node", "info", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "setCollectionItemInfo", "hasCollectionInfo", "toAccessibilityCollectionInfo", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$CollectionInfoCompat;", "kotlin.jvm.PlatformType", "toAccessibilityCollectionItemInfo", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$CollectionItemInfoCompat;", "Landroidx/compose/ui/semantics/CollectionItemInfo;", "itemNode", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CollectionInfo_androidKt {
    private static final boolean calculateIfHorizontallyStacked(java.util.List<androidx.compose.ui.semantics.SemanticsNode> r11) {
            r0 = r11
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r1 = 2
            r2 = 1
            if (r0 >= r1) goto Lc
            return r2
        Lc:
            int r0 = r11.size()
            r1 = 0
            if (r0 == 0) goto L7e
            int r0 = r11.size()
            if (r0 != r2) goto L1a
            goto L7e
        L1a:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r3 = r11.get(r1)
            int r4 = kotlin.collections.CollectionsKt.getLastIndex(r11)
            r5 = r1
        L2a:
            if (r5 >= r4) goto L82
            int r5 = r5 + 1
            java.lang.Object r6 = r11.get(r5)
            r7 = r6
            androidx.compose.ui.semantics.SemanticsNode r7 = (androidx.compose.ui.semantics.SemanticsNode) r7
            androidx.compose.ui.semantics.SemanticsNode r3 = (androidx.compose.ui.semantics.SemanticsNode) r3
            androidx.compose.ui.geometry.Rect r8 = r3.getBoundsInRoot()
            long r8 = r8.m3629getCenterF1C5BW0()
            float r8 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r8)
            androidx.compose.ui.geometry.Rect r9 = r7.getBoundsInRoot()
            long r9 = r9.m3629getCenterF1C5BW0()
            float r9 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r9)
            float r8 = r8 - r9
            float r8 = java.lang.Math.abs(r8)
            androidx.compose.ui.geometry.Rect r3 = r3.getBoundsInRoot()
            long r9 = r3.m3629getCenterF1C5BW0()
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r9)
            androidx.compose.ui.geometry.Rect r7 = r7.getBoundsInRoot()
            long r9 = r7.m3629getCenterF1C5BW0()
            float r7 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r9)
            float r3 = r3 - r7
            float r3 = java.lang.Math.abs(r3)
            long r7 = androidx.compose.ui.geometry.OffsetKt.Offset(r8, r3)
            androidx.compose.ui.geometry.Offset r3 = androidx.compose.ui.geometry.Offset.m3588boximpl(r7)
            r0.add(r3)
            r3 = r6
            goto L2a
        L7e:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L82:
            r11 = r0
            java.util.Collection r11 = (java.util.Collection) r11
            int r11 = r11.size()
            if (r11 != r2) goto L96
            java.lang.Object r11 = kotlin.collections.CollectionsKt.first(r0)
            androidx.compose.ui.geometry.Offset r11 = (androidx.compose.ui.geometry.Offset) r11
            long r3 = r11.m3609unboximpl()
            goto Lca
        L96:
            boolean r11 = r0.isEmpty()
            if (r11 != 0) goto Ld9
            java.lang.Object r11 = kotlin.collections.CollectionsKt.first(r0)
            int r3 = kotlin.collections.CollectionsKt.getLastIndex(r0)
            if (r2 > r3) goto Lc4
            r4 = r2
        La7:
            java.lang.Object r5 = r0.get(r4)
            androidx.compose.ui.geometry.Offset r5 = (androidx.compose.ui.geometry.Offset) r5
            long r5 = r5.m3609unboximpl()
            androidx.compose.ui.geometry.Offset r11 = (androidx.compose.ui.geometry.Offset) r11
            long r7 = r11.m3609unboximpl()
            long r5 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r7, r5)
            androidx.compose.ui.geometry.Offset r11 = androidx.compose.ui.geometry.Offset.m3588boximpl(r5)
            if (r4 == r3) goto Lc4
            int r4 = r4 + 1
            goto La7
        Lc4:
            androidx.compose.ui.geometry.Offset r11 = (androidx.compose.ui.geometry.Offset) r11
            long r3 = r11.m3609unboximpl()
        Lca:
            float r11 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            int r11 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r11 >= 0) goto Ld7
            goto Ld8
        Ld7:
            r2 = r1
        Ld8:
            return r2
        Ld9:
            java.lang.UnsupportedOperationException r11 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Empty collection can't be reduced."
            r11.<init>(r0)
            throw r11
    }

    public static final boolean hasCollectionInfo(androidx.compose.ui.semantics.SemanticsNode r2) {
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r2.getConfig()
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getCollectionInfo()
            java.lang.Object r0 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r0, r1)
            if (r0 != 0) goto L23
            androidx.compose.ui.semantics.SemanticsConfiguration r2 = r2.getConfig()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getSelectableGroup()
            java.lang.Object r2 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r2, r0)
            if (r2 == 0) goto L21
            goto L23
        L21:
            r2 = 0
            goto L24
        L23:
            r2 = 1
        L24:
            return r2
    }

    private static final boolean isLazyCollection(androidx.compose.ui.semantics.CollectionInfo r1) {
            int r0 = r1.getRowCount()
            if (r0 < 0) goto Lf
            int r1 = r1.getColumnCount()
            if (r1 >= 0) goto Ld
            goto Lf
        Ld:
            r1 = 0
            goto L10
        Lf:
            r1 = 1
        L10:
            return r1
    }

    public static final void setCollectionInfo(androidx.compose.ui.semantics.SemanticsNode r7, androidx.core.view.accessibility.AccessibilityNodeInfoCompat r8) {
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r7.getConfig()
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getCollectionInfo()
            java.lang.Object r0 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r0, r1)
            androidx.compose.ui.semantics.CollectionInfo r0 = (androidx.compose.ui.semantics.CollectionInfo) r0
            if (r0 == 0) goto L1a
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat r7 = toAccessibilityCollectionInfo(r0)
            r8.setCollectionInfo(r7)
            return
        L1a:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r7.getConfig()
            androidx.compose.ui.semantics.SemanticsProperties r2 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getSelectableGroup()
            java.lang.Object r1 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r1, r2)
            r2 = 0
            if (r1 == 0) goto L59
            java.util.List r7 = r7.getReplacedChildren$ui_release()
            int r1 = r7.size()
            r3 = r2
        L3b:
            if (r3 >= r1) goto L59
            java.lang.Object r4 = r7.get(r3)
            androidx.compose.ui.semantics.SemanticsNode r4 = (androidx.compose.ui.semantics.SemanticsNode) r4
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r4.getConfig()
            androidx.compose.ui.semantics.SemanticsProperties r6 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r6 = r6.getSelected()
            boolean r5 = r5.contains(r6)
            if (r5 == 0) goto L56
            r0.add(r4)
        L56:
            int r3 = r3 + 1
            goto L3b
        L59:
            r7 = r0
            java.util.Collection r7 = (java.util.Collection) r7
            boolean r1 = r7.isEmpty()
            if (r1 != 0) goto L7c
            boolean r0 = calculateIfHorizontallyStacked(r0)
            r1 = 1
            if (r0 == 0) goto L6b
            r3 = r1
            goto L6f
        L6b:
            int r3 = r7.size()
        L6f:
            if (r0 == 0) goto L75
            int r1 = r7.size()
        L75:
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat r7 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(r3, r1, r2, r2)
            r8.setCollectionInfo(r7)
        L7c:
            return
    }

    public static final void setCollectionItemInfo(androidx.compose.ui.semantics.SemanticsNode r12, androidx.core.view.accessibility.AccessibilityNodeInfoCompat r13) {
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r12.getConfig()
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getCollectionItemInfo()
            java.lang.Object r0 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r0, r1)
            androidx.compose.ui.semantics.CollectionItemInfo r0 = (androidx.compose.ui.semantics.CollectionItemInfo) r0
            if (r0 == 0) goto L19
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat r0 = toAccessibilityCollectionItemInfo(r0, r12)
            r13.setCollectionItemInfo(r0)
        L19:
            androidx.compose.ui.semantics.SemanticsNode r0 = r12.getParent()
            if (r0 != 0) goto L20
            return
        L20:
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r0.getConfig()
            androidx.compose.ui.semantics.SemanticsProperties r2 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getSelectableGroup()
            java.lang.Object r1 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r1, r2)
            if (r1 == 0) goto Ld9
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r0.getConfig()
            androidx.compose.ui.semantics.SemanticsProperties r2 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getCollectionInfo()
            java.lang.Object r1 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r1, r2)
            androidx.compose.ui.semantics.CollectionInfo r1 = (androidx.compose.ui.semantics.CollectionInfo) r1
            if (r1 == 0) goto L49
            boolean r1 = isLazyCollection(r1)
            if (r1 == 0) goto L49
            return
        L49:
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r12.getConfig()
            androidx.compose.ui.semantics.SemanticsProperties r2 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getSelected()
            boolean r1 = r1.contains(r2)
            if (r1 != 0) goto L5a
            return
        L5a:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
            java.util.List r0 = r0.getReplacedChildren$ui_release()
            int r2 = r0.size()
            r3 = 0
            r4 = r3
            r5 = r4
        L6c:
            if (r4 >= r2) goto L9e
            java.lang.Object r6 = r0.get(r4)
            androidx.compose.ui.semantics.SemanticsNode r6 = (androidx.compose.ui.semantics.SemanticsNode) r6
            androidx.compose.ui.semantics.SemanticsConfiguration r7 = r6.getConfig()
            androidx.compose.ui.semantics.SemanticsProperties r8 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r8 = r8.getSelected()
            boolean r7 = r7.contains(r8)
            if (r7 == 0) goto L9b
            r1.add(r6)
            androidx.compose.ui.node.LayoutNode r6 = r6.getLayoutNode$ui_release()
            int r6 = r6.getPlaceOrder$ui_release()
            androidx.compose.ui.node.LayoutNode r7 = r12.getLayoutNode$ui_release()
            int r7 = r7.getPlaceOrder$ui_release()
            if (r6 >= r7) goto L9b
            int r5 = r5 + 1
        L9b:
            int r4 = r4 + 1
            goto L6c
        L9e:
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Ld9
            boolean r0 = calculateIfHorizontallyStacked(r1)
            if (r0 == 0) goto Laf
            r6 = r3
            goto Lb0
        Laf:
            r6 = r5
        Lb0:
            if (r0 == 0) goto Lb4
            r8 = r5
            goto Lb5
        Lb4:
            r8 = r3
        Lb5:
            androidx.compose.ui.semantics.SemanticsConfiguration r12 = r12.getConfig()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getSelected()
            androidx.compose.ui.platform.accessibility.CollectionInfo_androidKt$setCollectionItemInfo$itemInfo$1 r1 = androidx.compose.ui.platform.accessibility.CollectionInfo_androidKt$setCollectionItemInfo$itemInfo$1.INSTANCE
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            java.lang.Object r12 = r12.getOrElse(r0, r1)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r11 = r12.booleanValue()
            r7 = 1
            r9 = 1
            r10 = 0
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat r12 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(r6, r7, r8, r9, r10, r11)
            if (r12 == 0) goto Ld9
            r13.setCollectionItemInfo(r12)
        Ld9:
            return
    }

    private static final androidx.core.view.accessibility.AccessibilityNodeInfoCompat.CollectionInfoCompat toAccessibilityCollectionInfo(androidx.compose.ui.semantics.CollectionInfo r2) {
            int r0 = r2.getRowCount()
            int r2 = r2.getColumnCount()
            r1 = 0
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat r2 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(r0, r2, r1, r1)
            return r2
    }

    private static final androidx.core.view.accessibility.AccessibilityNodeInfoCompat.CollectionItemInfoCompat toAccessibilityCollectionItemInfo(androidx.compose.ui.semantics.CollectionItemInfo r6, androidx.compose.ui.semantics.SemanticsNode r7) {
            int r0 = r6.getRowIndex()
            int r1 = r6.getRowSpan()
            int r2 = r6.getColumnIndex()
            int r3 = r6.getColumnSpan()
            androidx.compose.ui.semantics.SemanticsConfiguration r6 = r7.getConfig()
            androidx.compose.ui.semantics.SemanticsProperties r7 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r7 = r7.getSelected()
            androidx.compose.ui.platform.accessibility.CollectionInfo_androidKt$toAccessibilityCollectionItemInfo$1 r4 = androidx.compose.ui.platform.accessibility.CollectionInfo_androidKt$toAccessibilityCollectionItemInfo$1.INSTANCE
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            java.lang.Object r6 = r6.getOrElse(r7, r4)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4 = 0
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat r6 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(r0, r1, r2, r3, r4, r5)
            return r6
    }
}
