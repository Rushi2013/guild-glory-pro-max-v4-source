package androidx.compose.ui.focus;
/* compiled from: FocusInteropUtils.android.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0003H\u0000\u001a\f\u0010\u0007\u001a\u00020\b*\u00020\tH\u0000\u001a%\u0010\n\u001a\u00020\u000b*\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0002\u0010\u000f\u001a\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u0003*\u00020\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, d2 = {"toFocusDirection", "Landroidx/compose/ui/focus/FocusDirection;", "androidDirection", "", "toLayoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "androidLayoutDirection", "calculateBoundingRect", "Landroidx/compose/ui/geometry/Rect;", "Landroid/view/View;", "requestInteropFocus", "", "direction", "rect", "Landroid/graphics/Rect;", "(Landroid/view/View;Ljava/lang/Integer;Landroid/graphics/Rect;)Z", "toAndroidFocusDirection", "toAndroidFocusDirection-3ESFkO8", "(I)Ljava/lang/Integer;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusInteropUtils_androidKt {
    public static final androidx.compose.ui.geometry.Rect calculateBoundingRect(android.view.View r7) {
            androidx.compose.ui.focus.FocusInteropUtils$Companion r0 = androidx.compose.ui.focus.FocusInteropUtils.Companion
            int[] r0 = r0.getTempCoordinates()
            r7.getLocationInWindow(r0)
            androidx.compose.ui.geometry.Rect r1 = new androidx.compose.ui.geometry.Rect
            r2 = 0
            r2 = r0[r2]
            float r3 = (float) r2
            r4 = 1
            r5 = r0[r4]
            float r5 = (float) r5
            float r2 = (float) r2
            int r6 = r7.getWidth()
            float r6 = (float) r6
            float r2 = r2 + r6
            r0 = r0[r4]
            float r0 = (float) r0
            int r7 = r7.getHeight()
            float r7 = (float) r7
            float r0 = r0 + r7
            r1.<init>(r3, r5, r2, r0)
            return r1
    }

    public static final boolean requestInteropFocus(android.view.View r3, java.lang.Integer r4, android.graphics.Rect r5) {
            if (r4 != 0) goto L8
            boolean r3 = r3.requestFocus()
            goto L91
        L8:
            boolean r0 = r3 instanceof android.view.ViewGroup
            if (r0 != 0) goto L16
            int r4 = r4.intValue()
            boolean r3 = r3.requestFocus(r4, r5)
            goto L91
        L16:
            r0 = r3
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            boolean r1 = r0.isFocused()
            if (r1 == 0) goto L22
            r3 = 1
            goto L91
        L22:
            boolean r1 = r0.isFocusable()
            if (r1 == 0) goto L37
            boolean r1 = r3.hasFocus()
            if (r1 != 0) goto L37
            int r4 = r4.intValue()
            boolean r3 = r3.requestFocus(r4, r5)
            goto L91
        L37:
            boolean r1 = r3 instanceof androidx.compose.ui.platform.AndroidComposeView
            if (r1 == 0) goto L44
            int r4 = r4.intValue()
            boolean r3 = r3.requestFocus(r4, r5)
            goto L91
        L44:
            if (r5 == 0) goto L66
            android.view.FocusFinder r1 = android.view.FocusFinder.getInstance()
            int r2 = r4.intValue()
            android.view.View r0 = r1.findNextFocusFromRect(r0, r5, r2)
            if (r0 == 0) goto L5d
            int r3 = r4.intValue()
            boolean r3 = r0.requestFocus(r3, r5)
            goto L91
        L5d:
            int r4 = r4.intValue()
            boolean r3 = r3.requestFocus(r4, r5)
            goto L91
        L66:
            boolean r5 = r3.hasFocus()
            if (r5 == 0) goto L71
            android.view.View r5 = r3.findFocus()
            goto L72
        L71:
            r5 = 0
        L72:
            android.view.FocusFinder r1 = android.view.FocusFinder.getInstance()
            int r2 = r4.intValue()
            android.view.View r5 = r1.findNextFocus(r0, r5, r2)
            if (r5 == 0) goto L89
            int r3 = r4.intValue()
            boolean r3 = r5.requestFocus(r3)
            goto L91
        L89:
            int r4 = r4.intValue()
            boolean r3 = r3.requestFocus(r4)
        L91:
            return r3
    }

    /* renamed from: toAndroidFocusDirection-3ESFkO8  reason: not valid java name */
    public static final java.lang.Integer m3525toAndroidFocusDirection3ESFkO8(int r1) {
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3524getUpdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r1, r0)
            if (r0 == 0) goto L13
            r1 = 33
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L71
        L13:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3517getDowndhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r1, r0)
            if (r0 == 0) goto L26
            r1 = 130(0x82, float:1.82E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L71
        L26:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3520getLeftdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r1, r0)
            if (r0 == 0) goto L39
            r1 = 17
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L71
        L39:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3523getRightdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r1, r0)
            if (r0 == 0) goto L4c
            r1 = 66
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L71
        L4c:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3521getNextdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r1, r0)
            if (r0 == 0) goto L5e
            r1 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L71
        L5e:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3522getPreviousdhqQ8s()
            boolean r1 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r1, r0)
            if (r1 == 0) goto L70
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L71
        L70:
            r1 = 0
        L71:
            return r1
    }

    public static final androidx.compose.ui.focus.FocusDirection toFocusDirection(int r1) {
            r0 = 1
            if (r1 == r0) goto L4f
            r0 = 2
            if (r1 == r0) goto L44
            r0 = 17
            if (r1 == r0) goto L39
            r0 = 33
            if (r1 == r0) goto L2e
            r0 = 66
            if (r1 == r0) goto L23
            r0 = 130(0x82, float:1.82E-43)
            if (r1 == r0) goto L18
            r1 = 0
            goto L59
        L18:
            androidx.compose.ui.focus.FocusDirection$Companion r1 = androidx.compose.ui.focus.FocusDirection.Companion
            int r1 = r1.m3517getDowndhqQ8s()
            androidx.compose.ui.focus.FocusDirection r1 = androidx.compose.ui.focus.FocusDirection.m3508boximpl(r1)
            goto L59
        L23:
            androidx.compose.ui.focus.FocusDirection$Companion r1 = androidx.compose.ui.focus.FocusDirection.Companion
            int r1 = r1.m3523getRightdhqQ8s()
            androidx.compose.ui.focus.FocusDirection r1 = androidx.compose.ui.focus.FocusDirection.m3508boximpl(r1)
            goto L59
        L2e:
            androidx.compose.ui.focus.FocusDirection$Companion r1 = androidx.compose.ui.focus.FocusDirection.Companion
            int r1 = r1.m3524getUpdhqQ8s()
            androidx.compose.ui.focus.FocusDirection r1 = androidx.compose.ui.focus.FocusDirection.m3508boximpl(r1)
            goto L59
        L39:
            androidx.compose.ui.focus.FocusDirection$Companion r1 = androidx.compose.ui.focus.FocusDirection.Companion
            int r1 = r1.m3520getLeftdhqQ8s()
            androidx.compose.ui.focus.FocusDirection r1 = androidx.compose.ui.focus.FocusDirection.m3508boximpl(r1)
            goto L59
        L44:
            androidx.compose.ui.focus.FocusDirection$Companion r1 = androidx.compose.ui.focus.FocusDirection.Companion
            int r1 = r1.m3521getNextdhqQ8s()
            androidx.compose.ui.focus.FocusDirection r1 = androidx.compose.ui.focus.FocusDirection.m3508boximpl(r1)
            goto L59
        L4f:
            androidx.compose.ui.focus.FocusDirection$Companion r1 = androidx.compose.ui.focus.FocusDirection.Companion
            int r1 = r1.m3522getPreviousdhqQ8s()
            androidx.compose.ui.focus.FocusDirection r1 = androidx.compose.ui.focus.FocusDirection.m3508boximpl(r1)
        L59:
            return r1
    }

    public static final androidx.compose.ui.unit.LayoutDirection toLayoutDirection(int r1) {
            if (r1 == 0) goto La
            r0 = 1
            if (r1 == r0) goto L7
            r1 = 0
            goto Lc
        L7:
            androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Rtl
            goto Lc
        La:
            androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Ltr
        Lc:
            return r1
    }
}
