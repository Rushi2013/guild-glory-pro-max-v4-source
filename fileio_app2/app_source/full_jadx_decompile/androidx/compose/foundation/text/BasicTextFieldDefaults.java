package androidx.compose.foundation.text;
/* compiled from: BasicTextField.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/BasicTextFieldDefaults;", "", "()V", "CursorBrush", "Landroidx/compose/ui/graphics/SolidColor;", "getCursorBrush", "()Landroidx/compose/ui/graphics/SolidColor;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class BasicTextFieldDefaults {
    private static final androidx.compose.ui.graphics.SolidColor CursorBrush = null;
    public static final androidx.compose.foundation.text.BasicTextFieldDefaults INSTANCE = null;

    static {
            androidx.compose.foundation.text.BasicTextFieldDefaults r0 = new androidx.compose.foundation.text.BasicTextFieldDefaults
            r0.<init>()
            androidx.compose.foundation.text.BasicTextFieldDefaults.INSTANCE = r0
            androidx.compose.ui.graphics.SolidColor r0 = new androidx.compose.ui.graphics.SolidColor
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3866getBlack0d7_KjU()
            r3 = 0
            r0.<init>(r1, r3)
            androidx.compose.foundation.text.BasicTextFieldDefaults.CursorBrush = r0
            return
    }

    private BasicTextFieldDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.ui.graphics.SolidColor getCursorBrush() {
            r1 = this;
            androidx.compose.ui.graphics.SolidColor r0 = androidx.compose.foundation.text.BasicTextFieldDefaults.CursorBrush
            return r0
    }
}
