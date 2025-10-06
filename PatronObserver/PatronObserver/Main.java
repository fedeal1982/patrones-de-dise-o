public class Main {
    public static void main(String[] args) {
        User user = new User();
        user.setUsername("fede");
        user.setPlan("Premium");

        DocumentJob job = new DocumentJob("documento.txt", "PDF", null, true, user);
        job.setUserEmail("fede@mail.com");

        DocumentProcessor processor = new DocumentProcessor();

        processor.addObserver(new EmailNotifier());
        processor.addObserver(new SlackNotifier());

        processor.processDocument(job);
    }
}
