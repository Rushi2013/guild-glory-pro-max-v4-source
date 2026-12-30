.class public final Lcom/github/megatronking/stringfog/xor/StringFogImpl;
.super Ljava/lang/Object;
.source "StringFogImpl.java"

# interfaces
.implements Lcom/github/megatronking/stringfog/IStringFog;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static xor([B[B)[B
    .locals 6
    .param p0, "data"    # [B
    .param p1, "key"    # [B

    .line 44
    array-length v0, p0

    .line 45
    .local v0, "len":I
    array-length v1, p1

    .line 46
    .local v1, "lenKey":I
    const/4 v2, 0x0

    .line 47
    .local v2, "i":I
    const/4 v3, 0x0

    .line 48
    .local v3, "j":I
    :goto_0
    if-ge v2, v0, :cond_1

    .line 49
    if-lt v3, v1, :cond_0

    .line 50
    const/4 v3, 0x0

    .line 52
    :cond_0
    aget-byte v4, p0, v2

    aget-byte v5, p1, v3

    xor-int/2addr v4, v5

    int-to-byte v4, v4

    aput-byte v4, p0, v2

    .line 53
    add-int/lit8 v2, v2, 0x1

    .line 54
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 56
    :cond_1
    return-object p0
.end method


# virtual methods
.method public decrypt([B[B)Ljava/lang/String;
    .locals 3
    .param p1, "data"    # [B
    .param p2, "key"    # [B

    .line 35
    new-instance v0, Ljava/lang/String;

    invoke-static {p1, p2}, Lcom/github/megatronking/stringfog/xor/StringFogImpl;->xor([B[B)[B

    move-result-object v1

    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v0, v1, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    return-object v0
.end method

.method public encrypt(Ljava/lang/String;[B)[B
    .locals 1
    .param p1, "data"    # Ljava/lang/String;
    .param p2, "key"    # [B

    .line 30
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v0

    invoke-static {v0, p2}, Lcom/github/megatronking/stringfog/xor/StringFogImpl;->xor([B[B)[B

    move-result-object v0

    return-object v0
.end method

.method public shouldFog(Ljava/lang/String;)Z
    .locals 1
    .param p1, "data"    # Ljava/lang/String;

    .line 40
    const/4 v0, 0x1

    return v0
.end method
