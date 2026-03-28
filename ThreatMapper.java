import java.io.IOException;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Mapper;

public class ThreatMapper extends Mapper<LongWritable, Text, Text, IntWritable> {

    private final IntWritable one = new IntWritable(1);

    @Override
    public void map(LongWritable key, Text value, Context context)
            throws IOException, InterruptedException {

        String line = value.toString();

        if (line.startsWith("id") || line.startsWith("\"id\"")) {
            return;
        }

        try {
            String[] fields = line.split(",");

            if (fields.length < 3) return;

            String user = fields[2].trim().replace("\"", "");

            if (user.isEmpty()) return;

            context.write(new Text(user), one);

        } catch (Exception e) {
            // Skip malformed lines
        }
    }
}