package getters_setters;

public class Reloj {
	private int h,m,s;

    public void setHora(int h){ if(h>=0&&h<=23)this.h=h; }
    public void setMinuto(int m){ if(m>=0&&m<=59)this.m=m; }
    public void setSegundo(int s){ if(s>=0&&s<=59)this.s=s; }

    public String mostrarHora(){
        return String.format("%02d:%02d:%02d",h,m,s);
    }

}
