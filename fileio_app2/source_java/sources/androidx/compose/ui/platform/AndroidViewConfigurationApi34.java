package androidx.compose.ui.platform;
/* compiled from: AndroidViewConfiguration.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/platform/AndroidViewConfigurationApi34;", "", "()V", "getScaledHandwritingGestureLineMargin", "", "viewConfiguration", "Landroid/view/ViewConfiguration;", "getScaledHandwritingSlop", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AndroidViewConfigurationApi34 {
    public static final androidx.compose.ui.platform.AndroidViewConfigurationApi34 INSTANCE = null;

    static {
            androidx.compose.ui.platform.AndroidViewConfigurationApi34 r0 = new androidx.compose.ui.platform.AndroidViewConfigurationApi34
            r0.<init>()
            androidx.compose.ui.platform.AndroidViewConfigurationApi34.INSTANCE = r0
            return
    }

    private AndroidViewConfigurationApi34() {
            r0 = this;
            r0.<init>()
            return
    }

    public final float getScaledHandwritingGestureLineMargin(android.view.ViewConfiguration r1) {
            r0 = this;
            int r1 = r1.getScaledHandwritingGestureLineMargin()
            float r1 = (float) r1
            return r1
    }

    public final float getScaledHandwritingSlop(android.view.ViewConfiguration r1) {
            r0 = this;
            int r1 = r1.getScaledHandwritingSlop()
            float r1 = (float) r1
            return r1
    }
}
