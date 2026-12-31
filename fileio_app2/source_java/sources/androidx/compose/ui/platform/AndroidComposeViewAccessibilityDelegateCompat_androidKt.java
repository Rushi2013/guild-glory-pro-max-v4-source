package androidx.compose.ui.platform;
/* compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u000f\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002\u001a\f\u0010\u0013\u001a\u00020\u0001*\u00020\nH\u0002\u001a\f\u0010\u0014\u001a\u00020\u0001*\u00020\nH\u0002\u001a\"\u0010\u0015\u001a\u0004\u0018\u00010\u0016*\u00020\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0018H\u0002\u001a\u0014\u0010\u0019\u001a\u00020\u0001*\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002\"*\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0000\u001a\u00020\u00018G@GX\u0087\u000e¢\u0006\u0012\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\"\u0018\u0010\t\u001a\u00020\u0001*\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u000b\"\u001e\u0010\f\u001a\u00020\u0001*\u00020\n8BX\u0082\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\f\u0010\u000b¨\u0006\u001c"}, d2 = {"value", "", "DisableContentCapture", "getDisableContentCapture$annotations", "()V", "getDisableContentCapture", "()Z", "setDisableContentCapture", "(Z)V", "isRtl", "Landroidx/compose/ui/semantics/SemanticsNode;", "(Landroidx/compose/ui/semantics/SemanticsNode;)Z", "isVisible", "isVisible$annotations", "(Landroidx/compose/ui/semantics/SemanticsNode;)V", "accessibilityEquals", "Landroidx/compose/ui/semantics/AccessibilityAction;", "other", "", "enabled", "excludeLineAndPageGranularities", "findClosestParentNode", "Landroidx/compose/ui/node/LayoutNode;", "selector", "Lkotlin/Function1;", "propertiesDeleted", "oldConfig", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidComposeViewAccessibilityDelegateCompat_androidKt {
    public static final /* synthetic */ boolean access$accessibilityEquals(androidx.compose.ui.semantics.AccessibilityAction r0, java.lang.Object r1) {
            boolean r0 = accessibilityEquals(r0, r1)
            return r0
    }

    public static final /* synthetic */ boolean access$enabled(androidx.compose.ui.semantics.SemanticsNode r0) {
            boolean r0 = enabled(r0)
            return r0
    }

    public static final /* synthetic */ boolean access$excludeLineAndPageGranularities(androidx.compose.ui.semantics.SemanticsNode r0) {
            boolean r0 = excludeLineAndPageGranularities(r0)
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.node.LayoutNode access$findClosestParentNode(androidx.compose.ui.node.LayoutNode r0, kotlin.jvm.functions.Function1 r1) {
            androidx.compose.ui.node.LayoutNode r0 = findClosestParentNode(r0, r1)
            return r0
    }

    public static final /* synthetic */ boolean access$isRtl(androidx.compose.ui.semantics.SemanticsNode r0) {
            boolean r0 = isRtl(r0)
            return r0
    }

    public static final /* synthetic */ boolean access$isVisible(androidx.compose.ui.semantics.SemanticsNode r0) {
            boolean r0 = isVisible(r0)
            return r0
    }

    public static final /* synthetic */ boolean access$propertiesDeleted(androidx.compose.ui.semantics.SemanticsNode r0, androidx.compose.ui.semantics.SemanticsConfiguration r1) {
            boolean r0 = propertiesDeleted(r0, r1)
            return r0
    }

    private static final boolean accessibilityEquals(androidx.compose.ui.semantics.AccessibilityAction<?> r4, java.lang.Object r5) {
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.semantics.AccessibilityAction
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            java.lang.String r1 = r4.getLabel()
            androidx.compose.ui.semantics.AccessibilityAction r5 = (androidx.compose.ui.semantics.AccessibilityAction) r5
            java.lang.String r3 = r5.getLabel()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L1b
            return r2
        L1b:
            kotlin.Function r1 = r4.getAction()
            if (r1 != 0) goto L28
            kotlin.Function r1 = r5.getAction()
            if (r1 == 0) goto L28
            return r2
        L28:
            kotlin.Function r4 = r4.getAction()
            if (r4 == 0) goto L35
            kotlin.Function r4 = r5.getAction()
            if (r4 != 0) goto L35
            return r2
        L35:
            return r0
    }

    private static final boolean enabled(androidx.compose.ui.semantics.SemanticsNode r1) {
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r1.getConfig()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getDisabled()
            boolean r1 = r1.contains(r0)
            r1 = r1 ^ 1
            return r1
    }

    private static final boolean excludeLineAndPageGranularities(androidx.compose.ui.semantics.SemanticsNode r4) {
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r4.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getEditableText()
            boolean r0 = r0.contains(r1)
            r1 = 1
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            if (r0 == 0) goto L2a
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r4.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r3 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r3 = r3.getFocused()
            java.lang.Object r0 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r0, r3)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L2a
            return r1
        L2a:
            androidx.compose.ui.node.LayoutNode r4 = r4.getLayoutNode$ui_release()
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1 r0 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.node.LayoutNode r4 = findClosestParentNode(r4, r0)
            r0 = 0
            if (r4 == 0) goto L52
            androidx.compose.ui.semantics.SemanticsConfiguration r4 = r4.getCollapsedSemantics$ui_release()
            if (r4 == 0) goto L4e
            androidx.compose.ui.semantics.SemanticsProperties r3 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r3 = r3.getFocused()
            java.lang.Object r4 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r4, r3)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)
            goto L4f
        L4e:
            r4 = r0
        L4f:
            if (r4 != 0) goto L52
            goto L53
        L52:
            r1 = r0
        L53:
            return r1
    }

    private static final androidx.compose.ui.node.LayoutNode findClosestParentNode(androidx.compose.ui.node.LayoutNode r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.LayoutNode, java.lang.Boolean> r2) {
            androidx.compose.ui.node.LayoutNode r1 = r1.getParent$ui_release()
        L4:
            if (r1 == 0) goto L18
            java.lang.Object r0 = r2.invoke(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L13
            return r1
        L13:
            androidx.compose.ui.node.LayoutNode r1 = r1.getParent$ui_release()
            goto L4
        L18:
            r1 = 0
            return r1
    }

    public static final boolean getDisableContentCapture() {
            androidx.compose.ui.contentcapture.ContentCaptureManager$Companion r0 = androidx.compose.ui.contentcapture.ContentCaptureManager.Companion
            boolean r0 = r0.isEnabled()
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Use ContentCapture.isEnabled instead", replaceWith = @kotlin.ReplaceWith(expression = "!ContentCaptureManager.isEnabled", imports = {"androidx.compose.ui.contentcapture.ContentCaptureManager.Companion.isEnabled"}))
    public static /* synthetic */ void getDisableContentCapture$annotations() {
            return
    }

    private static final boolean isRtl(androidx.compose.ui.semantics.SemanticsNode r1) {
            androidx.compose.ui.layout.LayoutInfo r1 = r1.getLayoutInfo()
            androidx.compose.ui.unit.LayoutDirection r1 = r1.getLayoutDirection()
            androidx.compose.ui.unit.LayoutDirection r0 = androidx.compose.ui.unit.LayoutDirection.Rtl
            if (r1 != r0) goto Le
            r1 = 1
            goto Lf
        Le:
            r1 = 0
        Lf:
            return r1
    }

    private static final boolean isVisible(androidx.compose.ui.semantics.SemanticsNode r1) {
            boolean r0 = r1.isTransparent$ui_release()
            if (r0 != 0) goto L18
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r1.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getInvisibleToUser()
            boolean r1 = r1.contains(r0)
            if (r1 != 0) goto L18
            r1 = 1
            goto L19
        L18:
            r1 = 0
        L19:
            return r1
    }

    private static /* synthetic */ void isVisible$annotations(androidx.compose.ui.semantics.SemanticsNode r0) {
            return
    }

    private static final boolean propertiesDeleted(androidx.compose.ui.semantics.SemanticsNode r2, androidx.compose.ui.semantics.SemanticsConfiguration r3) {
            java.util.Iterator r3 = r3.iterator()
        L4:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L22
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r2.getConfig()
            java.lang.Object r0 = r0.getKey()
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = (androidx.compose.ui.semantics.SemanticsPropertyKey) r0
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L4
            r2 = 1
            return r2
        L22:
            r2 = 0
            return r2
    }

    public static final void setDisableContentCapture(boolean r1) {
            androidx.compose.ui.contentcapture.ContentCaptureManager$Companion r0 = androidx.compose.ui.contentcapture.ContentCaptureManager.Companion
            r0.setEnabled(r1)
            return
    }
}
