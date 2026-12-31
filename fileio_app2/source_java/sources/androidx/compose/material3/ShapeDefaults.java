package androidx.compose.material3;
/* compiled from: Shapes.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, d2 = {"Landroidx/compose/material3/ShapeDefaults;", "", "()V", "ExtraLarge", "Landroidx/compose/foundation/shape/CornerBasedShape;", "getExtraLarge", "()Landroidx/compose/foundation/shape/CornerBasedShape;", "ExtraSmall", "getExtraSmall", "Large", "getLarge", "Medium", "getMedium", "Small", "getSmall", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ShapeDefaults {
    public static final int $stable = 0;
    private static final androidx.compose.foundation.shape.CornerBasedShape ExtraLarge = null;
    private static final androidx.compose.foundation.shape.CornerBasedShape ExtraSmall = null;
    public static final androidx.compose.material3.ShapeDefaults INSTANCE = null;
    private static final androidx.compose.foundation.shape.CornerBasedShape Large = null;
    private static final androidx.compose.foundation.shape.CornerBasedShape Medium = null;
    private static final androidx.compose.foundation.shape.CornerBasedShape Small = null;

    static {
            androidx.compose.material3.ShapeDefaults r0 = new androidx.compose.material3.ShapeDefaults
            r0.<init>()
            androidx.compose.material3.ShapeDefaults.INSTANCE = r0
            androidx.compose.material3.tokens.ShapeTokens r0 = androidx.compose.material3.tokens.ShapeTokens.INSTANCE
            androidx.compose.foundation.shape.RoundedCornerShape r0 = r0.getCornerExtraSmall()
            androidx.compose.foundation.shape.CornerBasedShape r0 = (androidx.compose.foundation.shape.CornerBasedShape) r0
            androidx.compose.material3.ShapeDefaults.ExtraSmall = r0
            androidx.compose.material3.tokens.ShapeTokens r0 = androidx.compose.material3.tokens.ShapeTokens.INSTANCE
            androidx.compose.foundation.shape.RoundedCornerShape r0 = r0.getCornerSmall()
            androidx.compose.foundation.shape.CornerBasedShape r0 = (androidx.compose.foundation.shape.CornerBasedShape) r0
            androidx.compose.material3.ShapeDefaults.Small = r0
            androidx.compose.material3.tokens.ShapeTokens r0 = androidx.compose.material3.tokens.ShapeTokens.INSTANCE
            androidx.compose.foundation.shape.RoundedCornerShape r0 = r0.getCornerMedium()
            androidx.compose.foundation.shape.CornerBasedShape r0 = (androidx.compose.foundation.shape.CornerBasedShape) r0
            androidx.compose.material3.ShapeDefaults.Medium = r0
            androidx.compose.material3.tokens.ShapeTokens r0 = androidx.compose.material3.tokens.ShapeTokens.INSTANCE
            androidx.compose.foundation.shape.RoundedCornerShape r0 = r0.getCornerLarge()
            androidx.compose.foundation.shape.CornerBasedShape r0 = (androidx.compose.foundation.shape.CornerBasedShape) r0
            androidx.compose.material3.ShapeDefaults.Large = r0
            androidx.compose.material3.tokens.ShapeTokens r0 = androidx.compose.material3.tokens.ShapeTokens.INSTANCE
            androidx.compose.foundation.shape.RoundedCornerShape r0 = r0.getCornerExtraLarge()
            androidx.compose.foundation.shape.CornerBasedShape r0 = (androidx.compose.foundation.shape.CornerBasedShape) r0
            androidx.compose.material3.ShapeDefaults.ExtraLarge = r0
            return
    }

    private ShapeDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.foundation.shape.CornerBasedShape getExtraLarge() {
            r1 = this;
            androidx.compose.foundation.shape.CornerBasedShape r0 = androidx.compose.material3.ShapeDefaults.ExtraLarge
            return r0
    }

    public final androidx.compose.foundation.shape.CornerBasedShape getExtraSmall() {
            r1 = this;
            androidx.compose.foundation.shape.CornerBasedShape r0 = androidx.compose.material3.ShapeDefaults.ExtraSmall
            return r0
    }

    public final androidx.compose.foundation.shape.CornerBasedShape getLarge() {
            r1 = this;
            androidx.compose.foundation.shape.CornerBasedShape r0 = androidx.compose.material3.ShapeDefaults.Large
            return r0
    }

    public final androidx.compose.foundation.shape.CornerBasedShape getMedium() {
            r1 = this;
            androidx.compose.foundation.shape.CornerBasedShape r0 = androidx.compose.material3.ShapeDefaults.Medium
            return r0
    }

    public final androidx.compose.foundation.shape.CornerBasedShape getSmall() {
            r1 = this;
            androidx.compose.foundation.shape.CornerBasedShape r0 = androidx.compose.material3.ShapeDefaults.Small
            return r0
    }
}
