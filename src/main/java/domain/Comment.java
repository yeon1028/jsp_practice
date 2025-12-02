package domain;

public class Comment {
	private int cno;
	private int bno;
	private String writer;
	private String contents;
	private String regdate;
	
	public Comment () {}

	// insert
	public Comment(int bno, String writer, String contents) {
		super();
		this.bno = bno;
		this.writer = writer;
		this.contents = contents;
	}

	// all
	public Comment(int cno, int bno, String writer, String contents, String regdate) {
		super();
		this.cno = cno;
		this.bno = bno;
		this.writer = writer;
		this.contents = contents;
		this.regdate = regdate;
	}
	
	// modify
	public Comment(int cno, String contents) {
		super();
		this.cno = cno;
		this.contents = contents;
	}
	

	public int getCno() {
		return cno;
	}

	public void setCno(int cno) {
		this.cno = cno;
	}

	public int getBno() {
		return bno;
	}

	public void setBno(int bno) {
		this.bno = bno;
	}

	public String getWriter() {
		return writer;
	}

	public void setWriter(String writer) {
		this.writer = writer;
	}

	public String getContents() {
		return contents;
	}

	public void setContents(String contents) {
		this.contents = contents;
	}

	public String getRegdate() {
		return regdate;
	}

	public void setRegdate(String regdate) {
		this.regdate = regdate;
	}

	@Override
	public String toString() {
		return "Comment [cno=" + cno + ", bno=" + bno + ", writer=" + writer + ", contents=" + contents + ", regdate="
				+ regdate + "]";
	}
	
	

}
