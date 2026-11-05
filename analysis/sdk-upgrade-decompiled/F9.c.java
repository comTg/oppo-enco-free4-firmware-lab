package F9;
public final class c implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic android.content.Context b;

    public c(int p1, android.content.Context p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        android.content.Context v3 = this.b;
        if (this.a != 14) {
            android.widget.Toast.makeText(v3, 2131887267, 0).show();
            return;
        } else {
            android.widget.Toast.makeText(v3, 2131887265, 0).show();
            return;
        }
    }
}
