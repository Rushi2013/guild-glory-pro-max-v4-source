package androidx.compose.material3;
/* compiled from: SearchBar.android.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, d2 = {"Landroidx/compose/material3/SearchBarColors;", "", "containerColor", "Landroidx/compose/ui/graphics/Color;", "dividerColor", "(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "inputFieldColors", "Landroidx/compose/material3/TextFieldColors;", "(JJLandroidx/compose/material3/TextFieldColors;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getContainerColor-0d7_KjU", "()J", "J", "getDividerColor-0d7_KjU", "getInputFieldColors$annotations", "()V", "getInputFieldColors", "()Landroidx/compose/material3/TextFieldColors;", "equals", "", "other", "hashCode", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SearchBarColors {
    public static final int $stable = 0;
    private final long containerColor;
    private final long dividerColor;
    private final androidx.compose.material3.TextFieldColors inputFieldColors;

    static {
            return
    }

    private SearchBarColors(long r8, long r10) {
            r7 = this;
            androidx.compose.material3.TextFieldColors r5 = androidx.compose.material3.SearchBar_androidKt.access$getUnspecifiedTextFieldColors$p()
            r6 = 0
            r0 = r7
            r1 = r8
            r3 = r10
            r0.<init>(r1, r3, r5, r6)
            return
    }

    private SearchBarColors(long r1, long r3, androidx.compose.material3.TextFieldColors r5) {
            r0 = this;
            r0.<init>()
            r0.containerColor = r1
            r0.dividerColor = r3
            r0.inputFieldColors = r5
            return
    }

    @kotlin.Deprecated(message = "Search bars now take the input field as a parameter. TextFieldColors should be passed explicitly to the input field. The `inputFieldColors` parameter will be removed in a future version of the library.")
    public /* synthetic */ SearchBarColors(long r1, long r3, androidx.compose.material3.TextFieldColors r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r3, r5)
            return
    }

    public /* synthetic */ SearchBarColors(long r1, long r3, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r3)
            return
    }

    @kotlin.Deprecated(message = "Search bars now take the input field as a parameter. TextFieldColors should be passed explicitly to the input field. The `inputFieldColors` property will be removed in a future version of the library.")
    public static /* synthetic */ void getInputFieldColors$annotations() {
            return
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.material3.SearchBarColors
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            long r3 = r7.containerColor
            androidx.compose.material3.SearchBarColors r8 = (androidx.compose.material3.SearchBarColors) r8
            long r5 = r8.containerColor
            boolean r1 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r5)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.dividerColor
            long r5 = r8.dividerColor
            boolean r1 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r5)
            if (r1 != 0) goto L22
            return r2
        L22:
            androidx.compose.material3.TextFieldColors r1 = r7.inputFieldColors
            androidx.compose.material3.TextFieldColors r8 = r8.inputFieldColors
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r8 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    /* renamed from: getContainerColor-0d7_KjU  reason: not valid java name */
    public final long m2092getContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.containerColor
            return r0
    }

    /* renamed from: getDividerColor-0d7_KjU  reason: not valid java name */
    public final long m2093getDividerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.dividerColor
            return r0
    }

    public final androidx.compose.material3.TextFieldColors getInputFieldColors() {
            r1 = this;
            androidx.compose.material3.TextFieldColors r0 = r1.inputFieldColors
            return r0
    }

    public int hashCode() {
            r3 = this;
            long r0 = r3.containerColor
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            int r0 = r0 * 31
            long r1 = r3.dividerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.material3.TextFieldColors r1 = r3.inputFieldColors
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }
}
