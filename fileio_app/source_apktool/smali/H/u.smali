.class public final LH/u;
.super LH/C;
.source "SourceFile"


# static fields
.field public static final c:LH/u;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LH/u;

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
    sput-object v0, LH/u;->c:LH/u;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(LA/p;LF0/n;LG/H0;LG/t;)V
    .locals 0

    .line 1
    iget p1, p3, LG/H0;->n:I

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p3}, LG/H0;->z()V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput p1, p3, LG/H0;->t:I

    .line 10
    .line 11
    invoke-virtual {p3}, LG/H0;->m()I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    iget p4, p3, LG/H0;->h:I

    .line 16
    .line 17
    sub-int/2addr p2, p4

    .line 18
    iput p2, p3, LG/H0;->u:I

    .line 19
    .line 20
    iput p1, p3, LG/H0;->i:I

    .line 21
    .line 22
    iput p1, p3, LG/H0;->j:I

    .line 23
    .line 24
    iput p1, p3, LG/H0;->o:I

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    const-string p1, "Cannot reset when inserting"

    .line 28
    .line 29
    invoke-static {p1}, LG/d;->u(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const/4 p1, 0x0

    .line 33
    throw p1
.end method
