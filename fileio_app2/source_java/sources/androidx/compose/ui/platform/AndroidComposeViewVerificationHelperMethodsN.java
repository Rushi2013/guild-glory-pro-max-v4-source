package androidx.compose.ui.platform;
/* compiled from: AndroidComposeView.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewVerificationHelperMethodsN;", "", "()V", "setPointerIcon", "", "view", "Landroid/view/View;", "icon", "Landroidx/compose/ui/input/pointer/PointerIcon;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AndroidComposeViewVerificationHelperMethodsN {
    public static final androidx.compose.ui.platform.AndroidComposeViewVerificationHelperMethodsN INSTANCE = null;

    static {
            androidx.compose.ui.platform.AndroidComposeViewVerificationHelperMethodsN r0 = new androidx.compose.ui.platform.AndroidComposeViewVerificationHelperMethodsN
            r0.<init>()
            androidx.compose.ui.platform.AndroidComposeViewVerificationHelperMethodsN.INSTANCE = r0
            return
    }

    private AndroidComposeViewVerificationHelperMethodsN() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void setPointerIcon(android.view.View r2, androidx.compose.ui.input.pointer.PointerIcon r3) {
            r1 = this;
            boolean r0 = r3 instanceof androidx.compose.ui.input.pointer.AndroidPointerIcon
            if (r0 == 0) goto Lb
            androidx.compose.ui.input.pointer.AndroidPointerIcon r3 = (androidx.compose.ui.input.pointer.AndroidPointerIcon) r3
            android.view.PointerIcon r3 = r3.getPointerIcon()
            goto L28
        Lb:
            boolean r0 = r3 instanceof androidx.compose.ui.input.pointer.AndroidPointerIconType
            if (r0 == 0) goto L1e
            android.content.Context r0 = r2.getContext()
            androidx.compose.ui.input.pointer.AndroidPointerIconType r3 = (androidx.compose.ui.input.pointer.AndroidPointerIconType) r3
            int r3 = r3.getType()
            android.view.PointerIcon r3 = android.view.PointerIcon.getSystemIcon(r0, r3)
            goto L28
        L1e:
            android.content.Context r3 = r2.getContext()
            r0 = 1000(0x3e8, float:1.401E-42)
            android.view.PointerIcon r3 = android.view.PointerIcon.getSystemIcon(r3, r0)
        L28:
            android.view.PointerIcon r0 = r2.getPointerIcon()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L35
            r2.setPointerIcon(r3)
        L35:
            return
    }
}
