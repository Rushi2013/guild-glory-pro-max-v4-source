.class public final Lm/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm/f;


# instance fields
.field public final a:Lc1/t;

.field public final b:Ly/s;

.field public final c:Ljava/lang/Object;

.field public final d:Lm/o;

.field public final e:Lm/o;

.field public final f:Lm/o;

.field public final g:Ljava/lang/Object;

.field public final h:J


# direct methods
.method public constructor <init>(Lm/u;Ly/s;Ljava/lang/Object;Lm/o;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    new-instance v4, Lc1/t;

    .line 10
    .line 11
    move-object/from16 v5, p1

    .line 12
    .line 13
    iget-object v5, v5, Lm/u;->a:LA/Z;

    .line 14
    .line 15
    invoke-direct {v4, v5}, Lc1/t;-><init>(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v4, v0, Lm/t;->a:Lc1/t;

    .line 22
    .line 23
    iput-object v1, v0, Lm/t;->b:Ly/s;

    .line 24
    .line 25
    iput-object v2, v0, Lm/t;->c:Ljava/lang/Object;

    .line 26
    .line 27
    iget-object v5, v1, Ly/s;->e:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v5, Lkotlin/jvm/functions/Function1;

    .line 30
    .line 31
    invoke-interface {v5, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Lm/o;

    .line 36
    .line 37
    iput-object v2, v0, Lm/t;->d:Lm/o;

    .line 38
    .line 39
    invoke-static/range {p4 .. p4}, Lm/e;->f(Lm/o;)Lm/o;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    iput-object v5, v0, Lm/t;->e:Lm/o;

    .line 44
    .line 45
    iget-object v5, v4, Lc1/t;->g:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v5, Lm/o;

    .line 48
    .line 49
    if-nez v5, :cond_0

    .line 50
    .line 51
    invoke-virtual {v2}, Lm/o;->c()Lm/o;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    iput-object v5, v4, Lc1/t;->g:Ljava/lang/Object;

    .line 56
    .line 57
    :cond_0
    iget-object v5, v4, Lc1/t;->g:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v5, Lm/o;

    .line 60
    .line 61
    const-string v7, "targetVector"

    .line 62
    .line 63
    if-eqz v5, :cond_8

    .line 64
    .line 65
    invoke-virtual {v5}, Lm/o;->b()I

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    const/4 v9, 0x0

    .line 70
    :goto_0
    const-wide/high16 v10, 0x3ff0000000000000L    # 1.0

    .line 71
    .line 72
    if-ge v9, v5, :cond_2

    .line 73
    .line 74
    iget-object v12, v4, Lc1/t;->g:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v12, Lm/o;

    .line 77
    .line 78
    if-eqz v12, :cond_1

    .line 79
    .line 80
    invoke-virtual {v2, v9}, Lm/o;->a(I)F

    .line 81
    .line 82
    .line 83
    move-result v13

    .line 84
    invoke-virtual {v3, v9}, Lm/o;->a(I)F

    .line 85
    .line 86
    .line 87
    move-result v14

    .line 88
    iget-object v15, v4, Lc1/t;->d:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v15, LA/Z;

    .line 91
    .line 92
    iget-object v15, v15, LA/Z;->e:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v15, Ll/H;

    .line 95
    .line 96
    invoke-virtual {v15, v14}, Ll/H;->b(F)D

    .line 97
    .line 98
    .line 99
    move-result-wide v16

    .line 100
    sget v8, Ll/I;->a:F

    .line 101
    .line 102
    move-object/from16 v18, v7

    .line 103
    .line 104
    float-to-double v6, v8

    .line 105
    sub-double v10, v6, v10

    .line 106
    .line 107
    iget v8, v15, Ll/H;->a:F

    .line 108
    .line 109
    iget v15, v15, Ll/H;->b:F

    .line 110
    .line 111
    mul-float/2addr v8, v15

    .line 112
    move-object v15, v2

    .line 113
    float-to-double v2, v8

    .line 114
    div-double/2addr v6, v10

    .line 115
    mul-double v6, v6, v16

    .line 116
    .line 117
    invoke-static {v6, v7}, Ljava/lang/Math;->exp(D)D

    .line 118
    .line 119
    .line 120
    move-result-wide v6

    .line 121
    mul-double/2addr v6, v2

    .line 122
    double-to-float v2, v6

    .line 123
    invoke-static {v14}, Ljava/lang/Math;->signum(F)F

    .line 124
    .line 125
    .line 126
    move-result v3

    .line 127
    mul-float/2addr v3, v2

    .line 128
    add-float/2addr v3, v13

    .line 129
    invoke-virtual {v12, v3, v9}, Lm/o;->e(FI)V

    .line 130
    .line 131
    .line 132
    add-int/lit8 v9, v9, 0x1

    .line 133
    .line 134
    move-object/from16 v3, p4

    .line 135
    .line 136
    move-object v2, v15

    .line 137
    move-object/from16 v7, v18

    .line 138
    .line 139
    goto :goto_0

    .line 140
    :cond_1
    move-object/from16 v18, v7

    .line 141
    .line 142
    invoke-static/range {v18 .. v18}, LD1/i;->h(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    const/4 v1, 0x0

    .line 146
    throw v1

    .line 147
    :cond_2
    move-object/from16 v18, v7

    .line 148
    .line 149
    iget-object v2, v4, Lc1/t;->g:Ljava/lang/Object;

    .line 150
    .line 151
    check-cast v2, Lm/o;

    .line 152
    .line 153
    if-eqz v2, :cond_7

    .line 154
    .line 155
    iget-object v1, v1, Ly/s;->f:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 158
    .line 159
    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    iput-object v1, v0, Lm/t;->g:Ljava/lang/Object;

    .line 164
    .line 165
    iget-object v1, v0, Lm/t;->a:Lc1/t;

    .line 166
    .line 167
    iget-object v2, v0, Lm/t;->d:Lm/o;

    .line 168
    .line 169
    iget-object v3, v1, Lc1/t;->f:Ljava/lang/Object;

    .line 170
    .line 171
    check-cast v3, Lm/o;

    .line 172
    .line 173
    if-nez v3, :cond_3

    .line 174
    .line 175
    invoke-virtual {v2}, Lm/o;->c()Lm/o;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    iput-object v3, v1, Lc1/t;->f:Ljava/lang/Object;

    .line 180
    .line 181
    :cond_3
    iget-object v3, v1, Lc1/t;->f:Ljava/lang/Object;

    .line 182
    .line 183
    check-cast v3, Lm/o;

    .line 184
    .line 185
    if-eqz v3, :cond_6

    .line 186
    .line 187
    invoke-virtual {v3}, Lm/o;->b()I

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    const-wide/16 v4, 0x0

    .line 192
    .line 193
    const/4 v6, 0x0

    .line 194
    :goto_1
    if-ge v6, v3, :cond_4

    .line 195
    .line 196
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 197
    .line 198
    .line 199
    move-object/from16 v7, p4

    .line 200
    .line 201
    invoke-virtual {v7, v6}, Lm/o;->a(I)F

    .line 202
    .line 203
    .line 204
    move-result v8

    .line 205
    iget-object v9, v1, Lc1/t;->d:Ljava/lang/Object;

    .line 206
    .line 207
    check-cast v9, LA/Z;

    .line 208
    .line 209
    iget-object v9, v9, LA/Z;->e:Ljava/lang/Object;

    .line 210
    .line 211
    check-cast v9, Ll/H;

    .line 212
    .line 213
    invoke-virtual {v9, v8}, Ll/H;->b(F)D

    .line 214
    .line 215
    .line 216
    move-result-wide v8

    .line 217
    sget v12, Ll/I;->a:F

    .line 218
    .line 219
    float-to-double v12, v12

    .line 220
    sub-double/2addr v12, v10

    .line 221
    div-double/2addr v8, v12

    .line 222
    invoke-static {v8, v9}, Ljava/lang/Math;->exp(D)D

    .line 223
    .line 224
    .line 225
    move-result-wide v8

    .line 226
    const-wide v12, 0x408f400000000000L    # 1000.0

    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    mul-double/2addr v8, v12

    .line 232
    double-to-long v8, v8

    .line 233
    const-wide/32 v12, 0xf4240

    .line 234
    .line 235
    .line 236
    mul-long/2addr v8, v12

    .line 237
    invoke-static {v4, v5, v8, v9}, Ljava/lang/Math;->max(JJ)J

    .line 238
    .line 239
    .line 240
    move-result-wide v4

    .line 241
    add-int/lit8 v6, v6, 0x1

    .line 242
    .line 243
    goto :goto_1

    .line 244
    :cond_4
    move-object/from16 v7, p4

    .line 245
    .line 246
    iput-wide v4, v0, Lm/t;->h:J

    .line 247
    .line 248
    iget-object v1, v0, Lm/t;->a:Lc1/t;

    .line 249
    .line 250
    iget-object v2, v0, Lm/t;->d:Lm/o;

    .line 251
    .line 252
    invoke-virtual {v1, v4, v5, v2, v7}, Lc1/t;->c(JLm/o;Lm/o;)Lm/o;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    invoke-static {v1}, Lm/e;->f(Lm/o;)Lm/o;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    iput-object v1, v0, Lm/t;->f:Lm/o;

    .line 261
    .line 262
    invoke-virtual {v1}, Lm/o;->b()I

    .line 263
    .line 264
    .line 265
    move-result v1

    .line 266
    const/4 v8, 0x0

    .line 267
    :goto_2
    if-ge v8, v1, :cond_5

    .line 268
    .line 269
    iget-object v2, v0, Lm/t;->f:Lm/o;

    .line 270
    .line 271
    invoke-virtual {v2, v8}, Lm/o;->a(I)F

    .line 272
    .line 273
    .line 274
    move-result v3

    .line 275
    iget-object v4, v0, Lm/t;->a:Lc1/t;

    .line 276
    .line 277
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 278
    .line 279
    .line 280
    iget-object v4, v0, Lm/t;->a:Lc1/t;

    .line 281
    .line 282
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 283
    .line 284
    .line 285
    const/4 v4, 0x0

    .line 286
    const/high16 v5, -0x80000000

    .line 287
    .line 288
    invoke-static {v3, v5, v4}, La/a;->t(FFF)F

    .line 289
    .line 290
    .line 291
    move-result v3

    .line 292
    invoke-virtual {v2, v3, v8}, Lm/o;->e(FI)V

    .line 293
    .line 294
    .line 295
    add-int/lit8 v8, v8, 0x1

    .line 296
    .line 297
    goto :goto_2

    .line 298
    :cond_5
    return-void

    .line 299
    :cond_6
    const-string v1, "velocityVector"

    .line 300
    .line 301
    invoke-static {v1}, LD1/i;->h(Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    const/4 v1, 0x0

    .line 305
    throw v1

    .line 306
    :cond_7
    const/4 v1, 0x0

    .line 307
    invoke-static/range {v18 .. v18}, LD1/i;->h(Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    throw v1

    .line 311
    :cond_8
    move-object/from16 v18, v7

    .line 312
    .line 313
    const/4 v1, 0x0

    .line 314
    invoke-static/range {v18 .. v18}, LD1/i;->h(Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    throw v1
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final b(J)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-interface/range {p0 .. p2}, Lm/f;->f(J)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_6

    .line 8
    .line 9
    iget-object v1, v0, Lm/t;->b:Ly/s;

    .line 10
    .line 11
    iget-object v1, v1, Ly/s;->f:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 14
    .line 15
    iget-object v2, v0, Lm/t;->a:Lc1/t;

    .line 16
    .line 17
    iget-object v3, v2, Lc1/t;->e:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v3, Lm/o;

    .line 20
    .line 21
    iget-object v4, v0, Lm/t;->d:Lm/o;

    .line 22
    .line 23
    if-nez v3, :cond_0

    .line 24
    .line 25
    invoke-virtual {v4}, Lm/o;->c()Lm/o;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    iput-object v3, v2, Lc1/t;->e:Ljava/lang/Object;

    .line 30
    .line 31
    :cond_0
    iget-object v3, v2, Lc1/t;->e:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v3, Lm/o;

    .line 34
    .line 35
    const-string v6, "valueVector"

    .line 36
    .line 37
    if-eqz v3, :cond_5

    .line 38
    .line 39
    invoke-virtual {v3}, Lm/o;->b()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    const/4 v7, 0x0

    .line 44
    :goto_0
    if-ge v7, v3, :cond_3

    .line 45
    .line 46
    iget-object v8, v2, Lc1/t;->e:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v8, Lm/o;

    .line 49
    .line 50
    if-eqz v8, :cond_2

    .line 51
    .line 52
    invoke-virtual {v4, v7}, Lm/o;->a(I)F

    .line 53
    .line 54
    .line 55
    move-result v9

    .line 56
    iget-object v10, v0, Lm/t;->e:Lm/o;

    .line 57
    .line 58
    invoke-virtual {v10, v7}, Lm/o;->a(I)F

    .line 59
    .line 60
    .line 61
    move-result v10

    .line 62
    iget-object v11, v2, Lc1/t;->d:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v11, LA/Z;

    .line 65
    .line 66
    const-wide/32 v12, 0xf4240

    .line 67
    .line 68
    .line 69
    div-long v12, p1, v12

    .line 70
    .line 71
    iget-object v11, v11, LA/Z;->e:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v11, Ll/H;

    .line 74
    .line 75
    invoke-virtual {v11, v10}, Ll/H;->a(F)Ll/G;

    .line 76
    .line 77
    .line 78
    move-result-object v10

    .line 79
    const-wide/16 v14, 0x0

    .line 80
    .line 81
    move-object/from16 v16, v6

    .line 82
    .line 83
    iget-wide v5, v10, Ll/G;->c:J

    .line 84
    .line 85
    cmp-long v14, v5, v14

    .line 86
    .line 87
    if-lez v14, :cond_1

    .line 88
    .line 89
    long-to-float v12, v12

    .line 90
    long-to-float v5, v5

    .line 91
    div-float/2addr v12, v5

    .line 92
    goto :goto_1

    .line 93
    :cond_1
    const/high16 v12, 0x3f800000    # 1.0f

    .line 94
    .line 95
    :goto_1
    iget v5, v10, Ll/G;->a:F

    .line 96
    .line 97
    invoke-static {v5}, Ljava/lang/Math;->signum(F)F

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    iget v6, v10, Ll/G;->b:F

    .line 102
    .line 103
    mul-float/2addr v5, v6

    .line 104
    invoke-static {v12}, Ll/b;->a(F)Ll/a;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    iget v6, v6, Ll/a;->a:F

    .line 109
    .line 110
    mul-float/2addr v5, v6

    .line 111
    add-float/2addr v5, v9

    .line 112
    invoke-virtual {v8, v5, v7}, Lm/o;->e(FI)V

    .line 113
    .line 114
    .line 115
    add-int/lit8 v7, v7, 0x1

    .line 116
    .line 117
    move-object/from16 v6, v16

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_2
    move-object/from16 v16, v6

    .line 121
    .line 122
    invoke-static/range {v16 .. v16}, LD1/i;->h(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    const/4 v3, 0x0

    .line 126
    throw v3

    .line 127
    :cond_3
    move-object/from16 v16, v6

    .line 128
    .line 129
    const/4 v3, 0x0

    .line 130
    iget-object v2, v2, Lc1/t;->e:Ljava/lang/Object;

    .line 131
    .line 132
    check-cast v2, Lm/o;

    .line 133
    .line 134
    if-eqz v2, :cond_4

    .line 135
    .line 136
    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    return-object v1

    .line 141
    :cond_4
    invoke-static/range {v16 .. v16}, LD1/i;->h(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    throw v3

    .line 145
    :cond_5
    move-object/from16 v16, v6

    .line 146
    .line 147
    const/4 v3, 0x0

    .line 148
    invoke-static/range {v16 .. v16}, LD1/i;->h(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    throw v3

    .line 152
    :cond_6
    iget-object v1, v0, Lm/t;->g:Ljava/lang/Object;

    .line 153
    .line 154
    return-object v1
.end method

.method public final c()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lm/t;->h:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final d()Ly/s;
    .locals 1

    .line 1
    iget-object v0, p0, Lm/t;->b:Ly/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lm/t;->g:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g(J)Lm/o;
    .locals 3

    .line 1
    invoke-interface {p0, p1, p2}, Lm/f;->f(J)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lm/t;->d:Lm/o;

    .line 8
    .line 9
    iget-object v1, p0, Lm/t;->e:Lm/o;

    .line 10
    .line 11
    iget-object v2, p0, Lm/t;->a:Lc1/t;

    .line 12
    .line 13
    invoke-virtual {v2, p1, p2, v0, v1}, Lc1/t;->c(JLm/o;Lm/o;)Lm/o;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    iget-object p1, p0, Lm/t;->f:Lm/o;

    .line 19
    .line 20
    return-object p1
.end method
