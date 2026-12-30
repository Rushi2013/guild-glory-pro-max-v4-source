.class public final Lw/H;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:I

.field public final synthetic g:Lz0/G;


# direct methods
.method public constructor <init>(IILz0/G;)V
    .locals 0

    .line 1
    iput p1, p0, Lw/H;->e:I

    .line 2
    .line 3
    iput p2, p0, Lw/H;->f:I

    .line 4
    .line 5
    iput-object p3, p0, Lw/H;->g:Lz0/G;

    .line 6
    .line 7
    const/4 p1, 0x3

    .line 8
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS/q;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, LG/p;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    const v2, 0x1855405a

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, v2}, LG/p;->U(I)V

    .line 22
    .line 23
    .line 24
    iget v2, v0, Lw/H;->e:I

    .line 25
    .line 26
    iget v3, v0, Lw/H;->f:I

    .line 27
    .line 28
    invoke-static {v2, v3}, Lw/N;->s(II)V

    .line 29
    .line 30
    .line 31
    const v4, 0x7fffffff

    .line 32
    .line 33
    .line 34
    const/4 v5, 0x0

    .line 35
    const/4 v6, 0x1

    .line 36
    if-ne v2, v6, :cond_0

    .line 37
    .line 38
    if-ne v3, v4, :cond_0

    .line 39
    .line 40
    sget-object v2, LS/n;->a:LS/n;

    .line 41
    .line 42
    invoke-virtual {v1, v5}, LG/p;->p(Z)V

    .line 43
    .line 44
    .line 45
    goto/16 :goto_6

    .line 46
    .line 47
    :cond_0
    sget-object v7, Lr0/m0;->f:LG/T0;

    .line 48
    .line 49
    invoke-virtual {v1, v7}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    check-cast v7, LL0/b;

    .line 54
    .line 55
    sget-object v8, Lr0/m0;->i:LG/T0;

    .line 56
    .line 57
    invoke-virtual {v1, v8}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v8

    .line 61
    check-cast v8, LE0/e;

    .line 62
    .line 63
    sget-object v9, Lr0/m0;->l:LG/T0;

    .line 64
    .line 65
    invoke-virtual {v1, v9}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v9

    .line 69
    check-cast v9, LL0/k;

    .line 70
    .line 71
    iget-object v10, v0, Lw/H;->g:Lz0/G;

    .line 72
    .line 73
    invoke-virtual {v1, v10}, LG/p;->f(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v11

    .line 77
    invoke-virtual {v1, v9}, LG/p;->f(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v12

    .line 81
    or-int/2addr v11, v12

    .line 82
    invoke-virtual {v1}, LG/p;->K()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v12

    .line 86
    sget-object v13, LG/l;->a:LG/W;

    .line 87
    .line 88
    if-nez v11, :cond_1

    .line 89
    .line 90
    if-ne v12, v13, :cond_2

    .line 91
    .line 92
    :cond_1
    invoke-static {v10, v9}, LY/h;->E(Lz0/G;LL0/k;)Lz0/G;

    .line 93
    .line 94
    .line 95
    move-result-object v12

    .line 96
    invoke-virtual {v1, v12}, LG/p;->e0(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_2
    check-cast v12, Lz0/G;

    .line 100
    .line 101
    invoke-virtual {v1, v8}, LG/p;->f(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v11

    .line 105
    invoke-virtual {v1, v12}, LG/p;->f(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v14

    .line 109
    or-int/2addr v11, v14

    .line 110
    invoke-virtual {v1}, LG/p;->K()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v14

    .line 114
    if-nez v11, :cond_3

    .line 115
    .line 116
    if-ne v14, v13, :cond_7

    .line 117
    .line 118
    :cond_3
    iget-object v11, v12, Lz0/G;->a:Lz0/z;

    .line 119
    .line 120
    iget-object v14, v11, Lz0/z;->f:LE0/r;

    .line 121
    .line 122
    iget-object v15, v11, Lz0/z;->c:LE0/l;

    .line 123
    .line 124
    if-nez v15, :cond_4

    .line 125
    .line 126
    sget-object v15, LE0/l;->f:LE0/l;

    .line 127
    .line 128
    :cond_4
    iget-object v5, v11, Lz0/z;->d:LE0/j;

    .line 129
    .line 130
    if-eqz v5, :cond_5

    .line 131
    .line 132
    iget v5, v5, LE0/j;->a:I

    .line 133
    .line 134
    goto :goto_0

    .line 135
    :cond_5
    const/4 v5, 0x0

    .line 136
    :goto_0
    iget-object v11, v11, Lz0/z;->e:LE0/k;

    .line 137
    .line 138
    if-eqz v11, :cond_6

    .line 139
    .line 140
    iget v11, v11, LE0/k;->a:I

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_6
    move v11, v6

    .line 144
    :goto_1
    move-object v4, v8

    .line 145
    check-cast v4, LE0/f;

    .line 146
    .line 147
    invoke-virtual {v4, v14, v15, v5, v11}, LE0/f;->b(LE0/r;LE0/l;II)LE0/t;

    .line 148
    .line 149
    .line 150
    move-result-object v14

    .line 151
    invoke-virtual {v1, v14}, LG/p;->e0(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    :cond_7
    check-cast v14, LG/S0;

    .line 155
    .line 156
    invoke-interface {v14}, LG/S0;->getValue()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    invoke-virtual {v1, v7}, LG/p;->f(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    invoke-virtual {v1, v8}, LG/p;->f(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v11

    .line 168
    or-int/2addr v5, v11

    .line 169
    invoke-virtual {v1, v10}, LG/p;->f(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v11

    .line 173
    or-int/2addr v5, v11

    .line 174
    invoke-virtual {v1, v9}, LG/p;->f(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v11

    .line 178
    or-int/2addr v5, v11

    .line 179
    invoke-virtual {v1, v4}, LG/p;->f(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v4

    .line 183
    or-int/2addr v4, v5

    .line 184
    invoke-virtual {v1}, LG/p;->K()Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v5

    .line 188
    const-wide v15, 0xffffffffL

    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    if-nez v4, :cond_8

    .line 194
    .line 195
    if-ne v5, v13, :cond_9

    .line 196
    .line 197
    :cond_8
    sget-object v4, Lw/c0;->a:Ljava/lang/String;

    .line 198
    .line 199
    invoke-static {v12, v7, v8, v4, v6}, Lw/c0;->a(Lz0/G;LL0/b;LE0/e;Ljava/lang/String;I)J

    .line 200
    .line 201
    .line 202
    move-result-wide v4

    .line 203
    and-long/2addr v4, v15

    .line 204
    long-to-int v4, v4

    .line 205
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    invoke-virtual {v1, v5}, LG/p;->e0(Ljava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    :cond_9
    check-cast v5, Ljava/lang/Number;

    .line 213
    .line 214
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 215
    .line 216
    .line 217
    move-result v4

    .line 218
    invoke-interface {v14}, LG/S0;->getValue()Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v5

    .line 222
    invoke-virtual {v1, v7}, LG/p;->f(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v11

    .line 226
    invoke-virtual {v1, v8}, LG/p;->f(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v14

    .line 230
    or-int/2addr v11, v14

    .line 231
    invoke-virtual {v1, v10}, LG/p;->f(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v10

    .line 235
    or-int/2addr v10, v11

    .line 236
    invoke-virtual {v1, v9}, LG/p;->f(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v9

    .line 240
    or-int/2addr v9, v10

    .line 241
    invoke-virtual {v1, v5}, LG/p;->f(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    move-result v5

    .line 245
    or-int/2addr v5, v9

    .line 246
    invoke-virtual {v1}, LG/p;->K()Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v9

    .line 250
    if-nez v5, :cond_a

    .line 251
    .line 252
    if-ne v9, v13, :cond_b

    .line 253
    .line 254
    :cond_a
    new-instance v5, Ljava/lang/StringBuilder;

    .line 255
    .line 256
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 257
    .line 258
    .line 259
    sget-object v9, Lw/c0;->a:Ljava/lang/String;

    .line 260
    .line 261
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    const/16 v10, 0xa

    .line 265
    .line 266
    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v5

    .line 276
    const/4 v9, 0x2

    .line 277
    invoke-static {v12, v7, v8, v5, v9}, Lw/c0;->a(Lz0/G;LL0/b;LE0/e;Ljava/lang/String;I)J

    .line 278
    .line 279
    .line 280
    move-result-wide v8

    .line 281
    and-long/2addr v8, v15

    .line 282
    long-to-int v5, v8

    .line 283
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 284
    .line 285
    .line 286
    move-result-object v9

    .line 287
    invoke-virtual {v1, v9}, LG/p;->e0(Ljava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    :cond_b
    check-cast v9, Ljava/lang/Number;

    .line 291
    .line 292
    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    .line 293
    .line 294
    .line 295
    move-result v5

    .line 296
    sub-int/2addr v5, v4

    .line 297
    const/4 v8, 0x0

    .line 298
    if-ne v2, v6, :cond_c

    .line 299
    .line 300
    move-object v2, v8

    .line 301
    :goto_2
    const v9, 0x7fffffff

    .line 302
    .line 303
    .line 304
    goto :goto_3

    .line 305
    :cond_c
    sub-int/2addr v2, v6

    .line 306
    mul-int/2addr v2, v5

    .line 307
    add-int/2addr v2, v4

    .line 308
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 309
    .line 310
    .line 311
    move-result-object v2

    .line 312
    goto :goto_2

    .line 313
    :goto_3
    if-ne v3, v9, :cond_d

    .line 314
    .line 315
    goto :goto_4

    .line 316
    :cond_d
    sub-int/2addr v3, v6

    .line 317
    mul-int/2addr v3, v5

    .line 318
    add-int/2addr v3, v4

    .line 319
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 320
    .line 321
    .line 322
    move-result-object v8

    .line 323
    :goto_4
    const/high16 v3, 0x7fc00000    # Float.NaN

    .line 324
    .line 325
    if-eqz v2, :cond_e

    .line 326
    .line 327
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 328
    .line 329
    .line 330
    move-result v2

    .line 331
    invoke-interface {v7, v2}, LL0/b;->d0(I)F

    .line 332
    .line 333
    .line 334
    move-result v2

    .line 335
    goto :goto_5

    .line 336
    :cond_e
    move v2, v3

    .line 337
    :goto_5
    if-eqz v8, :cond_f

    .line 338
    .line 339
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 340
    .line 341
    .line 342
    move-result v3

    .line 343
    invoke-interface {v7, v3}, LL0/b;->d0(I)F

    .line 344
    .line 345
    .line 346
    move-result v3

    .line 347
    :cond_f
    invoke-static {v2, v3}, Landroidx/compose/foundation/layout/b;->g(FF)LS/q;

    .line 348
    .line 349
    .line 350
    move-result-object v2

    .line 351
    const/4 v3, 0x0

    .line 352
    invoke-virtual {v1, v3}, LG/p;->p(Z)V

    .line 353
    .line 354
    .line 355
    :goto_6
    return-object v2
.end method
