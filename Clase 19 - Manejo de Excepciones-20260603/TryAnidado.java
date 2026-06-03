public class TryAnidado {
	static String s = "";
	public static void main(String[] args) {
		try {
			throw new Exception();
		} catch(Exception e) {
			try {
				try {
					throw new Exception();
				} catch(Exception ex) {
					s += "tec";
				}
				throw new Exception();
			} catch(Exception es) {
				s += "no";
			} finally {
				s += "lo";
			}
		} finally {
			s += "gía";
		}
		System.out.println(s);
	}
}