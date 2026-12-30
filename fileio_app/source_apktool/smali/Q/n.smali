.class public final LQ/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Iterable;
.implements LE1/a;


# static fields
.field public static final h:LQ/n;


# instance fields
.field public final d:J

.field public final e:J

.field public final f:I

.field public final g:[I


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v7, LQ/n;

    .line 2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    .line 5
    const-wide/16 v3, 0x0

    .line 6
    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    move-object v0, v7

    .line 10
    invoke-direct/range {v0 .. v6}, LQ/n;-><init>(JJI[I)V

    .line 11
    .line 12
    .line 13
    sput-object v7, LQ/n;->h:LQ/n;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(JJI[I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, LQ/n;->d:J

    .line 5
    .line 6
    iput-wide p3, p0, LQ/n;->e:J

    .line 7
    .line 8
    iput p5, p0, LQ/n;->f:I

    .line 9
    .line 10
    iput-object p6, p0, LQ/n;->g:[I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(LQ/n;)LQ/n;
    .locals 14

    .line 1
    sget-object v0, LQ/n;->h:LQ/n;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    if-ne p0, v0, :cond_1

    .line 7
    .line 8
    return-object v0

    .line 9
    :cond_1
    iget v0, p1, LQ/n;->f:I

    .line 10
    .line 11
    iget-object v1, p1, LQ/n;->g:[I

    .line 12
    .line 13
    iget-wide v2, p1, LQ/n;->e:J

    .line 14
    .line 15
    iget-wide v4, p1, LQ/n;->d:J

    .line 16
    .line 17
    iget v11, p0, LQ/n;->f:I

    .line 18
    .line 19
    if-ne v0, v11, :cond_2

    .line 20
    .line 21
    iget-object v12, p0, LQ/n;->g:[I

    .line 22
    .line 23
    if-ne v1, v12, :cond_2

    .line 24
    .line 25
    new-instance p1, LQ/n;

    .line 26
    .line 27
    iget-wide v0, p0, LQ/n;->d:J

    .line 28
    .line 29
    not-long v4, v4

    .line 30
    and-long v7, v0, v4

    .line 31
    .line 32
    iget-wide v0, p0, LQ/n;->e:J

    .line 33
    .line 34
    not-long v2, v2

    .line 35
    and-long v9, v0, v2

    .line 36
    .line 37
    move-object v6, p1

    .line 38
    invoke-direct/range {v6 .. v12}, LQ/n;-><init>(JJI[I)V

    .line 39
    .line 40
    .line 41
    goto :goto_3

    .line 42
    :cond_2
    const/4 v0, 0x0

    .line 43
    if-eqz v1, :cond_3

    .line 44
    .line 45
    array-length v6, v1

    .line 46
    move-object v8, p0

    .line 47
    move v7, v0

    .line 48
    :goto_0
    if-ge v7, v6, :cond_4

    .line 49
    .line 50
    aget v9, v1, v7

    .line 51
    .line 52
    invoke-virtual {v8, v9}, LQ/n;->b(I)LQ/n;

    .line 53
    .line 54
    .line 55
    move-result-object v8

    .line 56
    add-int/lit8 v7, v7, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    move-object v8, p0

    .line 60
    :cond_4
    const-wide/16 v6, 0x0

    .line 61
    .line 62
    cmp-long v1, v2, v6

    .line 63
    .line 64
    const-wide/16 v9, 0x1

    .line 65
    .line 66
    const/16 v11, 0x40

    .line 67
    .line 68
    iget p1, p1, LQ/n;->f:I

    .line 69
    .line 70
    if-eqz v1, :cond_6

    .line 71
    .line 72
    move v1, v0

    .line 73
    :goto_1
    if-ge v1, v11, :cond_6

    .line 74
    .line 75
    shl-long v12, v9, v1

    .line 76
    .line 77
    and-long/2addr v12, v2

    .line 78
    cmp-long v12, v12, v6

    .line 79
    .line 80
    if-eqz v12, :cond_5

    .line 81
    .line 82
    add-int v12, v1, p1

    .line 83
    .line 84
    invoke-virtual {v8, v12}, LQ/n;->b(I)LQ/n;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    :cond_5
    add-int/lit8 v1, v1, 0x1

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_6
    cmp-long v1, v4, v6

    .line 92
    .line 93
    if-eqz v1, :cond_8

    .line 94
    .line 95
    :goto_2
    if-ge v0, v11, :cond_8

    .line 96
    .line 97
    shl-long v1, v9, v0

    .line 98
    .line 99
    and-long/2addr v1, v4

    .line 100
    cmp-long v1, v1, v6

    .line 101
    .line 102
    if-eqz v1, :cond_7

    .line 103
    .line 104
    add-int/lit8 v1, v0, 0x40

    .line 105
    .line 106
    add-int/2addr v1, p1

    .line 107
    invoke-virtual {v8, v1}, LQ/n;->b(I)LQ/n;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    move-object v8, v1

    .line 112
    :cond_7
    add-int/lit8 v0, v0, 0x1

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_8
    move-object p1, v8

    .line 116
    :goto_3
    return-object p1
.end method

.method public final b(I)LQ/n;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    iget v6, v0, LQ/n;->f:I

    .line 6
    .line 7
    sub-int v2, v1, v6

    .line 8
    .line 9
    const-wide/16 v3, 0x0

    .line 10
    .line 11
    const-wide/16 v7, 0x1

    .line 12
    .line 13
    const/16 v5, 0x40

    .line 14
    .line 15
    if-ltz v2, :cond_0

    .line 16
    .line 17
    if-ge v2, v5, :cond_0

    .line 18
    .line 19
    shl-long v1, v7, v2

    .line 20
    .line 21
    iget-wide v7, v0, LQ/n;->e:J

    .line 22
    .line 23
    and-long v9, v7, v1

    .line 24
    .line 25
    cmp-long v3, v9, v3

    .line 26
    .line 27
    if-eqz v3, :cond_5

    .line 28
    .line 29
    new-instance v9, LQ/n;

    .line 30
    .line 31
    not-long v1, v1

    .line 32
    and-long v4, v7, v1

    .line 33
    .line 34
    iget-object v7, v0, LQ/n;->g:[I

    .line 35
    .line 36
    iget-wide v2, v0, LQ/n;->d:J

    .line 37
    .line 38
    move-object v1, v9

    .line 39
    invoke-direct/range {v1 .. v7}, LQ/n;-><init>(JJI[I)V

    .line 40
    .line 41
    .line 42
    return-object v9

    .line 43
    :cond_0
    if-lt v2, v5, :cond_1

    .line 44
    .line 45
    const/16 v9, 0x80

    .line 46
    .line 47
    if-ge v2, v9, :cond_1

    .line 48
    .line 49
    sub-int/2addr v2, v5

    .line 50
    shl-long v1, v7, v2

    .line 51
    .line 52
    iget-wide v7, v0, LQ/n;->d:J

    .line 53
    .line 54
    and-long v9, v7, v1

    .line 55
    .line 56
    cmp-long v3, v9, v3

    .line 57
    .line 58
    if-eqz v3, :cond_5

    .line 59
    .line 60
    new-instance v9, LQ/n;

    .line 61
    .line 62
    not-long v1, v1

    .line 63
    and-long v2, v7, v1

    .line 64
    .line 65
    iget-wide v4, v0, LQ/n;->e:J

    .line 66
    .line 67
    iget-object v7, v0, LQ/n;->g:[I

    .line 68
    .line 69
    move-object v1, v9

    .line 70
    invoke-direct/range {v1 .. v7}, LQ/n;-><init>(JJI[I)V

    .line 71
    .line 72
    .line 73
    return-object v9

    .line 74
    :cond_1
    if-gez v2, :cond_5

    .line 75
    .line 76
    iget-object v2, v0, LQ/n;->g:[I

    .line 77
    .line 78
    if-eqz v2, :cond_5

    .line 79
    .line 80
    invoke-static {v2, v1}, LQ/t;->b([II)I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-ltz v1, :cond_5

    .line 85
    .line 86
    array-length v3, v2

    .line 87
    add-int/lit8 v4, v3, -0x1

    .line 88
    .line 89
    if-nez v4, :cond_2

    .line 90
    .line 91
    new-instance v1, LQ/n;

    .line 92
    .line 93
    iget-wide v6, v0, LQ/n;->d:J

    .line 94
    .line 95
    iget-wide v8, v0, LQ/n;->e:J

    .line 96
    .line 97
    iget v10, v0, LQ/n;->f:I

    .line 98
    .line 99
    const/4 v11, 0x0

    .line 100
    move-object v5, v1

    .line 101
    invoke-direct/range {v5 .. v11}, LQ/n;-><init>(JJI[I)V

    .line 102
    .line 103
    .line 104
    return-object v1

    .line 105
    :cond_2
    new-array v5, v4, [I

    .line 106
    .line 107
    if-lez v1, :cond_3

    .line 108
    .line 109
    const/4 v6, 0x0

    .line 110
    invoke-static {v2, v5, v6, v6, v1}, Ls1/k;->s0([I[IIII)V

    .line 111
    .line 112
    .line 113
    :cond_3
    if-ge v1, v4, :cond_4

    .line 114
    .line 115
    add-int/lit8 v4, v1, 0x1

    .line 116
    .line 117
    invoke-static {v2, v5, v1, v4, v3}, Ls1/k;->s0([I[IIII)V

    .line 118
    .line 119
    .line 120
    :cond_4
    new-instance v1, LQ/n;

    .line 121
    .line 122
    iget v2, v0, LQ/n;->f:I

    .line 123
    .line 124
    iget-wide v13, v0, LQ/n;->d:J

    .line 125
    .line 126
    iget-wide v3, v0, LQ/n;->e:J

    .line 127
    .line 128
    move-object v12, v1

    .line 129
    move-wide v15, v3

    .line 130
    move/from16 v17, v2

    .line 131
    .line 132
    move-object/from16 v18, v5

    .line 133
    .line 134
    invoke-direct/range {v12 .. v18}, LQ/n;-><init>(JJI[I)V

    .line 135
    .line 136
    .line 137
    return-object v1

    .line 138
    :cond_5
    return-object v0
.end method

.method public final c(I)Z
    .locals 10

    .line 1
    iget v0, p0, LQ/n;->f:I

    .line 2
    .line 3
    sub-int v0, p1, v0

    .line 4
    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    const-wide/16 v3, 0x1

    .line 8
    .line 9
    const/4 v5, 0x1

    .line 10
    const/16 v6, 0x40

    .line 11
    .line 12
    const/4 v7, 0x0

    .line 13
    if-ltz v0, :cond_1

    .line 14
    .line 15
    if-ge v0, v6, :cond_1

    .line 16
    .line 17
    shl-long/2addr v3, v0

    .line 18
    iget-wide v8, p0, LQ/n;->e:J

    .line 19
    .line 20
    and-long/2addr v3, v8

    .line 21
    cmp-long p1, v3, v1

    .line 22
    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v5, v7

    .line 27
    :goto_0
    return v5

    .line 28
    :cond_1
    if-lt v0, v6, :cond_3

    .line 29
    .line 30
    const/16 v8, 0x80

    .line 31
    .line 32
    if-ge v0, v8, :cond_3

    .line 33
    .line 34
    sub-int/2addr v0, v6

    .line 35
    shl-long/2addr v3, v0

    .line 36
    iget-wide v8, p0, LQ/n;->d:J

    .line 37
    .line 38
    and-long/2addr v3, v8

    .line 39
    cmp-long p1, v3, v1

    .line 40
    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    move v5, v7

    .line 45
    :goto_1
    return v5

    .line 46
    :cond_3
    if-lez v0, :cond_4

    .line 47
    .line 48
    return v7

    .line 49
    :cond_4
    iget-object v0, p0, LQ/n;->g:[I

    .line 50
    .line 51
    if-eqz v0, :cond_6

    .line 52
    .line 53
    invoke-static {v0, p1}, LQ/t;->b([II)I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-ltz p1, :cond_5

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_5
    move v5, v7

    .line 61
    :goto_2
    move v7, v5

    .line 62
    :cond_6
    return v7
.end method

.method public final d(LQ/n;)LQ/n;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    sget-object v2, LQ/n;->h:LQ/n;

    .line 6
    .line 7
    if-ne v1, v2, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    if-ne v0, v2, :cond_1

    .line 11
    .line 12
    return-object v1

    .line 13
    :cond_1
    iget v2, v1, LQ/n;->f:I

    .line 14
    .line 15
    iget-wide v3, v0, LQ/n;->e:J

    .line 16
    .line 17
    iget-wide v5, v0, LQ/n;->d:J

    .line 18
    .line 19
    iget-object v7, v1, LQ/n;->g:[I

    .line 20
    .line 21
    iget-wide v8, v1, LQ/n;->e:J

    .line 22
    .line 23
    iget-wide v10, v1, LQ/n;->d:J

    .line 24
    .line 25
    iget v15, v0, LQ/n;->f:I

    .line 26
    .line 27
    if-ne v2, v15, :cond_2

    .line 28
    .line 29
    iget-object v2, v0, LQ/n;->g:[I

    .line 30
    .line 31
    if-ne v7, v2, :cond_2

    .line 32
    .line 33
    new-instance v1, LQ/n;

    .line 34
    .line 35
    or-long v13, v5, v10

    .line 36
    .line 37
    or-long/2addr v3, v8

    .line 38
    move-object v12, v1

    .line 39
    move v5, v15

    .line 40
    move-wide v15, v3

    .line 41
    move/from16 v17, v5

    .line 42
    .line 43
    move-object/from16 v18, v2

    .line 44
    .line 45
    invoke-direct/range {v12 .. v18}, LQ/n;-><init>(JJI[I)V

    .line 46
    .line 47
    .line 48
    goto/16 :goto_6

    .line 49
    .line 50
    :cond_2
    const-wide/16 v12, 0x1

    .line 51
    .line 52
    const/16 v2, 0x40

    .line 53
    .line 54
    const-wide/16 v15, 0x0

    .line 55
    .line 56
    iget-object v14, v0, LQ/n;->g:[I

    .line 57
    .line 58
    if-nez v14, :cond_7

    .line 59
    .line 60
    if-eqz v14, :cond_3

    .line 61
    .line 62
    array-length v7, v14

    .line 63
    const/4 v8, 0x0

    .line 64
    :goto_0
    if-ge v8, v7, :cond_3

    .line 65
    .line 66
    aget v9, v14, v8

    .line 67
    .line 68
    invoke-virtual {v1, v9}, LQ/n;->e(I)LQ/n;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    add-int/lit8 v8, v8, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_3
    cmp-long v7, v3, v15

    .line 76
    .line 77
    iget v8, v0, LQ/n;->f:I

    .line 78
    .line 79
    if-eqz v7, :cond_5

    .line 80
    .line 81
    const/4 v7, 0x0

    .line 82
    :goto_1
    if-ge v7, v2, :cond_5

    .line 83
    .line 84
    shl-long v9, v12, v7

    .line 85
    .line 86
    and-long/2addr v9, v3

    .line 87
    cmp-long v9, v9, v15

    .line 88
    .line 89
    if-eqz v9, :cond_4

    .line 90
    .line 91
    add-int v9, v7, v8

    .line 92
    .line 93
    invoke-virtual {v1, v9}, LQ/n;->e(I)LQ/n;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    :cond_4
    add-int/lit8 v7, v7, 0x1

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_5
    cmp-long v3, v5, v15

    .line 101
    .line 102
    if-eqz v3, :cond_e

    .line 103
    .line 104
    const/4 v14, 0x0

    .line 105
    :goto_2
    if-ge v14, v2, :cond_e

    .line 106
    .line 107
    shl-long v3, v12, v14

    .line 108
    .line 109
    and-long/2addr v3, v5

    .line 110
    cmp-long v3, v3, v15

    .line 111
    .line 112
    if-eqz v3, :cond_6

    .line 113
    .line 114
    add-int/lit8 v3, v14, 0x40

    .line 115
    .line 116
    add-int/2addr v3, v8

    .line 117
    invoke-virtual {v1, v3}, LQ/n;->e(I)LQ/n;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    :cond_6
    add-int/lit8 v14, v14, 0x1

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_7
    if-eqz v7, :cond_8

    .line 125
    .line 126
    array-length v3, v7

    .line 127
    move-object v5, v0

    .line 128
    const/4 v4, 0x0

    .line 129
    :goto_3
    if-ge v4, v3, :cond_9

    .line 130
    .line 131
    aget v6, v7, v4

    .line 132
    .line 133
    invoke-virtual {v5, v6}, LQ/n;->e(I)LQ/n;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    add-int/lit8 v4, v4, 0x1

    .line 138
    .line 139
    goto :goto_3

    .line 140
    :cond_8
    move-object v5, v0

    .line 141
    :cond_9
    cmp-long v3, v8, v15

    .line 142
    .line 143
    iget v1, v1, LQ/n;->f:I

    .line 144
    .line 145
    if-eqz v3, :cond_b

    .line 146
    .line 147
    const/4 v3, 0x0

    .line 148
    :goto_4
    if-ge v3, v2, :cond_b

    .line 149
    .line 150
    shl-long v6, v12, v3

    .line 151
    .line 152
    and-long/2addr v6, v8

    .line 153
    cmp-long v4, v6, v15

    .line 154
    .line 155
    if-eqz v4, :cond_a

    .line 156
    .line 157
    add-int v4, v3, v1

    .line 158
    .line 159
    invoke-virtual {v5, v4}, LQ/n;->e(I)LQ/n;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    move-object v5, v4

    .line 164
    :cond_a
    add-int/lit8 v3, v3, 0x1

    .line 165
    .line 166
    goto :goto_4

    .line 167
    :cond_b
    cmp-long v3, v10, v15

    .line 168
    .line 169
    if-eqz v3, :cond_d

    .line 170
    .line 171
    const/4 v14, 0x0

    .line 172
    :goto_5
    if-ge v14, v2, :cond_d

    .line 173
    .line 174
    shl-long v3, v12, v14

    .line 175
    .line 176
    and-long/2addr v3, v10

    .line 177
    cmp-long v3, v3, v15

    .line 178
    .line 179
    if-eqz v3, :cond_c

    .line 180
    .line 181
    add-int/lit8 v3, v14, 0x40

    .line 182
    .line 183
    add-int/2addr v3, v1

    .line 184
    invoke-virtual {v5, v3}, LQ/n;->e(I)LQ/n;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    move-object v5, v3

    .line 189
    :cond_c
    add-int/lit8 v14, v14, 0x1

    .line 190
    .line 191
    goto :goto_5

    .line 192
    :cond_d
    move-object v1, v5

    .line 193
    :cond_e
    :goto_6
    return-object v1
.end method

.method public final e(I)LQ/n;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    iget v6, v0, LQ/n;->f:I

    .line 6
    .line 7
    sub-int v2, v1, v6

    .line 8
    .line 9
    iget-wide v4, v0, LQ/n;->e:J

    .line 10
    .line 11
    const-wide/16 v7, 0x1

    .line 12
    .line 13
    const-wide/16 v9, 0x0

    .line 14
    .line 15
    const/16 v3, 0x40

    .line 16
    .line 17
    if-ltz v2, :cond_0

    .line 18
    .line 19
    if-ge v2, v3, :cond_0

    .line 20
    .line 21
    shl-long v1, v7, v2

    .line 22
    .line 23
    and-long v7, v4, v1

    .line 24
    .line 25
    cmp-long v3, v7, v9

    .line 26
    .line 27
    if-nez v3, :cond_a

    .line 28
    .line 29
    new-instance v8, LQ/n;

    .line 30
    .line 31
    or-long/2addr v4, v1

    .line 32
    iget-object v7, v0, LQ/n;->g:[I

    .line 33
    .line 34
    iget-wide v2, v0, LQ/n;->d:J

    .line 35
    .line 36
    move-object v1, v8

    .line 37
    invoke-direct/range {v1 .. v7}, LQ/n;-><init>(JJI[I)V

    .line 38
    .line 39
    .line 40
    return-object v8

    .line 41
    :cond_0
    iget-wide v11, v0, LQ/n;->d:J

    .line 42
    .line 43
    const/16 v13, 0x80

    .line 44
    .line 45
    if-lt v2, v3, :cond_1

    .line 46
    .line 47
    if-ge v2, v13, :cond_1

    .line 48
    .line 49
    sub-int/2addr v2, v3

    .line 50
    shl-long v1, v7, v2

    .line 51
    .line 52
    and-long v7, v11, v1

    .line 53
    .line 54
    cmp-long v3, v7, v9

    .line 55
    .line 56
    if-nez v3, :cond_a

    .line 57
    .line 58
    new-instance v8, LQ/n;

    .line 59
    .line 60
    or-long v2, v11, v1

    .line 61
    .line 62
    iget-object v7, v0, LQ/n;->g:[I

    .line 63
    .line 64
    move-object v1, v8

    .line 65
    invoke-direct/range {v1 .. v7}, LQ/n;-><init>(JJI[I)V

    .line 66
    .line 67
    .line 68
    return-object v8

    .line 69
    :cond_1
    iget-object v14, v0, LQ/n;->g:[I

    .line 70
    .line 71
    if-lt v2, v13, :cond_8

    .line 72
    .line 73
    invoke-virtual/range {p0 .. p1}, LQ/n;->c(I)Z

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    if-nez v2, :cond_a

    .line 78
    .line 79
    add-int/lit8 v2, v1, 0x1

    .line 80
    .line 81
    div-int/2addr v2, v3

    .line 82
    mul-int/2addr v2, v3

    .line 83
    iget v6, v0, LQ/n;->f:I

    .line 84
    .line 85
    const/4 v13, 0x0

    .line 86
    move-wide/from16 v17, v11

    .line 87
    .line 88
    :goto_0
    if-ge v6, v2, :cond_6

    .line 89
    .line 90
    cmp-long v11, v4, v9

    .line 91
    .line 92
    if-eqz v11, :cond_4

    .line 93
    .line 94
    if-nez v13, :cond_2

    .line 95
    .line 96
    new-instance v13, Ljava/util/ArrayList;

    .line 97
    .line 98
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 99
    .line 100
    .line 101
    if-eqz v14, :cond_2

    .line 102
    .line 103
    array-length v11, v14

    .line 104
    const/4 v12, 0x0

    .line 105
    :goto_1
    if-ge v12, v11, :cond_2

    .line 106
    .line 107
    aget v16, v14, v12

    .line 108
    .line 109
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 110
    .line 111
    .line 112
    move-result-object v15

    .line 113
    invoke-virtual {v13, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    add-int/lit8 v12, v12, 0x1

    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_2
    const/4 v11, 0x0

    .line 120
    :goto_2
    if-ge v11, v3, :cond_4

    .line 121
    .line 122
    shl-long v15, v7, v11

    .line 123
    .line 124
    and-long/2addr v15, v4

    .line 125
    cmp-long v12, v15, v9

    .line 126
    .line 127
    if-eqz v12, :cond_3

    .line 128
    .line 129
    add-int v12, v11, v6

    .line 130
    .line 131
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 132
    .line 133
    .line 134
    move-result-object v12

    .line 135
    invoke-interface {v13, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    :cond_3
    add-int/lit8 v11, v11, 0x1

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_4
    cmp-long v4, v17, v9

    .line 142
    .line 143
    if-nez v4, :cond_5

    .line 144
    .line 145
    move/from16 v21, v2

    .line 146
    .line 147
    move-wide v4, v9

    .line 148
    goto :goto_3

    .line 149
    :cond_5
    add-int/lit8 v6, v6, 0x40

    .line 150
    .line 151
    move-wide/from16 v4, v17

    .line 152
    .line 153
    move-wide/from16 v17, v9

    .line 154
    .line 155
    goto :goto_0

    .line 156
    :cond_6
    move/from16 v21, v6

    .line 157
    .line 158
    :goto_3
    new-instance v2, LQ/n;

    .line 159
    .line 160
    if-eqz v13, :cond_7

    .line 161
    .line 162
    invoke-interface {v13}, Ljava/util/Collection;->size()I

    .line 163
    .line 164
    .line 165
    move-result v3

    .line 166
    new-array v14, v3, [I

    .line 167
    .line 168
    invoke-interface {v13}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    const/4 v15, 0x0

    .line 173
    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 174
    .line 175
    .line 176
    move-result v6

    .line 177
    if-eqz v6, :cond_7

    .line 178
    .line 179
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v6

    .line 183
    check-cast v6, Ljava/lang/Number;

    .line 184
    .line 185
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 186
    .line 187
    .line 188
    move-result v6

    .line 189
    add-int/lit8 v7, v15, 0x1

    .line 190
    .line 191
    aput v6, v14, v15

    .line 192
    .line 193
    move v15, v7

    .line 194
    goto :goto_4

    .line 195
    :cond_7
    move-object/from16 v22, v14

    .line 196
    .line 197
    move-object/from16 v16, v2

    .line 198
    .line 199
    move-wide/from16 v19, v4

    .line 200
    .line 201
    invoke-direct/range {v16 .. v22}, LQ/n;-><init>(JJI[I)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v2, v1}, LQ/n;->e(I)LQ/n;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    return-object v1

    .line 209
    :cond_8
    if-nez v14, :cond_9

    .line 210
    .line 211
    new-instance v8, LQ/n;

    .line 212
    .line 213
    filled-new-array/range {p1 .. p1}, [I

    .line 214
    .line 215
    .line 216
    move-result-object v7

    .line 217
    move-object v1, v8

    .line 218
    move-wide v2, v11

    .line 219
    invoke-direct/range {v1 .. v7}, LQ/n;-><init>(JJI[I)V

    .line 220
    .line 221
    .line 222
    return-object v8

    .line 223
    :cond_9
    invoke-static {v14, v1}, LQ/t;->b([II)I

    .line 224
    .line 225
    .line 226
    move-result v2

    .line 227
    if-gez v2, :cond_a

    .line 228
    .line 229
    add-int/lit8 v2, v2, 0x1

    .line 230
    .line 231
    neg-int v2, v2

    .line 232
    array-length v3, v14

    .line 233
    add-int/lit8 v4, v3, 0x1

    .line 234
    .line 235
    new-array v11, v4, [I

    .line 236
    .line 237
    const/4 v4, 0x0

    .line 238
    invoke-static {v14, v11, v4, v4, v2}, Ls1/k;->s0([I[IIII)V

    .line 239
    .line 240
    .line 241
    add-int/lit8 v4, v2, 0x1

    .line 242
    .line 243
    invoke-static {v14, v11, v4, v2, v3}, Ls1/k;->s0([I[IIII)V

    .line 244
    .line 245
    .line 246
    aput v1, v11, v2

    .line 247
    .line 248
    new-instance v1, LQ/n;

    .line 249
    .line 250
    iget v10, v0, LQ/n;->f:I

    .line 251
    .line 252
    iget-wide v6, v0, LQ/n;->d:J

    .line 253
    .line 254
    iget-wide v8, v0, LQ/n;->e:J

    .line 255
    .line 256
    move-object v5, v1

    .line 257
    invoke-direct/range {v5 .. v11}, LQ/n;-><init>(JJI[I)V

    .line 258
    .line 259
    .line 260
    return-object v1

    .line 261
    :cond_a
    return-object v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 2

    .line 1
    new-instance v0, LQ/m;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LQ/m;-><init>(LQ/n;Lv1/d;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, LF1/a;->R(Lkotlin/jvm/functions/Function2;)LK1/g;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 10

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " ["

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    new-instance v1, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-static {p0}, Ls1/n;->K(Ljava/lang/Iterable;)I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, LQ/n;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    :goto_0
    move-object v3, v2

    .line 32
    check-cast v3, LK1/g;

    .line 33
    .line 34
    invoke-virtual {v3}, LK1/g;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_0

    .line 39
    .line 40
    invoke-virtual {v3}, LK1/g;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    check-cast v3, Ljava/lang/Number;

    .line 45
    .line 46
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v3, ""

    .line 64
    .line 65
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    const/4 v5, 0x0

    .line 73
    move v6, v5

    .line 74
    :goto_1
    if-ge v5, v4, :cond_5

    .line 75
    .line 76
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v7

    .line 80
    const/4 v8, 0x1

    .line 81
    add-int/2addr v6, v8

    .line 82
    if-le v6, v8, :cond_1

    .line 83
    .line 84
    const-string v9, ", "

    .line 85
    .line 86
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 87
    .line 88
    .line 89
    :cond_1
    if-nez v7, :cond_2

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_2
    instance-of v8, v7, Ljava/lang/CharSequence;

    .line 93
    .line 94
    :goto_2
    if-eqz v8, :cond_3

    .line 95
    .line 96
    check-cast v7, Ljava/lang/CharSequence;

    .line 97
    .line 98
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 99
    .line 100
    .line 101
    goto :goto_3

    .line 102
    :cond_3
    instance-of v8, v7, Ljava/lang/Character;

    .line 103
    .line 104
    if-eqz v8, :cond_4

    .line 105
    .line 106
    check-cast v7, Ljava/lang/Character;

    .line 107
    .line 108
    invoke-virtual {v7}, Ljava/lang/Character;->charValue()C

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/Appendable;

    .line 113
    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_4
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v7

    .line 120
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 121
    .line 122
    .line 123
    :goto_3
    add-int/lit8 v5, v5, 0x1

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_5
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const/16 v1, 0x5d

    .line 137
    .line 138
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    return-object v0
.end method
