public interface Loggabile {
    // Costante: implicitamente public static final
    String PREFISSO = "[LOG] ";

    String getInfo();

    // Metodo default: chi implementa Loggabile lo eredita già pronto
    default void log() {
        System.out.println(PREFISSO + getInfo());
    }

    // Metodo static: si chiama con Loggabile.logTutti(...)
    static void logTutti(Loggabile[] elementi) {
        for (Loggabile e : elementi) {
            e.log();
        }
    }
}
