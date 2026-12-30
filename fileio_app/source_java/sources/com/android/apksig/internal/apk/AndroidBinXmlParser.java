package com.android.apksig.internal.apk;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class AndroidBinXmlParser {
    public static final int EVENT_END_DOCUMENT = 2;
    public static final int EVENT_END_ELEMENT = 4;
    public static final int EVENT_START_DOCUMENT = 1;
    public static final int EVENT_START_ELEMENT = 3;
    private static final long NO_NAMESPACE = 4294967295L;
    public static final int VALUE_TYPE_BOOLEAN = 4;
    public static final int VALUE_TYPE_INT = 2;
    public static final int VALUE_TYPE_REFERENCE = 3;
    public static final int VALUE_TYPE_STRING = 1;
    public static final int VALUE_TYPE_UNSUPPORTED = 0;
    private int mCurrentElementAttrSizeBytes;
    private int mCurrentElementAttributeCount;
    private java.util.List<com.android.apksig.internal.apk.AndroidBinXmlParser.Attribute> mCurrentElementAttributes;
    private java.nio.ByteBuffer mCurrentElementAttributesContents;
    private java.lang.String mCurrentElementName;
    private java.lang.String mCurrentElementNamespace;
    private int mCurrentEvent;
    private int mDepth;
    private com.android.apksig.internal.apk.AndroidBinXmlParser.ResourceMap mResourceMap;
    private com.android.apksig.internal.apk.AndroidBinXmlParser.StringPool mStringPool;
    private final java.nio.ByteBuffer mXml;

    /* renamed from: com.android.apksig.internal.apk.AndroidBinXmlParser$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class Attribute {
        private static final int TYPE_INT_BOOLEAN = 18;
        private static final int TYPE_INT_DEC = 16;
        private static final int TYPE_INT_HEX = 17;
        private static final int TYPE_REFERENCE = 1;
        private static final int TYPE_STRING = 3;
        private final long mNameId;
        private final long mNsId;
        private final com.android.apksig.internal.apk.AndroidBinXmlParser.ResourceMap mResourceMap;
        private final com.android.apksig.internal.apk.AndroidBinXmlParser.StringPool mStringPool;
        private final int mValueData;
        private final int mValueType;

        private Attribute(long r1, long r3, int r5, int r6, com.android.apksig.internal.apk.AndroidBinXmlParser.StringPool r7, com.android.apksig.internal.apk.AndroidBinXmlParser.ResourceMap r8) {
                r0 = this;
                r0.<init>()
                r0.mNsId = r1
                r0.mNameId = r3
                r0.mValueType = r5
                r0.mValueData = r6
                r0.mStringPool = r7
                r0.mResourceMap = r8
                return
        }

        /* synthetic */ Attribute(long r1, long r3, int r5, int r6, com.android.apksig.internal.apk.AndroidBinXmlParser.StringPool r7, com.android.apksig.internal.apk.AndroidBinXmlParser.ResourceMap r8, com.android.apksig.internal.apk.AndroidBinXmlParser.AnonymousClass1 r9) {
                r0 = this;
                r0.<init>(r1, r3, r5, r6, r7, r8)
                return
        }

        public boolean getBooleanValue() throws com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException {
                r3 = this;
                int r0 = r3.mValueType
                switch(r0) {
                    case 18: goto L20;
                    default: goto L5;
                }
            L5:
                com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r0 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "Cannot coerce to boolean: value type "
                java.lang.StringBuilder r1 = r1.append(r2)
                int r2 = r3.mValueType
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L20:
                int r0 = r3.mValueData
                if (r0 == 0) goto L26
                r0 = 1
                goto L27
            L26:
                r0 = 0
            L27:
                return r0
        }

        public int getIntValue() throws com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException {
                r3 = this;
                int r0 = r3.mValueType
                switch(r0) {
                    case 1: goto L20;
                    case 16: goto L20;
                    case 17: goto L20;
                    case 18: goto L20;
                    default: goto L5;
                }
            L5:
                com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r0 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "Cannot coerce to int: value type "
                java.lang.StringBuilder r1 = r1.append(r2)
                int r2 = r3.mValueType
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L20:
                int r0 = r3.mValueData
                return r0
        }

        public java.lang.String getName() throws com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException {
                r3 = this;
                com.android.apksig.internal.apk.AndroidBinXmlParser$StringPool r0 = r3.mStringPool
                long r1 = r3.mNameId
                java.lang.String r0 = r0.getString(r1)
                return r0
        }

        public int getNameResourceId() {
                r3 = this;
                com.android.apksig.internal.apk.AndroidBinXmlParser$ResourceMap r0 = r3.mResourceMap
                if (r0 == 0) goto Ld
                com.android.apksig.internal.apk.AndroidBinXmlParser$ResourceMap r0 = r3.mResourceMap
                long r1 = r3.mNameId
                int r0 = r0.getResourceId(r1)
                goto Le
            Ld:
                r0 = 0
            Le:
                return r0
        }

        public java.lang.String getNamespace() throws com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException {
                r4 = this;
                long r0 = r4.mNsId
                r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto L14
                com.android.apksig.internal.apk.AndroidBinXmlParser$StringPool r0 = r4.mStringPool
                long r1 = r4.mNsId
                java.lang.String r0 = r0.getString(r1)
                goto L16
            L14:
                java.lang.String r0 = ""
            L16:
                return r0
        }

        public java.lang.String getStringValue() throws com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException {
                r5 = this;
                int r0 = r5.mValueType
                switch(r0) {
                    case 1: goto L5d;
                    case 3: goto L4d;
                    case 16: goto L46;
                    case 17: goto L2c;
                    case 18: goto L20;
                    default: goto L5;
                }
            L5:
                com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r0 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "Cannot coerce to string: value type "
                java.lang.StringBuilder r1 = r1.append(r2)
                int r2 = r5.mValueType
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L20:
                int r0 = r5.mValueData
                if (r0 == 0) goto L26
                r0 = 1
                goto L27
            L26:
                r0 = 0
            L27:
                java.lang.String r0 = java.lang.Boolean.toString(r0)
                return r0
            L2c:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "0x"
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r5.mValueData
                java.lang.String r1 = java.lang.Integer.toHexString(r1)
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
            L46:
                int r0 = r5.mValueData
                java.lang.String r0 = java.lang.Integer.toString(r0)
                return r0
            L4d:
                com.android.apksig.internal.apk.AndroidBinXmlParser$StringPool r0 = r5.mStringPool
                int r1 = r5.mValueData
                long r1 = (long) r1
                r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r1 = r1 & r3
                java.lang.String r0 = r0.getString(r1)
                return r0
            L5d:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "@"
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r5.mValueData
                java.lang.String r1 = java.lang.Integer.toHexString(r1)
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }

        public int getValueType() {
                r1 = this;
                int r0 = r1.mValueType
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class Chunk {
        static final int HEADER_MIN_SIZE_BYTES = 8;
        public static final int RES_XML_TYPE_END_ELEMENT = 259;
        public static final int RES_XML_TYPE_RESOURCE_MAP = 384;
        public static final int RES_XML_TYPE_START_ELEMENT = 258;
        public static final int TYPE_RES_XML = 3;
        public static final int TYPE_STRING_POOL = 1;
        private final java.nio.ByteBuffer mContents;
        private final java.nio.ByteBuffer mHeader;
        private final int mType;

        public Chunk(int r1, java.nio.ByteBuffer r2, java.nio.ByteBuffer r3) {
                r0 = this;
                r0.<init>()
                r0.mType = r1
                r0.mHeader = r2
                r0.mContents = r3
                return
        }

        public static com.android.apksig.internal.apk.AndroidBinXmlParser.Chunk get(java.nio.ByteBuffer r14) throws com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException {
                int r0 = r14.remaining()
                r1 = 0
                r2 = 8
                if (r0 >= r2) goto L11
                int r0 = r14.limit()
                r14.position(r0)
                return r1
            L11:
                int r0 = r14.position()
                int r3 = com.android.apksig.internal.apk.AndroidBinXmlParser.access$100(r14)
                int r4 = com.android.apksig.internal.apk.AndroidBinXmlParser.access$100(r14)
                long r5 = com.android.apksig.internal.apk.AndroidBinXmlParser.access$200(r14)
                r7 = 8
                long r7 = r5 - r7
                int r9 = r14.remaining()
                long r9 = (long) r9
                int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                if (r9 <= 0) goto L36
                int r2 = r14.limit()
                r14.position(r2)
                return r1
            L36:
                java.lang.String r1 = " bytes"
                if (r4 < r2) goto L7d
                long r9 = (long) r4
                int r2 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
                if (r2 > 0) goto L56
                int r1 = r0 + r4
                long r9 = (long) r0
                long r9 = r9 + r5
                com.android.apksig.internal.apk.AndroidBinXmlParser$Chunk r2 = new com.android.apksig.internal.apk.AndroidBinXmlParser$Chunk
                java.nio.ByteBuffer r11 = com.android.apksig.internal.apk.AndroidBinXmlParser.access$300(r14, r0, r1)
                long r12 = (long) r1
                java.nio.ByteBuffer r12 = com.android.apksig.internal.apk.AndroidBinXmlParser.access$400(r14, r12, r9)
                r2.<init>(r3, r11, r12)
                int r11 = (int) r9
                r14.position(r11)
                return r2
            L56:
                com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r2 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
                java.lang.StringBuilder r9 = new java.lang.StringBuilder
                r9.<init>()
                java.lang.String r10 = "Malformed chunk: header too long: "
                java.lang.StringBuilder r9 = r9.append(r10)
                java.lang.StringBuilder r9 = r9.append(r4)
                java.lang.String r10 = " bytes. Chunk size: "
                java.lang.StringBuilder r9 = r9.append(r10)
                java.lang.StringBuilder r9 = r9.append(r5)
                java.lang.StringBuilder r1 = r9.append(r1)
                java.lang.String r1 = r1.toString()
                r2.<init>(r1)
                throw r2
            L7d:
                com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r2 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
                java.lang.StringBuilder r9 = new java.lang.StringBuilder
                r9.<init>()
                java.lang.String r10 = "Malformed chunk: header too short: "
                java.lang.StringBuilder r9 = r9.append(r10)
                java.lang.StringBuilder r9 = r9.append(r4)
                java.lang.StringBuilder r1 = r9.append(r1)
                java.lang.String r1 = r1.toString()
                r2.<init>(r1)
                throw r2
        }

        public java.nio.ByteBuffer getContents() {
                r2 = this;
                java.nio.ByteBuffer r0 = r2.mContents
                java.nio.ByteBuffer r0 = r0.slice()
                java.nio.ByteBuffer r1 = r2.mContents
                java.nio.ByteOrder r1 = r1.order()
                r0.order(r1)
                return r0
        }

        public java.nio.ByteBuffer getHeader() {
                r2 = this;
                java.nio.ByteBuffer r0 = r2.mHeader
                java.nio.ByteBuffer r0 = r0.slice()
                java.nio.ByteBuffer r1 = r2.mHeader
                java.nio.ByteOrder r1 = r1.order()
                r0.order(r1)
                return r0
        }

        public int getType() {
                r1 = this;
                int r0 = r1.mType
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class ResourceMap {
        private final java.nio.ByteBuffer mChunkContents;
        private final int mEntryCount;

        public ResourceMap(com.android.apksig.internal.apk.AndroidBinXmlParser.Chunk r3) throws com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException {
                r2 = this;
                r2.<init>()
                java.nio.ByteBuffer r0 = r3.getContents()
                java.nio.ByteBuffer r0 = r0.slice()
                r2.mChunkContents = r0
                java.nio.ByteBuffer r0 = r2.mChunkContents
                java.nio.ByteBuffer r1 = r3.getContents()
                java.nio.ByteOrder r1 = r1.order()
                r0.order(r1)
                java.nio.ByteBuffer r0 = r2.mChunkContents
                int r0 = r0.remaining()
                int r0 = r0 / 4
                r2.mEntryCount = r0
                return
        }

        public int getResourceId(long r4) {
                r3 = this;
                r0 = 0
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r0 < 0) goto L18
                int r0 = r3.mEntryCount
                long r0 = (long) r0
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r0 < 0) goto Le
                goto L18
            Le:
                int r0 = (int) r4
                java.nio.ByteBuffer r1 = r3.mChunkContents
                int r2 = r0 * 4
                int r1 = r1.getInt(r2)
                return r1
            L18:
                r0 = 0
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class StringPool {
        private static final int FLAG_UTF8 = 256;
        private final java.util.Map<java.lang.Integer, java.lang.String> mCachedStrings;
        private final java.nio.ByteBuffer mChunkContents;
        private final int mStringCount;
        private final java.nio.ByteBuffer mStringsSection;
        private final boolean mUtf8Encoded;

        public StringPool(com.android.apksig.internal.apk.AndroidBinXmlParser.Chunk r23) throws com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException {
                r22 = this;
                r0 = r22
                r22.<init>()
                java.util.HashMap r1 = new java.util.HashMap
                r1.<init>()
                r0.mCachedStrings = r1
                java.nio.ByteBuffer r1 = r23.getHeader()
                int r2 = r1.remaining()
                r3 = 8
                r1.position(r3)
                int r3 = r1.remaining()
                r4 = 20
                if (r3 < r4) goto Lf3
                long r3 = com.android.apksig.internal.apk.AndroidBinXmlParser.access$200(r1)
                r5 = 2147483647(0x7fffffff, double:1.060997895E-314)
                int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r7 > 0) goto Ld6
                int r7 = (int) r3
                r0.mStringCount = r7
                long r7 = com.android.apksig.internal.apk.AndroidBinXmlParser.access$200(r1)
                int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
                if (r5 > 0) goto Lb7
                long r5 = com.android.apksig.internal.apk.AndroidBinXmlParser.access$200(r1)
                long r9 = com.android.apksig.internal.apk.AndroidBinXmlParser.access$200(r1)
                long r11 = com.android.apksig.internal.apk.AndroidBinXmlParser.access$200(r1)
                java.nio.ByteBuffer r13 = r23.getContents()
                int r14 = r0.mStringCount
                r15 = 0
                r17 = 0
                if (r14 <= 0) goto L9d
                r18 = r3
                long r3 = (long) r2
                long r3 = r9 - r3
                int r3 = (int) r3
                int r4 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
                if (r4 <= 0) goto L8f
                int r4 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
                if (r4 < 0) goto L64
                r20 = r7
                long r7 = (long) r2
                long r7 = r11 - r7
                int r4 = (int) r7
                goto L95
            L64:
                r20 = r7
                com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r4 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                r7.<init>()
                java.lang.String r8 = "Styles offset ("
                java.lang.StringBuilder r7 = r7.append(r8)
                java.lang.StringBuilder r7 = r7.append(r11)
                java.lang.String r8 = ") < strings offset ("
                java.lang.StringBuilder r7 = r7.append(r8)
                java.lang.StringBuilder r7 = r7.append(r9)
                java.lang.String r8 = ")"
                java.lang.StringBuilder r7 = r7.append(r8)
                java.lang.String r7 = r7.toString()
                r4.<init>(r7)
                throw r4
            L8f:
                r20 = r7
                int r4 = r13.remaining()
            L95:
                java.nio.ByteBuffer r7 = com.android.apksig.internal.apk.AndroidBinXmlParser.access$300(r13, r3, r4)
                r0.mStringsSection = r7
                goto La7
            L9d:
                r18 = r3
                r20 = r7
                java.nio.ByteBuffer r3 = java.nio.ByteBuffer.allocate(r17)
                r0.mStringsSection = r3
            La7:
                r3 = 256(0x100, double:1.265E-321)
                long r3 = r3 & r5
                int r3 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
                if (r3 == 0) goto Lb0
                r17 = 1
            Lb0:
                r3 = r17
                r0.mUtf8Encoded = r3
                r0.mChunkContents = r13
                return
            Lb7:
                r18 = r3
                r20 = r7
                com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r3 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.String r5 = "Too many styles: "
                java.lang.StringBuilder r4 = r4.append(r5)
                r5 = r20
                java.lang.StringBuilder r4 = r4.append(r5)
                java.lang.String r4 = r4.toString()
                r3.<init>(r4)
                throw r3
            Ld6:
                r18 = r3
                com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r3 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.String r5 = "Too many strings: "
                java.lang.StringBuilder r4 = r4.append(r5)
                r5 = r18
                java.lang.StringBuilder r4 = r4.append(r5)
                java.lang.String r4 = r4.toString()
                r3.<init>(r4)
                throw r3
            Lf3:
                com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r3 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.String r5 = "XML chunk's header too short. Required at least 20 bytes. Available: "
                java.lang.StringBuilder r4 = r4.append(r5)
                int r5 = r1.remaining()
                java.lang.StringBuilder r4 = r4.append(r5)
                java.lang.String r5 = " bytes"
                java.lang.StringBuilder r4 = r4.append(r5)
                java.lang.String r4 = r4.toString()
                r3.<init>(r4)
                throw r3
        }

        private static java.lang.String getLengthPrefixedUtf16EncodedString(java.nio.ByteBuffer r7) throws com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException {
                int r0 = com.android.apksig.internal.apk.AndroidBinXmlParser.access$100(r7)
                r1 = 32768(0x8000, float:4.5918E-41)
                r1 = r1 & r0
                if (r1 == 0) goto L14
                r1 = r0 & 32767(0x7fff, float:4.5916E-41)
                int r1 = r1 << 16
                int r2 = com.android.apksig.internal.apk.AndroidBinXmlParser.access$100(r7)
                r0 = r1 | r2
            L14:
                r1 = 1073741823(0x3fffffff, float:1.9999999)
                if (r0 > r1) goto L64
                int r1 = r0 * 2
                boolean r2 = r7.hasArray()
                if (r2 == 0) goto L37
                byte[] r2 = r7.array()
                int r3 = r7.arrayOffset()
                int r4 = r7.position()
                int r3 = r3 + r4
                int r4 = r7.position()
                int r4 = r4 + r1
                r7.position(r4)
                goto L3d
            L37:
                byte[] r2 = new byte[r1]
                r3 = 0
                r7.get(r2)
            L3d:
                int r4 = r3 + r1
                r4 = r2[r4]
                if (r4 != 0) goto L5c
                int r4 = r3 + r1
                int r4 = r4 + 1
                r4 = r2[r4]
                if (r4 != 0) goto L5c
                java.lang.String r4 = new java.lang.String     // Catch: java.io.UnsupportedEncodingException -> L53
                java.lang.String r5 = "UTF-16LE"
                r4.<init>(r2, r3, r1, r5)     // Catch: java.io.UnsupportedEncodingException -> L53
                return r4
            L53:
                r4 = move-exception
                java.lang.RuntimeException r5 = new java.lang.RuntimeException
                java.lang.String r6 = "UTF-16LE character encoding not supported"
                r5.<init>(r6, r4)
                throw r5
            L5c:
                com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r4 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
                java.lang.String r5 = "UTF-16 encoded form of string not NULL terminated"
                r4.<init>(r5)
                throw r4
            L64:
                com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r1 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = "String too long: "
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.StringBuilder r2 = r2.append(r0)
                java.lang.String r3 = " uint16s"
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.String r2 = r2.toString()
                r1.<init>(r2)
                throw r1
        }

        private static java.lang.String getLengthPrefixedUtf8EncodedString(java.nio.ByteBuffer r6) throws com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException {
                int r0 = com.android.apksig.internal.apk.AndroidBinXmlParser.access$600(r6)
                r1 = r0 & 128(0x80, float:1.8E-43)
                if (r1 == 0) goto L12
                r1 = r0 & 127(0x7f, float:1.78E-43)
                int r1 = r1 << 8
                int r2 = com.android.apksig.internal.apk.AndroidBinXmlParser.access$600(r6)
                r0 = r1 | r2
            L12:
                int r0 = com.android.apksig.internal.apk.AndroidBinXmlParser.access$600(r6)
                r1 = r0 & 128(0x80, float:1.8E-43)
                if (r1 == 0) goto L24
                r1 = r0 & 127(0x7f, float:1.78E-43)
                int r1 = r1 << 8
                int r2 = com.android.apksig.internal.apk.AndroidBinXmlParser.access$600(r6)
                r0 = r1 | r2
            L24:
                boolean r1 = r6.hasArray()
                if (r1 == 0) goto L40
                byte[] r1 = r6.array()
                int r2 = r6.arrayOffset()
                int r3 = r6.position()
                int r2 = r2 + r3
                int r3 = r6.position()
                int r3 = r3 + r0
                r6.position(r3)
                goto L46
            L40:
                byte[] r1 = new byte[r0]
                r2 = 0
                r6.get(r1)
            L46:
                int r3 = r2 + r0
                r3 = r1[r3]
                if (r3 != 0) goto L5d
                java.lang.String r3 = new java.lang.String     // Catch: java.io.UnsupportedEncodingException -> L54
                java.lang.String r4 = "UTF-8"
                r3.<init>(r1, r2, r0, r4)     // Catch: java.io.UnsupportedEncodingException -> L54
                return r3
            L54:
                r3 = move-exception
                java.lang.RuntimeException r4 = new java.lang.RuntimeException
                java.lang.String r5 = "UTF-8 character encoding not supported"
                r4.<init>(r5, r3)
                throw r4
            L5d:
                com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r3 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
                java.lang.String r4 = "UTF-8 encoded form of string not NULL terminated"
                r3.<init>(r4)
                throw r3
        }

        public java.lang.String getString(long r9) throws com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException {
                r8 = this;
                r0 = 0
                int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                java.lang.String r1 = "Unsuported string index: "
                if (r0 < 0) goto Lac
                int r0 = r8.mStringCount
                long r2 = (long) r0
                int r0 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
                java.lang.String r2 = ", max: "
                if (r0 >= 0) goto L89
                int r0 = (int) r9
                java.util.Map<java.lang.Integer, java.lang.String> r1 = r8.mCachedStrings
                java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
                java.lang.Object r1 = r1.get(r3)
                java.lang.String r1 = (java.lang.String) r1
                if (r1 == 0) goto L21
                return r1
            L21:
                java.nio.ByteBuffer r3 = r8.mChunkContents
                int r4 = r0 * 4
                long r3 = com.android.apksig.internal.apk.AndroidBinXmlParser.access$500(r3, r4)
                java.nio.ByteBuffer r5 = r8.mStringsSection
                int r5 = r5.capacity()
                long r5 = (long) r5
                int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r5 >= 0) goto L56
                java.nio.ByteBuffer r2 = r8.mStringsSection
                int r5 = (int) r3
                r2.position(r5)
                boolean r2 = r8.mUtf8Encoded
                if (r2 == 0) goto L45
                java.nio.ByteBuffer r2 = r8.mStringsSection
                java.lang.String r2 = getLengthPrefixedUtf8EncodedString(r2)
                goto L4b
            L45:
                java.nio.ByteBuffer r2 = r8.mStringsSection
                java.lang.String r2 = getLengthPrefixedUtf16EncodedString(r2)
            L4b:
                r1 = r2
                java.util.Map<java.lang.Integer, java.lang.String> r2 = r8.mCachedStrings
                java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
                r2.put(r5, r1)
                return r1
            L56:
                com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r5 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>()
                java.lang.String r7 = "Offset of string idx "
                java.lang.StringBuilder r6 = r6.append(r7)
                java.lang.StringBuilder r6 = r6.append(r0)
                java.lang.String r7 = " out of bounds: "
                java.lang.StringBuilder r6 = r6.append(r7)
                java.lang.StringBuilder r6 = r6.append(r3)
                java.lang.StringBuilder r2 = r6.append(r2)
                java.nio.ByteBuffer r6 = r8.mStringsSection
                int r6 = r6.capacity()
                int r6 = r6 + (-1)
                java.lang.StringBuilder r2 = r2.append(r6)
                java.lang.String r2 = r2.toString()
                r5.<init>(r2)
                throw r5
            L89:
                com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r0 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.StringBuilder r1 = r3.append(r1)
                java.lang.StringBuilder r1 = r1.append(r9)
                java.lang.StringBuilder r1 = r1.append(r2)
                int r2 = r8.mStringCount
                int r2 = r2 + (-1)
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            Lac:
                com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r0 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.StringBuilder r1 = r2.append(r1)
                java.lang.StringBuilder r1 = r1.append(r9)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class XmlParserException extends java.lang.Exception {
        private static final long serialVersionUID = 1;

        public XmlParserException(java.lang.String r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public XmlParserException(java.lang.String r1, java.lang.Throwable r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }
    }

    public AndroidBinXmlParser(java.nio.ByteBuffer r5) throws com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException {
            r4 = this;
            r4.<init>()
            r0 = 1
            r4.mCurrentEvent = r0
            java.nio.ByteOrder r0 = java.nio.ByteOrder.LITTLE_ENDIAN
            r5.order(r0)
            r0 = 0
        Lc:
            boolean r1 = r5.hasRemaining()
            if (r1 == 0) goto L23
            com.android.apksig.internal.apk.AndroidBinXmlParser$Chunk r1 = com.android.apksig.internal.apk.AndroidBinXmlParser.Chunk.get(r5)
            if (r1 != 0) goto L19
            goto L23
        L19:
            int r2 = r1.getType()
            r3 = 3
            if (r2 != r3) goto L22
            r0 = r1
            goto L23
        L22:
            goto Lc
        L23:
            if (r0 == 0) goto L2c
            java.nio.ByteBuffer r1 = r0.getContents()
            r4.mXml = r1
            return
        L2c:
            com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r1 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
            java.lang.String r2 = "No XML chunk in file"
            r1.<init>(r2)
            throw r1
    }

    static /* synthetic */ int access$100(java.nio.ByteBuffer r1) {
            int r0 = getUnsignedInt16(r1)
            return r0
    }

    static /* synthetic */ long access$200(java.nio.ByteBuffer r2) {
            long r0 = getUnsignedInt32(r2)
            return r0
    }

    static /* synthetic */ java.nio.ByteBuffer access$300(java.nio.ByteBuffer r1, int r2, int r3) {
            java.nio.ByteBuffer r0 = sliceFromTo(r1, r2, r3)
            return r0
    }

    static /* synthetic */ java.nio.ByteBuffer access$400(java.nio.ByteBuffer r1, long r2, long r4) {
            java.nio.ByteBuffer r0 = sliceFromTo(r1, r2, r4)
            return r0
    }

    static /* synthetic */ long access$500(java.nio.ByteBuffer r2, int r3) {
            long r0 = getUnsignedInt32(r2, r3)
            return r0
    }

    static /* synthetic */ int access$600(java.nio.ByteBuffer r1) {
            int r0 = getUnsignedInt8(r1)
            return r0
    }

    private com.android.apksig.internal.apk.AndroidBinXmlParser.Attribute getAttribute(int r4) {
            r3 = this;
            int r0 = r3.mCurrentEvent
            r1 = 3
            if (r0 != r1) goto L40
            if (r4 < 0) goto L38
            int r0 = r3.mCurrentElementAttributeCount
            if (r4 >= r0) goto L17
            r3.parseCurrentElementAttributesIfNotParsed()
            java.util.List<com.android.apksig.internal.apk.AndroidBinXmlParser$Attribute> r0 = r3.mCurrentElementAttributes
            java.lang.Object r0 = r0.get(r4)
            com.android.apksig.internal.apk.AndroidBinXmlParser$Attribute r0 = (com.android.apksig.internal.apk.AndroidBinXmlParser.Attribute) r0
            return r0
        L17:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "index must be <= attr count ("
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r3.mCurrentElementAttributeCount
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ")"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L38:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index must be >= 0"
            r0.<init>(r1)
            throw r0
        L40:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "Current event not a START_ELEMENT"
            r0.<init>(r1)
            throw r0
    }

    private static int getUnsignedInt16(java.nio.ByteBuffer r2) {
            short r0 = r2.getShort()
            r1 = 65535(0xffff, float:9.1834E-41)
            r0 = r0 & r1
            return r0
    }

    private static long getUnsignedInt32(java.nio.ByteBuffer r4) {
            int r0 = r4.getInt()
            long r0 = (long) r0
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            return r0
    }

    private static long getUnsignedInt32(java.nio.ByteBuffer r4, int r5) {
            int r0 = r4.getInt(r5)
            long r0 = (long) r0
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            return r0
    }

    private static int getUnsignedInt8(java.nio.ByteBuffer r1) {
            byte r0 = r1.get()
            r0 = r0 & 255(0xff, float:3.57E-43)
            return r0
    }

    private void parseCurrentElementAttributesIfNotParsed() {
            r27 = this;
            r0 = r27
            java.util.List<com.android.apksig.internal.apk.AndroidBinXmlParser$Attribute> r1 = r0.mCurrentElementAttributes
            if (r1 == 0) goto L7
            return
        L7:
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.mCurrentElementAttributeCount
            r1.<init>(r2)
            r0.mCurrentElementAttributes = r1
            r1 = 0
        L11:
            int r2 = r0.mCurrentElementAttributeCount
            if (r1 >= r2) goto L6c
            int r2 = r0.mCurrentElementAttrSizeBytes
            int r2 = r2 * r1
            java.nio.ByteBuffer r3 = r0.mCurrentElementAttributesContents
            int r4 = r0.mCurrentElementAttrSizeBytes
            int r4 = r4 + r2
            java.nio.ByteBuffer r3 = sliceFromTo(r3, r2, r4)
            long r14 = getUnsignedInt32(r3)
            long r16 = getUnsignedInt32(r3)
            int r4 = r3.position()
            int r4 = r4 + 7
            r3.position(r4)
            int r18 = getUnsignedInt8(r3)
            long r12 = getUnsignedInt32(r3)
            java.util.List<com.android.apksig.internal.apk.AndroidBinXmlParser$Attribute> r11 = r0.mCurrentElementAttributes
            com.android.apksig.internal.apk.AndroidBinXmlParser$Attribute r10 = new com.android.apksig.internal.apk.AndroidBinXmlParser$Attribute
            int r9 = (int) r12
            com.android.apksig.internal.apk.AndroidBinXmlParser$StringPool r7 = r0.mStringPool
            com.android.apksig.internal.apk.AndroidBinXmlParser$ResourceMap r8 = r0.mResourceMap
            r19 = 0
            r4 = r10
            r5 = r14
            r20 = r7
            r21 = r8
            r7 = r16
            r22 = r9
            r9 = r18
            r23 = r10
            r10 = r22
            r24 = r11
            r11 = r20
            r25 = r12
            r12 = r21
            r13 = r19
            r4.<init>(r5, r7, r9, r10, r11, r12, r13)
            r5 = r23
            r4 = r24
            r4.add(r5)
            int r1 = r1 + 1
            goto L11
        L6c:
            return
    }

    private static java.nio.ByteBuffer sliceFromTo(java.nio.ByteBuffer r6, int r7, int r8) {
            if (r7 < 0) goto L87
            if (r8 < r7) goto L64
            int r0 = r6.capacity()
            int r1 = r6.capacity()
            if (r8 > r1) goto L41
            int r1 = r6.limit()
            int r2 = r6.position()
            r3 = 0
            r6.position(r3)     // Catch: java.lang.Throwable -> L36
            r6.limit(r8)     // Catch: java.lang.Throwable -> L36
            r6.position(r7)     // Catch: java.lang.Throwable -> L36
            java.nio.ByteBuffer r4 = r6.slice()     // Catch: java.lang.Throwable -> L36
            java.nio.ByteOrder r5 = r6.order()     // Catch: java.lang.Throwable -> L36
            r4.order(r5)     // Catch: java.lang.Throwable -> L36
            r6.position(r3)
            r6.limit(r1)
            r6.position(r2)
            return r4
        L36:
            r4 = move-exception
            r6.position(r3)
            r6.limit(r1)
            r6.position(r2)
            throw r4
        L41:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "end > capacity: "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r8)
            java.lang.String r3 = " > "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L64:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "end < start: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r8)
            java.lang.String r2 = " < "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r7)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L87:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "start: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r7)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    private static java.nio.ByteBuffer sliceFromTo(java.nio.ByteBuffer r4, long r5, long r7) {
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 < 0) goto L64
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 < 0) goto L41
            int r0 = r4.capacity()
            int r1 = r4.capacity()
            long r1 = (long) r1
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 > 0) goto L1e
            int r1 = (int) r5
            int r2 = (int) r7
            java.nio.ByteBuffer r1 = sliceFromTo(r4, r1, r2)
            return r1
        L1e:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "end > capacity: "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r7)
            java.lang.String r3 = " > "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L41:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "end < start: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r7)
            java.lang.String r2 = " < "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L64:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "start: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public boolean getAttributeBooleanValue(int r2) throws com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException {
            r1 = this;
            com.android.apksig.internal.apk.AndroidBinXmlParser$Attribute r0 = r1.getAttribute(r2)
            boolean r0 = r0.getBooleanValue()
            return r0
    }

    public int getAttributeCount() {
            r2 = this;
            int r0 = r2.mCurrentEvent
            r1 = 3
            if (r0 == r1) goto L7
            r0 = -1
            return r0
        L7:
            int r0 = r2.mCurrentElementAttributeCount
            return r0
    }

    public int getAttributeIntValue(int r2) throws com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException {
            r1 = this;
            com.android.apksig.internal.apk.AndroidBinXmlParser$Attribute r0 = r1.getAttribute(r2)
            int r0 = r0.getIntValue()
            return r0
    }

    public java.lang.String getAttributeName(int r2) throws com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException {
            r1 = this;
            com.android.apksig.internal.apk.AndroidBinXmlParser$Attribute r0 = r1.getAttribute(r2)
            java.lang.String r0 = r0.getName()
            return r0
    }

    public int getAttributeNameResourceId(int r2) throws com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException {
            r1 = this;
            com.android.apksig.internal.apk.AndroidBinXmlParser$Attribute r0 = r1.getAttribute(r2)
            int r0 = r0.getNameResourceId()
            return r0
    }

    public java.lang.String getAttributeNamespace(int r2) throws com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException {
            r1 = this;
            com.android.apksig.internal.apk.AndroidBinXmlParser$Attribute r0 = r1.getAttribute(r2)
            java.lang.String r0 = r0.getNamespace()
            return r0
    }

    public java.lang.String getAttributeStringValue(int r2) throws com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException {
            r1 = this;
            com.android.apksig.internal.apk.AndroidBinXmlParser$Attribute r0 = r1.getAttribute(r2)
            java.lang.String r0 = r0.getStringValue()
            return r0
    }

    public int getAttributeValueType(int r3) throws com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException {
            r2 = this;
            com.android.apksig.internal.apk.AndroidBinXmlParser$Attribute r0 = r2.getAttribute(r3)
            int r0 = r0.getValueType()
            switch(r0) {
                case 1: goto L13;
                case 3: goto L11;
                case 16: goto Lf;
                case 17: goto Lf;
                case 18: goto Ld;
                default: goto Lb;
            }
        Lb:
            r1 = 0
            return r1
        Ld:
            r1 = 4
            return r1
        Lf:
            r1 = 2
            return r1
        L11:
            r1 = 1
            return r1
        L13:
            r1 = 3
            return r1
    }

    public int getDepth() {
            r1 = this;
            int r0 = r1.mDepth
            return r0
    }

    public int getEventType() {
            r1 = this;
            int r0 = r1.mCurrentEvent
            return r0
    }

    public java.lang.String getName() {
            r2 = this;
            int r0 = r2.mCurrentEvent
            r1 = 3
            if (r0 == r1) goto Lc
            int r0 = r2.mCurrentEvent
            r1 = 4
            if (r0 == r1) goto Lc
            r0 = 0
            return r0
        Lc:
            java.lang.String r0 = r2.mCurrentElementName
            return r0
    }

    public java.lang.String getNamespace() {
            r2 = this;
            int r0 = r2.mCurrentEvent
            r1 = 3
            if (r0 == r1) goto Lc
            int r0 = r2.mCurrentEvent
            r1 = 4
            if (r0 == r1) goto Lc
            r0 = 0
            return r0
        Lc:
            java.lang.String r0 = r2.mCurrentElementNamespace
            return r0
    }

    public int next() throws com.android.apksig.internal.apk.AndroidBinXmlParser.XmlParserException {
            r18 = this;
            r0 = r18
            int r1 = r0.mCurrentEvent
            r2 = 4
            if (r1 != r2) goto Ld
            int r1 = r0.mDepth
            int r1 = r1 + (-1)
            r0.mDepth = r1
        Ld:
            java.nio.ByteBuffer r1 = r0.mXml
            boolean r1 = r1.hasRemaining()
            if (r1 == 0) goto L1a5
            java.nio.ByteBuffer r1 = r0.mXml
            com.android.apksig.internal.apk.AndroidBinXmlParser$Chunk r1 = com.android.apksig.internal.apk.AndroidBinXmlParser.Chunk.get(r1)
            if (r1 != 0) goto L1f
            goto L1a5
        L1f:
            int r3 = r1.getType()
            java.lang.String r4 = ""
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            java.lang.String r7 = " bytes"
            java.lang.String r8 = "Named element encountered before string pool"
            r9 = 0
            switch(r3) {
                case 1: goto L18f;
                case 258: goto La7;
                case 259: goto L49;
                case 384: goto L34;
                default: goto L32;
            }
        L32:
            goto L1a3
        L34:
            com.android.apksig.internal.apk.AndroidBinXmlParser$ResourceMap r3 = r0.mResourceMap
            if (r3 != 0) goto L41
            com.android.apksig.internal.apk.AndroidBinXmlParser$ResourceMap r3 = new com.android.apksig.internal.apk.AndroidBinXmlParser$ResourceMap
            r3.<init>(r1)
            r0.mResourceMap = r3
            goto L1a3
        L41:
            com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r2 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
            java.lang.String r3 = "Multiple resource maps not supported"
            r2.<init>(r3)
            throw r2
        L49:
            com.android.apksig.internal.apk.AndroidBinXmlParser$StringPool r3 = r0.mStringPool
            if (r3 == 0) goto La1
            java.nio.ByteBuffer r3 = r1.getContents()
            int r8 = r3.remaining()
            r10 = 8
            if (r8 < r10) goto L80
            long r7 = getUnsignedInt32(r3)
            long r10 = getUnsignedInt32(r3)
            com.android.apksig.internal.apk.AndroidBinXmlParser$StringPool r12 = r0.mStringPool
            java.lang.String r12 = r12.getString(r10)
            r0.mCurrentElementName = r12
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r5 != 0) goto L6f
            goto L75
        L6f:
            com.android.apksig.internal.apk.AndroidBinXmlParser$StringPool r4 = r0.mStringPool
            java.lang.String r4 = r4.getString(r7)
        L75:
            r0.mCurrentElementNamespace = r4
            r0.mCurrentEvent = r2
            r0.mCurrentElementAttributes = r9
            r0.mCurrentElementAttributesContents = r9
            int r2 = r0.mCurrentEvent
            return r2
        L80:
            com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r2 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "End element chunk too short. Need at least 8 bytes. Available: "
            java.lang.StringBuilder r4 = r4.append(r5)
            int r5 = r3.remaining()
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.String r4 = r4.toString()
            r2.<init>(r4)
            throw r2
        La1:
            com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r2 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
            r2.<init>(r8)
            throw r2
        La7:
            com.android.apksig.internal.apk.AndroidBinXmlParser$StringPool r2 = r0.mStringPool
            if (r2 == 0) goto L189
            java.nio.ByteBuffer r2 = r1.getContents()
            int r3 = r2.remaining()
            r8 = 20
            if (r3 < r8) goto L168
            long r7 = getUnsignedInt32(r2)
            long r10 = getUnsignedInt32(r2)
            int r3 = getUnsignedInt16(r2)
            int r12 = getUnsignedInt16(r2)
            int r13 = getUnsignedInt16(r2)
            long r14 = (long) r3
            long r5 = (long) r13
            r16 = r10
            long r9 = (long) r12
            long r5 = r5 * r9
            long r14 = r14 + r5
            r5 = 0
            r2.position(r5)
            int r5 = r2.remaining()
            java.lang.String r6 = ", max: "
            if (r3 > r5) goto L143
            int r5 = r2.remaining()
            long r9 = (long) r5
            int r5 = (r14 > r9 ? 1 : (r14 == r9 ? 0 : -1))
            if (r5 > 0) goto L11e
            com.android.apksig.internal.apk.AndroidBinXmlParser$StringPool r5 = r0.mStringPool
            r9 = r16
            java.lang.String r5 = r5.getString(r9)
            r0.mCurrentElementName = r5
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r5 != 0) goto Lfc
            goto L102
        Lfc:
            com.android.apksig.internal.apk.AndroidBinXmlParser$StringPool r4 = r0.mStringPool
            java.lang.String r4 = r4.getString(r7)
        L102:
            r0.mCurrentElementNamespace = r4
            r0.mCurrentElementAttributeCount = r13
            r4 = 0
            r0.mCurrentElementAttributes = r4
            r0.mCurrentElementAttrSizeBytes = r12
            long r4 = (long) r3
            java.nio.ByteBuffer r4 = sliceFromTo(r2, r4, r14)
            r0.mCurrentElementAttributesContents = r4
            int r4 = r0.mDepth
            int r4 = r4 + 1
            r0.mDepth = r4
            r4 = 3
            r0.mCurrentEvent = r4
            int r4 = r0.mCurrentEvent
            return r4
        L11e:
            com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r4 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r11 = "Attributes end offset out of bounds: "
            java.lang.StringBuilder r5 = r5.append(r11)
            java.lang.StringBuilder r5 = r5.append(r14)
            java.lang.StringBuilder r5 = r5.append(r6)
            int r6 = r2.remaining()
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L143:
            com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r4 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r11 = "Attributes start offset out of bounds: "
            java.lang.StringBuilder r5 = r5.append(r11)
            java.lang.StringBuilder r5 = r5.append(r3)
            java.lang.StringBuilder r5 = r5.append(r6)
            int r6 = r2.remaining()
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L168:
            com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r3 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Start element chunk too short. Need at least 20 bytes. Available: "
            java.lang.StringBuilder r4 = r4.append(r5)
            int r5 = r2.remaining()
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L189:
            com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r2 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
            r2.<init>(r8)
            throw r2
        L18f:
            com.android.apksig.internal.apk.AndroidBinXmlParser$StringPool r3 = r0.mStringPool
            if (r3 != 0) goto L19b
            com.android.apksig.internal.apk.AndroidBinXmlParser$StringPool r3 = new com.android.apksig.internal.apk.AndroidBinXmlParser$StringPool
            r3.<init>(r1)
            r0.mStringPool = r3
            goto L1a3
        L19b:
            com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException r2 = new com.android.apksig.internal.apk.AndroidBinXmlParser$XmlParserException
            java.lang.String r3 = "Multiple string pools not supported"
            r2.<init>(r3)
            throw r2
        L1a3:
            goto Ld
        L1a5:
            r1 = 2
            r0.mCurrentEvent = r1
            int r1 = r0.mCurrentEvent
            return r1
    }
}
