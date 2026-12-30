.class public final Ll/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo0/E;


# instance fields
.field public final a:Ll/m;


# direct methods
.method public constructor <init>(Ll/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll/h;->a:Ll/m;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lo0/m;Ljava/util/List;I)I
    .locals 5

    .line 1
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lo0/D;

    .line 15
    .line 16
    invoke-interface {p1, p3}, Lo0/D;->N(I)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p2}, Ls1/m;->G(Ljava/util/List;)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const/4 v2, 0x1

    .line 29
    if-gt v2, v1, :cond_2

    .line 30
    .line 31
    :goto_0
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Lo0/D;

    .line 36
    .line 37
    invoke-interface {v3, p3}, Lo0/D;->N(I)I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3, p1}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-lez v4, :cond_1

    .line 50
    .line 51
    move-object p1, v3

    .line 52
    :cond_1
    if-eq v2, v1, :cond_2

    .line 53
    .line 54
    add-int/lit8 v2, v2, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    :goto_1
    if-eqz p1, :cond_3

    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    :cond_3
    return v0
.end method

.method public final c(Lo0/G;Ljava/util/List;J)Lo0/F;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-wide/from16 v2, p3

    .line 6
    .line 7
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v4

    .line 11
    new-array v5, v4, [Lo0/M;

    .line 12
    .line 13
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    const-wide/16 v7, 0x0

    .line 18
    .line 19
    const/4 v9, 0x0

    .line 20
    move v10, v9

    .line 21
    :goto_0
    const/4 v11, 0x1

    .line 22
    const/4 v12, 0x0

    .line 23
    if-ge v10, v6, :cond_2

    .line 24
    .line 25
    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v13

    .line 29
    check-cast v13, Lo0/D;

    .line 30
    .line 31
    invoke-interface {v13}, Lo0/D;->t()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v14

    .line 35
    instance-of v15, v14, Ll/j;

    .line 36
    .line 37
    if-eqz v15, :cond_0

    .line 38
    .line 39
    move-object v12, v14

    .line 40
    check-cast v12, Ll/j;

    .line 41
    .line 42
    :cond_0
    if-eqz v12, :cond_1

    .line 43
    .line 44
    iget-object v12, v12, Ll/j;->a:LG/j0;

    .line 45
    .line 46
    invoke-virtual {v12}, LG/j0;->getValue()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v12

    .line 50
    check-cast v12, Ljava/lang/Boolean;

    .line 51
    .line 52
    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    .line 53
    .line 54
    .line 55
    move-result v12

    .line 56
    if-ne v12, v11, :cond_1

    .line 57
    .line 58
    invoke-interface {v13, v2, v3}, Lo0/D;->a(J)Lo0/M;

    .line 59
    .line 60
    .line 61
    move-result-object v7

    .line 62
    iget v8, v7, Lo0/M;->d:I

    .line 63
    .line 64
    iget v11, v7, Lo0/M;->e:I

    .line 65
    .line 66
    invoke-static {v8, v11}, Li0/c;->c(II)J

    .line 67
    .line 68
    .line 69
    move-result-wide v11

    .line 70
    aput-object v7, v5, v10

    .line 71
    .line 72
    move-wide v7, v11

    .line 73
    :cond_1
    add-int/lit8 v10, v10, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    move v10, v9

    .line 81
    :goto_1
    if-ge v10, v6, :cond_4

    .line 82
    .line 83
    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v13

    .line 87
    check-cast v13, Lo0/D;

    .line 88
    .line 89
    aget-object v14, v5, v10

    .line 90
    .line 91
    if-nez v14, :cond_3

    .line 92
    .line 93
    invoke-interface {v13, v2, v3}, Lo0/D;->a(J)Lo0/M;

    .line 94
    .line 95
    .line 96
    move-result-object v13

    .line 97
    aput-object v13, v5, v10

    .line 98
    .line 99
    :cond_3
    add-int/lit8 v10, v10, 0x1

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_4
    invoke-interface/range {p1 .. p1}, Lo0/m;->A()Z

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    if-eqz v1, :cond_5

    .line 107
    .line 108
    const/16 v1, 0x20

    .line 109
    .line 110
    shr-long v1, v7, v1

    .line 111
    .line 112
    long-to-int v1, v1

    .line 113
    goto/16 :goto_8

    .line 114
    .line 115
    :cond_5
    if-nez v4, :cond_6

    .line 116
    .line 117
    move-object v1, v12

    .line 118
    goto :goto_7

    .line 119
    :cond_6
    aget-object v1, v5, v9

    .line 120
    .line 121
    add-int/lit8 v2, v4, -0x1

    .line 122
    .line 123
    if-nez v2, :cond_7

    .line 124
    .line 125
    goto :goto_7

    .line 126
    :cond_7
    if-eqz v1, :cond_8

    .line 127
    .line 128
    iget v3, v1, Lo0/M;->d:I

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_8
    move v3, v9

    .line 132
    :goto_2
    new-instance v6, LI1/d;

    .line 133
    .line 134
    invoke-direct {v6, v11, v2, v11}, LI1/b;-><init>(III)V

    .line 135
    .line 136
    .line 137
    iget v2, v6, LI1/b;->e:I

    .line 138
    .line 139
    if-gt v11, v2, :cond_9

    .line 140
    .line 141
    move v6, v11

    .line 142
    goto :goto_3

    .line 143
    :cond_9
    move v6, v9

    .line 144
    :goto_3
    if-eqz v6, :cond_a

    .line 145
    .line 146
    move v10, v11

    .line 147
    goto :goto_4

    .line 148
    :cond_a
    move v10, v2

    .line 149
    :goto_4
    if-eqz v6, :cond_f

    .line 150
    .line 151
    if-ne v10, v2, :cond_c

    .line 152
    .line 153
    if-eqz v6, :cond_b

    .line 154
    .line 155
    move v6, v9

    .line 156
    move v13, v10

    .line 157
    goto :goto_5

    .line 158
    :cond_b
    new-instance v1, Ljava/util/NoSuchElementException;

    .line 159
    .line 160
    invoke-direct {v1}, Ljava/util/NoSuchElementException;-><init>()V

    .line 161
    .line 162
    .line 163
    throw v1

    .line 164
    :cond_c
    add-int/lit8 v13, v10, 0x1

    .line 165
    .line 166
    :goto_5
    aget-object v10, v5, v10

    .line 167
    .line 168
    if-eqz v10, :cond_d

    .line 169
    .line 170
    iget v14, v10, Lo0/M;->d:I

    .line 171
    .line 172
    goto :goto_6

    .line 173
    :cond_d
    move v14, v9

    .line 174
    :goto_6
    if-ge v3, v14, :cond_e

    .line 175
    .line 176
    move-object v1, v10

    .line 177
    move v10, v13

    .line 178
    move v3, v14

    .line 179
    goto :goto_4

    .line 180
    :cond_e
    move v10, v13

    .line 181
    goto :goto_4

    .line 182
    :cond_f
    :goto_7
    if-eqz v1, :cond_10

    .line 183
    .line 184
    iget v1, v1, Lo0/M;->d:I

    .line 185
    .line 186
    goto :goto_8

    .line 187
    :cond_10
    move v1, v9

    .line 188
    :goto_8
    invoke-interface/range {p1 .. p1}, Lo0/m;->A()Z

    .line 189
    .line 190
    .line 191
    move-result v2

    .line 192
    if-eqz v2, :cond_11

    .line 193
    .line 194
    const-wide v2, 0xffffffffL

    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    and-long/2addr v2, v7

    .line 200
    long-to-int v9, v2

    .line 201
    goto :goto_f

    .line 202
    :cond_11
    if-nez v4, :cond_12

    .line 203
    .line 204
    goto :goto_e

    .line 205
    :cond_12
    aget-object v12, v5, v9

    .line 206
    .line 207
    sub-int/2addr v4, v11

    .line 208
    if-nez v4, :cond_13

    .line 209
    .line 210
    goto :goto_e

    .line 211
    :cond_13
    if-eqz v12, :cond_14

    .line 212
    .line 213
    iget v2, v12, Lo0/M;->e:I

    .line 214
    .line 215
    goto :goto_9

    .line 216
    :cond_14
    move v2, v9

    .line 217
    :goto_9
    new-instance v3, LI1/d;

    .line 218
    .line 219
    invoke-direct {v3, v11, v4, v11}, LI1/b;-><init>(III)V

    .line 220
    .line 221
    .line 222
    iget v3, v3, LI1/b;->e:I

    .line 223
    .line 224
    if-gt v11, v3, :cond_15

    .line 225
    .line 226
    move v4, v11

    .line 227
    goto :goto_a

    .line 228
    :cond_15
    move v4, v9

    .line 229
    :goto_a
    if-eqz v4, :cond_16

    .line 230
    .line 231
    goto :goto_b

    .line 232
    :cond_16
    move v11, v3

    .line 233
    :cond_17
    :goto_b
    if-eqz v4, :cond_1b

    .line 234
    .line 235
    if-ne v11, v3, :cond_19

    .line 236
    .line 237
    if-eqz v4, :cond_18

    .line 238
    .line 239
    move v4, v9

    .line 240
    move v6, v11

    .line 241
    goto :goto_c

    .line 242
    :cond_18
    new-instance v1, Ljava/util/NoSuchElementException;

    .line 243
    .line 244
    invoke-direct {v1}, Ljava/util/NoSuchElementException;-><init>()V

    .line 245
    .line 246
    .line 247
    throw v1

    .line 248
    :cond_19
    add-int/lit8 v6, v11, 0x1

    .line 249
    .line 250
    :goto_c
    aget-object v7, v5, v11

    .line 251
    .line 252
    if-eqz v7, :cond_1a

    .line 253
    .line 254
    iget v8, v7, Lo0/M;->e:I

    .line 255
    .line 256
    goto :goto_d

    .line 257
    :cond_1a
    move v8, v9

    .line 258
    :goto_d
    move v11, v6

    .line 259
    if-ge v2, v8, :cond_17

    .line 260
    .line 261
    move-object v12, v7

    .line 262
    move v2, v8

    .line 263
    goto :goto_b

    .line 264
    :cond_1b
    :goto_e
    if-eqz v12, :cond_1c

    .line 265
    .line 266
    iget v9, v12, Lo0/M;->e:I

    .line 267
    .line 268
    :cond_1c
    :goto_f
    invoke-interface/range {p1 .. p1}, Lo0/m;->A()Z

    .line 269
    .line 270
    .line 271
    move-result v2

    .line 272
    if-nez v2, :cond_1d

    .line 273
    .line 274
    invoke-static {v1, v9}, Li0/c;->c(II)J

    .line 275
    .line 276
    .line 277
    move-result-wide v2

    .line 278
    iget-object v4, v0, Ll/h;->a:Ll/m;

    .line 279
    .line 280
    new-instance v6, LL0/j;

    .line 281
    .line 282
    invoke-direct {v6, v2, v3}, LL0/j;-><init>(J)V

    .line 283
    .line 284
    .line 285
    iget-object v2, v4, Ll/m;->c:LG/j0;

    .line 286
    .line 287
    invoke-virtual {v2, v6}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    :cond_1d
    new-instance v2, Ll/g;

    .line 291
    .line 292
    invoke-direct {v2, v5, v0, v1, v9}, Ll/g;-><init>([Lo0/M;Ll/h;II)V

    .line 293
    .line 294
    .line 295
    sget-object v3, Ls1/u;->d:Ls1/u;

    .line 296
    .line 297
    move-object/from16 v4, p1

    .line 298
    .line 299
    invoke-interface {v4, v1, v9, v3, v2}, Lo0/G;->s(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lo0/F;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    return-object v1
.end method

.method public final f(Lo0/m;Ljava/util/List;I)I
    .locals 5

    .line 1
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lo0/D;

    .line 15
    .line 16
    invoke-interface {p1, p3}, Lo0/D;->c(I)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p2}, Ls1/m;->G(Ljava/util/List;)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const/4 v2, 0x1

    .line 29
    if-gt v2, v1, :cond_2

    .line 30
    .line 31
    :goto_0
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Lo0/D;

    .line 36
    .line 37
    invoke-interface {v3, p3}, Lo0/D;->c(I)I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3, p1}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-lez v4, :cond_1

    .line 50
    .line 51
    move-object p1, v3

    .line 52
    :cond_1
    if-eq v2, v1, :cond_2

    .line 53
    .line 54
    add-int/lit8 v2, v2, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    :goto_1
    if-eqz p1, :cond_3

    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    :cond_3
    return v0
.end method

.method public final g(Lo0/m;Ljava/util/List;I)I
    .locals 5

    .line 1
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lo0/D;

    .line 15
    .line 16
    invoke-interface {p1, p3}, Lo0/D;->R(I)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p2}, Ls1/m;->G(Ljava/util/List;)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const/4 v2, 0x1

    .line 29
    if-gt v2, v1, :cond_2

    .line 30
    .line 31
    :goto_0
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Lo0/D;

    .line 36
    .line 37
    invoke-interface {v3, p3}, Lo0/D;->R(I)I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3, p1}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-lez v4, :cond_1

    .line 50
    .line 51
    move-object p1, v3

    .line 52
    :cond_1
    if-eq v2, v1, :cond_2

    .line 53
    .line 54
    add-int/lit8 v2, v2, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    :goto_1
    if-eqz p1, :cond_3

    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    :cond_3
    return v0
.end method

.method public final h(Lo0/m;Ljava/util/List;I)I
    .locals 5

    .line 1
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lo0/D;

    .line 15
    .line 16
    invoke-interface {p1, p3}, Lo0/D;->Q(I)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p2}, Ls1/m;->G(Ljava/util/List;)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const/4 v2, 0x1

    .line 29
    if-gt v2, v1, :cond_2

    .line 30
    .line 31
    :goto_0
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Lo0/D;

    .line 36
    .line 37
    invoke-interface {v3, p3}, Lo0/D;->Q(I)I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3, p1}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-lez v4, :cond_1

    .line 50
    .line 51
    move-object p1, v3

    .line 52
    :cond_1
    if-eq v2, v1, :cond_2

    .line 53
    .line 54
    add-int/lit8 v2, v2, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    :goto_1
    if-eqz p1, :cond_3

    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    :cond_3
    return v0
.end method
