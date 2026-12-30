.class public final LL/n;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final e:LL/n;


# instance fields
.field public a:I

.field public b:I

.field public final c:LN/b;

.field public d:[Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LL/n;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v2, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-direct {v0, v1, v1, v2, v3}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LL/n;->e:LL/n;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(II[Ljava/lang/Object;LN/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LL/n;->a:I

    .line 5
    .line 6
    iput p2, p0, LL/n;->b:I

    .line 7
    .line 8
    iput-object p4, p0, LL/n;->c:LN/b;

    .line 9
    .line 10
    iput-object p3, p0, LL/n;->d:[Ljava/lang/Object;

    .line 11
    .line 12
    return-void
.end method

.method public static j(ILjava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;ILN/b;)LL/n;
    .locals 12

    .line 1
    move-object v1, p1

    .line 2
    move-object v2, p2

    .line 3
    move-object/from16 v4, p4

    .line 4
    .line 5
    move-object/from16 v5, p5

    .line 6
    .line 7
    move/from16 v0, p6

    .line 8
    .line 9
    move-object/from16 v8, p7

    .line 10
    .line 11
    const/16 v3, 0x1e

    .line 12
    .line 13
    const/4 v9, 0x0

    .line 14
    if-le v0, v3, :cond_0

    .line 15
    .line 16
    new-instance v0, LL/n;

    .line 17
    .line 18
    filled-new-array {p1, p2, v4, v5}, [Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-direct {v0, v9, v9, v1, v8}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 23
    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_0
    move v3, p0

    .line 27
    invoke-static {p0, v0}, La/a;->G(II)I

    .line 28
    .line 29
    .line 30
    move-result v10

    .line 31
    move v6, p3

    .line 32
    invoke-static {p3, v0}, La/a;->G(II)I

    .line 33
    .line 34
    .line 35
    move-result v7

    .line 36
    const/4 v11, 0x1

    .line 37
    if-eq v10, v7, :cond_2

    .line 38
    .line 39
    const/4 v0, 0x3

    .line 40
    const/4 v3, 0x2

    .line 41
    const/4 v6, 0x4

    .line 42
    if-ge v10, v7, :cond_1

    .line 43
    .line 44
    new-array v6, v6, [Ljava/lang/Object;

    .line 45
    .line 46
    aput-object v1, v6, v9

    .line 47
    .line 48
    aput-object v2, v6, v11

    .line 49
    .line 50
    aput-object v4, v6, v3

    .line 51
    .line 52
    aput-object v5, v6, v0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    new-array v6, v6, [Ljava/lang/Object;

    .line 56
    .line 57
    aput-object v4, v6, v9

    .line 58
    .line 59
    aput-object v5, v6, v11

    .line 60
    .line 61
    aput-object v1, v6, v3

    .line 62
    .line 63
    aput-object v2, v6, v0

    .line 64
    .line 65
    :goto_0
    new-instance v0, LL/n;

    .line 66
    .line 67
    shl-int v1, v11, v10

    .line 68
    .line 69
    shl-int v2, v11, v7

    .line 70
    .line 71
    or-int/2addr v1, v2

    .line 72
    invoke-direct {v0, v1, v9, v6, v8}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 73
    .line 74
    .line 75
    return-object v0

    .line 76
    :cond_2
    add-int/lit8 v7, v0, 0x5

    .line 77
    .line 78
    move v0, p0

    .line 79
    move-object v1, p1

    .line 80
    move-object v2, p2

    .line 81
    move v3, p3

    .line 82
    move-object/from16 v4, p4

    .line 83
    .line 84
    move-object/from16 v5, p5

    .line 85
    .line 86
    move v6, v7

    .line 87
    move-object/from16 v7, p7

    .line 88
    .line 89
    invoke-static/range {v0 .. v7}, LL/n;->j(ILjava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;ILN/b;)LL/n;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    new-instance v1, LL/n;

    .line 94
    .line 95
    shl-int v2, v11, v10

    .line 96
    .line 97
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-direct {v1, v9, v2, v0, v8}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 102
    .line 103
    .line 104
    return-object v1
.end method


# virtual methods
.method public final a(IIILjava/lang/Object;Ljava/lang/Object;ILN/b;)[Ljava/lang/Object;
    .locals 11

    .line 1
    move-object v0, p0

    .line 2
    move v1, p1

    .line 3
    iget-object v2, v0, LL/n;->d:[Ljava/lang/Object;

    .line 4
    .line 5
    aget-object v4, v2, v1

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v4, :cond_0

    .line 9
    .line 10
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v3, v2

    .line 16
    :goto_0
    invoke-virtual {p0, p1}, LL/n;->x(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    add-int/lit8 v9, p6, 0x5

    .line 21
    .line 22
    move v6, p3

    .line 23
    move-object v7, p4

    .line 24
    move-object/from16 v8, p5

    .line 25
    .line 26
    move-object/from16 v10, p7

    .line 27
    .line 28
    invoke-static/range {v3 .. v10}, LL/n;->j(ILjava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;ILN/b;)LL/n;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    move v4, p2

    .line 33
    invoke-virtual {p0, p2}, LL/n;->t(I)I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    add-int/lit8 v5, v4, 0x1

    .line 38
    .line 39
    iget-object v6, v0, LL/n;->d:[Ljava/lang/Object;

    .line 40
    .line 41
    add-int/lit8 v7, v4, -0x1

    .line 42
    .line 43
    array-length v8, v6

    .line 44
    add-int/lit8 v8, v8, -0x1

    .line 45
    .line 46
    new-array v8, v8, [Ljava/lang/Object;

    .line 47
    .line 48
    const/4 v9, 0x6

    .line 49
    invoke-static {v6, v8, v2, p1, v9}, Ls1/k;->v0([Ljava/lang/Object;[Ljava/lang/Object;III)V

    .line 50
    .line 51
    .line 52
    add-int/lit8 v2, v1, 0x2

    .line 53
    .line 54
    invoke-static {v6, v8, p1, v2, v5}, Ls1/k;->t0([Ljava/lang/Object;[Ljava/lang/Object;III)V

    .line 55
    .line 56
    .line 57
    aput-object v3, v8, v7

    .line 58
    .line 59
    array-length v1, v6

    .line 60
    invoke-static {v6, v8, v4, v5, v1}, Ls1/k;->t0([Ljava/lang/Object;[Ljava/lang/Object;III)V

    .line 61
    .line 62
    .line 63
    return-object v8
.end method

.method public final b()I
    .locals 4

    .line 1
    iget v0, p0, LL/n;->b:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LL/n;->d:[Ljava/lang/Object;

    .line 6
    .line 7
    array-length v0, v0

    .line 8
    div-int/lit8 v0, v0, 0x2

    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    iget v0, p0, LL/n;->a:I

    .line 12
    .line 13
    invoke-static {v0}, Ljava/lang/Integer;->bitCount(I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    mul-int/lit8 v1, v0, 0x2

    .line 18
    .line 19
    iget-object v2, p0, LL/n;->d:[Ljava/lang/Object;

    .line 20
    .line 21
    array-length v2, v2

    .line 22
    :goto_0
    if-ge v1, v2, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0, v1}, LL/n;->s(I)LL/n;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v3}, LL/n;->b()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    add-int/2addr v0, v3

    .line 33
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return v0
.end method

.method public final c(Ljava/lang/Object;)Z
    .locals 5

    .line 1
    iget-object v0, p0, LL/n;->d:[Ljava/lang/Object;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-static {v1, v0}, La/a;->O(II)LI1/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, La/a;->M(LI1/d;)LI1/b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget v2, v0, LI1/b;->d:I

    .line 14
    .line 15
    iget v3, v0, LI1/b;->e:I

    .line 16
    .line 17
    iget v0, v0, LI1/b;->f:I

    .line 18
    .line 19
    if-lez v0, :cond_0

    .line 20
    .line 21
    if-le v2, v3, :cond_1

    .line 22
    .line 23
    :cond_0
    if-gez v0, :cond_3

    .line 24
    .line 25
    if-gt v3, v2, :cond_3

    .line 26
    .line 27
    :cond_1
    :goto_0
    iget-object v4, p0, LL/n;->d:[Ljava/lang/Object;

    .line 28
    .line 29
    aget-object v4, v4, v2

    .line 30
    .line 31
    invoke-static {p1, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_2

    .line 36
    .line 37
    const/4 p1, 0x1

    .line 38
    return p1

    .line 39
    :cond_2
    if-eq v2, v3, :cond_3

    .line 40
    .line 41
    add-int/2addr v2, v0

    .line 42
    goto :goto_0

    .line 43
    :cond_3
    return v1
.end method

.method public final d(IILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p1, p2}, La/a;->G(II)I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    shl-int/2addr v0, v1

    .line 7
    invoke-virtual {p0, v0}, LL/n;->h(I)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, v0}, LL/n;->f(I)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iget-object p2, p0, LL/n;->d:[Ljava/lang/Object;

    .line 18
    .line 19
    aget-object p1, p2, p1

    .line 20
    .line 21
    invoke-static {p3, p1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    return p1

    .line 26
    :cond_0
    invoke-virtual {p0, v0}, LL/n;->i(I)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0, v0}, LL/n;->t(I)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-virtual {p0, v0}, LL/n;->s(I)LL/n;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/16 v1, 0x1e

    .line 41
    .line 42
    if-ne p2, v1, :cond_1

    .line 43
    .line 44
    invoke-virtual {v0, p3}, LL/n;->c(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    return p1

    .line 49
    :cond_1
    add-int/lit8 p2, p2, 0x5

    .line 50
    .line 51
    invoke-virtual {v0, p1, p2, p3}, LL/n;->d(IILjava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    return p1

    .line 56
    :cond_2
    const/4 p1, 0x0

    .line 57
    return p1
.end method

.method public final e(LL/n;)Z
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    iget v1, p0, LL/n;->b:I

    .line 6
    .line 7
    iget v2, p1, LL/n;->b:I

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    if-eq v1, v2, :cond_1

    .line 11
    .line 12
    return v3

    .line 13
    :cond_1
    iget v1, p0, LL/n;->a:I

    .line 14
    .line 15
    iget v2, p1, LL/n;->a:I

    .line 16
    .line 17
    if-eq v1, v2, :cond_2

    .line 18
    .line 19
    return v3

    .line 20
    :cond_2
    iget-object v1, p0, LL/n;->d:[Ljava/lang/Object;

    .line 21
    .line 22
    array-length v1, v1

    .line 23
    move v2, v3

    .line 24
    :goto_0
    if-ge v2, v1, :cond_4

    .line 25
    .line 26
    iget-object v4, p0, LL/n;->d:[Ljava/lang/Object;

    .line 27
    .line 28
    aget-object v4, v4, v2

    .line 29
    .line 30
    iget-object v5, p1, LL/n;->d:[Ljava/lang/Object;

    .line 31
    .line 32
    aget-object v5, v5, v2

    .line 33
    .line 34
    if-eq v4, v5, :cond_3

    .line 35
    .line 36
    return v3

    .line 37
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_4
    return v0
.end method

.method public final f(I)I
    .locals 1

    .line 1
    iget v0, p0, LL/n;->a:I

    .line 2
    .line 3
    add-int/lit8 p1, p1, -0x1

    .line 4
    .line 5
    and-int/2addr p1, v0

    .line 6
    invoke-static {p1}, Ljava/lang/Integer;->bitCount(I)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    mul-int/lit8 p1, p1, 0x2

    .line 11
    .line 12
    return p1
.end method

.method public final g(IILjava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p1, p2}, La/a;->G(II)I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    shl-int/2addr v0, v1

    .line 7
    invoke-virtual {p0, v0}, LL/n;->h(I)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0, v0}, LL/n;->f(I)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iget-object p2, p0, LL/n;->d:[Ljava/lang/Object;

    .line 19
    .line 20
    aget-object p2, p2, p1

    .line 21
    .line 22
    invoke-static {p3, p2}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0, p1}, LL/n;->x(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :cond_0
    return-object v2

    .line 34
    :cond_1
    invoke-virtual {p0, v0}, LL/n;->i(I)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_7

    .line 39
    .line 40
    invoke-virtual {p0, v0}, LL/n;->t(I)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    invoke-virtual {p0, v0}, LL/n;->s(I)LL/n;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const/16 v1, 0x1e

    .line 49
    .line 50
    if-ne p2, v1, :cond_6

    .line 51
    .line 52
    iget-object p1, v0, LL/n;->d:[Ljava/lang/Object;

    .line 53
    .line 54
    array-length p1, p1

    .line 55
    const/4 p2, 0x0

    .line 56
    invoke-static {p2, p1}, La/a;->O(II)LI1/d;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-static {p1}, La/a;->M(LI1/d;)LI1/b;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iget p2, p1, LI1/b;->d:I

    .line 65
    .line 66
    iget v1, p1, LI1/b;->e:I

    .line 67
    .line 68
    iget p1, p1, LI1/b;->f:I

    .line 69
    .line 70
    if-lez p1, :cond_2

    .line 71
    .line 72
    if-le p2, v1, :cond_3

    .line 73
    .line 74
    :cond_2
    if-gez p1, :cond_5

    .line 75
    .line 76
    if-gt v1, p2, :cond_5

    .line 77
    .line 78
    :cond_3
    :goto_0
    iget-object v3, v0, LL/n;->d:[Ljava/lang/Object;

    .line 79
    .line 80
    aget-object v3, v3, p2

    .line 81
    .line 82
    invoke-static {p3, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    if-eqz v3, :cond_4

    .line 87
    .line 88
    invoke-virtual {v0, p2}, LL/n;->x(I)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    goto :goto_1

    .line 93
    :cond_4
    if-eq p2, v1, :cond_5

    .line 94
    .line 95
    add-int/2addr p2, p1

    .line 96
    goto :goto_0

    .line 97
    :cond_5
    :goto_1
    return-object v2

    .line 98
    :cond_6
    add-int/lit8 p2, p2, 0x5

    .line 99
    .line 100
    invoke-virtual {v0, p1, p2, p3}, LL/n;->g(IILjava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    return-object p1

    .line 105
    :cond_7
    return-object v2
.end method

.method public final h(I)Z
    .locals 1

    .line 1
    iget v0, p0, LL/n;->a:I

    .line 2
    .line 3
    and-int/2addr p1, v0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    return p1
.end method

.method public final i(I)Z
    .locals 1

    .line 1
    iget v0, p0, LL/n;->b:I

    .line 2
    .line 3
    and-int/2addr p1, v0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    return p1
.end method

.method public final k(ILO/q;)LL/n;
    .locals 3

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p2, LO/q;->h:I

    .line 5
    .line 6
    add-int/lit8 v0, v0, -0x1

    .line 7
    .line 8
    invoke-virtual {p2, v0}, LO/q;->e(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1}, LL/n;->x(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p2, LO/q;->f:Ljava/lang/Object;

    .line 16
    .line 17
    iget-object v0, p0, LL/n;->d:[Ljava/lang/Object;

    .line 18
    .line 19
    array-length v1, v0

    .line 20
    const/4 v2, 0x2

    .line 21
    if-ne v1, v2, :cond_0

    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    return-object p1

    .line 25
    :cond_0
    iget-object v1, p2, LO/q;->d:LN/b;

    .line 26
    .line 27
    iget-object v2, p0, LL/n;->c:LN/b;

    .line 28
    .line 29
    if-ne v2, v1, :cond_1

    .line 30
    .line 31
    invoke-static {p1, v0}, La/a;->j(I[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, LL/n;->d:[Ljava/lang/Object;

    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_1
    invoke-static {p1, v0}, La/a;->j(I[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-instance v0, LL/n;

    .line 43
    .line 44
    iget-object p2, p2, LO/q;->d:LN/b;

    .line 45
    .line 46
    const/4 v1, 0x0

    .line 47
    invoke-direct {v0, v1, v1, p1, p2}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 48
    .line 49
    .line 50
    return-object v0
.end method

.method public final l(ILjava/lang/Object;Ljava/lang/Object;ILO/q;)LL/n;
    .locals 10

    .line 1
    invoke-static {p1, p4}, La/a;->G(II)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    shl-int v0, v1, v0

    .line 7
    .line 8
    invoke-virtual {p0, v0}, LL/n;->h(I)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const-string v3, "copyOf(this, size)"

    .line 13
    .line 14
    iget-object v4, p0, LL/n;->c:LN/b;

    .line 15
    .line 16
    if-eqz v2, :cond_4

    .line 17
    .line 18
    invoke-virtual {p0, v0}, LL/n;->f(I)I

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    iget-object v2, p0, LL/n;->d:[Ljava/lang/Object;

    .line 23
    .line 24
    aget-object v2, v2, v5

    .line 25
    .line 26
    invoke-static {p2, v2}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0, v5}, LL/n;->x(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iput-object p1, p5, LO/q;->f:Ljava/lang/Object;

    .line 37
    .line 38
    invoke-virtual {p0, v5}, LL/n;->x(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-ne p1, p3, :cond_0

    .line 43
    .line 44
    return-object p0

    .line 45
    :cond_0
    iget-object p1, p5, LO/q;->d:LN/b;

    .line 46
    .line 47
    if-ne v4, p1, :cond_1

    .line 48
    .line 49
    iget-object p1, p0, LL/n;->d:[Ljava/lang/Object;

    .line 50
    .line 51
    add-int/2addr v5, v1

    .line 52
    aput-object p3, p1, v5

    .line 53
    .line 54
    move-object p2, p0

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    iget p1, p5, LO/q;->g:I

    .line 57
    .line 58
    add-int/2addr p1, v1

    .line 59
    iput p1, p5, LO/q;->g:I

    .line 60
    .line 61
    iget-object p1, p0, LL/n;->d:[Ljava/lang/Object;

    .line 62
    .line 63
    array-length p2, p1

    .line 64
    invoke-static {p1, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-static {p1, v3}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    add-int/2addr v5, v1

    .line 72
    aput-object p3, p1, v5

    .line 73
    .line 74
    new-instance p2, LL/n;

    .line 75
    .line 76
    iget p3, p0, LL/n;->a:I

    .line 77
    .line 78
    iget p4, p0, LL/n;->b:I

    .line 79
    .line 80
    iget-object p5, p5, LO/q;->d:LN/b;

    .line 81
    .line 82
    invoke-direct {p2, p3, p4, p1, p5}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 83
    .line 84
    .line 85
    :goto_0
    return-object p2

    .line 86
    :cond_2
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    iget v2, p5, LO/q;->h:I

    .line 90
    .line 91
    add-int/2addr v2, v1

    .line 92
    invoke-virtual {p5, v2}, LO/q;->e(I)V

    .line 93
    .line 94
    .line 95
    iget-object p5, p5, LO/q;->d:LN/b;

    .line 96
    .line 97
    if-ne v4, p5, :cond_3

    .line 98
    .line 99
    move-object v2, p0

    .line 100
    move v3, v5

    .line 101
    move v4, v0

    .line 102
    move v5, p1

    .line 103
    move-object v6, p2

    .line 104
    move-object v7, p3

    .line 105
    move v8, p4

    .line 106
    move-object v9, p5

    .line 107
    invoke-virtual/range {v2 .. v9}, LL/n;->a(IIILjava/lang/Object;Ljava/lang/Object;ILN/b;)[Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    iput-object p1, p0, LL/n;->d:[Ljava/lang/Object;

    .line 112
    .line 113
    iget p1, p0, LL/n;->a:I

    .line 114
    .line 115
    xor-int/2addr p1, v0

    .line 116
    iput p1, p0, LL/n;->a:I

    .line 117
    .line 118
    iget p1, p0, LL/n;->b:I

    .line 119
    .line 120
    or-int/2addr p1, v0

    .line 121
    iput p1, p0, LL/n;->b:I

    .line 122
    .line 123
    move-object p2, p0

    .line 124
    goto :goto_1

    .line 125
    :cond_3
    move-object v2, p0

    .line 126
    move v3, v5

    .line 127
    move v4, v0

    .line 128
    move v5, p1

    .line 129
    move-object v6, p2

    .line 130
    move-object v7, p3

    .line 131
    move v8, p4

    .line 132
    move-object v9, p5

    .line 133
    invoke-virtual/range {v2 .. v9}, LL/n;->a(IIILjava/lang/Object;Ljava/lang/Object;ILN/b;)[Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    new-instance p2, LL/n;

    .line 138
    .line 139
    iget p3, p0, LL/n;->a:I

    .line 140
    .line 141
    xor-int/2addr p3, v0

    .line 142
    iget p4, p0, LL/n;->b:I

    .line 143
    .line 144
    or-int/2addr p4, v0

    .line 145
    invoke-direct {p2, p3, p4, p1, p5}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 146
    .line 147
    .line 148
    :goto_1
    return-object p2

    .line 149
    :cond_4
    invoke-virtual {p0, v0}, LL/n;->i(I)Z

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    if-eqz v2, :cond_c

    .line 154
    .line 155
    invoke-virtual {p0, v0}, LL/n;->t(I)I

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    invoke-virtual {p0, v0}, LL/n;->s(I)LL/n;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    const/16 v4, 0x1e

    .line 164
    .line 165
    if-ne p4, v4, :cond_a

    .line 166
    .line 167
    iget-object p1, v2, LL/n;->d:[Ljava/lang/Object;

    .line 168
    .line 169
    array-length p1, p1

    .line 170
    const/4 p4, 0x0

    .line 171
    invoke-static {p4, p1}, La/a;->O(II)LI1/d;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    invoke-static {p1}, La/a;->M(LI1/d;)LI1/b;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    iget v4, p1, LI1/b;->d:I

    .line 180
    .line 181
    iget v5, p1, LI1/b;->e:I

    .line 182
    .line 183
    iget p1, p1, LI1/b;->f:I

    .line 184
    .line 185
    if-lez p1, :cond_5

    .line 186
    .line 187
    if-le v4, v5, :cond_6

    .line 188
    .line 189
    :cond_5
    if-gez p1, :cond_9

    .line 190
    .line 191
    if-gt v5, v4, :cond_9

    .line 192
    .line 193
    :cond_6
    :goto_2
    iget-object v6, v2, LL/n;->d:[Ljava/lang/Object;

    .line 194
    .line 195
    aget-object v6, v6, v4

    .line 196
    .line 197
    invoke-static {p2, v6}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v6

    .line 201
    if-eqz v6, :cond_8

    .line 202
    .line 203
    invoke-virtual {v2, v4}, LL/n;->x(I)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    iput-object p1, p5, LO/q;->f:Ljava/lang/Object;

    .line 208
    .line 209
    iget-object p1, p5, LO/q;->d:LN/b;

    .line 210
    .line 211
    iget-object p2, v2, LL/n;->c:LN/b;

    .line 212
    .line 213
    if-ne p2, p1, :cond_7

    .line 214
    .line 215
    iget-object p1, v2, LL/n;->d:[Ljava/lang/Object;

    .line 216
    .line 217
    add-int/2addr v4, v1

    .line 218
    aput-object p3, p1, v4

    .line 219
    .line 220
    move-object p2, v2

    .line 221
    goto :goto_3

    .line 222
    :cond_7
    iget p1, p5, LO/q;->g:I

    .line 223
    .line 224
    add-int/2addr p1, v1

    .line 225
    iput p1, p5, LO/q;->g:I

    .line 226
    .line 227
    iget-object p1, v2, LL/n;->d:[Ljava/lang/Object;

    .line 228
    .line 229
    array-length p2, p1

    .line 230
    invoke-static {p1, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    invoke-static {p1, v3}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    add-int/2addr v4, v1

    .line 238
    aput-object p3, p1, v4

    .line 239
    .line 240
    new-instance p2, LL/n;

    .line 241
    .line 242
    iget-object p3, p5, LO/q;->d:LN/b;

    .line 243
    .line 244
    invoke-direct {p2, p4, p4, p1, p3}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 245
    .line 246
    .line 247
    goto :goto_3

    .line 248
    :cond_8
    if-eq v4, v5, :cond_9

    .line 249
    .line 250
    add-int/2addr v4, p1

    .line 251
    goto :goto_2

    .line 252
    :cond_9
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 253
    .line 254
    .line 255
    iget p1, p5, LO/q;->h:I

    .line 256
    .line 257
    add-int/2addr p1, v1

    .line 258
    invoke-virtual {p5, p1}, LO/q;->e(I)V

    .line 259
    .line 260
    .line 261
    iget-object p1, v2, LL/n;->d:[Ljava/lang/Object;

    .line 262
    .line 263
    invoke-static {p1, p4, p2, p3}, La/a;->i([Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    new-instance p2, LL/n;

    .line 268
    .line 269
    iget-object p3, p5, LO/q;->d:LN/b;

    .line 270
    .line 271
    invoke-direct {p2, p4, p4, p1, p3}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 272
    .line 273
    .line 274
    goto :goto_3

    .line 275
    :cond_a
    add-int/lit8 v8, p4, 0x5

    .line 276
    .line 277
    move-object v4, v2

    .line 278
    move v5, p1

    .line 279
    move-object v6, p2

    .line 280
    move-object v7, p3

    .line 281
    move-object v9, p5

    .line 282
    invoke-virtual/range {v4 .. v9}, LL/n;->l(ILjava/lang/Object;Ljava/lang/Object;ILO/q;)LL/n;

    .line 283
    .line 284
    .line 285
    move-result-object p2

    .line 286
    :goto_3
    if-ne v2, p2, :cond_b

    .line 287
    .line 288
    return-object p0

    .line 289
    :cond_b
    iget-object p1, p5, LO/q;->d:LN/b;

    .line 290
    .line 291
    invoke-virtual {p0, v0, p2, p1}, LL/n;->r(ILL/n;LN/b;)LL/n;

    .line 292
    .line 293
    .line 294
    move-result-object p1

    .line 295
    return-object p1

    .line 296
    :cond_c
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 297
    .line 298
    .line 299
    iget p1, p5, LO/q;->h:I

    .line 300
    .line 301
    add-int/2addr p1, v1

    .line 302
    invoke-virtual {p5, p1}, LO/q;->e(I)V

    .line 303
    .line 304
    .line 305
    iget-object p1, p5, LO/q;->d:LN/b;

    .line 306
    .line 307
    invoke-virtual {p0, v0}, LL/n;->f(I)I

    .line 308
    .line 309
    .line 310
    move-result p4

    .line 311
    if-ne v4, p1, :cond_d

    .line 312
    .line 313
    iget-object p1, p0, LL/n;->d:[Ljava/lang/Object;

    .line 314
    .line 315
    invoke-static {p1, p4, p2, p3}, La/a;->i([Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object p1

    .line 319
    iput-object p1, p0, LL/n;->d:[Ljava/lang/Object;

    .line 320
    .line 321
    iget p1, p0, LL/n;->a:I

    .line 322
    .line 323
    or-int/2addr p1, v0

    .line 324
    iput p1, p0, LL/n;->a:I

    .line 325
    .line 326
    move-object p3, p0

    .line 327
    goto :goto_4

    .line 328
    :cond_d
    iget-object p5, p0, LL/n;->d:[Ljava/lang/Object;

    .line 329
    .line 330
    invoke-static {p5, p4, p2, p3}, La/a;->i([Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object p2

    .line 334
    new-instance p3, LL/n;

    .line 335
    .line 336
    iget p4, p0, LL/n;->a:I

    .line 337
    .line 338
    or-int/2addr p4, v0

    .line 339
    iget p5, p0, LL/n;->b:I

    .line 340
    .line 341
    invoke-direct {p3, p4, p5, p2, p1}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 342
    .line 343
    .line 344
    :goto_4
    return-object p3
.end method

.method public final m(LL/n;ILN/a;LO/q;)LL/n;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v10, p4

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual/range {p0 .. p0}, LL/n;->b()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget v2, v3, LN/a;->a:I

    .line 18
    .line 19
    add-int/2addr v2, v1

    .line 20
    iput v2, v3, LN/a;->a:I

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_0
    const/4 v11, 0x1

    .line 24
    const/16 v4, 0x1e

    .line 25
    .line 26
    const/4 v12, 0x0

    .line 27
    if-le v2, v4, :cond_8

    .line 28
    .line 29
    iget-object v2, v10, LO/q;->d:LN/b;

    .line 30
    .line 31
    iget v4, v1, LL/n;->b:I

    .line 32
    .line 33
    iget-object v4, v0, LL/n;->d:[Ljava/lang/Object;

    .line 34
    .line 35
    array-length v5, v4

    .line 36
    iget-object v6, v1, LL/n;->d:[Ljava/lang/Object;

    .line 37
    .line 38
    array-length v6, v6

    .line 39
    add-int/2addr v5, v6

    .line 40
    invoke-static {v4, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    const-string v5, "copyOf(this, newSize)"

    .line 45
    .line 46
    invoke-static {v4, v5}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object v6, v0, LL/n;->d:[Ljava/lang/Object;

    .line 50
    .line 51
    array-length v6, v6

    .line 52
    iget-object v7, v1, LL/n;->d:[Ljava/lang/Object;

    .line 53
    .line 54
    array-length v7, v7

    .line 55
    invoke-static {v12, v7}, La/a;->O(II)LI1/d;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    invoke-static {v7}, La/a;->M(LI1/d;)LI1/b;

    .line 60
    .line 61
    .line 62
    move-result-object v7

    .line 63
    iget v8, v7, LI1/b;->d:I

    .line 64
    .line 65
    iget v9, v7, LI1/b;->e:I

    .line 66
    .line 67
    iget v7, v7, LI1/b;->f:I

    .line 68
    .line 69
    if-lez v7, :cond_1

    .line 70
    .line 71
    if-le v8, v9, :cond_2

    .line 72
    .line 73
    :cond_1
    if-gez v7, :cond_4

    .line 74
    .line 75
    if-gt v9, v8, :cond_4

    .line 76
    .line 77
    :cond_2
    :goto_0
    iget-object v10, v1, LL/n;->d:[Ljava/lang/Object;

    .line 78
    .line 79
    aget-object v10, v10, v8

    .line 80
    .line 81
    invoke-virtual {v0, v10}, LL/n;->c(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v10

    .line 85
    if-nez v10, :cond_3

    .line 86
    .line 87
    iget-object v10, v1, LL/n;->d:[Ljava/lang/Object;

    .line 88
    .line 89
    aget-object v13, v10, v8

    .line 90
    .line 91
    aput-object v13, v4, v6

    .line 92
    .line 93
    add-int/lit8 v13, v6, 0x1

    .line 94
    .line 95
    add-int/lit8 v14, v8, 0x1

    .line 96
    .line 97
    aget-object v10, v10, v14

    .line 98
    .line 99
    aput-object v10, v4, v13

    .line 100
    .line 101
    add-int/lit8 v6, v6, 0x2

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_3
    iget v10, v3, LN/a;->a:I

    .line 105
    .line 106
    add-int/2addr v10, v11

    .line 107
    iput v10, v3, LN/a;->a:I

    .line 108
    .line 109
    :goto_1
    if-eq v8, v9, :cond_4

    .line 110
    .line 111
    add-int/2addr v8, v7

    .line 112
    goto :goto_0

    .line 113
    :cond_4
    iget-object v3, v0, LL/n;->d:[Ljava/lang/Object;

    .line 114
    .line 115
    array-length v3, v3

    .line 116
    if-ne v6, v3, :cond_5

    .line 117
    .line 118
    move-object v1, v0

    .line 119
    goto :goto_2

    .line 120
    :cond_5
    iget-object v3, v1, LL/n;->d:[Ljava/lang/Object;

    .line 121
    .line 122
    array-length v3, v3

    .line 123
    if-ne v6, v3, :cond_6

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_6
    array-length v1, v4

    .line 127
    if-ne v6, v1, :cond_7

    .line 128
    .line 129
    new-instance v1, LL/n;

    .line 130
    .line 131
    invoke-direct {v1, v12, v12, v4, v2}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 132
    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_7
    new-instance v1, LL/n;

    .line 136
    .line 137
    invoke-static {v4, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    invoke-static {v3, v5}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    invoke-direct {v1, v12, v12, v3, v2}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 145
    .line 146
    .line 147
    :goto_2
    return-object v1

    .line 148
    :cond_8
    iget v4, v0, LL/n;->b:I

    .line 149
    .line 150
    iget v5, v1, LL/n;->b:I

    .line 151
    .line 152
    or-int/2addr v4, v5

    .line 153
    iget v5, v0, LL/n;->a:I

    .line 154
    .line 155
    iget v6, v1, LL/n;->a:I

    .line 156
    .line 157
    xor-int v7, v5, v6

    .line 158
    .line 159
    not-int v8, v4

    .line 160
    and-int/2addr v7, v8

    .line 161
    and-int/2addr v5, v6

    .line 162
    move v13, v7

    .line 163
    :goto_3
    if-eqz v5, :cond_a

    .line 164
    .line 165
    invoke-static {v5}, Ljava/lang/Integer;->lowestOneBit(I)I

    .line 166
    .line 167
    .line 168
    move-result v6

    .line 169
    invoke-virtual {v0, v6}, LL/n;->f(I)I

    .line 170
    .line 171
    .line 172
    move-result v7

    .line 173
    iget-object v8, v0, LL/n;->d:[Ljava/lang/Object;

    .line 174
    .line 175
    aget-object v7, v8, v7

    .line 176
    .line 177
    invoke-virtual {v1, v6}, LL/n;->f(I)I

    .line 178
    .line 179
    .line 180
    move-result v8

    .line 181
    iget-object v9, v1, LL/n;->d:[Ljava/lang/Object;

    .line 182
    .line 183
    aget-object v8, v9, v8

    .line 184
    .line 185
    invoke-static {v7, v8}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v7

    .line 189
    if-eqz v7, :cond_9

    .line 190
    .line 191
    or-int v7, v13, v6

    .line 192
    .line 193
    move v13, v7

    .line 194
    goto :goto_4

    .line 195
    :cond_9
    or-int/2addr v4, v6

    .line 196
    :goto_4
    xor-int/2addr v5, v6

    .line 197
    goto :goto_3

    .line 198
    :cond_a
    and-int v5, v4, v13

    .line 199
    .line 200
    if-nez v5, :cond_b

    .line 201
    .line 202
    move v5, v11

    .line 203
    goto :goto_5

    .line 204
    :cond_b
    move v5, v12

    .line 205
    :goto_5
    const/4 v6, 0x0

    .line 206
    if-eqz v5, :cond_1f

    .line 207
    .line 208
    iget-object v5, v10, LO/q;->d:LN/b;

    .line 209
    .line 210
    iget-object v7, v0, LL/n;->c:LN/b;

    .line 211
    .line 212
    invoke-static {v7, v5}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v5

    .line 216
    if-eqz v5, :cond_c

    .line 217
    .line 218
    iget v5, v0, LL/n;->a:I

    .line 219
    .line 220
    if-ne v5, v13, :cond_c

    .line 221
    .line 222
    iget v5, v0, LL/n;->b:I

    .line 223
    .line 224
    if-ne v5, v4, :cond_c

    .line 225
    .line 226
    move-object v14, v0

    .line 227
    goto :goto_6

    .line 228
    :cond_c
    invoke-static {v13}, Ljava/lang/Integer;->bitCount(I)I

    .line 229
    .line 230
    .line 231
    move-result v5

    .line 232
    mul-int/lit8 v5, v5, 0x2

    .line 233
    .line 234
    invoke-static {v4}, Ljava/lang/Integer;->bitCount(I)I

    .line 235
    .line 236
    .line 237
    move-result v7

    .line 238
    add-int/2addr v7, v5

    .line 239
    new-array v5, v7, [Ljava/lang/Object;

    .line 240
    .line 241
    new-instance v7, LL/n;

    .line 242
    .line 243
    invoke-direct {v7, v13, v4, v5, v6}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 244
    .line 245
    .line 246
    move-object v14, v7

    .line 247
    :goto_6
    move v15, v4

    .line 248
    move/from16 v16, v12

    .line 249
    .line 250
    :goto_7
    if-eqz v15, :cond_19

    .line 251
    .line 252
    invoke-static {v15}, Ljava/lang/Integer;->lowestOneBit(I)I

    .line 253
    .line 254
    .line 255
    move-result v9

    .line 256
    iget-object v8, v14, LL/n;->d:[Ljava/lang/Object;

    .line 257
    .line 258
    array-length v4, v8

    .line 259
    sub-int/2addr v4, v11

    .line 260
    sub-int v17, v4, v16

    .line 261
    .line 262
    invoke-virtual {v0, v9}, LL/n;->i(I)Z

    .line 263
    .line 264
    .line 265
    move-result v4

    .line 266
    if-eqz v4, :cond_11

    .line 267
    .line 268
    invoke-virtual {v0, v9}, LL/n;->t(I)I

    .line 269
    .line 270
    .line 271
    move-result v4

    .line 272
    invoke-virtual {v0, v4}, LL/n;->s(I)LL/n;

    .line 273
    .line 274
    .line 275
    move-result-object v4

    .line 276
    invoke-virtual {v1, v9}, LL/n;->i(I)Z

    .line 277
    .line 278
    .line 279
    move-result v5

    .line 280
    if-eqz v5, :cond_e

    .line 281
    .line 282
    invoke-virtual {v1, v9}, LL/n;->t(I)I

    .line 283
    .line 284
    .line 285
    move-result v5

    .line 286
    invoke-virtual {v1, v5}, LL/n;->s(I)LL/n;

    .line 287
    .line 288
    .line 289
    move-result-object v5

    .line 290
    add-int/lit8 v6, v2, 0x5

    .line 291
    .line 292
    invoke-virtual {v4, v5, v6, v3, v10}, LL/n;->m(LL/n;ILN/a;LO/q;)LL/n;

    .line 293
    .line 294
    .line 295
    move-result-object v4

    .line 296
    :cond_d
    move-object/from16 v18, v8

    .line 297
    .line 298
    move v12, v9

    .line 299
    goto/16 :goto_d

    .line 300
    .line 301
    :cond_e
    invoke-virtual {v1, v9}, LL/n;->h(I)Z

    .line 302
    .line 303
    .line 304
    move-result v5

    .line 305
    if-eqz v5, :cond_d

    .line 306
    .line 307
    invoke-virtual {v1, v9}, LL/n;->f(I)I

    .line 308
    .line 309
    .line 310
    move-result v5

    .line 311
    iget-object v6, v1, LL/n;->d:[Ljava/lang/Object;

    .line 312
    .line 313
    aget-object v6, v6, v5

    .line 314
    .line 315
    invoke-virtual {v1, v5}, LL/n;->x(I)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v7

    .line 319
    iget v5, v10, LO/q;->h:I

    .line 320
    .line 321
    if-eqz v6, :cond_f

    .line 322
    .line 323
    invoke-virtual {v6}, Ljava/lang/Object;->hashCode()I

    .line 324
    .line 325
    .line 326
    move-result v18

    .line 327
    goto :goto_8

    .line 328
    :cond_f
    move/from16 v18, v12

    .line 329
    .line 330
    :goto_8
    add-int/lit8 v19, v2, 0x5

    .line 331
    .line 332
    move v12, v5

    .line 333
    move/from16 v5, v18

    .line 334
    .line 335
    move-object/from16 v18, v8

    .line 336
    .line 337
    move/from16 v8, v19

    .line 338
    .line 339
    move/from16 v20, v9

    .line 340
    .line 341
    move-object/from16 v9, p4

    .line 342
    .line 343
    invoke-virtual/range {v4 .. v9}, LL/n;->l(ILjava/lang/Object;Ljava/lang/Object;ILO/q;)LL/n;

    .line 344
    .line 345
    .line 346
    move-result-object v4

    .line 347
    iget v5, v10, LO/q;->h:I

    .line 348
    .line 349
    if-ne v5, v12, :cond_10

    .line 350
    .line 351
    iget v5, v3, LN/a;->a:I

    .line 352
    .line 353
    add-int/2addr v5, v11

    .line 354
    iput v5, v3, LN/a;->a:I

    .line 355
    .line 356
    :cond_10
    move/from16 v12, v20

    .line 357
    .line 358
    goto/16 :goto_d

    .line 359
    .line 360
    :cond_11
    move-object/from16 v18, v8

    .line 361
    .line 362
    move v12, v9

    .line 363
    invoke-virtual {v1, v12}, LL/n;->i(I)Z

    .line 364
    .line 365
    .line 366
    move-result v4

    .line 367
    if-eqz v4, :cond_15

    .line 368
    .line 369
    invoke-virtual {v1, v12}, LL/n;->t(I)I

    .line 370
    .line 371
    .line 372
    move-result v4

    .line 373
    invoke-virtual {v1, v4}, LL/n;->s(I)LL/n;

    .line 374
    .line 375
    .line 376
    move-result-object v4

    .line 377
    invoke-virtual {v0, v12}, LL/n;->h(I)Z

    .line 378
    .line 379
    .line 380
    move-result v5

    .line 381
    if-eqz v5, :cond_18

    .line 382
    .line 383
    invoke-virtual {v0, v12}, LL/n;->f(I)I

    .line 384
    .line 385
    .line 386
    move-result v5

    .line 387
    iget-object v6, v0, LL/n;->d:[Ljava/lang/Object;

    .line 388
    .line 389
    aget-object v6, v6, v5

    .line 390
    .line 391
    if-eqz v6, :cond_12

    .line 392
    .line 393
    invoke-virtual {v6}, Ljava/lang/Object;->hashCode()I

    .line 394
    .line 395
    .line 396
    move-result v7

    .line 397
    goto :goto_9

    .line 398
    :cond_12
    const/4 v7, 0x0

    .line 399
    :goto_9
    add-int/lit8 v8, v2, 0x5

    .line 400
    .line 401
    invoke-virtual {v4, v7, v8, v6}, LL/n;->d(IILjava/lang/Object;)Z

    .line 402
    .line 403
    .line 404
    move-result v7

    .line 405
    if-eqz v7, :cond_13

    .line 406
    .line 407
    iget v5, v3, LN/a;->a:I

    .line 408
    .line 409
    add-int/2addr v5, v11

    .line 410
    iput v5, v3, LN/a;->a:I

    .line 411
    .line 412
    goto :goto_d

    .line 413
    :cond_13
    invoke-virtual {v0, v5}, LL/n;->x(I)Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    move-result-object v7

    .line 417
    if-eqz v6, :cond_14

    .line 418
    .line 419
    invoke-virtual {v6}, Ljava/lang/Object;->hashCode()I

    .line 420
    .line 421
    .line 422
    move-result v5

    .line 423
    goto :goto_a

    .line 424
    :cond_14
    const/4 v5, 0x0

    .line 425
    :goto_a
    move-object/from16 v9, p4

    .line 426
    .line 427
    invoke-virtual/range {v4 .. v9}, LL/n;->l(ILjava/lang/Object;Ljava/lang/Object;ILO/q;)LL/n;

    .line 428
    .line 429
    .line 430
    move-result-object v4

    .line 431
    goto :goto_d

    .line 432
    :cond_15
    invoke-virtual {v0, v12}, LL/n;->f(I)I

    .line 433
    .line 434
    .line 435
    move-result v4

    .line 436
    iget-object v5, v0, LL/n;->d:[Ljava/lang/Object;

    .line 437
    .line 438
    aget-object v21, v5, v4

    .line 439
    .line 440
    invoke-virtual {v0, v4}, LL/n;->x(I)Ljava/lang/Object;

    .line 441
    .line 442
    .line 443
    move-result-object v22

    .line 444
    invoke-virtual {v1, v12}, LL/n;->f(I)I

    .line 445
    .line 446
    .line 447
    move-result v4

    .line 448
    iget-object v5, v1, LL/n;->d:[Ljava/lang/Object;

    .line 449
    .line 450
    aget-object v24, v5, v4

    .line 451
    .line 452
    invoke-virtual {v1, v4}, LL/n;->x(I)Ljava/lang/Object;

    .line 453
    .line 454
    .line 455
    move-result-object v25

    .line 456
    if-eqz v21, :cond_16

    .line 457
    .line 458
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->hashCode()I

    .line 459
    .line 460
    .line 461
    move-result v4

    .line 462
    move/from16 v20, v4

    .line 463
    .line 464
    goto :goto_b

    .line 465
    :cond_16
    const/16 v20, 0x0

    .line 466
    .line 467
    :goto_b
    if-eqz v24, :cond_17

    .line 468
    .line 469
    invoke-virtual/range {v24 .. v24}, Ljava/lang/Object;->hashCode()I

    .line 470
    .line 471
    .line 472
    move-result v4

    .line 473
    move/from16 v23, v4

    .line 474
    .line 475
    goto :goto_c

    .line 476
    :cond_17
    const/16 v23, 0x0

    .line 477
    .line 478
    :goto_c
    add-int/lit8 v26, v2, 0x5

    .line 479
    .line 480
    iget-object v4, v10, LO/q;->d:LN/b;

    .line 481
    .line 482
    move-object/from16 v27, v4

    .line 483
    .line 484
    invoke-static/range {v20 .. v27}, LL/n;->j(ILjava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;ILN/b;)LL/n;

    .line 485
    .line 486
    .line 487
    move-result-object v4

    .line 488
    :cond_18
    :goto_d
    aput-object v4, v18, v17

    .line 489
    .line 490
    add-int/lit8 v16, v16, 0x1

    .line 491
    .line 492
    xor-int/2addr v15, v12

    .line 493
    const/4 v12, 0x0

    .line 494
    goto/16 :goto_7

    .line 495
    .line 496
    :cond_19
    const/4 v12, 0x0

    .line 497
    :goto_e
    if-eqz v13, :cond_1c

    .line 498
    .line 499
    invoke-static {v13}, Ljava/lang/Integer;->lowestOneBit(I)I

    .line 500
    .line 501
    .line 502
    move-result v2

    .line 503
    mul-int/lit8 v4, v12, 0x2

    .line 504
    .line 505
    invoke-virtual {v1, v2}, LL/n;->h(I)Z

    .line 506
    .line 507
    .line 508
    move-result v5

    .line 509
    if-nez v5, :cond_1a

    .line 510
    .line 511
    invoke-virtual {v0, v2}, LL/n;->f(I)I

    .line 512
    .line 513
    .line 514
    move-result v5

    .line 515
    iget-object v6, v14, LL/n;->d:[Ljava/lang/Object;

    .line 516
    .line 517
    iget-object v7, v0, LL/n;->d:[Ljava/lang/Object;

    .line 518
    .line 519
    aget-object v7, v7, v5

    .line 520
    .line 521
    aput-object v7, v6, v4

    .line 522
    .line 523
    add-int/lit8 v4, v4, 0x1

    .line 524
    .line 525
    invoke-virtual {v0, v5}, LL/n;->x(I)Ljava/lang/Object;

    .line 526
    .line 527
    .line 528
    move-result-object v5

    .line 529
    aput-object v5, v6, v4

    .line 530
    .line 531
    goto :goto_f

    .line 532
    :cond_1a
    invoke-virtual {v1, v2}, LL/n;->f(I)I

    .line 533
    .line 534
    .line 535
    move-result v5

    .line 536
    iget-object v6, v14, LL/n;->d:[Ljava/lang/Object;

    .line 537
    .line 538
    iget-object v7, v1, LL/n;->d:[Ljava/lang/Object;

    .line 539
    .line 540
    aget-object v7, v7, v5

    .line 541
    .line 542
    aput-object v7, v6, v4

    .line 543
    .line 544
    add-int/lit8 v4, v4, 0x1

    .line 545
    .line 546
    invoke-virtual {v1, v5}, LL/n;->x(I)Ljava/lang/Object;

    .line 547
    .line 548
    .line 549
    move-result-object v5

    .line 550
    aput-object v5, v6, v4

    .line 551
    .line 552
    invoke-virtual {v0, v2}, LL/n;->h(I)Z

    .line 553
    .line 554
    .line 555
    move-result v4

    .line 556
    if-eqz v4, :cond_1b

    .line 557
    .line 558
    iget v4, v3, LN/a;->a:I

    .line 559
    .line 560
    add-int/2addr v4, v11

    .line 561
    iput v4, v3, LN/a;->a:I

    .line 562
    .line 563
    :cond_1b
    :goto_f
    add-int/lit8 v12, v12, 0x1

    .line 564
    .line 565
    xor-int/2addr v13, v2

    .line 566
    goto :goto_e

    .line 567
    :cond_1c
    invoke-virtual {v0, v14}, LL/n;->e(LL/n;)Z

    .line 568
    .line 569
    .line 570
    move-result v2

    .line 571
    if-eqz v2, :cond_1d

    .line 572
    .line 573
    move-object v14, v0

    .line 574
    goto :goto_10

    .line 575
    :cond_1d
    invoke-virtual {v1, v14}, LL/n;->e(LL/n;)Z

    .line 576
    .line 577
    .line 578
    move-result v2

    .line 579
    if-eqz v2, :cond_1e

    .line 580
    .line 581
    move-object v14, v1

    .line 582
    :cond_1e
    :goto_10
    return-object v14

    .line 583
    :cond_1f
    const-string v1, "Check failed."

    .line 584
    .line 585
    invoke-static {v1}, LG/d;->S(Ljava/lang/String;)V

    .line 586
    .line 587
    .line 588
    throw v6
.end method

.method public final n(ILjava/lang/Object;ILO/q;)LL/n;
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p1, p3}, La/a;->G(II)I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    shl-int v6, v0, v1

    .line 7
    .line 8
    invoke-virtual {p0, v6}, LL/n;->h(I)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0, v6}, LL/n;->f(I)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iget-object p3, p0, LL/n;->d:[Ljava/lang/Object;

    .line 19
    .line 20
    aget-object p3, p3, p1

    .line 21
    .line 22
    invoke-static {p2, p3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0, p1, v6, p4}, LL/n;->p(IILO/q;)LL/n;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :cond_0
    return-object p0

    .line 34
    :cond_1
    invoke-virtual {p0, v6}, LL/n;->i(I)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_7

    .line 39
    .line 40
    invoke-virtual {p0, v6}, LL/n;->t(I)I

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    invoke-virtual {p0, v5}, LL/n;->s(I)LL/n;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    const/16 v0, 0x1e

    .line 49
    .line 50
    if-ne p3, v0, :cond_6

    .line 51
    .line 52
    iget-object p1, v3, LL/n;->d:[Ljava/lang/Object;

    .line 53
    .line 54
    array-length p1, p1

    .line 55
    const/4 p3, 0x0

    .line 56
    invoke-static {p3, p1}, La/a;->O(II)LI1/d;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-static {p1}, La/a;->M(LI1/d;)LI1/b;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iget p3, p1, LI1/b;->d:I

    .line 65
    .line 66
    iget v0, p1, LI1/b;->e:I

    .line 67
    .line 68
    iget p1, p1, LI1/b;->f:I

    .line 69
    .line 70
    if-lez p1, :cond_2

    .line 71
    .line 72
    if-le p3, v0, :cond_3

    .line 73
    .line 74
    :cond_2
    if-gez p1, :cond_5

    .line 75
    .line 76
    if-gt v0, p3, :cond_5

    .line 77
    .line 78
    :cond_3
    :goto_0
    iget-object v1, v3, LL/n;->d:[Ljava/lang/Object;

    .line 79
    .line 80
    aget-object v1, v1, p3

    .line 81
    .line 82
    invoke-static {p2, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-eqz v1, :cond_4

    .line 87
    .line 88
    invoke-virtual {v3, p3, p4}, LL/n;->k(ILO/q;)LL/n;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    goto :goto_1

    .line 93
    :cond_4
    if-eq p3, v0, :cond_5

    .line 94
    .line 95
    add-int/2addr p3, p1

    .line 96
    goto :goto_0

    .line 97
    :cond_5
    move-object p1, v3

    .line 98
    :goto_1
    move-object v4, p1

    .line 99
    goto :goto_2

    .line 100
    :cond_6
    add-int/lit8 p3, p3, 0x5

    .line 101
    .line 102
    invoke-virtual {v3, p1, p2, p3, p4}, LL/n;->n(ILjava/lang/Object;ILO/q;)LL/n;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    goto :goto_1

    .line 107
    :goto_2
    iget-object v7, p4, LO/q;->d:LN/b;

    .line 108
    .line 109
    move-object v2, p0

    .line 110
    invoke-virtual/range {v2 .. v7}, LL/n;->q(LL/n;LL/n;IILN/b;)LL/n;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    return-object p1

    .line 115
    :cond_7
    return-object p0
.end method

.method public final o(ILjava/lang/Object;Ljava/lang/Object;ILO/q;)LL/n;
    .locals 11

    .line 1
    move-object v6, p0

    .line 2
    move-object v2, p2

    .line 3
    move-object v3, p3

    .line 4
    move v0, p4

    .line 5
    move-object/from16 v7, p5

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    move v4, p1

    .line 9
    invoke-static {p1, p4}, La/a;->G(II)I

    .line 10
    .line 11
    .line 12
    move-result v5

    .line 13
    shl-int v8, v1, v5

    .line 14
    .line 15
    invoke-virtual {p0, v8}, LL/n;->h(I)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0, v8}, LL/n;->f(I)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iget-object v1, v6, LL/n;->d:[Ljava/lang/Object;

    .line 26
    .line 27
    aget-object v1, v1, v0

    .line 28
    .line 29
    invoke-static {p2, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    invoke-virtual {p0, v0}, LL/n;->x(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-static {p3, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    invoke-virtual {p0, v0, v8, v7}, LL/n;->p(IILO/q;)LL/n;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    return-object v0

    .line 50
    :cond_0
    return-object v6

    .line 51
    :cond_1
    invoke-virtual {p0, v8}, LL/n;->i(I)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_7

    .line 56
    .line 57
    invoke-virtual {p0, v8}, LL/n;->t(I)I

    .line 58
    .line 59
    .line 60
    move-result v9

    .line 61
    invoke-virtual {p0, v9}, LL/n;->s(I)LL/n;

    .line 62
    .line 63
    .line 64
    move-result-object v10

    .line 65
    const/16 v1, 0x1e

    .line 66
    .line 67
    if-ne v0, v1, :cond_6

    .line 68
    .line 69
    iget-object v0, v10, LL/n;->d:[Ljava/lang/Object;

    .line 70
    .line 71
    array-length v0, v0

    .line 72
    const/4 v1, 0x0

    .line 73
    invoke-static {v1, v0}, La/a;->O(II)LI1/d;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-static {v0}, La/a;->M(LI1/d;)LI1/b;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iget v1, v0, LI1/b;->d:I

    .line 82
    .line 83
    iget v4, v0, LI1/b;->e:I

    .line 84
    .line 85
    iget v0, v0, LI1/b;->f:I

    .line 86
    .line 87
    if-lez v0, :cond_2

    .line 88
    .line 89
    if-le v1, v4, :cond_3

    .line 90
    .line 91
    :cond_2
    if-gez v0, :cond_5

    .line 92
    .line 93
    if-gt v4, v1, :cond_5

    .line 94
    .line 95
    :cond_3
    :goto_0
    iget-object v5, v10, LL/n;->d:[Ljava/lang/Object;

    .line 96
    .line 97
    aget-object v5, v5, v1

    .line 98
    .line 99
    invoke-static {p2, v5}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    if-eqz v5, :cond_4

    .line 104
    .line 105
    invoke-virtual {v10, v1}, LL/n;->x(I)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    invoke-static {p3, v5}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v5

    .line 113
    if-eqz v5, :cond_4

    .line 114
    .line 115
    invoke-virtual {v10, v1, v7}, LL/n;->k(ILO/q;)LL/n;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    goto :goto_1

    .line 120
    :cond_4
    if-eq v1, v4, :cond_5

    .line 121
    .line 122
    add-int/2addr v1, v0

    .line 123
    goto :goto_0

    .line 124
    :cond_5
    move-object v0, v10

    .line 125
    :goto_1
    move-object v2, v0

    .line 126
    goto :goto_2

    .line 127
    :cond_6
    add-int/lit8 v5, v0, 0x5

    .line 128
    .line 129
    move-object v0, v10

    .line 130
    move v1, p1

    .line 131
    move-object v2, p2

    .line 132
    move-object v3, p3

    .line 133
    move v4, v5

    .line 134
    move-object/from16 v5, p5

    .line 135
    .line 136
    invoke-virtual/range {v0 .. v5}, LL/n;->o(ILjava/lang/Object;Ljava/lang/Object;ILO/q;)LL/n;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    goto :goto_1

    .line 141
    :goto_2
    iget-object v5, v7, LO/q;->d:LN/b;

    .line 142
    .line 143
    move-object v0, p0

    .line 144
    move-object v1, v10

    .line 145
    move v3, v9

    .line 146
    move v4, v8

    .line 147
    invoke-virtual/range {v0 .. v5}, LL/n;->q(LL/n;LL/n;IILN/b;)LL/n;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    return-object v0

    .line 152
    :cond_7
    return-object v6
.end method

.method public final p(IILO/q;)LL/n;
    .locals 3

    .line 1
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p3, LO/q;->h:I

    .line 5
    .line 6
    add-int/lit8 v0, v0, -0x1

    .line 7
    .line 8
    invoke-virtual {p3, v0}, LO/q;->e(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1}, LL/n;->x(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p3, LO/q;->f:Ljava/lang/Object;

    .line 16
    .line 17
    iget-object v0, p0, LL/n;->d:[Ljava/lang/Object;

    .line 18
    .line 19
    array-length v1, v0

    .line 20
    const/4 v2, 0x2

    .line 21
    if-ne v1, v2, :cond_0

    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    return-object p1

    .line 25
    :cond_0
    iget-object v1, p3, LO/q;->d:LN/b;

    .line 26
    .line 27
    iget-object v2, p0, LL/n;->c:LN/b;

    .line 28
    .line 29
    if-ne v2, v1, :cond_1

    .line 30
    .line 31
    invoke-static {p1, v0}, La/a;->j(I[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, LL/n;->d:[Ljava/lang/Object;

    .line 36
    .line 37
    iget p1, p0, LL/n;->a:I

    .line 38
    .line 39
    xor-int/2addr p1, p2

    .line 40
    iput p1, p0, LL/n;->a:I

    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_1
    invoke-static {p1, v0}, La/a;->j(I[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    new-instance v0, LL/n;

    .line 48
    .line 49
    iget v1, p0, LL/n;->a:I

    .line 50
    .line 51
    xor-int/2addr p2, v1

    .line 52
    iget v1, p0, LL/n;->b:I

    .line 53
    .line 54
    iget-object p3, p3, LO/q;->d:LN/b;

    .line 55
    .line 56
    invoke-direct {v0, p2, v1, p1, p3}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 57
    .line 58
    .line 59
    return-object v0
.end method

.method public final q(LL/n;LL/n;IILN/b;)LL/n;
    .locals 2

    .line 1
    iget-object v0, p0, LL/n;->c:LN/b;

    .line 2
    .line 3
    if-nez p2, :cond_2

    .line 4
    .line 5
    iget-object p1, p0, LL/n;->d:[Ljava/lang/Object;

    .line 6
    .line 7
    array-length p2, p1

    .line 8
    const/4 v1, 0x1

    .line 9
    if-ne p2, v1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    goto :goto_2

    .line 13
    :cond_0
    if-ne v0, p5, :cond_1

    .line 14
    .line 15
    invoke-static {p3, p1}, La/a;->k(I[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, LL/n;->d:[Ljava/lang/Object;

    .line 20
    .line 21
    iget p1, p0, LL/n;->b:I

    .line 22
    .line 23
    xor-int/2addr p1, p4

    .line 24
    iput p1, p0, LL/n;->b:I

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-static {p3, p1}, La/a;->k(I[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    new-instance p2, LL/n;

    .line 32
    .line 33
    iget p3, p0, LL/n;->a:I

    .line 34
    .line 35
    iget v0, p0, LL/n;->b:I

    .line 36
    .line 37
    xor-int/2addr p4, v0

    .line 38
    invoke-direct {p2, p3, p4, p1, p5}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 39
    .line 40
    .line 41
    move-object p1, p2

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    if-eq v0, p5, :cond_4

    .line 44
    .line 45
    if-eq p1, p2, :cond_3

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_3
    :goto_0
    move-object p1, p0

    .line 49
    goto :goto_2

    .line 50
    :cond_4
    :goto_1
    invoke-virtual {p0, p3, p2, p5}, LL/n;->r(ILL/n;LN/b;)LL/n;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    :goto_2
    return-object p1
.end method

.method public final r(ILL/n;LN/b;)LL/n;
    .locals 3

    .line 1
    iget-object v0, p0, LL/n;->d:[Ljava/lang/Object;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ne v1, v2, :cond_0

    .line 6
    .line 7
    iget-object v1, p2, LL/n;->d:[Ljava/lang/Object;

    .line 8
    .line 9
    array-length v1, v1

    .line 10
    const/4 v2, 0x2

    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    iget v1, p2, LL/n;->b:I

    .line 14
    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    iget p1, p0, LL/n;->b:I

    .line 18
    .line 19
    iput p1, p2, LL/n;->a:I

    .line 20
    .line 21
    return-object p2

    .line 22
    :cond_0
    iget-object v1, p0, LL/n;->c:LN/b;

    .line 23
    .line 24
    if-ne v1, p3, :cond_1

    .line 25
    .line 26
    aput-object p2, v0, p1

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_1
    array-length v1, v0

    .line 30
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v1, "copyOf(this, size)"

    .line 35
    .line 36
    invoke-static {v0, v1}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    aput-object p2, v0, p1

    .line 40
    .line 41
    new-instance p1, LL/n;

    .line 42
    .line 43
    iget p2, p0, LL/n;->a:I

    .line 44
    .line 45
    iget v1, p0, LL/n;->b:I

    .line 46
    .line 47
    invoke-direct {p1, p2, v1, v0, p3}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 48
    .line 49
    .line 50
    return-object p1
.end method

.method public final s(I)LL/n;
    .locals 1

    .line 1
    iget-object v0, p0, LL/n;->d:[Ljava/lang/Object;

    .line 2
    .line 3
    aget-object p1, v0, p1

    .line 4
    .line 5
    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>"

    .line 6
    .line 7
    invoke-static {p1, v0}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast p1, LL/n;

    .line 11
    .line 12
    return-object p1
.end method

.method public final t(I)I
    .locals 2

    .line 1
    iget-object v0, p0, LL/n;->d:[Ljava/lang/Object;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    add-int/lit8 v0, v0, -0x1

    .line 5
    .line 6
    iget v1, p0, LL/n;->b:I

    .line 7
    .line 8
    add-int/lit8 p1, p1, -0x1

    .line 9
    .line 10
    and-int/2addr p1, v1

    .line 11
    invoke-static {p1}, Ljava/lang/Integer;->bitCount(I)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    sub-int/2addr v0, p1

    .line 16
    return v0
.end method

.method public final u(IILjava/lang/Object;Ljava/lang/Object;)LL/m;
    .locals 11

    .line 1
    invoke-static {p1, p2}, La/a;->G(II)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    shl-int v0, v1, v0

    .line 7
    .line 8
    invoke-virtual {p0, v0}, LL/n;->h(I)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x0

    .line 13
    const-string v4, "copyOf(this, size)"

    .line 14
    .line 15
    const/4 v10, 0x0

    .line 16
    if-eqz v2, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0, v0}, LL/n;->f(I)I

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    iget-object v2, p0, LL/n;->d:[Ljava/lang/Object;

    .line 23
    .line 24
    aget-object v2, v2, v5

    .line 25
    .line 26
    invoke-static {p3, v2}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0, v5}, LL/n;->x(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    if-ne p1, p4, :cond_0

    .line 37
    .line 38
    return-object v10

    .line 39
    :cond_0
    iget-object p1, p0, LL/n;->d:[Ljava/lang/Object;

    .line 40
    .line 41
    array-length p2, p1

    .line 42
    invoke-static {p1, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-static {p1, v4}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    add-int/2addr v5, v1

    .line 50
    aput-object p4, p1, v5

    .line 51
    .line 52
    new-instance p2, LL/n;

    .line 53
    .line 54
    iget p3, p0, LL/n;->a:I

    .line 55
    .line 56
    iget p4, p0, LL/n;->b:I

    .line 57
    .line 58
    invoke-direct {p2, p3, p4, p1, v10}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 59
    .line 60
    .line 61
    new-instance p1, LL/m;

    .line 62
    .line 63
    const/4 p3, 0x0

    .line 64
    invoke-direct {p1, v3, p3, p2}, LL/m;-><init>(IILjava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    return-object p1

    .line 68
    :cond_1
    const/4 v9, 0x0

    .line 69
    move-object v2, p0

    .line 70
    move v3, v5

    .line 71
    move v4, v0

    .line 72
    move v5, p1

    .line 73
    move-object v6, p3

    .line 74
    move-object v7, p4

    .line 75
    move v8, p2

    .line 76
    invoke-virtual/range {v2 .. v9}, LL/n;->a(IIILjava/lang/Object;Ljava/lang/Object;ILN/b;)[Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    new-instance p2, LL/n;

    .line 81
    .line 82
    iget p3, p0, LL/n;->a:I

    .line 83
    .line 84
    xor-int/2addr p3, v0

    .line 85
    iget p4, p0, LL/n;->b:I

    .line 86
    .line 87
    or-int/2addr p4, v0

    .line 88
    invoke-direct {p2, p3, p4, p1, v10}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 89
    .line 90
    .line 91
    new-instance p1, LL/m;

    .line 92
    .line 93
    const/4 p3, 0x0

    .line 94
    invoke-direct {p1, v1, p3, p2}, LL/m;-><init>(IILjava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    return-object p1

    .line 98
    :cond_2
    invoke-virtual {p0, v0}, LL/n;->i(I)Z

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-eqz v2, :cond_a

    .line 103
    .line 104
    invoke-virtual {p0, v0}, LL/n;->t(I)I

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    invoke-virtual {p0, v2}, LL/n;->s(I)LL/n;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    const/16 v6, 0x1e

    .line 113
    .line 114
    if-ne p2, v6, :cond_8

    .line 115
    .line 116
    iget-object p1, v5, LL/n;->d:[Ljava/lang/Object;

    .line 117
    .line 118
    array-length p1, p1

    .line 119
    invoke-static {v3, p1}, La/a;->O(II)LI1/d;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-static {p1}, La/a;->M(LI1/d;)LI1/b;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    iget p2, p1, LI1/b;->d:I

    .line 128
    .line 129
    iget v6, p1, LI1/b;->e:I

    .line 130
    .line 131
    iget p1, p1, LI1/b;->f:I

    .line 132
    .line 133
    if-lez p1, :cond_3

    .line 134
    .line 135
    if-le p2, v6, :cond_4

    .line 136
    .line 137
    :cond_3
    if-gez p1, :cond_7

    .line 138
    .line 139
    if-gt v6, p2, :cond_7

    .line 140
    .line 141
    :cond_4
    :goto_0
    iget-object v7, v5, LL/n;->d:[Ljava/lang/Object;

    .line 142
    .line 143
    aget-object v7, v7, p2

    .line 144
    .line 145
    invoke-static {p3, v7}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v7

    .line 149
    if-eqz v7, :cond_6

    .line 150
    .line 151
    invoke-virtual {v5, p2}, LL/n;->x(I)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    if-ne p4, p1, :cond_5

    .line 156
    .line 157
    move-object p1, v10

    .line 158
    goto :goto_1

    .line 159
    :cond_5
    iget-object p1, v5, LL/n;->d:[Ljava/lang/Object;

    .line 160
    .line 161
    array-length p3, p1

    .line 162
    invoke-static {p1, p3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    invoke-static {p1, v4}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    add-int/2addr p2, v1

    .line 170
    aput-object p4, p1, p2

    .line 171
    .line 172
    new-instance p2, LL/n;

    .line 173
    .line 174
    invoke-direct {p2, v3, v3, p1, v10}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 175
    .line 176
    .line 177
    new-instance p1, LL/m;

    .line 178
    .line 179
    const/4 p3, 0x0

    .line 180
    invoke-direct {p1, v3, p3, p2}, LL/m;-><init>(IILjava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    goto :goto_1

    .line 184
    :cond_6
    if-eq p2, v6, :cond_7

    .line 185
    .line 186
    add-int/2addr p2, p1

    .line 187
    goto :goto_0

    .line 188
    :cond_7
    iget-object p1, v5, LL/n;->d:[Ljava/lang/Object;

    .line 189
    .line 190
    invoke-static {p1, v3, p3, p4}, La/a;->i([Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    new-instance p2, LL/n;

    .line 195
    .line 196
    invoke-direct {p2, v3, v3, p1, v10}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 197
    .line 198
    .line 199
    new-instance p1, LL/m;

    .line 200
    .line 201
    const/4 p3, 0x0

    .line 202
    invoke-direct {p1, v1, p3, p2}, LL/m;-><init>(IILjava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    :goto_1
    if-nez p1, :cond_9

    .line 206
    .line 207
    return-object v10

    .line 208
    :cond_8
    add-int/lit8 p2, p2, 0x5

    .line 209
    .line 210
    invoke-virtual {v5, p1, p2, p3, p4}, LL/n;->u(IILjava/lang/Object;Ljava/lang/Object;)LL/m;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    if-nez p1, :cond_9

    .line 215
    .line 216
    return-object v10

    .line 217
    :cond_9
    iget-object p2, p1, LL/m;->c:Ljava/lang/Object;

    .line 218
    .line 219
    check-cast p2, LL/n;

    .line 220
    .line 221
    invoke-virtual {p0, v2, v0, p2}, LL/n;->w(IILL/n;)LL/n;

    .line 222
    .line 223
    .line 224
    move-result-object p2

    .line 225
    iput-object p2, p1, LL/m;->c:Ljava/lang/Object;

    .line 226
    .line 227
    return-object p1

    .line 228
    :cond_a
    invoke-virtual {p0, v0}, LL/n;->f(I)I

    .line 229
    .line 230
    .line 231
    move-result p1

    .line 232
    iget-object p2, p0, LL/n;->d:[Ljava/lang/Object;

    .line 233
    .line 234
    invoke-static {p2, p1, p3, p4}, La/a;->i([Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    new-instance p2, LL/n;

    .line 239
    .line 240
    iget p3, p0, LL/n;->a:I

    .line 241
    .line 242
    or-int/2addr p3, v0

    .line 243
    iget p4, p0, LL/n;->b:I

    .line 244
    .line 245
    invoke-direct {p2, p3, p4, p1, v10}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 246
    .line 247
    .line 248
    new-instance p1, LL/m;

    .line 249
    .line 250
    const/4 p3, 0x0

    .line 251
    invoke-direct {p1, v1, p3, p2}, LL/m;-><init>(IILjava/lang/Object;)V

    .line 252
    .line 253
    .line 254
    return-object p1
.end method

.method public final v(ILG/W;I)LL/n;
    .locals 9

    .line 1
    invoke-static {p1, p3}, La/a;->G(II)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    shl-int v0, v1, v0

    .line 7
    .line 8
    invoke-virtual {p0, v0}, LL/n;->h(I)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x2

    .line 13
    const/4 v4, 0x0

    .line 14
    if-eqz v2, :cond_2

    .line 15
    .line 16
    invoke-virtual {p0, v0}, LL/n;->f(I)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    iget-object p3, p0, LL/n;->d:[Ljava/lang/Object;

    .line 21
    .line 22
    aget-object p3, p3, p1

    .line 23
    .line 24
    invoke-static {p2, p3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    if-eqz p2, :cond_1

    .line 29
    .line 30
    iget-object p2, p0, LL/n;->d:[Ljava/lang/Object;

    .line 31
    .line 32
    array-length p3, p2

    .line 33
    if-ne p3, v3, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-static {p1, p2}, La/a;->j(I[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    new-instance p2, LL/n;

    .line 41
    .line 42
    iget p3, p0, LL/n;->a:I

    .line 43
    .line 44
    xor-int/2addr p3, v0

    .line 45
    iget v0, p0, LL/n;->b:I

    .line 46
    .line 47
    invoke-direct {p2, p3, v0, p1, v4}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 48
    .line 49
    .line 50
    move-object v4, p2

    .line 51
    :goto_0
    return-object v4

    .line 52
    :cond_1
    return-object p0

    .line 53
    :cond_2
    invoke-virtual {p0, v0}, LL/n;->i(I)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_c

    .line 58
    .line 59
    invoke-virtual {p0, v0}, LL/n;->t(I)I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    invoke-virtual {p0, v2}, LL/n;->s(I)LL/n;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    const/16 v6, 0x1e

    .line 68
    .line 69
    if-ne p3, v6, :cond_8

    .line 70
    .line 71
    iget-object p1, v5, LL/n;->d:[Ljava/lang/Object;

    .line 72
    .line 73
    array-length p1, p1

    .line 74
    const/4 p3, 0x0

    .line 75
    invoke-static {p3, p1}, La/a;->O(II)LI1/d;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-static {p1}, La/a;->M(LI1/d;)LI1/b;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    iget v6, p1, LI1/b;->d:I

    .line 84
    .line 85
    iget v7, p1, LI1/b;->e:I

    .line 86
    .line 87
    iget p1, p1, LI1/b;->f:I

    .line 88
    .line 89
    if-lez p1, :cond_3

    .line 90
    .line 91
    if-le v6, v7, :cond_4

    .line 92
    .line 93
    :cond_3
    if-gez p1, :cond_7

    .line 94
    .line 95
    if-gt v7, v6, :cond_7

    .line 96
    .line 97
    :cond_4
    :goto_1
    iget-object v8, v5, LL/n;->d:[Ljava/lang/Object;

    .line 98
    .line 99
    aget-object v8, v8, v6

    .line 100
    .line 101
    invoke-static {p2, v8}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v8

    .line 105
    if-eqz v8, :cond_6

    .line 106
    .line 107
    iget-object p1, v5, LL/n;->d:[Ljava/lang/Object;

    .line 108
    .line 109
    array-length p2, p1

    .line 110
    if-ne p2, v3, :cond_5

    .line 111
    .line 112
    move-object p2, v4

    .line 113
    goto :goto_2

    .line 114
    :cond_5
    invoke-static {v6, p1}, La/a;->j(I[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    new-instance p2, LL/n;

    .line 119
    .line 120
    invoke-direct {p2, p3, p3, p1, v4}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 121
    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_6
    if-eq v6, v7, :cond_7

    .line 125
    .line 126
    add-int/2addr v6, p1

    .line 127
    goto :goto_1

    .line 128
    :cond_7
    move-object p2, v5

    .line 129
    goto :goto_2

    .line 130
    :cond_8
    add-int/lit8 p3, p3, 0x5

    .line 131
    .line 132
    invoke-virtual {v5, p1, p2, p3}, LL/n;->v(ILG/W;I)LL/n;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    :goto_2
    if-nez p2, :cond_a

    .line 137
    .line 138
    iget-object p1, p0, LL/n;->d:[Ljava/lang/Object;

    .line 139
    .line 140
    array-length p2, p1

    .line 141
    if-ne p2, v1, :cond_9

    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_9
    invoke-static {v2, p1}, La/a;->k(I[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    new-instance p2, LL/n;

    .line 149
    .line 150
    iget p3, p0, LL/n;->a:I

    .line 151
    .line 152
    iget v1, p0, LL/n;->b:I

    .line 153
    .line 154
    xor-int/2addr v0, v1

    .line 155
    invoke-direct {p2, p3, v0, p1, v4}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 156
    .line 157
    .line 158
    move-object v4, p2

    .line 159
    goto :goto_3

    .line 160
    :cond_a
    if-eq v5, p2, :cond_b

    .line 161
    .line 162
    invoke-virtual {p0, v2, v0, p2}, LL/n;->w(IILL/n;)LL/n;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    goto :goto_3

    .line 167
    :cond_b
    move-object v4, p0

    .line 168
    :goto_3
    return-object v4

    .line 169
    :cond_c
    return-object p0
.end method

.method public final w(IILL/n;)LL/n;
    .locals 8

    .line 1
    iget-object v0, p3, LL/n;->d:[Ljava/lang/Object;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x0

    .line 6
    const-string v4, "copyOf(this, newSize)"

    .line 7
    .line 8
    if-ne v1, v2, :cond_1

    .line 9
    .line 10
    iget v1, p3, LL/n;->b:I

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    iget-object v1, p0, LL/n;->d:[Ljava/lang/Object;

    .line 15
    .line 16
    array-length v1, v1

    .line 17
    const/4 v2, 0x1

    .line 18
    if-ne v1, v2, :cond_0

    .line 19
    .line 20
    iget p1, p0, LL/n;->b:I

    .line 21
    .line 22
    iput p1, p3, LL/n;->a:I

    .line 23
    .line 24
    return-object p3

    .line 25
    :cond_0
    invoke-virtual {p0, p2}, LL/n;->f(I)I

    .line 26
    .line 27
    .line 28
    move-result p3

    .line 29
    iget-object v1, p0, LL/n;->d:[Ljava/lang/Object;

    .line 30
    .line 31
    const/4 v5, 0x0

    .line 32
    aget-object v5, v0, v5

    .line 33
    .line 34
    aget-object v0, v0, v2

    .line 35
    .line 36
    array-length v6, v1

    .line 37
    add-int/2addr v6, v2

    .line 38
    invoke-static {v1, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    invoke-static {v6, v4}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    add-int/lit8 v4, p1, 0x2

    .line 46
    .line 47
    add-int/lit8 v7, p1, 0x1

    .line 48
    .line 49
    array-length v1, v1

    .line 50
    invoke-static {v6, v6, v4, v7, v1}, Ls1/k;->t0([Ljava/lang/Object;[Ljava/lang/Object;III)V

    .line 51
    .line 52
    .line 53
    add-int/lit8 v1, p3, 0x2

    .line 54
    .line 55
    invoke-static {v6, v6, v1, p3, p1}, Ls1/k;->t0([Ljava/lang/Object;[Ljava/lang/Object;III)V

    .line 56
    .line 57
    .line 58
    aput-object v5, v6, p3

    .line 59
    .line 60
    add-int/2addr p3, v2

    .line 61
    aput-object v0, v6, p3

    .line 62
    .line 63
    new-instance p1, LL/n;

    .line 64
    .line 65
    iget p3, p0, LL/n;->a:I

    .line 66
    .line 67
    xor-int/2addr p3, p2

    .line 68
    iget v0, p0, LL/n;->b:I

    .line 69
    .line 70
    xor-int/2addr p2, v0

    .line 71
    invoke-direct {p1, p3, p2, v6, v3}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 72
    .line 73
    .line 74
    return-object p1

    .line 75
    :cond_1
    iget-object p2, p0, LL/n;->d:[Ljava/lang/Object;

    .line 76
    .line 77
    array-length v0, p2

    .line 78
    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-static {p2, v4}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    aput-object p3, p2, p1

    .line 86
    .line 87
    new-instance p1, LL/n;

    .line 88
    .line 89
    iget p3, p0, LL/n;->a:I

    .line 90
    .line 91
    iget v0, p0, LL/n;->b:I

    .line 92
    .line 93
    invoke-direct {p1, p3, v0, p2, v3}, LL/n;-><init>(II[Ljava/lang/Object;LN/b;)V

    .line 94
    .line 95
    .line 96
    return-object p1
.end method

.method public final x(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LL/n;->d:[Ljava/lang/Object;

    .line 2
    .line 3
    add-int/lit8 p1, p1, 0x1

    .line 4
    .line 5
    aget-object p1, v0, p1

    .line 6
    .line 7
    return-object p1
.end method
