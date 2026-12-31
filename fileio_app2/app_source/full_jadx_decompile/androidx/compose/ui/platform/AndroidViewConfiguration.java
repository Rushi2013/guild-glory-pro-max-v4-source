package androidx.compose.ui.platform;
/* compiled from: AndroidViewConfiguration.android.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\bR\u0014\u0010\u0013\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/platform/AndroidViewConfiguration;", "Landroidx/compose/ui/platform/ViewConfiguration;", "viewConfiguration", "Landroid/view/ViewConfiguration;", "(Landroid/view/ViewConfiguration;)V", "doubleTapMinTimeMillis", "", "getDoubleTapMinTimeMillis", "()J", "doubleTapTimeoutMillis", "getDoubleTapTimeoutMillis", "handwritingGestureLineMargin", "", "getHandwritingGestureLineMargin", "()F", "handwritingSlop", "getHandwritingSlop", "longPressTimeoutMillis", "getLongPressTimeoutMillis", "maximumFlingVelocity", "getMaximumFlingVelocity", "touchSlop", "getTouchSlop", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidViewConfiguration implements androidx.compose.ui.platform.ViewConfiguration {
    public static final int $stable = 8;
    private final android.view.ViewConfiguration viewConfiguration;

    static {
            return
    }

    public AndroidViewConfiguration(android.view.ViewConfiguration r1) {
            r0 = this;
            r0.<init>()
            r0.viewConfiguration = r1
            return
    }

    @Override // androidx.compose.ui.platform.ViewConfiguration
    public long getDoubleTapMinTimeMillis() {
            r2 = this;
            r0 = 40
            return r0
    }

    @Override // androidx.compose.ui.platform.ViewConfiguration
    public long getDoubleTapTimeoutMillis() {
            r2 = this;
            int r0 = android.view.ViewConfiguration.getDoubleTapTimeout()
            long r0 = (long) r0
            return r0
    }

    @Override // androidx.compose.ui.platform.ViewConfiguration
    public float getHandwritingGestureLineMargin() {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto Lf
            androidx.compose.ui.platform.AndroidViewConfigurationApi34 r0 = androidx.compose.ui.platform.AndroidViewConfigurationApi34.INSTANCE
            android.view.ViewConfiguration r1 = r2.viewConfiguration
            float r0 = r0.getScaledHandwritingGestureLineMargin(r1)
            goto L13
        Lf:
            float r0 = super.getHandwritingGestureLineMargin()
        L13:
            return r0
    }

    @Override // androidx.compose.ui.platform.ViewConfiguration
    public float getHandwritingSlop() {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto Lf
            androidx.compose.ui.platform.AndroidViewConfigurationApi34 r0 = androidx.compose.ui.platform.AndroidViewConfigurationApi34.INSTANCE
            android.view.ViewConfiguration r1 = r2.viewConfiguration
            float r0 = r0.getScaledHandwritingSlop(r1)
            goto L13
        Lf:
            float r0 = super.getHandwritingSlop()
        L13:
            return r0
    }

    @Override // androidx.compose.ui.platform.ViewConfiguration
    public long getLongPressTimeoutMillis() {
            r2 = this;
            int r0 = android.view.ViewConfiguration.getLongPressTimeout()
            long r0 = (long) r0
            return r0
    }

    @Override // androidx.compose.ui.platform.ViewConfiguration
    public float getMaximumFlingVelocity() {
            r1 = this;
            android.view.ViewConfiguration r0 = r1.viewConfiguration
            int r0 = r0.getScaledMaximumFlingVelocity()
            float r0 = (float) r0
            return r0
    }

    @Override // androidx.compose.ui.platform.ViewConfiguration
    public float getTouchSlop() {
            r1 = this;
            android.view.ViewConfiguration r0 = r1.viewConfiguration
            int r0 = r0.getScaledTouchSlop()
            float r0 = (float) r0
            return r0
    }
}
