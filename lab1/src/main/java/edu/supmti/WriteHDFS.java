import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class WriteHDFS{
    public static void main(String[] args) throws IOException {
        if (args.length != 2) {
             System.err.println("Usage: HDFSWrite <hdfs_output_file_path> <text_to_write>");
             System.exit(1);
        }

        String filePathStr = args[0];
        String textToWrite = args[1];

        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);

        Path nomcomplet = new Path(filePathStr);

        if (!fs.exists(nomcomplet)) {
            FSDataOutputStream outStream = fs.create(nomcomplet);
            outStream.writeUTF("Bonjour tout le monde!\n"); // Ecriture d'une chaîne
            outStream.writeUTF(textToWrite);               // Ecriture d'une seconde chaîne
            outStream.close();
            System.out.println("File created and written successfully: " + nomcomplet);
        } else {
            System.out.println("File already exists: " + nomcomplet);
        }

        fs.close();
    }
}