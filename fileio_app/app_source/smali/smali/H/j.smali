.class public final LH/j;
.super LH/C;
.source "SourceFile"


# static fields
.field public static final c:LH/j;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LH/j;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x3

    .line 5
    invoke-direct {v0, v1, v1, v2}, LH/C;-><init>(III)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LH/j;->c:LH/j;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(LA/p;LF0/n;LG/H0;LG/t;)V
    .locals 0

    .line 1
    const-string p1, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>"

    .line 2
    .line 3
    invoke-static {p2, p1}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :goto_0
    iget p1, p3, LG/H0;->v:I

    .line 7
    .line 8
    if-gez p1, :cond_0

    .line 9
    .line 10
    iget p4, p3, LG/H0;->u:I

    .line 11
    .line 12
    if-gtz p4, :cond_1

    .line 13
    .line 14
    :cond_0
    if-nez p1, :cond_2

    .line 15
    .line 16
    :cond_1
    invoke-virtual {p3}, LG/H0;->i()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_2
    invoke-virtual {p3}, LG/H0;->D()V

    .line 21
    .line 22
    .line 23
    iget p1, p3, LG/H0;->v:I

    .line 24
    .line 25
    iget-object p4, p3, LG/H0;->b:[I

    .line 26
    .line 27
    invoke-virtual {p3, p1}, LG/H0;->p(I)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-static {p4, p1}, LG/d;->m([II)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_3

    .line 36
    .line 37
    invoke-virtual {p2}, LF0/n;->C()V

    .line 38
    .line 39
    .line 40
    :cond_3
    invoke-virtual {p3}, LG/H0;->i()V

    .line 41
    .line 42
    .line 43
    goto :goto_0
.end method
