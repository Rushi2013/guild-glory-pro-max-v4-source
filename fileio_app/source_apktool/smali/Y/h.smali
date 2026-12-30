.class public abstract LY/h;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final C([F[FI[F)V
    .locals 16

    .line 1
    move/from16 v0, p2

    .line 2
    .line 3
    if-eqz v0, :cond_f

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    if-lt v1, v0, :cond_0

    .line 7
    .line 8
    add-int/lit8 v1, v0, -0x1

    .line 9
    .line 10
    :cond_0
    add-int/lit8 v2, v1, 0x1

    .line 11
    .line 12
    new-array v3, v2, [[F

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    move v5, v4

    .line 16
    :goto_0
    if-ge v5, v2, :cond_1

    .line 17
    .line 18
    new-array v6, v0, [F

    .line 19
    .line 20
    aput-object v6, v3, v5

    .line 21
    .line 22
    add-int/lit8 v5, v5, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    move v5, v4

    .line 26
    :goto_1
    const/high16 v6, 0x3f800000    # 1.0f

    .line 27
    .line 28
    if-ge v5, v0, :cond_3

    .line 29
    .line 30
    aget-object v7, v3, v4

    .line 31
    .line 32
    aput v6, v7, v5

    .line 33
    .line 34
    const/4 v6, 0x1

    .line 35
    :goto_2
    if-ge v6, v2, :cond_2

    .line 36
    .line 37
    add-int/lit8 v7, v6, -0x1

    .line 38
    .line 39
    aget-object v7, v3, v7

    .line 40
    .line 41
    aget v7, v7, v5

    .line 42
    .line 43
    aget v8, p0, v5

    .line 44
    .line 45
    mul-float/2addr v7, v8

    .line 46
    aget-object v8, v3, v6

    .line 47
    .line 48
    aput v7, v8, v5

    .line 49
    .line 50
    add-int/lit8 v6, v6, 0x1

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    new-array v5, v2, [[F

    .line 57
    .line 58
    move v7, v4

    .line 59
    :goto_3
    if-ge v7, v2, :cond_4

    .line 60
    .line 61
    new-array v8, v0, [F

    .line 62
    .line 63
    aput-object v8, v5, v7

    .line 64
    .line 65
    add-int/lit8 v7, v7, 0x1

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_4
    new-array v7, v2, [[F

    .line 69
    .line 70
    move v8, v4

    .line 71
    :goto_4
    if-ge v8, v2, :cond_5

    .line 72
    .line 73
    new-array v9, v2, [F

    .line 74
    .line 75
    aput-object v9, v7, v8

    .line 76
    .line 77
    add-int/lit8 v8, v8, 0x1

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_5
    move v8, v4

    .line 81
    :goto_5
    if-ge v8, v2, :cond_c

    .line 82
    .line 83
    aget-object v9, v5, v8

    .line 84
    .line 85
    aget-object v10, v3, v8

    .line 86
    .line 87
    const-string v11, "<this>"

    .line 88
    .line 89
    invoke-static {v10, v11}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    const-string v11, "destination"

    .line 93
    .line 94
    invoke-static {v9, v11}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-static {v10, v4, v9, v4, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 98
    .line 99
    .line 100
    move v10, v4

    .line 101
    :goto_6
    if-ge v10, v8, :cond_7

    .line 102
    .line 103
    aget-object v11, v5, v10

    .line 104
    .line 105
    invoke-static {v9, v11}, LY/h;->m([F[F)F

    .line 106
    .line 107
    .line 108
    move-result v12

    .line 109
    move v13, v4

    .line 110
    :goto_7
    if-ge v13, v0, :cond_6

    .line 111
    .line 112
    aget v14, v9, v13

    .line 113
    .line 114
    aget v15, v11, v13

    .line 115
    .line 116
    mul-float/2addr v15, v12

    .line 117
    sub-float/2addr v14, v15

    .line 118
    aput v14, v9, v13

    .line 119
    .line 120
    add-int/lit8 v13, v13, 0x1

    .line 121
    .line 122
    goto :goto_7

    .line 123
    :cond_6
    add-int/lit8 v10, v10, 0x1

    .line 124
    .line 125
    goto :goto_6

    .line 126
    :cond_7
    invoke-static {v9, v9}, LY/h;->m([F[F)F

    .line 127
    .line 128
    .line 129
    move-result v10

    .line 130
    float-to-double v10, v10

    .line 131
    invoke-static {v10, v11}, Ljava/lang/Math;->sqrt(D)D

    .line 132
    .line 133
    .line 134
    move-result-wide v10

    .line 135
    double-to-float v10, v10

    .line 136
    const v11, 0x358637bd    # 1.0E-6f

    .line 137
    .line 138
    .line 139
    cmpg-float v12, v10, v11

    .line 140
    .line 141
    if-gez v12, :cond_8

    .line 142
    .line 143
    move v10, v11

    .line 144
    :cond_8
    div-float v10, v6, v10

    .line 145
    .line 146
    move v11, v4

    .line 147
    :goto_8
    if-ge v11, v0, :cond_9

    .line 148
    .line 149
    aget v12, v9, v11

    .line 150
    .line 151
    mul-float/2addr v12, v10

    .line 152
    aput v12, v9, v11

    .line 153
    .line 154
    add-int/lit8 v11, v11, 0x1

    .line 155
    .line 156
    goto :goto_8

    .line 157
    :cond_9
    aget-object v10, v7, v8

    .line 158
    .line 159
    move v11, v4

    .line 160
    :goto_9
    if-ge v11, v2, :cond_b

    .line 161
    .line 162
    if-ge v11, v8, :cond_a

    .line 163
    .line 164
    const/4 v12, 0x0

    .line 165
    goto :goto_a

    .line 166
    :cond_a
    aget-object v12, v3, v11

    .line 167
    .line 168
    invoke-static {v9, v12}, LY/h;->m([F[F)F

    .line 169
    .line 170
    .line 171
    move-result v12

    .line 172
    :goto_a
    aput v12, v10, v11

    .line 173
    .line 174
    add-int/lit8 v11, v11, 0x1

    .line 175
    .line 176
    goto :goto_9

    .line 177
    :cond_b
    add-int/lit8 v8, v8, 0x1

    .line 178
    .line 179
    goto :goto_5

    .line 180
    :cond_c
    move v0, v1

    .line 181
    :goto_b
    const/4 v2, -0x1

    .line 182
    if-ge v2, v0, :cond_e

    .line 183
    .line 184
    aget-object v2, v5, v0

    .line 185
    .line 186
    move-object/from16 v3, p1

    .line 187
    .line 188
    invoke-static {v2, v3}, LY/h;->m([F[F)F

    .line 189
    .line 190
    .line 191
    move-result v2

    .line 192
    aget-object v4, v7, v0

    .line 193
    .line 194
    add-int/lit8 v6, v0, 0x1

    .line 195
    .line 196
    if-gt v6, v1, :cond_d

    .line 197
    .line 198
    move v8, v1

    .line 199
    :goto_c
    aget v9, v4, v8

    .line 200
    .line 201
    aget v10, p3, v8

    .line 202
    .line 203
    mul-float/2addr v9, v10

    .line 204
    sub-float/2addr v2, v9

    .line 205
    if-eq v8, v6, :cond_d

    .line 206
    .line 207
    add-int/lit8 v8, v8, -0x1

    .line 208
    .line 209
    goto :goto_c

    .line 210
    :cond_d
    aget v4, v4, v0

    .line 211
    .line 212
    div-float/2addr v2, v4

    .line 213
    aput v2, p3, v0

    .line 214
    .line 215
    add-int/lit8 v0, v0, -0x1

    .line 216
    .line 217
    goto :goto_b

    .line 218
    :cond_e
    return-void

    .line 219
    :cond_f
    const-string v0, "At least one point must be provided"

    .line 220
    .line 221
    invoke-static {v0}, LY/h;->H(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    const/4 v0, 0x0

    .line 225
    throw v0
.end method

.method public static final E(Lz0/G;LL0/k;)Lz0/G;
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v2, Lz0/G;

    .line 4
    .line 5
    iget-object v3, v0, Lz0/G;->a:Lz0/z;

    .line 6
    .line 7
    sget-object v4, Lz0/A;->d:LK0/k;

    .line 8
    .line 9
    iget-object v4, v3, Lz0/z;->a:LK0/k;

    .line 10
    .line 11
    sget-object v5, LK0/j;->a:LK0/j;

    .line 12
    .line 13
    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    if-nez v5, :cond_0

    .line 18
    .line 19
    :goto_0
    move-object v6, v4

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    sget-object v4, Lz0/A;->d:LK0/k;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :goto_1
    iget-wide v4, v3, Lz0/z;->b:J

    .line 25
    .line 26
    invoke-static {v4, v5}, LF1/a;->Q(J)Z

    .line 27
    .line 28
    .line 29
    move-result v7

    .line 30
    if-eqz v7, :cond_1

    .line 31
    .line 32
    sget-wide v4, Lz0/A;->a:J

    .line 33
    .line 34
    :cond_1
    move-wide v7, v4

    .line 35
    iget-object v4, v3, Lz0/z;->c:LE0/l;

    .line 36
    .line 37
    if-nez v4, :cond_2

    .line 38
    .line 39
    sget-object v4, LE0/l;->f:LE0/l;

    .line 40
    .line 41
    :cond_2
    move-object v9, v4

    .line 42
    iget-object v4, v3, Lz0/z;->d:LE0/j;

    .line 43
    .line 44
    if-eqz v4, :cond_3

    .line 45
    .line 46
    iget v4, v4, LE0/j;->a:I

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_3
    const/4 v4, 0x0

    .line 50
    :goto_2
    new-instance v10, LE0/j;

    .line 51
    .line 52
    invoke-direct {v10, v4}, LE0/j;-><init>(I)V

    .line 53
    .line 54
    .line 55
    iget-object v4, v3, Lz0/z;->e:LE0/k;

    .line 56
    .line 57
    if-eqz v4, :cond_4

    .line 58
    .line 59
    iget v4, v4, LE0/k;->a:I

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_4
    const/4 v4, 0x1

    .line 63
    :goto_3
    new-instance v11, LE0/k;

    .line 64
    .line 65
    invoke-direct {v11, v4}, LE0/k;-><init>(I)V

    .line 66
    .line 67
    .line 68
    iget-object v4, v3, Lz0/z;->f:LE0/r;

    .line 69
    .line 70
    if-nez v4, :cond_5

    .line 71
    .line 72
    sget-object v4, LE0/r;->a:LE0/c;

    .line 73
    .line 74
    :cond_5
    move-object v12, v4

    .line 75
    iget-object v4, v3, Lz0/z;->g:Ljava/lang/String;

    .line 76
    .line 77
    if-nez v4, :cond_6

    .line 78
    .line 79
    const-string v4, ""

    .line 80
    .line 81
    :cond_6
    move-object v13, v4

    .line 82
    iget-wide v14, v3, Lz0/z;->h:J

    .line 83
    .line 84
    invoke-static {v14, v15}, LF1/a;->Q(J)Z

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    if-eqz v4, :cond_7

    .line 89
    .line 90
    sget-wide v14, Lz0/A;->b:J

    .line 91
    .line 92
    :cond_7
    iget-object v4, v3, Lz0/z;->i:LK0/a;

    .line 93
    .line 94
    if-eqz v4, :cond_8

    .line 95
    .line 96
    iget v4, v4, LK0/a;->a:F

    .line 97
    .line 98
    goto :goto_4

    .line 99
    :cond_8
    const/4 v4, 0x0

    .line 100
    :goto_4
    new-instance v1, LK0/a;

    .line 101
    .line 102
    invoke-direct {v1, v4}, LK0/a;-><init>(F)V

    .line 103
    .line 104
    .line 105
    iget-object v4, v3, Lz0/z;->j:LK0/l;

    .line 106
    .line 107
    if-nez v4, :cond_9

    .line 108
    .line 109
    sget-object v4, LK0/l;->c:LK0/l;

    .line 110
    .line 111
    :cond_9
    move-object/from16 v17, v4

    .line 112
    .line 113
    iget-object v4, v3, Lz0/z;->k:LG0/b;

    .line 114
    .line 115
    if-nez v4, :cond_c

    .line 116
    .line 117
    sget-object v4, LG0/b;->f:LG0/b;

    .line 118
    .line 119
    sget-object v4, LG0/c;->a:LF0/n;

    .line 120
    .line 121
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    .line 123
    .line 124
    invoke-static {}, Landroid/os/LocaleList;->getDefault()Landroid/os/LocaleList;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    move-object/from16 v24, v2

    .line 129
    .line 130
    iget-object v2, v4, LF0/n;->c:Ljava/lang/Object;

    .line 131
    .line 132
    check-cast v2, LE0/a;

    .line 133
    .line 134
    monitor-enter v2

    .line 135
    :try_start_0
    iget-object v0, v4, LF0/n;->a:Ljava/lang/Object;

    .line 136
    .line 137
    check-cast v0, LG0/b;

    .line 138
    .line 139
    if-eqz v0, :cond_a

    .line 140
    .line 141
    move-object/from16 v18, v0

    .line 142
    .line 143
    iget-object v0, v4, LF0/n;->b:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v0, Landroid/os/LocaleList;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 146
    .line 147
    if-ne v5, v0, :cond_a

    .line 148
    .line 149
    monitor-exit v2

    .line 150
    move-wide/from16 v19, v14

    .line 151
    .line 152
    move-object/from16 v0, v18

    .line 153
    .line 154
    move-object/from16 v18, v1

    .line 155
    .line 156
    goto :goto_7

    .line 157
    :cond_a
    :try_start_1
    invoke-virtual {v5}, Landroid/os/LocaleList;->size()I

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    move-object/from16 v18, v1

    .line 162
    .line 163
    new-instance v1, Ljava/util/ArrayList;

    .line 164
    .line 165
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 166
    .line 167
    .line 168
    move-wide/from16 v19, v14

    .line 169
    .line 170
    const/4 v14, 0x0

    .line 171
    :goto_5
    if-ge v14, v0, :cond_b

    .line 172
    .line 173
    new-instance v15, LG0/a;

    .line 174
    .line 175
    move/from16 v16, v0

    .line 176
    .line 177
    invoke-virtual {v5, v14}, Landroid/os/LocaleList;->get(I)Ljava/util/Locale;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    invoke-direct {v15, v0}, LG0/a;-><init>(Ljava/util/Locale;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v1, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    const/4 v0, 0x1

    .line 188
    add-int/2addr v14, v0

    .line 189
    move/from16 v0, v16

    .line 190
    .line 191
    goto :goto_5

    .line 192
    :catchall_0
    move-exception v0

    .line 193
    goto :goto_6

    .line 194
    :cond_b
    new-instance v0, LG0/b;

    .line 195
    .line 196
    invoke-direct {v0, v1}, LG0/b;-><init>(Ljava/util/List;)V

    .line 197
    .line 198
    .line 199
    iput-object v5, v4, LF0/n;->b:Ljava/lang/Object;

    .line 200
    .line 201
    iput-object v0, v4, LF0/n;->a:Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 202
    .line 203
    monitor-exit v2

    .line 204
    goto :goto_7

    .line 205
    :goto_6
    monitor-exit v2

    .line 206
    throw v0

    .line 207
    :cond_c
    move-object/from16 v18, v1

    .line 208
    .line 209
    move-object/from16 v24, v2

    .line 210
    .line 211
    move-wide/from16 v19, v14

    .line 212
    .line 213
    move-object v0, v4

    .line 214
    :goto_7
    iget-wide v1, v3, Lz0/z;->l:J

    .line 215
    .line 216
    const-wide/16 v4, 0x10

    .line 217
    .line 218
    cmp-long v4, v1, v4

    .line 219
    .line 220
    if-eqz v4, :cond_d

    .line 221
    .line 222
    goto :goto_8

    .line 223
    :cond_d
    sget-wide v1, Lz0/A;->c:J

    .line 224
    .line 225
    :goto_8
    iget-object v4, v3, Lz0/z;->m:LK0/h;

    .line 226
    .line 227
    if-nez v4, :cond_e

    .line 228
    .line 229
    sget-object v4, LK0/h;->b:LK0/h;

    .line 230
    .line 231
    :cond_e
    move-object/from16 v21, v4

    .line 232
    .line 233
    iget-object v4, v3, Lz0/z;->n:LZ/N;

    .line 234
    .line 235
    if-nez v4, :cond_f

    .line 236
    .line 237
    sget-object v4, LZ/N;->d:LZ/N;

    .line 238
    .line 239
    :cond_f
    move-object/from16 v22, v4

    .line 240
    .line 241
    iget-object v3, v3, Lz0/z;->o:Lb0/c;

    .line 242
    .line 243
    if-nez v3, :cond_10

    .line 244
    .line 245
    sget-object v3, Lb0/f;->b:Lb0/f;

    .line 246
    .line 247
    :cond_10
    move-object/from16 v23, v3

    .line 248
    .line 249
    new-instance v3, Lz0/z;

    .line 250
    .line 251
    move-object v5, v3

    .line 252
    move-wide/from16 v14, v19

    .line 253
    .line 254
    move-object/from16 v16, v18

    .line 255
    .line 256
    move-object/from16 v18, v0

    .line 257
    .line 258
    move-wide/from16 v19, v1

    .line 259
    .line 260
    invoke-direct/range {v5 .. v23}, Lz0/z;-><init>(LK0/k;JLE0/l;LE0/j;LE0/k;LE0/r;Ljava/lang/String;JLK0/a;LK0/l;LG0/b;JLK0/h;LZ/N;Lb0/c;)V

    .line 261
    .line 262
    .line 263
    sget v0, Lz0/s;->b:I

    .line 264
    .line 265
    new-instance v0, Lz0/r;

    .line 266
    .line 267
    move-object/from16 v1, p0

    .line 268
    .line 269
    iget-object v2, v1, Lz0/G;->b:Lz0/r;

    .line 270
    .line 271
    iget v4, v2, Lz0/r;->a:I

    .line 272
    .line 273
    const/high16 v5, -0x80000000

    .line 274
    .line 275
    invoke-static {v4, v5}, LK0/g;->a(II)Z

    .line 276
    .line 277
    .line 278
    move-result v4

    .line 279
    const/4 v6, 0x5

    .line 280
    if-eqz v4, :cond_11

    .line 281
    .line 282
    move v7, v6

    .line 283
    goto :goto_9

    .line 284
    :cond_11
    iget v4, v2, Lz0/r;->a:I

    .line 285
    .line 286
    move v7, v4

    .line 287
    :goto_9
    iget v4, v2, Lz0/r;->b:I

    .line 288
    .line 289
    const/4 v8, 0x3

    .line 290
    invoke-static {v4, v8}, LK0/i;->a(II)Z

    .line 291
    .line 292
    .line 293
    move-result v8

    .line 294
    if-eqz v8, :cond_14

    .line 295
    .line 296
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    .line 297
    .line 298
    .line 299
    move-result v4

    .line 300
    if-eqz v4, :cond_13

    .line 301
    .line 302
    const/4 v8, 0x1

    .line 303
    if-ne v4, v8, :cond_12

    .line 304
    .line 305
    move/from16 v25, v8

    .line 306
    .line 307
    move v8, v6

    .line 308
    move/from16 v6, v25

    .line 309
    .line 310
    goto :goto_b

    .line 311
    :cond_12
    new-instance v0, LM1/o;

    .line 312
    .line 313
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 314
    .line 315
    .line 316
    throw v0

    .line 317
    :cond_13
    const/4 v4, 0x4

    .line 318
    move v8, v4

    .line 319
    const/4 v6, 0x1

    .line 320
    goto :goto_b

    .line 321
    :cond_14
    invoke-static {v4, v5}, LK0/i;->a(II)Z

    .line 322
    .line 323
    .line 324
    move-result v6

    .line 325
    if-eqz v6, :cond_17

    .line 326
    .line 327
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    .line 328
    .line 329
    .line 330
    move-result v4

    .line 331
    if-eqz v4, :cond_16

    .line 332
    .line 333
    const/4 v6, 0x1

    .line 334
    if-ne v4, v6, :cond_15

    .line 335
    .line 336
    const/4 v4, 0x2

    .line 337
    :goto_a
    move v8, v4

    .line 338
    goto :goto_b

    .line 339
    :cond_15
    new-instance v0, LM1/o;

    .line 340
    .line 341
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 342
    .line 343
    .line 344
    throw v0

    .line 345
    :cond_16
    const/4 v6, 0x1

    .line 346
    move v8, v6

    .line 347
    goto :goto_b

    .line 348
    :cond_17
    const/4 v6, 0x1

    .line 349
    goto :goto_a

    .line 350
    :goto_b
    iget-wide v9, v2, Lz0/r;->c:J

    .line 351
    .line 352
    invoke-static {v9, v10}, LF1/a;->Q(J)Z

    .line 353
    .line 354
    .line 355
    move-result v4

    .line 356
    if-eqz v4, :cond_18

    .line 357
    .line 358
    sget-wide v9, Lz0/s;->a:J

    .line 359
    .line 360
    :cond_18
    iget-object v4, v2, Lz0/r;->d:LK0/m;

    .line 361
    .line 362
    if-nez v4, :cond_19

    .line 363
    .line 364
    sget-object v4, LK0/m;->c:LK0/m;

    .line 365
    .line 366
    :cond_19
    move-object v11, v4

    .line 367
    iget v4, v2, Lz0/r;->g:I

    .line 368
    .line 369
    if-nez v4, :cond_1a

    .line 370
    .line 371
    sget v4, LF1/a;->i:I

    .line 372
    .line 373
    :cond_1a
    move v12, v4

    .line 374
    iget v4, v2, Lz0/r;->h:I

    .line 375
    .line 376
    invoke-static {v4, v5}, LF1/a;->F(II)Z

    .line 377
    .line 378
    .line 379
    move-result v5

    .line 380
    if-eqz v5, :cond_1b

    .line 381
    .line 382
    move v13, v6

    .line 383
    goto :goto_c

    .line 384
    :cond_1b
    move v13, v4

    .line 385
    :goto_c
    iget-object v4, v2, Lz0/r;->i:LK0/n;

    .line 386
    .line 387
    if-nez v4, :cond_1c

    .line 388
    .line 389
    sget-object v4, LK0/n;->c:LK0/n;

    .line 390
    .line 391
    :cond_1c
    move-object v14, v4

    .line 392
    iget-object v15, v2, Lz0/r;->e:Lz0/t;

    .line 393
    .line 394
    iget-object v2, v2, Lz0/r;->f:LK0/e;

    .line 395
    .line 396
    move-object v4, v0

    .line 397
    move v5, v7

    .line 398
    move v6, v8

    .line 399
    move-wide v7, v9

    .line 400
    move-object v9, v11

    .line 401
    move-object v10, v15

    .line 402
    move-object v11, v2

    .line 403
    invoke-direct/range {v4 .. v14}, Lz0/r;-><init>(IIJLK0/m;Lz0/t;LK0/e;IILK0/n;)V

    .line 404
    .line 405
    .line 406
    iget-object v1, v1, Lz0/G;->c:Lz0/u;

    .line 407
    .line 408
    move-object/from16 v2, v24

    .line 409
    .line 410
    invoke-direct {v2, v3, v0, v1}, Lz0/G;-><init>(Lz0/z;Lz0/r;Lz0/u;)V

    .line 411
    .line 412
    .line 413
    return-object v2
.end method

.method public static final F(Lp/m0;FLx1/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p2, Lp/S;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lp/S;

    .line 7
    .line 8
    iget v1, v0, Lp/S;->i:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lp/S;->i:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lp/S;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lx1/c;-><init>(Lv1/d;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lp/S;->h:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lw1/a;->d:Lw1/a;

    .line 28
    .line 29
    iget v2, v0, Lp/S;->i:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lp/S;->g:LD1/q;

    .line 37
    .line 38
    invoke-static {p2}, LY/d;->o0(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p2}, LY/d;->o0(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    new-instance p2, LD1/q;

    .line 54
    .line 55
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 56
    .line 57
    .line 58
    new-instance v2, Lp/T;

    .line 59
    .line 60
    const/4 v4, 0x0

    .line 61
    invoke-direct {v2, p2, p1, v4}, Lp/T;-><init>(LD1/q;FLv1/d;)V

    .line 62
    .line 63
    .line 64
    iput-object p2, v0, Lp/S;->g:LD1/q;

    .line 65
    .line 66
    iput v3, v0, Lp/S;->i:I

    .line 67
    .line 68
    sget-object p1, Ln/V;->d:Ln/V;

    .line 69
    .line 70
    invoke-interface {p0, p1, v2, v0}, Lp/m0;->b(Ln/V;Lkotlin/jvm/functions/Function2;Lx1/c;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-ne p0, v1, :cond_3

    .line 75
    .line 76
    return-object v1

    .line 77
    :cond_3
    move-object p0, p2

    .line 78
    :goto_1
    iget p0, p0, LD1/q;->d:F

    .line 79
    .line 80
    new-instance p1, Ljava/lang/Float;

    .line 81
    .line 82
    invoke-direct {p1, p0}, Ljava/lang/Float;-><init>(F)V

    .line 83
    .line 84
    .line 85
    return-object p1
.end method

.method public static G(Landroid/view/Window;Z)V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x23

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {p0, p1}, LU0/a;->f(Landroid/view/Window;Z)V

    .line 8
    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    const/16 v1, 0x1e

    .line 12
    .line 13
    if-lt v0, v1, :cond_1

    .line 14
    .line 15
    invoke-static {p0, p1}, LU0/a;->e(Landroid/view/Window;Z)V

    .line 16
    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getSystemUiVisibility()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz p1, :cond_2

    .line 28
    .line 29
    and-int/lit16 p1, v0, -0x701

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    or-int/lit16 p1, v0, 0x700

    .line 33
    .line 34
    :goto_0
    invoke-virtual {p0, p1}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 35
    .line 36
    .line 37
    :goto_1
    return-void
.end method

.method public static final H(Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public static final I(Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public static final J(Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public static final K(Ljava/util/List;LZ/I;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LZ/i;

    .line 6
    .line 7
    iget-object v2, v1, LZ/i;->a:Landroid/graphics/Path;

    .line 8
    .line 9
    invoke-virtual {v2}, Landroid/graphics/Path;->getFillType()Landroid/graphics/Path$FillType;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    sget-object v3, Landroid/graphics/Path$FillType;->EVEN_ODD:Landroid/graphics/Path$FillType;

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    if-ne v2, v3, :cond_0

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v2, v4

    .line 21
    :goto_0
    iget-object v3, v1, LZ/i;->a:Landroid/graphics/Path;

    .line 22
    .line 23
    invoke-virtual {v3}, Landroid/graphics/Path;->rewind()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v2}, LZ/i;->c(I)V

    .line 27
    .line 28
    .line 29
    invoke-interface/range {p0 .. p0}, Ljava/util/List;->isEmpty()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    sget-object v2, Lf0/h;->b:Lf0/h;

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Lf0/t;

    .line 43
    .line 44
    :goto_1
    invoke-interface/range {p0 .. p0}, Ljava/util/List;->size()I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    const/4 v5, 0x0

    .line 49
    move v6, v5

    .line 50
    move v7, v6

    .line 51
    move v8, v7

    .line 52
    move v9, v8

    .line 53
    move v10, v9

    .line 54
    move v11, v10

    .line 55
    :goto_2
    if-ge v4, v3, :cond_10

    .line 56
    .line 57
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v12

    .line 61
    check-cast v12, Lf0/t;

    .line 62
    .line 63
    instance-of v13, v12, Lf0/h;

    .line 64
    .line 65
    iget-object v14, v1, LZ/i;->a:Landroid/graphics/Path;

    .line 66
    .line 67
    if-eqz v13, :cond_2

    .line 68
    .line 69
    invoke-virtual {v14}, Landroid/graphics/Path;->close()V

    .line 70
    .line 71
    .line 72
    move v8, v6

    .line 73
    move v10, v8

    .line 74
    move v9, v7

    .line 75
    move v11, v9

    .line 76
    goto/16 :goto_8

    .line 77
    .line 78
    :cond_2
    instance-of v13, v12, Lf0/l;

    .line 79
    .line 80
    if-eqz v13, :cond_3

    .line 81
    .line 82
    move-object v2, v12

    .line 83
    check-cast v2, Lf0/l;

    .line 84
    .line 85
    iget v6, v2, Lf0/l;->b:F

    .line 86
    .line 87
    iget v7, v2, Lf0/l;->c:F

    .line 88
    .line 89
    invoke-virtual {v14, v6, v7}, Landroid/graphics/Path;->moveTo(FF)V

    .line 90
    .line 91
    .line 92
    move v8, v6

    .line 93
    move v9, v7

    .line 94
    goto/16 :goto_8

    .line 95
    .line 96
    :cond_3
    instance-of v13, v12, Lf0/p;

    .line 97
    .line 98
    if-eqz v13, :cond_4

    .line 99
    .line 100
    move-object v2, v12

    .line 101
    check-cast v2, Lf0/p;

    .line 102
    .line 103
    iget v13, v2, Lf0/p;->b:F

    .line 104
    .line 105
    iget v15, v2, Lf0/p;->c:F

    .line 106
    .line 107
    invoke-virtual {v14, v13, v15}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 108
    .line 109
    .line 110
    iget v2, v2, Lf0/p;->b:F

    .line 111
    .line 112
    add-float/2addr v8, v2

    .line 113
    add-float/2addr v9, v15

    .line 114
    goto/16 :goto_8

    .line 115
    .line 116
    :cond_4
    instance-of v13, v12, Lf0/k;

    .line 117
    .line 118
    if-eqz v13, :cond_5

    .line 119
    .line 120
    move-object v2, v12

    .line 121
    check-cast v2, Lf0/k;

    .line 122
    .line 123
    iget v8, v2, Lf0/k;->b:F

    .line 124
    .line 125
    iget v9, v2, Lf0/k;->c:F

    .line 126
    .line 127
    invoke-virtual {v14, v8, v9}, Landroid/graphics/Path;->lineTo(FF)V

    .line 128
    .line 129
    .line 130
    iget v2, v2, Lf0/k;->b:F

    .line 131
    .line 132
    :goto_3
    move v8, v2

    .line 133
    goto/16 :goto_8

    .line 134
    .line 135
    :cond_5
    instance-of v13, v12, Lf0/o;

    .line 136
    .line 137
    if-eqz v13, :cond_6

    .line 138
    .line 139
    move-object v2, v12

    .line 140
    check-cast v2, Lf0/o;

    .line 141
    .line 142
    iget v13, v2, Lf0/o;->b:F

    .line 143
    .line 144
    invoke-virtual {v14, v13, v5}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 145
    .line 146
    .line 147
    iget v2, v2, Lf0/o;->b:F

    .line 148
    .line 149
    add-float/2addr v8, v2

    .line 150
    goto/16 :goto_8

    .line 151
    .line 152
    :cond_6
    instance-of v13, v12, Lf0/j;

    .line 153
    .line 154
    if-eqz v13, :cond_7

    .line 155
    .line 156
    move-object v2, v12

    .line 157
    check-cast v2, Lf0/j;

    .line 158
    .line 159
    iget v8, v2, Lf0/j;->b:F

    .line 160
    .line 161
    invoke-virtual {v14, v8, v9}, Landroid/graphics/Path;->lineTo(FF)V

    .line 162
    .line 163
    .line 164
    iget v2, v2, Lf0/j;->b:F

    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_7
    instance-of v13, v12, Lf0/r;

    .line 168
    .line 169
    if-eqz v13, :cond_8

    .line 170
    .line 171
    move-object v2, v12

    .line 172
    check-cast v2, Lf0/r;

    .line 173
    .line 174
    iget v13, v2, Lf0/r;->b:F

    .line 175
    .line 176
    invoke-virtual {v14, v5, v13}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 177
    .line 178
    .line 179
    iget v2, v2, Lf0/r;->b:F

    .line 180
    .line 181
    add-float/2addr v9, v2

    .line 182
    goto/16 :goto_8

    .line 183
    .line 184
    :cond_8
    instance-of v13, v12, Lf0/s;

    .line 185
    .line 186
    if-eqz v13, :cond_9

    .line 187
    .line 188
    move-object v2, v12

    .line 189
    check-cast v2, Lf0/s;

    .line 190
    .line 191
    iget v9, v2, Lf0/s;->b:F

    .line 192
    .line 193
    invoke-virtual {v14, v8, v9}, Landroid/graphics/Path;->lineTo(FF)V

    .line 194
    .line 195
    .line 196
    iget v2, v2, Lf0/s;->b:F

    .line 197
    .line 198
    move v9, v2

    .line 199
    goto/16 :goto_8

    .line 200
    .line 201
    :cond_9
    instance-of v13, v12, Lf0/n;

    .line 202
    .line 203
    if-eqz v13, :cond_a

    .line 204
    .line 205
    move-object v2, v12

    .line 206
    check-cast v2, Lf0/n;

    .line 207
    .line 208
    iget v15, v2, Lf0/n;->b:F

    .line 209
    .line 210
    iget v10, v2, Lf0/n;->c:F

    .line 211
    .line 212
    iget v11, v2, Lf0/n;->d:F

    .line 213
    .line 214
    iget v13, v2, Lf0/n;->e:F

    .line 215
    .line 216
    iget v5, v2, Lf0/n;->f:F

    .line 217
    .line 218
    iget v0, v2, Lf0/n;->g:F

    .line 219
    .line 220
    move/from16 v16, v10

    .line 221
    .line 222
    move/from16 v17, v11

    .line 223
    .line 224
    move/from16 v18, v13

    .line 225
    .line 226
    move/from16 v19, v5

    .line 227
    .line 228
    move/from16 v20, v0

    .line 229
    .line 230
    invoke-virtual/range {v14 .. v20}, Landroid/graphics/Path;->rCubicTo(FFFFFF)V

    .line 231
    .line 232
    .line 233
    iget v0, v2, Lf0/n;->d:F

    .line 234
    .line 235
    add-float/2addr v0, v8

    .line 236
    iget v5, v2, Lf0/n;->e:F

    .line 237
    .line 238
    add-float/2addr v5, v9

    .line 239
    iget v10, v2, Lf0/n;->f:F

    .line 240
    .line 241
    add-float/2addr v8, v10

    .line 242
    iget v2, v2, Lf0/n;->g:F

    .line 243
    .line 244
    add-float/2addr v9, v2

    .line 245
    move v10, v0

    .line 246
    :goto_4
    move v11, v5

    .line 247
    goto/16 :goto_8

    .line 248
    .line 249
    :cond_a
    instance-of v0, v12, Lf0/i;

    .line 250
    .line 251
    if-eqz v0, :cond_b

    .line 252
    .line 253
    move-object v0, v12

    .line 254
    check-cast v0, Lf0/i;

    .line 255
    .line 256
    iget v15, v0, Lf0/i;->b:F

    .line 257
    .line 258
    iget v2, v0, Lf0/i;->c:F

    .line 259
    .line 260
    iget v5, v0, Lf0/i;->d:F

    .line 261
    .line 262
    iget v8, v0, Lf0/i;->e:F

    .line 263
    .line 264
    iget v9, v0, Lf0/i;->f:F

    .line 265
    .line 266
    iget v10, v0, Lf0/i;->g:F

    .line 267
    .line 268
    move/from16 v16, v2

    .line 269
    .line 270
    move/from16 v17, v5

    .line 271
    .line 272
    move/from16 v18, v8

    .line 273
    .line 274
    move/from16 v19, v9

    .line 275
    .line 276
    move/from16 v20, v10

    .line 277
    .line 278
    invoke-virtual/range {v14 .. v20}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 279
    .line 280
    .line 281
    iget v2, v0, Lf0/i;->d:F

    .line 282
    .line 283
    iget v5, v0, Lf0/i;->e:F

    .line 284
    .line 285
    iget v8, v0, Lf0/i;->f:F

    .line 286
    .line 287
    iget v0, v0, Lf0/i;->g:F

    .line 288
    .line 289
    :goto_5
    move v9, v0

    .line 290
    :goto_6
    move v10, v2

    .line 291
    goto :goto_4

    .line 292
    :cond_b
    instance-of v0, v12, Lf0/q;

    .line 293
    .line 294
    if-eqz v0, :cond_d

    .line 295
    .line 296
    iget-boolean v0, v2, Lf0/t;->a:Z

    .line 297
    .line 298
    if-eqz v0, :cond_c

    .line 299
    .line 300
    sub-float v0, v8, v10

    .line 301
    .line 302
    sub-float v2, v9, v11

    .line 303
    .line 304
    move v15, v0

    .line 305
    move/from16 v16, v2

    .line 306
    .line 307
    goto :goto_7

    .line 308
    :cond_c
    const/4 v15, 0x0

    .line 309
    const/16 v16, 0x0

    .line 310
    .line 311
    :goto_7
    move-object v0, v12

    .line 312
    check-cast v0, Lf0/q;

    .line 313
    .line 314
    iget v2, v0, Lf0/q;->b:F

    .line 315
    .line 316
    iget v5, v0, Lf0/q;->c:F

    .line 317
    .line 318
    iget v10, v0, Lf0/q;->d:F

    .line 319
    .line 320
    iget v11, v0, Lf0/q;->e:F

    .line 321
    .line 322
    move/from16 v17, v2

    .line 323
    .line 324
    move/from16 v18, v5

    .line 325
    .line 326
    move/from16 v19, v10

    .line 327
    .line 328
    move/from16 v20, v11

    .line 329
    .line 330
    invoke-virtual/range {v14 .. v20}, Landroid/graphics/Path;->rCubicTo(FFFFFF)V

    .line 331
    .line 332
    .line 333
    iget v2, v0, Lf0/q;->b:F

    .line 334
    .line 335
    add-float/2addr v2, v8

    .line 336
    iget v5, v0, Lf0/q;->c:F

    .line 337
    .line 338
    add-float/2addr v5, v9

    .line 339
    iget v10, v0, Lf0/q;->d:F

    .line 340
    .line 341
    add-float/2addr v8, v10

    .line 342
    iget v0, v0, Lf0/q;->e:F

    .line 343
    .line 344
    add-float/2addr v9, v0

    .line 345
    goto :goto_6

    .line 346
    :cond_d
    instance-of v0, v12, Lf0/m;

    .line 347
    .line 348
    if-eqz v0, :cond_f

    .line 349
    .line 350
    iget-boolean v0, v2, Lf0/t;->a:Z

    .line 351
    .line 352
    if-eqz v0, :cond_e

    .line 353
    .line 354
    const/4 v0, 0x2

    .line 355
    int-to-float v0, v0

    .line 356
    mul-float/2addr v8, v0

    .line 357
    sub-float/2addr v8, v10

    .line 358
    mul-float/2addr v0, v9

    .line 359
    sub-float v9, v0, v11

    .line 360
    .line 361
    :cond_e
    move v15, v8

    .line 362
    move/from16 v16, v9

    .line 363
    .line 364
    move-object v0, v12

    .line 365
    check-cast v0, Lf0/m;

    .line 366
    .line 367
    iget v2, v0, Lf0/m;->b:F

    .line 368
    .line 369
    iget v5, v0, Lf0/m;->c:F

    .line 370
    .line 371
    iget v8, v0, Lf0/m;->d:F

    .line 372
    .line 373
    iget v9, v0, Lf0/m;->e:F

    .line 374
    .line 375
    move/from16 v17, v2

    .line 376
    .line 377
    move/from16 v18, v5

    .line 378
    .line 379
    move/from16 v19, v8

    .line 380
    .line 381
    move/from16 v20, v9

    .line 382
    .line 383
    invoke-virtual/range {v14 .. v20}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 384
    .line 385
    .line 386
    iget v2, v0, Lf0/m;->b:F

    .line 387
    .line 388
    iget v5, v0, Lf0/m;->c:F

    .line 389
    .line 390
    iget v8, v0, Lf0/m;->d:F

    .line 391
    .line 392
    iget v0, v0, Lf0/m;->e:F

    .line 393
    .line 394
    goto :goto_5

    .line 395
    :cond_f
    :goto_8
    add-int/lit8 v4, v4, 0x1

    .line 396
    .line 397
    move-object/from16 v0, p0

    .line 398
    .line 399
    move-object v2, v12

    .line 400
    const/4 v5, 0x0

    .line 401
    goto/16 :goto_2

    .line 402
    .line 403
    :cond_10
    return-void
.end method

.method public static final a(LS/q;Ls/u;Lr/H;ZLr/h;LS/c;Lp/m;ZLkotlin/jvm/functions/Function1;LG/p;I)V
    .locals 24

    .line 1
    move-object/from16 v15, p9

    .line 2
    .line 3
    move/from16 v14, p10

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    const v1, -0x2c266969

    .line 7
    .line 8
    .line 9
    invoke-virtual {v15, v1}, LG/p;->W(I)LG/p;

    .line 10
    .line 11
    .line 12
    and-int/lit8 v1, v14, 0x6

    .line 13
    .line 14
    move-object/from16 v13, p0

    .line 15
    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v15, v13}, LG/p;->f(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    const/4 v1, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v1, 0x2

    .line 27
    :goto_0
    or-int/2addr v1, v14

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v1, v14

    .line 30
    :goto_1
    and-int/lit8 v2, v14, 0x30

    .line 31
    .line 32
    move-object/from16 v12, p1

    .line 33
    .line 34
    if-nez v2, :cond_3

    .line 35
    .line 36
    invoke-virtual {v15, v12}, LG/p;->f(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    const/16 v2, 0x20

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v2, 0x10

    .line 46
    .line 47
    :goto_2
    or-int/2addr v1, v2

    .line 48
    :cond_3
    and-int/lit16 v2, v14, 0x180

    .line 49
    .line 50
    move-object/from16 v11, p2

    .line 51
    .line 52
    if-nez v2, :cond_5

    .line 53
    .line 54
    invoke-virtual {v15, v11}, LG/p;->f(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_4

    .line 59
    .line 60
    const/16 v2, 0x100

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_4
    const/16 v2, 0x80

    .line 64
    .line 65
    :goto_3
    or-int/2addr v1, v2

    .line 66
    :cond_5
    or-int/lit16 v1, v1, 0xc00

    .line 67
    .line 68
    and-int/lit16 v2, v14, 0x6000

    .line 69
    .line 70
    move-object/from16 v10, p4

    .line 71
    .line 72
    if-nez v2, :cond_7

    .line 73
    .line 74
    invoke-virtual {v15, v10}, LG/p;->f(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_6

    .line 79
    .line 80
    const/16 v2, 0x4000

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_6
    const/16 v2, 0x2000

    .line 84
    .line 85
    :goto_4
    or-int/2addr v1, v2

    .line 86
    :cond_7
    const/high16 v2, 0x30000

    .line 87
    .line 88
    or-int/2addr v2, v1

    .line 89
    const/high16 v3, 0x180000

    .line 90
    .line 91
    and-int/2addr v3, v14

    .line 92
    if-nez v3, :cond_8

    .line 93
    .line 94
    const/high16 v2, 0xb0000

    .line 95
    .line 96
    or-int/2addr v2, v1

    .line 97
    :cond_8
    const/high16 v1, 0xc00000

    .line 98
    .line 99
    or-int/2addr v1, v2

    .line 100
    const/high16 v2, 0x6000000

    .line 101
    .line 102
    and-int/2addr v2, v14

    .line 103
    move-object/from16 v9, p8

    .line 104
    .line 105
    if-nez v2, :cond_a

    .line 106
    .line 107
    invoke-virtual {v15, v9}, LG/p;->h(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    if-eqz v2, :cond_9

    .line 112
    .line 113
    const/high16 v2, 0x4000000

    .line 114
    .line 115
    goto :goto_5

    .line 116
    :cond_9
    const/high16 v2, 0x2000000

    .line 117
    .line 118
    :goto_5
    or-int/2addr v1, v2

    .line 119
    :cond_a
    const v2, 0x2492493

    .line 120
    .line 121
    .line 122
    and-int/2addr v2, v1

    .line 123
    const v3, 0x2492492

    .line 124
    .line 125
    .line 126
    if-ne v2, v3, :cond_c

    .line 127
    .line 128
    invoke-virtual/range {p9 .. p9}, LG/p;->B()Z

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    if-nez v2, :cond_b

    .line 133
    .line 134
    goto :goto_6

    .line 135
    :cond_b
    invoke-virtual/range {p9 .. p9}, LG/p;->P()V

    .line 136
    .line 137
    .line 138
    move/from16 v4, p3

    .line 139
    .line 140
    move-object/from16 v6, p5

    .line 141
    .line 142
    move-object/from16 v7, p6

    .line 143
    .line 144
    move/from16 v8, p7

    .line 145
    .line 146
    goto/16 :goto_9

    .line 147
    .line 148
    :cond_c
    :goto_6
    invoke-virtual/range {p9 .. p9}, LG/p;->R()V

    .line 149
    .line 150
    .line 151
    and-int/lit8 v2, v14, 0x1

    .line 152
    .line 153
    const v3, -0x380001

    .line 154
    .line 155
    .line 156
    if-eqz v2, :cond_e

    .line 157
    .line 158
    invoke-virtual/range {p9 .. p9}, LG/p;->z()Z

    .line 159
    .line 160
    .line 161
    move-result v2

    .line 162
    if-eqz v2, :cond_d

    .line 163
    .line 164
    goto :goto_7

    .line 165
    :cond_d
    invoke-virtual/range {p9 .. p9}, LG/p;->P()V

    .line 166
    .line 167
    .line 168
    and-int v0, v1, v3

    .line 169
    .line 170
    move/from16 v16, p3

    .line 171
    .line 172
    move-object/from16 v17, p5

    .line 173
    .line 174
    move-object/from16 v18, p6

    .line 175
    .line 176
    move/from16 v19, p7

    .line 177
    .line 178
    goto :goto_8

    .line 179
    :cond_e
    :goto_7
    sget-object v2, LS/b;->p:LS/g;

    .line 180
    .line 181
    sget v4, Ll/K;->a:F

    .line 182
    .line 183
    sget-object v4, Lr0/m0;->f:LG/T0;

    .line 184
    .line 185
    invoke-virtual {v15, v4}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v4

    .line 189
    check-cast v4, LL0/b;

    .line 190
    .line 191
    invoke-interface {v4}, LL0/b;->b()F

    .line 192
    .line 193
    .line 194
    move-result v5

    .line 195
    invoke-virtual {v15, v5}, LG/p;->c(F)Z

    .line 196
    .line 197
    .line 198
    move-result v5

    .line 199
    invoke-virtual/range {p9 .. p9}, LG/p;->K()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v6

    .line 203
    sget-object v7, LG/l;->a:LG/W;

    .line 204
    .line 205
    if-nez v5, :cond_f

    .line 206
    .line 207
    if-ne v6, v7, :cond_10

    .line 208
    .line 209
    :cond_f
    new-instance v5, LA/Z;

    .line 210
    .line 211
    invoke-direct {v5, v4}, LA/Z;-><init>(LL0/b;)V

    .line 212
    .line 213
    .line 214
    new-instance v6, Lm/u;

    .line 215
    .line 216
    invoke-direct {v6, v5}, Lm/u;-><init>(LA/Z;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v15, v6}, LG/p;->e0(Ljava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    :cond_10
    check-cast v6, Lm/u;

    .line 223
    .line 224
    invoke-virtual {v15, v6}, LG/p;->f(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v4

    .line 228
    invoke-virtual/range {p9 .. p9}, LG/p;->K()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v5

    .line 232
    if-nez v4, :cond_11

    .line 233
    .line 234
    if-ne v5, v7, :cond_12

    .line 235
    .line 236
    :cond_11
    new-instance v5, Lp/m;

    .line 237
    .line 238
    invoke-direct {v5, v6}, Lp/m;-><init>(Lm/u;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v15, v5}, LG/p;->e0(Ljava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    :cond_12
    move-object v4, v5

    .line 245
    check-cast v4, Lp/m;

    .line 246
    .line 247
    and-int/2addr v1, v3

    .line 248
    const/4 v3, 0x0

    .line 249
    move/from16 v19, v0

    .line 250
    .line 251
    move v0, v1

    .line 252
    move-object/from16 v17, v2

    .line 253
    .line 254
    move/from16 v16, v3

    .line 255
    .line 256
    move-object/from16 v18, v4

    .line 257
    .line 258
    :goto_8
    invoke-virtual/range {p9 .. p9}, LG/p;->q()V

    .line 259
    .line 260
    .line 261
    and-int/lit8 v1, v0, 0xe

    .line 262
    .line 263
    or-int/lit16 v1, v1, 0x6000

    .line 264
    .line 265
    and-int/lit8 v2, v0, 0x70

    .line 266
    .line 267
    or-int/2addr v1, v2

    .line 268
    and-int/lit16 v2, v0, 0x380

    .line 269
    .line 270
    or-int/2addr v1, v2

    .line 271
    and-int/lit16 v2, v0, 0x1c00

    .line 272
    .line 273
    or-int/2addr v1, v2

    .line 274
    shr-int/lit8 v2, v0, 0x3

    .line 275
    .line 276
    const/high16 v3, 0x380000

    .line 277
    .line 278
    and-int/2addr v2, v3

    .line 279
    or-int/2addr v1, v2

    .line 280
    shl-int/lit8 v2, v0, 0x9

    .line 281
    .line 282
    const/high16 v3, 0xe000000

    .line 283
    .line 284
    and-int/2addr v2, v3

    .line 285
    or-int/2addr v1, v2

    .line 286
    shl-int/lit8 v2, v0, 0xf

    .line 287
    .line 288
    const/high16 v3, 0x70000000

    .line 289
    .line 290
    and-int/2addr v2, v3

    .line 291
    or-int v20, v1, v2

    .line 292
    .line 293
    shr-int/lit8 v0, v0, 0x12

    .line 294
    .line 295
    and-int/lit16 v8, v0, 0x380

    .line 296
    .line 297
    const/16 v21, 0x0

    .line 298
    .line 299
    const/16 v22, 0x0

    .line 300
    .line 301
    const/4 v6, 0x0

    .line 302
    move-object/from16 v0, p0

    .line 303
    .line 304
    move-object/from16 v1, p1

    .line 305
    .line 306
    move-object/from16 v2, p2

    .line 307
    .line 308
    move/from16 v3, v16

    .line 309
    .line 310
    move-object/from16 v4, v18

    .line 311
    .line 312
    move/from16 v5, v19

    .line 313
    .line 314
    move-object/from16 v7, v17

    .line 315
    .line 316
    move/from16 v23, v8

    .line 317
    .line 318
    move-object/from16 v8, p4

    .line 319
    .line 320
    move-object/from16 v9, v21

    .line 321
    .line 322
    move-object/from16 v10, v22

    .line 323
    .line 324
    move-object/from16 v11, p8

    .line 325
    .line 326
    move-object/from16 v12, p9

    .line 327
    .line 328
    move/from16 v13, v20

    .line 329
    .line 330
    move/from16 v14, v23

    .line 331
    .line 332
    invoke-static/range {v0 .. v14}, LY/d;->w(LS/q;Ls/u;Lr/H;ZLp/m;ZILS/c;Lr/h;LS/h;Lr/f;Lkotlin/jvm/functions/Function1;LG/p;II)V

    .line 333
    .line 334
    .line 335
    move/from16 v4, v16

    .line 336
    .line 337
    move-object/from16 v6, v17

    .line 338
    .line 339
    move-object/from16 v7, v18

    .line 340
    .line 341
    move/from16 v8, v19

    .line 342
    .line 343
    :goto_9
    invoke-virtual/range {p9 .. p9}, LG/p;->t()LG/s0;

    .line 344
    .line 345
    .line 346
    move-result-object v11

    .line 347
    if-eqz v11, :cond_13

    .line 348
    .line 349
    new-instance v12, Ls/b;

    .line 350
    .line 351
    move-object v0, v12

    .line 352
    move-object/from16 v1, p0

    .line 353
    .line 354
    move-object/from16 v2, p1

    .line 355
    .line 356
    move-object/from16 v3, p2

    .line 357
    .line 358
    move-object/from16 v5, p4

    .line 359
    .line 360
    move-object/from16 v9, p8

    .line 361
    .line 362
    move/from16 v10, p10

    .line 363
    .line 364
    invoke-direct/range {v0 .. v10}, Ls/b;-><init>(LS/q;Ls/u;Lr/H;ZLr/h;LS/c;Lp/m;ZLkotlin/jvm/functions/Function1;I)V

    .line 365
    .line 366
    .line 367
    iput-object v12, v11, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 368
    .line 369
    :cond_13
    return-void
.end method

.method public static final b(LJ1/c;LS/q;Lt/A;Lkotlin/jvm/functions/Function2;LG/p;I)V
    .locals 8

    .line 1
    const v0, 0x775696f5

    .line 2
    .line 3
    .line 4
    invoke-virtual {p4, v0}, LG/p;->W(I)LG/p;

    .line 5
    .line 6
    .line 7
    and-int/lit8 v0, p5, 0x6

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p4, p0}, LG/p;->h(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x4

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x2

    .line 20
    :goto_0
    or-int/2addr v0, p5

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move v0, p5

    .line 23
    :goto_1
    and-int/lit8 v1, p5, 0x30

    .line 24
    .line 25
    if-nez v1, :cond_3

    .line 26
    .line 27
    invoke-virtual {p4, p1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    const/16 v1, 0x20

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    const/16 v1, 0x10

    .line 37
    .line 38
    :goto_2
    or-int/2addr v0, v1

    .line 39
    :cond_3
    and-int/lit16 v1, p5, 0x180

    .line 40
    .line 41
    if-nez v1, :cond_5

    .line 42
    .line 43
    invoke-virtual {p4, p2}, LG/p;->f(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_4

    .line 48
    .line 49
    const/16 v1, 0x100

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_4
    const/16 v1, 0x80

    .line 53
    .line 54
    :goto_3
    or-int/2addr v0, v1

    .line 55
    :cond_5
    and-int/lit16 v1, p5, 0xc00

    .line 56
    .line 57
    if-nez v1, :cond_7

    .line 58
    .line 59
    invoke-virtual {p4, p3}, LG/p;->h(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_6

    .line 64
    .line 65
    const/16 v1, 0x800

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_6
    const/16 v1, 0x400

    .line 69
    .line 70
    :goto_4
    or-int/2addr v0, v1

    .line 71
    :cond_7
    and-int/lit16 v0, v0, 0x493

    .line 72
    .line 73
    const/16 v1, 0x492

    .line 74
    .line 75
    if-ne v0, v1, :cond_9

    .line 76
    .line 77
    invoke-virtual {p4}, LG/p;->B()Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-nez v0, :cond_8

    .line 82
    .line 83
    goto :goto_5

    .line 84
    :cond_8
    invoke-virtual {p4}, LG/p;->P()V

    .line 85
    .line 86
    .line 87
    goto :goto_6

    .line 88
    :cond_9
    :goto_5
    invoke-static {p0, p4}, LG/d;->M(Ljava/lang/Object;LG/p;)LG/c0;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    new-instance v1, Landroidx/compose/foundation/lazy/layout/b;

    .line 93
    .line 94
    invoke-direct {v1, p2, p1, p3, v0}, Landroidx/compose/foundation/lazy/layout/b;-><init>(Lt/A;LS/q;Lkotlin/jvm/functions/Function2;LG/c0;)V

    .line 95
    .line 96
    .line 97
    const v0, -0x58c04be3

    .line 98
    .line 99
    .line 100
    invoke-static {v0, v1, p4}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    const/4 v1, 0x6

    .line 105
    invoke-static {v0, p4, v1}, LY/f;->c(LO/o;LG/p;I)V

    .line 106
    .line 107
    .line 108
    :goto_6
    invoke-virtual {p4}, LG/p;->t()LG/s0;

    .line 109
    .line 110
    .line 111
    move-result-object p4

    .line 112
    if-eqz p4, :cond_a

    .line 113
    .line 114
    new-instance v7, LD/m;

    .line 115
    .line 116
    const/4 v6, 0x3

    .line 117
    move-object v0, v7

    .line 118
    move-object v1, p0

    .line 119
    move-object v2, p1

    .line 120
    move-object v3, p2

    .line 121
    move-object v4, p3

    .line 122
    move v5, p5

    .line 123
    invoke-direct/range {v0 .. v6}, LD/m;-><init>(Lkotlin/jvm/functions/Function0;LS/q;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;II)V

    .line 124
    .line 125
    .line 126
    iput-object v7, p4, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 127
    .line 128
    :cond_a
    return-void
.end method

.method public static final c(Lq0/D;Z)Lx0/m;
    .locals 8

    .line 1
    iget-object v0, p0, Lq0/D;->y:LG/t;

    .line 2
    .line 3
    iget-object v0, v0, LG/t;->f:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LS/p;

    .line 6
    .line 7
    iget v1, v0, LS/p;->g:I

    .line 8
    .line 9
    and-int/lit8 v1, v1, 0x8

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_8

    .line 13
    .line 14
    :goto_0
    if-eqz v0, :cond_8

    .line 15
    .line 16
    iget v1, v0, LS/p;->f:I

    .line 17
    .line 18
    and-int/lit8 v1, v1, 0x8

    .line 19
    .line 20
    if-eqz v1, :cond_7

    .line 21
    .line 22
    move-object v1, v0

    .line 23
    move-object v3, v2

    .line 24
    :goto_1
    if-eqz v1, :cond_7

    .line 25
    .line 26
    instance-of v4, v1, Lq0/m0;

    .line 27
    .line 28
    if-eqz v4, :cond_0

    .line 29
    .line 30
    move-object v2, v1

    .line 31
    goto :goto_4

    .line 32
    :cond_0
    iget v4, v1, LS/p;->f:I

    .line 33
    .line 34
    and-int/lit8 v4, v4, 0x8

    .line 35
    .line 36
    if-eqz v4, :cond_6

    .line 37
    .line 38
    instance-of v4, v1, Lq0/m;

    .line 39
    .line 40
    if-eqz v4, :cond_6

    .line 41
    .line 42
    move-object v4, v1

    .line 43
    check-cast v4, Lq0/m;

    .line 44
    .line 45
    iget-object v4, v4, Lq0/m;->r:LS/p;

    .line 46
    .line 47
    const/4 v5, 0x0

    .line 48
    :goto_2
    const/4 v6, 0x1

    .line 49
    if-eqz v4, :cond_5

    .line 50
    .line 51
    iget v7, v4, LS/p;->f:I

    .line 52
    .line 53
    and-int/lit8 v7, v7, 0x8

    .line 54
    .line 55
    if-eqz v7, :cond_4

    .line 56
    .line 57
    add-int/lit8 v5, v5, 0x1

    .line 58
    .line 59
    if-ne v5, v6, :cond_1

    .line 60
    .line 61
    move-object v1, v4

    .line 62
    goto :goto_3

    .line 63
    :cond_1
    if-nez v3, :cond_2

    .line 64
    .line 65
    new-instance v3, LI/d;

    .line 66
    .line 67
    const/16 v6, 0x10

    .line 68
    .line 69
    new-array v6, v6, [LS/p;

    .line 70
    .line 71
    invoke-direct {v3, v6}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    if-eqz v1, :cond_3

    .line 75
    .line 76
    invoke-virtual {v3, v1}, LI/d;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    move-object v1, v2

    .line 80
    :cond_3
    invoke-virtual {v3, v4}, LI/d;->b(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    :cond_4
    :goto_3
    iget-object v4, v4, LS/p;->i:LS/p;

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_5
    if-ne v5, v6, :cond_6

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_6
    invoke-static {v3}, Lq0/f;->f(LI/d;)LS/p;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    goto :goto_1

    .line 94
    :cond_7
    iget v1, v0, LS/p;->g:I

    .line 95
    .line 96
    and-int/lit8 v1, v1, 0x8

    .line 97
    .line 98
    if-eqz v1, :cond_8

    .line 99
    .line 100
    iget-object v0, v0, LS/p;->i:LS/p;

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_8
    :goto_4
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    check-cast v2, Lq0/m0;

    .line 107
    .line 108
    check-cast v2, LS/p;

    .line 109
    .line 110
    iget-object v0, v2, LS/p;->d:LS/p;

    .line 111
    .line 112
    invoke-virtual {p0}, Lq0/D;->o()Lx0/i;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-static {v1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    new-instance v2, Lx0/m;

    .line 120
    .line 121
    invoke-direct {v2, v0, p1, p0, v1}, Lx0/m;-><init>(LS/p;ZLq0/D;Lx0/i;)V

    .line 122
    .line 123
    .line 124
    return-object v2
.end method

.method public static final d([Ljava/lang/Object;IILjava/util/List;)Z
    .locals 4

    .line 1
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eq p2, v0, :cond_0

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    move v0, v1

    .line 10
    :goto_0
    if-ge v0, p2, :cond_2

    .line 11
    .line 12
    add-int v2, p1, v0

    .line 13
    .line 14
    aget-object v2, p0, v2

    .line 15
    .line 16
    invoke-interface {p3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-static {v2, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    const/4 v1, 0x1

    .line 31
    :goto_1
    return v1
.end method

.method public static final e([Ljava/lang/Object;IILs1/g;)Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    mul-int/lit8 v1, p2, 0x3

    .line 4
    .line 5
    add-int/lit8 v1, v1, 0x2

    .line 6
    .line 7
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 8
    .line 9
    .line 10
    const-string v1, "["

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    :goto_0
    if-ge v1, p2, :cond_2

    .line 17
    .line 18
    if-lez v1, :cond_0

    .line 19
    .line 20
    const-string v2, ", "

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    :cond_0
    add-int v2, p1, v1

    .line 26
    .line 27
    aget-object v2, p0, v2

    .line 28
    .line 29
    if-ne v2, p3, :cond_1

    .line 30
    .line 31
    const-string v2, "(this Collection)"

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    const-string p0, "]"

    .line 44
    .line 45
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    const-string p1, "toString(...)"

    .line 53
    .line 54
    invoke-static {p0, p1}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return-object p0
.end method

.method public static final f(LF0/y;)Landroid/view/inputmethod/ExtractedText;
    .locals 5

    .line 1
    new-instance v0, Landroid/view/inputmethod/ExtractedText;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/view/inputmethod/ExtractedText;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LF0/y;->a:Lz0/f;

    .line 7
    .line 8
    iget-object v1, v1, Lz0/f;->a:Ljava/lang/String;

    .line 9
    .line 10
    iput-object v1, v0, Landroid/view/inputmethod/ExtractedText;->text:Ljava/lang/CharSequence;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    iput v2, v0, Landroid/view/inputmethod/ExtractedText;->startOffset:I

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    iput v1, v0, Landroid/view/inputmethod/ExtractedText;->partialEndOffset:I

    .line 20
    .line 21
    const/4 v1, -0x1

    .line 22
    iput v1, v0, Landroid/view/inputmethod/ExtractedText;->partialStartOffset:I

    .line 23
    .line 24
    iget-wide v3, p0, LF0/y;->b:J

    .line 25
    .line 26
    invoke-static {v3, v4}, Lz0/F;->e(J)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    iput v1, v0, Landroid/view/inputmethod/ExtractedText;->selectionStart:I

    .line 31
    .line 32
    invoke-static {v3, v4}, Lz0/F;->d(J)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    iput v1, v0, Landroid/view/inputmethod/ExtractedText;->selectionEnd:I

    .line 37
    .line 38
    iget-object p0, p0, LF0/y;->a:Lz0/f;

    .line 39
    .line 40
    iget-object p0, p0, Lz0/f;->a:Ljava/lang/String;

    .line 41
    .line 42
    const-string v1, "<this>"

    .line 43
    .line 44
    invoke-static {p0, v1}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const/4 v1, 0x2

    .line 48
    const/16 v3, 0xa

    .line 49
    .line 50
    invoke-static {p0, v3, v2, v2, v1}, LL1/g;->u0(Ljava/lang/CharSequence;CIZI)I

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    const/4 v1, 0x1

    .line 55
    if-ltz p0, :cond_0

    .line 56
    .line 57
    move v2, v1

    .line 58
    :cond_0
    xor-int/lit8 p0, v2, 0x1

    .line 59
    .line 60
    iput p0, v0, Landroid/view/inputmethod/ExtractedText;->flags:I

    .line 61
    .line 62
    return-object v0
.end method

.method public static final g(Ll0/c;Lk0/s;)V
    .locals 15

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v1, p1

    .line 3
    .line 4
    invoke-static/range {p1 .. p1}, Lk0/q;->a(Lk0/s;)Z

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    const-wide/16 v3, 0x0

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    iget-object v6, v0, Ll0/c;->b:Ll0/b;

    .line 12
    .line 13
    iget-object v7, v0, Ll0/c;->a:Ll0/b;

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    iget-object v2, v7, Ll0/b;->d:[Ll0/a;

    .line 18
    .line 19
    array-length v8, v2

    .line 20
    invoke-static {v2, v5, v8}, Ls1/k;->x0([Ljava/lang/Object;II)V

    .line 21
    .line 22
    .line 23
    iput v5, v7, Ll0/b;->e:I

    .line 24
    .line 25
    iget-object v2, v6, Ll0/b;->d:[Ll0/a;

    .line 26
    .line 27
    array-length v8, v2

    .line 28
    invoke-static {v2, v5, v8}, Ls1/k;->x0([Ljava/lang/Object;II)V

    .line 29
    .line 30
    .line 31
    iput v5, v6, Ll0/b;->e:I

    .line 32
    .line 33
    iput-wide v3, v0, Ll0/c;->c:J

    .line 34
    .line 35
    :cond_0
    invoke-static/range {p1 .. p1}, Lk0/q;->c(Lk0/s;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    iget-wide v8, v1, Lk0/s;->b:J

    .line 40
    .line 41
    if-nez v2, :cond_3

    .line 42
    .line 43
    iget-object v2, v1, Lk0/s;->k:Ljava/util/ArrayList;

    .line 44
    .line 45
    if-nez v2, :cond_1

    .line 46
    .line 47
    sget-object v2, Ls1/t;->d:Ls1/t;

    .line 48
    .line 49
    :cond_1
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 50
    .line 51
    .line 52
    move-result v10

    .line 53
    move v11, v5

    .line 54
    :goto_0
    if-ge v11, v10, :cond_2

    .line 55
    .line 56
    invoke-interface {v2, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v12

    .line 60
    check-cast v12, Lk0/d;

    .line 61
    .line 62
    iget-wide v13, v12, Lk0/d;->a:J

    .line 63
    .line 64
    iget-wide v3, v12, Lk0/d;->c:J

    .line 65
    .line 66
    invoke-static {v3, v4}, LY/c;->d(J)F

    .line 67
    .line 68
    .line 69
    move-result v12

    .line 70
    invoke-virtual {v7, v12, v13, v14}, Ll0/b;->a(FJ)V

    .line 71
    .line 72
    .line 73
    invoke-static {v3, v4}, LY/c;->e(J)F

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    invoke-virtual {v6, v3, v13, v14}, Ll0/b;->a(FJ)V

    .line 78
    .line 79
    .line 80
    add-int/lit8 v11, v11, 0x1

    .line 81
    .line 82
    const-wide/16 v3, 0x0

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    iget-wide v2, v1, Lk0/s;->l:J

    .line 86
    .line 87
    invoke-static {v2, v3}, LY/c;->d(J)F

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    invoke-virtual {v7, v4, v8, v9}, Ll0/b;->a(FJ)V

    .line 92
    .line 93
    .line 94
    invoke-static {v2, v3}, LY/c;->e(J)F

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    invoke-virtual {v6, v2, v8, v9}, Ll0/b;->a(FJ)V

    .line 99
    .line 100
    .line 101
    :cond_3
    invoke-static/range {p1 .. p1}, Lk0/q;->c(Lk0/s;)Z

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    if-eqz v1, :cond_4

    .line 106
    .line 107
    iget-wide v1, v0, Ll0/c;->c:J

    .line 108
    .line 109
    sub-long v1, v8, v1

    .line 110
    .line 111
    const-wide/16 v3, 0x28

    .line 112
    .line 113
    cmp-long v1, v1, v3

    .line 114
    .line 115
    if-lez v1, :cond_4

    .line 116
    .line 117
    iget-object v1, v7, Ll0/b;->d:[Ll0/a;

    .line 118
    .line 119
    array-length v2, v1

    .line 120
    invoke-static {v1, v5, v2}, Ls1/k;->x0([Ljava/lang/Object;II)V

    .line 121
    .line 122
    .line 123
    iput v5, v7, Ll0/b;->e:I

    .line 124
    .line 125
    iget-object v1, v6, Ll0/b;->d:[Ll0/a;

    .line 126
    .line 127
    array-length v2, v1

    .line 128
    invoke-static {v1, v5, v2}, Ls1/k;->x0([Ljava/lang/Object;II)V

    .line 129
    .line 130
    .line 131
    iput v5, v6, Ll0/b;->e:I

    .line 132
    .line 133
    const-wide/16 v1, 0x0

    .line 134
    .line 135
    iput-wide v1, v0, Ll0/c;->c:J

    .line 136
    .line 137
    :cond_4
    iput-wide v8, v0, Ll0/c;->c:J

    .line 138
    .line 139
    return-void
.end method

.method public static final h(IIIZ)I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-lt p1, p2, :cond_1

    .line 3
    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    goto :goto_3

    .line 7
    :cond_0
    sub-int v0, p2, p1

    .line 8
    .line 9
    goto :goto_3

    .line 10
    :cond_1
    if-nez p3, :cond_2

    .line 11
    .line 12
    if-gt p1, p0, :cond_4

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_2
    sub-int v1, p2, p1

    .line 16
    .line 17
    if-le v1, p0, :cond_4

    .line 18
    .line 19
    :goto_0
    if-eqz p3, :cond_3

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_3
    sub-int/2addr p0, p1

    .line 23
    :goto_1
    move v0, p0

    .line 24
    goto :goto_3

    .line 25
    :cond_4
    if-eqz p3, :cond_5

    .line 26
    .line 27
    if-gt p1, p0, :cond_6

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_5
    sub-int v1, p2, p1

    .line 31
    .line 32
    if-le v1, p0, :cond_6

    .line 33
    .line 34
    :goto_2
    if-nez p3, :cond_3

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_6
    if-nez p3, :cond_0

    .line 38
    .line 39
    :goto_3
    return v0
.end method

.method public static i(III)V
    .locals 3

    .line 1
    const-string v0, "fromIndex: "

    .line 2
    .line 3
    if-ltz p0, :cond_1

    .line 4
    .line 5
    if-gt p1, p2, :cond_1

    .line 6
    .line 7
    if-gt p0, p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    const-string v1, " > toIndex: "

    .line 13
    .line 14
    invoke-static {v0, p0, v1, p1}, LA/m;->e(Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-direct {p2, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p2

    .line 22
    :cond_1
    new-instance v1, Ljava/lang/IndexOutOfBoundsException;

    .line 23
    .line 24
    new-instance v2, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p0, ", toIndex: "

    .line 33
    .line 34
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string p0, ", size: "

    .line 41
    .line 42
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-direct {v1, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw v1
.end method

.method public static final j(JLp/N;)V
    .locals 2

    .line 1
    sget-object v0, Lp/N;->d:Lp/N;

    .line 2
    .line 3
    const v1, 0x7fffffff

    .line 4
    .line 5
    .line 6
    if-ne p2, v0, :cond_1

    .line 7
    .line 8
    invoke-static {p0, p1}, LL0/a;->g(J)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eq p0, v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string p1, "Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container."

    .line 18
    .line 19
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p0

    .line 23
    :cond_1
    invoke-static {p0, p1}, LL0/a;->h(J)I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eq p0, v1, :cond_2

    .line 28
    .line 29
    :goto_0
    return-void

    .line 30
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 31
    .line 32
    const-string p1, "Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container."

    .line 33
    .line 34
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p0
.end method

.method public static k(Ljava/lang/Comparable;Ljava/lang/Comparable;)I
    .locals 0

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    if-nez p0, :cond_1

    .line 6
    .line 7
    const/4 p0, -0x1

    .line 8
    return p0

    .line 9
    :cond_1
    if-nez p1, :cond_2

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_2
    invoke-interface {p0, p1}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public static l(Lkotlin/jvm/functions/Function2;Lv1/d;Lv1/d;)Lv1/d;
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lx1/a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p0, Lx1/a;

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Lx1/a;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-interface {p2}, Lv1/d;->l()Lv1/i;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Lv1/j;->d:Lv1/j;

    .line 22
    .line 23
    if-ne v0, v1, :cond_1

    .line 24
    .line 25
    new-instance v0, Lw1/b;

    .line 26
    .line 27
    invoke-direct {v0, p0, p2, p1}, Lw1/b;-><init>(Lkotlin/jvm/functions/Function2;Lv1/d;Lv1/d;)V

    .line 28
    .line 29
    .line 30
    move-object p0, v0

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    new-instance v1, Lw1/c;

    .line 33
    .line 34
    invoke-direct {v1, p2, v0, p0, p1}, Lw1/c;-><init>(Lv1/d;Lv1/i;Lkotlin/jvm/functions/Function2;Lv1/d;)V

    .line 35
    .line 36
    .line 37
    move-object p0, v1

    .line 38
    :goto_0
    return-object p0
.end method

.method public static final m([F[F)F
    .locals 5

    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    if-ge v2, v0, :cond_0

    .line 5
    .line 6
    aget v3, p0, v2

    .line 7
    .line 8
    aget v4, p1, v2

    .line 9
    .line 10
    mul-float/2addr v3, v4

    .line 11
    add-float/2addr v1, v3

    .line 12
    add-int/lit8 v2, v2, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return v1
.end method

.method public static final n(II)Z
    .locals 0

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p0, 0x0

    .line 6
    :goto_0
    return p0
.end method

.method public static final o(II)Z
    .locals 0

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p0, 0x0

    .line 6
    :goto_0
    return p0
.end method

.method public static final p(ILjava/util/List;)I
    .locals 7

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    sub-int/2addr v0, v1

    .line 7
    const/4 v2, 0x0

    .line 8
    move v3, v2

    .line 9
    :goto_0
    if-gt v3, v0, :cond_3

    .line 10
    .line 11
    add-int v4, v3, v0

    .line 12
    .line 13
    ushr-int/2addr v4, v1

    .line 14
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v5

    .line 18
    check-cast v5, Lz0/o;

    .line 19
    .line 20
    iget v6, v5, Lz0/o;->b:I

    .line 21
    .line 22
    if-le v6, p0, :cond_0

    .line 23
    .line 24
    move v5, v1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    iget v5, v5, Lz0/o;->c:I

    .line 27
    .line 28
    if-gt v5, p0, :cond_1

    .line 29
    .line 30
    const/4 v5, -0x1

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move v5, v2

    .line 33
    :goto_1
    if-gez v5, :cond_2

    .line 34
    .line 35
    add-int/lit8 v3, v4, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    if-lez v5, :cond_4

    .line 39
    .line 40
    add-int/lit8 v0, v4, -0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_3
    add-int/2addr v3, v1

    .line 44
    neg-int v4, v3

    .line 45
    :cond_4
    return v4
.end method

.method public static final q(ILjava/util/ArrayList;)I
    .locals 7

    .line 1
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    sub-int/2addr v0, v1

    .line 7
    const/4 v2, 0x0

    .line 8
    move v3, v2

    .line 9
    :goto_0
    if-gt v3, v0, :cond_3

    .line 10
    .line 11
    add-int v4, v3, v0

    .line 12
    .line 13
    ushr-int/2addr v4, v1

    .line 14
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v5

    .line 18
    check-cast v5, Lz0/o;

    .line 19
    .line 20
    iget v6, v5, Lz0/o;->d:I

    .line 21
    .line 22
    if-le v6, p0, :cond_0

    .line 23
    .line 24
    move v5, v1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    iget v5, v5, Lz0/o;->e:I

    .line 27
    .line 28
    if-gt v5, p0, :cond_1

    .line 29
    .line 30
    const/4 v5, -0x1

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move v5, v2

    .line 33
    :goto_1
    if-gez v5, :cond_2

    .line 34
    .line 35
    add-int/lit8 v3, v4, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    if-lez v5, :cond_4

    .line 39
    .line 40
    add-int/lit8 v0, v4, -0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_3
    add-int/2addr v3, v1

    .line 44
    neg-int v4, v3

    .line 45
    :cond_4
    return v4
.end method

.method public static final r(Ljava/util/ArrayList;F)I
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p1, v0

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    if-gtz v0, :cond_0

    .line 6
    .line 7
    return v1

    .line 8
    :cond_0
    invoke-static {p0}, Ls1/l;->V(Ljava/util/List;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lz0/o;

    .line 13
    .line 14
    iget v0, v0, Lz0/o;->g:F

    .line 15
    .line 16
    cmpl-float v0, p1, v0

    .line 17
    .line 18
    if-ltz v0, :cond_1

    .line 19
    .line 20
    invoke-static {p0}, Ls1/m;->G(Ljava/util/List;)I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0

    .line 25
    :cond_1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/4 v2, 0x1

    .line 30
    sub-int/2addr v0, v2

    .line 31
    move v3, v1

    .line 32
    :goto_0
    if-gt v3, v0, :cond_5

    .line 33
    .line 34
    add-int v4, v3, v0

    .line 35
    .line 36
    ushr-int/2addr v4, v2

    .line 37
    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    check-cast v5, Lz0/o;

    .line 42
    .line 43
    iget v6, v5, Lz0/o;->f:F

    .line 44
    .line 45
    cmpl-float v6, v6, p1

    .line 46
    .line 47
    if-lez v6, :cond_2

    .line 48
    .line 49
    move v5, v2

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    iget v5, v5, Lz0/o;->g:F

    .line 52
    .line 53
    cmpg-float v5, v5, p1

    .line 54
    .line 55
    if-gtz v5, :cond_3

    .line 56
    .line 57
    const/4 v5, -0x1

    .line 58
    goto :goto_1

    .line 59
    :cond_3
    move v5, v1

    .line 60
    :goto_1
    if-gez v5, :cond_4

    .line 61
    .line 62
    add-int/lit8 v3, v4, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_4
    if-lez v5, :cond_6

    .line 66
    .line 67
    add-int/lit8 v0, v4, -0x1

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_5
    add-int/2addr v3, v2

    .line 71
    neg-int v4, v3

    .line 72
    :cond_6
    return v4
.end method

.method public static final s(Ljava/util/ArrayList;JLkotlin/jvm/functions/Function1;)V
    .locals 5

    .line 1
    invoke-static {p1, p2}, Lz0/F;->e(J)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0, p0}, LY/h;->p(ILjava/util/List;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    :goto_0
    if-ge v0, v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lz0/o;

    .line 20
    .line 21
    iget v3, v2, Lz0/o;->b:I

    .line 22
    .line 23
    invoke-static {p1, p2}, Lz0/F;->d(J)I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-ge v3, v4, :cond_1

    .line 28
    .line 29
    iget v3, v2, Lz0/o;->b:I

    .line 30
    .line 31
    iget v4, v2, Lz0/o;->c:I

    .line 32
    .line 33
    if-eq v3, v4, :cond_0

    .line 34
    .line 35
    invoke-interface {p3, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    return-void
.end method

.method public static final t(Landroid/view/View;)Lk1/g;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lk1/h;->f:Lk1/h;

    .line 7
    .line 8
    invoke-static {p0, v0}, LK1/h;->l0(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)LK1/f;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    sget-object v0, Lk1/h;->g:Lk1/h;

    .line 13
    .line 14
    invoke-static {p0, v0}, LK1/h;->m0(LK1/f;Lkotlin/jvm/functions/Function1;)LK1/d;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p0}, LK1/h;->k0(LK1/d;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lk1/g;

    .line 23
    .line 24
    return-object p0
.end method

.method public static final u(Lq0/D;)Lq0/m0;
    .locals 7

    .line 1
    iget-object p0, p0, Lq0/D;->y:LG/t;

    .line 2
    .line 3
    iget-object p0, p0, LG/t;->f:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LS/p;

    .line 6
    .line 7
    iget v0, p0, LS/p;->g:I

    .line 8
    .line 9
    and-int/lit8 v0, v0, 0x8

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_8

    .line 13
    .line 14
    :goto_0
    if-eqz p0, :cond_8

    .line 15
    .line 16
    iget v0, p0, LS/p;->f:I

    .line 17
    .line 18
    and-int/lit8 v0, v0, 0x8

    .line 19
    .line 20
    if-eqz v0, :cond_7

    .line 21
    .line 22
    move-object v0, p0

    .line 23
    move-object v2, v1

    .line 24
    :goto_1
    if-eqz v0, :cond_7

    .line 25
    .line 26
    instance-of v3, v0, Lq0/m0;

    .line 27
    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    move-object v3, v0

    .line 31
    check-cast v3, Lq0/m0;

    .line 32
    .line 33
    invoke-interface {v3}, Lq0/m0;->R()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_6

    .line 38
    .line 39
    move-object v1, v0

    .line 40
    goto :goto_4

    .line 41
    :cond_0
    iget v3, v0, LS/p;->f:I

    .line 42
    .line 43
    and-int/lit8 v3, v3, 0x8

    .line 44
    .line 45
    if-eqz v3, :cond_6

    .line 46
    .line 47
    instance-of v3, v0, Lq0/m;

    .line 48
    .line 49
    if-eqz v3, :cond_6

    .line 50
    .line 51
    move-object v3, v0

    .line 52
    check-cast v3, Lq0/m;

    .line 53
    .line 54
    iget-object v3, v3, Lq0/m;->r:LS/p;

    .line 55
    .line 56
    const/4 v4, 0x0

    .line 57
    :goto_2
    const/4 v5, 0x1

    .line 58
    if-eqz v3, :cond_5

    .line 59
    .line 60
    iget v6, v3, LS/p;->f:I

    .line 61
    .line 62
    and-int/lit8 v6, v6, 0x8

    .line 63
    .line 64
    if-eqz v6, :cond_4

    .line 65
    .line 66
    add-int/lit8 v4, v4, 0x1

    .line 67
    .line 68
    if-ne v4, v5, :cond_1

    .line 69
    .line 70
    move-object v0, v3

    .line 71
    goto :goto_3

    .line 72
    :cond_1
    if-nez v2, :cond_2

    .line 73
    .line 74
    new-instance v2, LI/d;

    .line 75
    .line 76
    const/16 v5, 0x10

    .line 77
    .line 78
    new-array v5, v5, [LS/p;

    .line 79
    .line 80
    invoke-direct {v2, v5}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    :cond_2
    if-eqz v0, :cond_3

    .line 84
    .line 85
    invoke-virtual {v2, v0}, LI/d;->b(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    move-object v0, v1

    .line 89
    :cond_3
    invoke-virtual {v2, v3}, LI/d;->b(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    :cond_4
    :goto_3
    iget-object v3, v3, LS/p;->i:LS/p;

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_5
    if-ne v4, v5, :cond_6

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_6
    invoke-static {v2}, Lq0/f;->f(LI/d;)LS/p;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    goto :goto_1

    .line 103
    :cond_7
    iget v0, p0, LS/p;->g:I

    .line 104
    .line 105
    and-int/lit8 v0, v0, 0x8

    .line 106
    .line 107
    if-eqz v0, :cond_8

    .line 108
    .line 109
    iget-object p0, p0, LS/p;->i:LS/p;

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_8
    :goto_4
    check-cast v1, Lq0/m0;

    .line 113
    .line 114
    return-object v1
.end method

.method public static final v(Landroid/view/View;)Lb1/a;
    .locals 2

    .line 1
    const v0, 0x7f05003e

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    check-cast v1, Lb1/a;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lb1/a;

    .line 13
    .line 14
    invoke-direct {v1}, Lb1/a;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-object v1
.end method

.method public static w(Lv1/d;)Lv1/d;
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lx1/c;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    move-object v0, p0

    .line 11
    check-cast v0, Lx1/c;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iget-object p0, v0, Lx1/c;->f:Lv1/d;

    .line 18
    .line 19
    if-nez p0, :cond_2

    .line 20
    .line 21
    invoke-virtual {v0}, Lx1/c;->l()Lv1/i;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    sget-object v1, Lv1/e;->d:Lv1/e;

    .line 26
    .line 27
    invoke-interface {p0, v1}, Lv1/i;->j(Lv1/h;)Lv1/g;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Lv1/f;

    .line 32
    .line 33
    if-eqz p0, :cond_1

    .line 34
    .line 35
    check-cast p0, LM1/s;

    .line 36
    .line 37
    new-instance v1, LR1/g;

    .line 38
    .line 39
    invoke-direct {v1, p0, v0}, LR1/g;-><init>(LM1/s;Lx1/c;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    move-object v1, v0

    .line 44
    :goto_1
    iput-object v1, v0, Lx1/c;->f:Lv1/d;

    .line 45
    .line 46
    move-object p0, v1

    .line 47
    :cond_2
    return-object p0
.end method

.method public static final x(LY/g;)Z
    .locals 6

    .line 1
    iget-wide v0, p0, LY/g;->e:J

    .line 2
    .line 3
    invoke-static {v0, v1}, LY/a;->b(J)F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-wide v1, p0, LY/g;->e:J

    .line 8
    .line 9
    invoke-static {v1, v2}, LY/a;->c(J)F

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    cmpg-float v0, v0, v3

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-static {v1, v2}, LY/a;->b(J)F

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget-wide v3, p0, LY/g;->f:J

    .line 22
    .line 23
    invoke-static {v3, v4}, LY/a;->b(J)F

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    cmpg-float v0, v0, v5

    .line 28
    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    invoke-static {v1, v2}, LY/a;->b(J)F

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-static {v3, v4}, LY/a;->c(J)F

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    cmpg-float v0, v0, v3

    .line 40
    .line 41
    if-nez v0, :cond_0

    .line 42
    .line 43
    invoke-static {v1, v2}, LY/a;->b(J)F

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    iget-wide v3, p0, LY/g;->g:J

    .line 48
    .line 49
    invoke-static {v3, v4}, LY/a;->b(J)F

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    cmpg-float v0, v0, v5

    .line 54
    .line 55
    if-nez v0, :cond_0

    .line 56
    .line 57
    invoke-static {v1, v2}, LY/a;->b(J)F

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    invoke-static {v3, v4}, LY/a;->c(J)F

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    cmpg-float v0, v0, v3

    .line 66
    .line 67
    if-nez v0, :cond_0

    .line 68
    .line 69
    invoke-static {v1, v2}, LY/a;->b(J)F

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    iget-wide v3, p0, LY/g;->h:J

    .line 74
    .line 75
    invoke-static {v3, v4}, LY/a;->b(J)F

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    cmpg-float p0, v0, p0

    .line 80
    .line 81
    if-nez p0, :cond_0

    .line 82
    .line 83
    invoke-static {v1, v2}, LY/a;->b(J)F

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    invoke-static {v3, v4}, LY/a;->c(J)F

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    cmpg-float p0, p0, v0

    .line 92
    .line 93
    if-nez p0, :cond_0

    .line 94
    .line 95
    const/4 p0, 0x1

    .line 96
    goto :goto_0

    .line 97
    :cond_0
    const/4 p0, 0x0

    .line 98
    :goto_0
    return p0
.end method

.method public static y(Lkotlin/jvm/functions/Function0;)Lr1/d;
    .locals 2

    .line 1
    sget-object v0, Lr1/l;->a:Lr1/l;

    .line 2
    .line 3
    new-instance v1, Lr1/n;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    check-cast p0, LD1/j;

    .line 9
    .line 10
    iput-object p0, v1, Lr1/n;->d:LD1/j;

    .line 11
    .line 12
    iput-object v0, v1, Lr1/n;->e:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v1
.end method

.method public static z(Lkotlin/jvm/functions/Function0;)Lr1/k;
    .locals 1

    .line 1
    const-string v0, "initializer"

    .line 2
    .line 3
    invoke-static {p0, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lr1/k;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lr1/k;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method


# virtual methods
.method public abstract A(Ljava/lang/Throwable;)V
.end method

.method public abstract B(Lc1/t;)V
.end method

.method public abstract D()V
.end method
