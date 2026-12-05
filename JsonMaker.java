import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class JsonMaker {

	public static void exportToJson(Node root, String outputPath, int maxDepth) throws IOException {
		try (BufferedWriter bw = new BufferedWriter(
				new OutputStreamWriter(new FileOutputStream(outputPath), StandardCharsets.UTF_8))) {
			writeNodeJson(bw, "ROOT", root, 0, maxDepth);
		}
	}

	private static void writeNodeJson(BufferedWriter bw, String edgeLabel, Node node, int depth, int maxDepth) throws IOException {
		bw.write("{");
		bw.write("\"label\":\"" + escapeJson(edgeLabel) + "\",");
		bw.write("\"isEow\":" + node.isEow + ",");
		bw.write("\"frequency\":" + node.frequency + ",");
		bw.write("\"rank\":" + node.rank + ",");
		bw.write("\"l\":" + node.l + ",");
		bw.write("\"r\":" + node.r + ",");
		bw.write("\"childCount\":" + node.children.size() + ",");
		bw.write("\"children\":[");

		if (maxDepth < 0 || depth < maxDepth) {
			boolean first = true;
			for (Map.Entry<String, Edge> entry : node.children.entrySet()) {
				if (!first) {
					bw.write(",");
				}
				first = false;
				Edge edge = entry.getValue();
				writeNodeJson(bw, edge.label, edge.target, depth + 1, maxDepth);
			}
		}

		bw.write("]}");
	}

	private static String escapeJson(String s) {
		if (s == null) {
			return "";
		}
		StringBuilder sb = new StringBuilder(s.length());
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			switch (c) {
			case '\\':
				sb.append("\\\\");
				break;
			case '"':
				sb.append("\\\"");
				break;
			case '\n':
				sb.append("\\n");
				break;
			case '\r':
				sb.append("\\r");
				break;
			case '\t':
				sb.append("\\t");
				break;
			default:
				if (c < 0x20) {
					sb.append(String.format("\\u%04x", (int) c));
				} else {
					sb.append(c);
				}
			}
		}
		return sb.toString();
	}

}