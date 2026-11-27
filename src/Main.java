void main() throws InterruptedException {
    Thread ostep = new Thread(() -> {
        System.out.println("Princ Oštěp říká, že má hotovo.");
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    });

    Thread dan = new Thread(() -> {
        System.out.println("Princ Dan dochystal hostinu.");
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    });

    Thread kuba = new Thread(() -> {
        System.out.println("Princ Kuba přivítal všechny hosty.");
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    });

    ostep.start();
    dan.start();
    kuba.start();
    ostep.join();
    dan.join();
    kuba.join();
    System.out.println("Královna Jita děkuje za přípravy a zahajuje ples.");

    Thread princMisa = new Thread(new ZakleteDvere("Princ Míša",10,99));
    Thread princLukas = new Thread(new ZakleteDvere("Princ Lukáš",100,200));
    Thread princeStepan= new Thread(new ZakleteDvere("Prince Štěpán",700,800));
    Thread princVasek= new Thread(new ZakleteDvere("Princ Vašek",300,500));

    princMisa.start();
    princLukas.start();
    princeStepan.start();
    princVasek.start();

    princMisa.join();
    princLukas.join();
    princeStepan.join();
    princVasek.join();
    System.out.println("Všechny chodby byly prozkoumány.");





}
