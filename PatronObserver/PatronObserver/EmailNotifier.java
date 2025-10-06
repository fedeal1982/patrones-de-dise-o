public class EmailNotifier implements DocumentObserver {
    @Override
    public void update(DocumentJob job, String statusMessage) {
        System.out.println("📧 Enviando email a " + job.getUserEmail() + ": " + statusMessage);
    }
}
