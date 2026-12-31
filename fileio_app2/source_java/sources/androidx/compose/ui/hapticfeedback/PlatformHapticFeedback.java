package androidx.compose.ui.hapticfeedback;
/* compiled from: PlatformHapticFeedback.android.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/hapticfeedback/PlatformHapticFeedback;", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "performHapticFeedback", "", "hapticFeedbackType", "Landroidx/compose/ui/hapticfeedback/HapticFeedbackType;", "performHapticFeedback-CdsT49E", "(I)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PlatformHapticFeedback implements androidx.compose.ui.hapticfeedback.HapticFeedback {
    public static final int $stable = 8;
    private final android.view.View view;

    static {
            return
    }

    public PlatformHapticFeedback(android.view.View r1) {
            r0 = this;
            r0.<init>()
            r0.view = r1
            return
    }

    @Override // androidx.compose.ui.hapticfeedback.HapticFeedback
    /* renamed from: performHapticFeedback-CdsT49E */
    public void mo4567performHapticFeedbackCdsT49E(int r2) {
            r1 = this;
            androidx.compose.ui.hapticfeedback.HapticFeedbackType$Companion r0 = androidx.compose.ui.hapticfeedback.HapticFeedbackType.Companion
            int r0 = r0.m4575getLongPress5zf0vsI()
            boolean r0 = androidx.compose.ui.hapticfeedback.HapticFeedbackType.m4571equalsimpl0(r2, r0)
            if (r0 == 0) goto L13
            android.view.View r2 = r1.view
            r0 = 0
            r2.performHapticFeedback(r0)
            goto L26
        L13:
            androidx.compose.ui.hapticfeedback.HapticFeedbackType$Companion r0 = androidx.compose.ui.hapticfeedback.HapticFeedbackType.Companion
            int r0 = r0.m4576getTextHandleMove5zf0vsI()
            boolean r2 = androidx.compose.ui.hapticfeedback.HapticFeedbackType.m4571equalsimpl0(r2, r0)
            if (r2 == 0) goto L26
            android.view.View r2 = r1.view
            r0 = 9
            r2.performHapticFeedback(r0)
        L26:
            return
    }
}
