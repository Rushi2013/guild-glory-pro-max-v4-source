package androidx.compose.ui.text;
/* compiled from: Html.android.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J)\u0010\u0006\u001a\u00020\u00072\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0096\u0001J\t\u0010\u000e\u001a\u00020\u0007H\u0096\u0001J&\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0016J\u0019\u0010\u0014\u001a\u00020\u00072\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\u00110\u0011H\u0096\u0001J\b\u0010\u0015\u001a\u00020\u0007H\u0002J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J)\u0010\u0019\u001a\u00020\u00072\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0096\u0001J)\u0010\u001a\u001a\u00020\u00072\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\u00110\u00112\u000e\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\u00110\u0011H\u0096\u0001J\u0019\u0010\u001b\u001a\u00020\u00072\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\u001c0\u001cH\u0096\u0001J\u0019\u0010\u001d\u001a\u00020\u00072\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\u00110\u0011H\u0096\u0001J\t\u0010\u001e\u001a\u00020\u0007H\u0096\u0001J0\u0010\u001f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010 \u001a\u0004\u0018\u00010\u0018H\u0016J)\u0010!\u001a\u00020\u00072\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\u00110\u00112\u000e\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\u00110\u0011H\u0096\u0001R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Landroidx/compose/ui/text/AnnotationContentHandler;", "Lorg/xml/sax/ContentHandler;", "contentHandler", "output", "Landroid/text/Editable;", "(Lorg/xml/sax/ContentHandler;Landroid/text/Editable;)V", "characters", "", "p0", "", "kotlin.jvm.PlatformType", "p1", "", "p2", "endDocument", "endElement", "uri", "", "localName", "qName", "endPrefixMapping", "handleAnnotationEnd", "handleAnnotationStart", "attributes", "Lorg/xml/sax/Attributes;", "ignorableWhitespace", "processingInstruction", "setDocumentLocator", "Lorg/xml/sax/Locator;", "skippedEntity", "startDocument", "startElement", "atts", "startPrefixMapping", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AnnotationContentHandler implements org.xml.sax.ContentHandler {
    private final org.xml.sax.ContentHandler contentHandler;
    private final android.text.Editable output;

    public AnnotationContentHandler(org.xml.sax.ContentHandler r1, android.text.Editable r2) {
            r0 = this;
            r0.<init>()
            r0.contentHandler = r1
            r0.output = r2
            return
    }

    private final void handleAnnotationEnd() {
            r8 = this;
            android.text.Editable r0 = r8.output
            int r1 = r0.length()
            java.lang.Class<androidx.compose.ui.text.AnnotationSpan> r2 = androidx.compose.ui.text.AnnotationSpan.class
            r3 = 0
            java.lang.Object[] r0 = r0.getSpans(r3, r1, r2)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Collection r1 = (java.util.Collection) r1
            int r2 = r0.length
            r4 = r3
        L16:
            if (r4 >= r2) goto L2d
            r5 = r0[r4]
            r6 = r5
            androidx.compose.ui.text.AnnotationSpan r6 = (androidx.compose.ui.text.AnnotationSpan) r6
            android.text.Editable r7 = r8.output
            int r6 = r7.getSpanFlags(r6)
            r7 = 17
            if (r6 != r7) goto L2a
            r1.add(r5)
        L2a:
            int r4 = r4 + 1
            goto L16
        L2d:
            java.util.List r1 = (java.util.List) r1
            int r0 = r1.size()
        L33:
            if (r3 >= r0) goto L58
            java.lang.Object r2 = r1.get(r3)
            androidx.compose.ui.text.AnnotationSpan r2 = (androidx.compose.ui.text.AnnotationSpan) r2
            android.text.Editable r4 = r8.output
            int r4 = r4.getSpanStart(r2)
            android.text.Editable r5 = r8.output
            int r5 = r5.length()
            android.text.Editable r6 = r8.output
            r6.removeSpan(r2)
            if (r4 == r5) goto L55
            android.text.Editable r6 = r8.output
            r7 = 33
            r6.setSpan(r2, r4, r5, r7)
        L55:
            int r3 = r3 + 1
            goto L33
        L58:
            return
    }

    private final void handleAnnotationStart(org.xml.sax.Attributes r8) {
            r7 = this;
            int r0 = r8.getLength()
            r1 = 0
        L5:
            if (r1 >= r0) goto L3f
            java.lang.String r2 = r8.getLocalName(r1)
            java.lang.String r3 = ""
            if (r2 != 0) goto L10
            r2 = r3
        L10:
            java.lang.String r4 = r8.getValue(r1)
            if (r4 != 0) goto L17
            goto L18
        L17:
            r3 = r4
        L18:
            r4 = r2
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            int r4 = r4.length()
            if (r4 <= 0) goto L3c
            r4 = r3
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            int r4 = r4.length()
            if (r4 <= 0) goto L3c
            android.text.Editable r4 = r7.output
            int r4 = r4.length()
            android.text.Editable r5 = r7.output
            androidx.compose.ui.text.AnnotationSpan r6 = new androidx.compose.ui.text.AnnotationSpan
            r6.<init>(r2, r3)
            r2 = 17
            r5.setSpan(r6, r4, r4, r2)
        L3c:
            int r1 = r1 + 1
            goto L5
        L3f:
            return
    }

    @Override // org.xml.sax.ContentHandler
    public void characters(char[] r2, int r3, int r4) {
            r1 = this;
            org.xml.sax.ContentHandler r0 = r1.contentHandler
            r0.characters(r2, r3, r4)
            return
    }

    @Override // org.xml.sax.ContentHandler
    public void endDocument() {
            r1 = this;
            org.xml.sax.ContentHandler r0 = r1.contentHandler
            r0.endDocument()
            return
    }

    @Override // org.xml.sax.ContentHandler
    public void endElement(java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "annotation"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto Lc
            r1.handleAnnotationEnd()
            goto L11
        Lc:
            org.xml.sax.ContentHandler r0 = r1.contentHandler
            r0.endElement(r2, r3, r4)
        L11:
            return
    }

    @Override // org.xml.sax.ContentHandler
    public void endPrefixMapping(java.lang.String r2) {
            r1 = this;
            org.xml.sax.ContentHandler r0 = r1.contentHandler
            r0.endPrefixMapping(r2)
            return
    }

    @Override // org.xml.sax.ContentHandler
    public void ignorableWhitespace(char[] r2, int r3, int r4) {
            r1 = this;
            org.xml.sax.ContentHandler r0 = r1.contentHandler
            r0.ignorableWhitespace(r2, r3, r4)
            return
    }

    @Override // org.xml.sax.ContentHandler
    public void processingInstruction(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            org.xml.sax.ContentHandler r0 = r1.contentHandler
            r0.processingInstruction(r2, r3)
            return
    }

    @Override // org.xml.sax.ContentHandler
    public void setDocumentLocator(org.xml.sax.Locator r2) {
            r1 = this;
            org.xml.sax.ContentHandler r0 = r1.contentHandler
            r0.setDocumentLocator(r2)
            return
    }

    @Override // org.xml.sax.ContentHandler
    public void skippedEntity(java.lang.String r2) {
            r1 = this;
            org.xml.sax.ContentHandler r0 = r1.contentHandler
            r0.skippedEntity(r2)
            return
    }

    @Override // org.xml.sax.ContentHandler
    public void startDocument() {
            r1 = this;
            org.xml.sax.ContentHandler r0 = r1.contentHandler
            r0.startDocument()
            return
    }

    @Override // org.xml.sax.ContentHandler
    public void startElement(java.lang.String r2, java.lang.String r3, java.lang.String r4, org.xml.sax.Attributes r5) {
            r1 = this;
            java.lang.String r0 = "annotation"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto Le
            if (r5 == 0) goto L13
            r1.handleAnnotationStart(r5)
            goto L13
        Le:
            org.xml.sax.ContentHandler r0 = r1.contentHandler
            r0.startElement(r2, r3, r4, r5)
        L13:
            return
    }

    @Override // org.xml.sax.ContentHandler
    public void startPrefixMapping(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            org.xml.sax.ContentHandler r0 = r1.contentHandler
            r0.startPrefixMapping(r2, r3)
            return
    }
}
