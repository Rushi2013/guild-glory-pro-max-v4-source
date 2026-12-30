.class public abstract Lm/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lm/k;

.field public static final b:Lm/l;

.field public static final c:Lm/m;

.field public static final d:Lm/n;

.field public static final e:Lm/k;

.field public static final f:Lm/l;

.field public static final g:Lm/m;

.field public static final h:Lm/n;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lm/k;

    .line 2
    .line 3
    const/high16 v1, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lm/k;-><init>(F)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lm/e;->a:Lm/k;

    .line 9
    .line 10
    new-instance v0, Lm/l;

    .line 11
    .line 12
    invoke-direct {v0, v1, v1}, Lm/l;-><init>(FF)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lm/e;->b:Lm/l;

    .line 16
    .line 17
    new-instance v0, Lm/m;

    .line 18
    .line 19
    invoke-direct {v0, v1, v1, v1}, Lm/m;-><init>(FFF)V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lm/e;->c:Lm/m;

    .line 23
    .line 24
    new-instance v0, Lm/n;

    .line 25
    .line 26
    invoke-direct {v0, v1, v1, v1, v1}, Lm/n;-><init>(FFFF)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lm/e;->d:Lm/n;

    .line 30
    .line 31
    new-instance v0, Lm/k;

    .line 32
    .line 33
    const/high16 v1, -0x800000    # Float.NEGATIVE_INFINITY

    .line 34
    .line 35
    invoke-direct {v0, v1}, Lm/k;-><init>(F)V

    .line 36
    .line 37
    .line 38
    sput-object v0, Lm/e;->e:Lm/k;

    .line 39
    .line 40
    new-instance v0, Lm/l;

    .line 41
    .line 42
    invoke-direct {v0, v1, v1}, Lm/l;-><init>(FF)V

    .line 43
    .line 44
    .line 45
    sput-object v0, Lm/e;->f:Lm/l;

    .line 46
    .line 47
    new-instance v0, Lm/m;

    .line 48
    .line 49
    invoke-direct {v0, v1, v1, v1}, Lm/m;-><init>(FFF)V

    .line 50
    .line 51
    .line 52
    sput-object v0, Lm/e;->g:Lm/m;

    .line 53
    .line 54
    new-instance v0, Lm/n;

    .line 55
    .line 56
    invoke-direct {v0, v1, v1, v1, v1}, Lm/n;-><init>(FFFF)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lm/e;->h:Lm/n;

    .line 60
    .line 61
    return-void
.end method

.method public static a()Lm/d;
    .locals 5

    .line 1
    new-instance v0, Lm/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    sget-object v2, Lm/n0;->a:Ly/s;

    .line 9
    .line 10
    const v3, 0x3c23d70a    # 0.01f

    .line 11
    .line 12
    .line 13
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    const/16 v4, 0x8

    .line 18
    .line 19
    invoke-direct {v0, v1, v2, v3, v4}, Lm/d;-><init>(Ljava/lang/Object;Ly/s;Ljava/lang/Object;I)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public static final b(Lm/j;Lm/f;JLkotlin/jvm/functions/Function1;Lv1/d;)Ljava/lang/Object;
    .locals 26

    .line 1
    move-object/from16 v9, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v1, p5

    .line 6
    .line 7
    instance-of v2, v1, Lm/U;

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    move-object v2, v1

    .line 12
    check-cast v2, Lm/U;

    .line 13
    .line 14
    iget v3, v2, Lm/U;->l:I

    .line 15
    .line 16
    const/high16 v4, -0x80000000

    .line 17
    .line 18
    and-int v5, v3, v4

    .line 19
    .line 20
    if-eqz v5, :cond_0

    .line 21
    .line 22
    sub-int/2addr v3, v4

    .line 23
    iput v3, v2, Lm/U;->l:I

    .line 24
    .line 25
    :goto_0
    move-object v10, v2

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    new-instance v2, Lm/U;

    .line 28
    .line 29
    invoke-direct {v2, v1}, Lx1/c;-><init>(Lv1/d;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :goto_1
    iget-object v1, v10, Lm/U;->k:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v11, Lw1/a;->d:Lw1/a;

    .line 36
    .line 37
    iget v2, v10, Lm/U;->l:I

    .line 38
    .line 39
    sget-object v12, Lr0/w0;->d:Lr0/w0;

    .line 40
    .line 41
    const/4 v13, 0x2

    .line 42
    const/4 v14, 0x1

    .line 43
    if-eqz v2, :cond_3

    .line 44
    .line 45
    if-eq v2, v14, :cond_2

    .line 46
    .line 47
    if-ne v2, v13, :cond_1

    .line 48
    .line 49
    iget-object v2, v10, Lm/U;->j:LD1/t;

    .line 50
    .line 51
    iget-object v0, v10, Lm/U;->i:Lkotlin/jvm/functions/Function1;

    .line 52
    .line 53
    iget-object v3, v10, Lm/U;->h:Lm/f;

    .line 54
    .line 55
    iget-object v4, v10, Lm/U;->g:Lm/j;

    .line 56
    .line 57
    :try_start_0
    invoke-static {v1}, LY/d;->o0(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    .line 59
    .line 60
    move-object v8, v0

    .line 61
    move-object v0, v3

    .line 62
    move v5, v13

    .line 63
    goto/16 :goto_4

    .line 64
    .line 65
    :catch_0
    move-exception v0

    .line 66
    move-object v9, v4

    .line 67
    goto/16 :goto_7

    .line 68
    .line 69
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 70
    .line 71
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 72
    .line 73
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw v0

    .line 77
    :cond_2
    iget-object v2, v10, Lm/U;->j:LD1/t;

    .line 78
    .line 79
    iget-object v0, v10, Lm/U;->i:Lkotlin/jvm/functions/Function1;

    .line 80
    .line 81
    iget-object v3, v10, Lm/U;->h:Lm/f;

    .line 82
    .line 83
    iget-object v4, v10, Lm/U;->g:Lm/j;

    .line 84
    .line 85
    :try_start_1
    invoke-static {v1}, LY/d;->o0(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    .line 86
    .line 87
    .line 88
    move-object v8, v0

    .line 89
    move-object v0, v3

    .line 90
    goto/16 :goto_4

    .line 91
    .line 92
    :cond_3
    invoke-static {v1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    const-wide/16 v1, 0x0

    .line 96
    .line 97
    invoke-interface {v0, v1, v2}, Lm/f;->b(J)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v16

    .line 101
    invoke-interface {v0, v1, v2}, Lm/f;->g(J)Lm/o;

    .line 102
    .line 103
    .line 104
    move-result-object v18

    .line 105
    new-instance v15, LD1/t;

    .line 106
    .line 107
    invoke-direct {v15}, Ljava/lang/Object;-><init>()V

    .line 108
    .line 109
    .line 110
    const-wide/high16 v1, -0x8000000000000000L

    .line 111
    .line 112
    cmp-long v1, p2, v1

    .line 113
    .line 114
    iget-object v8, v10, Lx1/c;->e:Lv1/i;

    .line 115
    .line 116
    if-nez v1, :cond_7

    .line 117
    .line 118
    :try_start_2
    invoke-static {v8}, LD1/i;->b(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    invoke-static {v8}, Lm/e;->h(Lv1/i;)F

    .line 122
    .line 123
    .line 124
    move-result v7

    .line 125
    new-instance v6, Lm/V;

    .line 126
    .line 127
    move-object v1, v6

    .line 128
    move-object v2, v15

    .line 129
    move-object/from16 v3, v16

    .line 130
    .line 131
    move-object/from16 v4, p1

    .line 132
    .line 133
    move-object/from16 v5, v18

    .line 134
    .line 135
    move-object v13, v6

    .line 136
    move-object/from16 v6, p0

    .line 137
    .line 138
    move-object/from16 v25, v8

    .line 139
    .line 140
    move-object/from16 v8, p4

    .line 141
    .line 142
    invoke-direct/range {v1 .. v8}, Lm/V;-><init>(LD1/t;Ljava/lang/Object;Lm/f;Lm/o;Lm/j;FLkotlin/jvm/functions/Function1;)V

    .line 143
    .line 144
    .line 145
    iput-object v9, v10, Lm/U;->g:Lm/j;

    .line 146
    .line 147
    iput-object v0, v10, Lm/U;->h:Lm/f;

    .line 148
    .line 149
    move-object/from16 v8, p4

    .line 150
    .line 151
    iput-object v8, v10, Lm/U;->i:Lkotlin/jvm/functions/Function1;

    .line 152
    .line 153
    iput-object v15, v10, Lm/U;->j:LD1/t;

    .line 154
    .line 155
    iput v14, v10, Lm/U;->l:I

    .line 156
    .line 157
    invoke-interface/range {p1 .. p1}, Lm/f;->a()Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-eqz v1, :cond_5

    .line 162
    .line 163
    invoke-virtual {v10}, Lx1/c;->l()Lv1/i;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-interface {v1, v12}, Lv1/i;->j(Lv1/h;)Lv1/g;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    if-nez v1, :cond_4

    .line 172
    .line 173
    invoke-virtual {v10}, Lx1/c;->l()Lv1/i;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-static {v1}, LG/d;->E(Lv1/i;)LG/X;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-interface {v1, v13, v10}, LG/X;->v(Lkotlin/jvm/functions/Function1;Lx1/c;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    goto :goto_2

    .line 186
    :cond_4
    new-instance v0, Ljava/lang/ClassCastException;

    .line 187
    .line 188
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 189
    .line 190
    .line 191
    throw v0

    .line 192
    :cond_5
    new-instance v1, LG/Y;

    .line 193
    .line 194
    const/4 v2, 0x2

    .line 195
    invoke-direct {v1, v2, v13}, LG/Y;-><init>(ILkotlin/jvm/functions/Function1;)V

    .line 196
    .line 197
    .line 198
    invoke-static/range {v25 .. v25}, LD1/i;->b(Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    invoke-static/range {v25 .. v25}, LG/d;->E(Lv1/i;)LG/X;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    invoke-interface {v2, v1, v10}, LG/X;->v(Lkotlin/jvm/functions/Function1;Lx1/c;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v1
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1

    .line 209
    :goto_2
    if-ne v1, v11, :cond_6

    .line 210
    .line 211
    return-object v11

    .line 212
    :cond_6
    move-object v4, v9

    .line 213
    move-object v2, v15

    .line 214
    goto :goto_4

    .line 215
    :goto_3
    move-object v2, v15

    .line 216
    goto/16 :goto_7

    .line 217
    .line 218
    :catch_1
    move-exception v0

    .line 219
    goto :goto_3

    .line 220
    :cond_7
    move-object/from16 v25, v8

    .line 221
    .line 222
    move-object/from16 v8, p4

    .line 223
    .line 224
    :try_start_3
    new-instance v13, Lm/h;

    .line 225
    .line 226
    invoke-interface/range {p1 .. p1}, Lm/f;->d()Ly/s;

    .line 227
    .line 228
    .line 229
    move-result-object v17

    .line 230
    invoke-interface/range {p1 .. p1}, Lm/f;->e()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v21

    .line 234
    new-instance v1, LA/I;

    .line 235
    .line 236
    const/4 v2, 0x2

    .line 237
    invoke-direct {v1, v9, v2}, LA/I;-><init>(Lm/j;I)V
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_3

    .line 238
    .line 239
    .line 240
    move-object v14, v15

    .line 241
    move-object v15, v13

    .line 242
    move-wide/from16 v19, p2

    .line 243
    .line 244
    move-wide/from16 v22, p2

    .line 245
    .line 246
    move-object/from16 v24, v1

    .line 247
    .line 248
    :try_start_4
    invoke-direct/range {v15 .. v24}, Lm/h;-><init>(Ljava/lang/Object;Ly/s;Lm/o;JLjava/lang/Object;JLkotlin/jvm/functions/Function0;)V

    .line 249
    .line 250
    .line 251
    invoke-static/range {v25 .. v25}, LD1/i;->b(Ljava/lang/Object;)V

    .line 252
    .line 253
    .line 254
    invoke-static/range {v25 .. v25}, Lm/e;->h(Lv1/i;)F

    .line 255
    .line 256
    .line 257
    move-result v4

    .line 258
    move-object v1, v13

    .line 259
    move-wide/from16 v2, p2

    .line 260
    .line 261
    move-object/from16 v5, p1

    .line 262
    .line 263
    move-object/from16 v6, p0

    .line 264
    .line 265
    move-object/from16 v7, p4

    .line 266
    .line 267
    invoke-static/range {v1 .. v7}, Lm/e;->g(Lm/h;JFLm/f;Lm/j;Lkotlin/jvm/functions/Function1;)V

    .line 268
    .line 269
    .line 270
    iput-object v13, v14, LD1/t;->d:Ljava/lang/Object;
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_2

    .line 271
    .line 272
    move-object v4, v9

    .line 273
    move-object v2, v14

    .line 274
    :cond_8
    :goto_4
    :try_start_5
    iget-object v1, v10, Lx1/c;->e:Lv1/i;

    .line 275
    .line 276
    iget-object v3, v2, LD1/t;->d:Ljava/lang/Object;

    .line 277
    .line 278
    invoke-static {v3}, LD1/i;->b(Ljava/lang/Object;)V

    .line 279
    .line 280
    .line 281
    check-cast v3, Lm/h;

    .line 282
    .line 283
    iget-object v3, v3, Lm/h;->i:LG/j0;

    .line 284
    .line 285
    invoke-virtual {v3}, LG/j0;->getValue()Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    check-cast v3, Ljava/lang/Boolean;

    .line 290
    .line 291
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 292
    .line 293
    .line 294
    move-result v3

    .line 295
    if-eqz v3, :cond_b

    .line 296
    .line 297
    invoke-static {v1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 298
    .line 299
    .line 300
    invoke-static {v1}, Lm/e;->h(Lv1/i;)F

    .line 301
    .line 302
    .line 303
    move-result v17

    .line 304
    new-instance v3, Lm/W;

    .line 305
    .line 306
    move-object v15, v3

    .line 307
    move-object/from16 v16, v2

    .line 308
    .line 309
    move-object/from16 v18, v0

    .line 310
    .line 311
    move-object/from16 v19, v4

    .line 312
    .line 313
    move-object/from16 v20, v8

    .line 314
    .line 315
    invoke-direct/range {v15 .. v20}, Lm/W;-><init>(LD1/t;FLm/f;Lm/j;Lkotlin/jvm/functions/Function1;)V

    .line 316
    .line 317
    .line 318
    iput-object v4, v10, Lm/U;->g:Lm/j;

    .line 319
    .line 320
    iput-object v0, v10, Lm/U;->h:Lm/f;

    .line 321
    .line 322
    iput-object v8, v10, Lm/U;->i:Lkotlin/jvm/functions/Function1;

    .line 323
    .line 324
    iput-object v2, v10, Lm/U;->j:LD1/t;

    .line 325
    .line 326
    const/4 v5, 0x2

    .line 327
    iput v5, v10, Lm/U;->l:I

    .line 328
    .line 329
    invoke-interface {v0}, Lm/f;->a()Z

    .line 330
    .line 331
    .line 332
    move-result v6

    .line 333
    if-eqz v6, :cond_a

    .line 334
    .line 335
    invoke-virtual {v10}, Lx1/c;->l()Lv1/i;

    .line 336
    .line 337
    .line 338
    move-result-object v1

    .line 339
    invoke-interface {v1, v12}, Lv1/i;->j(Lv1/h;)Lv1/g;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    if-nez v1, :cond_9

    .line 344
    .line 345
    invoke-virtual {v10}, Lx1/c;->l()Lv1/i;

    .line 346
    .line 347
    .line 348
    move-result-object v1

    .line 349
    invoke-static {v1}, LG/d;->E(Lv1/i;)LG/X;

    .line 350
    .line 351
    .line 352
    move-result-object v1

    .line 353
    invoke-interface {v1, v3, v10}, LG/X;->v(Lkotlin/jvm/functions/Function1;Lx1/c;)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    goto :goto_5

    .line 358
    :cond_9
    new-instance v0, Ljava/lang/ClassCastException;

    .line 359
    .line 360
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 361
    .line 362
    .line 363
    throw v0

    .line 364
    :cond_a
    new-instance v6, LG/Y;

    .line 365
    .line 366
    const/4 v7, 0x2

    .line 367
    invoke-direct {v6, v7, v3}, LG/Y;-><init>(ILkotlin/jvm/functions/Function1;)V

    .line 368
    .line 369
    .line 370
    invoke-static {v1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 371
    .line 372
    .line 373
    invoke-static {v1}, LG/d;->E(Lv1/i;)LG/X;

    .line 374
    .line 375
    .line 376
    move-result-object v1

    .line 377
    invoke-interface {v1, v6, v10}, LG/X;->v(Lkotlin/jvm/functions/Function1;Lx1/c;)Ljava/lang/Object;

    .line 378
    .line 379
    .line 380
    move-result-object v1
    :try_end_5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_0

    .line 381
    :goto_5
    if-ne v1, v11, :cond_8

    .line 382
    .line 383
    return-object v11

    .line 384
    :cond_b
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 385
    .line 386
    return-object v0

    .line 387
    :catch_2
    move-exception v0

    .line 388
    :goto_6
    move-object v2, v14

    .line 389
    goto :goto_7

    .line 390
    :catch_3
    move-exception v0

    .line 391
    move-object v14, v15

    .line 392
    goto :goto_6

    .line 393
    :goto_7
    iget-object v1, v2, LD1/t;->d:Ljava/lang/Object;

    .line 394
    .line 395
    check-cast v1, Lm/h;

    .line 396
    .line 397
    if-nez v1, :cond_c

    .line 398
    .line 399
    goto :goto_8

    .line 400
    :cond_c
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 401
    .line 402
    iget-object v1, v1, Lm/h;->i:LG/j0;

    .line 403
    .line 404
    invoke-virtual {v1, v3}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 405
    .line 406
    .line 407
    :goto_8
    iget-object v1, v2, LD1/t;->d:Ljava/lang/Object;

    .line 408
    .line 409
    check-cast v1, Lm/h;

    .line 410
    .line 411
    if-eqz v1, :cond_d

    .line 412
    .line 413
    iget-wide v1, v1, Lm/h;->g:J

    .line 414
    .line 415
    iget-wide v3, v9, Lm/j;->g:J

    .line 416
    .line 417
    cmp-long v1, v1, v3

    .line 418
    .line 419
    if-nez v1, :cond_d

    .line 420
    .line 421
    const/4 v1, 0x0

    .line 422
    iput-boolean v1, v9, Lm/j;->i:Z

    .line 423
    .line 424
    :cond_d
    throw v0
.end method

.method public static final c(Lm/G;FLm/C;LG/p;)Lm/D;
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 3
    .line 4
    .line 5
    move-result-object v2

    .line 6
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    sget-object v4, Lm/n0;->a:Ly/s;

    .line 11
    .line 12
    const v8, 0x81b8

    .line 13
    .line 14
    .line 15
    const/4 v9, 0x0

    .line 16
    const-string v6, "FloatAnimation"

    .line 17
    .line 18
    move-object v1, p0

    .line 19
    move-object v5, p2

    .line 20
    move-object v7, p3

    .line 21
    invoke-static/range {v1 .. v9}, Lm/e;->e(Lm/G;Ljava/lang/Number;Ljava/lang/Number;Ly/s;Lm/C;Ljava/lang/String;LG/p;II)Lm/D;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static d(Lm/j;Ljava/lang/Float;Lm/Q;Lx1/i;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v4, Lm/X;->f:Lm/X;

    .line 2
    .line 3
    iget-object v0, p0, Lm/j;->e:LG/j0;

    .line 4
    .line 5
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v8

    .line 9
    iget-object v10, p0, Lm/j;->f:Lm/o;

    .line 10
    .line 11
    new-instance v1, Lm/Y;

    .line 12
    .line 13
    iget-object v7, p0, Lm/j;->d:Ly/s;

    .line 14
    .line 15
    move-object v5, v1

    .line 16
    move-object v6, p2

    .line 17
    move-object v9, p1

    .line 18
    invoke-direct/range {v5 .. v10}, Lm/Y;-><init>(Lm/i;Ly/s;Ljava/lang/Object;Ljava/lang/Object;Lm/o;)V

    .line 19
    .line 20
    .line 21
    iget-wide v2, p0, Lm/j;->g:J

    .line 22
    .line 23
    move-object v0, p0

    .line 24
    move-object v5, p3

    .line 25
    invoke-static/range {v0 .. v5}, Lm/e;->b(Lm/j;Lm/f;JLkotlin/jvm/functions/Function1;Lv1/d;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    sget-object p1, Lw1/a;->d:Lw1/a;

    .line 30
    .line 31
    if-ne p0, p1, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    sget-object p0, Lr1/m;->a:Lr1/m;

    .line 35
    .line 36
    :goto_0
    return-object p0
.end method

.method public static final e(Lm/G;Ljava/lang/Number;Ljava/lang/Number;Ly/s;Lm/C;Ljava/lang/String;LG/p;II)Lm/D;
    .locals 6

    .line 1
    invoke-virtual {p6}, LG/p;->K()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p5

    .line 5
    sget-object p8, LG/l;->a:LG/W;

    .line 6
    .line 7
    if-ne p5, p8, :cond_0

    .line 8
    .line 9
    new-instance p5, Lm/D;

    .line 10
    .line 11
    move-object v0, p5

    .line 12
    move-object v1, p0

    .line 13
    move-object v2, p1

    .line 14
    move-object v3, p2

    .line 15
    move-object v4, p3

    .line 16
    move-object v5, p4

    .line 17
    invoke-direct/range {v0 .. v5}, Lm/D;-><init>(Lm/G;Ljava/lang/Number;Ljava/lang/Number;Ly/s;Lm/C;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p6, p5}, LG/p;->e0(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    check-cast p5, Lm/D;

    .line 24
    .line 25
    and-int/lit8 p3, p7, 0x70

    .line 26
    .line 27
    xor-int/lit8 p3, p3, 0x30

    .line 28
    .line 29
    const/16 v0, 0x20

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    const/4 v2, 0x0

    .line 33
    if-le p3, v0, :cond_1

    .line 34
    .line 35
    invoke-virtual {p6, p1}, LG/p;->h(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p3

    .line 39
    if-nez p3, :cond_2

    .line 40
    .line 41
    :cond_1
    and-int/lit8 p3, p7, 0x30

    .line 42
    .line 43
    if-ne p3, v0, :cond_3

    .line 44
    .line 45
    :cond_2
    move p3, v1

    .line 46
    goto :goto_0

    .line 47
    :cond_3
    move p3, v2

    .line 48
    :goto_0
    and-int/lit16 v0, p7, 0x380

    .line 49
    .line 50
    xor-int/lit16 v0, v0, 0x180

    .line 51
    .line 52
    const/16 v3, 0x100

    .line 53
    .line 54
    if-le v0, v3, :cond_4

    .line 55
    .line 56
    invoke-virtual {p6, p2}, LG/p;->h(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_5

    .line 61
    .line 62
    :cond_4
    and-int/lit16 v0, p7, 0x180

    .line 63
    .line 64
    if-ne v0, v3, :cond_6

    .line 65
    .line 66
    :cond_5
    move v0, v1

    .line 67
    goto :goto_1

    .line 68
    :cond_6
    move v0, v2

    .line 69
    :goto_1
    or-int/2addr p3, v0

    .line 70
    const v0, 0xe000

    .line 71
    .line 72
    .line 73
    and-int/2addr v0, p7

    .line 74
    xor-int/lit16 v0, v0, 0x6000

    .line 75
    .line 76
    const/16 v3, 0x4000

    .line 77
    .line 78
    if-le v0, v3, :cond_7

    .line 79
    .line 80
    invoke-virtual {p6, p4}, LG/p;->h(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-nez v0, :cond_9

    .line 85
    .line 86
    :cond_7
    and-int/lit16 p7, p7, 0x6000

    .line 87
    .line 88
    if-ne p7, v3, :cond_8

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_8
    move v1, v2

    .line 92
    :cond_9
    :goto_2
    or-int/2addr p3, v1

    .line 93
    invoke-virtual {p6}, LG/p;->K()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p7

    .line 97
    if-nez p3, :cond_a

    .line 98
    .line 99
    if-ne p7, p8, :cond_b

    .line 100
    .line 101
    :cond_a
    new-instance p7, LO0/c;

    .line 102
    .line 103
    const/4 v5, 0x1

    .line 104
    move-object v0, p7

    .line 105
    move-object v1, p1

    .line 106
    move-object v2, p5

    .line 107
    move-object v3, p2

    .line 108
    move-object v4, p4

    .line 109
    invoke-direct/range {v0 .. v5}, LO0/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p6, p7}, LG/p;->e0(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    :cond_b
    check-cast p7, Lkotlin/jvm/functions/Function0;

    .line 116
    .line 117
    invoke-static {p7, p6}, LG/d;->g(Lkotlin/jvm/functions/Function0;LG/p;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p6, p0}, LG/p;->h(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    invoke-virtual {p6}, LG/p;->K()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    if-nez p1, :cond_c

    .line 129
    .line 130
    if-ne p2, p8, :cond_d

    .line 131
    .line 132
    :cond_c
    new-instance p2, LA/y;

    .line 133
    .line 134
    const/16 p1, 0xe

    .line 135
    .line 136
    invoke-direct {p2, p0, p1, p5}, LA/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p6, p2}, LG/p;->e0(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    :cond_d
    check-cast p2, Lkotlin/jvm/functions/Function1;

    .line 143
    .line 144
    invoke-static {p5, p2, p6}, LG/d;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LG/p;)V

    .line 145
    .line 146
    .line 147
    return-object p5
.end method

.method public static final f(Lm/o;)Lm/o;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lm/o;->c()Lm/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lm/o;->b()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, v2}, Lm/o;->a(I)F

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    invoke-virtual {v0, v3, v2}, Lm/o;->e(FI)V

    .line 17
    .line 18
    .line 19
    add-int/lit8 v2, v2, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-object v0
.end method

.method public static final g(Lm/h;JFLm/f;Lm/j;Lkotlin/jvm/functions/Function1;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p3, v0

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    invoke-interface {p4}, Lm/f;->c()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-wide v0, p0, Lm/h;->c:J

    .line 12
    .line 13
    sub-long v0, p1, v0

    .line 14
    .line 15
    long-to-float v0, v0

    .line 16
    div-float/2addr v0, p3

    .line 17
    float-to-long v0, v0

    .line 18
    :goto_0
    iput-wide p1, p0, Lm/h;->g:J

    .line 19
    .line 20
    invoke-interface {p4, v0, v1}, Lm/f;->b(J)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-object p2, p0, Lm/h;->e:LG/j0;

    .line 25
    .line 26
    invoke-virtual {p2, p1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p4, v0, v1}, Lm/f;->g(J)Lm/o;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Lm/h;->f:Lm/o;

    .line 34
    .line 35
    invoke-interface {p4, v0, v1}, Lm/f;->f(J)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    iget-wide p1, p0, Lm/h;->g:J

    .line 42
    .line 43
    iput-wide p1, p0, Lm/h;->h:J

    .line 44
    .line 45
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 46
    .line 47
    iget-object p2, p0, Lm/h;->i:LG/j0;

    .line 48
    .line 49
    invoke-virtual {p2, p1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    invoke-static {p0, p5}, Lm/e;->m(Lm/h;Lm/j;)V

    .line 53
    .line 54
    .line 55
    invoke-interface {p6, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public static final h(Lv1/i;)F
    .locals 1

    .line 1
    sget-object v0, LS/b;->s:LS/b;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lv1/i;->j(Lv1/h;)Lv1/g;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LS/r;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, LS/r;->q()F

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/high16 p0, 0x3f800000    # 1.0f

    .line 17
    .line 18
    :goto_0
    const/4 v0, 0x0

    .line 19
    cmpl-float v0, p0, v0

    .line 20
    .line 21
    if-ltz v0, :cond_1

    .line 22
    .line 23
    return p0

    .line 24
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string v0, "negative scale factor"

    .line 27
    .line 28
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0
.end method

.method public static i(Lm/v;)Lm/C;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    int-to-long v0, v0

    .line 3
    new-instance v2, Lm/C;

    .line 4
    .line 5
    const/4 v3, 0x1

    .line 6
    invoke-direct {v2, p0, v3, v0, v1}, Lm/C;-><init>(Lm/v;IJ)V

    .line 7
    .line 8
    .line 9
    return-object v2
.end method

.method public static final j(LG/p;)Lm/G;
    .locals 2

    .line 1
    invoke-virtual {p0}, LG/p;->K()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LG/l;->a:LG/W;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    new-instance v0, Lm/G;

    .line 10
    .line 11
    invoke-direct {v0}, Lm/G;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0}, LG/p;->e0(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    check-cast v0, Lm/G;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-virtual {v0, v1, p0}, Lm/G;->a(ILG/p;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public static k(FLjava/lang/Object;I)Lm/Q;
    .locals 1

    .line 1
    and-int/lit8 v0, p2, 0x2

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const p0, 0x44bb8000    # 1500.0f

    .line 6
    .line 7
    .line 8
    :cond_0
    and-int/lit8 p2, p2, 0x4

    .line 9
    .line 10
    if-eqz p2, :cond_1

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    :cond_1
    new-instance p2, Lm/Q;

    .line 14
    .line 15
    const/high16 v0, 0x3f800000    # 1.0f

    .line 16
    .line 17
    invoke-direct {p2, v0, p0, p1}, Lm/Q;-><init>(FFLjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-object p2
.end method

.method public static l(IILm/w;I)Lm/m0;
    .locals 1

    .line 1
    and-int/lit8 v0, p3, 0x2

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    and-int/lit8 p3, p3, 0x4

    .line 7
    .line 8
    if-eqz p3, :cond_1

    .line 9
    .line 10
    sget-object p2, Lm/x;->a:Lm/s;

    .line 11
    .line 12
    :cond_1
    new-instance p3, Lm/m0;

    .line 13
    .line 14
    invoke-direct {p3, p0, p1, p2}, Lm/m0;-><init>(IILm/w;)V

    .line 15
    .line 16
    .line 17
    return-object p3
.end method

.method public static final m(Lm/h;Lm/j;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lm/h;->e:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p1, Lm/j;->e:LG/j0;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p1, Lm/j;->f:Lm/o;

    .line 13
    .line 14
    iget-object v1, p0, Lm/h;->f:Lm/o;

    .line 15
    .line 16
    invoke-virtual {v0}, Lm/o;->b()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x0

    .line 21
    :goto_0
    if-ge v3, v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1, v3}, Lm/o;->a(I)F

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    invoke-virtual {v0, v4, v3}, Lm/o;->e(FI)V

    .line 28
    .line 29
    .line 30
    add-int/lit8 v3, v3, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-wide v0, p0, Lm/h;->h:J

    .line 34
    .line 35
    iput-wide v0, p1, Lm/j;->h:J

    .line 36
    .line 37
    iget-wide v0, p0, Lm/h;->g:J

    .line 38
    .line 39
    iput-wide v0, p1, Lm/j;->g:J

    .line 40
    .line 41
    iget-object p0, p0, Lm/h;->i:LG/j0;

    .line 42
    .line 43
    invoke-virtual {p0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, Ljava/lang/Boolean;

    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    iput-boolean p0, p1, Lm/j;->i:Z

    .line 54
    .line 55
    return-void
.end method
