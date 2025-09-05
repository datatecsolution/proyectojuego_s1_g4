public void recibirDanio(int cantidad) {
        salud = salud - cantidad;
        if (salud < 0)
            salud = 0;
}

public int atacar() {
        return fuerza;
    }

public boolean estaVivo() {
        return salud = 0;

    }

public Enemigo(String nombre, int salud) {
        this.nombre = nombre;
        this.salud = salud;
        this.fuerza = new Random().nextInt(5) + 5; // Ataque aleatorio entre 5 y 10
    }

public String getNombre() {
        return nombre;
    }

    public int getSalud() {
        return salud;
    }
