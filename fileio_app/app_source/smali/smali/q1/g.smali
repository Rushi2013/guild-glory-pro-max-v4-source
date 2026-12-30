.class public abstract Lq1/g;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/List;

.field public static final b:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    const-string v10, "SAC"

    .line 2
    .line 3
    const-string v11, "US"

    .line 4
    .line 5
    const-string v0, "IND"

    .line 6
    .line 7
    const-string v1, "BD"

    .line 8
    .line 9
    const-string v2, "SG"

    .line 10
    .line 11
    const-string v3, "ID"

    .line 12
    .line 13
    const-string v4, "PK"

    .line 14
    .line 15
    const-string v5, "VN"

    .line 16
    .line 17
    const-string v6, "TH"

    .line 18
    .line 19
    const-string v7, "ME"

    .line 20
    .line 21
    const-string v8, "BR"

    .line 22
    .line 23
    const-string v9, "NA"

    .line 24
    .line 25
    filled-new-array/range {v0 .. v11}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Ls1/m;->H([Ljava/lang/Object;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sput-object v0, Lq1/g;->a:Ljava/util/List;

    .line 34
    .line 35
    new-instance v0, Lr1/g;

    .line 36
    .line 37
    const-string v1, "BR_RANK"

    .line 38
    .line 39
    const-string v2, "BR Ranked"

    .line 40
    .line 41
    invoke-direct {v0, v1, v2}, Lr1/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    new-instance v1, Lr1/g;

    .line 45
    .line 46
    const-string v2, "BR_CLASSIC"

    .line 47
    .line 48
    const-string v3, "BR Classic"

    .line 49
    .line 50
    invoke-direct {v1, v2, v3}, Lr1/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    filled-new-array {v0, v1}, [Lr1/g;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-static {v0}, Ls1/m;->H([Ljava/lang/Object;)Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    sput-object v0, Lq1/g;->b:Ljava/util/List;

    .line 62
    .line 63
    return-void
.end method

.method public static final a(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "mode"

    .line 2
    .line 3
    invoke-static {p0, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "BR_CLASSIC"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    const-string p0, "BR Classic"

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-string p0, "BR Ranked"

    .line 18
    .line 19
    :goto_0
    return-object p0
.end method

.method public static final b(I)I
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    if-gt p0, v0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/16 v1, 0x28

    .line 6
    .line 7
    if-lt p0, v1, :cond_1

    .line 8
    .line 9
    return v1

    .line 10
    :cond_1
    add-int/lit8 p0, p0, 0x2

    .line 11
    .line 12
    div-int/2addr p0, v0

    .line 13
    mul-int/2addr p0, v0

    .line 14
    invoke-static {p0, v0, v1}, La/a;->u(III)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public static final c(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p0, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "BR_CLASSIC"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-string v0, "BR_RANK"

    .line 16
    .line 17
    :goto_0
    return-object v0
.end method
