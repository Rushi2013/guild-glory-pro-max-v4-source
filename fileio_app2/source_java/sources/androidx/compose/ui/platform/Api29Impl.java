package androidx.compose.ui.platform;
/* compiled from: AndroidAccessibilityManager.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/Api29Impl;", "", "()V", "getRecommendedTimeoutMillis", "", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "originalTimeout", "uiContentFlags", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Api29Impl {
    public static final int $stable = 0;
    public static final androidx.compose.ui.platform.Api29Impl INSTANCE = null;

    static {
            androidx.compose.ui.platform.Api29Impl r0 = new androidx.compose.ui.platform.Api29Impl
            r0.<init>()
            androidx.compose.ui.platform.Api29Impl.INSTANCE = r0
            return
    }

    private Api29Impl() {
            r0 = this;
            r0.<init>()
            return
    }

    public final int getRecommendedTimeoutMillis(android.view.accessibility.AccessibilityManager r1, int r2, int r3) {
            r0 = this;
            int r1 = r1.getRecommendedTimeoutMillis(r2, r3)
            return r1
    }
}
