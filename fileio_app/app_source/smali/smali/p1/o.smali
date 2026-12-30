.class public abstract Lp1/o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LL1/e;

.field public static final b:LL1/e;

.field public static final c:LL1/e;

.field public static final d:LL1/e;

.field public static final e:LL1/e;

.field public static final f:LL1/e;

.field public static final g:LL1/e;

.field public static final h:LL1/e;

.field public static final i:LL1/e;

.field public static final j:LL1/e;

.field public static final k:LL1/e;

.field public static final l:LL1/e;

.field public static final m:LL1/e;

.field public static final n:LL1/e;

.field public static final o:LL1/e;

.field public static final p:LL1/e;

.field public static final q:LL1/e;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LL1/e;

    .line 2
    .line 3
    const-string v1, "^\\[(\\d{2}:\\d{2}):\\d{2}]\\s*(.*)$"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LL1/e;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lp1/o;->a:LL1/e;

    .line 9
    .line 10
    new-instance v0, LL1/e;

    .line 11
    .line 12
    const-string v1, "^\\[[^]]*?(\\d{2}:\\d{2}):\\d{2}[^]]*]\\s*(?:INFO|SUCCESS|WARN|ERROR|DEBUG)?\\s*(.*)$"

    .line 13
    .line 14
    invoke-direct {v0, v1}, LL1/e;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lp1/o;->b:LL1/e;

    .line 18
    .line 19
    new-instance v0, LL1/e;

    .line 20
    .line 21
    const-string v1, "^(?:INFO|SUCCESS|WARN|WARNING|ERROR|DEBUG)\\s+(?:\\[[^]]*]\\s*)?(.*)$"

    .line 22
    .line 23
    invoke-direct {v0, v1}, LL1/e;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lp1/o;->c:LL1/e;

    .line 27
    .line 28
    new-instance v0, LL1/e;

    .line 29
    .line 30
    const-string v1, "^.*?\\(\\d+\\):\\s*Honor\\s+(\\d+)/100\\s*\\|\\s*RP\\s+(\\d+).*$"

    .line 31
    .line 32
    invoke-direct {v0, v1}, LL1/e;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lp1/o;->d:LL1/e;

    .line 36
    .line 37
    new-instance v0, LL1/e;

    .line 38
    .line 39
    const-string v1, "^\\[Squad\\s+(\\d+)]\\s*Player\\s*\\[\\d+/\\d+]:\\s*(.+?)\\s+logged in.*$"

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    invoke-direct {v0, v1, v2}, LL1/e;-><init>(Ljava/lang/String;I)V

    .line 43
    .line 44
    .line 45
    sput-object v0, Lp1/o;->e:LL1/e;

    .line 46
    .line 47
    new-instance v0, LL1/e;

    .line 48
    .line 49
    const-string v1, "^Starting\\s+(BR[\\s_]+RANK|BR[\\s_]+CLASSIC|CS[\\s_]+RANK)\\s*\\((\\d+)\\s*squad\\(s\\)\\)\\s*-\\s*Unlimited.*$"

    .line 50
    .line 51
    invoke-direct {v0, v1, v2}, LL1/e;-><init>(Ljava/lang/String;I)V

    .line 52
    .line 53
    .line 54
    sput-object v0, Lp1/o;->f:LL1/e;

    .line 55
    .line 56
    new-instance v0, LL1/e;

    .line 57
    .line 58
    const-string v1, "^Checking Honor Score for (\\d+) account\\(s\\).*$"

    .line 59
    .line 60
    invoke-direct {v0, v1, v2}, LL1/e;-><init>(Ljava/lang/String;I)V

    .line 61
    .line 62
    .line 63
    sput-object v0, Lp1/o;->g:LL1/e;

    .line 64
    .line 65
    new-instance v0, LL1/e;

    .line 66
    .line 67
    const-string v1, "^\\[Squad\\s+(\\d+)]\\s*(?:Match\\s*#(\\d+)/Unlimited.*(?:found|Bots in game)|.*Entering arena).*$"

    .line 68
    .line 69
    invoke-direct {v0, v1, v2}, LL1/e;-><init>(Ljava/lang/String;I)V

    .line 70
    .line 71
    .line 72
    sput-object v0, Lp1/o;->h:LL1/e;

    .line 73
    .line 74
    new-instance v0, LL1/e;

    .line 75
    .line 76
    const-string v1, "^\\[Squad\\s+(\\d+)]\\s*Match\\s*#(\\d+)/Unlimited:\\s*Bots in game.*$"

    .line 77
    .line 78
    invoke-direct {v0, v1, v2}, LL1/e;-><init>(Ljava/lang/String;I)V

    .line 79
    .line 80
    .line 81
    sput-object v0, Lp1/o;->i:LL1/e;

    .line 82
    .line 83
    new-instance v0, LL1/e;

    .line 84
    .line 85
    const-string v1, "^\\[Squad\\s+(\\d+)]\\s*Match\\s*#(\\d+):\\s*Landed on map.*$"

    .line 86
    .line 87
    invoke-direct {v0, v1, v2}, LL1/e;-><init>(Ljava/lang/String;I)V

    .line 88
    .line 89
    .line 90
    sput-object v0, Lp1/o;->j:LL1/e;

    .line 91
    .line 92
    new-instance v0, LL1/e;

    .line 93
    .line 94
    const-string v1, "^\\[Squad\\s+(\\d+)]\\s*Finished\\.?$"

    .line 95
    .line 96
    invoke-direct {v0, v1, v2}, LL1/e;-><init>(Ljava/lang/String;I)V

    .line 97
    .line 98
    .line 99
    sput-object v0, Lp1/o;->k:LL1/e;

    .line 100
    .line 101
    new-instance v0, LL1/e;

    .line 102
    .line 103
    const-string v1, "^\\[Squad\\s+(\\d+)]\\s*Player\\s+.*sign-in failed.*$"

    .line 104
    .line 105
    invoke-direct {v0, v1, v2}, LL1/e;-><init>(Ljava/lang/String;I)V

    .line 106
    .line 107
    .line 108
    sput-object v0, Lp1/o;->l:LL1/e;

    .line 109
    .line 110
    new-instance v0, LL1/e;

    .line 111
    .line 112
    const-string v1, "^\\[Squad\\s+(\\d+)]\\s*Login incomplete.*$"

    .line 113
    .line 114
    invoke-direct {v0, v1, v2}, LL1/e;-><init>(Ljava/lang/String;I)V

    .line 115
    .line 116
    .line 117
    sput-object v0, Lp1/o;->m:LL1/e;

    .line 118
    .line 119
    new-instance v0, LL1/e;

    .line 120
    .line 121
    const-string v1, "^(?:.*?)\\s*\\([^)]*\\):\\s*sign-in network error.*$|^Honor unavailable$"

    .line 122
    .line 123
    invoke-direct {v0, v1, v2}, LL1/e;-><init>(Ljava/lang/String;I)V

    .line 124
    .line 125
    .line 126
    sput-object v0, Lp1/o;->n:LL1/e;

    .line 127
    .line 128
    new-instance v0, LL1/e;

    .line 129
    .line 130
    const-string v1, "rate limited\\s*\\(HTTP\\s*429\\)|too many requests"

    .line 131
    .line 132
    invoke-direct {v0, v1, v2}, LL1/e;-><init>(Ljava/lang/String;I)V

    .line 133
    .line 134
    .line 135
    sput-object v0, Lp1/o;->o:LL1/e;

    .line 136
    .line 137
    new-instance v0, LL1/e;

    .line 138
    .line 139
    const-string v1, "^All\\s+(\\d+)\\s+accounts\\s+ready(?:\\s+across\\s+(\\d+)\\s+squads?)?[!.]*$"

    .line 140
    .line 141
    invoke-direct {v0, v1, v2}, LL1/e;-><init>(Ljava/lang/String;I)V

    .line 142
    .line 143
    .line 144
    sput-object v0, Lp1/o;->p:LL1/e;

    .line 145
    .line 146
    new-instance v0, LL1/e;

    .line 147
    .line 148
    const-string v1, "^\\s*\\[?(?:INFO|SUCCESS|WARN|WARNING|ERROR|DEBUG)\\]?[\\s:|\\-\u2013]+"

    .line 149
    .line 150
    invoke-direct {v0, v1, v2}, LL1/e;-><init>(Ljava/lang/String;I)V

    .line 151
    .line 152
    .line 153
    sput-object v0, Lp1/o;->q:LL1/e;

    .line 154
    .line 155
    return-void
.end method

.method public static final a(LD1/t;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string v1, "|"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "toLowerCase(...)"

    .line 28
    .line 29
    invoke-static {v0, v1}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v1, "\\s+"

    .line 33
    .line 34
    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const-string v2, "compile(...)"

    .line 39
    .line 40
    invoke-static {v1, v2}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v1, " "

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-string v1, "replaceAll(...)"

    .line 54
    .line 55
    invoke-static {v0, v1}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, LD1/t;->d:Ljava/lang/Object;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_0

    .line 65
    .line 66
    return-void

    .line 67
    :cond_0
    if-eqz p7, :cond_1

    .line 68
    .line 69
    invoke-virtual {p1, p7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-nez p1, :cond_1

    .line 74
    .line 75
    return-void

    .line 76
    :cond_1
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    if-nez p1, :cond_2

    .line 81
    .line 82
    return-void

    .line 83
    :cond_2
    iput-object v0, p0, LD1/t;->d:Ljava/lang/Object;

    .line 84
    .line 85
    const/4 p0, 0x0

    .line 86
    if-eqz p4, :cond_4

    .line 87
    .line 88
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    const/4 p2, 0x5

    .line 93
    if-lt p1, p2, :cond_3

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_3
    const/4 p4, 0x0

    .line 97
    :goto_0
    if-eqz p4, :cond_4

    .line 98
    .line 99
    invoke-virtual {p4, p0, p2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    const-string p2, "substring(...)"

    .line 104
    .line 105
    invoke-static {p1, p2}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_4
    const-string p1, "--:--"

    .line 110
    .line 111
    :goto_1
    invoke-virtual {p5}, Ljava/lang/String;->length()I

    .line 112
    .line 113
    .line 114
    move-result p2

    .line 115
    const/4 p4, 0x7

    .line 116
    if-gt p4, p2, :cond_5

    .line 117
    .line 118
    invoke-virtual {p5}, Ljava/lang/String;->length()I

    .line 119
    .line 120
    .line 121
    move-result p2

    .line 122
    invoke-virtual {p5, p0, p2}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    goto :goto_3

    .line 127
    :cond_5
    new-instance p0, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {p0, p4}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {p5}, Ljava/lang/String;->length()I

    .line 136
    .line 137
    .line 138
    move-result p2

    .line 139
    sub-int/2addr p4, p2

    .line 140
    const/4 p2, 0x1

    .line 141
    if-gt p2, p4, :cond_6

    .line 142
    .line 143
    :goto_2
    const/16 p5, 0x20

    .line 144
    .line 145
    invoke-virtual {p0, p5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    if-eq p2, p4, :cond_6

    .line 149
    .line 150
    add-int/lit8 p2, p2, 0x1

    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_6
    :goto_3
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    new-instance p2, Ljava/lang/StringBuilder;

    .line 158
    .line 159
    const-string p4, "["

    .line 160
    .line 161
    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    const-string p1, "]  "

    .line 168
    .line 169
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {p2, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    invoke-virtual {p3, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    return-void
.end method
