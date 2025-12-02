package controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import domain.Comment;
import service.CommentService;
import service.CommentServiceImpl;

@WebServlet("/cmt/*")
public class CommentController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(CommentController.class);
	
	// 비동기 방식의 요청을 처리하는 컨트롤러
	// 데이터를 요청한 곳으로 결과를 보냄
	// 객체형태(JSON 형태)로 또는 텍스트 형태로 보냄
	// RequestDispatcher / destPage / setContentType => 필요없음
	
	private CommentService csv;

    public CommentController() {
        csv = new CommentServiceImpl();
    }


	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		
		String uri = request.getRequestURI();	// /cmt/insert
		String path = uri.substring(uri.lastIndexOf("/")+1);
		log.info(">>> path >> {}",path);
		
		switch(path) {
		case "post" :
			try {
				log.info("post...");
				// 동기 방식 => request.getParameter();  --> 이런식으로 객체를 읽어들임
				// 비동기 방식 => 파일 입출력처럼 읽고(Reader) 쓰기(Writer)
				// request.getReader / response.getWriter()
				BufferedReader br = request.getReader();
				StringBuffer sb = new StringBuffer();
				String line ="";
				while((line=br.readLine()) != null) {
					sb.append(line);
				}
				log.info(">>> sb >> {}", sb.toString());
				// {"bno":"5","writer":"111","content":"test 111"}
				// String -> 객체 형태로 parser => JSONObject => key:value => Comment
				// 라이브러리 json-simple-1.1.1 JSON parser 라이브러리
				JSONParser parser = new JSONParser();
				JSONObject jsonobj = (JSONObject)parser.parse(sb.toString()); // return Object
				log.info(">>> jsonobj >> {}", jsonobj);
				
				int bno = Integer.parseInt(jsonobj.get("bno").toString()); // object
				String writer = jsonobj.get("writer").toString();
				String contents = jsonobj.get("contents").toString();
				
				Comment c = new Comment(bno, writer, contents);
				int isOk = csv.insert(c);
				
				log.info(">> cmt insert > {}", (isOk > 0)? "성공" : "실패");
				
				PrintWriter out = response.getWriter();
				out.print(isOk);
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			break;
			
		case "list":
			try {
				int bno = Integer.parseInt(request.getParameter("bno"));
				log.info(">>> bno >> {}", bno);
				
				List<Comment> list = csv.getList(bno);
				
				log.info(">>> cmt list >> {}", list);
				
				// JSONArray [] -> add로 추가 => JSONObject [] -> put으로 추가
				// List<Comment> list => json 형식으로 변환
				// [{..},{..}]
				JSONArray jsonArray = new JSONArray(); // []
				for(Comment c : list) {
					JSONObject obj = new JSONObject();	// {} => 형식이 map
					obj.put("cno", c.getCno());
					obj.put("bno", c.getBno());
					obj.put("writer", c.getWriter());
					obj.put("contents", c.getContents());
					obj.put("regdate", c.getRegdate());
					
					jsonArray.add(obj);
				}
				log.info(">>> jsonArray >> {}", jsonArray);
				
				// jsonArray => string으로 변환을 해야 전송 가능
				String jsonData = jsonArray.toJSONString();
				
				PrintWriter out = response.getWriter();
				out.print(jsonData);
				
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			break;
			
		case "delete":
			try {
				// ? queryString 은 getParameter로 가져올 수 있음
				int cno = Integer.parseInt(request.getParameter("cno"));
				
				int isOk = csv.delete(cno);
				
				log.info(">> cmt delete > {}", (isOk > 0)? "성공" : "실패");
				
				PrintWriter out = response.getWriter();
				out.print(isOk);
				
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			break;
			
		case "modify":
			try {
				BufferedReader br = request.getReader();	// 받기
				
				JSONParser parser = new JSONParser();
				JSONObject jsonObj = (JSONObject)parser.parse(br);
				
				int cno = Integer.parseInt(jsonObj.get("cno").toString());
				String contents = jsonObj.get("contents").toString();
				
				Comment c = new Comment(cno, contents);
				log.info(">>> modify cmt >> {}", c);
				int isOk = csv.update(c);
				
				log.info(">> cmt update > {}", (isOk > 0)? "성공" : "실패");
				PrintWriter out = response.getWriter();
				out.print(isOk);
						
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			break;
			
		}
	}


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Get으로 들어오는 요청을 처리 => service를 호출하여 처리
		service(request, response);
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		service(request, response);		
	}

}
