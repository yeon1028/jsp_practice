package domain;

public class Board {
	
	private int bno;
	private String title;
	private String writer;
	private String contents;
	private String regdate;
	private String moddate;
	private String imagefile;
	
	public Board() {}
	
	// insert 용도
	public Board(String title, String writer, String contents, String imagefile) {
		this.title = title;
		this.writer = writer;
		this.contents = contents;
		this.imagefile = imagefile;
	}
	
	// list
	public Board(int bno, String title, String writer, String regdate) {
		this.bno = bno;
		this.title = title;
		this.writer = writer;
		this.regdate = regdate;
	}
	
	// update
	public Board(int bno, String title, String contents) {
		this.bno = bno;
		this.title = title;
		this.contents = contents;
	}
	public Board(String title, String contents, String imagefile, int bno) {
		this.bno = bno;
		this.title = title;
		this.contents = contents;
		this.imagefile = imagefile;
	}
	
	// all
	public Board(int bno, String title, String writer, String contents, String regdate, String moddate,
			String imagefile) {
		super();
		this.bno = bno;
		this.title = title;
		this.writer = writer;
		this.contents = contents;
		this.regdate = regdate;
		this.moddate = moddate;
		this.imagefile = imagefile;
	}
	
	
	public int getBno() {
		return bno;
	}

	public void setBno(int bno) {
		this.bno = bno;
	}
	

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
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
	

	public String getModdate() {
		return moddate;
	}

	public void setModdate(String moddate) {
		this.moddate = moddate;
	}
	

	public String getImagefile() {
		return imagefile;
	}

	public void setImagefile(String imagefile) {
		this.imagefile = imagefile;
	}
	

	@Override
	public String toString() {
		return "Board [bno=" + bno + ", title=" + title + ", writer=" + writer + ", contents=" + contents + ", regdate="
				+ regdate + ", moddate=" + moddate + ", imagefile=" + imagefile + "]";
	}
	
}
