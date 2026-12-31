package androidx.compose.ui.graphics.colorspace;
/* compiled from: Illuminant.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0014\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0006R\u0011\u0010\u0013\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0006R\u0011\u0010\u0015\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0006R\u0011\u0010\u0017\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0006R\u0011\u0010\u0019\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0006¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Illuminant;", "", "()V", "A", "Landroidx/compose/ui/graphics/colorspace/WhitePoint;", "getA", "()Landroidx/compose/ui/graphics/colorspace/WhitePoint;", "B", "getB", "C", "getC", "D50", "getD50", "D50Xyz", "", "getD50Xyz$ui_graphics_release", "()[F", "D55", "getD55", "D60", "getD60", "D65", "getD65", "D75", "getD75", "E", "getE", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Illuminant {
    private static final androidx.compose.ui.graphics.colorspace.WhitePoint A = null;
    private static final androidx.compose.ui.graphics.colorspace.WhitePoint B = null;
    private static final androidx.compose.ui.graphics.colorspace.WhitePoint C = null;
    private static final androidx.compose.ui.graphics.colorspace.WhitePoint D50 = null;
    private static final float[] D50Xyz = null;
    private static final androidx.compose.ui.graphics.colorspace.WhitePoint D55 = null;
    private static final androidx.compose.ui.graphics.colorspace.WhitePoint D60 = null;
    private static final androidx.compose.ui.graphics.colorspace.WhitePoint D65 = null;
    private static final androidx.compose.ui.graphics.colorspace.WhitePoint D75 = null;
    private static final androidx.compose.ui.graphics.colorspace.WhitePoint E = null;
    public static final androidx.compose.ui.graphics.colorspace.Illuminant INSTANCE = null;

    static {
            androidx.compose.ui.graphics.colorspace.Illuminant r0 = new androidx.compose.ui.graphics.colorspace.Illuminant
            r0.<init>()
            androidx.compose.ui.graphics.colorspace.Illuminant.INSTANCE = r0
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = new androidx.compose.ui.graphics.colorspace.WhitePoint
            r1 = 1055205349(0x3ee527e5, float:0.44757)
            r2 = 1053859145(0x3ed09d49, float:0.40745)
            r0.<init>(r1, r2)
            androidx.compose.ui.graphics.colorspace.Illuminant.A = r0
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = new androidx.compose.ui.graphics.colorspace.WhitePoint
            r1 = 1051878427(0x3eb2641b, float:0.34842)
            r2 = 1051985466(0x3eb4063a, float:0.35161)
            r0.<init>(r1, r2)
            androidx.compose.ui.graphics.colorspace.Illuminant.B = r0
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = new androidx.compose.ui.graphics.colorspace.WhitePoint
            r1 = 1050591279(0x3e9ec02f, float:0.31006)
            r2 = 1050795961(0x3ea1dfb9, float:0.31616)
            r0.<init>(r1, r2)
            androidx.compose.ui.graphics.colorspace.Illuminant.C = r0
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = new androidx.compose.ui.graphics.colorspace.WhitePoint
            r1 = 1051786153(0x3eb0fba9, float:0.34567)
            r2 = 1052216656(0x3eb78d50, float:0.3585)
            r0.<init>(r1, r2)
            androidx.compose.ui.graphics.colorspace.Illuminant.D50 = r0
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = new androidx.compose.ui.graphics.colorspace.WhitePoint
            r1 = 1051341556(0x3eaa32f4, float:0.33242)
            r2 = 1051845208(0x3eb1e258, float:0.34743)
            r0.<init>(r1, r2)
            androidx.compose.ui.graphics.colorspace.Illuminant.D55 = r0
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = new androidx.compose.ui.graphics.colorspace.WhitePoint
            r1 = 1050981182(0x3ea4b33e, float:0.32168)
            r2 = 1051517717(0x3eace315, float:0.33767)
            r0.<init>(r1, r2)
            androidx.compose.ui.graphics.colorspace.Illuminant.D60 = r0
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = new androidx.compose.ui.graphics.colorspace.WhitePoint
            r1 = 1050680198(0x3ea01b86, float:0.31271)
            r2 = 1051227471(0x3ea8754f, float:0.32902)
            r0.<init>(r1, r2)
            androidx.compose.ui.graphics.colorspace.Illuminant.D65 = r0
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = new androidx.compose.ui.graphics.colorspace.WhitePoint
            r1 = 1050220838(0x3e991926, float:0.29902)
            r2 = 1050752005(0x3ea13405, float:0.31485)
            r0.<init>(r1, r2)
            androidx.compose.ui.graphics.colorspace.Illuminant.D75 = r0
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = new androidx.compose.ui.graphics.colorspace.WhitePoint
            r1 = 1051372091(0x3eaaaa3b, float:0.33333)
            r0.<init>(r1, r1)
            androidx.compose.ui.graphics.colorspace.Illuminant.E = r0
            r0 = 3
            float[] r0 = new float[r0]
            r0 = {x0082: FILL_ARRAY_DATA  , data: [1064752793, 1065353216, 1062420357} // fill-array
            androidx.compose.ui.graphics.colorspace.Illuminant.D50Xyz = r0
            return
    }

    private Illuminant() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.ui.graphics.colorspace.WhitePoint getA() {
            r1 = this;
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = androidx.compose.ui.graphics.colorspace.Illuminant.A
            return r0
    }

    public final androidx.compose.ui.graphics.colorspace.WhitePoint getB() {
            r1 = this;
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = androidx.compose.ui.graphics.colorspace.Illuminant.B
            return r0
    }

    public final androidx.compose.ui.graphics.colorspace.WhitePoint getC() {
            r1 = this;
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = androidx.compose.ui.graphics.colorspace.Illuminant.C
            return r0
    }

    public final androidx.compose.ui.graphics.colorspace.WhitePoint getD50() {
            r1 = this;
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = androidx.compose.ui.graphics.colorspace.Illuminant.D50
            return r0
    }

    public final float[] getD50Xyz$ui_graphics_release() {
            r1 = this;
            float[] r0 = androidx.compose.ui.graphics.colorspace.Illuminant.D50Xyz
            return r0
    }

    public final androidx.compose.ui.graphics.colorspace.WhitePoint getD55() {
            r1 = this;
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = androidx.compose.ui.graphics.colorspace.Illuminant.D55
            return r0
    }

    public final androidx.compose.ui.graphics.colorspace.WhitePoint getD60() {
            r1 = this;
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = androidx.compose.ui.graphics.colorspace.Illuminant.D60
            return r0
    }

    public final androidx.compose.ui.graphics.colorspace.WhitePoint getD65() {
            r1 = this;
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = androidx.compose.ui.graphics.colorspace.Illuminant.D65
            return r0
    }

    public final androidx.compose.ui.graphics.colorspace.WhitePoint getD75() {
            r1 = this;
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = androidx.compose.ui.graphics.colorspace.Illuminant.D75
            return r0
    }

    public final androidx.compose.ui.graphics.colorspace.WhitePoint getE() {
            r1 = this;
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = androidx.compose.ui.graphics.colorspace.Illuminant.E
            return r0
    }
}
