public class DocumentJob {
    private String sourceFilePath;
    private String outputFormat; // "PDF", "DOCX", "TXT"
    private String watermarkText;
    private boolean highPriority;
    private String userEmail;
    private User requestingUser;

    public DocumentJob(String source, String format, String watermark, boolean priority, User user) {
        this.sourceFilePath = source;
        this.outputFormat = format;
        this.watermarkText = watermark;
        this.highPriority = priority;
        this.requestingUser = user;
    }

    public String getSourceFilePath() { return sourceFilePath; }
    public String getOutputFormat() { return outputFormat; }
    public boolean isHighPriority() { return highPriority; }
    public String getUserEmail() { return userEmail; }
    public User getRequestingUser() { return requestingUser; }

    public void setUserEmail(String email) { this.userEmail = email; }
}
