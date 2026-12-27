import java.lang.management.*; import java.nio.file.*; import javax.management.*;
public class Fixed { public static void main(String[] a) throws Exception { Path f=Files.createTempFile("x",".json"); Files.writeString(f,"[{match: [\"Mini.victim\"], c2: {Exclude: true}}, {match: [\"*.*\"], inline: [\"-Mini.victim\"]}]");
 System.out.println(ManagementFactory.getPlatformMBeanServer().invoke(new ObjectName("com.sun.management:type=DiagnosticCommand"),"compilerDirectivesAdd",new Object[]{new String[]{f.toString()}},new String[]{String[].class.getName()})); Files.delete(f); Mini.main(a); } }
