//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    ArrayList<Alumno> listaAlumnos = new ArrayList<>();
    Alumno Alumno1 = new Alumno("Luis",2);
    Alumno Alumno2 = new Alumno("Roberto",4);
    Alumno Alumno3 = new Alumno("Carlos",3);
    listaAlumnos.add(Alumno1);
    listaAlumnos.add(Alumno2);
    listaAlumnos.add(Alumno3);
    System.out.println(listaAlumnos);
    System.out.println("nombre en el índice 2: " + listaAlumnos.get(2).getNombre());
    // Remove
    listaAlumnos.remove(1);
    System.out.println("El alumno eliminado índice 1 = alumno "+ listaAlumnos.get(1).getNombre());
    System.out.println(listaAlumnos);
    //Cambiamos el nombre alumno Luis a Luis Angel
    listaAlumnos.get(0).setNombre("Luis Angel");
    System.out.println("El alumno modificado cambio a: "+listaAlumnos.get(0).getNombre());
    //Sustituimos por completo el alumnos Luis Angel por Ricardo
    Alumno1.setNombre("Ricardo");
    listaAlumnos.set(0,Alumno1);
    System.out.println("Nuestro alumno 1 se llama Ricardo");
    System.out.println("El índice cero de nuestra lista es: "+listaAlumnos);
    //tamaño de la lista con .size();
    System.out.println("El tamaño de la lista es: "+listaAlumnos.size());

    for(int i = 0; i<listaAlumnos.size(); i++)
    {
        System.out.println("El alumno en el índice "+i +" es: "+listaAlumnos.get(i));
    }

    for (Alumno alumno: listaAlumnos){
        System.out.println(""+alumno);
        //para solo obtener un dato usamos get, ejemplo, .getNombre()
    }
}
