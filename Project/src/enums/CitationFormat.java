package enums;

public enum CitationFormat {
    PLAIN_TEXT("Plain Text"),
    BIBTEX("BibTeX");

    private final String label;
    CitationFormat(String label) { this.label = label; }
    public String getLabel() { return label; }
}