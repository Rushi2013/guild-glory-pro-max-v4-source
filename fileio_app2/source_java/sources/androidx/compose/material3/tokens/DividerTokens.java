package androidx.compose.material3.tokens;
/* compiled from: DividerTokens.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\f"}, d2 = {"Landroidx/compose/material3/tokens/DividerTokens;", "", "()V", "Color", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "getColor", "()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "Thickness", "Landroidx/compose/ui/unit/Dp;", "getThickness-D9Ej5fM", "()F", "F", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DividerTokens {
    public static final int $stable = 0;
    private static final androidx.compose.material3.tokens.ColorSchemeKeyTokens Color = null;
    public static final androidx.compose.material3.tokens.DividerTokens INSTANCE = null;
    private static final float Thickness = 0.0f;

    static {
            androidx.compose.material3.tokens.DividerTokens r0 = new androidx.compose.material3.tokens.DividerTokens
            r0.<init>()
            androidx.compose.material3.tokens.DividerTokens.INSTANCE = r0
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r0 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.OutlineVariant
            androidx.compose.material3.tokens.DividerTokens.Color = r0
            r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.tokens.DividerTokens.Thickness = r0
            return
    }

    private DividerTokens() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.material3.tokens.ColorSchemeKeyTokens getColor() {
            r1 = this;
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r0 = androidx.compose.material3.tokens.DividerTokens.Color
            return r0
    }

    /* renamed from: getThickness-D9Ej5fM  reason: not valid java name */
    public final float m2838getThicknessD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.tokens.DividerTokens.Thickness
            return r0
    }
}
