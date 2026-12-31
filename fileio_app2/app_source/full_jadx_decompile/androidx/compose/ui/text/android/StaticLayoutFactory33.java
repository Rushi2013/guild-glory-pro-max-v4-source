package androidx.compose.ui.text.android;
/* compiled from: StaticLayoutFactory.android.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0007¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/text/android/StaticLayoutFactory33;", "", "()V", "isFallbackLineSpacingEnabled", "", "layout", "Landroid/text/StaticLayout;", "setLineBreakConfig", "", "builder", "Landroid/text/StaticLayout$Builder;", "lineBreakStyle", "", "lineBreakWordStyle", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class StaticLayoutFactory33 {
    public static final androidx.compose.ui.text.android.StaticLayoutFactory33 INSTANCE = null;

    static {
            androidx.compose.ui.text.android.StaticLayoutFactory33 r0 = new androidx.compose.ui.text.android.StaticLayoutFactory33
            r0.<init>()
            androidx.compose.ui.text.android.StaticLayoutFactory33.INSTANCE = r0
            return
    }

    private StaticLayoutFactory33() {
            r0 = this;
            r0.<init>()
            return
    }

    @kotlin.jvm.JvmStatic
    public static final boolean isFallbackLineSpacingEnabled(android.text.StaticLayout r0) {
            boolean r0 = r0.isFallbackLineSpacingEnabled()
            return r0
    }

    @kotlin.jvm.JvmStatic
    public static final void setLineBreakConfig(android.text.StaticLayout.Builder r1, int r2, int r3) {
            android.graphics.text.LineBreakConfig$Builder r0 = new android.graphics.text.LineBreakConfig$Builder
            r0.<init>()
            android.graphics.text.LineBreakConfig$Builder r2 = r0.setLineBreakStyle(r2)
            android.graphics.text.LineBreakConfig$Builder r2 = r2.setLineBreakWordStyle(r3)
            android.graphics.text.LineBreakConfig r2 = r2.build()
            r1.setLineBreakConfig(r2)
            return
    }
}
