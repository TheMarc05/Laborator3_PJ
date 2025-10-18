package Lab3;

public class Parabola {
    private int a;
    private int b;
    private int c;

    public Parabola(int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public Punct calculeazaVarf(){
        double x = -((double) b /2*a);
        double y = (double) (-b * b + 4 * a * c) /(4 * a);

        return new Punct(x, y);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("f(x) = ");

        if(a == 1){
            sb.append("x^2");
        } else if(a == -1){
            sb.append("-x^2");
        } else {
            sb.append(a).append("x^2");
        }

        if(b > 0){
            if(b == 1){
                sb.append(" + x");
            }else {
                sb.append(" + ").append(b).append("x");
            }
        }else if(b < 0){
            if(b == -1){
                sb.append(" - x");
            }else {
                sb.append(" ").append(b).append("x");
            }
        }

        if(c > 0){
            sb.append(" + ").append(c);
        }else if(c < 0){
            sb.append(" ").append(c);
        }

        return sb.toString();
    }

    public Punct mijlocSegment(Parabola p){
        Punct varf1 = this.calculeazaVarf();
        Punct varf2 = p.calculeazaVarf();

        double x =  (varf1.getX() + varf2.getX()) / 2;
        double y =  (varf1.getY() + varf2.getY()) / 2;

        return new Punct(x, y);
    }

    public static Punct mijlocSegment2(Parabola p1, Parabola p2){
        Punct varf1 = p1.calculeazaVarf();
        Punct varf2 = p2.calculeazaVarf();

        double x =  (varf1.getX() + varf2.getX()) / 2;
        double y =  (varf1.getY() + varf2.getY()) / 2;

        return new Punct(x, y);
    }

    public double lungimeSegment(Parabola p){
        Punct varf1 = this.calculeazaVarf();
        Punct varf2 = p.calculeazaVarf();

        return Math.hypot(varf2.getX() - varf1.getX(), varf2.getY() - varf1.getY());
    }

    public static double lungimeSegment2(Parabola p1, Parabola p2){
        Punct varf1 = p1.calculeazaVarf();
        Punct varf2 = p2.calculeazaVarf();

        return Math.hypot(varf2.getX() - varf1.getX(), varf2.getY() - varf1.getY());
    }
}
