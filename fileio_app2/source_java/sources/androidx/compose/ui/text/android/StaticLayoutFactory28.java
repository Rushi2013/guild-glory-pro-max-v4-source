package androidx.compose.ui.text.android;
/* compiled from: StaticLayoutFactory.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/ui/text/android/StaticLayoutFactory28;", "", "()V", "setUseLineSpacingFromFallbacks", "", "builder", "Landroid/text/StaticLayout$Builder;", "useFallbackLineSpacing", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class StaticLayoutFactory28 {
    public static final androidx.compose.ui.text.android.StaticLayoutFactory28 INSTANCE = null;

    static {
            androidx.compose.ui.text.android.StaticLayoutFactory28 r0 = new androidx.compose.ui.text.android.StaticLayoutFactory28
            r0.<init>()
            androidx.compose.ui.text.android.StaticLayoutFactory28.INSTANCE = r0
            return
    }

    private StaticLayoutFactory28() {
            r0 = this;
            r0.<init>()
            return
    }

    @kotlin.jvm.JvmStatic
    public static final void setUseLineSpacingFromFallbacks(android.text.StaticLayout.Builder r0, boolean r1) {
            r0.setUseLineSpacingFromFallbacks(r1)
            return
    }
}
