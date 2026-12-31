package androidx.compose.ui.focus;
/* compiled from: FocusInteropUtils.android.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/focus/FocusInteropUtils;", "", "()V", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class FocusInteropUtils {
    public static final androidx.compose.ui.focus.FocusInteropUtils.Companion Companion = null;
    private static final int[] tempCoordinates = null;

    /* compiled from: FocusInteropUtils.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/focus/FocusInteropUtils$Companion;", "", "()V", "tempCoordinates", "", "getTempCoordinates", "()[I", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final int[] getTempCoordinates() {
                r1 = this;
                int[] r0 = androidx.compose.ui.focus.FocusInteropUtils.access$getTempCoordinates$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.focus.FocusInteropUtils$Companion r0 = new androidx.compose.ui.focus.FocusInteropUtils$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.focus.FocusInteropUtils.Companion = r0
            r0 = 2
            int[] r0 = new int[r0]
            androidx.compose.ui.focus.FocusInteropUtils.tempCoordinates = r0
            return
    }

    public FocusInteropUtils() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ int[] access$getTempCoordinates$cp() {
            int[] r0 = androidx.compose.ui.focus.FocusInteropUtils.tempCoordinates
            return r0
    }
}
