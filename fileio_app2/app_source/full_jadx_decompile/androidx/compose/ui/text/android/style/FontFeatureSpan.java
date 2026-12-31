package androidx.compose.ui.text.android.style;
/* compiled from: FontFeatureSpan.android.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Landroidx/compose/ui/text/android/style/FontFeatureSpan;", "Landroid/text/style/MetricAffectingSpan;", "fontFeatureSettings", "", "(Ljava/lang/String;)V", "getFontFeatureSettings", "()Ljava/lang/String;", "updateDrawState", "", "textPaint", "Landroid/text/TextPaint;", "updateMeasureState", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FontFeatureSpan extends android.text.style.MetricAffectingSpan {
    public static final int $stable = 0;
    private final java.lang.String fontFeatureSettings;

    static {
            return
    }

    public FontFeatureSpan(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.fontFeatureSettings = r1
            return
    }

    public final java.lang.String getFontFeatureSettings() {
            r1 = this;
            java.lang.String r0 = r1.fontFeatureSettings
            return r0
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(android.text.TextPaint r2) {
            r1 = this;
            java.lang.String r0 = r1.fontFeatureSettings
            r2.setFontFeatureSettings(r0)
            return
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(android.text.TextPaint r2) {
            r1 = this;
            java.lang.String r0 = r1.fontFeatureSettings
            r2.setFontFeatureSettings(r0)
            return
    }
}
