package androidx.compose.foundation.content;
/* compiled from: TransferableContent.android.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0007\u001a\u0014\u0010\u0006\u001a\u00020\u0005*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0007\u001a\u000e\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u000bH\u0000¨\u0006\f"}, d2 = {"consume", "Landroidx/compose/foundation/content/TransferableContent;", "predicate", "Lkotlin/Function1;", "Landroid/content/ClipData$Item;", "", "hasMediaType", "mediaType", "Landroidx/compose/foundation/content/MediaType;", "readPlainText", "", "Landroidx/compose/ui/platform/ClipEntry;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TransferableContent_androidKt {
    public static final androidx.compose.foundation.content.TransferableContent consume(androidx.compose.foundation.content.TransferableContent r12, kotlin.jvm.functions.Function1<? super android.content.ClipData.Item, java.lang.Boolean> r13) {
            androidx.compose.ui.platform.ClipEntry r0 = r12.getClipEntry()
            android.content.ClipData r0 = r0.getClipData()
            int r1 = r0.getItemCount()
            r2 = 0
            r3 = 0
            r4 = 1
            if (r1 != r4) goto L24
            android.content.ClipData$Item r0 = r0.getItemAt(r2)
            java.lang.Object r13 = r13.invoke(r0)
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 != 0) goto L22
            goto L23
        L22:
            r12 = r3
        L23:
            return r12
        L24:
            int r1 = r0.getItemCount()
            r5 = r3
        L29:
            if (r2 >= r1) goto L4a
            android.content.ClipData$Item r6 = r0.getItemAt(r2)
            java.lang.Object r7 = r13.invoke(r6)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L47
            if (r5 != 0) goto L44
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.List r5 = (java.util.List) r5
        L44:
            r5.add(r6)
        L47:
            int r2 = r2 + 1
            goto L29
        L4a:
            r13 = r5
            java.util.Collection r13 = (java.util.Collection) r13
            if (r13 == 0) goto La3
            boolean r13 = r13.isEmpty()
            if (r13 == 0) goto L56
            goto La3
        L56:
            int r13 = r5.size()
            int r0 = r0.getItemCount()
            if (r13 != r0) goto L61
            return r12
        L61:
            android.content.ClipDescription r13 = new android.content.ClipDescription
            androidx.compose.ui.platform.ClipMetadata r0 = r12.getClipMetadata()
            android.content.ClipDescription r0 = r0.getClipDescription()
            r13.<init>(r0)
            android.content.ClipData r0 = new android.content.ClipData
            java.lang.Object r1 = kotlin.collections.CollectionsKt.first(r5)
            android.content.ClipData$Item r1 = (android.content.ClipData.Item) r1
            r0.<init>(r13, r1)
            int r1 = r5.size()
        L7d:
            if (r4 >= r1) goto L8b
            java.lang.Object r2 = r5.get(r4)
            android.content.ClipData$Item r2 = (android.content.ClipData.Item) r2
            r0.addItem(r2)
            int r4 = r4 + 1
            goto L7d
        L8b:
            androidx.compose.foundation.content.TransferableContent r1 = new androidx.compose.foundation.content.TransferableContent
            androidx.compose.ui.platform.ClipEntry r7 = androidx.compose.ui.platform.AndroidClipboardManager_androidKt.toClipEntry(r0)
            androidx.compose.ui.platform.ClipMetadata r8 = androidx.compose.ui.platform.AndroidClipboardManager_androidKt.toClipMetadata(r13)
            int r9 = r12.m328getSourcekB6V9T0()
            androidx.compose.foundation.content.PlatformTransferableContent r10 = r12.getPlatformTransferableContent()
            r11 = 0
            r6 = r1
            r6.<init>(r7, r8, r9, r10, r11)
            return r1
        La3:
            return r3
    }

    public static final boolean hasMediaType(androidx.compose.foundation.content.TransferableContent r0, androidx.compose.foundation.content.MediaType r1) {
            androidx.compose.ui.platform.ClipMetadata r0 = r0.getClipMetadata()
            android.content.ClipDescription r0 = r0.getClipDescription()
            java.lang.String r1 = r1.getRepresentation()
            boolean r0 = r0.hasMimeType(r1)
            return r0
    }

    public static final java.lang.String readPlainText(androidx.compose.ui.platform.ClipEntry r6) {
            android.content.ClipData r0 = r6.getClipData()
            int r0 = r0.getItemCount()
            r1 = 0
            r2 = r1
            r3 = r2
        Lb:
            r4 = 1
            if (r2 >= r0) goto L25
            if (r3 != 0) goto L21
            android.content.ClipData r3 = r6.getClipData()
            android.content.ClipData$Item r3 = r3.getItemAt(r2)
            java.lang.CharSequence r3 = r3.getText()
            if (r3 == 0) goto L1f
            goto L21
        L1f:
            r3 = r1
            goto L22
        L21:
            r3 = r4
        L22:
            int r2 = r2 + 1
            goto Lb
        L25:
            if (r3 == 0) goto L5d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.ClipData r2 = r6.getClipData()
            int r2 = r2.getItemCount()
            r3 = r1
        L35:
            if (r1 >= r2) goto L53
            android.content.ClipData r5 = r6.getClipData()
            android.content.ClipData$Item r5 = r5.getItemAt(r1)
            java.lang.CharSequence r5 = r5.getText()
            if (r5 == 0) goto L50
            if (r3 == 0) goto L4c
            java.lang.String r3 = "\n"
            r0.append(r3)
        L4c:
            r0.append(r5)
            r3 = r4
        L50:
            int r1 = r1 + 1
            goto L35
        L53:
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            goto L5e
        L5d:
            r6 = 0
        L5e:
            return r6
    }
}
