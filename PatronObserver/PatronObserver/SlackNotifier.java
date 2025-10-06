public class SlackNotifier implements DocumentObserver {
    @Override
    public void update(DocumentJob job, String statusMessage) {
        System.out.println("💬 Enviando mensaje a Slack: " + job.getRequestingUser().getUsername()
                           + " -> " + statusMessage);
    }
}
