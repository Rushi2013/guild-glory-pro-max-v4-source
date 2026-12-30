.class public final Lcom/github/megatronking/stringfog/Base64;
.super Ljava/lang/Object;
.source "Base64.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/github/megatronking/stringfog/Base64$Decoder;,
        Lcom/github/megatronking/stringfog/Base64$Encoder;,
        Lcom/github/megatronking/stringfog/Base64$Coder;
    }
.end annotation


# static fields
.field private static final CRLF:I = 0x4

.field public static final DEFAULT:I = 0x0

.field public static final NO_PADDING:I = 0x1

.field public static final NO_WRAP:I = 0x2

.field private static final URL_SAFE:I = 0x8


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 697
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static decode(Ljava/lang/String;I)[B
    .locals 1
    .param p0, "str"    # Ljava/lang/String;
    .param p1, "flags"    # I

    .line 110
    invoke-virtual {p0}, Ljava/lang/String;->getBytes()[B

    move-result-object v0

    invoke-static {v0, p1}, Lcom/github/megatronking/stringfog/Base64;->decode([BI)[B

    move-result-object v0

    return-object v0
.end method

.method public static decode([BI)[B
    .locals 2
    .param p0, "input"    # [B
    .param p1, "flags"    # I

    .line 128
    const/4 v0, 0x0

    array-length v1, p0

    invoke-static {p0, v0, v1, p1}, Lcom/github/megatronking/stringfog/Base64;->decode([BIII)[B

    move-result-object v0

    return-object v0
.end method

.method private static decode([BIII)[B
    .locals 5
    .param p0, "input"    # [B
    .param p1, "offset"    # I
    .param p2, "len"    # I
    .param p3, "flags"    # I

    .line 150
    new-instance v0, Lcom/github/megatronking/stringfog/Base64$Decoder;

    mul-int/lit8 v1, p2, 0x3

    div-int/lit8 v1, v1, 0x4

    new-array v1, v1, [B

    const/4 v2, 0x0

    invoke-direct {v0, p3, v1, v2}, Lcom/github/megatronking/stringfog/Base64$Decoder;-><init>(I[BLcom/github/megatronking/stringfog/Base64$Decoder-IA;)V

    .line 152
    .local v0, "decoder":Lcom/github/megatronking/stringfog/Base64$Decoder;
    const/4 v1, 0x1

    invoke-virtual {v0, p0, p1, p2, v1}, Lcom/github/megatronking/stringfog/Base64$Decoder;->process([BIIZ)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 157
    iget v1, v0, Lcom/github/megatronking/stringfog/Base64$Decoder;->op:I

    iget-object v2, v0, Lcom/github/megatronking/stringfog/Base64$Decoder;->output:[B

    array-length v2, v2

    if-ne v1, v2, :cond_0

    .line 158
    iget-object v1, v0, Lcom/github/megatronking/stringfog/Base64$Decoder;->output:[B

    return-object v1

    .line 163
    :cond_0
    iget v1, v0, Lcom/github/megatronking/stringfog/Base64$Decoder;->op:I

    new-array v1, v1, [B

    .line 164
    .local v1, "temp":[B
    iget-object v2, v0, Lcom/github/megatronking/stringfog/Base64$Decoder;->output:[B

    iget v3, v0, Lcom/github/megatronking/stringfog/Base64$Decoder;->op:I

    const/4 v4, 0x0

    invoke-static {v2, v4, v1, v4, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 165
    return-object v1

    .line 153
    .end local v1    # "temp":[B
    :cond_1
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "bad base-64"

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public static encode(Ljava/lang/String;I)[B
    .locals 1
    .param p0, "str"    # Ljava/lang/String;
    .param p1, "flags"    # I

    .line 443
    invoke-virtual {p0}, Ljava/lang/String;->getBytes()[B

    move-result-object v0

    invoke-static {v0, p1}, Lcom/github/megatronking/stringfog/Base64;->encode([BI)[B

    move-result-object v0

    return-object v0
.end method

.method public static encode([BI)[B
    .locals 2
    .param p0, "input"    # [B
    .param p1, "flags"    # I

    .line 456
    const/4 v0, 0x0

    array-length v1, p0

    invoke-static {p0, v0, v1, p1}, Lcom/github/megatronking/stringfog/Base64;->encode([BIII)[B

    move-result-object v0

    return-object v0
.end method

.method private static encode([BIII)[B
    .locals 5
    .param p0, "input"    # [B
    .param p1, "offset"    # I
    .param p2, "len"    # I
    .param p3, "flags"    # I

    .line 472
    new-instance v0, Lcom/github/megatronking/stringfog/Base64$Encoder;

    const/4 v1, 0x0

    invoke-direct {v0, p3, v1, v1}, Lcom/github/megatronking/stringfog/Base64$Encoder;-><init>(I[BLcom/github/megatronking/stringfog/Base64$Encoder-IA;)V

    .line 475
    .local v0, "encoder":Lcom/github/megatronking/stringfog/Base64$Encoder;
    div-int/lit8 v1, p2, 0x3

    mul-int/lit8 v1, v1, 0x4

    .line 478
    .local v1, "output_len":I
    iget-boolean v2, v0, Lcom/github/megatronking/stringfog/Base64$Encoder;->do_padding:Z

    if-eqz v2, :cond_0

    .line 479
    rem-int/lit8 v2, p2, 0x3

    if-lez v2, :cond_1

    .line 480
    add-int/lit8 v1, v1, 0x4

    goto :goto_0

    .line 483
    :cond_0
    rem-int/lit8 v2, p2, 0x3

    packed-switch v2, :pswitch_data_0

    goto :goto_0

    .line 486
    :pswitch_0
    add-int/lit8 v1, v1, 0x3

    goto :goto_0

    .line 485
    :pswitch_1
    add-int/lit8 v1, v1, 0x2

    goto :goto_0

    .line 484
    :pswitch_2
    nop

    .line 491
    :cond_1
    :goto_0
    iget-boolean v2, v0, Lcom/github/megatronking/stringfog/Base64$Encoder;->do_newline:Z

    const/4 v3, 0x1

    if-eqz v2, :cond_3

    if-lez p2, :cond_3

    .line 492
    add-int/lit8 v2, p2, -0x1

    div-int/lit8 v2, v2, 0x39

    add-int/2addr v2, v3

    .line 493
    iget-boolean v4, v0, Lcom/github/megatronking/stringfog/Base64$Encoder;->do_cr:Z

    if-eqz v4, :cond_2

    const/4 v4, 0x2

    goto :goto_1

    :cond_2
    move v4, v3

    :goto_1
    mul-int/2addr v2, v4

    add-int/2addr v1, v2

    .line 496
    :cond_3
    new-array v2, v1, [B

    iput-object v2, v0, Lcom/github/megatronking/stringfog/Base64$Encoder;->output:[B

    .line 497
    invoke-virtual {v0, p0, p1, p2, v3}, Lcom/github/megatronking/stringfog/Base64$Encoder;->process([BIIZ)Z

    .line 499
    iget-object v2, v0, Lcom/github/megatronking/stringfog/Base64$Encoder;->output:[B

    return-object v2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
