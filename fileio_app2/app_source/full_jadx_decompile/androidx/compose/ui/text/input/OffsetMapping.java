package androidx.compose.ui.text.input;
/* compiled from: OffsetMapping.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/input/OffsetMapping;", "", "originalToTransformed", "", "offset", "transformedToOriginal", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface OffsetMapping {
    public static final androidx.compose.ui.text.input.OffsetMapping.Companion Companion = null;

    /* compiled from: OffsetMapping.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/text/input/OffsetMapping$Companion;", "", "()V", "Identity", "Landroidx/compose/ui/text/input/OffsetMapping;", "getIdentity", "()Landroidx/compose/ui/text/input/OffsetMapping;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.ui.text.input.OffsetMapping.Companion $$INSTANCE = null;
        private static final androidx.compose.ui.text.input.OffsetMapping Identity = null;

        static {
                androidx.compose.ui.text.input.OffsetMapping$Companion r0 = new androidx.compose.ui.text.input.OffsetMapping$Companion
                r0.<init>()
                androidx.compose.ui.text.input.OffsetMapping.Companion.$$INSTANCE = r0
                androidx.compose.ui.text.input.OffsetMapping$Companion$Identity$1 r0 = new androidx.compose.ui.text.input.OffsetMapping$Companion$Identity$1
                r0.<init>()
                androidx.compose.ui.text.input.OffsetMapping r0 = (androidx.compose.ui.text.input.OffsetMapping) r0
                androidx.compose.ui.text.input.OffsetMapping.Companion.Identity = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.ui.text.input.OffsetMapping getIdentity() {
                r1 = this;
                androidx.compose.ui.text.input.OffsetMapping r0 = androidx.compose.ui.text.input.OffsetMapping.Companion.Identity
                return r0
        }
    }

    static {
            androidx.compose.ui.text.input.OffsetMapping$Companion r0 = androidx.compose.ui.text.input.OffsetMapping.Companion.$$INSTANCE
            androidx.compose.ui.text.input.OffsetMapping.Companion = r0
            return
    }

    int originalToTransformed(int r1);

    int transformedToOriginal(int r1);
}
