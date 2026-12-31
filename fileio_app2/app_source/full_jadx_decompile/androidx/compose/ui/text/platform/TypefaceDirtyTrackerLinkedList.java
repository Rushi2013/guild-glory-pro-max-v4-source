package androidx.compose.ui.text.platform;
/* compiled from: AndroidParagraphIntrinsics.android.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0000¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/text/platform/TypefaceDirtyTrackerLinkedList;", "", "resolveResult", "Landroidx/compose/runtime/State;", "next", "(Landroidx/compose/runtime/State;Landroidx/compose/ui/text/platform/TypefaceDirtyTrackerLinkedList;)V", "initial", "getInitial", "()Ljava/lang/Object;", "isStaleResolvedFont", "", "()Z", "typeface", "Landroid/graphics/Typeface;", "getTypeface", "()Landroid/graphics/Typeface;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TypefaceDirtyTrackerLinkedList {
    private final java.lang.Object initial;
    private final androidx.compose.ui.text.platform.TypefaceDirtyTrackerLinkedList next;
    private final androidx.compose.runtime.State<java.lang.Object> resolveResult;

    public TypefaceDirtyTrackerLinkedList(androidx.compose.runtime.State<? extends java.lang.Object> r1, androidx.compose.ui.text.platform.TypefaceDirtyTrackerLinkedList r2) {
            r0 = this;
            r0.<init>()
            r0.resolveResult = r1
            r0.next = r2
            java.lang.Object r1 = r1.getValue()
            r0.initial = r1
            return
    }

    public /* synthetic */ TypefaceDirtyTrackerLinkedList(androidx.compose.runtime.State r1, androidx.compose.ui.text.platform.TypefaceDirtyTrackerLinkedList r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.<init>(r1, r2)
            return
    }

    public final java.lang.Object getInitial() {
            r1 = this;
            java.lang.Object r0 = r1.initial
            return r0
    }

    public final android.graphics.Typeface getTypeface() {
            r2 = this;
            java.lang.Object r0 = r2.initial
            java.lang.String r1 = "null cannot be cast to non-null type android.graphics.Typeface"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            android.graphics.Typeface r0 = (android.graphics.Typeface) r0
            return r0
    }

    public final boolean isStaleResolvedFont() {
            r2 = this;
            androidx.compose.runtime.State<java.lang.Object> r0 = r2.resolveResult
            java.lang.Object r0 = r0.getValue()
            java.lang.Object r1 = r2.initial
            if (r0 != r1) goto L17
            androidx.compose.ui.text.platform.TypefaceDirtyTrackerLinkedList r0 = r2.next
            if (r0 == 0) goto L15
            boolean r0 = r0.isStaleResolvedFont()
            if (r0 == 0) goto L15
            goto L17
        L15:
            r0 = 0
            goto L18
        L17:
            r0 = 1
        L18:
            return r0
    }
}
