import model.Polaznik;
import model.ProgramObrazovanja;
import model.Upis;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.w3c.dom.ls.LSOutput;
import util.HibernateUtil;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String... args) {
        Scanner sc = new Scanner(System.in);
        int i;
        HibernateUtil.getSf();

            do {
                System.out.println("Izbornik:\n1.DodajPolaznika\n2.Dodaj program obrazovanja\n3.Upis polaznika u program obrazovanja" +
                        "\n4.Prebaci polaznika iz jednog programa u drugi\n5.Ispis polaznika po odabranom PO\n6.Zatvor");
                i = sc.nextInt();
                sc.nextLine();
                if(i == 1) {
                    System.out.println("Upisi ime polaznika:\n");
                    String inptIme = sc.nextLine();
                    System.out.println("Unesi prezime polaznika:\n");
                    String inptPrezime = sc.nextLine();
                    dodajPolaznika(inptIme, inptPrezime);
                }else if(i == 2) {
                    System.out.println("Unesi naziv programa obrazovanja:\n");
                    String inptNaziv = sc.nextLine();
                    System.out.println("Unesi CSVET:\n");
                    int inptCsvet = sc.nextInt();
                    sc.nextLine();
                    dodajPO(inptNaziv, inptCsvet);
                }else if(i == 3) {
                    System.out.println("Unesi ID polaznika:\n");
                    int inputID = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Unesi ID programa obrazovanja:\n");
                    int inputPOID = sc.nextInt();
                    sc.nextLine();
                    upisiPolaznikaUPO(inputID, inputPOID);
                }else if(i == 4) {
                    System.out.println("Unesi ime polaznika:\n");
                    String inputIme = sc.nextLine();
                    System.out.println("Unesi prezime polaznika:\n");
                    String inputPrezime = sc.nextLine();
                    System.out.println("Unesi naziv trenutnog programa obrazovanja:\n");
                    String inputTrenutni = sc.nextLine();
                    System.out.println("Unesi novi program obrazovanja:\n");
                    String inputNovi = sc.nextLine();
                    prebacivanjePolaznika(inputIme, inputPrezime, inputTrenutni, inputNovi);
                }else if(i == 5) {
                    System.out.println("Unesi naziv programa obrazovanja:\n");
                    String inputNaziv = sc.nextLine();
                    listaPolaznikaPoProgramuObrazovanja(inputNaziv);
                }else{i=0;}
            } while (i != 0);

            HibernateUtil.shutdown();
    }

    public static void dodajPolaznika(String ime, String prezime) {
        try (Session session = HibernateUtil.getSf().openSession()) {
            Transaction trans = session.beginTransaction();
            try {
                Polaznik p = new Polaznik();
                p.setIme(ime);
                p.setPrezime(prezime);
                session.persist(p);
                trans.commit();
                System.out.println("Polaznik uspjesno dodan!");
            } catch (Exception e) {
                trans.rollback();
                e.printStackTrace();
            }
        }
    }

    public static void dodajPO(String naziv, int csvet) {
            try(Session sess = HibernateUtil.getSf().openSession()) {
                Transaction trans = sess.beginTransaction();
                try{
                    ProgramObrazovanja po = new ProgramObrazovanja();
                    po.setNaziv(naziv);
                    po.setCsvet(csvet);
                    sess.persist(po);
                    trans.commit();
                    System.out.println("Program obrazovanja uspjesno dodan!");
                }catch(Exception e) {
                    trans.rollback();
                    e.printStackTrace();
                }
            }
        }

    public static void upisiPolaznikaUPO(int polaznikID, int programObrazovanjaID) {
        try(Session sess = HibernateUtil.getSf().openSession()) {
            Transaction trans = sess.beginTransaction();
            try{
                Polaznik polaznik = sess.get(Polaznik.class, polaznikID);
                ProgramObrazovanja PO = sess.get(ProgramObrazovanja.class, programObrazovanjaID);
                Upis upis = new Upis();
                upis.setPolaznik(polaznik);
                upis.setProgramObrazovanja(PO);
                sess.persist(upis);
                trans.commit();
                System.out.println("Polaznik je dodan u program obrazovanja!");
            }catch(Exception e) {
                trans.rollback();
                e.printStackTrace();
            }
        }
    }

    public static void prebacivanjePolaznika(String ime, String prezime, String nazivTrenutnogPrograma, String nazivNovogPO) {
        try(Session sess = HibernateUtil.getSf().openSession()) {
            Transaction trans = sess.beginTransaction();
            try{
                Polaznik polaznik = sess.createQuery("FROM Polaznik WHERE ime = :ime AND prezime = :prezime", Polaznik.class)
                        .setParameter("ime", ime)
                        .setParameter("prezime", prezime)
                        .getSingleResult();

                ProgramObrazovanja noviPO = sess.createQuery("FROM ProgramObrazovanja WHERE naziv = :naziv", ProgramObrazovanja.class)
                        .setParameter("naziv", nazivNovogPO)
                        .getSingleResult();

                List<Upis> upisi = polaznik.getUpisi();
                Upis upis = null;
                for(Upis u : upisi) {
                    if(u.getProgramObrazovanja().getNaziv().equals(nazivTrenutnogPrograma) ) {
                        upis = u;
                        break;
                    }
                }
                upis.setProgramObrazovanja(noviPO);
                trans.commit();
                System.out.println("polaznik " + polaznik.getIme() +" "+ polaznik.getPrezime() + " je uspjesno upisan u " +
                         noviPO.getNaziv()+ " a ispisan iz " +nazivTrenutnogPrograma);
            }catch(Exception e) {
                trans.rollback();
                e.printStackTrace();
            }
        }
    }

    public static void listaPolaznikaPoProgramuObrazovanja(String nazivPO) {
        try(Session sess = HibernateUtil.getSf().openSession()) {
                ProgramObrazovanja po = sess.createQuery("FROM ProgramObrazovanja WHERE naziv = :naziv", ProgramObrazovanja.class)
                        .setParameter("naziv", nazivPO)
                        .getSingleResult();
                List<Upis> upisi = po.getUpisi();
                for(Upis u : upisi) {
                    System.out.println(u.getPolaznik().getIme()+" "+u.getPolaznik().getPrezime());
                }
            }catch(Exception e) {
                e.printStackTrace();
            }
        }
}
