import java.io.File;
import java.util.List;
import java.util.ArrayList;
import java.util.UUID;

public class DocumentProcessor implements DocumentSubject {
    private List<DocumentObserver> observers = new ArrayList<>();

    @Override
    public void addObserver(DocumentObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(DocumentObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(DocumentJob job, String statusMessage) {
        for (DocumentObserver obs : observers) {
            obs.update(job, statusMessage);
        }
    }

    public void processDocument(DocumentJob job) {
        System.out.println("Iniciando procesamiento del trabajo...");

        if (job.getRequestingUser() == null) {
            notifyObservers(job, "Error: Usuario no especificado.");
            return;
        }

        File file = new File(job.getSourceFilePath());
        if (!file.exists()) {
            notifyObservers(job, "Error: El archivo no existe.");
            return;
        }

        if (job.isHighPriority() && !"Premium".equals(job.getRequestingUser().getPlan())) {
            notifyObservers(job, "Error: Solo usuarios Premium pueden usar alta prioridad.");
            return;
        }

        byte[] convertedFile;
        switch (job.getOutputFormat()) {
            case "PDF":
                convertedFile = new byte[100];
                break;
            case "DOCX":
                convertedFile = new byte[120];
                break;
            default:
                convertedFile = new byte[50];
                break;
        }

        LegacyArchiver archiver = new LegacyArchiver();
        archiver.save(convertedFile, "archive/" + UUID.randomUUID().toString());

        notifyObservers(job, "Procesamiento completado con éxito.");
    }
}
