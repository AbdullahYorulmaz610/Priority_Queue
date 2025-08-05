import java.util.*;

// Xəstə sinfi
class Patient {
    private String name;
    private int priority;  // 1=təcili, 2=orta, 3=gözləyə bilər
    private String problem;

    // Constructor
    public Patient(String name, int priority, String problem) {
        this.name = name;
        this.priority = priority;
        this.problem = problem;
    }

    // Getters
    public String getName() { return name; }
    public int getPriority() { return priority; }
    public String getProblem() { return problem; }

    // Prioriteti string olaraq qaytarır
    public String getPriorityText() {
        switch(priority) {
            case 1: return "TƏCİLİ";
            case 2: return "ORTA";
            case 3: return "GÖZLƏYƏ BİLƏR";
            default: return "NAMƏlUM";
        }
    }

    // toString metodu
    @Override
    public String toString() {
        return name + " (" + getPriorityText() + " - " + problem + ")";
    }
}

public class Main {

    // Xəstə əlavə etmək metodu
    public static void addPatient(PriorityQueue<Patient> patients, String name, int priority, String problem) {
        Patient patient = new Patient(name, priority, problem);
        patients.add(patient);

        System.out.println("➕ Əlavə edildi: " + patient);
        System.out.println("Növbədə " + patients.size() + " xəstə var");
        System.out.println("---");
    }

    // Növbəni göstərmək metodu
    public static void showQueue(PriorityQueue<Patient> patients) {
        System.out.println("🏥 CARI TƏCİLİ YARDIM NÖVBƏSİ:");
        if (patients.isEmpty()) {
            System.out.println("Növbə boşdur");
        } else {
            System.out.println("Növbədə " + patients.size() + " xəstə var:");

            // PriorityQueue-nu kopyalayırıq çünki peek() sıranı pozur
            PriorityQueue<Patient> temp = new PriorityQueue<>(
                    (p1, p2) -> Integer.compare(p1.getPriority(), p2.getPriority())
            );
            temp.addAll(patients);

            int count = 1;
            while (!temp.isEmpty()) {
                Patient patient = temp.poll();
                System.out.println(count + ". " + patient);
                count++;
            }
        }
        System.out.println("========================");
    }

    // Xəstəni müalicə etmək (növbədən çıxarmaq)
    public static void treatPatient(PriorityQueue<Patient> patients) {
        if (patients.isEmpty()) {
            System.out.println("❌ Növbədə xəstə yoxdur");
        } else {
            Patient patient = patients.poll();  // Ən yüksək prioritetli xəstəni çıxar
            System.out.println("🩺 Müalicə edilir: " + patient);
            System.out.println("Növbədə " + patients.size() + " xəstə qaldı");
        }
        System.out.println("---");
    }

    public static void main(String[] args) {

        System.out.println("🏥 XƏSTƏXANANİN TƏCİLİ YARDIM SİSTEMİ 🏥\n");

        // PriorityQueue yaradırıq (kiçik rəqəm = yüksək prioritet)
        PriorityQueue<Patient> patients = new PriorityQueue<>(
                (p1, p2) -> Integer.compare(p1.getPriority(), p2.getPriority())
        );

        System.out.println("📋 PRİORİTET SƏVİYYƏLƏRİ:");
        System.out.println("1 = TƏCİLİ (ən yüksək prioritet)");
        System.out.println("2 = ORTA");
        System.out.println("3 = GÖZLƏYƏ BİLƏR (ən aşağı prioritet)");
        System.out.println("========================\n");

        // Xəstələr müxtəlif sıra ilə gəlir
        System.out.println("👥 XƏSTƏLƏR GƏLİR:");
        addPatient(patients, "Əli", 2, "Qırıq qol");
        addPatient(patients, "Fatimə", 1, "Ürək tutması");  // Təcili!
        addPatient(patients, "Rəşad", 3, "Soyuqdəymə");
        addPatient(patients, "Ayşə", 1, "Qəza zədəsi");    // Təcili!
        addPatient(patients, "Məhəmməd", 2, "Yüksək hərarət");

        System.out.println();
        showQueue(patients);

        System.out.println("\n🩺 MÜALİCƏ PROSESI BAŞLAYIR:");

        // Xəstələr prioritet sırası ilə müalicə olunur
        treatPatient(patients);  // İlk təcili xəstə
        treatPatient(patients);  // İkinci təcili xəstə
        treatPatient(patients);  // İlk orta xəstə

        System.out.println();
        showQueue(patients);

        treatPatient(patients);  // İkinci orta xəstə
        treatPatient(patients);  // Gözləyə bilən xəstə

        System.out.println();
        showQueue(patients);

        // Yeni təcili xəstə gəlir
        System.out.println("\n🚨 YENİ TƏCİLİ XƏSTƏ GƏLDİ:");
        addPatient(patients, "Leyla", 1, "Zəhərlənmə");

        System.out.println();
        showQueue(patients);

        treatPatient(patients);  // Yeni təcili xəstə dərhal müalicə olunur

        System.out.println("\n✅ Bütün xəstələr müalicə olundu!");
        showQueue(patients);
    }
}