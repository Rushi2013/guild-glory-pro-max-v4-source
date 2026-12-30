.class public abstract Lp1/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/Set;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    const-string v8, "BR"

    .line 2
    .line 3
    const-string v9, "NA"

    .line 4
    .line 5
    const-string v0, "IND"

    .line 6
    .line 7
    const-string v1, "BD"

    .line 8
    .line 9
    const-string v2, "SG"

    .line 10
    .line 11
    const-string v3, "ID"

    .line 12
    .line 13
    const-string v4, "PK"

    .line 14
    .line 15
    const-string v5, "VN"

    .line 16
    .line 17
    const-string v6, "TH"

    .line 18
    .line 19
    const-string v7, "ME"

    .line 20
    .line 21
    const-string v10, "SAC"

    .line 22
    .line 23
    const-string v11, "US"

    .line 24
    .line 25
    filled-new-array/range {v0 .. v11}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, LY/d;->l0([Ljava/lang/Object;)Ljava/util/Set;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sput-object v0, Lp1/b;->a:Ljava/util/Set;

    .line 34
    .line 35
    return-void
.end method

.method public static varargs a(Lorg/json/JSONObject;[Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    const-string v2, ""

    .line 4
    .line 5
    if-ge v1, v0, :cond_1

    .line 6
    .line 7
    aget-object v3, p1, v1

    .line 8
    .line 9
    invoke-virtual {p0, v3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    if-eqz v4, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, v3}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-nez v4, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, v3, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const-string v3, "optString(...)"

    .line 26
    .line 27
    invoke-static {v2, v3}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v2}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-lez v3, :cond_0

    .line 43
    .line 44
    return-object v2

    .line 45
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    return-object v2
.end method

.method public static b(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_0

    .line 3
    .line 4
    invoke-static {p0}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 15
    .line 16
    invoke-virtual {p0, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const-string v1, "toUpperCase(...)"

    .line 21
    .line 22
    invoke-static {p0, v1}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-object p0, v0

    .line 27
    :goto_0
    if-nez p0, :cond_1

    .line 28
    .line 29
    const-string p0, ""

    .line 30
    .line 31
    :cond_1
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    const-string v2, "IND"

    .line 36
    .line 37
    sparse-switch v1, :sswitch_data_0

    .line 38
    .line 39
    .line 40
    goto/16 :goto_1

    .line 41
    .line 42
    :sswitch_0
    const-string v1, "BANGLADESH"

    .line 43
    .line 44
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-nez v1, :cond_2

    .line 49
    .line 50
    goto/16 :goto_1

    .line 51
    .line 52
    :cond_2
    const-string v2, "BD"

    .line 53
    .line 54
    goto/16 :goto_2

    .line 55
    .line 56
    :sswitch_1
    const-string v1, "BRAZIL"

    .line 57
    .line 58
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-nez v1, :cond_3

    .line 63
    .line 64
    goto/16 :goto_1

    .line 65
    .line 66
    :cond_3
    const-string v2, "BR"

    .line 67
    .line 68
    goto/16 :goto_2

    .line 69
    .line 70
    :sswitch_2
    const-string v1, "THAILAND"

    .line 71
    .line 72
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_4

    .line 77
    .line 78
    goto/16 :goto_1

    .line 79
    .line 80
    :cond_4
    const-string v2, "TH"

    .line 81
    .line 82
    goto/16 :goto_2

    .line 83
    .line 84
    :sswitch_3
    const-string v1, "PAKISTAN"

    .line 85
    .line 86
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-nez v1, :cond_5

    .line 91
    .line 92
    goto/16 :goto_1

    .line 93
    .line 94
    :cond_5
    const-string v2, "PK"

    .line 95
    .line 96
    goto/16 :goto_2

    .line 97
    .line 98
    :sswitch_4
    const-string v1, "SINGAPORE"

    .line 99
    .line 100
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-nez v1, :cond_6

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_6
    const-string v2, "SG"

    .line 108
    .line 109
    goto/16 :goto_2

    .line 110
    .line 111
    :sswitch_5
    const-string v1, "VIETNAM"

    .line 112
    .line 113
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    if-nez v1, :cond_7

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_7
    const-string v2, "VN"

    .line 121
    .line 122
    goto/16 :goto_2

    .line 123
    .line 124
    :sswitch_6
    const-string v1, "MALAYSIA"

    .line 125
    .line 126
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    if-nez v1, :cond_8

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_8
    const-string v2, "MY"

    .line 134
    .line 135
    goto :goto_2

    .line 136
    :sswitch_7
    const-string v1, "INDIA"

    .line 137
    .line 138
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-eqz v1, :cond_c

    .line 143
    .line 144
    goto :goto_2

    .line 145
    :sswitch_8
    const-string v1, "IN"

    .line 146
    .line 147
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    if-nez v1, :cond_10

    .line 152
    .line 153
    goto :goto_1

    .line 154
    :sswitch_9
    const-string v1, "PHILIPPINES"

    .line 155
    .line 156
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    if-nez v1, :cond_9

    .line 161
    .line 162
    goto :goto_1

    .line 163
    :cond_9
    const-string v2, "PH"

    .line 164
    .line 165
    goto :goto_2

    .line 166
    :sswitch_a
    const-string v1, "UNITED STATES"

    .line 167
    .line 168
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    if-nez v1, :cond_a

    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_a
    const-string v2, "US"

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :sswitch_b
    const-string v1, "MIDDLE EAST"

    .line 179
    .line 180
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    if-nez v1, :cond_b

    .line 185
    .line 186
    goto :goto_1

    .line 187
    :cond_b
    const-string v2, "ME"

    .line 188
    .line 189
    goto :goto_2

    .line 190
    :sswitch_c
    const-string v1, "INDONESIA"

    .line 191
    .line 192
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v1

    .line 196
    if-nez v1, :cond_f

    .line 197
    .line 198
    :cond_c
    :goto_1
    sget-object v1, Lp1/b;->a:Ljava/util/Set;

    .line 199
    .line 200
    invoke-interface {v1, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v1

    .line 204
    if-eqz v1, :cond_d

    .line 205
    .line 206
    move-object v0, p0

    .line 207
    :cond_d
    if-nez v0, :cond_e

    .line 208
    .line 209
    goto :goto_2

    .line 210
    :cond_e
    move-object v2, v0

    .line 211
    goto :goto_2

    .line 212
    :cond_f
    const-string v2, "ID"

    .line 213
    .line 214
    :cond_10
    :goto_2
    return-object v2

    .line 215
    :sswitch_data_0
    .sparse-switch
        -0x797e4edc -> :sswitch_c
        -0x684c4c58 -> :sswitch_b
        -0x1ba45c61 -> :sswitch_a
        -0x2cf0d5f -> :sswitch_9
        0x925 -> :sswitch_8
        0x4293117 -> :sswitch_7
        0x329d873b -> :sswitch_6
        0x45dd5f18 -> :sswitch_5
        0x4c6d7304 -> :sswitch_4
        0x68fa39dd -> :sswitch_3
        0x69b6a187 -> :sswitch_2
        0x7542476c -> :sswitch_1
        0x7829b1c3 -> :sswitch_0
    .end sparse-switch
.end method

.method public static varargs c(Lorg/json/JSONObject;[Ljava/lang/String;)Ljava/lang/Integer;
    .locals 4

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_1

    .line 4
    .line 5
    aget-object v2, p1, v1

    .line 6
    .line 7
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-nez v3, :cond_0

    .line 18
    .line 19
    const/4 v3, -0x1

    .line 20
    invoke-virtual {p0, v2, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-ltz v2, :cond_0

    .line 25
    .line 26
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 p0, 0x0

    .line 35
    return-object p0
.end method

.method public static d(Ljava/lang/String;)Lp1/p;
    .locals 27

    .line 1
    invoke-static/range {p0 .. p0}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "<this>"

    .line 10
    .line 11
    invoke-static {v0, v1}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v1, "\ufeff"

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-static {v0, v1, v2}, LL1/n;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/4 v3, 0x1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "substring(...)"

    .line 29
    .line 30
    invoke-static {v0, v1}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    invoke-static {v0}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_2c

    .line 46
    .line 47
    new-instance v1, Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 50
    .line 51
    .line 52
    new-instance v4, Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 55
    .line 56
    .line 57
    const-string v5, "{"

    .line 58
    .line 59
    invoke-static {v0, v5, v2}, LL1/n;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    const-string v7, "Invalid JSON format"

    .line 64
    .line 65
    const-string v8, "accountId"

    .line 66
    .line 67
    const-string v9, "account_id"

    .line 68
    .line 69
    const-string v10, "uid"

    .line 70
    .line 71
    if-eqz v6, :cond_7

    .line 72
    .line 73
    :try_start_0
    new-instance v6, Lorg/json/JSONObject;

    .line 74
    .line 75
    invoke-direct {v6, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    .line 77
    .line 78
    const-string v0, "accounts"

    .line 79
    .line 80
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    if-nez v0, :cond_1

    .line 85
    .line 86
    const-string v0, "data"

    .line 87
    .line 88
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    :cond_1
    if-eqz v0, :cond_4

    .line 93
    .line 94
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 95
    .line 96
    .line 97
    move-result v6

    .line 98
    move v7, v2

    .line 99
    :goto_0
    if-ge v7, v6, :cond_3

    .line 100
    .line 101
    invoke-virtual {v0, v7}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 102
    .line 103
    .line 104
    move-result-object v11

    .line 105
    if-eqz v11, :cond_2

    .line 106
    .line 107
    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    :cond_2
    add-int/lit8 v7, v7, 0x1

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_3
    :goto_1
    move v6, v3

    .line 114
    goto/16 :goto_a

    .line 115
    .line 116
    :cond_4
    invoke-virtual {v6, v10}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-nez v0, :cond_6

    .line 121
    .line 122
    invoke-virtual {v6, v9}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-nez v0, :cond_6

    .line 127
    .line 128
    invoke-virtual {v6, v8}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    if-eqz v0, :cond_5

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 136
    .line 137
    const-string v1, "No accounts found in JSON"

    .line 138
    .line 139
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw v0

    .line 143
    :cond_6
    :goto_2
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :catchall_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 148
    .line 149
    invoke-direct {v0, v7}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    throw v0

    .line 153
    :cond_7
    const-string v6, "["

    .line 154
    .line 155
    invoke-static {v0, v6, v2}, LL1/n;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 156
    .line 157
    .line 158
    move-result v6

    .line 159
    if-eqz v6, :cond_9

    .line 160
    .line 161
    :try_start_1
    new-instance v6, Lorg/json/JSONArray;

    .line 162
    .line 163
    invoke-direct {v6, v0}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 164
    .line 165
    .line 166
    invoke-virtual {v6}, Lorg/json/JSONArray;->length()I

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    move v7, v2

    .line 171
    :goto_3
    if-ge v7, v0, :cond_3

    .line 172
    .line 173
    invoke-virtual {v6, v7}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 174
    .line 175
    .line 176
    move-result-object v11

    .line 177
    if-eqz v11, :cond_8

    .line 178
    .line 179
    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    :cond_8
    add-int/lit8 v7, v7, 0x1

    .line 183
    .line 184
    goto :goto_3

    .line 185
    :catchall_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 186
    .line 187
    invoke-direct {v0, v7}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    throw v0

    .line 191
    :cond_9
    invoke-static {v0}, LL1/g;->w0(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    new-instance v6, Ljava/util/ArrayList;

    .line 196
    .line 197
    invoke-static {v0}, Ls1/n;->K(Ljava/lang/Iterable;)I

    .line 198
    .line 199
    .line 200
    move-result v7

    .line 201
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 202
    .line 203
    .line 204
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 209
    .line 210
    .line 211
    move-result v7

    .line 212
    if-eqz v7, :cond_a

    .line 213
    .line 214
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v7

    .line 218
    check-cast v7, Ljava/lang/String;

    .line 219
    .line 220
    invoke-static {v7}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 221
    .line 222
    .line 223
    move-result-object v7

    .line 224
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v7

    .line 228
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    goto :goto_4

    .line 232
    :cond_a
    new-instance v0, Ljava/util/ArrayList;

    .line 233
    .line 234
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 238
    .line 239
    .line 240
    move-result-object v6

    .line 241
    :cond_b
    :goto_5
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 242
    .line 243
    .line 244
    move-result v7

    .line 245
    if-eqz v7, :cond_c

    .line 246
    .line 247
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v7

    .line 251
    move-object v11, v7

    .line 252
    check-cast v11, Ljava/lang/String;

    .line 253
    .line 254
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 255
    .line 256
    .line 257
    move-result v12

    .line 258
    if-lez v12, :cond_b

    .line 259
    .line 260
    const-string v12, "#"

    .line 261
    .line 262
    invoke-static {v11, v12, v2}, LL1/n;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 263
    .line 264
    .line 265
    move-result v11

    .line 266
    if-nez v11, :cond_b

    .line 267
    .line 268
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    goto :goto_5

    .line 272
    :cond_c
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 273
    .line 274
    .line 275
    move-result v6

    .line 276
    if-nez v6, :cond_10

    .line 277
    .line 278
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 279
    .line 280
    .line 281
    move-result v6

    .line 282
    if-eqz v6, :cond_d

    .line 283
    .line 284
    goto :goto_7

    .line 285
    :cond_d
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 286
    .line 287
    .line 288
    move-result-object v6

    .line 289
    :goto_6
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 290
    .line 291
    .line 292
    move-result v7

    .line 293
    if-eqz v7, :cond_e

    .line 294
    .line 295
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v7

    .line 299
    check-cast v7, Ljava/lang/String;

    .line 300
    .line 301
    invoke-static {v7, v5, v2}, LL1/n;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 302
    .line 303
    .line 304
    move-result v11

    .line 305
    if-eqz v11, :cond_10

    .line 306
    .line 307
    const-string v11, "}"

    .line 308
    .line 309
    invoke-virtual {v7, v11}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 310
    .line 311
    .line 312
    move-result v7

    .line 313
    if-eqz v7, :cond_10

    .line 314
    .line 315
    goto :goto_6

    .line 316
    :cond_e
    :goto_7
    :try_start_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 317
    .line 318
    .line 319
    move-result-object v6

    .line 320
    :goto_8
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 321
    .line 322
    .line 323
    move-result v7

    .line 324
    if-eqz v7, :cond_f

    .line 325
    .line 326
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v7

    .line 330
    check-cast v7, Ljava/lang/String;

    .line 331
    .line 332
    new-instance v11, Lorg/json/JSONObject;

    .line 333
    .line 334
    invoke-direct {v11, v7}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 338
    .line 339
    .line 340
    goto :goto_8

    .line 341
    :cond_f
    move v6, v3

    .line 342
    goto :goto_9

    .line 343
    :catchall_2
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 344
    .line 345
    .line 346
    :cond_10
    move v6, v2

    .line 347
    :goto_9
    if-nez v6, :cond_11

    .line 348
    .line 349
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 350
    .line 351
    .line 352
    :cond_11
    :goto_a
    new-instance v0, Ljava/util/ArrayList;

    .line 353
    .line 354
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 355
    .line 356
    .line 357
    new-instance v7, Ljava/util/HashSet;

    .line 358
    .line 359
    invoke-direct {v7}, Ljava/util/HashSet;-><init>()V

    .line 360
    .line 361
    .line 362
    const/4 v13, 0x3

    .line 363
    const/16 v14, 0x80

    .line 364
    .line 365
    const/16 v15, 0x40

    .line 366
    .line 367
    if-eqz v6, :cond_1a

    .line 368
    .line 369
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 370
    .line 371
    .line 372
    move-result-object v1

    .line 373
    move v4, v2

    .line 374
    move v5, v4

    .line 375
    :goto_b
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 376
    .line 377
    .line 378
    move-result v6

    .line 379
    if-eqz v6, :cond_2a

    .line 380
    .line 381
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v6

    .line 385
    check-cast v6, Lorg/json/JSONObject;

    .line 386
    .line 387
    const-string v11, "user_id"

    .line 388
    .line 389
    const-string v2, "userId"

    .line 390
    .line 391
    filled-new-array {v10, v9, v8, v11, v2}, [Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object v2

    .line 395
    invoke-static {v6, v2}, Lp1/b;->a(Lorg/json/JSONObject;[Ljava/lang/String;)Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v2

    .line 399
    invoke-static {v2, v15}, LL1/g;->C0(Ljava/lang/String;I)Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v18

    .line 403
    const-string v2, "password"

    .line 404
    .line 405
    const-string v11, "pass"

    .line 406
    .line 407
    const-string v12, "pwd"

    .line 408
    .line 409
    filled-new-array {v2, v11, v12}, [Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    move-result-object v2

    .line 413
    invoke-static {v6, v2}, Lp1/b;->a(Lorg/json/JSONObject;[Ljava/lang/String;)Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v2

    .line 417
    invoke-static {v2, v14}, LL1/g;->C0(Ljava/lang/String;I)Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v19

    .line 421
    invoke-static/range {v18 .. v18}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 422
    .line 423
    .line 424
    move-result v2

    .line 425
    if-nez v2, :cond_16

    .line 426
    .line 427
    invoke-static/range {v19 .. v19}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 428
    .line 429
    .line 430
    move-result v2

    .line 431
    if-eqz v2, :cond_12

    .line 432
    .line 433
    goto/16 :goto_f

    .line 434
    .line 435
    :cond_12
    const-string v2, "player_name"

    .line 436
    .line 437
    const-string v11, "playerName"

    .line 438
    .line 439
    const-string v12, "name"

    .line 440
    .line 441
    const-string v14, "nickname"

    .line 442
    .line 443
    filled-new-array {v12, v14, v2, v11}, [Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v2

    .line 447
    invoke-static {v6, v2}, Lp1/b;->a(Lorg/json/JSONObject;[Ljava/lang/String;)Ljava/lang/String;

    .line 448
    .line 449
    .line 450
    move-result-object v2

    .line 451
    invoke-static {v2, v15}, LL1/g;->C0(Ljava/lang/String;I)Ljava/lang/String;

    .line 452
    .line 453
    .line 454
    move-result-object v20

    .line 455
    const-string v2, "region"

    .line 456
    .line 457
    filled-new-array {v2}, [Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    move-result-object v2

    .line 461
    invoke-static {v6, v2}, Lp1/b;->a(Lorg/json/JSONObject;[Ljava/lang/String;)Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object v2

    .line 465
    invoke-static {v2}, Lp1/b;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 466
    .line 467
    .line 468
    move-result-object v21

    .line 469
    const-string v2, "honor_score"

    .line 470
    .line 471
    const-string v11, "honorScore"

    .line 472
    .line 473
    const-string v12, "honor"

    .line 474
    .line 475
    filled-new-array {v2, v11, v12}, [Ljava/lang/String;

    .line 476
    .line 477
    .line 478
    move-result-object v2

    .line 479
    invoke-static {v6, v2}, Lp1/b;->c(Lorg/json/JSONObject;[Ljava/lang/String;)Ljava/lang/Integer;

    .line 480
    .line 481
    .line 482
    move-result-object v22

    .line 483
    const-string v2, "br_rank"

    .line 484
    .line 485
    const-string v11, "brRank"

    .line 486
    .line 487
    const-string v12, "rank"

    .line 488
    .line 489
    filled-new-array {v2, v11, v12}, [Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object v2

    .line 493
    invoke-static {v6, v2}, Lp1/b;->c(Lorg/json/JSONObject;[Ljava/lang/String;)Ljava/lang/Integer;

    .line 494
    .line 495
    .line 496
    move-result-object v23

    .line 497
    const-string v2, "level"

    .line 498
    .line 499
    filled-new-array {v2}, [Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    move-result-object v2

    .line 503
    invoke-static {v6, v2}, Lp1/b;->c(Lorg/json/JSONObject;[Ljava/lang/String;)Ljava/lang/Integer;

    .line 504
    .line 505
    .line 506
    move-result-object v24

    .line 507
    const-string v2, "ingame_id"

    .line 508
    .line 509
    const-string v11, "ingameId"

    .line 510
    .line 511
    const-string v12, "ingame"

    .line 512
    .line 513
    filled-new-array {v2, v11, v12}, [Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object v2

    .line 517
    const/4 v11, 0x0

    .line 518
    :goto_c
    if-ge v11, v13, :cond_14

    .line 519
    .line 520
    aget-object v12, v2, v11

    .line 521
    .line 522
    invoke-virtual {v6, v12}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 523
    .line 524
    .line 525
    move-result v14

    .line 526
    if-eqz v14, :cond_13

    .line 527
    .line 528
    invoke-virtual {v6, v12}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 529
    .line 530
    .line 531
    move-result v14

    .line 532
    if-nez v14, :cond_13

    .line 533
    .line 534
    const-wide/16 v13, -0x1

    .line 535
    .line 536
    invoke-virtual {v6, v12, v13, v14}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    .line 537
    .line 538
    .line 539
    move-result-wide v12

    .line 540
    const-wide/16 v25, 0x0

    .line 541
    .line 542
    cmp-long v14, v12, v25

    .line 543
    .line 544
    if-lez v14, :cond_13

    .line 545
    .line 546
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 547
    .line 548
    .line 549
    move-result-object v2

    .line 550
    move-object/from16 v25, v2

    .line 551
    .line 552
    goto :goto_d

    .line 553
    :cond_13
    add-int/lit8 v11, v11, 0x1

    .line 554
    .line 555
    const/4 v13, 0x3

    .line 556
    goto :goto_c

    .line 557
    :cond_14
    const/16 v25, 0x0

    .line 558
    .line 559
    :goto_d
    const-string v2, "enabled"

    .line 560
    .line 561
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 562
    .line 563
    .line 564
    move-result v11

    .line 565
    if-eqz v11, :cond_15

    .line 566
    .line 567
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 568
    .line 569
    .line 570
    move-result v11

    .line 571
    if-nez v11, :cond_15

    .line 572
    .line 573
    invoke-virtual {v6, v2, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 574
    .line 575
    .line 576
    move-result v2

    .line 577
    move/from16 v26, v2

    .line 578
    .line 579
    goto :goto_e

    .line 580
    :cond_15
    move/from16 v26, v3

    .line 581
    .line 582
    :goto_e
    new-instance v2, Lp1/J;

    .line 583
    .line 584
    move-object/from16 v17, v2

    .line 585
    .line 586
    invoke-direct/range {v17 .. v26}, Lp1/J;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Z)V

    .line 587
    .line 588
    .line 589
    goto :goto_10

    .line 590
    :cond_16
    :goto_f
    const/4 v2, 0x0

    .line 591
    :goto_10
    if-nez v2, :cond_17

    .line 592
    .line 593
    :goto_11
    add-int/lit8 v4, v4, 0x1

    .line 594
    .line 595
    goto :goto_12

    .line 596
    :cond_17
    iget-object v6, v2, Lp1/J;->a:Ljava/lang/String;

    .line 597
    .line 598
    invoke-virtual {v7, v6}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 599
    .line 600
    .line 601
    move-result v11

    .line 602
    if-eqz v11, :cond_18

    .line 603
    .line 604
    goto :goto_11

    .line 605
    :cond_18
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 606
    .line 607
    .line 608
    move-result v11

    .line 609
    const/16 v12, 0x28

    .line 610
    .line 611
    if-lt v11, v12, :cond_19

    .line 612
    .line 613
    add-int/lit8 v5, v5, 0x1

    .line 614
    .line 615
    goto :goto_12

    .line 616
    :cond_19
    invoke-virtual {v7, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 617
    .line 618
    .line 619
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 620
    .line 621
    .line 622
    :goto_12
    const/4 v2, 0x0

    .line 623
    const/4 v13, 0x3

    .line 624
    const/16 v14, 0x80

    .line 625
    .line 626
    goto/16 :goto_b

    .line 627
    .line 628
    :cond_1a
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 629
    .line 630
    .line 631
    move-result-object v1

    .line 632
    const/4 v2, 0x0

    .line 633
    const/4 v4, 0x0

    .line 634
    :goto_13
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 635
    .line 636
    .line 637
    move-result v6

    .line 638
    if-eqz v6, :cond_29

    .line 639
    .line 640
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 641
    .line 642
    .line 643
    move-result-object v6

    .line 644
    check-cast v6, Ljava/lang/String;

    .line 645
    .line 646
    const-string v8, "|"

    .line 647
    .line 648
    const/4 v9, 0x0

    .line 649
    invoke-static {v6, v8, v9}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 650
    .line 651
    .line 652
    move-result v10

    .line 653
    const-string v11, ":"

    .line 654
    .line 655
    if-eqz v10, :cond_1b

    .line 656
    .line 657
    goto :goto_14

    .line 658
    :cond_1b
    const-string v8, "\t"

    .line 659
    .line 660
    invoke-static {v6, v8, v9}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 661
    .line 662
    .line 663
    move-result v10

    .line 664
    if-eqz v10, :cond_1c

    .line 665
    .line 666
    goto :goto_14

    .line 667
    :cond_1c
    invoke-static {v6, v11, v9}, LL1/g;->q0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 668
    .line 669
    .line 670
    move-result v8

    .line 671
    if-eqz v8, :cond_25

    .line 672
    .line 673
    invoke-static {v6, v5, v9}, LL1/n;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 674
    .line 675
    .line 676
    move-result v8

    .line 677
    if-nez v8, :cond_24

    .line 678
    .line 679
    move-object v8, v11

    .line 680
    :goto_14
    invoke-virtual {v8, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 681
    .line 682
    .line 683
    move-result v9

    .line 684
    const/4 v10, 0x2

    .line 685
    if-eqz v9, :cond_1d

    .line 686
    .line 687
    filled-new-array {v11}, [Ljava/lang/String;

    .line 688
    .line 689
    .line 690
    move-result-object v8

    .line 691
    invoke-static {v6, v8, v10, v10}, LL1/g;->z0(Ljava/lang/String;[Ljava/lang/String;II)Ljava/util/List;

    .line 692
    .line 693
    .line 694
    move-result-object v6

    .line 695
    new-instance v8, Ljava/util/ArrayList;

    .line 696
    .line 697
    invoke-static {v6}, Ls1/n;->K(Ljava/lang/Iterable;)I

    .line 698
    .line 699
    .line 700
    move-result v9

    .line 701
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 702
    .line 703
    .line 704
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 705
    .line 706
    .line 707
    move-result-object v6

    .line 708
    :goto_15
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 709
    .line 710
    .line 711
    move-result v9

    .line 712
    if-eqz v9, :cond_1e

    .line 713
    .line 714
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 715
    .line 716
    .line 717
    move-result-object v9

    .line 718
    check-cast v9, Ljava/lang/String;

    .line 719
    .line 720
    invoke-static {v9}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 721
    .line 722
    .line 723
    move-result-object v9

    .line 724
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 725
    .line 726
    .line 727
    move-result-object v9

    .line 728
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 729
    .line 730
    .line 731
    goto :goto_15

    .line 732
    :cond_1d
    filled-new-array {v8}, [Ljava/lang/String;

    .line 733
    .line 734
    .line 735
    move-result-object v8

    .line 736
    const/4 v9, 0x6

    .line 737
    const/4 v11, 0x0

    .line 738
    invoke-static {v6, v8, v11, v9}, LL1/g;->z0(Ljava/lang/String;[Ljava/lang/String;II)Ljava/util/List;

    .line 739
    .line 740
    .line 741
    move-result-object v6

    .line 742
    new-instance v8, Ljava/util/ArrayList;

    .line 743
    .line 744
    invoke-static {v6}, Ls1/n;->K(Ljava/lang/Iterable;)I

    .line 745
    .line 746
    .line 747
    move-result v9

    .line 748
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 749
    .line 750
    .line 751
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 752
    .line 753
    .line 754
    move-result-object v6

    .line 755
    :goto_16
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 756
    .line 757
    .line 758
    move-result v9

    .line 759
    if-eqz v9, :cond_1e

    .line 760
    .line 761
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 762
    .line 763
    .line 764
    move-result-object v9

    .line 765
    check-cast v9, Ljava/lang/String;

    .line 766
    .line 767
    invoke-static {v9}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 768
    .line 769
    .line 770
    move-result-object v9

    .line 771
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 772
    .line 773
    .line 774
    move-result-object v9

    .line 775
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 776
    .line 777
    .line 778
    goto :goto_16

    .line 779
    :cond_1e
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 780
    .line 781
    .line 782
    move-result v6

    .line 783
    if-ge v6, v10, :cond_1f

    .line 784
    .line 785
    const/4 v6, 0x0

    .line 786
    const/4 v8, 0x0

    .line 787
    const/4 v9, 0x3

    .line 788
    const/16 v11, 0x80

    .line 789
    .line 790
    goto :goto_1a

    .line 791
    :cond_1f
    const/4 v6, 0x0

    .line 792
    invoke-interface {v8, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 793
    .line 794
    .line 795
    move-result-object v9

    .line 796
    check-cast v9, Ljava/lang/String;

    .line 797
    .line 798
    invoke-static {v9, v15}, LL1/g;->C0(Ljava/lang/String;I)Ljava/lang/String;

    .line 799
    .line 800
    .line 801
    move-result-object v17

    .line 802
    invoke-interface {v8, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 803
    .line 804
    .line 805
    move-result-object v9

    .line 806
    check-cast v9, Ljava/lang/String;

    .line 807
    .line 808
    const/16 v11, 0x80

    .line 809
    .line 810
    invoke-static {v9, v11}, LL1/g;->C0(Ljava/lang/String;I)Ljava/lang/String;

    .line 811
    .line 812
    .line 813
    move-result-object v18

    .line 814
    invoke-static/range {v17 .. v17}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 815
    .line 816
    .line 817
    move-result v9

    .line 818
    if-nez v9, :cond_20

    .line 819
    .line 820
    invoke-static/range {v18 .. v18}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 821
    .line 822
    .line 823
    move-result v9

    .line 824
    if-eqz v9, :cond_21

    .line 825
    .line 826
    :cond_20
    const/4 v9, 0x3

    .line 827
    goto :goto_18

    .line 828
    :cond_21
    invoke-static {v10, v8}, Ls1/l;->R(ILjava/util/List;)Ljava/lang/Object;

    .line 829
    .line 830
    .line 831
    move-result-object v9

    .line 832
    check-cast v9, Ljava/lang/String;

    .line 833
    .line 834
    if-eqz v9, :cond_22

    .line 835
    .line 836
    invoke-static {v9, v15}, LL1/g;->C0(Ljava/lang/String;I)Ljava/lang/String;

    .line 837
    .line 838
    .line 839
    move-result-object v9

    .line 840
    goto :goto_17

    .line 841
    :cond_22
    const/4 v9, 0x0

    .line 842
    :goto_17
    if-nez v9, :cond_23

    .line 843
    .line 844
    const-string v9, ""

    .line 845
    .line 846
    :cond_23
    move-object/from16 v19, v9

    .line 847
    .line 848
    const/4 v9, 0x3

    .line 849
    invoke-static {v9, v8}, Ls1/l;->R(ILjava/util/List;)Ljava/lang/Object;

    .line 850
    .line 851
    .line 852
    move-result-object v8

    .line 853
    check-cast v8, Ljava/lang/String;

    .line 854
    .line 855
    invoke-static {v8}, Lp1/b;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 856
    .line 857
    .line 858
    move-result-object v20

    .line 859
    new-instance v8, Lp1/J;

    .line 860
    .line 861
    const/16 v22, 0x0

    .line 862
    .line 863
    const/16 v25, 0x1

    .line 864
    .line 865
    const/16 v21, 0x0

    .line 866
    .line 867
    const/16 v23, 0x0

    .line 868
    .line 869
    const/16 v24, 0x0

    .line 870
    .line 871
    move-object/from16 v16, v8

    .line 872
    .line 873
    invoke-direct/range {v16 .. v25}, Lp1/J;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Z)V

    .line 874
    .line 875
    .line 876
    goto :goto_1a

    .line 877
    :goto_18
    const/4 v8, 0x0

    .line 878
    goto :goto_1a

    .line 879
    :cond_24
    const/4 v6, 0x0

    .line 880
    :goto_19
    const/4 v9, 0x3

    .line 881
    const/16 v11, 0x80

    .line 882
    .line 883
    goto :goto_18

    .line 884
    :cond_25
    move v6, v9

    .line 885
    goto :goto_19

    .line 886
    :goto_1a
    if-nez v8, :cond_26

    .line 887
    .line 888
    :goto_1b
    add-int/lit8 v4, v4, 0x1

    .line 889
    .line 890
    const/16 v13, 0x28

    .line 891
    .line 892
    goto/16 :goto_13

    .line 893
    .line 894
    :cond_26
    iget-object v10, v8, Lp1/J;->a:Ljava/lang/String;

    .line 895
    .line 896
    invoke-virtual {v7, v10}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 897
    .line 898
    .line 899
    move-result v12

    .line 900
    if-eqz v12, :cond_27

    .line 901
    .line 902
    goto :goto_1b

    .line 903
    :cond_27
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 904
    .line 905
    .line 906
    move-result v12

    .line 907
    const/16 v13, 0x28

    .line 908
    .line 909
    if-lt v12, v13, :cond_28

    .line 910
    .line 911
    add-int/lit8 v2, v2, 0x1

    .line 912
    .line 913
    goto/16 :goto_13

    .line 914
    .line 915
    :cond_28
    invoke-virtual {v7, v10}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 916
    .line 917
    .line 918
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 919
    .line 920
    .line 921
    goto/16 :goto_13

    .line 922
    .line 923
    :cond_29
    move v5, v2

    .line 924
    :cond_2a
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 925
    .line 926
    .line 927
    move-result v1

    .line 928
    if-nez v1, :cond_2b

    .line 929
    .line 930
    new-instance v1, Lp1/p;

    .line 931
    .line 932
    invoke-direct {v1, v0, v4, v5}, Lp1/p;-><init>(Ljava/util/ArrayList;II)V

    .line 933
    .line 934
    .line 935
    return-object v1

    .line 936
    :cond_2b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 937
    .line 938
    const-string v1, "No valid accounts found in file"

    .line 939
    .line 940
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 941
    .line 942
    .line 943
    throw v0

    .line 944
    :cond_2c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 945
    .line 946
    const-string v1, "File is empty"

    .line 947
    .line 948
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 949
    .line 950
    .line 951
    throw v0
.end method
