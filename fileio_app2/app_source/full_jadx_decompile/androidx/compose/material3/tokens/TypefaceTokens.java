package androidx.compose.material3.tokens;
/* compiled from: TypefaceTokens.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u0011"}, d2 = {"Landroidx/compose/material3/tokens/TypefaceTokens;", "", "()V", "Brand", "Landroidx/compose/ui/text/font/GenericFontFamily;", "getBrand", "()Landroidx/compose/ui/text/font/GenericFontFamily;", "Plain", "getPlain", "WeightBold", "Landroidx/compose/ui/text/font/FontWeight;", "getWeightBold", "()Landroidx/compose/ui/text/font/FontWeight;", "WeightMedium", "getWeightMedium", "WeightRegular", "getWeightRegular", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TypefaceTokens {
    public static final int $stable = 0;
    private static final androidx.compose.ui.text.font.GenericFontFamily Brand = null;
    public static final androidx.compose.material3.tokens.TypefaceTokens INSTANCE = null;
    private static final androidx.compose.ui.text.font.GenericFontFamily Plain = null;
    private static final androidx.compose.ui.text.font.FontWeight WeightBold = null;
    private static final androidx.compose.ui.text.font.FontWeight WeightMedium = null;
    private static final androidx.compose.ui.text.font.FontWeight WeightRegular = null;

    static {
            androidx.compose.material3.tokens.TypefaceTokens r0 = new androidx.compose.material3.tokens.TypefaceTokens
            r0.<init>()
            androidx.compose.material3.tokens.TypefaceTokens.INSTANCE = r0
            androidx.compose.ui.text.font.FontFamily$Companion r0 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r0 = r0.getSansSerif()
            androidx.compose.material3.tokens.TypefaceTokens.Brand = r0
            androidx.compose.ui.text.font.FontFamily$Companion r0 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r0 = r0.getSansSerif()
            androidx.compose.material3.tokens.TypefaceTokens.Plain = r0
            androidx.compose.ui.text.font.FontWeight$Companion r0 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r0 = r0.getBold()
            androidx.compose.material3.tokens.TypefaceTokens.WeightBold = r0
            androidx.compose.ui.text.font.FontWeight$Companion r0 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r0 = r0.getMedium()
            androidx.compose.material3.tokens.TypefaceTokens.WeightMedium = r0
            androidx.compose.ui.text.font.FontWeight$Companion r0 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r0 = r0.getNormal()
            androidx.compose.material3.tokens.TypefaceTokens.WeightRegular = r0
            return
    }

    private TypefaceTokens() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.ui.text.font.GenericFontFamily getBrand() {
            r1 = this;
            androidx.compose.ui.text.font.GenericFontFamily r0 = androidx.compose.material3.tokens.TypefaceTokens.Brand
            return r0
    }

    public final androidx.compose.ui.text.font.GenericFontFamily getPlain() {
            r1 = this;
            androidx.compose.ui.text.font.GenericFontFamily r0 = androidx.compose.material3.tokens.TypefaceTokens.Plain
            return r0
    }

    public final androidx.compose.ui.text.font.FontWeight getWeightBold() {
            r1 = this;
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.material3.tokens.TypefaceTokens.WeightBold
            return r0
    }

    public final androidx.compose.ui.text.font.FontWeight getWeightMedium() {
            r1 = this;
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.material3.tokens.TypefaceTokens.WeightMedium
            return r0
    }

    public final androidx.compose.ui.text.font.FontWeight getWeightRegular() {
            r1 = this;
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.material3.tokens.TypefaceTokens.WeightRegular
            return r0
    }
}
