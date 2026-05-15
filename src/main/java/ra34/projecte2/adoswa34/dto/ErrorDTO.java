package ra34.projecte2.adoswa34.dto;

public class ErrorDTO {
    private int status;
    private String description;

    public ErrorDTO(int status, String description) {
        this.status = status;
        this.description = description;
    }

    public int getStatus() {
        return status;
    }

    public String getDescription() {
        return description;
    }
}
