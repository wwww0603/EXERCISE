package exceptionsdemo;

public class ProjectLoader {

    public void loadProject(String fileName)
            throws InvalidProjectFileException {

        if (fileName == null || fileName.isBlank()) {
            throw new InvalidProjectFileException(
                    "Project file name cannot be blank."
            );
        }

        System.out.println("Project loaded: " + fileName);
    }
}