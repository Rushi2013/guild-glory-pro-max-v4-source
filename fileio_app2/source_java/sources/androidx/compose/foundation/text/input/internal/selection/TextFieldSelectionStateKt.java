package androidx.compose.foundation.text.input.internal.selection;
/* compiled from: TextFieldSelectionState.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0002\u001a\u0016\u0010\b\u001a\u00020\t*\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, d2 = {"DEBUG", "", "DEBUG_TAG", "", "logDebug", "", "text", "Lkotlin/Function0;", "reverse", "Landroidx/compose/ui/text/TextRange;", "reverse-5zc-tL8", "(J)J", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldSelectionStateKt {
    private static final boolean DEBUG = false;
    private static final java.lang.String DEBUG_TAG = "TextFieldSelectionState";

    public static final /* synthetic */ void access$logDebug(kotlin.jvm.functions.Function0 r0) {
            logDebug(r0)
            return
    }

    /* renamed from: access$reverse-5zc-tL8  reason: not valid java name */
    public static final /* synthetic */ long m1283access$reverse5zctL8(long r0) {
            long r0 = m1284reverse5zctL8(r0)
            return r0
    }

    private static final void logDebug(kotlin.jvm.functions.Function0<java.lang.String> r0) {
            return
    }

    /* renamed from: reverse-5zc-tL8  reason: not valid java name */
    private static final long m1284reverse5zctL8(long r1) {
            int r0 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r1)
            int r1 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r1)
            long r1 = androidx.compose.ui.text.TextRangeKt.TextRange(r0, r1)
            return r1
    }
}
