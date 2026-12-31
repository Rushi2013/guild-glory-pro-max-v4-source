package androidx.compose.foundation.text;
/* compiled from: BasicSecureTextField.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0006\u0010\u0011\u001a\u00020\u0004J\f\u0010\u0012\u001a\u00020\u0004*\u00020\u0013H\u0016R+\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078@@BX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/text/PasswordInputTransformation;", "Landroidx/compose/foundation/text/input/InputTransformation;", "scheduleHide", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "<set-?>", "", "revealCodepointIndex", "getRevealCodepointIndex$foundation_release", "()I", "setRevealCodepointIndex", "(I)V", "revealCodepointIndex$delegate", "Landroidx/compose/runtime/MutableIntState;", "getScheduleHide", "()Lkotlin/jvm/functions/Function0;", "hide", "transformInput", "Landroidx/compose/foundation/text/input/TextFieldBuffer;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PasswordInputTransformation implements androidx.compose.foundation.text.input.InputTransformation {
    public static final int $stable = 0;
    private final androidx.compose.runtime.MutableIntState revealCodepointIndex$delegate;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> scheduleHide;

    static {
            return
    }

    public PasswordInputTransformation(kotlin.jvm.functions.Function0<kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.scheduleHide = r1
            r1 = -1
            androidx.compose.runtime.MutableIntState r1 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r1)
            r0.revealCodepointIndex$delegate = r1
            return
    }

    private final void setRevealCodepointIndex(int r2) {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.revealCodepointIndex$delegate
            r0.setIntValue(r2)
            return
    }

    public final int getRevealCodepointIndex$foundation_release() {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.revealCodepointIndex$delegate
            androidx.compose.runtime.IntState r0 = (androidx.compose.runtime.IntState) r0
            int r0 = r0.getIntValue()
            return r0
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> getScheduleHide() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.scheduleHide
            return r0
    }

    public final void hide() {
            r1 = this;
            r0 = -1
            r1.setRevealCodepointIndex(r0)
            return
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    public void transformInput(androidx.compose.foundation.text.input.TextFieldBuffer r6) {
            r5 = this;
            androidx.compose.foundation.text.input.TextFieldBuffer$ChangeList r0 = r6.getChanges()
            int r0 = r0.getChangeCount()
            r1 = 1
            if (r0 != r1) goto L4a
            androidx.compose.foundation.text.input.TextFieldBuffer$ChangeList r0 = r6.getChanges()
            r2 = 0
            long r3 = r0.mo1106getRangejx7JFs(r2)
            int r0 = androidx.compose.ui.text.TextRange.m5780getLengthimpl(r3)
            if (r0 != r1) goto L4a
            androidx.compose.foundation.text.input.TextFieldBuffer$ChangeList r0 = r6.getChanges()
            long r0 = r0.mo1105getOriginalRangejx7JFs(r2)
            int r0 = androidx.compose.ui.text.TextRange.m5780getLengthimpl(r0)
            if (r0 != 0) goto L4a
            boolean r0 = r6.hasSelection()
            if (r0 == 0) goto L2f
            goto L4a
        L2f:
            androidx.compose.foundation.text.input.TextFieldBuffer$ChangeList r6 = r6.getChanges()
            long r0 = r6.mo1106getRangejx7JFs(r2)
            int r6 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r0)
            int r0 = r5.getRevealCodepointIndex$foundation_release()
            if (r0 == r6) goto L49
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r5.scheduleHide
            r0.invoke()
            r5.setRevealCodepointIndex(r6)
        L49:
            return
        L4a:
            r6 = -1
            r5.setRevealCodepointIndex(r6)
            return
    }
}
