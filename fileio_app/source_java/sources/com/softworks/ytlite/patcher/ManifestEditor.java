package com.softworks.ytlite.patcher;
/* compiled from: ManifestEditor.kt */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003:;<B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0002J\u0016\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u001aH\u0002J\u0018\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0002J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001d\u001a\u00020\u0018J\u0010\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0004H\u0002J)\u0010 \u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\r2\u0012\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\"\"\u00020\rH\u0002¢\u0006\u0002\u0010#J'\u0010$\u001a\u0004\u0018\u00010\r2\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\"2\u0006\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010&J\u000e\u0010'\u001a\u00020(2\u0006\u0010\u001d\u001a\u00020\u0018J\u0018\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0004H\u0002J\u001d\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\"2\u0006\u0010+\u001a\u00020,H\u0002¢\u0006\u0002\u0010/J\u0010\u00100\u001a\u00020\u00042\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u00101\u001a\u00020\u00042\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u00102\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\rH\u0002J\u0010\u00103\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0004H\u0002J'\u00104\u001a\u0004\u0018\u00010\r2\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\"2\u0006\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010&J:\u00105\u001a\u00020\u00182\u0006\u00106\u001a\u00020\u00142\u0014\b\u0002\u00107\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r082\u0014\b\u0002\u00109\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000408R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/softworks/ytlite/patcher/ManifestEditor;", "", "()V", "RES_STRING_POOL_TYPE", "", "RES_XML_CDATA_TYPE", "RES_XML_END_ELEMENT_TYPE", "RES_XML_END_NAMESPACE_TYPE", "RES_XML_RESOURCE_MAP_TYPE", "RES_XML_START_ELEMENT_TYPE", "RES_XML_START_NAMESPACE_TYPE", "RES_XML_TYPE", "TAG", "", "TYPE_FIRST_INT", "TYPE_INT_BOOLEAN", "TYPE_INT_HEX", "TYPE_REFERENCE", "TYPE_STRING", "actionNode", "Lcom/softworks/ytlite/patcher/ManifestEditor$Node;", "androidNs", "name", "buildStringPool", "", "strings", "", "categoryNode", "edit", "data", "intLE", "v", "intentFilter", "actions", "", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;", "nsStr", "idx", "([Ljava/lang/String;I)Ljava/lang/String;", "parse", "Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;", "parseResourceMap", "", "buf", "Ljava/nio/ByteBuffer;", "fileSize", "parseStringPool", "(Ljava/nio/ByteBuffer;)[Ljava/lang/String;", "readU16Len", "readU8Len", "resourceId", "shortLE", "str", "write", "root", "namespaces", "", "originalIds", "Attr", "Node", "Parsed", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes4.dex */
public final class ManifestEditor {
    public static final com.softworks.ytlite.patcher.ManifestEditor INSTANCE = null;
    private static final int RES_STRING_POOL_TYPE = 1;
    private static final int RES_XML_CDATA_TYPE = 260;
    private static final int RES_XML_END_ELEMENT_TYPE = 259;
    private static final int RES_XML_END_NAMESPACE_TYPE = 257;
    private static final int RES_XML_RESOURCE_MAP_TYPE = 384;
    private static final int RES_XML_START_ELEMENT_TYPE = 258;
    private static final int RES_XML_START_NAMESPACE_TYPE = 256;
    private static final int RES_XML_TYPE = 3;
    private static final java.lang.String TAG = null;
    private static final int TYPE_FIRST_INT = 16;
    private static final int TYPE_INT_BOOLEAN = 18;
    private static final int TYPE_INT_HEX = 17;
    private static final int TYPE_REFERENCE = 1;
    private static final int TYPE_STRING = 3;

    /* compiled from: ManifestEditor.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\tJ\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00032\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;", "", "ns", "", "name", "resourceId", "", "type", "value", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V", "getName", "()Ljava/lang/String;", "getNs", "getResourceId", "()I", "getType", "getValue", "()Ljava/lang/Object;", "setValue", "(Ljava/lang/Object;)V", "isName", "", "n", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app/apk_extracted/classes4.dex */
    public static final class Attr {
        private final java.lang.String name;
        private final java.lang.String ns;
        private final int resourceId;
        private final int type;
        private java.lang.Object value;

        public Attr(java.lang.String r3, java.lang.String r4, int r5, int r6, java.lang.Object r7) {
                r2 = this;
                r0 = 4
                byte[] r0 = new byte[r0]
                r0 = {x0022: FILL_ARRAY_DATA  , data: [-73, -107, 74, -63} // fill-array
                r1 = 8
                byte[] r1 = new byte[r1]
                r1 = {x0028: FILL_ARRAY_DATA  , data: [-39, -12, 39, -92, -51, -97, -120, -49} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                r2.<init>()
                r2.ns = r3
                r2.name = r4
                r2.resourceId = r5
                r2.type = r6
                r2.value = r7
                return
        }

        public static /* synthetic */ boolean isName$default(com.softworks.ytlite.patcher.ManifestEditor.Attr r0, java.lang.String r1, java.lang.String r2, int r3, java.lang.Object r4) {
                r3 = r3 & 2
                if (r3 == 0) goto L5
                r2 = 0
            L5:
                boolean r0 = r0.isName(r1, r2)
                return r0
        }

        public final java.lang.String getName() {
                r1 = this;
                java.lang.String r0 = r1.name
                return r0
        }

        public final java.lang.String getNs() {
                r1 = this;
                java.lang.String r0 = r1.ns
                return r0
        }

        public final int getResourceId() {
                r1 = this;
                int r0 = r1.resourceId
                return r0
        }

        public final int getType() {
                r1 = this;
                int r0 = r1.type
                return r0
        }

        public final java.lang.Object getValue() {
                r1 = this;
                java.lang.Object r0 = r1.value
                return r0
        }

        public final boolean isName(java.lang.String r5, java.lang.String r6) {
                r4 = this;
                r0 = 1
                byte[] r1 = new byte[r0]
                r2 = 100
                r3 = 0
                r1[r3] = r2
                r2 = 8
                byte[] r2 = new byte[r2]
                r2 = {x002c: FILL_ARRAY_DATA  , data: [10, -99, 6, 82, 58, -114, 85, 24} // fill-array
                java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
                java.lang.String r1 = r4.name
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
                if (r1 == 0) goto L29
                if (r6 == 0) goto L28
                java.lang.String r1 = r4.ns
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
                if (r1 == 0) goto L29
            L28:
                goto L2a
            L29:
                r0 = r3
            L2a:
                return r0
        }

        public final void setValue(java.lang.Object r1) {
                r0 = this;
                r0.value = r1
                return
        }
    }

    /* compiled from: ManifestEditor.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\u0006¢\u0006\u0002\u0010\tJ\u0018\u0010\u0010\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003J\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\u00032\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u0003R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/softworks/ytlite/patcher/ManifestEditor$Node;", "", "ns", "", "name", "attrs", "", "Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;", "children", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getAttrs", "()Ljava/util/List;", "getChildren", "getName", "()Ljava/lang/String;", "getNs", "addChild", "attr", "n", "child", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app/apk_extracted/classes4.dex */
    public static final class Node {
        private final java.util.List<com.softworks.ytlite.patcher.ManifestEditor.Attr> attrs;
        private final java.util.List<com.softworks.ytlite.patcher.ManifestEditor.Node> children;
        private final java.lang.String name;
        private final java.lang.String ns;

        public Node(java.lang.String r4, java.lang.String r5, java.util.List<com.softworks.ytlite.patcher.ManifestEditor.Attr> r6, java.util.List<com.softworks.ytlite.patcher.ManifestEditor.Node> r7) {
                r3 = this;
                r0 = 4
                byte[] r0 = new byte[r0]
                r0 = {x0044: FILL_ARRAY_DATA  , data: [-39, -53, 33, -100} // fill-array
                r1 = 8
                byte[] r2 = new byte[r1]
                r2 = {x004a: FILL_ARRAY_DATA  , data: [-73, -86, 76, -7, 71, -106, -4, -127} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                r0 = 5
                byte[] r0 = new byte[r0]
                r0 = {x0052: FILL_ARRAY_DATA  , data: [99, -61, -110, -65, -125} // fill-array
                byte[] r2 = new byte[r1]
                r2 = {x005a: FILL_ARRAY_DATA  , data: [2, -73, -26, -51, -16, 37, -4, -43} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                byte[] r0 = new byte[r1]
                r0 = {x0062: FILL_ARRAY_DATA  , data: [59, -121, -18, 93, -73, -54, -22, -24} // fill-array
                byte[] r1 = new byte[r1]
                r1 = {x006a: FILL_ARRAY_DATA  , data: [88, -17, -121, 49, -45, -72, -113, -122} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                r3.<init>()
                r3.ns = r4
                r3.name = r5
                r3.attrs = r6
                r3.children = r7
                return
        }

        public /* synthetic */ Node(java.lang.String r1, java.lang.String r2, java.util.List r3, java.util.List r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
                r0 = this;
                r6 = r5 & 4
                if (r6 == 0) goto Lb
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                java.util.List r3 = (java.util.List) r3
            Lb:
                r5 = r5 & 8
                if (r5 == 0) goto L16
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.util.List r4 = (java.util.List) r4
            L16:
                r0.<init>(r1, r2, r3, r4)
                return
        }

        public static /* synthetic */ com.softworks.ytlite.patcher.ManifestEditor.Attr attr$default(com.softworks.ytlite.patcher.ManifestEditor.Node r0, java.lang.String r1, java.lang.String r2, int r3, java.lang.Object r4) {
                r3 = r3 & 2
                if (r3 == 0) goto L5
                r2 = 0
            L5:
                com.softworks.ytlite.patcher.ManifestEditor$Attr r0 = r0.attr(r1, r2)
                return r0
        }

        public final com.softworks.ytlite.patcher.ManifestEditor.Node addChild(java.lang.String r9, java.lang.String r10) {
                r8 = this;
                r0 = 4
                byte[] r0 = new byte[r0]
                r0 = {x0028: FILL_ARRAY_DATA  , data: [-71, 35, 65, 49} // fill-array
                r1 = 8
                byte[] r1 = new byte[r1]
                r1 = {x002e: FILL_ARRAY_DATA  , data: [-41, 66, 44, 84, -98, -10, 58, 113} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                com.softworks.ytlite.patcher.ManifestEditor$Node r0 = new com.softworks.ytlite.patcher.ManifestEditor$Node
                r4 = 0
                r5 = 0
                r6 = 12
                r7 = 0
                r1 = r0
                r2 = r9
                r3 = r10
                r1.<init>(r2, r3, r4, r5, r6, r7)
                java.util.List<com.softworks.ytlite.patcher.ManifestEditor$Node> r1 = r8.children
                r1.add(r0)
                return r0
        }

        public final com.softworks.ytlite.patcher.ManifestEditor.Attr attr(java.lang.String r7, java.lang.String r8) {
                r6 = this;
                r0 = 1
                byte[] r0 = new byte[r0]
                r1 = 0
                r2 = 93
                r0[r1] = r2
                r1 = 8
                byte[] r1 = new byte[r1]
                r1 = {x0038: FILL_ARRAY_DATA  , data: [51, -40, 106, 3, -117, -8, -96, -63} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                java.util.List<com.softworks.ytlite.patcher.ManifestEditor$Attr> r0 = r6.attrs
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                r1 = 0
                java.util.Iterator r2 = r0.iterator()
            L1f:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L34
                java.lang.Object r3 = r2.next()
                r4 = r3
                com.softworks.ytlite.patcher.ManifestEditor$Attr r4 = (com.softworks.ytlite.patcher.ManifestEditor.Attr) r4
                r5 = 0
                boolean r4 = r4.isName(r7, r8)
                if (r4 == 0) goto L1f
                goto L35
            L34:
                r3 = 0
            L35:
                com.softworks.ytlite.patcher.ManifestEditor$Attr r3 = (com.softworks.ytlite.patcher.ManifestEditor.Attr) r3
                return r3
        }

        public final com.softworks.ytlite.patcher.ManifestEditor.Node child(java.lang.String r8) {
                r7 = this;
                r0 = 1
                byte[] r0 = new byte[r0]
                r1 = 0
                r2 = 81
                r0[r1] = r2
                r1 = 8
                byte[] r1 = new byte[r1]
                r1 = {x003a: FILL_ARRAY_DATA  , data: [63, -118, -6, -35, -37, -29, 114, -78} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                java.util.List<com.softworks.ytlite.patcher.ManifestEditor$Node> r0 = r7.children
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                r1 = 0
                java.util.Iterator r2 = r0.iterator()
            L1f:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L36
                java.lang.Object r3 = r2.next()
                r4 = r3
                com.softworks.ytlite.patcher.ManifestEditor$Node r4 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r4
                r5 = 0
                java.lang.String r6 = r4.name
                boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r8)
                if (r4 == 0) goto L1f
                goto L37
            L36:
                r3 = 0
            L37:
                com.softworks.ytlite.patcher.ManifestEditor$Node r3 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r3
                return r3
        }

        public final java.util.List<com.softworks.ytlite.patcher.ManifestEditor.Attr> getAttrs() {
                r1 = this;
                java.util.List<com.softworks.ytlite.patcher.ManifestEditor$Attr> r0 = r1.attrs
                return r0
        }

        public final java.util.List<com.softworks.ytlite.patcher.ManifestEditor.Node> getChildren() {
                r1 = this;
                java.util.List<com.softworks.ytlite.patcher.ManifestEditor$Node> r0 = r1.children
                return r0
        }

        public final java.lang.String getName() {
                r1 = this;
                java.lang.String r0 = r1.name
                return r0
        }

        public final java.lang.String getNs() {
                r1 = this;
                java.lang.String r0 = r1.ns
                return r0
        }
    }

    /* compiled from: ManifestEditor.kt */
    @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R-\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR-\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b`\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;", "", "()V", "namespaces", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "getNamespaces", "()Ljava/util/LinkedHashMap;", "resIdsByName", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getResIdsByName", "()Ljava/util/HashMap;", "root", "Lcom/softworks/ytlite/patcher/ManifestEditor$Node;", "getRoot", "()Lcom/softworks/ytlite/patcher/ManifestEditor$Node;", "setRoot", "(Lcom/softworks/ytlite/patcher/ManifestEditor$Node;)V", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app/apk_extracted/classes4.dex */
    public static final class Parsed {
        private final java.util.LinkedHashMap<java.lang.String, java.lang.String> namespaces;
        private final java.util.HashMap<java.lang.String, java.lang.Integer> resIdsByName;
        private com.softworks.ytlite.patcher.ManifestEditor.Node root;

        public Parsed() {
                r1 = this;
                r1.<init>()
                java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
                r0.<init>()
                r1.namespaces = r0
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                r1.resIdsByName = r0
                return
        }

        public final java.util.LinkedHashMap<java.lang.String, java.lang.String> getNamespaces() {
                r1 = this;
                java.util.LinkedHashMap<java.lang.String, java.lang.String> r0 = r1.namespaces
                return r0
        }

        public final java.util.HashMap<java.lang.String, java.lang.Integer> getResIdsByName() {
                r1 = this;
                java.util.HashMap<java.lang.String, java.lang.Integer> r0 = r1.resIdsByName
                return r0
        }

        public final com.softworks.ytlite.patcher.ManifestEditor.Node getRoot() {
                r1 = this;
                com.softworks.ytlite.patcher.ManifestEditor$Node r0 = r1.root
                return r0
        }

        public final void setRoot(com.softworks.ytlite.patcher.ManifestEditor.Node r1) {
                r0 = this;
                r0.root = r1
                return
        }
    }

    static {
            r0 = 9
            byte[] r0 = new byte[r0]
            r0 = {x001c: FILL_ARRAY_DATA  , data: [-6, 37, 7, 86, -67, -19, 24, 51, -47} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0026: FILL_ARRAY_DATA  , data: [-93, 81, 87, 55, -55, -114, 112, 86} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.patcher.ManifestEditor.TAG = r0
            com.softworks.ytlite.patcher.ManifestEditor r0 = new com.softworks.ytlite.patcher.ManifestEditor
            r0.<init>()
            com.softworks.ytlite.patcher.ManifestEditor.INSTANCE = r0
            return
    }

    private ManifestEditor() {
            r0 = this;
            r0.<init>()
            return
    }

    private final com.softworks.ytlite.patcher.ManifestEditor.Node actionNode(java.lang.String r11, java.lang.String r12) {
            r10 = this;
            com.softworks.ytlite.patcher.ManifestEditor$Node r7 = new com.softworks.ytlite.patcher.ManifestEditor$Node
            r1 = 0
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x0050: FILL_ARRAY_DATA  , data: [58, 40, -122, -93, 26, -11} // fill-array
            r8 = 8
            byte[] r2 = new byte[r8]
            r2 = {x0058: FILL_ARRAY_DATA  , data: [91, 75, -14, -54, 117, -101, -27, 110} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            r3 = 0
            r4 = 0
            r5 = 12
            r6 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            java.util.List r1 = r0.getAttrs()
            com.softworks.ytlite.patcher.ManifestEditor$Attr r9 = new com.softworks.ytlite.patcher.ManifestEditor$Attr
            r2 = 4
            byte[] r3 = new byte[r2]
            r3 = {x0060: FILL_ARRAY_DATA  , data: [15, -48, 47, -53} // fill-array
            byte[] r4 = new byte[r8]
            r4 = {x0066: FILL_ARRAY_DATA  , data: [97, -79, 66, -82, -8, -26, 73, 50} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            byte[] r2 = new byte[r2]
            r2 = {x006e: FILL_ARRAY_DATA  , data: [-46, -33, 57, 106} // fill-array
            byte[] r3 = new byte[r8]
            r3 = {x0074: FILL_ARRAY_DATA  , data: [-68, -66, 84, 15, -8, -35, 26, 58} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            int r5 = r10.resourceId(r2)
            r6 = 3
            r2 = r9
            r3 = r11
            r7 = r12
            r2.<init>(r3, r4, r5, r6, r7)
            r1.add(r9)
            return r0
    }

    private final byte[] buildStringPool(java.util.List<java.lang.String> r17) {
            r16 = this;
            java.nio.charset.Charset r0 = kotlin.text.Charsets.UTF_8
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream
            r1.<init>()
            int r2 = r17.size()
            int[] r2 = new int[r2]
            r3 = 0
            r4 = 0
            int r5 = r17.size()
        L13:
            r6 = 8
            r7 = 0
            if (r4 >= r5) goto L80
            r2[r4] = r3
            r8 = r17
            java.lang.Object r9 = r8.get(r4)
            java.lang.String r9 = (java.lang.String) r9
            byte[] r10 = r9.getBytes(r0)
            r11 = 13
            byte[] r11 = new byte[r11]
            r11 = {x00fa: FILL_ARRAY_DATA  , data: [-95, -43, -3, -108, 23, -94, 71, -103, -18, -98, -89, -8, 71} // fill-array
            byte[] r6 = new byte[r6]
            r6 = {x0106: FILL_ARRAY_DATA  , data: [-58, -80, -119, -42, 110, -42, 34, -22} // fill-array
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r11, r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r6)
            r6 = r10
            int r10 = r9.length()
            int r11 = r6.length
            r12 = 127(0x7f, float:1.78E-43)
            if (r10 <= r12) goto L52
            int r13 = r10 >>> 8
            r13 = r13 | 128(0x80, float:1.8E-43)
            r13 = r13 & 255(0xff, float:3.57E-43)
            r1.write(r13)
            r13 = r10 & 255(0xff, float:3.57E-43)
            r1.write(r13)
            goto L55
        L52:
            r1.write(r10)
        L55:
            if (r11 <= r12) goto L66
            int r13 = r11 >>> 8
            r13 = r13 | 128(0x80, float:1.8E-43)
            r13 = r13 & 255(0xff, float:3.57E-43)
            r1.write(r13)
            r13 = r11 & 255(0xff, float:3.57E-43)
            r1.write(r13)
            goto L69
        L66:
            r1.write(r11)
        L69:
            r1.write(r6)
            r1.write(r7)
            int r13 = r11 + 3
            r14 = 1
            if (r10 <= r12) goto L76
            r15 = r14
            goto L77
        L76:
            r15 = r7
        L77:
            int r13 = r13 + r15
            if (r11 <= r12) goto L7b
            r7 = r14
        L7b:
            int r13 = r13 + r7
            int r3 = r3 + r13
            int r4 = r4 + 1
            goto L13
        L80:
            r8 = r17
            byte[] r4 = r1.toByteArray()
            int r5 = r4.length
            int r5 = r5 % 4
            int r5 = 4 - r5
            int r5 = r5 % 4
            int r9 = r17.size()
            int r9 = r9 * 4
            int r9 = r9 + 28
            int r10 = r4.length
            int r9 = r9 + r10
            int r9 = r9 + r5
            java.nio.ByteBuffer r10 = java.nio.ByteBuffer.allocate(r9)
            java.nio.ByteOrder r11 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r10 = r10.order(r11)
            r11 = 1835009(0x1c0001, float:2.571395E-39)
            r10.putInt(r11)
            r10.putInt(r9)
            int r11 = r17.size()
            r10.putInt(r11)
            r10.putInt(r7)
            r11 = 256(0x100, float:3.59E-43)
            r10.putInt(r11)
            int r11 = r17.size()
            int r11 = r11 * 4
            int r11 = r11 + 28
            r10.putInt(r11)
            r10.putInt(r7)
            int r11 = r2.length
            r12 = r7
        Lca:
            if (r12 >= r11) goto Ld4
            r13 = r2[r12]
            r10.putInt(r13)
            int r12 = r12 + 1
            goto Lca
        Ld4:
            r10.put(r4)
            r11 = r7
        Ld8:
            if (r11 >= r5) goto Le2
            r12 = r11
            r13 = 0
            r10.put(r7)
            int r11 = r11 + 1
            goto Ld8
        Le2:
            byte[] r7 = r10.array()
            r11 = 10
            byte[] r11 = new byte[r11]
            r11 = {x010e: FILL_ARRAY_DATA  , data: [-4, -83, 118, -114, 13, -93, 21, -94, -77, -10} // fill-array
            byte[] r6 = new byte[r6]
            r6 = {x0118: FILL_ARRAY_DATA  , data: [-99, -33, 4, -17, 116, -117, 59, -116} // fill-array
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r11, r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r6)
            return r7
    }

    private final com.softworks.ytlite.patcher.ManifestEditor.Node categoryNode(java.lang.String r11, java.lang.String r12) {
            r10 = this;
            com.softworks.ytlite.patcher.ManifestEditor$Node r7 = new com.softworks.ytlite.patcher.ManifestEditor$Node
            r1 = 0
            r8 = 8
            byte[] r0 = new byte[r8]
            r0 = {x004e: FILL_ARRAY_DATA  , data: [23, 77, -7, -88, -48, 17, 46, -110} // fill-array
            byte[] r2 = new byte[r8]
            r2 = {x0056: FILL_ARRAY_DATA  , data: [116, 44, -115, -51, -73, 126, 92, -21} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            r3 = 0
            r4 = 0
            r5 = 12
            r6 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            java.util.List r1 = r0.getAttrs()
            com.softworks.ytlite.patcher.ManifestEditor$Attr r9 = new com.softworks.ytlite.patcher.ManifestEditor$Attr
            r2 = 4
            byte[] r3 = new byte[r2]
            r3 = {x005e: FILL_ARRAY_DATA  , data: [29, 0, -87, -98} // fill-array
            byte[] r4 = new byte[r8]
            r4 = {x0064: FILL_ARRAY_DATA  , data: [115, 97, -60, -5, -88, 70, -104, 109} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            byte[] r2 = new byte[r2]
            r2 = {x006c: FILL_ARRAY_DATA  , data: [-114, -86, 45, -24} // fill-array
            byte[] r3 = new byte[r8]
            r3 = {x0072: FILL_ARRAY_DATA  , data: [-32, -53, 64, -115, 111, 6, -28, 99} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            int r5 = r10.resourceId(r2)
            r6 = 3
            r2 = r9
            r3 = r11
            r7 = r12
            r2.<init>(r3, r4, r5, r6, r7)
            r1.add(r9)
            return r0
    }

    private final byte[] intLE(int r4) {
            r3 = this;
            r0 = 4
            byte[] r0 = new byte[r0]
            r1 = r4 & 255(0xff, float:3.57E-43)
            byte r1 = (byte) r1
            r2 = 0
            r0[r2] = r1
            int r1 = r4 >>> 8
            r1 = r1 & 255(0xff, float:3.57E-43)
            byte r1 = (byte) r1
            r2 = 1
            r0[r2] = r1
            int r1 = r4 >>> 16
            r1 = r1 & 255(0xff, float:3.57E-43)
            byte r1 = (byte) r1
            r2 = 2
            r0[r2] = r1
            int r1 = r4 >>> 24
            r1 = r1 & 255(0xff, float:3.57E-43)
            byte r1 = (byte) r1
            r2 = 3
            r0[r2] = r1
            return r0
    }

    private final com.softworks.ytlite.patcher.ManifestEditor.Node intentFilter(java.lang.String r9, java.lang.String... r10) {
            r8 = this;
            com.softworks.ytlite.patcher.ManifestEditor$Node r7 = new com.softworks.ytlite.patcher.ManifestEditor$Node
            r1 = 0
            r0 = 13
            byte[] r0 = new byte[r0]
            r0 = {x0034: FILL_ARRAY_DATA  , data: [-36, 7, 85, 36, 85, 3, -105, 5, -36, 5, 85, 36, 73} // fill-array
            r2 = 8
            byte[] r2 = new byte[r2]
            r2 = {x0040: FILL_ARRAY_DATA  , data: [-75, 105, 33, 65, 59, 119, -70, 99} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            r3 = 0
            r4 = 0
            r5 = 12
            r6 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            int r1 = r10.length
            r2 = 0
        L20:
            if (r2 >= r1) goto L32
            r3 = r10[r2]
            java.util.List r4 = r0.getChildren()
            com.softworks.ytlite.patcher.ManifestEditor$Node r5 = r8.actionNode(r9, r3)
            r4.add(r5)
            int r2 = r2 + 1
            goto L20
        L32:
            return r0
    }

    private final java.lang.String nsStr(java.lang.String[] r2, int r3) {
            r1 = this;
            if (r3 < 0) goto L8
            int r0 = r2.length
            if (r3 >= r0) goto L8
            r0 = r2[r3]
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    private final int[] parseResourceMap(java.nio.ByteBuffer r8, int r9) {
            r7 = this;
            int r0 = r8.position()
            r1 = 0
            if (r0 < r9) goto La
            int[] r0 = new int[r1]
            return r0
        La:
            int r0 = r8.getInt()
            r2 = 65535(0xffff, float:9.1834E-41)
            r2 = r2 & r0
            r3 = 384(0x180, float:5.38E-43)
            if (r2 == r3) goto L22
            int r3 = r8.position()
            int r3 = r3 + (-4)
            r8.position(r3)
            int[] r1 = new int[r1]
            return r1
        L22:
            int r1 = r8.getInt()
            int r3 = r1 / 4
            int r3 = r3 + (-2)
            int[] r4 = new int[r3]
            r5 = 0
        L2d:
            if (r5 >= r3) goto L38
            int r6 = r8.getInt()
            r4[r5] = r6
            int r5 = r5 + 1
            goto L2d
        L38:
            return r4
    }

    private final java.lang.String[] parseStringPool(java.nio.ByteBuffer r19) {
            r18 = this;
            r0 = r19
            int r1 = r19.position()
            int r2 = r19.getInt()
            int r2 = r2 >>> 16
            r3 = 65535(0xffff, float:9.1834E-41)
            r2 = r2 & r3
            int r3 = r19.getInt()
            int r4 = r19.getInt()
            r19.getInt()
            int r5 = r19.getInt()
            r6 = r5 & 256(0x100, float:3.59E-43)
            r7 = 0
            if (r6 == 0) goto L26
            r6 = 1
            goto L27
        L26:
            r6 = r7
        L27:
            int r8 = r19.getInt()
            r19.getInt()
            int[] r9 = new int[r4]
        L30:
            if (r7 >= r4) goto L3b
            int r10 = r19.getInt()
            r9[r7] = r10
            int r7 = r7 + 1
            goto L30
        L3b:
            r7 = r9
            int r9 = r1 + r8
            java.lang.String[] r10 = new java.lang.String[r4]
            r11 = 0
            int r12 = r7.length
        L42:
            if (r11 >= r12) goto L86
            r13 = r7[r11]
            int r13 = r13 + r9
            r0.position(r13)
            if (r6 == 0) goto L67
            int r13 = r18.readU8Len(r19)
            int r14 = r18.readU8Len(r19)
            byte[] r15 = new byte[r14]
            r0.get(r15)
            r16 = r2
            java.lang.String r2 = new java.lang.String
            r17 = r4
            java.nio.charset.Charset r4 = kotlin.text.Charsets.UTF_8
            r2.<init>(r15, r4)
            r10[r11] = r2
            goto L7f
        L67:
            r16 = r2
            r17 = r4
            int r2 = r18.readU16Len(r19)
            int r4 = r2 * 2
            byte[] r4 = new byte[r4]
            r0.get(r4)
            java.lang.String r13 = new java.lang.String
            java.nio.charset.Charset r14 = kotlin.text.Charsets.UTF_16LE
            r13.<init>(r4, r14)
            r10[r11] = r13
        L7f:
            int r11 = r11 + 1
            r2 = r16
            r4 = r17
            goto L42
        L86:
            r16 = r2
            int r2 = r1 + r3
            r0.position(r2)
            return r10
    }

    private final int readU16Len(java.nio.ByteBuffer r5) {
            r4 = this;
            short r0 = r5.getShort()
            r1 = 65535(0xffff, float:9.1834E-41)
            r0 = r0 & r1
            r2 = 32768(0x8000, float:4.5918E-41)
            r2 = r2 & r0
            if (r2 == 0) goto L19
            short r2 = r5.getShort()
            r1 = r1 & r2
            r2 = r0 & 32767(0x7fff, float:4.5916E-41)
            int r3 = r1 << 15
            r2 = r2 | r3
            return r2
        L19:
            return r0
    }

    private final int readU8Len(java.nio.ByteBuffer r4) {
            r3 = this;
            byte r0 = r4.get()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L16
            r1 = r0 & 127(0x7f, float:1.78E-43)
            int r1 = r1 << 8
            byte r2 = r4.get()
            r2 = r2 & 255(0xff, float:3.57E-43)
            r0 = r1 | r2
        L16:
            return r0
    }

    private final int resourceId(java.lang.String r3) {
            r2 = this;
            int r0 = r3.hashCode()
            r1 = 8
            switch(r0) {
                case -2114006643: goto L91;
                case -1926036653: goto L77;
                case 3373707: goto L5d;
                case 111972721: goto L43;
                case 495144524: goto L27;
                case 546226166: goto Lb;
                default: goto L9;
            }
        L9:
            goto Lad
        Lb:
            r0 = 10
            byte[] r0 = new byte[r0]
            r0 = {x00ca: FILL_ARRAY_DATA  , data: [-20, -118, 74, -80, 24, -97, 22, -61, -28, -114} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x00d4: FILL_ARRAY_DATA  , data: [-128, -21, 63, -34, 123, -9, 91, -84} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L22
            goto L9
        L22:
            r0 = 16842781(0x101001d, float:2.369364E-38)
            goto Lae
        L27:
            r0 = 21
            byte[] r0 = new byte[r0]
            r0 = {x00dc: FILL_ARRAY_DATA  , data: [-55, -52, 55, -80, 74, 3, 52, 68, -63, -57, 22, -80, 95, 7, 50, 82, -54, -9, 60, -91, 72} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x00ec: FILL_ARRAY_DATA  , data: [-81, -93, 69, -43, 45, 113, 91, 49} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L3e
            goto L9
        L3e:
            r0 = 16844185(0x1010599, float:2.3697574E-38)
            goto Lae
        L43:
            r0 = 5
            byte[] r0 = new byte[r0]
            r0 = {x00f4: FILL_ARRAY_DATA  , data: [40, 99, -90, 47, 22} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x00fc: FILL_ARRAY_DATA  , data: [94, 2, -54, 90, 115, 8, 98, -7} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L59
            goto L9
        L59:
            r0 = 16842788(0x1010024, float:2.369366E-38)
            goto Lae
        L5d:
            r0 = 4
            byte[] r0 = new byte[r0]
            r0 = {x0104: FILL_ARRAY_DATA  , data: [-80, 2, -121, 54} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x010a: FILL_ARRAY_DATA  , data: [-34, 99, -22, 83, 101, -14, -11, 82} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L73
            goto L9
        L73:
            r0 = 16842755(0x1010003, float:2.3693566E-38)
            goto Lae
        L77:
            byte[] r0 = new byte[r1]
            r0 = {x0112: FILL_ARRAY_DATA  , data: [-62, 121, -72, 76, -115, -18, -114, 77} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x011a: FILL_ARRAY_DATA  , data: [-89, 1, -56, 35, -1, -102, -21, 41} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L8d
            goto L9
        L8d:
            r0 = 16842768(0x1010010, float:2.3693603E-38)
            goto Lae
        L91:
            r0 = 12
            byte[] r0 = new byte[r0]
            r0 = {x0122: FILL_ARRAY_DATA  , data: [119, -42, -32, 13, 107, 18, 89, 90, 80, -61, -4, 22} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x012c: FILL_ARRAY_DATA  , data: [4, -94, -113, 125, 60, 123, 45, 50} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto La9
            goto L9
        La9:
            r0 = 16843626(0x101036a, float:2.3696007E-38)
            goto Lae
        Lad:
            r0 = -1
        Lae:
            return r0
    }

    private final byte[] shortLE(int r4) {
            r3 = this;
            r0 = 2
            byte[] r0 = new byte[r0]
            r1 = r4 & 255(0xff, float:3.57E-43)
            byte r1 = (byte) r1
            r2 = 0
            r0[r2] = r1
            int r1 = r4 >>> 8
            r1 = r1 & 255(0xff, float:3.57E-43)
            byte r1 = (byte) r1
            r2 = 1
            r0[r2] = r1
            return r0
    }

    private final java.lang.String str(java.lang.String[] r2, int r3) {
            r1 = this;
            if (r3 < 0) goto L8
            int r0 = r2.length
            if (r3 >= r0) goto L8
            r0 = r2[r3]
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public static /* synthetic */ byte[] write$default(com.softworks.ytlite.patcher.ManifestEditor r0, com.softworks.ytlite.patcher.ManifestEditor.Node r1, java.util.Map r2, java.util.Map r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto L8
            java.util.Map r2 = kotlin.collections.MapsKt.emptyMap()
        L8:
            r4 = r4 & 4
            if (r4 == 0) goto L10
            java.util.Map r3 = kotlin.collections.MapsKt.emptyMap()
        L10:
            byte[] r0 = r0.write(r1, r2, r3)
            return r0
    }

    private static final void write$walk(java.util.LinkedHashSet<java.lang.String> r6, com.softworks.ytlite.patcher.ManifestEditor.Node r7) {
            java.lang.String r0 = r7.getName()
            r6.add(r0)
            java.lang.String r0 = r7.getNs()
            if (r0 == 0) goto L11
            r1 = 0
            r6.add(r0)
        L11:
            java.util.List r0 = r7.getAttrs()
            java.util.Iterator r0 = r0.iterator()
        L19:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L4b
            java.lang.Object r1 = r0.next()
            com.softworks.ytlite.patcher.ManifestEditor$Attr r1 = (com.softworks.ytlite.patcher.ManifestEditor.Attr) r1
            java.lang.String r2 = r1.getName()
            r3 = 0
            r6.add(r2)
            java.lang.String r2 = r1.getNs()
            if (r2 == 0) goto L37
            r3 = 0
            r6.add(r2)
        L37:
            java.lang.Object r2 = r1.getValue()
            boolean r3 = r2 instanceof java.lang.String
            if (r3 == 0) goto L42
            java.lang.String r2 = (java.lang.String) r2
            goto L43
        L42:
            r2 = 0
        L43:
            if (r2 == 0) goto L4a
            r3 = 0
            r6.add(r2)
            goto L19
        L4a:
            goto L19
        L4b:
            java.util.List r0 = r7.getChildren()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r1 = 0
            java.util.Iterator r2 = r0.iterator()
        L56:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L69
            java.lang.Object r3 = r2.next()
            r4 = r3
            com.softworks.ytlite.patcher.ManifestEditor$Node r4 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r4
            r5 = 0
            write$walk(r6, r4)
            goto L56
        L69:
            return
    }

    private static final void write$writeNode(java.util.Map<java.lang.String, java.lang.Integer> r11, com.softworks.ytlite.patcher.ManifestEditor.Node r12, java.io.ByteArrayOutputStream r13) {
            com.softworks.ytlite.patcher.ManifestEditor r0 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            r1 = 1048834(0x100102, float:1.46973E-39)
            byte[] r0 = r0.intLE(r1)
            r13.write(r0)
            com.softworks.ytlite.patcher.ManifestEditor r0 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            java.util.List r1 = r12.getAttrs()
            int r1 = r1.size()
            int r1 = r1 * 20
            int r1 = r1 + 36
            byte[] r0 = r0.intLE(r1)
            r13.write(r0)
            com.softworks.ytlite.patcher.ManifestEditor r0 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            r1 = 1
            byte[] r0 = r0.intLE(r1)
            r13.write(r0)
            com.softworks.ytlite.patcher.ManifestEditor r0 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            r2 = -1
            byte[] r0 = r0.intLE(r2)
            r13.write(r0)
            com.softworks.ytlite.patcher.ManifestEditor r0 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            java.lang.String r3 = r12.getNs()
            if (r3 == 0) goto L4c
        L3e:
            r4 = 0
            java.lang.Object r5 = r11.get(r3)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L4c
            int r3 = r5.intValue()
            goto L4d
        L4c:
            r3 = r2
        L4d:
            byte[] r0 = r0.intLE(r3)
            r13.write(r0)
            com.softworks.ytlite.patcher.ManifestEditor r0 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            java.lang.String r3 = r12.getName()
            java.lang.Object r3 = r11.get(r3)
            java.lang.Integer r3 = (java.lang.Integer) r3
            r4 = 0
            if (r3 == 0) goto L68
            int r3 = r3.intValue()
            goto L69
        L68:
            r3 = r4
        L69:
            byte[] r0 = r0.intLE(r3)
            r13.write(r0)
            com.softworks.ytlite.patcher.ManifestEditor r0 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            r3 = 1310740(0x140014, float:1.836738E-39)
            byte[] r0 = r0.intLE(r3)
            r13.write(r0)
            com.softworks.ytlite.patcher.ManifestEditor r0 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            java.util.List r3 = r12.getAttrs()
            int r3 = r3.size()
            byte[] r0 = r0.shortLE(r3)
            r13.write(r0)
            com.softworks.ytlite.patcher.ManifestEditor r0 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            byte[] r0 = r0.shortLE(r4)
            r13.write(r0)
            com.softworks.ytlite.patcher.ManifestEditor r0 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            byte[] r0 = r0.shortLE(r4)
            r13.write(r0)
            com.softworks.ytlite.patcher.ManifestEditor r0 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            byte[] r0 = r0.shortLE(r4)
            r13.write(r0)
            java.util.List r0 = r12.getAttrs()
            java.util.Iterator r0 = r0.iterator()
        Lb0:
            boolean r3 = r0.hasNext()
            r5 = 24
            if (r3 == 0) goto L19f
            java.lang.Object r3 = r0.next()
            com.softworks.ytlite.patcher.ManifestEditor$Attr r3 = (com.softworks.ytlite.patcher.ManifestEditor.Attr) r3
            com.softworks.ytlite.patcher.ManifestEditor r6 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            java.lang.String r7 = r3.getNs()
            if (r7 == 0) goto Ld5
        Lc7:
            r8 = 0
            java.lang.Object r9 = r11.get(r7)
            java.lang.Integer r9 = (java.lang.Integer) r9
            if (r9 == 0) goto Ld5
            int r7 = r9.intValue()
            goto Ld6
        Ld5:
            r7 = r2
        Ld6:
            byte[] r6 = r6.intLE(r7)
            r13.write(r6)
            com.softworks.ytlite.patcher.ManifestEditor r6 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            java.lang.String r7 = r3.getName()
            java.lang.Object r7 = r11.get(r7)
            java.lang.Integer r7 = (java.lang.Integer) r7
            if (r7 == 0) goto Lf0
            int r7 = r7.intValue()
            goto Lf1
        Lf0:
            r7 = r4
        Lf1:
            byte[] r6 = r6.intLE(r7)
            r13.write(r6)
            int r6 = r3.getType()
            r7 = 3
            r8 = 50
            r9 = 8
            if (r6 != r7) goto L127
            java.lang.Object r6 = r3.getValue()
            byte[] r7 = new byte[r8]
            r7 = {x0226: FILL_ARRAY_DATA  , data: [-97, 73, 37, 95, 58, -12, 29, -26, -97, 83, 61, 19, 120, -14, 92, -21, -112, 79, 61, 19, 110, -8, 92, -26, -98, 82, 100, 93, 111, -5, 16, -88, -123, 69, 57, 86, 58, -4, 19, -4, -99, 85, 39, 29, 73, -29, 14, -31, -97, 91} // fill-array
            byte[] r10 = new byte[r9]
            r10 = {x0244: FILL_ARRAY_DATA  , data: [-15, 60, 73, 51, 26, -105, 124, -120} // fill-array
            java.lang.String r7 = com.softworks.ytlite.StringFog.decrypt(r7, r10)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r7)
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r11.get(r6)
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 == 0) goto L127
            int r6 = r6.intValue()
            goto L128
        L127:
            r6 = r2
        L128:
            com.softworks.ytlite.patcher.ManifestEditor r7 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            byte[] r7 = r7.intLE(r6)
            r13.write(r7)
            com.softworks.ytlite.patcher.ManifestEditor r7 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            int r10 = r3.getType()
            int r5 = r10 << 24
            r5 = r5 | r9
            byte[] r5 = r7.intLE(r5)
            r13.write(r5)
            com.softworks.ytlite.patcher.ManifestEditor r5 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            int r7 = r3.getType()
            switch(r7) {
                case 3: goto L167;
                case 18: goto L155;
                default: goto L14a;
            }
        L14a:
            java.lang.Object r7 = r3.getValue()
            boolean r8 = r7 instanceof java.lang.Integer
            if (r8 == 0) goto L18d
            java.lang.Integer r7 = (java.lang.Integer) r7
            goto L18e
        L155:
            java.lang.Object r7 = r3.getValue()
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r1)
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r8)
            if (r7 == 0) goto L165
            r7 = r2
            goto L196
        L165:
            r7 = r4
            goto L196
        L167:
            java.lang.Object r7 = r3.getValue()
            byte[] r8 = new byte[r8]
            r8 = {x024c: FILL_ARRAY_DATA  , data: [28, 63, 78, 91, 120, -77, -67, -27, 28, 37, 86, 23, 58, -75, -4, -24, 19, 57, 86, 23, 44, -65, -4, -27, 29, 36, 15, 89, 45, -68, -80, -85, 6, 51, 82, 82, 120, -69, -77, -1, 30, 35, 76, 25, 11, -92, -82, -30, 28, 45} // fill-array
            byte[] r9 = new byte[r9]
            r9 = {x026a: FILL_ARRAY_DATA  , data: [114, 74, 34, 55, 88, -48, -36, -117} // fill-array
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r8, r9)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r8)
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r7 = r11.get(r7)
            java.lang.Integer r7 = (java.lang.Integer) r7
            if (r7 == 0) goto L18b
            int r7 = r7.intValue()
            goto L196
        L18b:
            r7 = r4
            goto L196
        L18d:
            r7 = 0
        L18e:
            if (r7 == 0) goto L195
            int r7 = r7.intValue()
            goto L196
        L195:
            r7 = r4
        L196:
            byte[] r5 = r5.intLE(r7)
            r13.write(r5)
            goto Lb0
        L19f:
            java.util.List r0 = r12.getChildren()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r3 = 0
            java.util.Iterator r6 = r0.iterator()
        L1aa:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L1bd
            java.lang.Object r7 = r6.next()
            r8 = r7
            com.softworks.ytlite.patcher.ManifestEditor$Node r8 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r8
            r9 = 0
            write$writeNode(r11, r8, r13)
            goto L1aa
        L1bd:
            com.softworks.ytlite.patcher.ManifestEditor r0 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            r3 = 1048835(0x100103, float:1.469731E-39)
            byte[] r0 = r0.intLE(r3)
            r13.write(r0)
            com.softworks.ytlite.patcher.ManifestEditor r0 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            byte[] r0 = r0.intLE(r5)
            r13.write(r0)
            com.softworks.ytlite.patcher.ManifestEditor r0 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            byte[] r0 = r0.intLE(r1)
            r13.write(r0)
            com.softworks.ytlite.patcher.ManifestEditor r0 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            byte[] r0 = r0.intLE(r2)
            r13.write(r0)
            com.softworks.ytlite.patcher.ManifestEditor r0 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            java.lang.String r1 = r12.getNs()
            if (r1 == 0) goto L1fb
        L1ee:
            r3 = 0
            java.lang.Object r5 = r11.get(r1)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L1fb
            int r2 = r5.intValue()
        L1fb:
            byte[] r0 = r0.intLE(r2)
            r13.write(r0)
            com.softworks.ytlite.patcher.ManifestEditor r0 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            java.lang.String r1 = r12.getName()
            java.lang.Object r1 = r11.get(r1)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L214
            int r4 = r1.intValue()
        L214:
            byte[] r0 = r0.intLE(r4)
            r13.write(r0)
            return
    }

    public final byte[] edit(byte[] r48) {
            r47 = this;
            r1 = r47
            r2 = 4
            byte[] r3 = new byte[r2]
            r3 = {x1196: FILL_ARRAY_DATA  , data: [-8, -53, -80, -105} // fill-array
            r4 = 8
            byte[] r5 = new byte[r4]
            r5 = {x119c: FILL_ARRAY_DATA  , data: [-100, -86, -60, -10, 34, -26, 60, 107} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r5)
            r5 = r48
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            com.softworks.ytlite.patcher.ManifestEditor$Parsed r6 = r47.parse(r48)     // Catch: java.lang.Throwable -> L1174
            com.softworks.ytlite.patcher.ManifestEditor$Node r7 = r6.getRoot()     // Catch: java.lang.Throwable -> L1174
            r8 = 10
            if (r7 == 0) goto L1159
            r9 = 42
            byte[] r9 = new byte[r9]     // Catch: java.lang.Throwable -> L1154
            r9 = {x11a4: FILL_ARRAY_DATA  , data: [-95, 108, -36, 25, -90, 76, 81, 55, -86, 112, -51, 4, -3, 16, 80, 37, -89, 124, -38, 6, -11, 7, 80, 39, -90, 117, -121, 8, -20, 8, 81, 54, -84, 107, -121, 8, -14, 7, 12, 43, -96, 124} // fill-array     // Catch: java.lang.Throwable -> L1154
            byte[] r10 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r10 = {x11be: FILL_ARRAY_DATA  , data: [-55, 24, -88, 105, -100, 99, 126, 68} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r9 = com.softworks.ytlite.StringFog.decrypt(r9, r10)     // Catch: java.lang.Throwable -> L1151
            java.util.LinkedHashMap r10 = r6.getNamespaces()     // Catch: java.lang.Throwable -> L1151
            boolean r10 = r10.containsKey(r9)     // Catch: java.lang.Throwable -> L1151
            r15 = 7
            if (r10 != 0) goto L57
            java.util.LinkedHashMap r10 = r6.getNamespaces()     // Catch: java.lang.Throwable -> L1151
            java.util.Map r10 = (java.util.Map) r10     // Catch: java.lang.Throwable -> L1151
            byte[] r11 = new byte[r15]     // Catch: java.lang.Throwable -> L1154
            r11 = {x11c6: FILL_ARRAY_DATA  , data: [53, 33, 117, 15, 110, -99, -13} // fill-array     // Catch: java.lang.Throwable -> L1154
            byte[] r12 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r12 = {x11ce: FILL_ARRAY_DATA  , data: [84, 79, 17, 125, 1, -12, -105, 15} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r11 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            r10.put(r9, r11)     // Catch: java.lang.Throwable -> L1151
        L57:
            r14 = 11
            java.lang.String[] r10 = new java.lang.String[r14]     // Catch: java.lang.Throwable -> L1151
            r11 = 38
            byte[] r11 = new byte[r11]     // Catch: java.lang.Throwable -> L1154
            r11 = {x11d6: FILL_ARRAY_DATA  , data: [-41, -84, 32, -122, -33, -102, 91, 56, -58, -89, 54, -103, -39, -128, 76, 127, -39, -84, 106, -89, -23, -96, 107, 83, -5, -99, 5, -72, -11, -95, 107, 73, -31, -117, 10, -80, -1, -92} // fill-array     // Catch: java.lang.Throwable -> L1154
            byte[] r12 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r12 = {x11ee: FILL_ARRAY_DATA  , data: [-74, -62, 68, -12, -80, -13, 63, 22} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r11 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            r13 = 0
            r10[r13] = r11     // Catch: java.lang.Throwable -> L1151
            r11 = 37
            byte[] r12 = new byte[r11]     // Catch: java.lang.Throwable -> L1154
            r12 = {x11f6: FILL_ARRAY_DATA  , data: [16, -12, -57, 101, 125, -110, -111, -110, 1, -1, -47, 122, 123, -120, -122, -43, 30, -12, -115, 81, 93, -87, -80, -5, 35, -43, -10, 89, 86, -92, -90, -7, 35, -52, -22, 84, 87} // fill-array     // Catch: java.lang.Throwable -> L1154
            byte[] r13 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r13 = {x120e: FILL_ARRAY_DATA  , data: [113, -102, -93, 23, 18, -5, -11, -68} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r12, r13)     // Catch: java.lang.Throwable -> L1151
            r13 = 1
            r10[r13] = r12     // Catch: java.lang.Throwable -> L1151
            r12 = 47
            byte[] r12 = new byte[r12]     // Catch: java.lang.Throwable -> L1154
            r12 = {x1216: FILL_ARRAY_DATA  , data: [127, 106, 77, 23, -108, 107, -117, 90, 110, 97, 91, 8, -110, 113, -100, 29, 113, 106, 7, 35, -76, 80, -86, 51, 76, 75, 124, 43, -65, 93, -68, 49, 76, 82, 96, 38, -66, 93, -85, 53, 74, 69, 118, 54, -94, 76, -84} // fill-array     // Catch: java.lang.Throwable -> L1154
            byte[] r13 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r13 = {x1232: FILL_ARRAY_DATA  , data: [30, 4, 41, 101, -5, 2, -17, 116} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r12, r13)     // Catch: java.lang.Throwable -> L1151
            r13 = 2
            r10[r13] = r12     // Catch: java.lang.Throwable -> L1151
            r12 = 28
            byte[] r12 = new byte[r12]     // Catch: java.lang.Throwable -> L1154
            r12 = {x123a: FILL_ARRAY_DATA  , data: [91, 48, 57, -126, 105, 112, 25, -122, 74, 59, 47, -99, 111, 106, 14, -63, 85, 48, 115, -89, 71, 82, 56, -9, 118, 17, 30, -69} // fill-array     // Catch: java.lang.Throwable -> L1154
            byte[] r13 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r13 = {x124c: FILL_ARRAY_DATA  , data: [58, 94, 93, -16, 6, 25, 125, -88} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r12, r13)     // Catch: java.lang.Throwable -> L1151
            r13 = 3
            r10[r13] = r12     // Catch: java.lang.Throwable -> L1151
            r12 = 27
            byte[] r12 = new byte[r12]     // Catch: java.lang.Throwable -> L1154
            r12 = {x1254: FILL_ARRAY_DATA  , data: [-100, -65, 123, -51, 112, -39, 70, -9, -115, -76, 109, -46, 118, -61, 81, -80, -110, -65, 49, -10, 81, -28, 103, -117, -77, -108, 75} // fill-array     // Catch: java.lang.Throwable -> L1154
            byte[] r13 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r13 = {x1266: FILL_ARRAY_DATA  , data: [-3, -47, 31, -65, 31, -80, 34, -39} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r12, r13)     // Catch: java.lang.Throwable -> L1151
            r10[r2] = r12     // Catch: java.lang.Throwable -> L1151
            r13 = 39
            byte[] r12 = new byte[r13]     // Catch: java.lang.Throwable -> L1154
            r12 = {x126e: FILL_ARRAY_DATA  , data: [-39, -103, -79, 35, 38, 35, 110, -124, -56, -110, -89, 60, 32, 57, 121, -61, -41, -103, -5, 16, 10, 9, 79, -7, -21, -88, -101, 20, 29, 29, 69, -8, -13, -88, -122, 5, 8, 30, 79} // fill-array     // Catch: java.lang.Throwable -> L1154
            byte[] r14 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r14 = {x1286: FILL_ARRAY_DATA  , data: [-72, -9, -43, 81, 73, 74, 10, -86} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r12, r14)     // Catch: java.lang.Throwable -> L1151
            r14 = 5
            r10[r14] = r12     // Catch: java.lang.Throwable -> L1151
            r12 = 41
            byte[] r12 = new byte[r12]     // Catch: java.lang.Throwable -> L1154
            r12 = {x128e: FILL_ARRAY_DATA  , data: [39, -3, -1, 49, -34, -53, -88, -105, 54, -10, -23, 46, -40, -47, -65, -48, 41, -3, -75, 17, -12, -31, -119, -16, 16, -42, -60, 1, -2, -19, -104, -26, 5, -36, -42, 19, -3, -25, -104, -4, 2} // fill-array     // Catch: java.lang.Throwable -> L1154
            byte[] r14 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r14 = {x12a8: FILL_ARRAY_DATA  , data: [70, -109, -101, 67, -79, -94, -52, -71} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r12, r14)     // Catch: java.lang.Throwable -> L1151
            r14 = 6
            r10[r14] = r12     // Catch: java.lang.Throwable -> L1151
            byte[] r12 = new byte[r13]     // Catch: java.lang.Throwable -> L1154
            r12 = {x12b0: FILL_ARRAY_DATA  , data: [113, 56, 102, -27, -121, 82, 72, -120, 96, 51, 112, -6, -127, 72, 95, -49, 127, 56, 44, -60, -85, 115, 105, -30, 69, 26, 71, -56, -83, 99, 109, -27, 68, 9, 67, -37, -87, 105, 97} // fill-array     // Catch: java.lang.Throwable -> L1154
            byte[] r13 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r13 = {x12c8: FILL_ARRAY_DATA  , data: [16, 86, 2, -105, -24, 59, 44, -90} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r12, r13)     // Catch: java.lang.Throwable -> L1151
            r10[r15] = r12     // Catch: java.lang.Throwable -> L1151
            r13 = 34
            byte[] r12 = new byte[r13]     // Catch: java.lang.Throwable -> L1154
            r12 = {x12d0: FILL_ARRAY_DATA  , data: [120, -90, -34, 102, -61, 91, -109, -71, 105, -83, -56, 121, -59, 65, -124, -2, 118, -90, -108, 65, -1, 119, -88, -46, 65, -119, -7, 64, -13, 115, -69, -42, 75, -123} // fill-array     // Catch: java.lang.Throwable -> L1154
            byte[] r13 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r13 = {x12e6: FILL_ARRAY_DATA  , data: [25, -56, -70, 20, -84, 50, -9, -105} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r12, r13)     // Catch: java.lang.Throwable -> L1151
            r10[r4] = r12     // Catch: java.lang.Throwable -> L1151
            byte[] r11 = new byte[r11]     // Catch: java.lang.Throwable -> L1154
            r11 = {x12ee: FILL_ARRAY_DATA  , data: [-109, 47, -83, 121, 98, 49, -29, 35, -126, 36, -69, 102, 100, 43, -12, 100, -99, 47, -25, 91, 66, 11, -45, 82, -68, 14, -99, 66, 75, 17, -60, 76, -90, 8, -122, 69, 94} // fill-array     // Catch: java.lang.Throwable -> L1154
            byte[] r12 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r12 = {x1306: FILL_ARRAY_DATA  , data: [-14, 65, -55, 11, 13, 88, -121, 13} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r11 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            r13 = 9
            r10[r13] = r11     // Catch: java.lang.Throwable -> L1151
            r11 = 55
            byte[] r11 = new byte[r11]     // Catch: java.lang.Throwable -> L1154
            r11 = {x130e: FILL_ARRAY_DATA  , data: [90, 36, 46, 52, -96, -52, 48, 67, 75, 47, 56, 43, -90, -42, 39, 4, 84, 36, 100, 20, -118, -12, 1, 40, 104, 30, 21, 15, -120, -21, 27, 63, 126, 21, 8, 7, -101, -15, 17, 63, 98, 21, 5, 22, -101, -20, 25, 36, 97, 11, 30, 15, -128, -21, 7} // fill-array     // Catch: java.lang.Throwable -> L1154
            byte[] r12 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r12 = {x132e: FILL_ARRAY_DATA  , data: [59, 74, 74, 70, -49, -91, 84, 109} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r11 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            r10[r8] = r11     // Catch: java.lang.Throwable -> L1151
            java.util.List r8 = kotlin.collections.CollectionsKt.listOf(r10)     // Catch: java.lang.Throwable -> L1151
            java.util.List r10 = r7.getChildren()     // Catch: java.lang.Throwable -> L1151
            java.lang.Iterable r10 = (java.lang.Iterable) r10     // Catch: java.lang.Throwable -> L1151
            r11 = 0
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1151
            r12.<init>()     // Catch: java.lang.Throwable -> L1151
            java.util.Collection r12 = (java.util.Collection) r12     // Catch: java.lang.Throwable -> L1151
            r24 = r10
            r25 = 0
            java.util.Iterator r26 = r24.iterator()     // Catch: java.lang.Throwable -> L1151
        L149:
            boolean r27 = r26.hasNext()     // Catch: java.lang.Throwable -> L1151
            r3 = 15
            if (r27 == 0) goto L17f
            java.lang.Object r27 = r26.next()     // Catch: java.lang.Throwable -> L1151
            r28 = r27
            r13 = r28
            r28 = r13
            com.softworks.ytlite.patcher.ManifestEditor$Node r28 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r28     // Catch: java.lang.Throwable -> L1151
            r29 = 0
            java.lang.String r14 = r28.getName()     // Catch: java.lang.Throwable -> L1151
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L1154
            r3 = {x1336: FILL_ARRAY_DATA  , data: [-26, 112, 13, -49, 106, 107, 10, -94, -2, 106, 27, -49, 46, 116, 1} // fill-array     // Catch: java.lang.Throwable -> L1154
            byte[] r15 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r15 = {x1342: FILL_ARRAY_DATA  , data: [-109, 3, 104, -68, 71, 27, 111, -48} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r15)     // Catch: java.lang.Throwable -> L1151
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r3)     // Catch: java.lang.Throwable -> L1151
            if (r3 == 0) goto L17a
            r12.add(r13)     // Catch: java.lang.Throwable -> L1151
        L17a:
            r13 = 9
            r14 = 6
            r15 = 7
            goto L149
        L17f:
            java.util.List r12 = (java.util.List) r12     // Catch: java.lang.Throwable -> L1151
            java.lang.Iterable r12 = (java.lang.Iterable) r12     // Catch: java.lang.Throwable -> L1151
            r10 = r12
            r11 = 0
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1151
            r12.<init>()     // Catch: java.lang.Throwable -> L1151
            java.util.Collection r12 = (java.util.Collection) r12     // Catch: java.lang.Throwable -> L1151
            r13 = r10
            r14 = 0
            r15 = r13
            r24 = 0
            java.util.Iterator r25 = r15.iterator()     // Catch: java.lang.Throwable -> L1151
        L197:
            boolean r26 = r25.hasNext()     // Catch: java.lang.Throwable -> L1151
            if (r26 == 0) goto L1dd
            java.lang.Object r26 = r25.next()     // Catch: java.lang.Throwable -> L1151
            r28 = r26
            r29 = 0
            r32 = r28
            com.softworks.ytlite.patcher.ManifestEditor$Node r32 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r32     // Catch: java.lang.Throwable -> L1151
            r33 = r32
            r32 = 0
            byte[] r3 = new byte[r2]     // Catch: java.lang.Throwable -> L1154
            r3 = {x134a: FILL_ARRAY_DATA  , data: [-58, 64, -25, -63} // fill-array     // Catch: java.lang.Throwable -> L1154
            byte[] r2 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r2 = {x1350: FILL_ARRAY_DATA  , data: [-88, 33, -118, -92, 90, -13, 55, 115} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r3, r2)     // Catch: java.lang.Throwable -> L1151
            r3 = r33
            com.softworks.ytlite.patcher.ManifestEditor$Attr r2 = r3.attr(r2, r9)     // Catch: java.lang.Throwable -> L1151
            if (r2 == 0) goto L1c8
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L1151
            goto L1c9
        L1c8:
            r2 = 0
        L1c9:
            boolean r4 = r2 instanceof java.lang.String     // Catch: java.lang.Throwable -> L1151
            if (r4 == 0) goto L1d0
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L1151
            goto L1d1
        L1d0:
            r2 = 0
        L1d1:
            if (r2 == 0) goto L1d7
            r3 = 0
            r12.add(r2)     // Catch: java.lang.Throwable -> L1151
        L1d7:
            r2 = 4
            r3 = 15
            r4 = 8
            goto L197
        L1dd:
            r2 = r12
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L1151
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch: java.lang.Throwable -> L1151
            java.util.HashSet r2 = kotlin.collections.CollectionsKt.toHashSet(r2)     // Catch: java.lang.Throwable -> L1151
            java.util.Iterator r3 = r8.iterator()     // Catch: java.lang.Throwable -> L1151
        L1ee:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L1151
            if (r4 == 0) goto L289
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L1151
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L1151
            boolean r10 = r2.contains(r4)     // Catch: java.lang.Throwable -> L1151
            if (r10 != 0) goto L27e
            com.softworks.ytlite.patcher.ManifestEditor$Node r10 = new com.softworks.ytlite.patcher.ManifestEditor$Node     // Catch: java.lang.Throwable -> L1151
            r36 = 0
            r15 = 15
            byte[] r11 = new byte[r15]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1358: FILL_ARRAY_DATA  , data: [64, 50, 67, -10, 124, -56, -23, 29, 88, 40, 85, -10, 56, -41, -30} // fill-array     // Catch: java.lang.Throwable -> L1154
            r12 = 8
            byte[] r13 = new byte[r12]     // Catch: java.lang.Throwable -> L1154
            r13 = {x1364: FILL_ARRAY_DATA  , data: [53, 65, 38, -123, 81, -72, -116, 111} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r37 = com.softworks.ytlite.StringFog.decrypt(r11, r13)     // Catch: java.lang.Throwable -> L1151
            r38 = 0
            r39 = 0
            r40 = 12
            r41 = 0
            r35 = r10
            r35.<init>(r36, r37, r38, r39, r40, r41)     // Catch: java.lang.Throwable -> L1151
            r14 = r10
            java.util.List r13 = r14.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r12 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r10 = 4
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x136c: FILL_ARRAY_DATA  , data: [-71, -124, -92, 29} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r15 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r15 = {x1372: FILL_ARRAY_DATA  , data: [-41, -27, -55, 120, 82, -107, 37, -16} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r15 = com.softworks.ytlite.StringFog.decrypt(r11, r15)     // Catch: java.lang.Throwable -> L1151
            r10 = 4
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x137a: FILL_ARRAY_DATA  , data: [-62, -92, 4, 82} // fill-array     // Catch: java.lang.Throwable -> L1154
            r24 = r2
            r10 = 8
            byte[] r2 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r2 = {x1380: FILL_ARRAY_DATA  , data: [-84, -59, 105, 55, -118, -96, 9, 76} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r11, r2)     // Catch: java.lang.Throwable -> L1151
            int r2 = r1.resourceId(r2)     // Catch: java.lang.Throwable -> L1151
            r25 = 3
            r10 = r12
            r11 = r9
            r42 = r12
            r12 = r15
            r16 = r3
            r15 = r13
            r3 = 1
            r13 = r2
            r2 = r14
            r14 = r25
            r3 = r15
            r5 = 7
            r17 = 15
            r15 = r4
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r10 = r42
            r3.add(r10)     // Catch: java.lang.Throwable -> L1151
            java.util.List r3 = r7.getChildren()     // Catch: java.lang.Throwable -> L1151
            r10 = 1
            r3.add(r10, r2)     // Catch: java.lang.Throwable -> L1151
            r5 = r48
            r3 = r16
            r2 = r24
            goto L1ee
        L27e:
            r24 = r2
            r16 = r3
            r5 = 7
            r17 = 15
            r5 = r48
            goto L1ee
        L289:
            r24 = r2
            r5 = 7
            r2 = 11
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L1154
            r2 = {x1388: FILL_ARRAY_DATA  , data: [-125, 18, 117, 124, -50, -80, 51, -47, -117, 13, 107} // fill-array     // Catch: java.lang.Throwable -> L1154
            r3 = 8
            byte[] r4 = new byte[r3]     // Catch: java.lang.Throwable -> L1154
            r4 = {x1392: FILL_ARRAY_DATA  , data: [-30, 98, 5, 16, -89, -45, 82, -91} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r4)     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Node r2 = r7.child(r2)     // Catch: java.lang.Throwable -> L1151
            if (r2 == 0) goto L1134
            r3 = 4
            byte[] r4 = new byte[r3]     // Catch: java.lang.Throwable -> L1154
            r4 = {x139a: FILL_ARRAY_DATA  , data: [-6, 112, 62, -37} // fill-array     // Catch: java.lang.Throwable -> L1154
            r3 = 8
            byte[] r10 = new byte[r3]     // Catch: java.lang.Throwable -> L1154
            r10 = {x13a0: FILL_ARRAY_DATA  , data: [-108, 17, 83, -66, 111, -41, -71, 22} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r4, r10)     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r3 = r2.attr(r3, r9)     // Catch: java.lang.Throwable -> L1151
            if (r3 == 0) goto L2c0
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> L1151
            goto L2c1
        L2c0:
            r3 = 0
        L2c1:
            boolean r4 = r3 instanceof java.lang.String     // Catch: java.lang.Throwable -> L1151
            if (r4 == 0) goto L2c8
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L1151
            goto L2c9
        L2c8:
            r3 = 0
        L2c9:
            java.lang.String r4 = ""
            if (r3 != 0) goto L2ce
            r3 = r4
        L2ce:
            byte[] r10 = new byte[r5]     // Catch: java.lang.Throwable -> L1154
            r10 = {x13a8: FILL_ARRAY_DATA  , data: [-115, 76, 125, -6, 5, 107, 86} // fill-array     // Catch: java.lang.Throwable -> L1154
            r11 = 8
            byte[] r12 = new byte[r11]     // Catch: java.lang.Throwable -> L1154
            r12 = {x13b0: FILL_ARRAY_DATA  , data: [-3, 45, 30, -111, 100, 12, 51, 22} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r12)     // Catch: java.lang.Throwable -> L1151
            r11 = 2
            r12 = 0
            com.softworks.ytlite.patcher.ManifestEditor$Attr r10 = com.softworks.ytlite.patcher.ManifestEditor.Node.attr$default(r7, r10, r12, r11, r12)     // Catch: java.lang.Throwable -> L1151
            if (r10 == 0) goto L2eb
            java.lang.Object r10 = r10.getValue()     // Catch: java.lang.Throwable -> L1151
            goto L2ec
        L2eb:
            r10 = 0
        L2ec:
            boolean r11 = r10 instanceof java.lang.String     // Catch: java.lang.Throwable -> L1151
            if (r11 == 0) goto L2f3
            java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Throwable -> L1151
            goto L2f4
        L2f3:
            r10 = 0
        L2f4:
            if (r10 != 0) goto L2f7
            r10 = r4
        L2f7:
            r15 = r10
            r10 = 1
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1151
            r10 = 63
            r14 = 0
            r11[r14] = r10     // Catch: java.lang.Throwable -> L1151
            r10 = 8
            byte[] r12 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r12 = {x13b8: FILL_ARRAY_DATA  , data: [17, -98, 13, -64, -34, 32, 105, 108} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            r11 = 2
            r12 = 0
            boolean r10 = kotlin.text.StringsKt.startsWith$default(r3, r10, r14, r11, r12)     // Catch: java.lang.Throwable -> L1151
            if (r10 == 0) goto L327
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1151
            r10.<init>()     // Catch: java.lang.Throwable -> L1151
            java.lang.StringBuilder r10 = r10.append(r15)     // Catch: java.lang.Throwable -> L1151
            java.lang.StringBuilder r10 = r10.append(r3)     // Catch: java.lang.Throwable -> L1151
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> L1151
            r21 = r10
            goto L329
        L327:
            r21 = r3
        L329:
            r10 = 4
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x13c0: FILL_ARRAY_DATA  , data: [-36, -102, -66, 15} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r12 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r12 = {x13c6: FILL_ARRAY_DATA  , data: [-78, -5, -45, 106, -116, 97, -102, 87} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r10 = r2.attr(r10, r9)     // Catch: java.lang.Throwable -> L1151
            r13 = r10
            if (r13 == 0) goto L35f
            byte[] r10 = new byte[r5]     // Catch: java.lang.Throwable -> L1154
            r10 = {x13ce: FILL_ARRAY_DATA  , data: [108, -57, 25, -1, -26, -103, -24} // fill-array     // Catch: java.lang.Throwable -> L1154
            r11 = 8
            byte[] r12 = new byte[r11]     // Catch: java.lang.Throwable -> L1154
            r12 = {x13d6: FILL_ARRAY_DATA  , data: [20, -2, 55, -114, -46, -73, -116, 41} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r12)     // Catch: java.lang.Throwable -> L1151
            r13.setValue(r10)     // Catch: java.lang.Throwable -> L1151
            r28 = r3
            r29 = r8
            r30 = r13
            r5 = r14
            r32 = r15
            goto L3b8
        L35f:
            java.util.List r12 = r2.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r11 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r10 = 4
            byte[] r14 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r14 = {x13de: FILL_ARRAY_DATA  , data: [80, -23, -100, -63} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r5 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r5 = {x13e4: FILL_ARRAY_DATA  , data: [62, -120, -15, -92, 50, 116, 72, -89} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r14, r5)     // Catch: java.lang.Throwable -> L1151
            r10 = 4
            byte[] r14 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r14 = {x13ec: FILL_ARRAY_DATA  , data: [90, -46, -99, 51} // fill-array     // Catch: java.lang.Throwable -> L1154
            r28 = r3
            r10 = 8
            byte[] r3 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r3 = {x13f2: FILL_ARRAY_DATA  , data: [52, -77, -16, 86, -94, -7, 55, 54} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r14, r3)     // Catch: java.lang.Throwable -> L1151
            int r3 = r1.resourceId(r3)     // Catch: java.lang.Throwable -> L1151
            r10 = 7
            byte[] r14 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r14 = {x13fa: FILL_ARRAY_DATA  , data: [-126, -26, -17, -67, 81, -111, -57} // fill-array     // Catch: java.lang.Throwable -> L1154
            r29 = r8
            r10 = 8
            byte[] r8 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r8 = {x1402: FILL_ARRAY_DATA  , data: [-6, -33, -63, -52, 101, -65, -93, -78} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r14, r8)     // Catch: java.lang.Throwable -> L1151
            r10 = r11
            r14 = r11
            r11 = r9
            r44 = r12
            r12 = r5
            r5 = r13
            r13 = r3
            r30 = r5
            r3 = r14
            r5 = 0
            r14 = 3
            r32 = r15
            r15 = r8
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r8 = r44
            r8.add(r3)     // Catch: java.lang.Throwable -> L1151
        L3b8:
            r3 = 9
            byte[] r8 = new byte[r3]     // Catch: java.lang.Throwable -> L1154
            r8 = {x140a: FILL_ARRAY_DATA  , data: [-77, 88, -106, 88, -44, -13, -29, 39, -65} // fill-array     // Catch: java.lang.Throwable -> L1154
            r3 = 8
            byte[] r10 = new byte[r3]     // Catch: java.lang.Throwable -> L1154
            r10 = {x1414: FILL_ARRAY_DATA  , data: [-34, 61, -30, 57, -7, -105, -126, 83} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r8, r10)     // Catch: java.lang.Throwable -> L1151
            r8 = 0
            com.softworks.ytlite.patcher.ManifestEditor$Node r3 = r2.addChild(r8, r3)     // Catch: java.lang.Throwable -> L1151
            java.util.List r8 = r3.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r15 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r10 = 4
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x141c: FILL_ARRAY_DATA  , data: [39, 26, 85, -58} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r12 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r12 = {x1422: FILL_ARRAY_DATA  , data: [73, 123, 56, -93, -18, -87, 9, 83} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            r10 = 4
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x142a: FILL_ARRAY_DATA  , data: [-85, 25, 72, -29} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r13 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r13 = {x1430: FILL_ARRAY_DATA  , data: [-59, 120, 37, -122, -40, -68, 83, -91} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r11, r13)     // Catch: java.lang.Throwable -> L1151
            int r13 = r1.resourceId(r10)     // Catch: java.lang.Throwable -> L1151
            r14 = 3
            r10 = 8
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1438: FILL_ARRAY_DATA  , data: [126, 111, -11, -113, 23, -13, 42, -87} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r5 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r5 = {x1440: FILL_ARRAY_DATA  , data: [6, 86, -37, -2, 35, -35, 71, -103} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r11, r5)     // Catch: java.lang.Throwable -> L1151
            r10 = r15
            r11 = r9
            r34 = r7
            r7 = r15
            r15 = r5
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r8.add(r7)     // Catch: java.lang.Throwable -> L1151
            java.util.List r5 = r3.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r7 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r8 = 5
            byte[] r10 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r10 = {x1448: FILL_ARRAY_DATA  , data: [10, 93, -12, 40, 79} // fill-array     // Catch: java.lang.Throwable -> L1154
            r11 = 8
            byte[] r12 = new byte[r11]     // Catch: java.lang.Throwable -> L1154
            r12 = {x1450: FILL_ARRAY_DATA  , data: [124, 60, -104, 93, 42, 62, 44, 104} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r18 = com.softworks.ytlite.StringFog.decrypt(r10, r12)     // Catch: java.lang.Throwable -> L1151
            byte[] r10 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r10 = {x1458: FILL_ARRAY_DATA  , data: [20, 111, 81, 79, 115} // fill-array     // Catch: java.lang.Throwable -> L1154
            r11 = 8
            byte[] r12 = new byte[r11]     // Catch: java.lang.Throwable -> L1154
            r12 = {x1460: FILL_ARRAY_DATA  , data: [98, 14, 61, 58, 22, 104, 112, -80} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r12)     // Catch: java.lang.Throwable -> L1151
            int r19 = r1.resourceId(r10)     // Catch: java.lang.Throwable -> L1151
            r20 = 3
            r16 = r7
            r17 = r9
            r16.<init>(r17, r18, r19, r20, r21)     // Catch: java.lang.Throwable -> L1151
            r5.add(r7)     // Catch: java.lang.Throwable -> L1151
            r5 = 26
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> L1154
            r5 = {x1468: FILL_ARRAY_DATA  , data: [56, 18, 71, -30, 111, 35, -67, 3, 48, 18, 87, -11, 110, 62, -9, 76, 58, 8, 74, -1, 110, 100, -108, 108, 16, 50} // fill-array     // Catch: java.lang.Throwable -> L1154
            r7 = 8
            byte[] r10 = new byte[r7]     // Catch: java.lang.Throwable -> L1154
            r10 = {x147a: FILL_ARRAY_DATA  , data: [89, 124, 35, -112, 0, 74, -39, 45} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r10)     // Catch: java.lang.Throwable -> L1151
            r7 = 32
            byte[] r7 = new byte[r7]     // Catch: java.lang.Throwable -> L1154
            r7 = {x1482: FILL_ARRAY_DATA  , data: [58, -76, 43, -75, 21, -126, -67, -120, 50, -76, 59, -94, 20, -97, -9, -59, 58, -82, 42, -96, 21, -103, -96, -120, 23, -101, 26, -119, 57, -93, -100, -12} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1496: FILL_ARRAY_DATA  , data: [91, -38, 79, -57, 122, -21, -39, -90} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r7 = com.softworks.ytlite.StringFog.decrypt(r7, r11)     // Catch: java.lang.Throwable -> L1151
            r10 = r4
            java.util.List r11 = r2.getChildren()     // Catch: java.lang.Throwable -> L1151
            java.lang.Iterable r11 = (java.lang.Iterable) r11     // Catch: java.lang.Throwable -> L1151
            r12 = 0
            java.util.ArrayList r13 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1151
            r13.<init>()     // Catch: java.lang.Throwable -> L1151
            java.util.Collection r13 = (java.util.Collection) r13     // Catch: java.lang.Throwable -> L1151
            r14 = r11
            r15 = 0
            java.util.Iterator r16 = r14.iterator()     // Catch: java.lang.Throwable -> L1151
        L48a:
            boolean r17 = r16.hasNext()     // Catch: java.lang.Throwable -> L1151
            if (r17 == 0) goto L4cf
            java.lang.Object r17 = r16.next()     // Catch: java.lang.Throwable -> L1151
            r18 = r17
            r8 = r18
            r17 = r8
            com.softworks.ytlite.patcher.ManifestEditor$Node r17 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r17     // Catch: java.lang.Throwable -> L1151
            r18 = 0
            r19 = r3
            java.lang.String r3 = r17.getName()     // Catch: java.lang.Throwable -> L1151
            r20 = r4
            r35 = r10
            r4 = 8
            byte[] r10 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r10 = {x149e: FILL_ARRAY_DATA  , data: [-102, 117, 52, -79, 82, 94, -119, -63} // fill-array     // Catch: java.lang.Throwable -> L1154
            r36 = r11
            r4 = 8
            byte[] r11 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r11 = {x14a6: FILL_ARRAY_DATA  , data: [-5, 22, 64, -40, 36, 55, -3, -72} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r10, r11)     // Catch: java.lang.Throwable -> L1151
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)     // Catch: java.lang.Throwable -> L1151
            if (r3 == 0) goto L4c5
            r13.add(r8)     // Catch: java.lang.Throwable -> L1151
        L4c5:
            r3 = r19
            r4 = r20
            r10 = r35
            r11 = r36
            r8 = 5
            goto L48a
        L4cf:
            r19 = r3
            r20 = r4
            r35 = r10
            r36 = r11
            r3 = r13
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L1151
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L1151
        L4df:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L1151
            if (r4 == 0) goto L792
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Node r4 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r4     // Catch: java.lang.Throwable -> L1151
            java.util.List r10 = r4.getChildren()     // Catch: java.lang.Throwable -> L1151
            java.lang.Iterable r10 = (java.lang.Iterable) r10     // Catch: java.lang.Throwable -> L1151
            r11 = 0
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1151
            r12.<init>()     // Catch: java.lang.Throwable -> L1151
            java.util.Collection r12 = (java.util.Collection) r12     // Catch: java.lang.Throwable -> L1151
            r13 = r10
            r14 = 0
            java.util.Iterator r15 = r13.iterator()     // Catch: java.lang.Throwable -> L1151
        L4ff:
            boolean r16 = r15.hasNext()     // Catch: java.lang.Throwable -> L1151
            if (r16 == 0) goto L543
            java.lang.Object r16 = r15.next()     // Catch: java.lang.Throwable -> L1151
            r17 = r16
            r8 = r17
            r17 = r8
            com.softworks.ytlite.patcher.ManifestEditor$Node r17 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r17     // Catch: java.lang.Throwable -> L1151
            r18 = 0
            r36 = r3
            java.lang.String r3 = r17.getName()     // Catch: java.lang.Throwable -> L1151
            r37 = r10
            r38 = r11
            r10 = 13
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x14ae: FILL_ARRAY_DATA  , data: [-4, -19, 67, 98, 70, 14, 40, 35, -4, -17, 67, 98, 90} // fill-array     // Catch: java.lang.Throwable -> L1154
            r39 = r13
            r10 = 8
            byte[] r13 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r13 = {x14ba: FILL_ARRAY_DATA  , data: [-107, -125, 55, 7, 40, 122, 5, 69} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r11, r13)     // Catch: java.lang.Throwable -> L1151
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r10)     // Catch: java.lang.Throwable -> L1151
            if (r3 == 0) goto L53a
            r12.add(r8)     // Catch: java.lang.Throwable -> L1151
        L53a:
            r3 = r36
            r10 = r37
            r11 = r38
            r13 = r39
            goto L4ff
        L543:
            r36 = r3
            r37 = r10
            r38 = r11
            r39 = r13
            r3 = r12
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L1151
            java.util.Iterator r8 = r3.iterator()     // Catch: java.lang.Throwable -> L1151
        L554:
            boolean r10 = r8.hasNext()     // Catch: java.lang.Throwable -> L1151
            if (r10 == 0) goto L78c
            java.lang.Object r10 = r8.next()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Node r10 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r10     // Catch: java.lang.Throwable -> L1151
            java.util.List r11 = r10.getChildren()     // Catch: java.lang.Throwable -> L1151
            java.lang.Iterable r11 = (java.lang.Iterable) r11     // Catch: java.lang.Throwable -> L1151
            r12 = 0
            java.util.ArrayList r13 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1151
            r13.<init>()     // Catch: java.lang.Throwable -> L1151
            java.util.Collection r13 = (java.util.Collection) r13     // Catch: java.lang.Throwable -> L1151
            r14 = r11
            r15 = 0
            java.util.Iterator r16 = r14.iterator()     // Catch: java.lang.Throwable -> L1151
        L574:
            boolean r17 = r16.hasNext()     // Catch: java.lang.Throwable -> L1151
            if (r17 == 0) goto L5bb
            java.lang.Object r17 = r16.next()     // Catch: java.lang.Throwable -> L1151
            r18 = r17
            r17 = r3
            r3 = r18
            r18 = r3
            com.softworks.ytlite.patcher.ManifestEditor$Node r18 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r18     // Catch: java.lang.Throwable -> L1151
            r37 = 0
            r38 = r8
            java.lang.String r8 = r18.getName()     // Catch: java.lang.Throwable -> L1151
            r40 = r11
            r39 = r14
            r14 = 6
            byte[] r11 = new byte[r14]     // Catch: java.lang.Throwable -> L1154
            r11 = {x14c2: FILL_ARRAY_DATA  , data: [18, 29, 114, 41, 77, -105} // fill-array     // Catch: java.lang.Throwable -> L1154
            r41 = r12
            r14 = 8
            byte[] r12 = new byte[r14]     // Catch: java.lang.Throwable -> L1154
            r12 = {x14ca: FILL_ARRAY_DATA  , data: [115, 126, 6, 64, 34, -7, -87, -123} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r11 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r11)     // Catch: java.lang.Throwable -> L1151
            if (r8 == 0) goto L5b0
            r13.add(r3)     // Catch: java.lang.Throwable -> L1151
        L5b0:
            r3 = r17
            r8 = r38
            r14 = r39
            r11 = r40
            r12 = r41
            goto L574
        L5bb:
            r17 = r3
            r38 = r8
            r40 = r11
            r41 = r12
            r39 = r14
            r3 = r13
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L1151
            java.lang.Iterable r3 = (java.lang.Iterable) r3     // Catch: java.lang.Throwable -> L1151
            r8 = 0
            java.util.ArrayList r11 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1151
            r11.<init>()     // Catch: java.lang.Throwable -> L1151
            java.util.Collection r11 = (java.util.Collection) r11     // Catch: java.lang.Throwable -> L1151
            r12 = r3
            r13 = 0
            r14 = r12
            r15 = 0
            java.util.Iterator r16 = r14.iterator()     // Catch: java.lang.Throwable -> L1151
        L5dc:
            boolean r18 = r16.hasNext()     // Catch: java.lang.Throwable -> L1151
            if (r18 == 0) goto L62c
            java.lang.Object r18 = r16.next()     // Catch: java.lang.Throwable -> L1151
            r37 = r18
            r39 = 0
            r40 = r37
            com.softworks.ytlite.patcher.ManifestEditor$Node r40 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r40     // Catch: java.lang.Throwable -> L1151
            r41 = r40
            r40 = 0
            r42 = r3
            r43 = r8
            r3 = 4
            byte[] r8 = new byte[r3]     // Catch: java.lang.Throwable -> L1154
            r8 = {x14d2: FILL_ARRAY_DATA  , data: [-58, 120, -64, -93} // fill-array     // Catch: java.lang.Throwable -> L1154
            r44 = r12
            r3 = 8
            byte[] r12 = new byte[r3]     // Catch: java.lang.Throwable -> L1154
            r12 = {x14d8: FILL_ARRAY_DATA  , data: [-88, 25, -83, -58, 118, 64, 57, 6} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r8, r12)     // Catch: java.lang.Throwable -> L1151
            r8 = r41
            com.softworks.ytlite.patcher.ManifestEditor$Attr r3 = r8.attr(r3, r9)     // Catch: java.lang.Throwable -> L1151
            if (r3 == 0) goto L616
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> L1151
            goto L617
        L616:
            r3 = 0
        L617:
            boolean r12 = r3 instanceof java.lang.String     // Catch: java.lang.Throwable -> L1151
            if (r12 == 0) goto L61e
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L1151
            goto L61f
        L61e:
            r3 = 0
        L61f:
            if (r3 == 0) goto L625
            r8 = 0
            r11.add(r3)     // Catch: java.lang.Throwable -> L1151
        L625:
            r3 = r42
            r8 = r43
            r12 = r44
            goto L5dc
        L62c:
            r42 = r3
            r43 = r8
            r44 = r12
            r3 = r11
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L1151
            java.util.List r8 = r10.getChildren()     // Catch: java.lang.Throwable -> L1151
            java.lang.Iterable r8 = (java.lang.Iterable) r8     // Catch: java.lang.Throwable -> L1151
            r11 = 0
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1151
            r12.<init>()     // Catch: java.lang.Throwable -> L1151
            java.util.Collection r12 = (java.util.Collection) r12     // Catch: java.lang.Throwable -> L1151
            r13 = r8
            r14 = 0
            java.util.Iterator r15 = r13.iterator()     // Catch: java.lang.Throwable -> L1151
        L64d:
            boolean r16 = r15.hasNext()     // Catch: java.lang.Throwable -> L1151
            if (r16 == 0) goto L695
            java.lang.Object r16 = r15.next()     // Catch: java.lang.Throwable -> L1151
            r18 = r16
            r16 = r8
            r8 = r18
            r18 = r8
            com.softworks.ytlite.patcher.ManifestEditor$Node r18 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r18     // Catch: java.lang.Throwable -> L1151
            r37 = 0
            r39 = r10
            java.lang.String r10 = r18.getName()     // Catch: java.lang.Throwable -> L1151
            r40 = r11
            r41 = r13
            r11 = 8
            byte[] r13 = new byte[r11]     // Catch: java.lang.Throwable -> L1154
            r13 = {x14e0: FILL_ARRAY_DATA  , data: [-24, -122, -74, 121, -35, 107, 22, -68} // fill-array     // Catch: java.lang.Throwable -> L1154
            r42 = r14
            r11 = 8
            byte[] r14 = new byte[r11]     // Catch: java.lang.Throwable -> L1154
            r14 = {x14e8: FILL_ARRAY_DATA  , data: [-117, -25, -62, 28, -70, 4, 100, -59} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r11 = com.softworks.ytlite.StringFog.decrypt(r13, r14)     // Catch: java.lang.Throwable -> L1151
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r11)     // Catch: java.lang.Throwable -> L1151
            if (r10 == 0) goto L68a
            r12.add(r8)     // Catch: java.lang.Throwable -> L1151
        L68a:
            r8 = r16
            r10 = r39
            r11 = r40
            r13 = r41
            r14 = r42
            goto L64d
        L695:
            r16 = r8
            r39 = r10
            r40 = r11
            r41 = r13
            r42 = r14
            r8 = r12
            java.util.List r8 = (java.util.List) r8     // Catch: java.lang.Throwable -> L1151
            java.lang.Iterable r8 = (java.lang.Iterable) r8     // Catch: java.lang.Throwable -> L1151
            r10 = 0
            java.util.ArrayList r11 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1151
            r11.<init>()     // Catch: java.lang.Throwable -> L1151
            java.util.Collection r11 = (java.util.Collection) r11     // Catch: java.lang.Throwable -> L1151
            r12 = r8
            r13 = 0
            r14 = r12
            r15 = 0
            java.util.Iterator r16 = r14.iterator()     // Catch: java.lang.Throwable -> L1151
        L6b6:
            boolean r18 = r16.hasNext()     // Catch: java.lang.Throwable -> L1151
            if (r18 == 0) goto L706
            java.lang.Object r18 = r16.next()     // Catch: java.lang.Throwable -> L1151
            r37 = r18
            r40 = 0
            r41 = r37
            com.softworks.ytlite.patcher.ManifestEditor$Node r41 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r41     // Catch: java.lang.Throwable -> L1151
            r42 = r41
            r41 = 0
            r43 = r8
            r44 = r10
            r8 = 4
            byte[] r10 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r10 = {x14f0: FILL_ARRAY_DATA  , data: [-93, -42, -81, 71} // fill-array     // Catch: java.lang.Throwable -> L1154
            r45 = r12
            r8 = 8
            byte[] r12 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r12 = {x14f6: FILL_ARRAY_DATA  , data: [-51, -73, -62, 34, 5, 80, -51, -45} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r10, r12)     // Catch: java.lang.Throwable -> L1151
            r10 = r42
            com.softworks.ytlite.patcher.ManifestEditor$Attr r8 = r10.attr(r8, r9)     // Catch: java.lang.Throwable -> L1151
            if (r8 == 0) goto L6f0
            java.lang.Object r8 = r8.getValue()     // Catch: java.lang.Throwable -> L1151
            goto L6f1
        L6f0:
            r8 = 0
        L6f1:
            boolean r12 = r8 instanceof java.lang.String     // Catch: java.lang.Throwable -> L1151
            if (r12 == 0) goto L6f8
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> L1151
            goto L6f9
        L6f8:
            r8 = 0
        L6f9:
            if (r8 == 0) goto L6ff
            r10 = 0
            r11.add(r8)     // Catch: java.lang.Throwable -> L1151
        L6ff:
            r8 = r43
            r10 = r44
            r12 = r45
            goto L6b6
        L706:
            r43 = r8
            r44 = r10
            r45 = r12
            r8 = r11
            java.util.List r8 = (java.util.List) r8     // Catch: java.lang.Throwable -> L1151
            boolean r10 = r3.contains(r5)     // Catch: java.lang.Throwable -> L1151
            if (r10 == 0) goto L786
            boolean r10 = r8.contains(r7)     // Catch: java.lang.Throwable -> L1151
            if (r10 == 0) goto L786
            r10 = 4
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x14fe: FILL_ARRAY_DATA  , data: [-13, 120, -18, 45} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r12 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r12 = {x1504: FILL_ARRAY_DATA  , data: [-99, 25, -125, 72, 62, -5, -111, 102} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r10 = r4.attr(r10, r9)     // Catch: java.lang.Throwable -> L1151
            if (r10 == 0) goto L73b
            java.lang.Object r10 = r10.getValue()     // Catch: java.lang.Throwable -> L1151
            goto L73c
        L73b:
            r10 = 0
        L73c:
            boolean r11 = r10 instanceof java.lang.String     // Catch: java.lang.Throwable -> L1151
            if (r11 == 0) goto L743
            java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Throwable -> L1151
            goto L744
        L743:
            r10 = 0
        L744:
            if (r10 != 0) goto L748
            r10 = r20
        L748:
            r11 = 1
            byte[] r12 = new byte[r11]     // Catch: java.lang.Throwable -> L1151
            r11 = 30
            r13 = 0
            r12[r13] = r11     // Catch: java.lang.Throwable -> L1151
            r11 = 8
            byte[] r13 = new byte[r11]     // Catch: java.lang.Throwable -> L1154
            r13 = {x150c: FILL_ARRAY_DATA  , data: [48, -83, 14, 55, -6, -6, -65, 52} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r11 = com.softworks.ytlite.StringFog.decrypt(r12, r13)     // Catch: java.lang.Throwable -> L1151
            r12 = 2
            r13 = 0
            r14 = 0
            boolean r11 = kotlin.text.StringsKt.startsWith$default(r10, r11, r13, r12, r14)     // Catch: java.lang.Throwable -> L1151
            if (r11 == 0) goto L77d
            if (r32 != 0) goto L769
            r15 = r20
            goto L76b
        L769:
            r15 = r32
        L76b:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1151
            r11.<init>()     // Catch: java.lang.Throwable -> L1151
            java.lang.StringBuilder r11 = r11.append(r15)     // Catch: java.lang.Throwable -> L1151
            java.lang.StringBuilder r11 = r11.append(r10)     // Catch: java.lang.Throwable -> L1151
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L1151
            goto L77e
        L77d:
            r11 = r10
        L77e:
            r35 = r11
            r3 = r17
            r8 = r38
            goto L554
        L786:
            r3 = r17
            r8 = r38
            goto L554
        L78c:
            r17 = r3
            r3 = r36
            goto L4df
        L792:
            r3 = 9
            byte[] r4 = new byte[r3]     // Catch: java.lang.Throwable -> L1154
            r4 = {x1514: FILL_ARRAY_DATA  , data: [-22, 119, -100, -41, 89, -11, -88, 93, -26} // fill-array     // Catch: java.lang.Throwable -> L1154
            r3 = 8
            byte[] r8 = new byte[r3]     // Catch: java.lang.Throwable -> L1154
            r8 = {x151e: FILL_ARRAY_DATA  , data: [-121, 18, -24, -74, 116, -111, -55, 41} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r4, r8)     // Catch: java.lang.Throwable -> L1151
            r4 = 0
            com.softworks.ytlite.patcher.ManifestEditor$Node r3 = r2.addChild(r4, r3)     // Catch: java.lang.Throwable -> L1151
            java.util.List r4 = r3.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r8 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r10 = 4
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1526: FILL_ARRAY_DATA  , data: [88, -107, -10, -15} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r12 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r12 = {x152c: FILL_ARRAY_DATA  , data: [54, -12, -101, -108, -82, -66, 127, 3} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            r10 = 4
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1534: FILL_ARRAY_DATA  , data: [69, -89, 61, 122} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r13 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r13 = {x153a: FILL_ARRAY_DATA  , data: [43, -58, 80, 31, -73, -128, 96, 69} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r11, r13)     // Catch: java.lang.Throwable -> L1151
            int r13 = r1.resourceId(r10)     // Catch: java.lang.Throwable -> L1151
            r14 = 3
            r10 = 8
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1542: FILL_ARRAY_DATA  , data: [-60, -109, 55, -58, 15, -44, -127, -13} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r15 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r15 = {x154a: FILL_ARRAY_DATA  , data: [-68, -86, 25, -73, 59, -6, -20, -62} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r15 = com.softworks.ytlite.StringFog.decrypt(r11, r15)     // Catch: java.lang.Throwable -> L1151
            r10 = r8
            r11 = r9
            r17 = r6
            r6 = 6
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r4.add(r8)     // Catch: java.lang.Throwable -> L1151
            java.util.List r4 = r3.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r8 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r10 = 5
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1552: FILL_ARRAY_DATA  , data: [-43, 13, 89, -77, -10} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r12 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r12 = {x155a: FILL_ARRAY_DATA  , data: [-93, 108, 53, -58, -109, 46, 121, 44} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            r10 = 5
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1562: FILL_ARRAY_DATA  , data: [57, 18, -25, -92, -58} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r13 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r13 = {x156a: FILL_ARRAY_DATA  , data: [79, 115, -117, -47, -93, -3, 83, -117} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r11, r13)     // Catch: java.lang.Throwable -> L1151
            int r13 = r1.resourceId(r10)     // Catch: java.lang.Throwable -> L1151
            r14 = 3
            r10 = r8
            r11 = r9
            r15 = r35
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r4.add(r8)     // Catch: java.lang.Throwable -> L1151
            java.util.List r4 = r2.getChildren()     // Catch: java.lang.Throwable -> L1151
            java.lang.Iterable r4 = (java.lang.Iterable) r4     // Catch: java.lang.Throwable -> L1151
            r8 = 0
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1151
            r10.<init>()     // Catch: java.lang.Throwable -> L1151
            java.util.Collection r10 = (java.util.Collection) r10     // Catch: java.lang.Throwable -> L1151
            r11 = r4
            r12 = 0
            java.util.Iterator r13 = r11.iterator()     // Catch: java.lang.Throwable -> L1151
        L83e:
            boolean r14 = r13.hasNext()     // Catch: java.lang.Throwable -> L1151
            if (r14 == 0) goto L87a
            java.lang.Object r14 = r13.next()     // Catch: java.lang.Throwable -> L1151
            r15 = r14
            com.softworks.ytlite.patcher.ManifestEditor$Node r15 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r15     // Catch: java.lang.Throwable -> L1151
            r18 = 0
            java.lang.String r6 = r15.getName()     // Catch: java.lang.Throwable -> L1151
            r20 = r3
            r36 = r4
            r3 = 8
            byte[] r4 = new byte[r3]     // Catch: java.lang.Throwable -> L1154
            r4 = {x1572: FILL_ARRAY_DATA  , data: [87, 76, -78, 4, -116, 114, 109, -103} // fill-array     // Catch: java.lang.Throwable -> L1154
            r37 = r8
            r3 = 8
            byte[] r8 = new byte[r3]     // Catch: java.lang.Throwable -> L1154
            r8 = {x157a: FILL_ARRAY_DATA  , data: [54, 47, -58, 109, -6, 27, 25, -32} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r4, r8)     // Catch: java.lang.Throwable -> L1151
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r3)     // Catch: java.lang.Throwable -> L1151
            if (r3 == 0) goto L872
            r10.add(r14)     // Catch: java.lang.Throwable -> L1151
        L872:
            r3 = r20
            r4 = r36
            r8 = r37
            r6 = 6
            goto L83e
        L87a:
            r20 = r3
            r36 = r4
            r37 = r8
            r3 = r10
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L1151
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L1151
        L888:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L1151
            if (r4 == 0) goto Lad2
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Node r4 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r4     // Catch: java.lang.Throwable -> L1151
            java.util.List r6 = r4.getChildren()     // Catch: java.lang.Throwable -> L1151
            java.lang.Iterable r6 = (java.lang.Iterable) r6     // Catch: java.lang.Throwable -> L1151
            r8 = 0
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1151
            r10.<init>()     // Catch: java.lang.Throwable -> L1151
            java.util.Collection r10 = (java.util.Collection) r10     // Catch: java.lang.Throwable -> L1151
            r11 = r6
            r12 = 0
            java.util.Iterator r13 = r11.iterator()     // Catch: java.lang.Throwable -> L1151
        L8a8:
            boolean r14 = r13.hasNext()     // Catch: java.lang.Throwable -> L1151
            if (r14 == 0) goto L8e7
            java.lang.Object r14 = r13.next()     // Catch: java.lang.Throwable -> L1151
            r15 = r14
            com.softworks.ytlite.patcher.ManifestEditor$Node r15 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r15     // Catch: java.lang.Throwable -> L1151
            r18 = 0
            r36 = r3
            java.lang.String r3 = r15.getName()     // Catch: java.lang.Throwable -> L1151
            r37 = r6
            r38 = r8
            r6 = 13
            byte[] r8 = new byte[r6]     // Catch: java.lang.Throwable -> L1154
            r8 = {x1582: FILL_ARRAY_DATA  , data: [77, -116, 75, 7, -15, -65, 91, 82, 77, -114, 75, 7, -19} // fill-array     // Catch: java.lang.Throwable -> L1154
            r39 = r11
            r6 = 8
            byte[] r11 = new byte[r6]     // Catch: java.lang.Throwable -> L1154
            r11 = {x158e: FILL_ARRAY_DATA  , data: [36, -30, 63, 98, -97, -53, 118, 52} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r8, r11)     // Catch: java.lang.Throwable -> L1151
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r6)     // Catch: java.lang.Throwable -> L1151
            if (r3 == 0) goto L8de
            r10.add(r14)     // Catch: java.lang.Throwable -> L1151
        L8de:
            r3 = r36
            r6 = r37
            r8 = r38
            r11 = r39
            goto L8a8
        L8e7:
            r36 = r3
            r37 = r6
            r38 = r8
            r39 = r11
            r3 = r10
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L1151
            java.util.Iterator r6 = r3.iterator()     // Catch: java.lang.Throwable -> L1151
        L8f8:
            boolean r8 = r6.hasNext()     // Catch: java.lang.Throwable -> L1151
            if (r8 == 0) goto Lacc
            java.lang.Object r8 = r6.next()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Node r8 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r8     // Catch: java.lang.Throwable -> L1151
            java.util.List r10 = r8.getChildren()     // Catch: java.lang.Throwable -> L1151
            java.lang.Iterable r10 = (java.lang.Iterable) r10     // Catch: java.lang.Throwable -> L1151
            r11 = 0
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1151
            r12.<init>()     // Catch: java.lang.Throwable -> L1151
            java.util.Collection r12 = (java.util.Collection) r12     // Catch: java.lang.Throwable -> L1151
            r13 = r10
            r14 = 0
            java.util.Iterator r15 = r13.iterator()     // Catch: java.lang.Throwable -> L1151
        L918:
            boolean r18 = r15.hasNext()     // Catch: java.lang.Throwable -> L1151
            if (r18 == 0) goto L95f
            java.lang.Object r18 = r15.next()     // Catch: java.lang.Throwable -> L1151
            r37 = r18
            r18 = r3
            r3 = r37
            r37 = r3
            com.softworks.ytlite.patcher.ManifestEditor$Node r37 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r37     // Catch: java.lang.Throwable -> L1151
            r38 = 0
            r39 = r6
            java.lang.String r6 = r37.getName()     // Catch: java.lang.Throwable -> L1151
            r40 = r10
            r41 = r11
            r10 = 6
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1596: FILL_ARRAY_DATA  , data: [-17, -44, -10, -60, 2, 87} // fill-array     // Catch: java.lang.Throwable -> L1154
            r42 = r13
            r10 = 8
            byte[] r13 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r13 = {x159e: FILL_ARRAY_DATA  , data: [-114, -73, -126, -83, 109, 57, 39, 54} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r11, r13)     // Catch: java.lang.Throwable -> L1151
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r10)     // Catch: java.lang.Throwable -> L1151
            if (r6 == 0) goto L954
            r12.add(r3)     // Catch: java.lang.Throwable -> L1151
        L954:
            r3 = r18
            r6 = r39
            r10 = r40
            r11 = r41
            r13 = r42
            goto L918
        L95f:
            r18 = r3
            r39 = r6
            r40 = r10
            r41 = r11
            r42 = r13
            r3 = r12
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L1151
            java.lang.Iterable r3 = (java.lang.Iterable) r3     // Catch: java.lang.Throwable -> L1151
            r6 = 0
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1151
            r10.<init>()     // Catch: java.lang.Throwable -> L1151
            java.util.Collection r10 = (java.util.Collection) r10     // Catch: java.lang.Throwable -> L1151
            r11 = r3
            r12 = 0
            r13 = r11
            r14 = 0
            java.util.Iterator r15 = r13.iterator()     // Catch: java.lang.Throwable -> L1151
        L980:
            boolean r37 = r15.hasNext()     // Catch: java.lang.Throwable -> L1151
            if (r37 == 0) goto L9d0
            java.lang.Object r37 = r15.next()     // Catch: java.lang.Throwable -> L1151
            r38 = r37
            r40 = 0
            r41 = r38
            com.softworks.ytlite.patcher.ManifestEditor$Node r41 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r41     // Catch: java.lang.Throwable -> L1151
            r42 = r41
            r41 = 0
            r43 = r3
            r44 = r6
            r3 = 4
            byte[] r6 = new byte[r3]     // Catch: java.lang.Throwable -> L1154
            r6 = {x15a6: FILL_ARRAY_DATA  , data: [-41, 48, 111, 63} // fill-array     // Catch: java.lang.Throwable -> L1154
            r45 = r11
            r3 = 8
            byte[] r11 = new byte[r3]     // Catch: java.lang.Throwable -> L1154
            r11 = {x15ac: FILL_ARRAY_DATA  , data: [-71, 81, 2, 90, 96, -90, -86, 117} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r6, r11)     // Catch: java.lang.Throwable -> L1151
            r6 = r42
            com.softworks.ytlite.patcher.ManifestEditor$Attr r3 = r6.attr(r3, r9)     // Catch: java.lang.Throwable -> L1151
            if (r3 == 0) goto L9ba
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> L1151
            goto L9bb
        L9ba:
            r3 = 0
        L9bb:
            boolean r11 = r3 instanceof java.lang.String     // Catch: java.lang.Throwable -> L1151
            if (r11 == 0) goto L9c2
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L1151
            goto L9c3
        L9c2:
            r3 = 0
        L9c3:
            if (r3 == 0) goto L9c9
            r6 = 0
            r10.add(r3)     // Catch: java.lang.Throwable -> L1151
        L9c9:
            r3 = r43
            r6 = r44
            r11 = r45
            goto L980
        L9d0:
            r43 = r3
            r44 = r6
            r45 = r11
            r3 = r10
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L1151
            java.util.List r6 = r8.getChildren()     // Catch: java.lang.Throwable -> L1151
            java.lang.Iterable r6 = (java.lang.Iterable) r6     // Catch: java.lang.Throwable -> L1151
            r10 = 0
            java.util.ArrayList r11 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1151
            r11.<init>()     // Catch: java.lang.Throwable -> L1151
            java.util.Collection r11 = (java.util.Collection) r11     // Catch: java.lang.Throwable -> L1151
            r12 = r6
            r13 = 0
            java.util.Iterator r14 = r12.iterator()     // Catch: java.lang.Throwable -> L1151
        L9f1:
            boolean r15 = r14.hasNext()     // Catch: java.lang.Throwable -> L1151
            if (r15 == 0) goto La31
            java.lang.Object r15 = r14.next()     // Catch: java.lang.Throwable -> L1151
            r37 = r15
            com.softworks.ytlite.patcher.ManifestEditor$Node r37 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r37     // Catch: java.lang.Throwable -> L1151
            r38 = 0
            r40 = r6
            java.lang.String r6 = r37.getName()     // Catch: java.lang.Throwable -> L1151
            r41 = r10
            r42 = r12
            r10 = 8
            byte[] r12 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r12 = {x15b4: FILL_ARRAY_DATA  , data: [84, -121, 122, -12, 64, 69, 35, 70} // fill-array     // Catch: java.lang.Throwable -> L1154
            r43 = r13
            r10 = 8
            byte[] r13 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r13 = {x15bc: FILL_ARRAY_DATA  , data: [55, -26, 14, -111, 39, 42, 81, 63} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r12, r13)     // Catch: java.lang.Throwable -> L1151
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r10)     // Catch: java.lang.Throwable -> L1151
            if (r6 == 0) goto La28
            r11.add(r15)     // Catch: java.lang.Throwable -> L1151
        La28:
            r6 = r40
            r10 = r41
            r12 = r42
            r13 = r43
            goto L9f1
        La31:
            r40 = r6
            r41 = r10
            r42 = r12
            r43 = r13
            r6 = r11
            java.util.List r6 = (java.util.List) r6     // Catch: java.lang.Throwable -> L1151
            java.lang.Iterable r6 = (java.lang.Iterable) r6     // Catch: java.lang.Throwable -> L1151
            r10 = 0
            java.util.ArrayList r11 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1151
            r11.<init>()     // Catch: java.lang.Throwable -> L1151
            java.util.Collection r11 = (java.util.Collection) r11     // Catch: java.lang.Throwable -> L1151
            r12 = r6
            r13 = 0
            r14 = r12
            r15 = 0
            java.util.Iterator r37 = r14.iterator()     // Catch: java.lang.Throwable -> L1151
        La50:
            boolean r38 = r37.hasNext()     // Catch: java.lang.Throwable -> L1151
            if (r38 == 0) goto Laa0
            java.lang.Object r38 = r37.next()     // Catch: java.lang.Throwable -> L1151
            r40 = r38
            r41 = 0
            r42 = r40
            com.softworks.ytlite.patcher.ManifestEditor$Node r42 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r42     // Catch: java.lang.Throwable -> L1151
            r43 = r42
            r42 = 0
            r44 = r6
            r45 = r10
            r6 = 4
            byte[] r10 = new byte[r6]     // Catch: java.lang.Throwable -> L1154
            r10 = {x15c4: FILL_ARRAY_DATA  , data: [-68, 12, 81, -63} // fill-array     // Catch: java.lang.Throwable -> L1154
            r46 = r12
            r6 = 8
            byte[] r12 = new byte[r6]     // Catch: java.lang.Throwable -> L1154
            r12 = {x15ca: FILL_ARRAY_DATA  , data: [-46, 109, 60, -92, -18, 71, -54, 105} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r10, r12)     // Catch: java.lang.Throwable -> L1151
            r10 = r43
            com.softworks.ytlite.patcher.ManifestEditor$Attr r6 = r10.attr(r6, r9)     // Catch: java.lang.Throwable -> L1151
            if (r6 == 0) goto La8a
            java.lang.Object r6 = r6.getValue()     // Catch: java.lang.Throwable -> L1151
            goto La8b
        La8a:
            r6 = 0
        La8b:
            boolean r12 = r6 instanceof java.lang.String     // Catch: java.lang.Throwable -> L1151
            if (r12 == 0) goto La92
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L1151
            goto La93
        La92:
            r6 = 0
        La93:
            if (r6 == 0) goto La99
            r10 = 0
            r11.add(r6)     // Catch: java.lang.Throwable -> L1151
        La99:
            r6 = r44
            r10 = r45
            r12 = r46
            goto La50
        Laa0:
            r44 = r6
            r45 = r10
            r46 = r12
            r6 = r11
            java.util.List r6 = (java.util.List) r6     // Catch: java.lang.Throwable -> L1151
            boolean r10 = r3.contains(r5)     // Catch: java.lang.Throwable -> L1151
            if (r10 == 0) goto Lac6
            boolean r10 = r6.contains(r7)     // Catch: java.lang.Throwable -> L1151
            if (r10 == 0) goto Lac6
            java.util.List r10 = r4.getChildren()     // Catch: java.lang.Throwable -> L1151
            r10.remove(r8)     // Catch: java.lang.Throwable -> L1151
            r3 = r18
            r6 = r39
            goto L8f8
        Lac6:
            r3 = r18
            r6 = r39
            goto L8f8
        Lacc:
            r18 = r3
            r3 = r36
            goto L888
        Lad2:
            r3 = 8
            byte[] r4 = new byte[r3]     // Catch: java.lang.Throwable -> L1154
            r4 = {x15d2: FILL_ARRAY_DATA  , data: [59, 12, -10, -72, 60, -113, 97, 66} // fill-array     // Catch: java.lang.Throwable -> L1154
            r3 = 8
            byte[] r6 = new byte[r3]     // Catch: java.lang.Throwable -> L1154
            r6 = {x15da: FILL_ARRAY_DATA  , data: [90, 111, -126, -47, 74, -26, 21, 59} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r4, r6)     // Catch: java.lang.Throwable -> L1151
            r4 = 0
            com.softworks.ytlite.patcher.ManifestEditor$Node r3 = r2.addChild(r4, r3)     // Catch: java.lang.Throwable -> L1151
            java.util.List r4 = r3.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r6 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r8 = 4
            byte[] r10 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r10 = {x15e2: FILL_ARRAY_DATA  , data: [-21, 116, 92, 114} // fill-array     // Catch: java.lang.Throwable -> L1154
            r8 = 8
            byte[] r11 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r11 = {x15e8: FILL_ARRAY_DATA  , data: [-123, 21, 49, 23, -45, 91, 103, 57} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r10, r11)     // Catch: java.lang.Throwable -> L1151
            r8 = 4
            byte[] r10 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r10 = {x15f0: FILL_ARRAY_DATA  , data: [-60, -88, 106, 55} // fill-array     // Catch: java.lang.Throwable -> L1154
            r8 = 8
            byte[] r11 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r11 = {x15f6: FILL_ARRAY_DATA  , data: [-86, -55, 7, 82, 63, 34, -127, 114} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r10, r11)     // Catch: java.lang.Throwable -> L1151
            int r13 = r1.resourceId(r8)     // Catch: java.lang.Throwable -> L1151
            r14 = 3
            r8 = 7
            byte[] r10 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r10 = {x15fe: FILL_ARRAY_DATA  , data: [-81, 86, 70, 16, 66, -7, -107} // fill-array     // Catch: java.lang.Throwable -> L1154
            r8 = 8
            byte[] r11 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1606: FILL_ARRAY_DATA  , data: [-41, 111, 104, 97, 118, -41, -12, 26} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r15 = com.softworks.ytlite.StringFog.decrypt(r10, r11)     // Catch: java.lang.Throwable -> L1151
            r10 = r6
            r11 = r9
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r4.add(r6)     // Catch: java.lang.Throwable -> L1151
            java.util.List r4 = r3.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r6 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r8 = 8
            byte[] r10 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r10 = {x160e: FILL_ARRAY_DATA  , data: [-52, 24, -122, -120, -21, -3, 52, 118} // fill-array     // Catch: java.lang.Throwable -> L1154
            r8 = 8
            byte[] r11 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1616: FILL_ARRAY_DATA  , data: [-87, 96, -10, -25, -103, -119, 81, 18} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r10, r11)     // Catch: java.lang.Throwable -> L1151
            r8 = 8
            byte[] r10 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r10 = {x161e: FILL_ARRAY_DATA  , data: [-97, -47, 102, 68, -52, 18, -3, 12} // fill-array     // Catch: java.lang.Throwable -> L1154
            r8 = 8
            byte[] r11 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1626: FILL_ARRAY_DATA  , data: [-6, -87, 22, 43, -66, 102, -104, 104} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r10, r11)     // Catch: java.lang.Throwable -> L1151
            int r13 = r1.resourceId(r8)     // Catch: java.lang.Throwable -> L1151
            r14 = 18
            r8 = 1
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r8)     // Catch: java.lang.Throwable -> L1151
            r10 = r6
            r11 = r9
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r4.add(r6)     // Catch: java.lang.Throwable -> L1151
            r4 = 13
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r4 = {x162e: FILL_ARRAY_DATA  , data: [-23, 105, -57, -49, -62, -1, 78, -45, -23, 107, -57, -49, -34} // fill-array     // Catch: java.lang.Throwable -> L1154
            r6 = 8
            byte[] r8 = new byte[r6]     // Catch: java.lang.Throwable -> L1154
            r8 = {x163a: FILL_ARRAY_DATA  , data: [-128, 7, -77, -86, -84, -117, 99, -75} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r8)     // Catch: java.lang.Throwable -> L1151
            r6 = 0
            com.softworks.ytlite.patcher.ManifestEditor$Node r4 = r3.addChild(r6, r4)     // Catch: java.lang.Throwable -> L1151
            java.util.List r6 = r4.getChildren()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Node r8 = r1.actionNode(r9, r5)     // Catch: java.lang.Throwable -> L1151
            r6.add(r8)     // Catch: java.lang.Throwable -> L1151
            java.util.List r6 = r4.getChildren()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Node r8 = r1.categoryNode(r9, r7)     // Catch: java.lang.Throwable -> L1151
            r6.add(r8)     // Catch: java.lang.Throwable -> L1151
            java.util.List r6 = r4.getChildren()     // Catch: java.lang.Throwable -> L1151
            r8 = 31
            byte[] r8 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r8 = {x1642: FILL_ARRAY_DATA  , data: [33, 72, 17, -46, 75, 11, -88, 65, 41, 72, 1, -59, 74, 22, -30, 12, 33, 82, 16, -57, 75, 16, -75, 65, 4, 99, 51, -31, 113, 46, -104} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1656: FILL_ARRAY_DATA  , data: [64, 38, 117, -96, 36, 98, -52, 111} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r8, r11)     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Node r8 = r1.categoryNode(r9, r8)     // Catch: java.lang.Throwable -> L1151
            r6.add(r8)     // Catch: java.lang.Throwable -> L1151
            r6 = 8
            byte[] r8 = new byte[r6]     // Catch: java.lang.Throwable -> L1154
            r8 = {x165e: FILL_ARRAY_DATA  , data: [25, 54, 66, 29, 68, -59, 67, -1} // fill-array     // Catch: java.lang.Throwable -> L1154
            r6 = 8
            byte[] r10 = new byte[r6]     // Catch: java.lang.Throwable -> L1154
            r10 = {x1666: FILL_ARRAY_DATA  , data: [120, 85, 54, 116, 50, -84, 55, -122} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r8, r10)     // Catch: java.lang.Throwable -> L1151
            r8 = 0
            com.softworks.ytlite.patcher.ManifestEditor$Node r6 = r2.addChild(r8, r6)     // Catch: java.lang.Throwable -> L1151
            java.util.List r8 = r6.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r15 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r10 = 4
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x166e: FILL_ARRAY_DATA  , data: [-28, -91, -81, 111} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r12 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r12 = {x1674: FILL_ARRAY_DATA  , data: [-118, -60, -62, 10, 94, 57, 80, -14} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            r10 = 4
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x167c: FILL_ARRAY_DATA  , data: [-31, 13, 7, -102} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r13 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r13 = {x1682: FILL_ARRAY_DATA  , data: [-113, 108, 106, -1, -123, -103, 85, -44} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r11, r13)     // Catch: java.lang.Throwable -> L1151
            int r13 = r1.resourceId(r10)     // Catch: java.lang.Throwable -> L1151
            r10 = 7
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x168a: FILL_ARRAY_DATA  , data: [-62, 65, -23, -98, 119, 91, -102} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r14 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r14 = {x1692: FILL_ARRAY_DATA  , data: [-70, 120, -57, -17, 67, 117, -8, -6} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r18 = com.softworks.ytlite.StringFog.decrypt(r11, r14)     // Catch: java.lang.Throwable -> L1151
            r10 = r15
            r11 = r9
            r14 = 3
            r16 = r3
            r3 = r15
            r15 = r18
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r8.add(r3)     // Catch: java.lang.Throwable -> L1151
            java.util.List r3 = r6.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r8 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r10 = 8
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x169a: FILL_ARRAY_DATA  , data: [-117, -66, 85, -5, 53, 100, -126, -104} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r12 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r12 = {x16a2: FILL_ARRAY_DATA  , data: [-18, -58, 37, -108, 71, 16, -25, -4} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            r10 = 8
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x16aa: FILL_ARRAY_DATA  , data: [-92, -83, 107, 84, 27, -7, 102, 27} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r13 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r13 = {x16b2: FILL_ARRAY_DATA  , data: [-63, -43, 27, 59, 105, -115, 3, 127} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r11, r13)     // Catch: java.lang.Throwable -> L1151
            int r13 = r1.resourceId(r10)     // Catch: java.lang.Throwable -> L1151
            r14 = 18
            r10 = 1
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r10)     // Catch: java.lang.Throwable -> L1151
            r10 = r8
            r11 = r9
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r3.add(r8)     // Catch: java.lang.Throwable -> L1151
            r3 = 9
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L1154
            r3 = {x16ba: FILL_ARRAY_DATA  , data: [43, 103, 100, 17, 121, 69, -12, 22, 39} // fill-array     // Catch: java.lang.Throwable -> L1154
            r8 = 8
            byte[] r10 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r10 = {x16c4: FILL_ARRAY_DATA  , data: [70, 2, 16, 112, 84, 33, -107, 98} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r10)     // Catch: java.lang.Throwable -> L1151
            r8 = 0
            com.softworks.ytlite.patcher.ManifestEditor$Node r3 = r6.addChild(r8, r3)     // Catch: java.lang.Throwable -> L1151
            java.util.List r8 = r3.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r15 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r10 = 4
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x16cc: FILL_ARRAY_DATA  , data: [-108, 21, 56, 124} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r12 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r12 = {x16d2: FILL_ARRAY_DATA  , data: [-6, 116, 85, 25, -5, 127, -33, -18} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            r10 = 4
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x16da: FILL_ARRAY_DATA  , data: [25, 64, 71, -52} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r13 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r13 = {x16e0: FILL_ARRAY_DATA  , data: [119, 33, 42, -87, -118, -73, 75, 4} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r11, r13)     // Catch: java.lang.Throwable -> L1151
            int r13 = r1.resourceId(r10)     // Catch: java.lang.Throwable -> L1151
            r10 = 8
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x16e8: FILL_ARRAY_DATA  , data: [88, 54, 122, 43, -96, 117, -50, -49} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r14 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r14 = {x16f0: FILL_ARRAY_DATA  , data: [32, 15, 84, 90, -108, 91, -93, -3} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r27 = com.softworks.ytlite.StringFog.decrypt(r11, r14)     // Catch: java.lang.Throwable -> L1151
            r10 = r15
            r11 = r9
            r14 = 3
            r18 = r4
            r4 = r15
            r15 = r27
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r8.add(r4)     // Catch: java.lang.Throwable -> L1151
            java.util.List r4 = r3.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r8 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r10 = 5
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x16f8: FILL_ARRAY_DATA  , data: [-21, -47, 40, 24, -77} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r12 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r12 = {x1700: FILL_ARRAY_DATA  , data: [-99, -80, 68, 109, -42, -50, 121, -60} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            r10 = 5
            byte[] r10 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r10 = {x1708: FILL_ARRAY_DATA  , data: [-4, -17, 0, 94, 25} // fill-array     // Catch: java.lang.Throwable -> L1154
            r11 = 8
            byte[] r13 = new byte[r11]     // Catch: java.lang.Throwable -> L1154
            r13 = {x1710: FILL_ARRAY_DATA  , data: [-118, -114, 108, 43, 124, 100, 31, 76} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r13)     // Catch: java.lang.Throwable -> L1151
            int r13 = r1.resourceId(r10)     // Catch: java.lang.Throwable -> L1151
            r14 = 3
            r10 = r8
            r11 = r9
            r15 = r35
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r4.add(r8)     // Catch: java.lang.Throwable -> L1151
            r4 = 8
            byte[] r8 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r8 = {x1718: FILL_ARRAY_DATA  , data: [-99, 50, -10, -74, -29, 113, 124, -110} // fill-array     // Catch: java.lang.Throwable -> L1154
            r4 = 8
            byte[] r10 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r10 = {x1720: FILL_ARRAY_DATA  , data: [-4, 81, -126, -33, -107, 24, 8, -21} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r8, r10)     // Catch: java.lang.Throwable -> L1151
            r8 = 0
            com.softworks.ytlite.patcher.ManifestEditor$Node r4 = r2.addChild(r8, r4)     // Catch: java.lang.Throwable -> L1151
            java.util.List r8 = r4.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r15 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r10 = 4
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1728: FILL_ARRAY_DATA  , data: [-121, 10, -53, 62} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r12 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r12 = {x172e: FILL_ARRAY_DATA  , data: [-23, 107, -90, 91, 74, -50, -14, -3} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            r10 = 4
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1736: FILL_ARRAY_DATA  , data: [64, 72, 82, -37} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r13 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r13 = {x173c: FILL_ARRAY_DATA  , data: [46, 41, 63, -66, -48, 112, -66, 55} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r11, r13)     // Catch: java.lang.Throwable -> L1151
            int r13 = r1.resourceId(r10)     // Catch: java.lang.Throwable -> L1151
            r10 = 7
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1744: FILL_ARRAY_DATA  , data: [109, -17, -69, -89, -48, 18, 12} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r14 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r14 = {x174c: FILL_ARRAY_DATA  , data: [21, -42, -107, -42, -28, 60, 111, -88} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r36 = com.softworks.ytlite.StringFog.decrypt(r11, r14)     // Catch: java.lang.Throwable -> L1151
            r10 = r15
            r11 = r9
            r14 = 3
            r27 = r3
            r3 = r15
            r15 = r36
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r8.add(r3)     // Catch: java.lang.Throwable -> L1151
            java.util.List r3 = r4.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r8 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r10 = 8
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1754: FILL_ARRAY_DATA  , data: [23, 2, -116, 40, 9, -79, -78, -13} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r12 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r12 = {x175c: FILL_ARRAY_DATA  , data: [114, 122, -4, 71, 123, -59, -41, -105} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            r10 = 8
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1764: FILL_ARRAY_DATA  , data: [111, 31, 75, 46, -79, -16, 68, 23} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r13 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r13 = {x176c: FILL_ARRAY_DATA  , data: [10, 103, 59, 65, -61, -124, 33, 115} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r11, r13)     // Catch: java.lang.Throwable -> L1151
            int r13 = r1.resourceId(r10)     // Catch: java.lang.Throwable -> L1151
            r14 = 18
            r10 = 1
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r10)     // Catch: java.lang.Throwable -> L1151
            r10 = r8
            r11 = r9
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r3.add(r8)     // Catch: java.lang.Throwable -> L1151
            r3 = 7
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L1154
            r3 = {x1774: FILL_ARRAY_DATA  , data: [58, -50, 45, -4, -34, 96, 124} // fill-array     // Catch: java.lang.Throwable -> L1154
            r8 = 8
            byte[] r10 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r10 = {x177c: FILL_ARRAY_DATA  , data: [73, -85, 95, -118, -73, 3, 25, 27} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r10)     // Catch: java.lang.Throwable -> L1151
            r8 = 0
            com.softworks.ytlite.patcher.ManifestEditor$Node r3 = r2.addChild(r8, r3)     // Catch: java.lang.Throwable -> L1151
            java.util.List r8 = r3.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r15 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r10 = 4
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1784: FILL_ARRAY_DATA  , data: [86, 74, -114, -121} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r12 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r12 = {x178a: FILL_ARRAY_DATA  , data: [56, 43, -29, -30, -48, -10, 5, 43} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            r10 = 4
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1792: FILL_ARRAY_DATA  , data: [108, 126, -17, -53} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r13 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r13 = {x1798: FILL_ARRAY_DATA  , data: [2, 31, -126, -82, 106, -124, -54, 117} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r11, r13)     // Catch: java.lang.Throwable -> L1151
            int r13 = r1.resourceId(r10)     // Catch: java.lang.Throwable -> L1151
            r11 = 22
            byte[] r10 = new byte[r11]     // Catch: java.lang.Throwable -> L1154
            r10 = {x17a0: FILL_ARRAY_DATA  , data: [53, 37, -113, 127, -97, 67, -115, 124, 33, 37, -112, 58, -97, 2, -110, 124, 58, 35, -106, 52, -62, 73} // fill-array     // Catch: java.lang.Throwable -> L1154
            r11 = 8
            byte[] r14 = new byte[r11]     // Catch: java.lang.Throwable -> L1154
            r14 = {x17b0: FILL_ARRAY_DATA  , data: [86, 74, -30, 81, -20, 44, -21, 8} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r37 = com.softworks.ytlite.StringFog.decrypt(r10, r14)     // Catch: java.lang.Throwable -> L1151
            r10 = r15
            r14 = 22
            r11 = r9
            r31 = r4
            r4 = r14
            r14 = 3
            r4 = r15
            r15 = r37
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r8.add(r4)     // Catch: java.lang.Throwable -> L1151
            java.util.List r4 = r3.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r8 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r10 = 8
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x17b8: FILL_ARRAY_DATA  , data: [96, 60, 36, 21, -44, -68, -74, -115} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r12 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r12 = {x17c0: FILL_ARRAY_DATA  , data: [5, 68, 84, 122, -90, -56, -45, -23} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            r10 = 8
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x17c8: FILL_ARRAY_DATA  , data: [95, -22, 93, 81, 75, 95, -104, -1} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r13 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r13 = {x17d0: FILL_ARRAY_DATA  , data: [58, -110, 45, 62, 57, 43, -3, -101} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r11, r13)     // Catch: java.lang.Throwable -> L1151
            int r13 = r1.resourceId(r10)     // Catch: java.lang.Throwable -> L1151
            r14 = 18
            r10 = 0
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r10)     // Catch: java.lang.Throwable -> L1151
            r10 = r8
            r11 = r9
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r4.add(r8)     // Catch: java.lang.Throwable -> L1151
            java.util.List r4 = r3.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r8 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r10 = 21
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x17d8: FILL_ARRAY_DATA  , data: [-124, 105, -16, -103, -66, -29, -18, -56, -116, 98, -47, -103, -85, -25, -24, -34, -121, 82, -5, -116, -68} // fill-array     // Catch: java.lang.Throwable -> L1154
            r12 = 8
            byte[] r13 = new byte[r12]     // Catch: java.lang.Throwable -> L1154
            r13 = {x17e8: FILL_ARRAY_DATA  , data: [-30, 6, -126, -4, -39, -111, -127, -67} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r11, r13)     // Catch: java.lang.Throwable -> L1151
            byte[] r10 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r10 = {x17f0: FILL_ARRAY_DATA  , data: [-65, 13, -7, -57, -69, -68, 43, 27, -73, 6, -40, -57, -82, -72, 45, 13, -68, 54, -14, -46, -71} // fill-array     // Catch: java.lang.Throwable -> L1154
            r11 = 8
            byte[] r13 = new byte[r11]     // Catch: java.lang.Throwable -> L1154
            r13 = {x1800: FILL_ARRAY_DATA  , data: [-39, 98, -117, -94, -36, -50, 68, 110} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r13)     // Catch: java.lang.Throwable -> L1151
            int r13 = r1.resourceId(r10)     // Catch: java.lang.Throwable -> L1151
            r14 = 17
            r10 = 1
            java.lang.Integer r15 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L1151
            r10 = r8
            r11 = r9
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r4.add(r8)     // Catch: java.lang.Throwable -> L1151
            java.util.List r4 = r3.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r8 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r10 = 12
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1808: FILL_ARRAY_DATA  , data: [72, 65, 38, 1, -84, 59, -63, -1, 111, 84, 58, 26} // fill-array     // Catch: java.lang.Throwable -> L1154
            r12 = 8
            byte[] r13 = new byte[r12]     // Catch: java.lang.Throwable -> L1154
            r13 = {x1812: FILL_ARRAY_DATA  , data: [59, 53, 73, 113, -5, 82, -75, -105} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r11, r13)     // Catch: java.lang.Throwable -> L1151
            byte[] r10 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r10 = {x181a: FILL_ARRAY_DATA  , data: [-7, 18, -41, -102, -82, -96, -48, 25, -34, 7, -53, -127} // fill-array     // Catch: java.lang.Throwable -> L1154
            r11 = 8
            byte[] r13 = new byte[r11]     // Catch: java.lang.Throwable -> L1154
            r13 = {x1824: FILL_ARRAY_DATA  , data: [-118, 102, -72, -22, -7, -55, -92, 113} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r13)     // Catch: java.lang.Throwable -> L1151
            int r13 = r1.resourceId(r10)     // Catch: java.lang.Throwable -> L1151
            r14 = 18
            r10 = 0
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r10)     // Catch: java.lang.Throwable -> L1151
            r10 = r8
            r11 = r9
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r4.add(r8)     // Catch: java.lang.Throwable -> L1151
            r4 = 8
            byte[] r8 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r8 = {x182c: FILL_ARRAY_DATA  , data: [38, -121, 17, 12, -22, 56, -37, -18} // fill-array     // Catch: java.lang.Throwable -> L1154
            r4 = 8
            byte[] r10 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r10 = {x1834: FILL_ARRAY_DATA  , data: [84, -30, 114, 105, -125, 78, -66, -100} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r8, r10)     // Catch: java.lang.Throwable -> L1151
            r8 = 0
            com.softworks.ytlite.patcher.ManifestEditor$Node r4 = r2.addChild(r8, r4)     // Catch: java.lang.Throwable -> L1151
            java.util.List r8 = r4.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r15 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r10 = 4
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x183c: FILL_ARRAY_DATA  , data: [10, 99, -60, 82} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r12 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r12 = {x1842: FILL_ARRAY_DATA  , data: [100, 2, -87, 55, -17, 100, -77, -102} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            r10 = 4
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x184a: FILL_ARRAY_DATA  , data: [-124, 96, 93, 101} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r13 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r13 = {x1850: FILL_ARRAY_DATA  , data: [-22, 1, 48, 0, 115, 1, 53, 104} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r11, r13)     // Catch: java.lang.Throwable -> L1151
            int r13 = r1.resourceId(r10)     // Catch: java.lang.Throwable -> L1151
            r10 = 22
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1858: FILL_ARRAY_DATA  , data: [-89, 1, 106, 19, 119, -50, -118, 79, -77, 1, 117, 86, 119, -113, -107, 79, -88, 7, 115, 88, 42, -57} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r14 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r14 = {x1868: FILL_ARRAY_DATA  , data: [-60, 110, 7, 61, 4, -95, -20, 59} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r38 = com.softworks.ytlite.StringFog.decrypt(r11, r14)     // Catch: java.lang.Throwable -> L1151
            r10 = r15
            r11 = r9
            r14 = 3
            r37 = r3
            r3 = r15
            r15 = r38
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r8.add(r3)     // Catch: java.lang.Throwable -> L1151
            java.util.List r3 = r4.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r8 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r10 = 8
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1870: FILL_ARRAY_DATA  , data: [-6, 81, -123, 12, 88, 121, 98, -18} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r12 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r12 = {x1878: FILL_ARRAY_DATA  , data: [-97, 41, -11, 99, 42, 13, 7, -118} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            r10 = 8
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1880: FILL_ARRAY_DATA  , data: [-50, 60, 43, 68, 109, -68, 84, 47} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r13 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r13 = {x1888: FILL_ARRAY_DATA  , data: [-85, 68, 91, 43, 31, -56, 49, 75} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r11, r13)     // Catch: java.lang.Throwable -> L1151
            int r13 = r1.resourceId(r10)     // Catch: java.lang.Throwable -> L1151
            r14 = 18
            r10 = 0
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r10)     // Catch: java.lang.Throwable -> L1151
            r10 = r8
            r11 = r9
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r3.add(r8)     // Catch: java.lang.Throwable -> L1151
            java.util.List r3 = r4.getChildren()     // Catch: java.lang.Throwable -> L1151
            r8 = 1
            java.lang.String[] r10 = new java.lang.String[r8]     // Catch: java.lang.Throwable -> L1151
            r8 = 8
            byte[] r11 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1890: FILL_ARRAY_DATA  , data: [-105, -87, -68, 52, 100, 108, -92, 79} // fill-array     // Catch: java.lang.Throwable -> L1154
            r8 = 8
            byte[] r12 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r12 = {x1898: FILL_ARRAY_DATA  , data: [-17, -112, -110, 69, 80, 66, -59, 126} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            r11 = 0
            r10[r11] = r8     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Node r8 = r1.intentFilter(r9, r10)     // Catch: java.lang.Throwable -> L1151
            r3.add(r8)     // Catch: java.lang.Throwable -> L1151
            r3 = 8
            byte[] r8 = new byte[r3]     // Catch: java.lang.Throwable -> L1154
            r8 = {x18a0: FILL_ARRAY_DATA  , data: [-45, 82, -83, -106, 6, -26, 104, 61} // fill-array     // Catch: java.lang.Throwable -> L1154
            r3 = 8
            byte[] r10 = new byte[r3]     // Catch: java.lang.Throwable -> L1154
            r10 = {x18a8: FILL_ARRAY_DATA  , data: [-95, 55, -50, -13, 111, -112, 13, 79} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r8, r10)     // Catch: java.lang.Throwable -> L1151
            r8 = 0
            com.softworks.ytlite.patcher.ManifestEditor$Node r3 = r2.addChild(r8, r3)     // Catch: java.lang.Throwable -> L1151
            java.util.List r8 = r3.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r15 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r10 = 4
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x18b0: FILL_ARRAY_DATA  , data: [-89, 121, -67, 116} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r12 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r12 = {x18b6: FILL_ARRAY_DATA  , data: [-55, 24, -48, 17, 38, 63, 124, -104} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            r10 = 4
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x18be: FILL_ARRAY_DATA  , data: [26, 66, 106, 4} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r13 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r13 = {x18c4: FILL_ARRAY_DATA  , data: [116, 35, 7, 97, -3, -48, -34, -19} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r11, r13)     // Catch: java.lang.Throwable -> L1151
            int r13 = r1.resourceId(r10)     // Catch: java.lang.Throwable -> L1151
            r10 = 22
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x18cc: FILL_ARRAY_DATA  , data: [54, 111, -66, -86, -114, 30, 110, -33, 34, 111, -95, -17, -114, 95, 113, -33, 57, 105, -89, -31, -45, 22} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r14 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r14 = {x18dc: FILL_ARRAY_DATA  , data: [85, 0, -45, -124, -3, 113, 8, -85} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r39 = com.softworks.ytlite.StringFog.decrypt(r11, r14)     // Catch: java.lang.Throwable -> L1151
            r10 = r15
            r11 = r9
            r14 = 3
            r38 = r4
            r4 = r15
            r15 = r39
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r8.add(r4)     // Catch: java.lang.Throwable -> L1151
            java.util.List r4 = r3.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r8 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r10 = 8
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x18e4: FILL_ARRAY_DATA  , data: [17, -48, 117, 72, -32, -25, -59, 74} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r12 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r12 = {x18ec: FILL_ARRAY_DATA  , data: [116, -88, 5, 39, -110, -109, -96, 46} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            r10 = 8
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x18f4: FILL_ARRAY_DATA  , data: [-3, -123, -69, -123, -117, 19, -66, 25} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r13 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r13 = {x18fc: FILL_ARRAY_DATA  , data: [-104, -3, -53, -22, -7, 103, -37, 125} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r11, r13)     // Catch: java.lang.Throwable -> L1151
            int r13 = r1.resourceId(r10)     // Catch: java.lang.Throwable -> L1151
            r14 = 18
            r10 = 1
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r10)     // Catch: java.lang.Throwable -> L1151
            r10 = r8
            r11 = r9
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r4.add(r8)     // Catch: java.lang.Throwable -> L1151
            java.util.List r4 = r3.getChildren()     // Catch: java.lang.Throwable -> L1151
            r8 = 3
            java.lang.String[] r8 = new java.lang.String[r8]     // Catch: java.lang.Throwable -> L1151
            r10 = 36
            byte[] r10 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r10 = {x1904: FILL_ARRAY_DATA  , data: [-29, 93, -17, 39, 8, -34, 55, 81, -21, 93, -1, 48, 9, -61, 125, 30, -31, 71, -30, 58, 9, -103, 17, 48, -51, 103, -44, 22, 40, -6, 3, 51, -57, 103, -50, 17} // fill-array     // Catch: java.lang.Throwable -> L1154
            r11 = 8
            byte[] r12 = new byte[r11]     // Catch: java.lang.Throwable -> L1154
            r12 = {x191a: FILL_ARRAY_DATA  , data: [-126, 51, -117, 85, 103, -73, 83, 127} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r12)     // Catch: java.lang.Throwable -> L1151
            r11 = 0
            r8[r11] = r10     // Catch: java.lang.Throwable -> L1151
            r10 = 39
            byte[] r10 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r10 = {x1922: FILL_ARRAY_DATA  , data: [117, -102, 98, -103, -22, 124, -4, 24, 125, -102, 114, -114, -21, 97, -74, 87, 119, -128, 111, -124, -21, 59, -55, 99, 93, -73, 77, -87, -54, 90, -52, 105, 68, -69, 81, -82, -41, 90, -42} // fill-array     // Catch: java.lang.Throwable -> L1154
            r11 = 8
            byte[] r12 = new byte[r11]     // Catch: java.lang.Throwable -> L1154
            r12 = {x193a: FILL_ARRAY_DATA  , data: [20, -12, 6, -21, -123, 21, -104, 54} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r12)     // Catch: java.lang.Throwable -> L1151
            r11 = 1
            r8[r11] = r10     // Catch: java.lang.Throwable -> L1151
            r10 = 34
            byte[] r10 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r10 = {x1942: FILL_ARRAY_DATA  , data: [-11, 121, -96, 91, -40, 49, 93, -116, -3, 121, -80, 76, -39, 44, 23, -61, -9, 99, -83, 70, -39, 118, 108, -15, -47, 69, -101, 121, -27, 29, 106, -25, -38, 67} // fill-array     // Catch: java.lang.Throwable -> L1154
            r11 = 8
            byte[] r12 = new byte[r11]     // Catch: java.lang.Throwable -> L1154
            r12 = {x1958: FILL_ARRAY_DATA  , data: [-108, 23, -60, 41, -73, 88, 57, -94} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r12)     // Catch: java.lang.Throwable -> L1151
            r11 = 2
            r8[r11] = r10     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Node r8 = r1.intentFilter(r9, r8)     // Catch: java.lang.Throwable -> L1151
            r4.add(r8)     // Catch: java.lang.Throwable -> L1151
            r4 = 8
            byte[] r8 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r8 = {x1960: FILL_ARRAY_DATA  , data: [67, -38, 101, -112, 26, -53, -4, 48} // fill-array     // Catch: java.lang.Throwable -> L1154
            r4 = 8
            byte[] r10 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r10 = {x1968: FILL_ARRAY_DATA  , data: [49, -65, 6, -11, 115, -67, -103, 66} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r8, r10)     // Catch: java.lang.Throwable -> L1151
            r8 = 0
            com.softworks.ytlite.patcher.ManifestEditor$Node r4 = r2.addChild(r8, r4)     // Catch: java.lang.Throwable -> L1151
            java.util.List r15 = r4.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r14 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r10 = 4
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r11 = {x1970: FILL_ARRAY_DATA  , data: [57, -49, 99, 113} // fill-array     // Catch: java.lang.Throwable -> L1154
            r10 = 8
            byte[] r12 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r12 = {x1976: FILL_ARRAY_DATA  , data: [87, -82, 14, 20, -84, -102, 16, -72} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L1151
            r10 = 4
            byte[] r10 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r10 = {x197e: FILL_ARRAY_DATA  , data: [-43, 6, -87, 28} // fill-array     // Catch: java.lang.Throwable -> L1154
            r11 = 8
            byte[] r13 = new byte[r11]     // Catch: java.lang.Throwable -> L1154
            r13 = {x1984: FILL_ARRAY_DATA  , data: [-69, 103, -60, 121, 46, 74, 32, 28} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r13)     // Catch: java.lang.Throwable -> L1151
            int r13 = r1.resourceId(r10)     // Catch: java.lang.Throwable -> L1151
            r22 = 3
            r10 = 22
            byte[] r10 = new byte[r10]     // Catch: java.lang.Throwable -> L1154
            r10 = {x198c: FILL_ARRAY_DATA  , data: [82, -121, 1, 88, -37, -103, -66, -14, 70, -121, 30, 29, -37, -40, -95, -14, 93, -127, 24, 19, -122, -98} // fill-array     // Catch: java.lang.Throwable -> L1154
            r11 = 8
            byte[] r8 = new byte[r11]     // Catch: java.lang.Throwable -> L1154
            r8 = {x199c: FILL_ARRAY_DATA  , data: [49, -24, 108, 118, -88, -10, -40, -122} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r10, r8)     // Catch: java.lang.Throwable -> L1151
            r10 = r14
            r11 = r9
            r23 = r2
            r2 = r14
            r14 = r22
            r22 = r3
            r3 = r15
            r15 = r8
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r3.add(r2)     // Catch: java.lang.Throwable -> L1151
            java.util.List r2 = r4.getAttrs()     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Attr r3 = new com.softworks.ytlite.patcher.ManifestEditor$Attr     // Catch: java.lang.Throwable -> L1151
            r8 = 8
            byte[] r10 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r10 = {x19a4: FILL_ARRAY_DATA  , data: [83, -96, 118, 72, -98, 110, -22, 111} // fill-array     // Catch: java.lang.Throwable -> L1154
            r8 = 8
            byte[] r11 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r11 = {x19ac: FILL_ARRAY_DATA  , data: [54, -40, 6, 39, -20, 26, -113, 11} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r10, r11)     // Catch: java.lang.Throwable -> L1151
            r8 = 8
            byte[] r10 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r10 = {x19b4: FILL_ARRAY_DATA  , data: [-3, -98, -63, -126, 44, 126, -37, -89} // fill-array     // Catch: java.lang.Throwable -> L1154
            r8 = 8
            byte[] r11 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r11 = {x19bc: FILL_ARRAY_DATA  , data: [-104, -26, -79, -19, 94, 10, -66, -61} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r10, r11)     // Catch: java.lang.Throwable -> L1151
            int r13 = r1.resourceId(r8)     // Catch: java.lang.Throwable -> L1151
            r14 = 18
            r8 = 0
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r8)     // Catch: java.lang.Throwable -> L1151
            r10 = r3
            r11 = r9
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L1151
            r2.add(r3)     // Catch: java.lang.Throwable -> L1151
            java.util.List r2 = r4.getChildren()     // Catch: java.lang.Throwable -> L1151
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L1151
            r8 = 8
            byte[] r10 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r10 = {x19c4: FILL_ARRAY_DATA  , data: [-35, 104, 90, 106, 22, 111, 72, -6} // fill-array     // Catch: java.lang.Throwable -> L1154
            r8 = 8
            byte[] r8 = new byte[r8]     // Catch: java.lang.Throwable -> L1154
            r8 = {x19cc: FILL_ARRAY_DATA  , data: [-91, 81, 116, 27, 34, 65, 41, -56} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r10, r8)     // Catch: java.lang.Throwable -> L1151
            r10 = 0
            r3[r10] = r8     // Catch: java.lang.Throwable -> L1151
            com.softworks.ytlite.patcher.ManifestEditor$Node r3 = r1.intentFilter(r9, r3)     // Catch: java.lang.Throwable -> L1151
            r2.add(r3)     // Catch: java.lang.Throwable -> L1151
            java.util.LinkedHashMap r2 = r17.getNamespaces()     // Catch: java.lang.Throwable -> L1151
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L1151
            java.util.HashMap r3 = r17.getResIdsByName()     // Catch: java.lang.Throwable -> L1151
            java.util.Map r3 = (java.util.Map) r3     // Catch: java.lang.Throwable -> L1151
            r8 = r34
            byte[] r3 = r1.write(r8, r2, r3)     // Catch: java.lang.Throwable -> L1151
            goto L1194
        L1134:
            r17 = r6
            r29 = r8
            r8 = r7
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L1151
            r3 = 16
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L1154
            r3 = {x19d4: FILL_ARRAY_DATA  , data: [46, -111, 121, 1, -52, 19, 78, -49, 41, -99, 56, 73, -60, 12, 80, -99} // fill-array     // Catch: java.lang.Throwable -> L1154
            r4 = 8
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L1154
            r4 = {x19e0: FILL_ARRAY_DATA  , data: [64, -2, 89, 61, -83, 99, 62, -93} // fill-array     // Catch: java.lang.Throwable -> L1154
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)     // Catch: java.lang.Throwable -> L1151
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L1151
            throw r2     // Catch: java.lang.Throwable -> L1151
        L1151:
            r0 = move-exception
            r3 = r0
            goto L1157
        L1154:
            r0 = move-exception
            r2 = r0
            r3 = r2
        L1157:
            r2 = 0
            goto L1177
        L1159:
            r17 = r6
            r2 = 0
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L1172
            byte[] r4 = new byte[r8]     // Catch: java.lang.Throwable -> L1172
            r4 = {x19e8: FILL_ARRAY_DATA  , data: [-30, 12, 69, -75, 37, -52, 76, -60, -54, 45} // fill-array     // Catch: java.lang.Throwable -> L1172
            r5 = 8
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> L1172
            r5 = {x19f2: FILL_ARRAY_DATA  , data: [-121, 97, 53, -63, 92, -20, 13, -100} // fill-array     // Catch: java.lang.Throwable -> L1172
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)     // Catch: java.lang.Throwable -> L1172
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L1172
            throw r3     // Catch: java.lang.Throwable -> L1172
        L1172:
            r0 = move-exception
            goto L1176
        L1174:
            r0 = move-exception
            r2 = 0
        L1176:
            r3 = r0
        L1177:
            java.lang.String r4 = com.softworks.ytlite.patcher.ManifestEditor.TAG
            java.lang.String r5 = r3.getMessage()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "manifest edit failed: "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r5 = r6.append(r5)
            java.lang.String r5 = r5.toString()
            android.util.Log.e(r4, r5)
            r3 = r2
        L1194:
            return r3
    }

    public final com.softworks.ytlite.patcher.ManifestEditor.Parsed parse(byte[] r38) {
            r37 = this;
            r0 = r37
            r1 = 4
            byte[] r1 = new byte[r1]
            r1 = {x02a0: FILL_ARRAY_DATA  , data: [30, 96, -56, -88} // fill-array
            r2 = 8
            byte[] r3 = new byte[r2]
            r3 = {x02a6: FILL_ARRAY_DATA  , data: [122, 1, -68, -55, 98, 89, -56, -87} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            r3 = r38
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.wrap(r38)
            java.nio.ByteOrder r4 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r1 = r1.order(r4)
            int r4 = r1.getInt()
            r5 = 65535(0xffff, float:9.1834E-41)
            r6 = r4 & r5
            r7 = 3
            if (r6 != r7) goto L258
            int r7 = r4 >>> 16
            r7 = r7 & r5
            int r8 = r1.getInt()
            if (r7 <= r2) goto L3a
            r1.position(r7)
        L3a:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String[] r9 = r0.parseStringPool(r1)
            int[] r10 = r0.parseResourceMap(r1, r8)
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
            r12 = 0
            int r13 = r10.length
        L4c:
            if (r12 >= r13) goto L6c
            java.lang.Object r14 = kotlin.collections.ArraysKt.getOrNull(r9, r12)
            java.lang.String r14 = (java.lang.String) r14
            if (r14 != 0) goto L57
            goto L67
        L57:
            r15 = r10[r12]
            if (r15 == 0) goto L67
            r15 = r11
            java.util.Map r15 = (java.util.Map) r15
            r16 = r10[r12]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r16)
            r15.put(r14, r2)
        L67:
            int r12 = r12 + 1
            r2 = 8
            goto L4c
        L6c:
            r2 = 0
            kotlin.collections.ArrayDeque r12 = new kotlin.collections.ArrayDeque
            r12.<init>()
            java.util.LinkedHashMap r13 = new java.util.LinkedHashMap
            r13.<init>()
        L77:
            int r14 = r1.position()
            if (r14 >= r8) goto L239
            int r14 = r1.getInt()
            r14 = r14 & r5
            int r15 = r1.getInt()
            java.lang.String r16 = ""
            r18 = 1
            switch(r14) {
                case 1: goto L221;
                case 256: goto L1f2;
                case 257: goto L1db;
                case 258: goto Le3;
                case 259: goto Lbc;
                case 260: goto La2;
                case 384: goto L221;
                default: goto L8d;
            }
        L8d:
            r21 = r4
            r19 = r5
            r27 = r7
            r26 = r8
            int r0 = r1.position()
            r3 = 8
            int r0 = r0 - r3
            int r0 = r0 + r15
            r1.position(r0)
            goto L22b
        La2:
            int r16 = r1.position()
            r17 = 8
            int r16 = r16 + (-8)
            int r5 = r16 + r15
            r1.position(r5)
            r21 = r4
            r27 = r7
            r26 = r8
            r3 = 8
            r19 = 65535(0xffff, float:9.1834E-41)
            goto L22b
        Lbc:
            r5 = r12
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            r5 = r5 ^ 1
            if (r5 == 0) goto Lca
            r12.removeLast()
        Lca:
            r1.getInt()
            r1.getInt()
            r1.getInt()
            r1.getInt()
            r21 = r4
            r27 = r7
            r26 = r8
            r3 = 8
            r19 = 65535(0xffff, float:9.1834E-41)
            goto L22b
        Le3:
            r1.getInt()
            r1.getInt()
            int r5 = r1.getInt()
            int r3 = r1.getInt()
            r1.getInt()
            short r20 = r1.getShort()
            r21 = r4
            r19 = 65535(0xffff, float:9.1834E-41)
            r4 = r20 & r19
            r1.getShort()
            r1.getShort()
            r1.getShort()
            com.softworks.ytlite.patcher.ManifestEditor$Node r20 = new com.softworks.ytlite.patcher.ManifestEditor$Node
            java.lang.String r23 = r0.nsStr(r9, r5)
            java.lang.String r22 = r0.str(r9, r3)
            if (r22 != 0) goto L117
            r24 = r16
            goto L119
        L117:
            r24 = r22
        L119:
            r25 = 0
            r26 = 0
            r27 = 12
            r28 = 0
            r22 = r20
            r22.<init>(r23, r24, r25, r26, r27, r28)
            r20 = 0
            r23 = r3
            r3 = r20
        L12c:
            if (r3 >= r4) goto L1aa
            r20 = r4
            int r4 = r1.getInt()
            r24 = r5
            int r5 = r1.getInt()
            int r25 = r1.getInt()
            int r26 = r1.getInt()
            r27 = r7
            int r7 = r26 >>> 24
            r7 = r7 & 255(0xff, float:3.57E-43)
            r26 = r8
            int r8 = r1.getInt()
            java.lang.String r28 = r0.str(r9, r5)
            if (r28 != 0) goto L157
            r30 = r16
            goto L159
        L157:
            r30 = r28
        L159:
            java.lang.String r34 = r0.nsStr(r9, r4)
            switch(r7) {
                case 3: goto L175;
                case 18: goto L167;
                default: goto L160;
            }
        L160:
            java.lang.Integer r28 = java.lang.Integer.valueOf(r8)
            r33 = r28
            goto L17b
        L167:
            if (r8 == 0) goto L16c
            r28 = r18
            goto L16e
        L16c:
            r28 = 0
        L16e:
            java.lang.Boolean r28 = java.lang.Boolean.valueOf(r28)
            r33 = r28
            goto L17b
        L175:
            java.lang.String r28 = r0.str(r9, r8)
            r33 = r28
        L17b:
            if (r5 < 0) goto L186
            r35 = r4
            int r4 = r10.length
            if (r5 >= r4) goto L188
            r4 = r10[r5]
            goto L189
        L186:
            r35 = r4
        L188:
            r4 = -1
        L189:
            r31 = r4
            java.util.List r4 = r22.getAttrs()
            r36 = r5
            com.softworks.ytlite.patcher.ManifestEditor$Attr r5 = new com.softworks.ytlite.patcher.ManifestEditor$Attr
            r28 = r5
            r29 = r34
            r32 = r7
            r28.<init>(r29, r30, r31, r32, r33)
            r4.add(r5)
            int r3 = r3 + 1
            r4 = r20
            r5 = r24
            r8 = r26
            r7 = r27
            goto L12c
        L1aa:
            r20 = r4
            r24 = r5
            r27 = r7
            r26 = r8
            boolean r3 = r12.isEmpty()
            if (r3 == 0) goto L1bd
            r2 = r22
            r4 = r22
            goto L1cc
        L1bd:
            java.lang.Object r3 = r12.last()
            com.softworks.ytlite.patcher.ManifestEditor$Node r3 = (com.softworks.ytlite.patcher.ManifestEditor.Node) r3
            java.util.List r3 = r3.getChildren()
            r4 = r22
            r3.add(r4)
        L1cc:
            r12.addLast(r4)
            r3 = r38
            r5 = r19
            r4 = r21
            r8 = r26
            r7 = r27
            goto L77
        L1db:
            r21 = r4
            r19 = r5
            r27 = r7
            r26 = r8
            r1.getInt()
            r1.getInt()
            r1.getInt()
            r1.getInt()
            r3 = 8
            goto L22b
        L1f2:
            r21 = r4
            r19 = r5
            r27 = r7
            r26 = r8
            r1.getInt()
            r1.getInt()
            int r3 = r1.getInt()
            int r4 = r1.getInt()
            java.lang.String r5 = r0.str(r9, r3)
            java.lang.String r7 = r0.str(r9, r4)
            if (r7 == 0) goto L21e
            r8 = r13
            java.util.Map r8 = (java.util.Map) r8
            if (r5 != 0) goto L21a
            r0 = r16
            goto L21b
        L21a:
            r0 = r5
        L21b:
            r8.put(r7, r0)
        L21e:
            r3 = 8
            goto L22b
        L221:
            r21 = r4
            r19 = r5
            r27 = r7
            r26 = r8
            r3 = 8
        L22b:
            r0 = r37
            r3 = r38
            r5 = r19
            r4 = r21
            r8 = r26
            r7 = r27
            goto L77
        L239:
            r21 = r4
            com.softworks.ytlite.patcher.ManifestEditor$Parsed r0 = new com.softworks.ytlite.patcher.ManifestEditor$Parsed
            r0.<init>()
            r0.setRoot(r2)
            java.util.LinkedHashMap r3 = r0.getNamespaces()
            r4 = r13
            java.util.Map r4 = (java.util.Map) r4
            r3.putAll(r4)
            java.util.HashMap r3 = r0.getResIdsByName()
            r4 = r11
            java.util.Map r4 = (java.util.Map) r4
            r3.putAll(r4)
            return r0
        L258:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "not an AXML file (type="
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r6)
            java.lang.String r3 = ")"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
    }

    public final byte[] write(com.softworks.ytlite.patcher.ManifestEditor.Node r23, java.util.Map<java.lang.String, java.lang.String> r24, java.util.Map<java.lang.String, java.lang.Integer> r25) {
            r22 = this;
            r0 = r23
            r1 = 4
            byte[] r2 = new byte[r1]
            r2 = {x0420: FILL_ARRAY_DATA  , data: [-50, -67, -72, 0} // fill-array
            r3 = 8
            byte[] r4 = new byte[r3]
            r4 = {x0426: FILL_ARRAY_DATA  , data: [-68, -46, -41, 116, 22, -116, 84, 109} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            r2 = 10
            byte[] r4 = new byte[r2]
            r4 = {x042e: FILL_ARRAY_DATA  , data: [-118, -6, 68, 102, 49, 7, 15, -63, -127, -24} // fill-array
            byte[] r5 = new byte[r3]
            r5 = {x0438: FILL_ARRAY_DATA  , data: [-28, -101, 41, 3, 66, 119, 110, -94} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            r5 = r24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r4)
            r4 = 11
            byte[] r6 = new byte[r4]
            r6 = {x0440: FILL_ARRAY_DATA  , data: [51, 29, -29, 48, 74, -92, 81, -35, 21, 11, -7} // fill-array
            byte[] r7 = new byte[r3]
            r7 = {x044a: FILL_ARRAY_DATA  , data: [92, 111, -118, 87, 35, -54, 48, -79} // fill-array
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r6, r7)
            r7 = r25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r6)
            java.util.LinkedHashSet r6 = new java.util.LinkedHashSet
            r6.<init>()
            write$walk(r6, r0)
            r8 = r24
            r9 = 0
            java.util.Set r10 = r8.entrySet()
            java.util.Iterator r10 = r10.iterator()
        L53:
            boolean r11 = r10.hasNext()
            r12 = 0
            if (r11 == 0) goto L86
            java.lang.Object r11 = r10.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            r14 = 0
            java.lang.Object r15 = r11.getKey()
            java.lang.String r15 = (java.lang.String) r15
            java.lang.Object r16 = r11.getValue()
            r4 = r16
            java.lang.String r4 = (java.lang.String) r4
            r6.add(r15)
            r16 = r4
            java.lang.CharSequence r16 = (java.lang.CharSequence) r16
            int r16 = r16.length()
            if (r16 <= 0) goto L7d
            r12 = 1
        L7d:
            if (r12 == 0) goto L82
            r6.add(r4)
        L82:
            r4 = 11
            goto L53
        L86:
            r4 = r6
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.List r4 = kotlin.collections.CollectionsKt.toList(r4)
            r8 = r4
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.lang.Iterable r8 = kotlin.collections.CollectionsKt.withIndex(r8)
            r9 = 0
            int r10 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r8, r2)
            int r10 = kotlin.collections.MapsKt.mapCapacity(r10)
            r11 = 16
            int r10 = kotlin.ranges.RangesKt.coerceAtLeast(r10, r11)
            java.util.LinkedHashMap r11 = new java.util.LinkedHashMap
            r11.<init>(r10)
            java.util.Map r11 = (java.util.Map) r11
            r14 = r8
            r15 = 0
            java.util.Iterator r16 = r14.iterator()
        Lb1:
            boolean r18 = r16.hasNext()
            if (r18 == 0) goto Ldf
            java.lang.Object r18 = r16.next()
            r19 = r18
            kotlin.collections.IndexedValue r19 = (kotlin.collections.IndexedValue) r19
            r20 = 0
            java.lang.Object r2 = r19.getValue()
            int r21 = r19.getIndex()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r21)
            kotlin.Pair r2 = kotlin.TuplesKt.to(r2, r13)
            java.lang.Object r13 = r2.getFirst()
            java.lang.Object r2 = r2.getSecond()
            r11.put(r13, r2)
            r2 = 10
            goto Lb1
        Ldf:
            r2 = r11
            r8 = 13
            kotlin.Pair[] r9 = new kotlin.Pair[r8]
            byte[] r10 = new byte[r1]
            r10 = {x0452: FILL_ARRAY_DATA  , data: [55, -86, -41, 30} // fill-array
            byte[] r11 = new byte[r3]
            r11 = {x0458: FILL_ARRAY_DATA  , data: [89, -53, -70, 123, -63, -108, 63, -78} // fill-array
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r11)
            r11 = 16842755(0x1010003, float:2.3693566E-38)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            kotlin.Pair r10 = kotlin.TuplesKt.to(r10, r11)
            r9[r12] = r10
            byte[] r10 = new byte[r3]
            r10 = {x0460: FILL_ARRAY_DATA  , data: [23, 9, 24, -76, -93, -33, -88, 123} // fill-array
            byte[] r11 = new byte[r3]
            r11 = {x0468: FILL_ARRAY_DATA  , data: [114, 113, 104, -37, -47, -85, -51, 31} // fill-array
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r11)
            r11 = 16842768(0x1010010, float:2.3693603E-38)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            kotlin.Pair r10 = kotlin.TuplesKt.to(r10, r11)
            r11 = 1
            r9[r11] = r10
            r10 = 21
            byte[] r10 = new byte[r10]
            r10 = {x0470: FILL_ARRAY_DATA  , data: [-121, 108, -35, -85, 24, -30, -91, -47, -113, 103, -4, -85, 13, -26, -93, -57, -124, 87, -42, -66, 26} // fill-array
            byte[] r11 = new byte[r3]
            r11 = {x0480: FILL_ARRAY_DATA  , data: [-31, 3, -81, -50, 127, -112, -54, -92} // fill-array
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r11)
            r11 = 16844185(0x1010599, float:2.3697574E-38)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            kotlin.Pair r10 = kotlin.TuplesKt.to(r10, r11)
            r11 = 2
            r9[r11] = r10
            r10 = 12
            byte[] r13 = new byte[r10]
            r13 = {x0488: FILL_ARRAY_DATA  , data: [58, -35, -105, -42, 16, 28, 30, 22, 29, -56, -117, -51} // fill-array
            byte[] r14 = new byte[r3]
            r14 = {x0492: FILL_ARRAY_DATA  , data: [73, -87, -8, -90, 71, 117, 106, 126} // fill-array
            java.lang.String r13 = com.softworks.ytlite.StringFog.decrypt(r13, r14)
            r14 = 16843626(0x101036a, float:2.3696007E-38)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            kotlin.Pair r13 = kotlin.TuplesKt.to(r13, r14)
            r14 = 3
            r9[r14] = r13
            r13 = 5
            byte[] r14 = new byte[r13]
            r14 = {x049a: FILL_ARRAY_DATA  , data: [-87, -73, -102, -88, 29} // fill-array
            byte[] r15 = new byte[r3]
            r15 = {x04a2: FILL_ARRAY_DATA  , data: [-59, -42, -8, -51, 113, -22, 17, 84} // fill-array
            java.lang.String r14 = com.softworks.ytlite.StringFog.decrypt(r14, r15)
            r15 = 16842753(0x1010001, float:2.369356E-38)
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            kotlin.Pair r14 = kotlin.TuplesKt.to(r14, r15)
            r9[r1] = r14
            byte[] r1 = new byte[r1]
            r1 = {x04aa: FILL_ARRAY_DATA  , data: [-111, -21, -53, 60} // fill-array
            byte[] r14 = new byte[r3]
            r14 = {x04b0: FILL_ARRAY_DATA  , data: [-8, -120, -92, 82, 85, -67, -102, 52} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r14)
            r14 = 16842754(0x1010002, float:2.3693564E-38)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r14)
            r9[r13] = r1
            byte[] r1 = new byte[r13]
            r1 = {x04b8: FILL_ARRAY_DATA  , data: [-113, 102, -115, -34, -43} // fill-array
            byte[] r14 = new byte[r3]
            r14 = {x04c0: FILL_ARRAY_DATA  , data: [-5, 14, -24, -77, -80, 11, 110, -6} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r14)
            r14 = 16842752(0x1010000, float:2.3693558E-38)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r14)
            r14 = 6
            r9[r14] = r1
            byte[] r1 = new byte[r13]
            r1 = {x04c8: FILL_ARRAY_DATA  , data: [-82, -35, 63, -71, -18} // fill-array
            byte[] r13 = new byte[r3]
            r13 = {x04d0: FILL_ARRAY_DATA  , data: [-40, -68, 83, -52, -117, -9, -18, 22} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r13)
            r13 = 16842788(0x1010024, float:2.369366E-38)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r13)
            r13 = 7
            r9[r13] = r1
            r1 = 11
            byte[] r13 = new byte[r1]
            r13 = {x04d8: FILL_ARRAY_DATA  , data: [19, -35, -33, -13, -4, 116, -111, 67, 25, -60, -61} // fill-array
            byte[] r14 = new byte[r3]
            r14 = {x04e2: FILL_ARRAY_DATA  , data: [114, -79, -77, -100, -117, 54, -16, 32} // fill-array
            java.lang.String r13 = com.softworks.ytlite.StringFog.decrypt(r13, r14)
            r14 = 16843392(0x1010280, float:2.3695352E-38)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            kotlin.Pair r13 = kotlin.TuplesKt.to(r13, r14)
            r9[r3] = r13
            byte[] r13 = new byte[r1]
            r13 = {x04ea: FILL_ARRAY_DATA  , data: [95, 73, -37, -37, -105, 101, 2, 31, 126, 72, -57} // fill-array
            byte[] r1 = new byte[r3]
            r1 = {x04f4: FILL_ARRAY_DATA  , data: [44, 60, -85, -85, -8, 23, 118, 108} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r13, r1)
            r13 = 16843695(0x10103af, float:2.36962E-38)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r13)
            r13 = 9
            r9[r13] = r1
            r1 = 20
            byte[] r1 = new byte[r1]
            r1 = {x04fc: FILL_ARRAY_DATA  , data: [-55, -76, -69, -33, -8, 32, 17, -19, -50, -77, -69, -44, -49, 24, 6, -19, -38, -95, -73, -49} // fill-array
            byte[] r13 = new byte[r3]
            r13 = {x050a: FILL_ARRAY_DATA  , data: [-68, -57, -34, -84, -69, 76, 116, -116} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r13)
            r13 = 16844012(0x10104ec, float:2.369709E-38)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r13)
            r13 = 10
            r9[r13] = r1
            byte[] r1 = new byte[r8]
            r1 = {x0512: FILL_ARRAY_DATA  , data: [64, 6, -18, -127, 126, 30, 3, 80, 66, 7, -25, -126, 100} // fill-array
            byte[] r8 = new byte[r3]
            r8 = {x051e: FILL_ARRAY_DATA  , data: [35, 105, -128, -25, 23, 121, 64, 56} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r8)
            r8 = 16842783(0x101001f, float:2.3693645E-38)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r8)
            r8 = 11
            r9[r8] = r1
            r1 = 10
            byte[] r8 = new byte[r1]
            r8 = {x0526: FILL_ARRAY_DATA  , data: [127, -19, 122, -111, 107, 4, -59, -115, 119, -23} // fill-array
            byte[] r1 = new byte[r3]
            r1 = {x0530: FILL_ARRAY_DATA  , data: [19, -116, 15, -1, 8, 108, -120, -30} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r8, r1)
            r8 = 16842781(0x101001d, float:2.369364E-38)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r8)
            r9[r10] = r1
            java.util.LinkedHashMap r1 = kotlin.collections.MapsKt.linkedMapOf(r9)
            java.util.Map r1 = (java.util.Map) r1
            java.util.Map r1 = kotlin.collections.MapsKt.toMutableMap(r1)
            r8 = r25
            r9 = 0
            java.util.Set r10 = r8.entrySet()
            java.util.Iterator r10 = r10.iterator()
        L27c:
            boolean r13 = r10.hasNext()
            if (r13 == 0) goto L2aa
            java.lang.Object r13 = r10.next()
            java.util.Map$Entry r13 = (java.util.Map.Entry) r13
            r14 = 0
            java.lang.Object r15 = r13.getKey()
            java.lang.String r15 = (java.lang.String) r15
            java.lang.Object r16 = r13.getValue()
            java.lang.Number r16 = (java.lang.Number) r16
            int r16 = r16.intValue()
            if (r16 == 0) goto L2a8
            boolean r17 = r1.containsKey(r15)
            if (r17 != 0) goto L2a8
            java.lang.Integer r12 = java.lang.Integer.valueOf(r16)
            r1.put(r15, r12)
        L2a8:
            r12 = 0
            goto L27c
        L2aa:
            int r8 = r4.size()
            int[] r8 = new int[r8]
            r9 = r4
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            r10 = 0
            r12 = 0
            java.util.Iterator r13 = r9.iterator()
        L2ba:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L2e5
            java.lang.Object r14 = r13.next()
            int r15 = r12 + 1
            if (r12 >= 0) goto L2cb
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L2cb:
            r11 = r14
            java.lang.String r11 = (java.lang.String) r11
            r18 = 0
            java.lang.Object r19 = r1.get(r11)
            java.lang.Integer r19 = (java.lang.Integer) r19
            if (r19 == 0) goto L2e2
            java.lang.Number r19 = (java.lang.Number) r19
            int r19 = r19.intValue()
            r20 = 0
            r8[r12] = r19
        L2e2:
            r12 = r15
            r11 = 2
            goto L2ba
        L2e5:
            int r9 = r8.length
            r10 = 8
            int r11 = r24.size()
            r12 = r10
            r13 = r22
            byte[] r14 = r13.buildStringPool(r4)
            int r15 = r14.length
            int r12 = r12 + r15
            int r15 = r9 * 4
            int r15 = r15 + r3
            int r12 = r12 + r15
            int r18 = r11 * 24
            r16 = 2
            int r18 = r18 * 2
            int r12 = r12 + r18
            java.io.ByteArrayOutputStream r16 = new java.io.ByteArrayOutputStream
            r16.<init>()
            r18 = r16
            r3 = r18
            write$writeNode(r2, r0, r3)
            int r18 = r3.size()
            int r12 = r12 + r18
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r12)
            r18 = r1
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r0 = r0.order(r1)
            r1 = 524291(0x80003, float:7.34688E-40)
            r0.putInt(r1)
            r0.putInt(r12)
            r0.put(r14)
            r1 = 524672(0x80180, float:7.35222E-40)
            r0.putInt(r1)
            r0.putInt(r15)
            int r1 = r8.length
            r19 = r4
            r4 = 0
        L339:
            if (r4 >= r1) goto L347
            r17 = r1
            r1 = r8[r4]
            r0.putInt(r1)
            int r4 = r4 + 1
            r1 = r17
            goto L339
        L347:
            java.util.Set r1 = r24.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L34f:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L3a5
            java.lang.Object r4 = r1.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r20 = r4.getKey()
            r5 = r20
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r4 = r4.getValue()
            java.lang.String r4 = (java.lang.String) r4
            r20 = r1
            r1 = 1048832(0x100100, float:1.469727E-39)
            r0.putInt(r1)
            r1 = 24
            r0.putInt(r1)
            r1 = 1
            r0.putInt(r1)
            r1 = -1
            r0.putInt(r1)
            java.lang.Object r1 = r2.get(r4)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L38b
            int r1 = r1.intValue()
            goto L38c
        L38b:
            r1 = -1
        L38c:
            r0.putInt(r1)
            java.lang.Object r1 = r2.get(r5)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L39c
            int r1 = r1.intValue()
            goto L39d
        L39c:
            r1 = -1
        L39d:
            r0.putInt(r1)
            r5 = r24
            r1 = r20
            goto L34f
        L3a5:
            byte[] r1 = r3.toByteArray()
            r0.put(r1)
            java.util.Set r1 = r24.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L3b4:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L406
            java.lang.Object r4 = r1.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r4 = r4.getValue()
            java.lang.String r4 = (java.lang.String) r4
            r20 = r1
            r1 = 1048833(0x100101, float:1.469728E-39)
            r0.putInt(r1)
            r1 = 24
            r0.putInt(r1)
            r1 = 1
            r0.putInt(r1)
            r1 = -1
            r0.putInt(r1)
            java.lang.Object r21 = r2.get(r4)
            java.lang.Integer r21 = (java.lang.Integer) r21
            if (r21 == 0) goto L3ef
            int r21 = r21.intValue()
            r1 = r21
        L3ef:
            r0.putInt(r1)
            java.lang.Object r1 = r2.get(r5)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L3ff
            int r1 = r1.intValue()
            goto L400
        L3ff:
            r1 = -1
        L400:
            r0.putInt(r1)
            r1 = r20
            goto L3b4
        L406:
            byte[] r1 = r0.array()
            r4 = 10
            byte[] r4 = new byte[r4]
            r4 = {x0538: FILL_ARRAY_DATA  , data: [-40, -124, 64, 95, -29, 117, 11, -45, -105, -33} // fill-array
            r5 = 8
            byte[] r5 = new byte[r5]
            r5 = {x0542: FILL_ARRAY_DATA  , data: [-71, -10, 50, 62, -102, 93, 37, -3} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            return r1
    }
}
