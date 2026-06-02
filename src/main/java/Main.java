import model.Polaznik;
import model.ProgramObrazovanja;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

import java.util.Scanner;

public class Main {
    public static void main(String... args) {
        Scanner sc = new Scanner(System.in);
        int i;
        do{

            System.out.println("Izbornik:\n1.DodajPolaznika\n2.Dodaj program obrazovanja\n3.Upis polaznika u program obrazovanja" +
                    "\n4.Prebaci polaznika iz jednog programa u drugi\n5.Ispis polaznika po odabranom PO\n6.Zatvor");

        } while(i != 6);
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
}
