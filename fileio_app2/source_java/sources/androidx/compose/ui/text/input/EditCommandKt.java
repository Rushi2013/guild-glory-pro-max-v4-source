package androidx.compose.ui.text.input;
/* compiled from: EditCommand.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¨\u0006\u0005"}, d2 = {"isSurrogatePair", "", "high", "", "low", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class EditCommandKt {
    public static final /* synthetic */ boolean access$isSurrogatePair(char r0, char r1) {
            boolean r0 = isSurrogatePair(r0, r1)
            return r0
    }

    private static final boolean isSurrogatePair(char r0, char r1) {
            boolean r0 = java.lang.Character.isHighSurrogate(r0)
            if (r0 == 0) goto Le
            boolean r0 = java.lang.Character.isLowSurrogate(r1)
            if (r0 == 0) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            return r0
    }
}
