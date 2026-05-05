package casest.casest;

public class FileManager {
	private String fileName;
    public FileManager(String fileName) {
        this.fileName = fileName;
    }

    public boolean writeRecord(String data) {
        System.out.println("Writing record: " + data);
        return true;
    }

    public String readRecord() {
        return "Reading record from file";
    }

    public void updateRecord(int id, String newData) {
        System.out.println("Updating record " + id + " with " + newData);
    }

    public void deleteRecord(int id) {
        System.out.println("Deleting record with ID: " + id);
    }
}
