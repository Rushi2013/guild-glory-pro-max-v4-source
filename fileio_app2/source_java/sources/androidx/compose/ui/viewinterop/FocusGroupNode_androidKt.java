package androidx.compose.ui.viewinterop;
/* compiled from: FocusGroupNode.android.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u001a\u0014\u0010\u0007\u001a\u00020\b*\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0002\u001a\f\u0010\n\u001a\u00020\u000b*\u00020\u000bH\u0000\u001a\f\u0010\f\u001a\u00020\u0005*\u00020\rH\u0002¨\u0006\u000e"}, d2 = {"getCurrentlyFocusedRect", "Landroid/graphics/Rect;", "focusOwner", "Landroidx/compose/ui/focus/FocusOwner;", "hostView", "Landroid/view/View;", "embeddedView", "containsDescendant", "", "other", "focusInteropModifier", "Landroidx/compose/ui/Modifier;", "getView", "Landroidx/compose/ui/Modifier$Node;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusGroupNode_androidKt {
    public static final /* synthetic */ boolean access$containsDescendant(android.view.View r0, android.view.View r1) {
            boolean r0 = containsDescendant(r0, r1)
            return r0
    }

    public static final /* synthetic */ android.graphics.Rect access$getCurrentlyFocusedRect(androidx.compose.ui.focus.FocusOwner r0, android.view.View r1, android.view.View r2) {
            android.graphics.Rect r0 = getCurrentlyFocusedRect(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ android.view.View access$getView(androidx.compose.ui.Modifier.Node r0) {
            android.view.View r0 = getView(r0)
            return r0
    }

    private static final boolean containsDescendant(android.view.View r1, android.view.View r2) {
            android.view.ViewParent r2 = r2.getParent()
        L4:
            if (r2 == 0) goto L13
            android.view.ViewParent r0 = r1.getParent()
            if (r2 != r0) goto Le
            r1 = 1
            return r1
        Le:
            android.view.ViewParent r2 = r2.getParent()
            goto L4
        L13:
            r1 = 0
            return r1
    }

    public static final androidx.compose.ui.Modifier focusInteropModifier(androidx.compose.ui.Modifier r1) {
            androidx.compose.ui.viewinterop.FocusGroupPropertiesElement r0 = androidx.compose.ui.viewinterop.FocusGroupPropertiesElement.INSTANCE
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r1 = r1.then(r0)
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.focus.FocusModifierKt.focusTarget(r1)
            androidx.compose.ui.viewinterop.FocusTargetPropertiesElement r0 = androidx.compose.ui.viewinterop.FocusTargetPropertiesElement.INSTANCE
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r1 = r1.then(r0)
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.focus.FocusModifierKt.focusTarget(r1)
            return r1
    }

    private static final android.graphics.Rect getCurrentlyFocusedRect(androidx.compose.ui.focus.FocusOwner r7, android.view.View r8, android.view.View r9) {
            r0 = 2
            int[] r1 = new int[r0]
            r8.getLocationOnScreen(r1)
            int[] r8 = new int[r0]
            r9.getLocationOnScreen(r8)
            androidx.compose.ui.geometry.Rect r7 = r7.getFocusRect()
            if (r7 != 0) goto L13
            r7 = 0
            return r7
        L13:
            android.graphics.Rect r9 = new android.graphics.Rect
            float r0 = r7.getLeft()
            int r0 = (int) r0
            r2 = 0
            r3 = r1[r2]
            int r0 = r0 + r3
            r3 = r8[r2]
            int r0 = r0 - r3
            float r3 = r7.getTop()
            int r3 = (int) r3
            r4 = 1
            r5 = r1[r4]
            int r3 = r3 + r5
            r5 = r8[r4]
            int r3 = r3 - r5
            float r5 = r7.getRight()
            int r5 = (int) r5
            r6 = r1[r2]
            int r5 = r5 + r6
            r2 = r8[r2]
            int r5 = r5 - r2
            float r7 = r7.getBottom()
            int r7 = (int) r7
            r1 = r1[r4]
            int r7 = r7 + r1
            r8 = r8[r4]
            int r7 = r7 - r8
            r9.<init>(r0, r3, r5, r7)
            return r9
    }

    private static final android.view.View getView(androidx.compose.ui.Modifier.Node r1) {
            androidx.compose.ui.Modifier$Node r1 = r1.getNode()
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r1)
            android.view.View r1 = r1.getInteropView()
            if (r1 == 0) goto L11
            return r1
        L11:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Could not fetch interop view"
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }
}
