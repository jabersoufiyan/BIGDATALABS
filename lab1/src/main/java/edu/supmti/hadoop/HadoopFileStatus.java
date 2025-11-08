import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import org.apache.hadoop.fs.FileStatus; // Ajouté pour éviter l'ambiguïté

public class HadoopFileStatus {
    public static void main(String[] args) {
        // Vérifiez si les arguments sont fournis
        if (args.length != 2) {
            System.err.println("Usage: HadoopFileStatus <hdfs_file_path> <new_file_name>");
            System.exit(1);
        }

        String filePathStr = args[0]; // Chemin du fichier source
        String newFileName = args[1]; // Nouveau nom du fichier

        Configuration conf = new Configuration();
        FileSystem fs;
        try {
            fs = FileSystem.get(conf);

            Path filepath = new Path(filePathStr);
            FileStatus status = fs.getFileStatus(filepath); // Utilisez 'status' au lieu de 'infos'

            if (!fs.exists(filepath)) {
                System.out.println("File does not exist: " + filepath);
                System.exit(1); // Utilisez System.exit(1) ici aussi
            }

            System.out.println("File Name: " + status.getPath().getName()); // Utilisez status.getPath().getName()
            System.out.println("File Size: " + status.getLen() + " bytes");
            System.out.println("File Owner: " + status.getOwner());
            System.out.println("File Permission: " + status.getPermission());
            System.out.println("File Replication: " + status.getReplication());
            System.out.println("File Block Size: " + status.getBlockSize());

            BlockLocation[] blockLocations = fs.getFileBlockLocations(status, 0, status.getLen());
            for (BlockLocation blockLocation : blockLocations) {
                String[] hosts = blockLocation.getHosts();
                System.out.println("Block offset: " + blockLocation.getOffset());
                System.out.println("Block length: " + blockLocation.getLength());
                System.out.print("Block hosts: ");
                for (String host : hosts) {
                    System.out.print(host + " ");
                }
                System.out.println();
            }

            // Renommer le fichier
            String parentDir = filepath.getParent().toString();
            Path newFilepath = new Path(parentDir, newFileName);
            boolean renamed = fs.rename(filepath, newFilepath);
            if (renamed) {
                System.out.println("File renamed successfully to: " + newFilepath);
            } else {
                System.out.println("Failed to rename file: " + filepath);
            }

            fs.close(); // Fermer le FileSystem

        } catch (IOException e) {
            System.err.println("Error accessing HDFS: " + e.getMessage());
            e.printStackTrace();
        }
    }
}