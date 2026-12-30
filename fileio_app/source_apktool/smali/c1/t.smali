.class public final Lc1/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm/q0;


# instance fields
.field public final d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/graphics/Typeface;Ld1/b;)V
    .locals 5

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lc1/t;->g:Ljava/lang/Object;

    .line 4
    iput-object p2, p0, Lc1/t;->d:Ljava/lang/Object;

    .line 5
    new-instance p1, Lc1/s;

    const/16 v0, 0x400

    invoke-direct {p1, v0}, Lc1/s;-><init>(I)V

    iput-object p1, p0, Lc1/t;->f:Ljava/lang/Object;

    const/4 p1, 0x6

    .line 6
    invoke-virtual {p2, p1}, Ld1/c;->a(I)I

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 7
    iget v2, p2, Ld1/c;->a:I

    add-int/2addr v0, v2

    .line 8
    iget-object v2, p2, Ld1/c;->b:Ljava/nio/ByteBuffer;

    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v2

    add-int/2addr v2, v0

    .line 9
    iget-object v0, p2, Ld1/c;->b:Ljava/nio/ByteBuffer;

    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v0

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    mul-int/lit8 v0, v0, 0x2

    .line 10
    new-array v0, v0, [C

    iput-object v0, p0, Lc1/t;->e:Ljava/lang/Object;

    .line 11
    invoke-virtual {p2, p1}, Ld1/c;->a(I)I

    move-result p1

    if-eqz p1, :cond_1

    .line 12
    iget v0, p2, Ld1/c;->a:I

    add-int/2addr p1, v0

    .line 13
    iget-object v0, p2, Ld1/c;->b:Ljava/nio/ByteBuffer;

    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v0

    add-int/2addr v0, p1

    .line 14
    iget-object p1, p2, Ld1/c;->b:Ljava/nio/ByteBuffer;

    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result p1

    goto :goto_1

    :cond_1
    move p1, v1

    :goto_1
    move p2, v1

    :goto_2
    if-ge p2, p1, :cond_5

    .line 15
    new-instance v0, Lc1/u;

    invoke-direct {v0, p0, p2}, Lc1/u;-><init>(Lc1/t;I)V

    .line 16
    invoke-virtual {v0}, Lc1/u;->c()Ld1/a;

    move-result-object v2

    const/4 v3, 0x4

    .line 17
    invoke-virtual {v2, v3}, Ld1/c;->a(I)I

    move-result v3

    if-eqz v3, :cond_2

    iget-object v4, v2, Ld1/c;->b:Ljava/nio/ByteBuffer;

    iget v2, v2, Ld1/c;->a:I

    add-int/2addr v3, v2

    invoke-virtual {v4, v3}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v2

    goto :goto_3

    :cond_2
    move v2, v1

    :goto_3
    mul-int/lit8 v3, p2, 0x2

    .line 18
    iget-object v4, p0, Lc1/t;->e:Ljava/lang/Object;

    check-cast v4, [C

    invoke-static {v2, v4, v3}, Ljava/lang/Character;->toChars(I[CI)I

    .line 19
    invoke-virtual {v0}, Lc1/u;->b()I

    move-result v2

    const/4 v3, 0x1

    if-lez v2, :cond_3

    move v2, v3

    goto :goto_4

    :cond_3
    move v2, v1

    :goto_4
    if-eqz v2, :cond_4

    .line 20
    invoke-virtual {v0}, Lc1/u;->b()I

    move-result v2

    sub-int/2addr v2, v3

    iget-object v3, p0, Lc1/t;->f:Ljava/lang/Object;

    check-cast v3, Lc1/s;

    invoke-virtual {v3, v0, v1, v2}, Lc1/s;->a(Lc1/u;II)V

    add-int/lit8 p2, p2, 0x1

    goto :goto_2

    .line 21
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "invalid metadata codepoint length"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lc1/t;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lm/z;)V
    .locals 2

    .line 22
    new-instance v0, LA/Z;

    const/16 v1, 0x1b

    invoke-direct {v0, v1, p1}, LA/Z;-><init>(ILjava/lang/Object;)V

    invoke-direct {p0, v0}, Lc1/t;-><init>(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public b(Lm/o;Lm/o;Lm/o;)J
    .locals 7

    .line 1
    invoke-virtual {p1}, Lm/o;->b()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {v1, v0}, La/a;->O(II)LI1/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, LI1/b;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-wide/16 v1, 0x0

    .line 15
    .line 16
    :goto_0
    move-object v3, v0

    .line 17
    check-cast v3, LI1/c;

    .line 18
    .line 19
    iget-boolean v3, v3, LI1/c;->f:Z

    .line 20
    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    move-object v3, v0

    .line 24
    check-cast v3, LI1/c;

    .line 25
    .line 26
    invoke-virtual {v3}, LI1/c;->a()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    iget-object v4, p0, Lc1/t;->d:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v4, Lm/p;

    .line 33
    .line 34
    invoke-interface {v4, v3}, Lm/p;->get(I)Lm/z;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {p1, v3}, Lm/o;->a(I)F

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    invoke-virtual {p2, v3}, Lm/o;->a(I)F

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    invoke-virtual {p3, v3}, Lm/o;->a(I)F

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    invoke-interface {v4, v5, v6, v3}, Lm/z;->d(FFF)J

    .line 51
    .line 52
    .line 53
    move-result-wide v3

    .line 54
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 55
    .line 56
    .line 57
    move-result-wide v1

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    return-wide v1
.end method

.method public c(JLm/o;Lm/o;)Lm/o;
    .locals 15

    .line 1
    move-object v0, p0

    .line 2
    iget-object v1, v0, Lc1/t;->f:Ljava/lang/Object;

    .line 3
    .line 4
    check-cast v1, Lm/o;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    invoke-virtual/range {p3 .. p3}, Lm/o;->c()Lm/o;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iput-object v1, v0, Lc1/t;->f:Ljava/lang/Object;

    .line 13
    .line 14
    :cond_0
    iget-object v1, v0, Lc1/t;->f:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, Lm/o;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    const-string v3, "velocityVector"

    .line 20
    .line 21
    if-eqz v1, :cond_5

    .line 22
    .line 23
    invoke-virtual {v1}, Lm/o;->b()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/4 v4, 0x0

    .line 28
    :goto_0
    if-ge v4, v1, :cond_3

    .line 29
    .line 30
    iget-object v5, v0, Lc1/t;->f:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v5, Lm/o;

    .line 33
    .line 34
    if-eqz v5, :cond_2

    .line 35
    .line 36
    invoke-virtual/range {p3 .. p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    move-object/from16 v6, p4

    .line 40
    .line 41
    invoke-virtual {v6, v4}, Lm/o;->a(I)F

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    iget-object v8, v0, Lc1/t;->d:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v8, LA/Z;

    .line 48
    .line 49
    const-wide/32 v9, 0xf4240

    .line 50
    .line 51
    .line 52
    div-long v9, p1, v9

    .line 53
    .line 54
    iget-object v8, v8, LA/Z;->e:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v8, Ll/H;

    .line 57
    .line 58
    invoke-virtual {v8, v7}, Ll/H;->a(F)Ll/G;

    .line 59
    .line 60
    .line 61
    move-result-object v7

    .line 62
    iget-wide v11, v7, Ll/G;->c:J

    .line 63
    .line 64
    const-wide/16 v13, 0x0

    .line 65
    .line 66
    cmp-long v8, v11, v13

    .line 67
    .line 68
    if-lez v8, :cond_1

    .line 69
    .line 70
    long-to-float v8, v9

    .line 71
    long-to-float v9, v11

    .line 72
    div-float/2addr v8, v9

    .line 73
    goto :goto_1

    .line 74
    :cond_1
    const/high16 v8, 0x3f800000    # 1.0f

    .line 75
    .line 76
    :goto_1
    invoke-static {v8}, Ll/b;->a(F)Ll/a;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    iget v9, v7, Ll/G;->a:F

    .line 81
    .line 82
    invoke-static {v9}, Ljava/lang/Math;->signum(F)F

    .line 83
    .line 84
    .line 85
    move-result v9

    .line 86
    iget v8, v8, Ll/a;->b:F

    .line 87
    .line 88
    mul-float/2addr v9, v8

    .line 89
    iget v7, v7, Ll/G;->b:F

    .line 90
    .line 91
    mul-float/2addr v9, v7

    .line 92
    long-to-float v7, v11

    .line 93
    div-float/2addr v9, v7

    .line 94
    const/high16 v7, 0x447a0000    # 1000.0f

    .line 95
    .line 96
    mul-float/2addr v9, v7

    .line 97
    invoke-virtual {v5, v9, v4}, Lm/o;->e(FI)V

    .line 98
    .line 99
    .line 100
    add-int/lit8 v4, v4, 0x1

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_2
    invoke-static {v3}, LD1/i;->h(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    throw v2

    .line 107
    :cond_3
    iget-object v1, v0, Lc1/t;->f:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v1, Lm/o;

    .line 110
    .line 111
    if-eqz v1, :cond_4

    .line 112
    .line 113
    return-object v1

    .line 114
    :cond_4
    invoke-static {v3}, LD1/i;->h(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw v2

    .line 118
    :cond_5
    invoke-static {v3}, LD1/i;->h(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    throw v2
.end method

.method public d(JLm/o;Lm/o;Lm/o;)Lm/o;
    .locals 15

    .line 1
    move-object v0, p0

    .line 2
    iget-object v1, v0, Lc1/t;->f:Ljava/lang/Object;

    .line 3
    .line 4
    check-cast v1, Lm/o;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    invoke-virtual/range {p5 .. p5}, Lm/o;->c()Lm/o;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iput-object v1, v0, Lc1/t;->f:Ljava/lang/Object;

    .line 13
    .line 14
    :cond_0
    iget-object v1, v0, Lc1/t;->f:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, Lm/o;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    const-string v3, "velocityVector"

    .line 20
    .line 21
    if-eqz v1, :cond_4

    .line 22
    .line 23
    invoke-virtual {v1}, Lm/o;->b()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/4 v4, 0x0

    .line 28
    :goto_0
    if-ge v4, v1, :cond_2

    .line 29
    .line 30
    iget-object v5, v0, Lc1/t;->f:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v5, Lm/o;

    .line 33
    .line 34
    if-eqz v5, :cond_1

    .line 35
    .line 36
    iget-object v6, v0, Lc1/t;->d:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v6, Lm/p;

    .line 39
    .line 40
    invoke-interface {v6, v4}, Lm/p;->get(I)Lm/z;

    .line 41
    .line 42
    .line 43
    move-result-object v7

    .line 44
    move-object/from16 v6, p3

    .line 45
    .line 46
    invoke-virtual {v6, v4}, Lm/o;->a(I)F

    .line 47
    .line 48
    .line 49
    move-result v10

    .line 50
    move-object/from16 v13, p4

    .line 51
    .line 52
    invoke-virtual {v13, v4}, Lm/o;->a(I)F

    .line 53
    .line 54
    .line 55
    move-result v11

    .line 56
    move-object/from16 v14, p5

    .line 57
    .line 58
    invoke-virtual {v14, v4}, Lm/o;->a(I)F

    .line 59
    .line 60
    .line 61
    move-result v12

    .line 62
    move-wide/from16 v8, p1

    .line 63
    .line 64
    invoke-interface/range {v7 .. v12}, Lm/z;->c(JFFF)F

    .line 65
    .line 66
    .line 67
    move-result v7

    .line 68
    invoke-virtual {v5, v7, v4}, Lm/o;->e(FI)V

    .line 69
    .line 70
    .line 71
    add-int/lit8 v4, v4, 0x1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    invoke-static {v3}, LD1/i;->h(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw v2

    .line 78
    :cond_2
    iget-object v1, v0, Lc1/t;->f:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v1, Lm/o;

    .line 81
    .line 82
    if-eqz v1, :cond_3

    .line 83
    .line 84
    return-object v1

    .line 85
    :cond_3
    invoke-static {v3}, LD1/i;->h(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw v2

    .line 89
    :cond_4
    invoke-static {v3}, LD1/i;->h(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw v2
.end method

.method public f(JLm/o;Lm/o;Lm/o;)Lm/o;
    .locals 15

    .line 1
    move-object v0, p0

    .line 2
    iget-object v1, v0, Lc1/t;->e:Ljava/lang/Object;

    .line 3
    .line 4
    check-cast v1, Lm/o;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    invoke-virtual/range {p3 .. p3}, Lm/o;->c()Lm/o;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iput-object v1, v0, Lc1/t;->e:Ljava/lang/Object;

    .line 13
    .line 14
    :cond_0
    iget-object v1, v0, Lc1/t;->e:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, Lm/o;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    const-string v3, "valueVector"

    .line 20
    .line 21
    if-eqz v1, :cond_4

    .line 22
    .line 23
    invoke-virtual {v1}, Lm/o;->b()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/4 v4, 0x0

    .line 28
    :goto_0
    if-ge v4, v1, :cond_2

    .line 29
    .line 30
    iget-object v5, v0, Lc1/t;->e:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v5, Lm/o;

    .line 33
    .line 34
    if-eqz v5, :cond_1

    .line 35
    .line 36
    iget-object v6, v0, Lc1/t;->d:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v6, Lm/p;

    .line 39
    .line 40
    invoke-interface {v6, v4}, Lm/p;->get(I)Lm/z;

    .line 41
    .line 42
    .line 43
    move-result-object v7

    .line 44
    move-object/from16 v6, p3

    .line 45
    .line 46
    invoke-virtual {v6, v4}, Lm/o;->a(I)F

    .line 47
    .line 48
    .line 49
    move-result v10

    .line 50
    move-object/from16 v13, p4

    .line 51
    .line 52
    invoke-virtual {v13, v4}, Lm/o;->a(I)F

    .line 53
    .line 54
    .line 55
    move-result v11

    .line 56
    move-object/from16 v14, p5

    .line 57
    .line 58
    invoke-virtual {v14, v4}, Lm/o;->a(I)F

    .line 59
    .line 60
    .line 61
    move-result v12

    .line 62
    move-wide/from16 v8, p1

    .line 63
    .line 64
    invoke-interface/range {v7 .. v12}, Lm/z;->b(JFFF)F

    .line 65
    .line 66
    .line 67
    move-result v7

    .line 68
    invoke-virtual {v5, v7, v4}, Lm/o;->e(FI)V

    .line 69
    .line 70
    .line 71
    add-int/lit8 v4, v4, 0x1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    invoke-static {v3}, LD1/i;->h(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw v2

    .line 78
    :cond_2
    iget-object v1, v0, Lc1/t;->e:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v1, Lm/o;

    .line 81
    .line 82
    if-eqz v1, :cond_3

    .line 83
    .line 84
    return-object v1

    .line 85
    :cond_3
    invoke-static {v3}, LD1/i;->h(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw v2

    .line 89
    :cond_4
    invoke-static {v3}, LD1/i;->h(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw v2
.end method

.method public k(Lm/o;Lm/o;Lm/o;)Lm/o;
    .locals 9

    .line 1
    iget-object v0, p0, Lc1/t;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lm/o;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p3}, Lm/o;->c()Lm/o;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lc1/t;->g:Ljava/lang/Object;

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lc1/t;->g:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lm/o;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    const-string v2, "endVelocityVector"

    .line 19
    .line 20
    if-eqz v0, :cond_4

    .line 21
    .line 22
    invoke-virtual {v0}, Lm/o;->b()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/4 v3, 0x0

    .line 27
    :goto_0
    if-ge v3, v0, :cond_2

    .line 28
    .line 29
    iget-object v4, p0, Lc1/t;->g:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v4, Lm/o;

    .line 32
    .line 33
    if-eqz v4, :cond_1

    .line 34
    .line 35
    iget-object v5, p0, Lc1/t;->d:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v5, Lm/p;

    .line 38
    .line 39
    invoke-interface {v5, v3}, Lm/p;->get(I)Lm/z;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    invoke-virtual {p1, v3}, Lm/o;->a(I)F

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    invoke-virtual {p2, v3}, Lm/o;->a(I)F

    .line 48
    .line 49
    .line 50
    move-result v7

    .line 51
    invoke-virtual {p3, v3}, Lm/o;->a(I)F

    .line 52
    .line 53
    .line 54
    move-result v8

    .line 55
    invoke-interface {v5, v6, v7, v8}, Lm/z;->e(FFF)F

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    invoke-virtual {v4, v5, v3}, Lm/o;->e(FI)V

    .line 60
    .line 61
    .line 62
    add-int/lit8 v3, v3, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    invoke-static {v2}, LD1/i;->h(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw v1

    .line 69
    :cond_2
    iget-object p1, p0, Lc1/t;->g:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast p1, Lm/o;

    .line 72
    .line 73
    if-eqz p1, :cond_3

    .line 74
    .line 75
    return-object p1

    .line 76
    :cond_3
    invoke-static {v2}, LD1/i;->h(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw v1

    .line 80
    :cond_4
    invoke-static {v2}, LD1/i;->h(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw v1
.end method
