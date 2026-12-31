package androidx.compose.foundation.text.input;
/* compiled from: InputTransformation.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bç\u0080\u0001\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bJ\f\u0010\u0006\u001a\u00020\u0007*\u00020\bH\u0016J\f\u0010\t\u001a\u00020\u0007*\u00020\nH&R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text/input/InputTransformation;", "", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "getKeyboardOptions", "()Landroidx/compose/foundation/text/KeyboardOptions;", "applySemantics", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "transformInput", "Landroidx/compose/foundation/text/input/TextFieldBuffer;", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface InputTransformation {
    public static final androidx.compose.foundation.text.input.InputTransformation.Companion Companion = null;

    /* compiled from: InputTransformation.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/text/input/InputTransformation$Companion;", "Landroidx/compose/foundation/text/input/InputTransformation;", "()V", "transformInput", "", "Landroidx/compose/foundation/text/input/TextFieldBuffer;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion implements androidx.compose.foundation.text.input.InputTransformation {
        static final /* synthetic */ androidx.compose.foundation.text.input.InputTransformation.Companion $$INSTANCE = null;

        static {
                androidx.compose.foundation.text.input.InputTransformation$Companion r0 = new androidx.compose.foundation.text.input.InputTransformation$Companion
                r0.<init>()
                androidx.compose.foundation.text.input.InputTransformation.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // androidx.compose.foundation.text.input.InputTransformation
        public void transformInput(androidx.compose.foundation.text.input.TextFieldBuffer r1) {
                r0 = this;
                return
        }
    }

    static {
            androidx.compose.foundation.text.input.InputTransformation$Companion r0 = androidx.compose.foundation.text.input.InputTransformation.Companion.$$INSTANCE
            androidx.compose.foundation.text.input.InputTransformation.Companion = r0
            return
    }

    default void applySemantics(androidx.compose.ui.semantics.SemanticsPropertyReceiver r1) {
            r0 = this;
            return
    }

    default androidx.compose.foundation.text.KeyboardOptions getKeyboardOptions() {
            r1 = this;
            r0 = 0
            return r0
    }

    void transformInput(androidx.compose.foundation.text.input.TextFieldBuffer r1);
}
