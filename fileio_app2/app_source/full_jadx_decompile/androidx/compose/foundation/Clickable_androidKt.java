package androidx.compose.foundation;
/* compiled from: Clickable.android.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\r\u001a\u00020\u0005*\u00020\u000eH\u0000\u001a\f\u0010\u000f\u001a\u00020\u0005*\u00020\u0010H\u0002\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0004\u001a\u00020\u0005*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0018\u0010\t\u001a\u00020\u0005*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\b\"\u0018\u0010\u000b\u001a\u00020\u0005*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\b¨\u0006\u0011"}, d2 = {"TapIndicationDelay", "", "getTapIndicationDelay", "()J", "isClick", "", "Landroidx/compose/ui/input/key/KeyEvent;", "isClick-ZmokQxo", "(Landroid/view/KeyEvent;)Z", "isEnter", "isEnter-ZmokQxo", "isPress", "isPress-ZmokQxo", "isComposeRootInScrollableContainer", "Landroidx/compose/ui/node/DelegatableNode;", "isInScrollableViewGroup", "Landroid/view/View;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Clickable_androidKt {
    private static final long TapIndicationDelay = 0;

    static {
            int r0 = android.view.ViewConfiguration.getTapTimeout()
            long r0 = (long) r0
            androidx.compose.foundation.Clickable_androidKt.TapIndicationDelay = r0
            return
    }

    public static final long getTapIndicationDelay() {
            long r0 = androidx.compose.foundation.Clickable_androidKt.TapIndicationDelay
            return r0
    }

    /* renamed from: isClick-ZmokQxo  reason: not valid java name */
    public static final boolean m281isClickZmokQxo(android.view.KeyEvent r2) {
            int r0 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4905getTypeZmokQxo(r2)
            androidx.compose.ui.input.key.KeyEventType$Companion r1 = androidx.compose.ui.input.key.KeyEventType.Companion
            int r1 = r1.m4902getKeyUpCS__XNY()
            boolean r0 = androidx.compose.ui.input.key.KeyEventType.m4897equalsimpl0(r0, r1)
            if (r0 == 0) goto L18
            boolean r2 = m282isEnterZmokQxo(r2)
            if (r2 == 0) goto L18
            r2 = 1
            goto L19
        L18:
            r2 = 0
        L19:
            return r2
    }

    public static final boolean isComposeRootInScrollableContainer(androidx.compose.ui.node.DelegatableNode r0) {
            android.view.View r0 = androidx.compose.ui.node.DelegatableNode_androidKt.requireView(r0)
            boolean r0 = isInScrollableViewGroup(r0)
            return r0
    }

    /* renamed from: isEnter-ZmokQxo  reason: not valid java name */
    private static final boolean m282isEnterZmokQxo(android.view.KeyEvent r2) {
            long r0 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4904getKeyZmokQxo(r2)
            int r2 = androidx.compose.ui.input.key.Key_androidKt.m4911getNativeKeyCodeYVgTNJs(r0)
            r0 = 23
            if (r2 == r0) goto L16
            r0 = 66
            if (r2 == r0) goto L16
            r0 = 160(0xa0, float:2.24E-43)
            if (r2 == r0) goto L16
            r2 = 0
            goto L17
        L16:
            r2 = 1
        L17:
            return r2
    }

    private static final boolean isInScrollableViewGroup(android.view.View r1) {
            android.view.ViewParent r1 = r1.getParent()
        L4:
            if (r1 == 0) goto L19
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L19
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            boolean r0 = r1.shouldDelayChildPressedState()
            if (r0 == 0) goto L14
            r1 = 1
            return r1
        L14:
            android.view.ViewParent r1 = r1.getParent()
            goto L4
        L19:
            r1 = 0
            return r1
    }

    /* renamed from: isPress-ZmokQxo  reason: not valid java name */
    public static final boolean m283isPressZmokQxo(android.view.KeyEvent r2) {
            int r0 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4905getTypeZmokQxo(r2)
            androidx.compose.ui.input.key.KeyEventType$Companion r1 = androidx.compose.ui.input.key.KeyEventType.Companion
            int r1 = r1.m4901getKeyDownCS__XNY()
            boolean r0 = androidx.compose.ui.input.key.KeyEventType.m4897equalsimpl0(r0, r1)
            if (r0 == 0) goto L18
            boolean r2 = m282isEnterZmokQxo(r2)
            if (r2 == 0) goto L18
            r2 = 1
            goto L19
        L18:
            r2 = 0
        L19:
            return r2
    }
}
