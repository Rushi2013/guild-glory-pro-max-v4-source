.class public final Lj/y;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:[J

.field public b:[Ljava/lang/Object;

.field public c:[J

.field public d:I


# direct methods
.method public constructor <init>(I)V
    .locals 9

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lj/F;->a:[J

    .line 5
    .line 6
    iput-object v0, p0, Lj/y;->a:[J

    .line 7
    .line 8
    sget-object v0, Lk/a;->c:[Ljava/lang/Object;

    .line 9
    .line 10
    iput-object v0, p0, Lj/y;->b:[Ljava/lang/Object;

    .line 11
    .line 12
    sget-object v0, Lj/l;->a:[J

    .line 13
    .line 14
    iput-object v0, p0, Lj/y;->c:[J

    .line 15
    .line 16
    if-ltz p1, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    if-eqz v0, :cond_3

    .line 22
    .line 23
    invoke-static {p1}, Lj/F;->f(I)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-lez p1, :cond_1

    .line 28
    .line 29
    invoke-static {p1}, Lj/F;->e(I)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    const/4 v0, 0x7

    .line 34
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/4 p1, 0x0

    .line 40
    :goto_1
    iput p1, p0, Lj/y;->d:I

    .line 41
    .line 42
    if-nez p1, :cond_2

    .line 43
    .line 44
    sget-object v0, Lj/F;->a:[J

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    add-int/lit8 v0, p1, 0xf

    .line 48
    .line 49
    and-int/lit8 v0, v0, -0x8

    .line 50
    .line 51
    shr-int/lit8 v0, v0, 0x3

    .line 52
    .line 53
    new-array v0, v0, [J

    .line 54
    .line 55
    invoke-static {v0}, Ls1/k;->y0([J)V

    .line 56
    .line 57
    .line 58
    :goto_2
    iput-object v0, p0, Lj/y;->a:[J

    .line 59
    .line 60
    shr-int/lit8 v1, p1, 0x3

    .line 61
    .line 62
    and-int/lit8 v2, p1, 0x7

    .line 63
    .line 64
    shl-int/lit8 v2, v2, 0x3

    .line 65
    .line 66
    aget-wide v3, v0, v1

    .line 67
    .line 68
    const-wide/16 v5, 0xff

    .line 69
    .line 70
    shl-long/2addr v5, v2

    .line 71
    not-long v7, v5

    .line 72
    and-long v2, v3, v7

    .line 73
    .line 74
    or-long/2addr v2, v5

    .line 75
    aput-wide v2, v0, v1

    .line 76
    .line 77
    iget v0, p0, Lj/y;->d:I

    .line 78
    .line 79
    invoke-static {v0}, Lj/F;->c(I)I

    .line 80
    .line 81
    .line 82
    new-array v0, p1, [Ljava/lang/Object;

    .line 83
    .line 84
    iput-object v0, p0, Lj/y;->b:[Ljava/lang/Object;

    .line 85
    .line 86
    new-array p1, p1, [J

    .line 87
    .line 88
    iput-object p1, p0, Lj/y;->c:[J

    .line 89
    .line 90
    return-void

    .line 91
    :cond_3
    const-string p1, "Capacity must be a positive value."

    .line 92
    .line 93
    invoke-static {p1}, Lk/a;->c(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    const/4 p1, 0x0

    .line 97
    throw p1
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v1, v0, :cond_0

    .line 7
    .line 8
    return v2

    .line 9
    :cond_0
    instance-of v3, v1, Lj/y;

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    if-nez v3, :cond_1

    .line 13
    .line 14
    return v4

    .line 15
    :cond_1
    check-cast v1, Lj/y;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    iget-object v3, v0, Lj/y;->b:[Ljava/lang/Object;

    .line 21
    .line 22
    iget-object v5, v0, Lj/y;->c:[J

    .line 23
    .line 24
    iget-object v6, v0, Lj/y;->a:[J

    .line 25
    .line 26
    array-length v7, v6

    .line 27
    add-int/lit8 v7, v7, -0x2

    .line 28
    .line 29
    if-ltz v7, :cond_a

    .line 30
    .line 31
    move v8, v4

    .line 32
    :goto_0
    aget-wide v9, v6, v8

    .line 33
    .line 34
    not-long v11, v9

    .line 35
    const/4 v13, 0x7

    .line 36
    shl-long/2addr v11, v13

    .line 37
    and-long/2addr v11, v9

    .line 38
    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    and-long/2addr v11, v13

    .line 44
    cmp-long v11, v11, v13

    .line 45
    .line 46
    if-eqz v11, :cond_b

    .line 47
    .line 48
    sub-int v11, v8, v7

    .line 49
    .line 50
    not-int v11, v11

    .line 51
    ushr-int/lit8 v11, v11, 0x1f

    .line 52
    .line 53
    const/16 v12, 0x8

    .line 54
    .line 55
    rsub-int/lit8 v11, v11, 0x8

    .line 56
    .line 57
    move v13, v4

    .line 58
    :goto_1
    if-ge v13, v11, :cond_9

    .line 59
    .line 60
    const-wide/16 v14, 0xff

    .line 61
    .line 62
    and-long/2addr v14, v9

    .line 63
    const-wide/16 v16, 0x80

    .line 64
    .line 65
    cmp-long v14, v14, v16

    .line 66
    .line 67
    if-gez v14, :cond_8

    .line 68
    .line 69
    shl-int/lit8 v14, v8, 0x3

    .line 70
    .line 71
    add-int/2addr v14, v13

    .line 72
    aget-object v15, v3, v14

    .line 73
    .line 74
    aget-wide v16, v5, v14

    .line 75
    .line 76
    if-eqz v15, :cond_2

    .line 77
    .line 78
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v15}, Ljava/lang/Object;->hashCode()I

    .line 82
    .line 83
    .line 84
    move-result v18

    .line 85
    goto :goto_2

    .line 86
    :cond_2
    const/16 v18, 0x0

    .line 87
    .line 88
    :goto_2
    const v19, -0x3361d2af    # -8.293031E7f

    .line 89
    .line 90
    .line 91
    mul-int v18, v18, v19

    .line 92
    .line 93
    shl-int/lit8 v19, v18, 0x10

    .line 94
    .line 95
    xor-int v18, v18, v19

    .line 96
    .line 97
    and-int/lit8 v14, v18, 0x7f

    .line 98
    .line 99
    iget v2, v1, Lj/y;->d:I

    .line 100
    .line 101
    ushr-int/lit8 v18, v18, 0x7

    .line 102
    .line 103
    and-int v18, v18, v2

    .line 104
    .line 105
    move/from16 v20, v18

    .line 106
    .line 107
    const/16 v18, 0x0

    .line 108
    .line 109
    :goto_3
    iget-object v12, v1, Lj/y;->a:[J

    .line 110
    .line 111
    shr-int/lit8 v21, v20, 0x3

    .line 112
    .line 113
    and-int/lit8 v22, v20, 0x7

    .line 114
    .line 115
    shl-int/lit8 v4, v22, 0x3

    .line 116
    .line 117
    aget-wide v23, v12, v21

    .line 118
    .line 119
    ushr-long v23, v23, v4

    .line 120
    .line 121
    add-int/lit8 v21, v21, 0x1

    .line 122
    .line 123
    aget-wide v21, v12, v21

    .line 124
    .line 125
    rsub-int/lit8 v12, v4, 0x40

    .line 126
    .line 127
    shl-long v21, v21, v12

    .line 128
    .line 129
    move-object v12, v3

    .line 130
    int-to-long v3, v4

    .line 131
    neg-long v3, v3

    .line 132
    const/16 v25, 0x3f

    .line 133
    .line 134
    shr-long v3, v3, v25

    .line 135
    .line 136
    and-long v3, v21, v3

    .line 137
    .line 138
    or-long v3, v23, v3

    .line 139
    .line 140
    move-object/from16 v21, v5

    .line 141
    .line 142
    move-object/from16 v22, v6

    .line 143
    .line 144
    int-to-long v5, v14

    .line 145
    const-wide v23, 0x101010101010101L

    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    mul-long v5, v5, v23

    .line 151
    .line 152
    xor-long/2addr v5, v3

    .line 153
    sub-long v23, v5, v23

    .line 154
    .line 155
    not-long v5, v5

    .line 156
    and-long v5, v23, v5

    .line 157
    .line 158
    const-wide v23, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    and-long v5, v5, v23

    .line 164
    .line 165
    :goto_4
    const-wide/16 v25, 0x0

    .line 166
    .line 167
    cmp-long v27, v5, v25

    .line 168
    .line 169
    if-eqz v27, :cond_4

    .line 170
    .line 171
    invoke-static {v5, v6}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 172
    .line 173
    .line 174
    move-result v25

    .line 175
    shr-int/lit8 v25, v25, 0x3

    .line 176
    .line 177
    add-int v25, v20, v25

    .line 178
    .line 179
    and-int v25, v25, v2

    .line 180
    .line 181
    iget-object v0, v1, Lj/y;->b:[Ljava/lang/Object;

    .line 182
    .line 183
    aget-object v0, v0, v25

    .line 184
    .line 185
    invoke-static {v0, v15}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-eqz v0, :cond_3

    .line 190
    .line 191
    goto :goto_5

    .line 192
    :cond_3
    const-wide/16 v25, 0x1

    .line 193
    .line 194
    sub-long v25, v5, v25

    .line 195
    .line 196
    and-long v5, v5, v25

    .line 197
    .line 198
    move-object/from16 v0, p0

    .line 199
    .line 200
    goto :goto_4

    .line 201
    :cond_4
    not-long v5, v3

    .line 202
    const/4 v0, 0x6

    .line 203
    shl-long/2addr v5, v0

    .line 204
    and-long/2addr v3, v5

    .line 205
    and-long v3, v3, v23

    .line 206
    .line 207
    cmp-long v0, v3, v25

    .line 208
    .line 209
    if-eqz v0, :cond_7

    .line 210
    .line 211
    const/16 v25, -0x1

    .line 212
    .line 213
    :goto_5
    if-ltz v25, :cond_6

    .line 214
    .line 215
    iget-object v0, v1, Lj/y;->c:[J

    .line 216
    .line 217
    aget-wide v2, v0, v25

    .line 218
    .line 219
    cmp-long v0, v16, v2

    .line 220
    .line 221
    if-eqz v0, :cond_5

    .line 222
    .line 223
    const/4 v0, 0x0

    .line 224
    return v0

    .line 225
    :cond_5
    const/4 v0, 0x0

    .line 226
    :goto_6
    const/16 v2, 0x8

    .line 227
    .line 228
    goto :goto_7

    .line 229
    :cond_6
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 230
    .line 231
    new-instance v1, Ljava/lang/StringBuilder;

    .line 232
    .line 233
    const-string v2, "There is no key "

    .line 234
    .line 235
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    const-string v2, " in the map"

    .line 242
    .line 243
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    throw v0

    .line 254
    :cond_7
    const/4 v0, 0x0

    .line 255
    add-int/lit8 v18, v18, 0x8

    .line 256
    .line 257
    add-int v20, v20, v18

    .line 258
    .line 259
    and-int v20, v20, v2

    .line 260
    .line 261
    move v4, v0

    .line 262
    move-object v3, v12

    .line 263
    move-object/from16 v5, v21

    .line 264
    .line 265
    move-object/from16 v6, v22

    .line 266
    .line 267
    move-object/from16 v0, p0

    .line 268
    .line 269
    goto/16 :goto_3

    .line 270
    .line 271
    :cond_8
    move-object v12, v3

    .line 272
    move v0, v4

    .line 273
    move-object/from16 v21, v5

    .line 274
    .line 275
    move-object/from16 v22, v6

    .line 276
    .line 277
    goto :goto_6

    .line 278
    :goto_7
    shr-long/2addr v9, v2

    .line 279
    add-int/lit8 v13, v13, 0x1

    .line 280
    .line 281
    move v4, v0

    .line 282
    move-object v3, v12

    .line 283
    move-object/from16 v5, v21

    .line 284
    .line 285
    move-object/from16 v6, v22

    .line 286
    .line 287
    move-object/from16 v0, p0

    .line 288
    .line 289
    move v12, v2

    .line 290
    const/4 v2, 0x1

    .line 291
    goto/16 :goto_1

    .line 292
    .line 293
    :cond_9
    move v0, v4

    .line 294
    move-object/from16 v21, v5

    .line 295
    .line 296
    move-object/from16 v22, v6

    .line 297
    .line 298
    move v2, v12

    .line 299
    move-object v12, v3

    .line 300
    if-ne v11, v2, :cond_a

    .line 301
    .line 302
    goto :goto_8

    .line 303
    :cond_a
    const/4 v0, 0x1

    .line 304
    goto :goto_9

    .line 305
    :cond_b
    move-object v12, v3

    .line 306
    move v0, v4

    .line 307
    move-object/from16 v21, v5

    .line 308
    .line 309
    move-object/from16 v22, v6

    .line 310
    .line 311
    :goto_8
    if-eq v8, v7, :cond_a

    .line 312
    .line 313
    add-int/lit8 v8, v8, 0x1

    .line 314
    .line 315
    move v4, v0

    .line 316
    move-object v3, v12

    .line 317
    move-object/from16 v5, v21

    .line 318
    .line 319
    move-object/from16 v6, v22

    .line 320
    .line 321
    const/4 v2, 0x1

    .line 322
    move-object/from16 v0, p0

    .line 323
    .line 324
    goto/16 :goto_0

    .line 325
    .line 326
    :goto_9
    return v0
.end method

.method public final hashCode()I
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lj/y;->b:[Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, v0, Lj/y;->c:[J

    .line 6
    .line 7
    iget-object v3, v0, Lj/y;->a:[J

    .line 8
    .line 9
    array-length v4, v3

    .line 10
    add-int/lit8 v4, v4, -0x2

    .line 11
    .line 12
    const/4 v5, 0x0

    .line 13
    if-ltz v4, :cond_5

    .line 14
    .line 15
    move v6, v5

    .line 16
    move v7, v6

    .line 17
    :goto_0
    aget-wide v8, v3, v6

    .line 18
    .line 19
    not-long v10, v8

    .line 20
    const/4 v12, 0x7

    .line 21
    shl-long/2addr v10, v12

    .line 22
    and-long/2addr v10, v8

    .line 23
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    and-long/2addr v10, v12

    .line 29
    cmp-long v10, v10, v12

    .line 30
    .line 31
    if-eqz v10, :cond_3

    .line 32
    .line 33
    sub-int v10, v6, v4

    .line 34
    .line 35
    not-int v10, v10

    .line 36
    ushr-int/lit8 v10, v10, 0x1f

    .line 37
    .line 38
    const/16 v11, 0x8

    .line 39
    .line 40
    rsub-int/lit8 v10, v10, 0x8

    .line 41
    .line 42
    move v12, v5

    .line 43
    :goto_1
    if-ge v12, v10, :cond_2

    .line 44
    .line 45
    const-wide/16 v13, 0xff

    .line 46
    .line 47
    and-long/2addr v13, v8

    .line 48
    const-wide/16 v15, 0x80

    .line 49
    .line 50
    cmp-long v13, v13, v15

    .line 51
    .line 52
    if-gez v13, :cond_1

    .line 53
    .line 54
    shl-int/lit8 v13, v6, 0x3

    .line 55
    .line 56
    add-int/2addr v13, v12

    .line 57
    aget-object v14, v1, v13

    .line 58
    .line 59
    aget-wide v15, v2, v13

    .line 60
    .line 61
    if-eqz v14, :cond_0

    .line 62
    .line 63
    invoke-virtual {v14}, Ljava/lang/Object;->hashCode()I

    .line 64
    .line 65
    .line 66
    move-result v13

    .line 67
    goto :goto_2

    .line 68
    :cond_0
    move v13, v5

    .line 69
    :goto_2
    invoke-static/range {v15 .. v16}, Ljava/lang/Long;->hashCode(J)I

    .line 70
    .line 71
    .line 72
    move-result v14

    .line 73
    xor-int/2addr v13, v14

    .line 74
    add-int/2addr v7, v13

    .line 75
    :cond_1
    shr-long/2addr v8, v11

    .line 76
    add-int/lit8 v12, v12, 0x1

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_2
    if-ne v10, v11, :cond_6

    .line 80
    .line 81
    :cond_3
    if-eq v6, v4, :cond_4

    .line 82
    .line 83
    add-int/lit8 v6, v6, 0x1

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_4
    move v5, v7

    .line 87
    :cond_5
    move v7, v5

    .line 88
    :cond_6
    return v7
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "{}"

    .line 2
    .line 3
    return-object v0
.end method
