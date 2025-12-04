import java.util.*;

class KuantumCokusuException extends RuntimeException {
    public KuantumCokusuException(String id) {
        super("Kuantum çöküşü! Patlayan nesne ID: " + id);
    }
}

interface IKritik {
    void acilDurumSogutmasi();
}

abstract class KuantumNesnesi {
    private String ID;
    private double stabilite;
    private int tehlikeSeviyesi;

    public KuantumNesnesi(String id, double baslangicStabilite, int tehlike) {
        this.ID = id;
        if (baslangicStabilite < 0 || baslangicStabilite > 100)
            throw new IllegalArgumentException();
        this.stabilite = baslangicStabilite;
        this.tehlikeSeviyesi = tehlike;
    }

    public String getID() {
        return ID;
    }

    public double getStabilite() {
        return stabilite;
    }

    public int getTehlikeSeviyesi() {
        return tehlikeSeviyesi;
    }

    protected void azaltStabilite(double miktar) {
        double yeni = stabilite - miktar;
        if (yeni <= 0)
            throw new KuantumCokusuException(ID);
        stabilite = yeni;
    }

    protected void arttirStabilite(double miktar) {
        stabilite = Math.min(100, stabilite + miktar);
    }

    public abstract void analizEt();

    public String durumBilgisi() {
        return "ID: " + ID + " | Stabilite: " + String.format("%.1f", stabilite) + "% | Tehlike: " + tehlikeSeviyesi;
    }
}

class VeriPaketi extends KuantumNesnesi {
    public VeriPaketi(String id) {
        super(id, 100, 1);
    }

    public void analizEt() {
        azaltStabilite(5);
        System.out.println("Veri içeriği okundu.");
    }
}

class KaranlikMadde extends KuantumNesnesi implements IKritik {
    public KaranlikMadde(String id) {
        super(id, 80, 7);
    }

    public void analizEt() {
        azaltStabilite(15);
        System.out.println("Karanlık madde analiz edildi.");
    }

    public void acilDurumSogutmasi() {
        arttirStabilite(50);
        System.out.println("Karanlık madde soğutuldu.");
    }
}

class AntiMadde extends KuantumNesnesi implements IKritik {
    public AntiMadde(String id) {
        super(id, 60, 10);
    }

    public void analizEt() {
        azaltStabilite(25);
        System.out.println("Evrenin dokusu titriyor...");
    }

    public void acilDurumSogutmasi() {
        arttirStabilite(50);
        System.out.println("Antimadde aşırı soğutuldu.");
    }
}

public class KuantumAmbari {
    static Scanner sc = new Scanner(System.in);
    static Random rnd = new Random();
    static List<KuantumNesnesi> envanter = new ArrayList<>();

    public static void main(String[] args) {
        try {
            while (true) {
                System.out.println("\nKUANTUM AMBARI KONTROL PANELİ");
                System.out.println("1. Yeni Nesne Ekle");
                System.out.println("2. Tüm Envanteri Listele");
                System.out.println("3. Nesneyi Analiz Et (ID ile)");
                System.out.println("4. Acil Durum Soğutması Yap (ID ile)");
                System.out.println("5. Çıkış");
                System.out.print("Seçiminiz: ");
                String secim = sc.nextLine();
                switch (secim) {
                    case "1":
                        yeniNesneEkle();
                        break;
                    case "2":
                        listele();
                        break;
                    case "3":
                        analizIstegi();
                        break;
                    case "4":
                        sogutmaIstegi();
                        break;
                    case "5":
                        return;
                    default:
                        System.out.println("Geçersiz seçim.");
                        break;
                }
            }
        } catch (KuantumCokusuException e) {
            System.out.println("\nSİSTEM ÇÖKTÜ! TAHLİYE BAŞLATILIYOR...");
        }
    }

    static void yeniNesneEkle() {
        int tip = rnd.nextInt(3);
        String id = UUID.randomUUID().toString().split("-")[0];
        KuantumNesnesi n;
        if (tip == 0)
            n = new VeriPaketi(id);
        else if (tip == 1)
            n = new KaranlikMadde(id);
        else
            n = new AntiMadde(id);
        envanter.add(n);
        System.out.println("Yeni nesne eklendi: " + n.durumBilgisi());
    }

    static void listele() {
        System.out.println("\n--- ENVANTER ---");
        for (KuantumNesnesi n : envanter)
            System.out.println(n.durumBilgisi());
    }

    static KuantumNesnesi bulById(String id) {
        for (KuantumNesnesi n : envanter)
            if (n.getID().equals(id))
                return n;
        return null;
    }

    static void analizIstegi() {
        System.out.print("Analiz edilecek nesne ID: ");
        String id = sc.nextLine();
        KuantumNesnesi n = bulById(id);
        if (n == null) {
            System.out.println("Bulunamadı.");
            return;
        }
        n.analizEt();
        System.out.println("Analiz tamamlandı. Yeni durum: " + n.durumBilgisi());
    }

    static void sogutmaIstegi() {
        System.out.print("Soğutulacak nesne ID: ");
        String id = sc.nextLine();
        KuantumNesnesi n = bulById(id);
        if (n == null) {
            System.out.println("Bulunamadı.");
            return;
        }
        if (n instanceof IKritik) {
            ((IKritik) n).acilDurumSogutmasi();
            System.out.println("Soğutma uygulandı. Yeni durum: " + n.durumBilgisi());
        } else {
            System.out.println("Bu nesne soğutulamaz!");
        }
    }
}
