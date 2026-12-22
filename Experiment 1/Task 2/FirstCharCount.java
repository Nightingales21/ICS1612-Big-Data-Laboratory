import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.Mapper;
import org.apache.hadoop.mapreduce.Reducer;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class FirstCharCount {

    // Mapper: reads one line, emits (first character of each word, 1)
    public static class FirstCharMapper extends Mapper<Object, Text, Text, IntWritable> {
        private static final IntWritable ONE = new IntWritable(1);
        private final Text firstChar = new Text();

        @Override
        public void map(Object key, Text value, Context context) throws IOException, InterruptedException {
            // split on whitespace only, so punctuation stays in the word
            for (String token : value.toString().trim().split("\\s+")) {
                if (token.isEmpty()) continue;              // skip empty tokens
                firstChar.set(token.substring(0, 1));       // works for 1-character words too
                context.write(firstChar, ONE);
            }
        }
    }

    // Reducer: adds up the counts for each character (same logic as WordCount)
    public static class IntSumReducer extends Reducer<Text, IntWritable, Text, IntWritable> {
        private final IntWritable result = new IntWritable();

        @Override
        public void reduce(Text key, Iterable<IntWritable> values, Context context)
                throws IOException, InterruptedException {
            int sum = 0;
            for (IntWritable v : values) {
                sum += v.get();
            }
            result.set(sum);
            context.write(key, result);
        }
    }

    public static void main(String[] args) throws Exception {
        if (args.length != 2) {
            System.err.println("Usage: FirstCharCount <input> <output>");
            System.exit(2);
        }
        Job job = Job.getInstance(new Configuration(), "first char count");
        job.setJarByClass(FirstCharCount.class);
        job.setMapperClass(FirstCharMapper.class);
        job.setCombinerClass(IntSumReducer.class);
        job.setReducerClass(IntSumReducer.class);
        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(IntWritable.class);
        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));
        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}
