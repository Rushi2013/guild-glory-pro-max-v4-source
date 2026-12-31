package androidx.compose.ui.input.pointer;
/* compiled from: PointerIcon.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bg\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerIcon;", "", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface PointerIcon {
    public static final androidx.compose.ui.input.pointer.PointerIcon.Companion Companion = null;

    /* compiled from: PointerIcon.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerIcon$Companion;", "", "()V", "Crosshair", "Landroidx/compose/ui/input/pointer/PointerIcon;", "getCrosshair", "()Landroidx/compose/ui/input/pointer/PointerIcon;", "Default", "getDefault", "Hand", "getHand", "Text", "getText", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.ui.input.pointer.PointerIcon.Companion $$INSTANCE = null;
        private static final androidx.compose.ui.input.pointer.PointerIcon Crosshair = null;
        private static final androidx.compose.ui.input.pointer.PointerIcon Default = null;
        private static final androidx.compose.ui.input.pointer.PointerIcon Hand = null;
        private static final androidx.compose.ui.input.pointer.PointerIcon Text = null;

        static {
                androidx.compose.ui.input.pointer.PointerIcon$Companion r0 = new androidx.compose.ui.input.pointer.PointerIcon$Companion
                r0.<init>()
                androidx.compose.ui.input.pointer.PointerIcon.Companion.$$INSTANCE = r0
                androidx.compose.ui.input.pointer.PointerIcon r0 = androidx.compose.ui.input.pointer.PointerIcon_androidKt.getPointerIconDefault()
                androidx.compose.ui.input.pointer.PointerIcon.Companion.Default = r0
                androidx.compose.ui.input.pointer.PointerIcon r0 = androidx.compose.ui.input.pointer.PointerIcon_androidKt.getPointerIconCrosshair()
                androidx.compose.ui.input.pointer.PointerIcon.Companion.Crosshair = r0
                androidx.compose.ui.input.pointer.PointerIcon r0 = androidx.compose.ui.input.pointer.PointerIcon_androidKt.getPointerIconText()
                androidx.compose.ui.input.pointer.PointerIcon.Companion.Text = r0
                androidx.compose.ui.input.pointer.PointerIcon r0 = androidx.compose.ui.input.pointer.PointerIcon_androidKt.getPointerIconHand()
                androidx.compose.ui.input.pointer.PointerIcon.Companion.Hand = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.ui.input.pointer.PointerIcon getCrosshair() {
                r1 = this;
                androidx.compose.ui.input.pointer.PointerIcon r0 = androidx.compose.ui.input.pointer.PointerIcon.Companion.Crosshair
                return r0
        }

        public final androidx.compose.ui.input.pointer.PointerIcon getDefault() {
                r1 = this;
                androidx.compose.ui.input.pointer.PointerIcon r0 = androidx.compose.ui.input.pointer.PointerIcon.Companion.Default
                return r0
        }

        public final androidx.compose.ui.input.pointer.PointerIcon getHand() {
                r1 = this;
                androidx.compose.ui.input.pointer.PointerIcon r0 = androidx.compose.ui.input.pointer.PointerIcon.Companion.Hand
                return r0
        }

        public final androidx.compose.ui.input.pointer.PointerIcon getText() {
                r1 = this;
                androidx.compose.ui.input.pointer.PointerIcon r0 = androidx.compose.ui.input.pointer.PointerIcon.Companion.Text
                return r0
        }
    }

    static {
            androidx.compose.ui.input.pointer.PointerIcon$Companion r0 = androidx.compose.ui.input.pointer.PointerIcon.Companion.$$INSTANCE
            androidx.compose.ui.input.pointer.PointerIcon.Companion = r0
            return
    }
}
