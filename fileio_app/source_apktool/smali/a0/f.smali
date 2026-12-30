.class public final La0/f;
.super La0/g;
.source "SourceFile"


# instance fields
.field public final e:La0/q;

.field public final f:La0/q;

.field public final g:[F


# direct methods
.method public constructor <init>(La0/q;La0/q;I)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v6, 0x3

    .line 11
    const/4 v7, 0x0

    .line 12
    invoke-direct {v0, v2, v1, v2, v7}, La0/g;-><init>(La0/c;La0/c;La0/c;[F)V

    .line 13
    .line 14
    .line 15
    iput-object v1, v0, La0/f;->e:La0/q;

    .line 16
    .line 17
    iput-object v2, v0, La0/f;->f:La0/q;

    .line 18
    .line 19
    iget-object v7, v2, La0/q;->d:La0/s;

    .line 20
    .line 21
    iget-object v8, v1, La0/q;->d:La0/s;

    .line 22
    .line 23
    invoke-static {v8, v7}, La0/j;->d(La0/s;La0/s;)Z

    .line 24
    .line 25
    .line 26
    move-result v7

    .line 27
    iget-object v1, v1, La0/q;->i:[F

    .line 28
    .line 29
    iget-object v9, v2, La0/q;->j:[F

    .line 30
    .line 31
    if-eqz v7, :cond_0

    .line 32
    .line 33
    invoke-static {v9, v1}, La0/j;->h([F[F)[F

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {v8}, La0/s;->a()[F

    .line 39
    .line 40
    .line 41
    move-result-object v7

    .line 42
    iget-object v10, v2, La0/q;->d:La0/s;

    .line 43
    .line 44
    invoke-virtual {v10}, La0/s;->a()[F

    .line 45
    .line 46
    .line 47
    move-result-object v11

    .line 48
    sget-object v12, La0/j;->b:La0/s;

    .line 49
    .line 50
    invoke-static {v8, v12}, La0/j;->d(La0/s;La0/s;)Z

    .line 51
    .line 52
    .line 53
    move-result v8

    .line 54
    sget-object v13, La0/j;->e:[F

    .line 55
    .line 56
    sget-object v14, La0/a;->b:La0/a;

    .line 57
    .line 58
    iget-object v14, v14, La0/a;->a:[F

    .line 59
    .line 60
    const-string v15, "copyOf(this, size)"

    .line 61
    .line 62
    if-nez v8, :cond_1

    .line 63
    .line 64
    invoke-static {v13, v6}, Ljava/util/Arrays;->copyOf([FI)[F

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    invoke-static {v8, v15}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-static {v14, v7, v8}, La0/j;->c([F[F[F)[F

    .line 72
    .line 73
    .line 74
    move-result-object v8

    .line 75
    invoke-static {v8, v1}, La0/j;->h([F[F)[F

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    :cond_1
    invoke-static {v10, v12}, La0/j;->d(La0/s;La0/s;)Z

    .line 80
    .line 81
    .line 82
    move-result v8

    .line 83
    if-nez v8, :cond_2

    .line 84
    .line 85
    invoke-static {v13, v6}, Ljava/util/Arrays;->copyOf([FI)[F

    .line 86
    .line 87
    .line 88
    move-result-object v8

    .line 89
    invoke-static {v8, v15}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-static {v14, v11, v8}, La0/j;->c([F[F[F)[F

    .line 93
    .line 94
    .line 95
    move-result-object v8

    .line 96
    iget-object v2, v2, La0/q;->i:[F

    .line 97
    .line 98
    invoke-static {v8, v2}, La0/j;->h([F[F)[F

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-static {v2}, La0/j;->g([F)[F

    .line 103
    .line 104
    .line 105
    move-result-object v9

    .line 106
    :cond_2
    move/from16 v2, p3

    .line 107
    .line 108
    if-ne v2, v6, :cond_3

    .line 109
    .line 110
    aget v2, v7, v5

    .line 111
    .line 112
    aget v8, v11, v5

    .line 113
    .line 114
    div-float/2addr v2, v8

    .line 115
    aget v8, v7, v4

    .line 116
    .line 117
    aget v10, v11, v4

    .line 118
    .line 119
    div-float/2addr v8, v10

    .line 120
    aget v7, v7, v3

    .line 121
    .line 122
    aget v10, v11, v3

    .line 123
    .line 124
    div-float/2addr v7, v10

    .line 125
    new-array v6, v6, [F

    .line 126
    .line 127
    aput v2, v6, v5

    .line 128
    .line 129
    aput v8, v6, v4

    .line 130
    .line 131
    aput v7, v6, v3

    .line 132
    .line 133
    invoke-static {v6, v1}, La0/j;->i([F[F)[F

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    :cond_3
    invoke-static {v9, v1}, La0/j;->h([F[F)[F

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    :goto_0
    iput-object v1, v0, La0/f;->g:[F

    .line 142
    .line 143
    return-void
.end method


# virtual methods
.method public final a(J)J
    .locals 7

    .line 1
    invoke-static {p1, p2}, LZ/t;->h(J)F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p1, p2}, LZ/t;->g(J)F

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {p1, p2}, LZ/t;->e(J)F

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-static {p1, p2}, LZ/t;->d(J)F

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iget-object p2, p0, La0/f;->e:La0/q;

    .line 18
    .line 19
    float-to-double v3, v0

    .line 20
    iget-object p2, p2, La0/q;->p:La0/m;

    .line 21
    .line 22
    invoke-virtual {p2, v3, v4}, La0/m;->b(D)D

    .line 23
    .line 24
    .line 25
    move-result-wide v3

    .line 26
    double-to-float v0, v3

    .line 27
    float-to-double v3, v1

    .line 28
    invoke-virtual {p2, v3, v4}, La0/m;->b(D)D

    .line 29
    .line 30
    .line 31
    move-result-wide v3

    .line 32
    double-to-float v1, v3

    .line 33
    float-to-double v2, v2

    .line 34
    invoke-virtual {p2, v2, v3}, La0/m;->b(D)D

    .line 35
    .line 36
    .line 37
    move-result-wide v2

    .line 38
    double-to-float p2, v2

    .line 39
    iget-object v2, p0, La0/f;->g:[F

    .line 40
    .line 41
    const/4 v3, 0x0

    .line 42
    aget v3, v2, v3

    .line 43
    .line 44
    mul-float/2addr v3, v0

    .line 45
    const/4 v4, 0x3

    .line 46
    aget v4, v2, v4

    .line 47
    .line 48
    mul-float/2addr v4, v1

    .line 49
    add-float/2addr v4, v3

    .line 50
    const/4 v3, 0x6

    .line 51
    aget v3, v2, v3

    .line 52
    .line 53
    mul-float/2addr v3, p2

    .line 54
    add-float/2addr v3, v4

    .line 55
    const/4 v4, 0x1

    .line 56
    aget v4, v2, v4

    .line 57
    .line 58
    mul-float/2addr v4, v0

    .line 59
    const/4 v5, 0x4

    .line 60
    aget v5, v2, v5

    .line 61
    .line 62
    mul-float/2addr v5, v1

    .line 63
    add-float/2addr v5, v4

    .line 64
    const/4 v4, 0x7

    .line 65
    aget v4, v2, v4

    .line 66
    .line 67
    mul-float/2addr v4, p2

    .line 68
    add-float/2addr v4, v5

    .line 69
    const/4 v5, 0x2

    .line 70
    aget v5, v2, v5

    .line 71
    .line 72
    mul-float/2addr v5, v0

    .line 73
    const/4 v0, 0x5

    .line 74
    aget v0, v2, v0

    .line 75
    .line 76
    mul-float/2addr v0, v1

    .line 77
    add-float/2addr v0, v5

    .line 78
    const/16 v1, 0x8

    .line 79
    .line 80
    aget v1, v2, v1

    .line 81
    .line 82
    mul-float/2addr v1, p2

    .line 83
    add-float/2addr v1, v0

    .line 84
    iget-object p2, p0, La0/f;->f:La0/q;

    .line 85
    .line 86
    iget-object v0, p2, La0/q;->m:La0/m;

    .line 87
    .line 88
    float-to-double v2, v3

    .line 89
    invoke-virtual {v0, v2, v3}, La0/m;->b(D)D

    .line 90
    .line 91
    .line 92
    move-result-wide v2

    .line 93
    double-to-float v0, v2

    .line 94
    float-to-double v2, v4

    .line 95
    iget-object v4, p2, La0/q;->m:La0/m;

    .line 96
    .line 97
    invoke-virtual {v4, v2, v3}, La0/m;->b(D)D

    .line 98
    .line 99
    .line 100
    move-result-wide v2

    .line 101
    double-to-float v2, v2

    .line 102
    float-to-double v5, v1

    .line 103
    invoke-virtual {v4, v5, v6}, La0/m;->b(D)D

    .line 104
    .line 105
    .line 106
    move-result-wide v3

    .line 107
    double-to-float v1, v3

    .line 108
    invoke-static {v0, v2, v1, p1, p2}, LZ/J;->b(FFFFLa0/c;)J

    .line 109
    .line 110
    .line 111
    move-result-wide p1

    .line 112
    return-wide p1
.end method
