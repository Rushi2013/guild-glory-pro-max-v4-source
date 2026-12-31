package androidx.compose.ui.viewinterop;
/* compiled from: AndroidViewHolder.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AndroidViewHolder$Companion$OnCommitAffectingUpdate$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1<androidx.compose.ui.viewinterop.AndroidViewHolder, kotlin.Unit> {
    public static final androidx.compose.ui.viewinterop.AndroidViewHolder$Companion$OnCommitAffectingUpdate$1 INSTANCE = null;

    public static /* synthetic */ void $r8$lambda$ONKzdSlEJ3y5SXQ3mz_NY0YjNXE(kotlin.jvm.functions.Function0 r0) {
            invoke$lambda$0(r0)
            return
    }

    static {
            androidx.compose.ui.viewinterop.AndroidViewHolder$Companion$OnCommitAffectingUpdate$1 r0 = new androidx.compose.ui.viewinterop.AndroidViewHolder$Companion$OnCommitAffectingUpdate$1
            r0.<init>()
            androidx.compose.ui.viewinterop.AndroidViewHolder$Companion$OnCommitAffectingUpdate$1.INSTANCE = r0
            return
    }

    AndroidViewHolder$Companion$OnCommitAffectingUpdate$1() {
            r1 = this;
            r0 = 1
            r1.<init>(r0)
            return
    }

    private static final void invoke$lambda$0(kotlin.jvm.functions.Function0 r0) {
            r0.invoke()
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.viewinterop.AndroidViewHolder r1) {
            r0 = this;
            androidx.compose.ui.viewinterop.AndroidViewHolder r1 = (androidx.compose.ui.viewinterop.AndroidViewHolder) r1
            r0.invoke2(r1)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(androidx.compose.ui.viewinterop.AndroidViewHolder r3) {
            r2 = this;
            android.os.Handler r0 = r3.getHandler()
            kotlin.jvm.functions.Function0 r3 = androidx.compose.ui.viewinterop.AndroidViewHolder.access$getRunUpdate$p(r3)
            androidx.compose.ui.viewinterop.AndroidViewHolder$Companion$OnCommitAffectingUpdate$1$$ExternalSyntheticLambda0 r1 = new androidx.compose.ui.viewinterop.AndroidViewHolder$Companion$OnCommitAffectingUpdate$1$$ExternalSyntheticLambda0
            r1.<init>(r3)
            r0.post(r1)
            return
    }
}
